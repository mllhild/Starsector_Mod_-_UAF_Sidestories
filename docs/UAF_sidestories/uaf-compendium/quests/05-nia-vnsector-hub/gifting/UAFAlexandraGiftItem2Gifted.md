# UAFAlexandraGiftItem2Gifted

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Gifting (Alexandra, Inari, Queen, Roboqueen, Nia) · rules.csv row 750 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraGiftItem2Gifted`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAlexandraRareOre`.
- **Reached from:**
  - [UAFAlexandraGiftItem2](UAFAlexandraGiftItem2.md) (option: ""I would like to donate some Transplutonic Ores."")

## Conditions and variables checked

```
$option == UAFAlexandraRareOre
PlayerHasCargo rare_ore 5
```

Variables / flags checked: `$option`

Condition commands: `PlayerHasCargo`

Variables / flags set:

```
$AlexandraGifted = true 5
```

## Text shown

> Alexandra smiles and happily accept your donation offer. "This is a transplutonic ore, rare among this galaxy, such an exquisite"
>
> Alexandra took a handful of ores, inspecting it from every sides. After she seems to be satisfied with the ore, she order a handful of her bodyguards to help unloading the donated cargo over to Nur main ore storage.

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
$AlexandraGifted = true 5
AddRemoveCommodity rare_ore -5 true
AddRemoveCommodity credits 5000
AdjustRepActivePerson FRIENDLY 5
```
