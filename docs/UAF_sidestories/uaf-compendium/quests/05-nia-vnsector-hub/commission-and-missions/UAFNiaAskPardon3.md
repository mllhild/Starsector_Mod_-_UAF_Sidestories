# UAFNiaAskPardon3

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list · rules.csv row 868 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskPardon3`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaAskPardonOpt2`.
- **Reached from:**
  - [UAFNiaAskPardon2](UAFNiaAskPardon2.md) (option: "Offer contributions to make up for it (Costs 3 story points and 30.000 Credits)")

## Conditions and variables checked

```
$option == UAFNiaAskPardonOpt2
```

Variables / flags checked: `$option`

## Text shown

> "Well, I can see you are still willing to have a good relation, I understand."
>
> She finally look at you again through the monitor.
>
> "Alright, I'll forgive you, but I'll need you to deliver me more choco lava when you visit me next time."

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFNiaAskPardonOpt3`)
  - Leads to: [UAFNiaAskPardon4](UAFNiaAskPardon4.md)
  - Availability: always shown

## Full script

```
AdjustRepActivePerson FAVORABLE 100
AddRemoveCommodity credits -30000
```
