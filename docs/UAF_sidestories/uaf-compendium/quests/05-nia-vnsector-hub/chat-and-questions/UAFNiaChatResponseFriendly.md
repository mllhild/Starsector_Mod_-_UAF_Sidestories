# UAFNiaChatResponseFriendly

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 727 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaChatResponseFriendly`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNS_Converse`.
- **Reached from:**
  - [VNSectorChatInd](VNSectorChatInd.md) (option: "<Chat>")

## Conditions and variables checked

```
$option == UAF_VNS_Converse score:100
$id == uaf_niaauroria
UAFRelationCheck ">" 49
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> "There was a ruckus at the starport last week. It was about the smuggled choco-lava cake and various confectionaries."
>
> She furrows her brows.
>
> "Seriously... These smugglers needs to be more subtle, all they do is to increase my workload."
> OR
> "Always be prepared for whatever the situation may throw at you. Stay sharp captain."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
