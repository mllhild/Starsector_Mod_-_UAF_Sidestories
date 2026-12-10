# UAFNiaChatResponseFavorable

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 725 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaChatResponseFavorable`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNS_Converse`.
- **Reached from:**
  - [VNSectorChatInd](VNSectorChatInd.md) (option: "<Chat>")

## Conditions and variables checked

```
$option == UAF_VNS_Converse score:100
$id == uaf_niaauroria
UAFRelationCheck ">" 9
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> "Ah, Captain $playerName. Did you know that the best bakeries in the system are located at New Auroria?"
> OR
> "I have too many paperworks to accomplish every single day. A cup of dark roasted coffee is my only solace."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
