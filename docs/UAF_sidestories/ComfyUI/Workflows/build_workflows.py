"""Generates the ComfyUI workflow JSONs for the UAF Sidestories art.

Usage: python build_workflows.py <output folder>
"""
import json, os, sys

OUT = sys.argv[1] if len(sys.argv) > 1 else os.path.dirname(os.path.abspath(__file__))
os.makedirs(OUT, exist_ok=True)

QUALITY = "masterpiece, best quality, amazing quality, very aesthetic, absurdres, newest, "
NEGATIVE = ("lowres, worst quality, low quality, bad quality, bad anatomy, bad hands, extra fingers, "
            "missing fingers, fused fingers, extra arms, jpeg artifacts, signature, watermark, username, "
            "artist name, text, logo, blurry, cropped head, deformed, multiple views, nsfw")
CKPT = "Illustrious-XL.safetensors"


class WF:
    def __init__(self):
        self.nodes, self.links, self.groups = [], [], []
        self.nid = 0
        self.lid = 0

    def node(self, type_, pos, size, inputs=(), outputs=(), widgets=None, title=None, color=None, bgcolor=None):
        self.nid += 1
        n = {
            "id": self.nid, "type": type_, "pos": list(pos), "size": list(size),
            "flags": {}, "order": self.nid - 1, "mode": 0,
            "inputs": [{"name": nm, "type": t, "link": None} for nm, t in inputs],
            "outputs": [{"name": nm, "type": t, "links": [], "slot_index": i} for i, (nm, t) in enumerate(outputs)],
            "properties": {"Node name for S&R": type_},
        }
        if widgets is not None:
            n["widgets_values"] = widgets
        if title:
            n["title"] = title
        if color:
            n["color"], n["bgcolor"] = color, bgcolor
        self.nodes.append(n)
        return n

    def link(self, a, a_slot, b, b_input):
        self.lid += 1
        out = a["outputs"][a_slot]
        idx = next(i for i, x in enumerate(b["inputs"]) if x["name"] == b_input)
        inp = b["inputs"][idx]
        assert inp["type"] == out["type"], (a["type"], b["type"], b_input)
        assert inp["link"] is None
        inp["link"] = self.lid
        out["links"].append(self.lid)
        self.links.append([self.lid, a["id"], a_slot, b["id"], idx, out["type"]])

    def group(self, title, x, y, w, h, color="#3f789e"):
        self.groups.append({"title": title, "bounding": [x, y, w, h], "color": color, "font_size": 24, "flags": {}})

    def note(self, text, pos, size=(420, 300), title="Read me"):
        return self.node("Note", pos, size, widgets=[text], title=title, color="#432", bgcolor="#653")

    def dump(self, name):
        d = {"last_node_id": self.nid, "last_link_id": self.lid, "nodes": self.nodes, "links": self.links,
             "groups": self.groups, "config": {}, "extra": {"ds": {"scale": 0.75, "offset": [40, 40]}},
             "version": 0.4}
        with open(os.path.join(OUT, name), "w", encoding="utf-8") as f:
            json.dump(d, f, indent=2, ensure_ascii=False)


GREEN, GBG = "#232", "#353"
RED, RBG = "#322", "#533"


