# UAFAlexandraDeclineTutorialMissionComplete

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Conversation and tutorial delivery mission · rules.csv row 927 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraDeclineTutorialMissionComplete`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `AlexandraPickupTutorialDelivered`.
- **Reached from:**
  - [UAFAlexandraDeclineTutorialMissionTargetMarketDockOptions](UAFAlexandraDeclineTutorialMissionTargetMarketDockOptions.md) (option: "Deliver it now")

## Conditions and variables checked

```
$option == AlexandraPickupTutorialDelivered
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFAlexandraDeliveryComplete = true
```

## Text shown

> Port security officers supervise as the cargo is offloaded, scanners passing methodically over every container while clerks verify the manifest according to their protocols.
>
> Satisfied, they seal the shipment and have it escorted deeper into the station. Moments later, the portmaster arrives in person, offers a firm handshake, and signs the digital confirmation of receipt.
>
> Without further ceremony, the portmaster excuses themself and leaves.

## Images shown

_No image change._

## Player options

- **"Continue"** (`AlexandraPickupTutorialDeliveredExit`)
  - Leads to: [UAFAlexandraDeclineTutorialMissionCompleteEnd](UAFAlexandraDeclineTutorialMissionCompleteEnd.md)
  - Availability: always shown

## Full script

```
$global.UAFAlexandraDeliveryComplete = true
Call $global.UAFAlexandraTutorialDeliveryMission updateStage
RemoveCommodity ore $oresReqAlexandraTutorialDelivery
RemoveCommodity rare_ore $rareoresReqAlexandraTutorialDelivery
RemoveShipWithId UAF_Alexandra_MiyoJuliet
AddCredits 40000
UAFAlexandraTutorialMissionCMD addKeycardPoints
```
