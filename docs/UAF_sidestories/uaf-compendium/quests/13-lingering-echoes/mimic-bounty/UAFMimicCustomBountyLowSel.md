# UAFMimicCustomBountyLowSel

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Mimic bounty docket · rules.csv row 1708 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMimicCustomBountyLowSel`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMimicCustomBounty_low`.
- **Reached from:**
  - [UAFMimicCustomBountyGoBackSel](UAFMimicCustomBountyGoBackSel.md) (option: "Inquire about the suspicious target")

## Conditions and variables checked

```
$option == UAFMimicCustomBounty_low
```

Variables / flags checked: `$option`

Variables / flags set:

```
$UAFMimicCustomBounty_difficulty = LOW 5
```

## Text shown

> "Vice Admiral Persephone from Strategic Command has reported the presence of a wandering fleet that bears Auroran signatures and failed to respond to their repeated hails."
>
> You nod, suspecting it might be related to the Mimics. Crow continues, "We were lucky to detect this one early before it could develop into something more dangerous. So we need you to investigate before it could potentially affect anyone that unknowingly comes within its vicinity."
>
> "Verify their identity. If they are Mimics, have your men analyze them and record any data that might be useful."

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireBest UAFMimicCustomBountyShowBounty` → [UAFMimicCustomBountyShowBounty](UAFMimicCustomBountyShowBounty.md)

## Full script

```
$UAFMimicCustomBounty_difficulty = LOW 5
FireBest UAFMimicCustomBountyShowBounty
```
