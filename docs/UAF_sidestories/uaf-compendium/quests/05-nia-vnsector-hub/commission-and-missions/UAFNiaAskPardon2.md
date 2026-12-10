# UAFNiaAskPardon2

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list · rules.csv row 867 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskPardon2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaAskPardonOpt`.
- **Reached from:**
  - [UAFNiaAskPardon](UAFNiaAskPardon.md) (option: "Apologize for withdrawing commission from UAF")

## Conditions and variables checked

```
$option == UAFNiaAskPardonOpt
```

Variables / flags checked: `$option`

## Text shown

> "You know I am still disappointed in you, right?"
>
> She sighs and continues.
>
> "I had such a high hopes.."

## Images shown

_No image change._

## Player options

- **"Offer contributions to make up for it (Costs 3 story points and 30.000 Credits)"** (`UAFNiaAskPardonOpt2`)
  - Leads to: [UAFNiaAskPardon3](UAFNiaAskPardon3.md)
  - Availability:
    - costs 3 story point(s) (set by [UAFNiaAskPardon2](UAFNiaAskPardon2.md))
- **"Nevermind.."** (`UAFNiaAskPardonOptCancel`)
  - Leads to: [UAFNiaAskPardonCancel](UAFNiaAskPardonCancel.md)
  - Availability: always shown

## Full script

```
SetStoryOption UAFNiaAskPardonOpt2 3 askNiaPardon ui_char_spent_story_point "You offered contributions"
```
