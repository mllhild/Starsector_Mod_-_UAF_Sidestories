# UAFMysteriousKittenChaseEndStartBuildingNia

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 579 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseEndStartBuildingNia`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenStrangeBuildingNia`.
- **Reached from:**
  - [UAFMysteriousKittenChaseEndStartBuilding](UAFMysteriousKittenChaseEndStartBuilding.md) (option: ""...Nia Aurora?"")

## Conditions and variables checked

```
$option == UAFMysteriousKittenStrangeBuildingNia
```

Variables / flags checked: `$option`

## Text shown

> She looks in your direction after hearing your voice. She gives you a complicated expression, before smiling at you as usual. Nia starts walking up to your direction. "I did not expect to see you here of all places, captain. Do you happen to be lost?" she asks, pleasantly.

## Images shown

- Conversation with (portrait) `uaf_niaauroria`

## Player options

- **"Explain that you are chasing a kitten"** (`UAFMysteriousKittenStrangeBuildingNiaMeetAnswer`)
  - Leads to: [UAFMysteriousKittenChaseEndStartBuildingNiaAsk](UAFMysteriousKittenChaseEndStartBuildingNiaAsk.md)
  - Availability: always shown

## Full script

```
BeginConversation uaf_niaauroria true true
```