def base(wf, lora1, lora2, prompt, width, height, seed, steps=28, cfg=5.5, sampler="euler_ancestral",
         scheduler="normal", x0=0, model_hook=None):
    """Checkpoint -> 2 LoRAs -> clip skip 2 -> prompts -> sampler -> decode. Returns (vae_decode, model_out)."""
    wf.group("1 · Model and LoRAs", x0 - 10, -40, 820, 420)
    ck = wf.node("CheckpointLoaderSimple", (x0, 0), (380, 100),
                 outputs=[("MODEL", "MODEL"), ("CLIP", "CLIP"), ("VAE", "VAE")], widgets=[CKPT],
                 title="Illustrious checkpoint")
    l1 = wf.node("LoraLoader", (x0 + 400, 0), (400, 130),
                 inputs=[("model", "MODEL"), ("clip", "CLIP")], outputs=[("MODEL", "MODEL"), ("CLIP", "CLIP")],
                 widgets=[lora1[0], lora1[1], lora1[1]], title=lora1[2])
    l2 = wf.node("LoraLoader", (x0 + 400, 170), (400, 130),
                 inputs=[("model", "MODEL"), ("clip", "CLIP")], outputs=[("MODEL", "MODEL"), ("CLIP", "CLIP")],
                 widgets=[lora2[0], lora2[1], lora2[1]], title=lora2[2])
    skip = wf.node("CLIPSetLastLayer", (x0, 170), (380, 60), inputs=[("clip", "CLIP")], outputs=[("CLIP", "CLIP")],
                   widgets=[-2], title="Clip skip 2")
    wf.link(ck, 0, l1, "model"); wf.link(ck, 1, l1, "clip")
    wf.link(l1, 0, l2, "model"); wf.link(l1, 1, l2, "clip")
    wf.link(l2, 1, skip, "clip")

    wf.group("2 · Prompt", x0 - 10, 400, 820, 560)
    pos = wf.node("CLIPTextEncode", (x0, 440), (800, 260), inputs=[("clip", "CLIP")],
                  outputs=[("CONDITIONING", "CONDITIONING")], widgets=[QUALITY + prompt],
                  title="Positive (quality prefix + prompt from the Prompts files)", color=GREEN, bgcolor=GBG)
    neg = wf.node("CLIPTextEncode", (x0, 720), (800, 220), inputs=[("clip", "CLIP")],
                  outputs=[("CONDITIONING", "CONDITIONING")], widgets=[NEGATIVE],
                  title="Negative (README default + entry extras)", color=RED, bgcolor=RBG)
    wf.link(skip, 0, pos, "clip"); wf.link(skip, 0, neg, "clip")

    wf.group("3 · Generate", x0 + 830, -40, 400, 1000)
    lat = wf.node("EmptyLatentImage", (x0 + 840, 0), (380, 110), outputs=[("LATENT", "LATENT")],
                  widgets=[width, height, 1], title="Size")
    ks = wf.node("KSampler", (x0 + 840, 150), (380, 270),
                 inputs=[("model", "MODEL"), ("positive", "CONDITIONING"), ("negative", "CONDITIONING"),
                         ("latent_image", "LATENT")],
                 outputs=[("LATENT", "LATENT")],
                 widgets=[seed, "randomize", steps, cfg, sampler, scheduler, 1.0])
    dec = wf.node("VAEDecode", (x0 + 840, 460), (380, 50), inputs=[("samples", "LATENT"), ("vae", "VAE")],
                  outputs=[("IMAGE", "IMAGE")])
    model_src = (l2, 0)
    if model_hook:
        model_src = model_hook(model_src)
    wf.link(model_src[0], model_src[1], ks, "model")
    wf.link(pos, 0, ks, "positive"); wf.link(neg, 0, ks, "negative"); wf.link(lat, 0, ks, "latent_image")
    wf.link(ks, 0, dec, "samples"); wf.link(ck, 2, dec, "vae")
    return dec, (l2, 0)


def save_full_and_scaled(wf, dec, x, prefix, w, h, scale_title):
    full = wf.node("SaveImage", (x, 0), (420, 460), inputs=[("images", "IMAGE")],
                   widgets=[prefix + "/full"], title="Save full size (keep this one)")
    sc = wf.node("ImageScale", (x, 500), (420, 130), inputs=[("image", "IMAGE")], outputs=[("IMAGE", "IMAGE")],
                 widgets=["lanczos", w, h, "disabled"], title=scale_title)
    small = wf.node("SaveImage", (x, 670), (420, 300), inputs=[("images", "IMAGE")],
                    widgets=[prefix + f"/{w}x{h}"], title=f"Save in-game size")
    wf.link(dec, 0, full, "images"); wf.link(dec, 0, sc, "image"); wf.link(sc, 0, small, "images")
    return sc, small


