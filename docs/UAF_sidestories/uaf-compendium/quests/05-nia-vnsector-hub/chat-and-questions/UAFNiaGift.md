# UAFNiaGift

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 732 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaGift`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `NiaGift`.
- **Reached from:**
  - [UAFNiaOfferGiftInd](UAFNiaOfferGiftInd.md) (option: "Offer gifts to Nia Aurora")

## Conditions and variables checked

```
$id == uaf_niaauroria
$option == NiaGift
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "What is it?"
> OR
> "What do you want?"

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll NiaAvailableGiftOptions` → [UAFNiaGiftItem1](UAFNiaGiftItem1.md), [UAFNiaGiftItem2](UAFNiaGiftItem2.md), [UAFNiaGiftItem3](UAFNiaGiftItem3.md), [UAFNiaGiftNevermind](UAFNiaGiftNevermind.md)

## Full script

```
FireAll NiaAvailableGiftOptions
```
