# UAFNiaChatResponseCooperative

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 728 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaChatResponseCooperative`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNS_Converse`.
- **Reached from:**
  - [VNSectorChatInd](VNSectorChatInd.md) (option: "<Chat>")

## Conditions and variables checked

```
$option == UAF_VNS_Converse score:100
$id == uaf_niaauroria
UAFRelationCheck ">" 75
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> "How's it going Captain $playerName? I hope you are doing fine."
> OR
> "I am very thankful to your contributions to UAF. I honestly wish that your relationship with us will remain steadfast and unending."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
