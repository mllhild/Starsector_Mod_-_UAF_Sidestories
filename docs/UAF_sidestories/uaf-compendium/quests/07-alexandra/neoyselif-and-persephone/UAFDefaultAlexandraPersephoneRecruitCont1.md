# UAFDefaultAlexandraPersephoneRecruitCont1

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1117 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneRecruitCont1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneRecruitChoiceACont`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneRecruitCont](UAFDefaultAlexandraPersephoneRecruitCont.md) (option: ""I hope so too."")
  - [UAFDefaultAlexandraPersephoneRecruitContAgain](UAFDefaultAlexandraPersephoneRecruitContAgain.md) (option: ""I hope so too."")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneRecruitChoiceACont
```

Variables / flags checked: `$option`

## Text shown

> After concluding, you, Alexandra and Persephone meet at the dock where the Vice Admiral is already introducing herself to your crew. She seems more comfortable, efficiently commanding respect with the charisma of a seasoned officer.
>
> "Stay out of my line of fire and I’ll sweep away your foes." She says before departing to her ship.

## Images shown

- `ShowDefaultVisual`

## Player options

- **"Continue"** (`UAFDefaultAlexandraPersephoneRecruitChoiceACont1`)
  - Leads to: [UAFDefaultAlexandraPersephoneRecruitCont2](UAFDefaultAlexandraPersephoneRecruitCont2.md)
  - Availability: always shown

## Full script

```
ShowDefaultVisual
```
