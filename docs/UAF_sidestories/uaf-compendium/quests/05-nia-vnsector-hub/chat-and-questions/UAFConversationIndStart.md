# UAFConversationIndStart

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 690 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFConversationIndStart`

## How it starts / trigger

- **Trigger:** `PopulateOptions`
- Fired by the game or the mod's Java code whenever `PopulateOptions` runs and the conditions below are true.

## Conditions and variables checked

```
$isPerson
UAFVN isEnabled
```

Variables / flags checked: `$isPerson`

Condition commands: `UAFVN`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

- **"Try to spark a conversation with $personFirstName"** (`VNS_Setup_IND`)
  - Leads to: [UAFConversationStart](UAFConversationStart.md)
  - Availability: always shown

## Full script

```
(empty)
```
