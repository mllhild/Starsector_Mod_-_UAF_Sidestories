# UAFDefaultAlexandraPersephoneStartIntroAgainCont

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1128 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneStartIntroAgainCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneStartOptionAgainCont`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneStartIntroAgain](UAFDefaultAlexandraPersephoneStartIntroAgain.md) (option: ""I understand."")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneStartOptionAgainCont
```

Variables / flags checked: `$option`

## Text shown

> Alexandra taps her holopad and a holoscreen of the Vice Admiral Natasya materializes on the administrator’s desk.
>
> "Administrator." She greets humorlessly. "Starfarer."

## Images shown

- Second portrait `uaf_capt_persephone`

## Player options

- **"Continue"** (`UAFDefaultAlexandraPersephoneAgainAskYouLastime`)
  - Leads to: [UAFDefaultAlexandraPersephoneAlexBackAnsweredAgain](UAFDefaultAlexandraPersephoneAlexBackAnsweredAgain.md)
  - Availability: always shown

## Full script

```
ShowSecondPerson uaf_capt_persephone
```
