# UAFBarLingeringEchoesBarExpectationsPart1

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1625 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesBarExpectationsPart1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_LingeringEcho_AskWhatToExpect`.
- **Reached from:**
  - [UAFBarLingeringEchoesBarMoreInfoAboutTarget](UAFBarLingeringEchoesBarMoreInfoAboutTarget.md) (option: "Ask what to expect")
  - [UAFBarLingeringEchoesBarMoreInfoAboutTargetAlt](UAFBarLingeringEchoesBarMoreInfoAboutTargetAlt.md) (option: "Ask what to expect")

## Conditions and variables checked

```
$option == UAF_LingeringEcho_AskWhatToExpect
```

Variables / flags checked: `$option`

## Text shown

> "I will leave that to Commodore Lyora. I have already overstayed my welcome and I must return to the office. Thank you for agreeing to help us, and it's been such a pleasure to meet you. Good luck to both of you."
>
> The Vice Admiral stands up before packing things back into his briefcase. The whole room is lit back up by sunlight and the air feels lighter as doors and windows open again. He tips his hat off before leaving.

## Images shown

- Portrait of `uaf_commodore_lyora`
- Second portrait `uaf_admiral_naggy_na`

## Player options

- **"Continue"** (`UAF_LingeringEcho_AskWhatToExpectContinue`)
  - Leads to: [UAFBarLingeringEchoesBarExpectationsPart2](UAFBarLingeringEchoesBarExpectationsPart2.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual true uaf_commodore_lyora
ShowSecondPerson uaf_admiral_naggy_na
```
