# UAFNiaLynxUpgradeLevelFinalIntroCont3

_Quest line: Project Lynx upgrades and final mission · rules.csv row 665 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelFinalIntroCont3`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaLynxUpgradeStageFinalIntroCont3`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelFinalIntroCont2](UAFNiaLynxUpgradeLevelFinalIntroCont2.md) (option: ""Alright, I'll hunt him down. Tell me his location."")

## Conditions and variables checked

```
$option == UAFNiaLynxUpgradeStageFinalIntroCont3
```

Variables / flags checked: `$option`

## Text shown

> Nia's face brightens slightly. "Very good." Nia taps her console again, eager to send you on your way. The starmap of Caeli flashes up on your screen. "His runaway fleet was last spotted in the Caeli star system. We assume that he is going to rendezvous with pirate contacts in Los Scrapyard, orbiting Atropos, an icy, rocky planet that is skirting the outermost fringe of the system." 
>
> "It matters not if he is alive or dead. Or better yet, leave him dead so long as you recover the data from him. Do be advised that not only Project Lynx but several other important research and Federation security documents are at stake here. So, please, stop him at all costs."

## Images shown

_No image change._

## Player options

- **""Got it, I'll be on my way.""** (`UAFNiaLynxUpgradeStageFinalIntroCont4`)
  - Leads to: [UAFNiaLynxUpgradeLevelFinalIntroCont4](UAFNiaLynxUpgradeLevelFinalIntroCont4.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "Los Scrapyard"
BeginMission UAFProjectLynxMissionUpgradeThree
```