def transparent_branch(wf, dec, x, prefix, w, h, scale_title):
    """BiRefNet (core ComfyUI) background removal -> RGBA -> downscale -> save."""
    wf.group("5 · Remove background (core BiRefNet)", x - 10, -40, 440, 1000, color="#8A8")
    bm = wf.node("LoadBackgroundRemovalModel", (x, 0), (420, 60), outputs=[("bg_model", "BACKGROUND_REMOVAL")],
                 widgets=["birefnet.safetensors"])
    rb = wf.node("RemoveBackground", (x, 100), (420, 80),
                 inputs=[("bg_removal_model", "BACKGROUND_REMOVAL"), ("image", "IMAGE")],
                 outputs=[("mask", "MASK")], widgets=[1024])
    inv = wf.node("InvertMask", (x, 220), (420, 30), inputs=[("mask", "MASK")], outputs=[("MASK", "MASK")],
                  title="Invert (Join Image with Alpha expects the inverse)")
    ja = wf.node("JoinImageWithAlpha", (x, 290), (420, 50), inputs=[("image", "IMAGE"), ("alpha", "MASK")],
                 outputs=[("IMAGE", "IMAGE")])
    full = wf.node("SaveImage", (x, 380), (420, 260), inputs=[("images", "IMAGE")],
                   widgets=[prefix + "/transparent_full"], title="Save transparent, full size")
    sc = wf.node("ImageScale", (x, 680), (420, 130), inputs=[("image", "IMAGE")], outputs=[("IMAGE", "IMAGE")],
                 widgets=["lanczos", w, h, "disabled"], title=scale_title)
    small = wf.node("SaveImage", (x, 850), (420, 260), inputs=[("images", "IMAGE")],
                    widgets=[prefix + "/transparent_small"], title="Save transparent, in-game size")
    wf.link(bm, 0, rb, "bg_removal_model"); wf.link(dec, 0, rb, "image")
    wf.link(rb, 0, inv, "mask"); wf.link(dec, 0, ja, "image"); wf.link(inv, 0, ja, "alpha")
    wf.link(ja, 0, full, "images"); wf.link(ja, 0, sc, "image"); wf.link(sc, 0, small, "images")


SAMPLER_NOTE = ("Sampler: Euler a (euler_ancestral) / normal, 28 steps, CFG 5.5. Alternative: dpmpp_2m / karras. "
                "Seed is set to randomize; switch to fixed once you like one and want to tweak the prompt.")
COMMON_NOTE = (
    "Before the first run:\n"
    "- Pick your Illustrious checkpoint in the first node (the file name here is a placeholder).\n"
    "- Re-pick each LoRA in its dropdown if your files sit in a subfolder or have another name.\n"
    "- Paste a prompt from docs/UAF_sidestories/ComfyUI/Prompts/ after the quality prefix in the green box.\n"
    "- Add the entry's extra negatives to the red box.\n"
    "- A LoRA slot you don't need: set its strength to 0 (it then does nothing).\n\n" + SAMPLER_NOTE)

BIREFNET_NOTE = (
    "Background removal uses ComfyUI's own Remove Background node (no custom node). Needs a recent ComfyUI "
    "(update if the node shows red) and the model file birefnet.safetensors in ComfyUI/models/background_removal/ "
    "(from huggingface.co/Comfy-Org/BiRefNet, folder background_removal).")

INARI = ("IL-uaf-inari-000200v2.safetensors", 0.8, "Character LoRA (Inari @0.8)")
GENERIC = ("IL-uaf-generic-000150.safetensors", 0.4, "Style LoRA (UAF generic, cymilky @0.3–0.5)")

# ---------------------------------------------------------------- Illustration
wf = WF()
dec, _ = base(wf, INARI, GENERIC,
              "uafInari, 1girl, solo, military uniform, neat hair, proud smile, standing at a large holographic table, "
              "hologram of a space station blueprint, orbital construction plans, planet in background through window, "
              "blue hologram light, cowboy shot, sci-fi office",
              1280, 800, 177013)
wf.group("4 · Save", 1230, -40, 440, 1000)
save_full_and_scaled(wf, dec, 1240, "uafss/illustration", 480, 300, "Downscale to 480×300 (game illustration)")
wf.note("UAF ILLUSTRATION (480×300 in game)\n\nGenerates at 1280×800 (exact 1.6:1) and saves both the full image and "
        "a 480×300 copy for graphics/uafss/illustrations/.\nIf a scene needs more width: 1344×768 and crop by hand "
        "(then the 480×300 copy will be squashed, so crop the full one).\n\n"
        "Scenery with no people: set the character LoRA to 0, and use the Wallpaper LoRA "
        "(IL-uaf-wp-000150 @0.5–0.6, trigger cymilky) in the style slot.\n\n" + COMMON_NOTE,
        (-460, 0), (440, 560))
wf.dump("UAF_Illustration.json")

# ---------------------------------------------------------------- Portrait
wf = WF()
dec, _ = base(wf, ("IL-uaf-inari-000200v2.safetensors", 0.85, "Character LoRA (Inari @0.85)"), GENERIC,
              "uafInari, 1girl, portrait, upper body, light smile, military uniform, fur-trimmed coat on shoulders, "
              "looking at viewer, simple background, dark blue background",
              1024, 1024, 177013)
