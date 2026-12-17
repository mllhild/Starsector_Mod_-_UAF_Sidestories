# ComfyUI workflows for the UAF Sidestories art

Drag a `.json` file onto the ComfyUI canvas (or Workflow → Open). Each one has a brown **Read me** note on the left with its settings.

| File | For | Generates | Saves |
|---|---|---|---|
| [UAF_Illustration.json](UAF_Illustration.json) | Scenes (`illustrations/`) | 1280×800 | full + 480×300 |
| [UAF_Portrait.json](UAF_Portrait.json) | Portraits (`portraits/`) | 1024×1024 | full + 256×256 |
| [UAF_MapSprite.json](UAF_MapSprite.json) | Stations, rift, ark, buoy | 1024×1024 on black | black-bg full, transparent full, transparent downscaled (512 by default) |
| [UAF_Icon.json](UAF_Icon.json) | Intel, cargo, skill icons, crests | 1024×1024 | full + small, each with black bg and transparent (128 by default) |
| [UAF_IPAdapter.json](UAF_IPAdapter.json) | Recurring characters without a LoRA | 1024×1024 (set 1280×800 for scenes) | full + 256×256 |

Images go to `ComfyUI/output/uafss/<type>/`.

## Shared layout

`Checkpoint → LoRA slot 1 → LoRA slot 2 → clip skip 2 → positive / negative → KSampler → decode → save`

- **Checkpoint:** the file name is a placeholder (`Illustrious-XL.safetensors`). Pick yours on first load.
- **LoRAs:** pre-set from the [LoRA cheat sheet](../Prompts/README.md#lora-cheat-sheet) (`IL-uaf-…-000xxx.safetensors`). Re-pick them if your files sit in a subfolder. Set a slot to 0 to turn it off.
- **Positive (green):** starts with the quality prefix; replace the example after it with a prompt from [Prompts/](../Prompts/).
- **Negative (red):** the README default. Add the entry's extras.
- **KSampler:** Euler a, normal, 28 steps, CFG 5.5, random seed.

## What to install

| Workflow | Needs |
|---|---|
| Illustration, Portrait | Nothing beyond core ComfyUI. |
| Map Sprite, Icon | A recent ComfyUI (the built-in **Remove Background** node, added in autumn 2026) and `birefnet.safetensors` in `ComfyUI/models/background_removal/` from [Comfy-Org/BiRefNet](https://huggingface.co/Comfy-Org/BiRefNet) (folder `background_removal`). |
| IPAdapter | Custom node **ComfyUI_IPAdapter_plus** (cubiq, via the Manager), `ip-adapter-plus-face_sdxl_vit-h.safetensors` in `models/ipadapter/`, `CLIP-ViT-H-14-laion2B-s32B-b79K.safetensors` in `models/clip_vision/`. For the PLUS preset (whole look rather than face) also `ip-adapter-plus_sdxl_vit-h.safetensors`. |

If you don't want background removal in the Icon workflow, select group 5 and press Ctrl+B to bypass it.

## Regenerating

The five files are written by [build_workflows.py](build_workflows.py) so they stay consistent. Change a default there (sizes, LoRAs, sampler, checkpoint name) and run `python build_workflows.py` (it writes next to itself).
