# UAFDefaultInariFirstGreetingCont4

_Quest line: Inari conversations · rules.csv row 887 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultInariFirstGreetingCont4`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `InariGreetingCont4`.
- **Reached from:**
  - [UAFDefaultInariFirstGreetingCont3](UAFDefaultInariFirstGreetingCont3.md) (option: "Continue")

## Conditions and variables checked

```
$option == InariGreetingCont4
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.metUAFInari = true
```

## Text shown

> "It took us years to elevate this station to the paradise we live in now and the queen has chosen my family to be the governors who guide these people like the northern star in the night sky. This responsibility now rests upon my shoulders and I shall be certain that my people's lives here are comfortable ones."
>
> After sharing her perception on the matter, she turns to you and gives a small chuckle. "My apologies Captain.~ I will say, I do envy your freedom to choose for yourself out there, venturing among the stars." She quickly tidies up her uniform before sitting back down. "Now, let us discuss more pressing matters."

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger), `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
$player.metUAFInari = true
FireAll PopulateOptions
AddPotentialContact
FireAll PopulateOptions
```
