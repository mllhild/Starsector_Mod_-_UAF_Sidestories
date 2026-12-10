# UAFMayuChatterIdleSelectedDefault

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1299 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMayuChatterIdleSelectedDefault`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `mayu_Idle_chat`.
- **Reached from:**
  - [UAFMayuChatterIdleDefault](UAFMayuChatterIdleDefault.md) (option: "<Chat>")

## Conditions and variables checked

```
$option == mayu_Idle_chat
```

Variables / flags checked: `$option`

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

- **"Cut the comm link"** (`#MayuCutCommLink`)
  - Leads to: no rule in rules.csv (handled by Java code or the base game)
  - Availability: always shown
- **"Cut the comm link"** (`cutCommLink`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
SetShortcut MayuCutCommLink "ESCAPE"
```
