# UAFBarLingeringEchoesBarExpectationsPart2

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1626 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesBarExpectationsPart2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_LingeringEcho_AskWhatToExpectContinue`.
- **Reached from:**
  - [UAFBarLingeringEchoesBarExpectationsPart1](UAFBarLingeringEchoesBarExpectationsPart1.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAF_LingeringEcho_AskWhatToExpectContinue
```

Variables / flags checked: `$option`

## Text shown

> "Well then, Starfarer. You might want to double check if your point defenses are up and ready. Auroran ships are typically armed with a hybrid of missiles and ballistic weaponry. We don’t use local technologies en masse in order to avoid straining our already overwhelmed logistics. Some like you may prefer to... As they say, screw around and find out, right? No pain, no gain."
>
> Lyora shrugs after giving her suggestion. She seems somewhat envious of your ability to mix and match equipment with your ships. "Give me a few days to get ready. I’ll link up with you in space before we march on."

## Images shown

- `HideSecondPerson`

## Player options

- **""Alright.""** (`UAF_LingeringEcho_BarInteractionNearFinish`)
  - Leads to: [UAFBarLingeringEchoesBarLeaveVIPRoomNoLyoraShip](UAFBarLingeringEchoesBarLeaveVIPRoomNoLyoraShip.md), [UAFBarLingeringEchoesBarLeaveVIPRoomHasLyoraShip](UAFBarLingeringEchoesBarLeaveVIPRoomHasLyoraShip.md)
  - Availability: always shown

## Full script

```
HideSecondPerson
#UAFLingeringEchoesTextHandle UAF_LingeringEcho_AskWhatToExpectContinue
```
