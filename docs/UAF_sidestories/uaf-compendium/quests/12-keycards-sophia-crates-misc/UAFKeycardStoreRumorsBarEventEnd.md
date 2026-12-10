# UAFKeycardStoreRumorsBarEventEnd

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1552 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFKeycardStoreRumorsBarEventEnd`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFKeycardStoreRumorsEnd`.
- **Reached from:**
  - [UAFKeycardStoreRumorsBarEventCont](UAFKeycardStoreRumorsBarEventCont.md) (option: "Keep listening")

## Conditions and variables checked

```
$option == UAFKeycardStoreRumorsEnd
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFKeycardStoreRumors = true
```

## Text shown

> The second man bursts out laughing. "Hah! I didn't know you were into Neukos. If your previous wife heard this, she would make your head roll!"
>
> "Perish the thought. There's a reason why I left that luddite. Anyway, shall we go and check it out?" After having their fill of alcohol and stories, the rowdy trio leaves the bar.

Extra text added by script:

```
AddTextSmall "Favonius. Is the store truly worth a visit?" good
```

## Images shown

_No image change._

## Player options

- **"Return to the bar"** (`backToBar`)
  - Leads to: no rule in rules.csv (handled by Java code or the base game)
  - Availability: always shown

## Full script

```
$global.UAFKeycardStoreRumors = true
AddTextSmall "Favonius. Is the store truly worth a visit?" good
```
