# UAFAlexandraGiftItem3Gifted_1

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Gifting (Alexandra, Inari, Queen, Roboqueen, Nia) · rules.csv row 752 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraGiftItem3Gifted_1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAlexandraSnack`.
- **Reached from:**
  - [UAFAlexandraGiftItem3](UAFAlexandraGiftItem3.md) (option: ""I have a snack package for you"")

## Conditions and variables checked

```
$option == UAFAlexandraSnack
PlayerHasCargo uaf_bakery_choco_lava 500
PlayerHasCargo uaf_bakery_product_2 200
!$AlexandraSnackGiftedFirstTime
```

Variables / flags checked: `$AlexandraSnackGiftedFirstTime`, `$option`

Condition commands: `PlayerHasCargo`

Variables / flags set:

```
$AlexandraSnackGifted = true 90
$AlexandraSnackGiftedFirstTime = true
$AlexandraGifted = true 5
```

## Text shown

> "So, you do really went out of your way to get us these packages?" She lets out a hearty laugh, her bodyguards behind her moves closer and about to check on her before she gave them the hand sign to stand back.
>
> "You are quite interesting, indeed..." Stares at you sharply yet with warm smile.

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
FireAll PopulateOptions
$AlexandraSnackGifted = true 90
$AlexandraSnackGiftedFirstTime = true
$AlexandraGifted = true 5
AdjustRepActivePerson FRIENDLY 10
AddRemoveCommodity uaf_bakery_choco_lava -500 true
AddRemoveCommodity uaf_bakery_product_2 -200 true
```
