# Image prompts for the UAF Sidestories assets

Two or three prompt suggestions for every scene, portrait, sprite and icon in the three side stories, including the ones that already have an image (as alternatives or re-rolls). Written for an **Illustrious** checkpoint in ComfyUI with the LoRAs in [Character_Lora.md](../Character_Lora.md).

| File | Covers |
|---|---|
| [01-Inari-LaFayette.md](01-Inari-LaFayette.md) | Inari quest files 00–12, the envoy trips, Fleet Comms, every entry of `assets/ASSET-LIST.md` |
| [02-Exodus.md](02-Exodus.md) | Exodus side quests 01–05 and the 25 assets of [05-Sector-edits.md](../../Brainstorming/Exodus/05-Sector-edits.md) §6, adjusted to your answers there |
| [03-Miss-Choco-Lava.md](03-Miss-Choco-Lava.md) | Rena "Miss Choco Lava" Jac-Al: her four mission types, the outfit tiers, Favonius scenes |

## How each entry is laid out

```
#### Scene name · mod file (existing / NEW / optional) · target size
LoRA: name @ weight (+ more)
A: prompt
B: prompt
C: prompt
```

- **Existing** means you already have an image; the prompts are alternatives. **NEW** is a placeholder or a missing asset. **Optional** is nice to have.
- Prompts do **not** repeat the quality prefix. Put it in front, or keep it in its own CLIP Text Encode and concatenate:

```
masterpiece, best quality, amazing quality, very aesthetic, absurdres, newest,
```

- Default negative prompt (add per-entry extras where an entry lists them):

```
lowres, worst quality, low quality, bad quality, bad anatomy, bad hands, extra fingers, missing fingers, fused fingers, extra arms, jpeg artifacts, signature, watermark, username, artist name, text, logo, blurry, cropped head, deformed, multiple views, nsfw
```

`nsfw` is in the default negative so portraits stay usable in the game's dialogue window. Drop it yourself where you want more.

- Characters are all adults. Several prompts add `mature female` or `adult` to keep it that way when a LoRA or tag pulls younger.

## Sizes

| Asset type | Generate at | Then |
|---|---|---|
| Illustration (480×300 in game) | **1280×800** (exact 1.6 : 1) | Downscale to 480×300. If a composition needs more width, 1344×768 and crop. |
| Portrait | **1024×1024** | Downscale to 256×256 like your other portraits. |
| Map sprite (station, rift, ark, buoy) | 1024×1024, `black background, simple background` | Remove the background (BiRefNet / Lucida as in your NPC files), keep alpha, downscale to the sprite size the code uses. |
| Icon (intel, cargo, skill) | 1024×1024, flat, centred | Downscale to the placeholder's size (replace the file with the same name and size). |

Sampler starting point: Euler a or DPM++ 2M Karras, 25–30 steps, CFG 5–6. Character LoRA at 0.75–0.9; if the outfit in the prompt won't stick (prison clothes, civilian dress, swimwear), drop the character LoRA to 0.6–0.7 rather than raising tag weights.

## LoRA cheat sheet

| Use | LoRA | Trigger | Notes |
|---|---|---|---|
| Inari | `IL-uaf-inari-000200v2` | `uafInari` | Strongly bound to her uniform + coat; lower weight for other outfits. |
| Alexandra | `IL-uaf-alexa-000120` | `uafAlexa` | Nur meeting, Limen Abyssi charter. |
| Queen Aeria Charlotte Yuki | `IL-uaf-aeria-000170` | `uafAeria` | Royal audience. |
| Kim | `IL-uaf-kim-000200` | `uafKim` | Stand-in flag officer (Exodus 01 hearing). |
| Persephone | `IL-uaf-persi-000150` | `uafPersi` | Optional stand-in officer. |
| Elizabeth | `IL-uaf-elizabeth-000200` | `uafElizabeth` | Optional stand-in officer / customs. |
| Miss Choco Lava | see note 1 | `uaf Jackal` | All of file 03. |
| UAF style for people and interiors | `IL-uaf-generic-000150` | `cymilky` | 0.3–0.5 on top of a character LoRA for the UAF look. |
| Ships, fleets, space | `IL-uaf-wp-000150` | `cymilky` | Fleets, stations, the rift. |
| Small portraits / Neukos | `IL-uaf-wp-000200` | (none) | Tags: `humanoid robot, mecha musume, cat ear headphones, black background`. Good base for every Neuko portrait. |

Characters without a LoRA (Nia, Sumire, Rin, Pim, survivors, NPCs) are described in the prompt. For a recurring one, generate once, pick the best face, and reuse it with IPAdapter / a reference image so later scenes match.

## Things in Character_Lora.md to check

1. **Choco Lava** lists `IL-uaf-persi-000150` as its LoRA, which is Persephone's file. Probably a copy-paste slip; file 03 writes "Choco Lava LoRA" so you can drop in the right name.
2. Her trigger is written `uaf Jackal` (with a space). The others are one word (`uafInari`). Check which one the LoRA was trained with.
3. **Solvernia** ("Slovernia" in the table): her tags sit in the Trigger column and the Training Tags column is empty; `uafEmblem` at the end of the list may be the real trigger.
4. Small Portrait (`IL-uaf-wp-000200`) and Wallpaper (`IL-uaf-wp-000150`) share the `wp` base name. Fine if they are two epochs of different trainings, but worth a look.
