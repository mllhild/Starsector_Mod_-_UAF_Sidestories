# UAFFavoniusIceCreamRedFlagEventCallout

_Quest line: Ice Cream Red Flag event and Mayu / Favonius ice cream / Red Flag event · rules.csv row 1268 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusIceCreamRedFlagEventCallout`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `FavoniusRedFlagEventCallHimOut`.
- **Reached from:**
  - [UAFFavoniusIceCreamRedFlagEventChoice](UAFFavoniusIceCreamRedFlagEventChoice.md) (option: ""Hey, don't cut the line."")

## Conditions and variables checked

```
$option == FavoniusRedFlagEventCallHimOut
```

Variables / flags checked: `$option`

## Text shown

> The man whirls, eyes bloodshot, before grabbing your collar. "You got a problem, punk?" he snarls. A hush falls. The crowd, once a patient line, disperses with startling speed.
>
> You're suddenly alone in a wide circle, the man's grip tight on your shirt. His eyes are burning with anger as he glares at you. You weren't really expecting things to get this interesting this quickly. Maybe you should have expected this since Favonius welcomes all sorts of people.

## Images shown

_No image change._

## Player options

- **"Push him away"** (`FavoniusRedFlagEventCallHimOutCont`)
  - Leads to: [UAFFavoniusIceCreamRedFlagEventCalloutCont](UAFFavoniusIceCreamRedFlagEventCalloutCont.md)
  - Availability: always shown

## Full script

```
(empty)
```
