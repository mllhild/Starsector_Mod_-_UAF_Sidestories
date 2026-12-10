# UAFAlexandraAcceptTutorialMissionCont

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Conversation and tutorial delivery mission · rules.csv row 921 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraAcceptTutorialMissionCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `AlexandraPickupTutorialMissionCont`.
- **Reached from:**
  - [UAFAlexandraAcceptTutorialMission](UAFAlexandraAcceptTutorialMission.md) (option: "Ask for more details")

## Conditions and variables checked

```
$option == AlexandraPickupTutorialMissionCont
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFAlexandraDeliverToMarket = true
```

## Text shown

> "I need you to deliver 500 ores and 500 transplutonic ores to $uaf_delivery_target located at $uaf_delivery_target_system within 60 days. This delivery is ahead of its schedule due to certain... bureaucratic debacle." She let out a sigh.
>
> Alexandra taps her TriPad. "I will also lend you a spare freighter from our dockyards, in the event that your fleet isn't capable of carrying this amount of materials." She then crosses her arms. "Captain, do remember that this is not a freebie and you must return the freighter alongside with the cargo."
>
> "Anyway, I believe this job is quite easy, even for a greenhorn captain. I hope you don't fail this job."

## Images shown

_No image change._

## Player options

- **""Yes, I'll be on my way.""** (`cutCommLinkPolite`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
SetTextHighlights 500 500 $global.uaf_delivery_target $global.uaf_delivery_target_system 60 "that this is not a freebie and you must return the freighter alongside with the cargo"
AddPotentialContact
AddCommodity ore 500
AddCommodity rare_ore 500
UAFAlexandraTutorialMissionCMD lendMiyoJuliet
$global.UAFAlexandraDeliverToMarket = true
```
