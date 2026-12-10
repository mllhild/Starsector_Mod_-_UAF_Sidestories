# UAFNiaChatResponseWelcoming

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 726 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaChatResponseWelcoming`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNS_Converse`.
- **Reached from:**
  - [VNSectorChatInd](VNSectorChatInd.md) (option: "<Chat>")

## Conditions and variables checked

```
$option == UAF_VNS_Converse score:100
$id == uaf_niaauroria
UAFRelationCheck ">" 24
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> "Hello Captain $playerName. How are you faring these days?"
> OR
> "I really need a long vacation..."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
