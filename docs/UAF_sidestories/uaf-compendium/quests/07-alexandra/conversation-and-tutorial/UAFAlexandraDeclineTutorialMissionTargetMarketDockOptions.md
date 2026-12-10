# UAFAlexandraDeclineTutorialMissionTargetMarketDockOptions

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Conversation and tutorial delivery mission · rules.csv row 926 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraDeclineTutorialMissionTargetMarketDockOptions`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `AlexandraPickupTutorialDeliveryOption`.
- **Reached from:**
  - [UAFAlexandraDeclineTutorialMissionTargetMarketDock](UAFAlexandraDeclineTutorialMissionTargetMarketDock.md) (option: "Visit the port for the delivery mission")

## Conditions and variables checked

```
$option == AlexandraPickupTutorialDeliveryOption
```

Variables / flags checked: `$option`

Variables / flags set:

```
$oresReqAlexandraTutorialDelivery= 500 0
$rareoresReqAlexandraTutorialDelivery = 500 0
```

## Text shown

> At the port authority office, your transponder ID matches a flagged logistics contract filed by Alexandra Yamato. The staff are already aware of the incoming shipment — and of the loaned freighter assigned to it.
>
> If you are carrying the requested materials, you may transfer the cargo and return the vessel now to complete the delivery.

Extra text added by script:

```
AddTextSmall "The UAFS Tsubame must be returned to the port authorities." highlight
```

## Images shown

_No image change._

## Player options

- **"Deliver it now"** (`AlexandraPickupTutorialDelivered`)
  - Leads to: [UAFAlexandraDeclineTutorialMissionComplete](UAFAlexandraDeclineTutorialMissionComplete.md)
  - Availability:
    - set disabled by [UAFAlexandraDeclineTutorialMissionCheckHasLoanedFreighter](UAFAlexandraDeclineTutorialMissionCheckHasLoanedFreighter.md) when `!PlayerFleetHasShipWithId UAF_Alexandra_MiyoJuliet`
    - set disabled by [UAFAlexandraDeclineTutorialMissionDisableOption](UAFAlexandraDeclineTutorialMissionDisableOption.md) when `!$canProvideMaterialsForAlexandraTutorialDelivery`
    - tooltip: "To complete the delivery mission, you must have the UAFS Tsubame in your fleet."
    - tooltip: "You lack the materials for this delivery."
- **"Deliver it later"** (`AlexandraPickupTutorialDeliveredCantYet`)
  - Leads to: [UAFAlexandraDeclineTutorialMissionLater](UAFAlexandraDeclineTutorialMissionLater.md)
  - Availability: always shown

Also runs: `FireBest UAFAlexandraTutorialDeliveryMissionHasMaterialsCheck` → [UAFAlexandraDeclineTutorialMissionCheckCanAfford](UAFAlexandraDeclineTutorialMissionCheckCanAfford.md), `FireBest UAFAlexandraTutorialDeliveryMissionDisableOptionIfNeeded` → [UAFAlexandraDeclineTutorialMissionDisableOption](UAFAlexandraDeclineTutorialMissionDisableOption.md), `FireBest UAFAlexandraTutorialDeliveryMissionHasTsubame` → [UAFAlexandraDeclineTutorialMissionCheckHasLoanedFreighter](UAFAlexandraDeclineTutorialMissionCheckHasLoanedFreighter.md)

## Full script

```
$oresReqAlexandraTutorialDelivery= 500 0
$rareoresReqAlexandraTutorialDelivery = 500 0
ShowResCost ore $oresReqAlexandraTutorialDelivery true rare_ore $rareoresReqAlexandraTutorialDelivery true

FireBest UAFAlexandraTutorialDeliveryMissionHasMaterialsCheck
FireBest UAFAlexandraTutorialDeliveryMissionDisableOptionIfNeeded
FireBest UAFAlexandraTutorialDeliveryMissionHasTsubame

AddTextSmall "The UAFS Tsubame must be returned to the port authorities." highlight
```
