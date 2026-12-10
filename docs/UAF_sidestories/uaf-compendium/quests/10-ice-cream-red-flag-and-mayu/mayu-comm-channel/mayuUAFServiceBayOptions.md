# mayuUAFServiceBayOptions

_Quest line: Ice Cream Red Flag event and Mayu / Mayu comm channel and Orbital Works services · rules.csv row 1323 · [back to chart](README.md)_

## Event name (rules.csv id)

`mayuUAFServiceBayOptions`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFServiceBayOption`.
- **Reached from:**
  - [mayuUAFServiceBay](mayuUAFServiceBay.md) (option: "Gain access to Nova Drive Yards Service Bay")
  - [mayuUAFServiceBaySmodOptionSelectRemoverContinue](mayuUAFServiceBaySmodOptionSelectRemoverContinue.md) (option: ""That's great!"")
  - [mayuUAFServiceBaySmodOptionSelectRemoverNotEnoughContinue](mayuUAFServiceBaySmodOptionSelectRemoverNotEnoughContinue.md) (option: "Continue")
  - [mayuUAFServiceBayDmodOptionSelectRemoverContinue](mayuUAFServiceBayDmodOptionSelectRemoverContinue.md) (option: ""That's great, thanks!"")
  - [mayuUAFServiceBayDmodOptionSelectRemoverNotEnoughContinue](mayuUAFServiceBayDmodOptionSelectRemoverNotEnoughContinue.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFServiceBayOption
```

Variables / flags checked: `$option`

## Text shown

> "Okay then. So, what can I do for your starships?"
> OR
> "Alright, what do you want me to do?"
> OR
> "Well then, what will it be?"

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

- **"Select a ship for S-mod removal"** (`UAFRemoverOptionSmod`)
  - Leads to: [mayuUAFServiceBaySmodOptionSelector](mayuUAFServiceBaySmodOptionSelector.md)
  - Availability:
    - set disabled by [mayuSmodService_disableOptionNoSmod](mayuSmodService_disableOptionNoSmod.md) when `!UAFOrbitalWorksService UAFhasValidSmodShips`
    - tooltip: "Your fleet doesn't have any S-mod."
- **"Select a ship for D-mod removal"** (`UAFRemoverOptionDmod`)
  - Leads to: [mayuUAFServiceBayDmodOptionSelector](mayuUAFServiceBayDmodOptionSelector.md)
  - Availability:
    - set disabled by [mayuDmodService_disableOptionNoDmod](mayuDmodService_disableOptionNoDmod.md) when `!UAFOrbitalWorksService UAFhasValidDmodShips`
    - tooltip: "Your fleet doesn't have any D-mod."
- **""I want to know how it works.""** (`UAFServiceBayInfo`)
  - Leads to: [mayuUAFServiceBayOptionsInformation](mayuUAFServiceBayOptionsInformation.md)
  - Availability: always shown
- **""Nothing. I changed my mind.""** (`UAFRemoverOptionESC`)
  - Leads to: [mayuUAFServiceBayOptionsNevermind](mayuUAFServiceBayOptionsNevermind.md)
  - Availability: always shown

Also runs: `FireBest UAFDisableIfPlayerHasNoValidSmodShips` → [mayuSmodService_disableOptionNoSmod](mayuSmodService_disableOptionNoSmod.md), `FireBest UAFDisableIfPlayerHasNoValidDmodShips` → [mayuDmodService_disableOptionNoDmod](mayuDmodService_disableOptionNoDmod.md)

## Full script

```
UAFOrbitalWorksService UAFTimesUsed
FireBest UAFDisableIfPlayerHasNoValidSmodShips
FireBest UAFDisableIfPlayerHasNoValidDmodShips
SetShortcut UAFRemoverOptionESC "ESCAPE"
#UAFModularSFXPlayer uaf_orbitalworks_menu_open
```
