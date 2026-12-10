# UAFQueenNotBusy

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1185 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenNotBusy`

## How it starts / trigger

- **Trigger:** `BusyCheck`
- **Reached from:**
  - [UAFQueenGateOK](UAFQueenGateOK.md) (script: "FireBest BusyCheck")

## Conditions and variables checked

```
!$global.isQueenBusy
$player.metUAFQueen
```

Variables / flags checked: `$global.isQueenBusy`, `$player.metUAFQueen`

## Text shown

> You knocked on the door three times and waited until a voice from within broke the silence. 
>
> "Ingress." The Permaisuri sang in sync with the door's locks as it clicked open, allowing you to step into the office once more. The Permaisuri greeted you with a shining smile and set her pen down. You caught a spark of warm delight in her eyes that didn't match up to any picture you can find of her online, but it didn't last long enough for you to interpret its meaning. "Hello again, $playerName~ How are you today? Is there something the Federation and I can do for you?"

## Images shown

- Portrait of `(active person)`

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
ShowPersonVisual
FireAll PopulateOptions
```
