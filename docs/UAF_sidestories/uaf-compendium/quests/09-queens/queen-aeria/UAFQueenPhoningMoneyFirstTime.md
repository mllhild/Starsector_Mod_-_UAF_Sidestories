# UAFQueenPhoningMoneyFirstTime

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1192 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenPhoningMoneyFirstTime`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFQueenPayphoneMoney`.
- **Reached from:**
  - [UAFQueenIsBusyOpt2](UAFQueenIsBusyOpt2.md) (option: "Offer a huge sum of credits for an emergency meeting.")

## Conditions and variables checked

```
$id == uaf_queen
$option == UAFQueenPayphoneMoney
!$player.UAFQueenPhoneMoneyFT
```

Variables / flags checked: `$id`, `$option`, `$player.UAFQueenPhoneMoneyFT`

Variables / flags set:

```
$player.metUAFQueen = true
$player.UAFQueenPhoneMoneyFT = true
```

## Text shown

> When you arrived at the office to meet the Permaisuri, you were informed by her secretary that she had just left for an official trip and currently on her way to board her personal shuttle. You told the secretary that you're willing to spend a lot of money and donate to her causes if he could somehow delay her flight long enough for you to catch her. The secretary was hesitant at first but he could feel the urgency in your voice. He quickly called the monarch complex's air control center and advised them to delay the Queen's flight for an hour. 
>
> You were grateful for this and transferred a hefty amount of credits to a designated federal account. "Get to the west wing and take the elevator to hangar bay one." He pointed to the appropriate hall with one hand and overrided dozens of security alerts with the other. "I could only buy you an hour, so you'd better hurry!"
>
> You rushed your way across the complex until you reached the hangar where the Queen and her staff were waiting. "$playerName? What are you doing here? Take a moment to breathe and relax before you speak your mind first. Would you ladies and gentlemen leave us two alone for a moment?" Aeria's staff retreated far enough away to be dead to your conversation. Aeria's attention was yours alone.

## Images shown

- Portrait of `(active person)`

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
ShowPersonVisual
FireAll PopulateOptions
AddPotentialContact
AdjustRepActivePerson WELCOMING 1
$player.metUAFQueen = true
$player.UAFQueenPhoneMoneyFT = true
AddRemoveCommodity credits -100000
```
