# UAFFavoniusIceCreamRedFlagEventConverges

_Quest line: Ice Cream Red Flag event and Mayu / Favonius ice cream / Red Flag event · rules.csv row 1272 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusIceCreamRedFlagEventConverges`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `FavoniusRedFlagEventCallHimOutConverge`.
- **Reached from:**
  - [UAFFavoniusIceCreamRedFlagEventCalloutCont](UAFFavoniusIceCreamRedFlagEventCalloutCont.md) (option: "Continue")
  - [UAFFavoniusIceCreamRedFlagEventPeacefulChoice](UAFFavoniusIceCreamRedFlagEventPeacefulChoice.md) (option: "Continue")

## Conditions and variables checked

```
$option == FavoniusRedFlagEventCallHimOutConverge
```

Variables / flags checked: `$option`

## Text shown

> "Please cease this immediately." The voice cuts through the air, crisp and clear. Both you and the enraged man pause, turning towards the speaker. "Who the hell are you?" he snarls. "Butt out, lady!"
>
> The woman, cool and unfazed, walks directly toward him. "You're disrupting the peace. Stop, or I'll call security."

## Images shown

- Conversation with (portrait) `uaf_mayu` → `graphics/portraits/uaf_sup_mayu_128.png`
- Sound/music: `UAFScenePlayBGM mei_yu_theme`

## Player options

- **""!?""** (`FavoniusRedFlagEventOutConvergeCont`)
  - Leads to: [UAFFavoniusIceCreamRedFlagEventConvergesCont](UAFFavoniusIceCreamRedFlagEventConvergesCont.md)
  - Availability: always shown

## Full script

```
BeginConversation uaf_mayu true true
UAFScenePlayBGM mei_yu_theme
```
