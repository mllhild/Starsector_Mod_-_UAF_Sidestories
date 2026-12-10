# UAFQueenAskingPermitDone

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1208 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenAskingPermitDone`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFQueenAskDone`.
- **Reached from:**
  - [UAFQueenAskingPermit](UAFQueenAskingPermit.md) (option: "Nevermind")
  - [UAFQueenAskingPermitIce](UAFQueenAskingPermitIce.md) (option: "Nevermind")
  - [UAFQueenAskingPermitIceResponse](UAFQueenAskingPermitIceResponse.md) (option: "Express your grattitude and leave her to enjoy the ice cream.")

## Conditions and variables checked

```
$option == UAFQueenAskDone
```

Variables / flags checked: `$option`

## Text shown

_No text._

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
