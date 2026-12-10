# UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont1

_Quest line: Project Lynx upgrades and final mission · rules.csv row 683 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLynxUpgradeLevelFinalReturnIntroCont1`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont](UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont.md) (option: ""So, the last upgrade can be done right now?"")

## Conditions and variables checked

```
$option == UAFLynxUpgradeLevelFinalReturnIntroCont1
```

Variables / flags checked: `$option`

## Text shown

> "Yes. I'm doing the final checks and removing any possible margin of error as we speak. Give me a moment and I'll have this done." Nia stands up, moving to her other desk; she begins typing rapidly at her console. You can hear her mumbling to herself as she codes.
>
> Not long after, she returns to your screen. "It's done! Allow me to introduce the defining feature of the Lynx and its last capability, the Cosmo Grazer!" The hologram of the Lynx spins and expands, allowing you to zoom in towards its center. Detailed information about the ability flashes on your screen.

## Images shown

_No image change._

## Player options

- **"Read the information"** (`UAFLynxUpgradeLevelFinalReturnIntroCont2`)
  - Leads to: [UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont2](UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont2.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "Cosmo Grazer"
```
