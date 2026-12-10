# UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntro

_Quest line: Project Lynx upgrades and final mission · rules.csv row 681 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntro`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLynxUpgradeLevelFinalReturnIntro`.
- **Reached from:**
  - [UAFNiaLynxUpgradeLevelFinalReturnToVermilionPopulate](UAFNiaLynxUpgradeLevelFinalReturnToVermilionPopulate.md) (option: "Inform Nia about the aftermath of the manhunt")

## Conditions and variables checked

```
$option == UAFLynxUpgradeLevelFinalReturnIntro
```

Variables / flags checked: `$option`

## Text shown

> "I see. So, you managed to retrieve the stolen data and documents. Excellent work, captain." You send the documents and devices safely secured within a physical storage unit to Nia Aurora under heavy guard. After a few moments, they arrive in her office.
>
> After carefully reviewing and verifying each of the contents, she lets out a sigh of relief. "I'm glad that everything remained intact, including the Project Lynx data. With this, we can finally complete its final systems."

## Images shown

_No image change._

## Player options

- **""Do I need to do anything else?""** (`UAFLynxUpgradeLevelFinalReturnIntroCont`)
  - Leads to: [UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont](UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont.md)
  - Availability: always shown

## Full script

```
(empty)
```
