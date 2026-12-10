# UAFKeycardStoreRumorsBarEventCont

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1551 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFKeycardStoreRumorsBarEventCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFKeycardStoreRumorsCont`.
- **Reached from:**
  - [UAFKeycardStoreRumorsBarEventStart](UAFKeycardStoreRumorsBarEventStart.md) (option: "Continue listening")

## Conditions and variables checked

```
$option == UAFKeycardStoreRumorsCont
```

Variables / flags checked: `$option`

## Text shown

> He continues, "The trading zone doesn't accept standard sector credits. They only do transactions if you have Confectionery Coins."
>
> A third man interjects with a question, "Coins? What do you mean? What kind of coins? How do we get them?"
>
> "Who knows? Haven't been there yet. All I know is that the store is being managed by a Neuko android. I heard she's really cute!"

## Images shown

_No image change._

## Player options

- **"Keep listening"** (`UAFKeycardStoreRumorsEnd`)
  - Leads to: [UAFKeycardStoreRumorsBarEventEnd](UAFKeycardStoreRumorsBarEventEnd.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "Confectionery Coins" "Neuko"
```
