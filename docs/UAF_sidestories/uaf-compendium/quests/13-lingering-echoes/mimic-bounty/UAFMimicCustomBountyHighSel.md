# UAFMimicCustomBountyHighSel

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Mimic bounty docket · rules.csv row 1706 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMimicCustomBountyHighSel`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMimicCustomBounty_high`.
- **Reached from:**
  - [UAFMimicCustomBountyGoBackSel](UAFMimicCustomBountyGoBackSel.md) (option: "Ask about the predatory entity")

## Conditions and variables checked

```
$option == UAFMimicCustomBounty_high
```

Variables / flags checked: `$option`

Variables / flags set:

```
$UAFMimicCustomBounty_difficulty = HIGH 25
```

## Text shown

> "We have a situation. Some kind of entity is engaging surveyors on the fringes of the sector. Damages are confirmed, so it needs to be dealt with immediately."
>
> The usually tired man seems more haggard than usual. Crow continues, "However, we have no active or pending missions in that area. Empress’ forces are already stretched thin and she is unable to spare any recon elements beyond our controlled space at this time, so we need you to investigate with utmost caution."
>
> "Whatever they're up to, High Command doesn't want the hostile contact to endanger anyone anymore. Furthermore, we have enough evidence to support that it could be the Mimics due to the force's unique quirks based on their behavior and movements."

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireBest UAFMimicCustomBountyShowBounty` → [UAFMimicCustomBountyShowBounty](UAFMimicCustomBountyShowBounty.md)

## Full script

```
$UAFMimicCustomBounty_difficulty = HIGH 25
FireBest UAFMimicCustomBountyShowBounty
```
