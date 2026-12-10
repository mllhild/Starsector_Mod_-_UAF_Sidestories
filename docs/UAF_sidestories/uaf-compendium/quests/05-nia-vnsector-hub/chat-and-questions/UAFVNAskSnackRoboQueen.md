# UAFVNAskSnackRoboQueen

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 716 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFVNAskSnackRoboQueen`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFVNAskSnackOption`.
- **Reached from:**
  - [UAFVNAskSnackInd](UAFVNAskSnackInd.md) (option: ""What's your favourite snack?"")

## Conditions and variables checked

```
$option == UAFVNAskSnackOption
$id == uaf_roboqueen
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "What a strange inquiry. This unit does not require any consumable or external power source to function." She pivots to observe you directly. From behind her opaque visor, it was impossible to discern whether she was merely addressing you, or analyzing your every move against some omniscient database.
>
> "However, my fellow bio-colleagues in AED's Research Division at the Naval Headquarters surely would appreciate some delicious gifts from New Aurora. Approximately 800 boxes of pretzels and croissants are required. Do this and your standing with me will improve, slightly." AER-1A dragged one of her myriad holo-displays to her side. It showed information about the items in question and where on Aurora you could find them.

## Images shown

_No image change._

## Player options

- **""Thank you for your time.""** (`UAFVNBackOption`)
  - Leads to: [UAFVNBack](UAFVNBack.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "800"
```
