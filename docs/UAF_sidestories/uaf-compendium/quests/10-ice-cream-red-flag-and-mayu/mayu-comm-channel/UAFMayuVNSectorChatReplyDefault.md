# UAFMayuVNSectorChatReplyDefault

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1300 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMayuVNSectorChatReplyDefault`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNS_Converse`.
- **Reached from:**
  - [VNSectorChatInd](../../05-nia-vnsector-hub/chat-and-questions/VNSectorChatInd.md) (option: "<Chat>") _[Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions]_

## Conditions and variables checked

```
$id == uaf_mayu score:100
$option == UAF_VNS_Converse
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "Why am I staring at you? Could it be that you're shy?" She gives a half-suppressed laugh. "Don't worry, it's just an observation... so, is that what makes people shy? I see."
> OR
> "You asked about my research?" She pauses briefly. "Weapons development, mostly. Improving our defenses, our firepower." Her tone is factual. "Essential work, though... not particularly exciting."
> OR
> "As I thought, you are indeed an interesting individual..."
>
> She pauses, then smiles at you. "Observing you is truly amusing. My superiors hold you in high regard, Captain $playerName."
> OR
> "Ever met Vice Admiral Natasya? She's a formidable woman, my superior. If you see her, do mention my name."
> OR
> "You asked what is my greatest creation? I guess it’s the Ularaya-class Prototype Cruiser."
>
> She tilts her head inquisitively. "Oh, you aren't aware of its existence? Well, all I can say is, it's my pride and joy."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
