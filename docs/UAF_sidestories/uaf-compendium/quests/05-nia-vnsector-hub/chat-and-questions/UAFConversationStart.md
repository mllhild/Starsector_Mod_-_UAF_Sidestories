# UAFConversationStart

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 691 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFConversationStart`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `VNS_Setup_IND`.
- **Reached from:**
  - [UAFConversationIndStart](UAFConversationIndStart.md) (option: "Try to spark a conversation with $personFirstName")

## Conditions and variables checked

```
$option == VNS_Setup_IND
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll UAF_PopulateVNSector` (generic/shared menu trigger)

## Full script

```
FireAll UAF_PopulateVNSector
```
