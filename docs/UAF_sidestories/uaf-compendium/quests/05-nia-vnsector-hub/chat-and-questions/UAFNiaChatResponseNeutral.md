# UAFNiaChatResponseNeutral

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 724 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaChatResponseNeutral`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNS_Converse`.
- **Reached from:**
  - [VNSectorChatInd](VNSectorChatInd.md) (option: "<Chat>")

## Conditions and variables checked

```
$option == UAF_VNS_Converse score:100
$id == uaf_niaauroria
UAFRelationCheck ">" 0
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> "Unfortunately, I don't have the luxury of time for an idle chatter like this."
> OR
> "I'd rather discuss your future work prospects under UAF rather than wasting time for nonsense."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
