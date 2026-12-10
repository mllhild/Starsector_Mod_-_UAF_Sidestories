# UAFAlexandraGiftItem1Gifted

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Gifting (Alexandra, Inari, Queen, Roboqueen, Nia) · rules.csv row 748 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraGiftItem1Gifted`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAlexandraOre`.
- **Reached from:**
  - [UAFAlexandraGiftItem1](UAFAlexandraGiftItem1.md) (option: ""I would like to donate some Ores."")

## Conditions and variables checked

```
$option == UAFAlexandraOre
PlayerHasCargo ore 10
```

Variables / flags checked: `$option`

Condition commands: `PlayerHasCargo`

Variables / flags set:

```
$AlexandraGifted = true 5
```

## Text shown

> Alexandra smiles and happily accept your donation offer, one of the bodyguard offers his help to unload the donated cargo over to Nur main ore storage.
>
> "Thank you for your donation. I'll be expecting more donations in the future!" She chuckles.

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
$AlexandraGifted = true 5
AddRemoveCommodity ore -10 true
AddRemoveCommodity credits 2500
AdjustRepActivePerson FRIENDLY 2
```
