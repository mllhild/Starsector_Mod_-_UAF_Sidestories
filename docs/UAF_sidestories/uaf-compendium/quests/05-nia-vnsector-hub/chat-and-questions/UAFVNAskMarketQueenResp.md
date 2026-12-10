# UAFVNAskMarketQueenResp

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 705 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFVNAskMarketQueenResp`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFVNAskQueenMarketOption`.
- **Reached from:**
  - [UAFVNAskMarketQueenInd](UAFVNAskMarketQueenInd.md) (option: ""How to gain access to November Auxillary?"")

## Conditions and variables checked

```
$option == UAFVNAskQueenMarketOption
$id == uaf_queen
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "I see you'd like to gain access to the November Surplus Logistics Hub. I think it would be in our best interest if we change topic for now and come back to it later when you have a greater standing with our Federation." she said and smiled. 
>
> You get the idea that you should improve your relation with the Permaisuri and earn her trust for now, maybe she'll tell you more later.

## Images shown

_No image change._

## Player options

- **""I see, thanks!""** (`UAFVNBackOption`)
  - Leads to: [UAFVNBack](UAFVNBack.md)
  - Availability: always shown

## Full script

```
(empty)
```
