# UAFSolvyHireChangeMind

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1480 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyHireChangeMind`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFSolvyRecruitHaveBack`.
- **Reached from:**
  - [UAFSolvyHireIntroductionProveYourself](UAFSolvyHireIntroductionProveYourself.md) (option: ""Sorry, I don't have it right now."")

## Conditions and variables checked

```
$option == UAFSolvyRecruitHaveBack
```

Variables / flags checked: `$option`

## Text shown

> "Is that so? I understand. I will wait for your return then."
> OR
> "You don't have it? Then get your ass to work!"

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

- **"Leave"** (`UAFSolvyRecruitHaveBackEnd`)
  - Leads to: [UAFSolvyHireChangeMindEND](UAFSolvyHireChangeMindEND.md)
  - Availability: always shown

## Full script

```
(empty)
```
