# UAFMimicCustomBountyNormalSel

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Mimic bounty docket · rules.csv row 1707 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMimicCustomBountyNormalSel`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMimicCustomBounty_normal`.
- **Reached from:**
  - [UAFMimicCustomBountyGoBackSel](UAFMimicCustomBountyGoBackSel.md) (option: "Request to investigate the unknown contact")

## Conditions and variables checked

```
$option == UAFMimicCustomBounty_normal
```

Variables / flags checked: `$option`

Variables / flags set:

```
$UAFMimicCustomBounty_difficulty = NORMAL 15
```

## Text shown

> "The Automata Intelligence Command has detected the first sighting of an unknown contact in the following sectors, away from known civilizations."
>
> Crow shows a holovid of blurry shapes and imaging-ghosts. "They managed to lose the recon elements trailing them. As AINTCOM's assets are currently needed elsewhere, we’re unable to maintain surveillance and confirm its nature. Your job is to pick up the trail and make sure this is nothing new."
>
> "Discover the nature of this anomaly and act accordingly to the situation. If they turn out to be what I initially suspected, feel free to defend yourself with extreme prejudice."

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireBest UAFMimicCustomBountyShowBounty` → [UAFMimicCustomBountyShowBounty](UAFMimicCustomBountyShowBounty.md)

## Full script

```
$UAFMimicCustomBounty_difficulty = NORMAL 15
FireBest UAFMimicCustomBountyShowBounty
```
