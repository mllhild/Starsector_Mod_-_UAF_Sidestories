# UAFNiaGiftItem1Gifted

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 734 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaGiftItem1Gifted`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaCake`.
- **Reached from:**
  - [UAFNiaGiftItem1](UAFNiaGiftItem1.md) (option: ""Would you like a cake I brought from New Aurora?"")

## Conditions and variables checked

```
$option == UAFNiaCake
PlayerHasCargo uaf_bakery_choco_lava
```

Variables / flags checked: `$option`

Condition commands: `PlayerHasCargo`

Variables / flags set:

```
$NiaGifted = true 5
```

## Text shown

> Upon hearing your offer, a basket appears below the monitor for you to put the goods in. After you put it in, the cake is now arrived to Nia as she inspects it closely.
>
> "Ah, this is the authentic choco-lava cake, this is so nostalgic, I really miss my home now" Nia smiles happily as she unwrap the choco lava box, quickly taking a bite from the cake like a little girl enjoying her cakes.

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
$NiaGifted = true 5
#AddPotentialContact
UAFAddContactv2 uaf_niaauroria
AdjustRepActivePerson FAVORABLE 10
AddRemoveCommodity uaf_bakery_choco_lava -1 true
```
