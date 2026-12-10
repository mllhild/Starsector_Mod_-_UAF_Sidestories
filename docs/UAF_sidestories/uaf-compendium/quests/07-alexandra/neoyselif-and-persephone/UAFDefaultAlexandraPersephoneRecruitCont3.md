# UAFDefaultAlexandraPersephoneRecruitCont3

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1119 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneRecruitCont3`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneRecruitChoiceACont2`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneRecruitCont2](UAFDefaultAlexandraPersephoneRecruitCont2.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneRecruitChoiceACont2
```

Variables / flags checked: `$option`

## Text shown

> You head to your own shuttle, a new officer added to your command. As your craft takes off, you glance out the window to the Vice Admiral’s shuttle. Though her true intentions seemed obscure, at least she would greet you with a smile.

## Images shown

- `ShowDefaultVisual`

## Player options

- **"Leave"** (`UAFDefaultAlexandraPersephoneRecruitEND`)
  - Leads to: [UAFDefaultAlexandraPersephoneRecruitContEND](UAFDefaultAlexandraPersephoneRecruitContEND.md)
  - Availability: always shown

## Full script

```
ShowDefaultVisual
```