wf.group("4 · Save", 1230, -40, 440, 1000)
save_full_and_scaled(wf, dec, 1240, "uafss/portrait", 256, 256, "Downscale to 256×256 (game portrait)")
wf.note("UAF PORTRAIT (256×256 in game)\n\nGenerates at 1024×1024 and saves the full image plus a 256×256 copy for "
        "graphics/uafss/portraits/.\n\nCharacter LoRA at 0.75–0.9. If the outfit in the prompt won't stick "
        "(prison clothes, civilian dress, swimwear) drop it to 0.6–0.7 rather than raising tag weights.\n"
        "Characters without a LoRA (Nia, Sumire, Rin, Pim, NPCs): set the character LoRA to 0, describe them in "
        "the prompt, and once you have a face you like, switch to the IPAdapter workflow.\n"
        "Neuko / small portraits: put IL-uaf-sp-000150 in the character slot (no trigger; tags humanoid robot, "
        "mecha musume, cat ear headphones, black background).\n\n" + COMMON_NOTE,
        (-460, 0), (440, 600))
wf.dump("UAF_Portrait.json")

# ---------------------------------------------------------------- Map sprite
wf = WF()
dec, _ = base(wf, ("IL-uaf-wp-000150.safetensors", 0.6, "Ships/space LoRA (Wallpaper, cymilky @0.6)"),
              ("IL-uaf-generic-000150.safetensors", 0.0, "Extra LoRA slot (off at 0)"),
              "cymilky, no humans, top-down view, space station sprite, game asset, half-built station, long bare "
              "truss spine, cluster of pressurized vault modules at one end, docking arms, no lights, "
              "black background, simple background, centered",
              1024, 1024, 177013)
wf.group("4 · Save (with black background)", 1230, -40, 440, 520)
wf.node("SaveImage", (1240, 0), (420, 460), inputs=[("images", "IMAGE")], widgets=["uafss/sprite/black_bg"],
        title="Save with black background")
wf.link(dec, 0, wf.nodes[-1], "images")
transparent_branch(wf, dec, 1700, "uafss/sprite", 512, 512, "Downscale (set to the sprite size the code uses)")
wf.note("UAF MAP SPRITE (station, rift, ark, buoy)\n\nGenerates at 1024×1024 on a black background, removes the "
        "background with BiRefNet, keeps alpha, and saves a downscaled transparent PNG. Set the downscale node to "
        "the size of the vanilla sprite you replace (e.g. check station_side06's size) and keep the file name.\n"
        "Keep 'top-down view, black background, simple background, centered' in the prompt so the cut-out is "
        "clean. Add 'planet, horizon, perspective' to the negative if it draws scenery.\n\n"
        + BIREFNET_NOTE + "\n\n" + COMMON_NOTE,
        (-460, 0), (440, 640))
wf.dump("UAF_MapSprite.json")

# ---------------------------------------------------------------- Icon
wf = WF()
dec, _ = base(wf, ("IL-uaf-generic-000150.safetensors", 0.3, "Style LoRA (UAF generic @0.3, or 0 for none)"),
              ("IL-uaf-wp-000150.safetensors", 0.0, "Extra LoRA slot (off at 0)"),
              "no humans, emblem, crest, heraldry, fox head silhouette with tall fox ears intertwined with an "
              "eight-pointed naval star, gold and deep red, laurel border, flat design, symmetrical, centered, "
              "black background, simple background",
              1024, 1024, 177013)
wf.group("4 · Save (with black background)", 1230, -40, 440, 1000)
save_full_and_scaled(wf, dec, 1240, "uafss/icon", 128, 128, "Downscale (set to the placeholder icon's size)")
transparent_branch(wf, dec, 1700, "uafss/icon", 128, 128, "Downscale (set to the placeholder icon's size)")
wf.note("UAF ICON (intel, cargo, skill, crest)\n\nGenerates at 1024×1024, flat and centred, and saves four files: "
        "full and small, each with the black background and transparent. Use whichever the icon type needs, "
        "and set both downscale nodes to the size of the placeholder you are replacing (same name, same size).\n"
        "Skill icons usually keep a background; cargo and intel icons look better transparent.\n"
        "Not using the transparent branch? Select group 5 and press Ctrl+B to bypass it.\n\n"
        + BIREFNET_NOTE + "\n\n" + COMMON_NOTE,
        (-460, 0), (440, 640))
wf.dump("UAF_Icon.json")

# ---------------------------------------------------------------- IPAdapter
wf = WF()
holder = {}


def ip_hook(model_src):
    wf.group("2b · IPAdapter (reference image)", 830, -40, 440, 1000, color="#a1309b")
    x = 840
    ld = wf.node("LoadImage", (x, 0), (420, 330), outputs=[("IMAGE", "IMAGE"), ("MASK", "MASK")],
                 widgets=["reference.png", "image"], title="Reference image (best face / look)")
    prep = wf.node("PrepImageForClipVision", (x, 370), (420, 110), inputs=[("image", "IMAGE")],
                   outputs=[("IMAGE", "IMAGE")], widgets=["LANCZOS", "top", 0.0])
    ul = wf.node("IPAdapterUnifiedLoader", (x, 520), (420, 80), inputs=[("model", "MODEL"), ("ipadapter", "IPADAPTER")],
                 outputs=[("model", "MODEL"), ("ipadapter", "IPADAPTER")], widgets=["PLUS FACE (portraits)"])
    ad = wf.node("IPAdapterAdvanced", (x, 640), (420, 280),
                 inputs=[("model", "MODEL"), ("ipadapter", "IPADAPTER"), ("image", "IMAGE"),
                         ("image_negative", "IMAGE"), ("attn_mask", "MASK"), ("clip_vision", "CLIP_VISION")],
                 outputs=[("MODEL", "MODEL")],
                 widgets=[0.7, "linear", "concat", 0.0, 0.8, "V only"])
    wf.link(model_src[0], model_src[1], ul, "model")
    wf.link(ld, 0, prep, "image")
    wf.link(ul, 0, ad, "model"); wf.link(ul, 1, ad, "ipadapter"); wf.link(prep, 0, ad, "image")
    return (ad, 0)


dec, _ = base(wf, ("IL-uaf-generic-000150.safetensors", 0.4, "Style LoRA (UAF generic @0.4)"),
              ("IL-uaf-sp-000150.safetensors", 0.0, "Extra LoRA slot (character LoRA, or 0)"),
              "1girl, solo, portrait, mature female, upper body, looking at viewer, military uniform, simple background, "
              "dark background",
              1024, 1024, 177013, model_hook=ip_hook)
# move generate/save to the right of the IPAdapter group
for n in wf.nodes:
    if n["type"] in ("EmptyLatentImage", "KSampler", "VAEDecode"):
        n["pos"][0] += 450
for g in wf.groups:
    if g["title"].startswith("3"):
        g["bounding"][0] += 450
wf.group("4 · Save", 1730, -40, 440, 1000)
save_full_and_scaled(wf, dec, 1740, "uafss/ipadapter", 256, 256, "Downscale (256×256 portrait, or 480×300 illustration)")
wf.note("UAF WITH IPADAPTER (keep a recurring character consistent)\n\n"
        "For characters without a LoRA (Nia, Sumire, Rin, Pim, survivors, NPCs): generate once with the Portrait "
        "workflow, pick the best face, load it as the reference image, and every later portrait or scene keeps "
        "that face.\n\n"
        "Needs the custom node ComfyUI_IPAdapter_plus (cubiq; install from the Manager) and, for the PLUS FACE "
        "preset on an SDXL/Illustrious model:\n"
        "- models/ipadapter/ip-adapter-plus-face_sdxl_vit-h.safetensors\n"
        "- models/clip_vision/CLIP-ViT-H-14-laion2B-s32B-b79K.safetensors\n"
        "(For the PLUS preset, which copies the whole look and style rather than the face: "
        "ip-adapter-plus_sdxl_vit-h.safetensors.)\n\n"
        "Tuning: weight 0.6–0.8. Too much copying of pose or background: lower weight, or end_at 0.6–0.7. "
        "Not enough likeness: weight 0.85–1.0. For scenes set Size to 1280×800 and the downscale node to 480×300. "
        "The reference crop is 'top' so a portrait's face stays in frame; use 'center' for a full-body reference. "
        "Character with a LoRA: put it in the extra slot at 0.6–0.8 and IPAdapter weight ~0.5 for outfit matching.\n\n"
        + COMMON_NOTE,
        (-460, 0), (440, 820))
wf.dump("UAF_IPAdapter.json")
print("ok")
