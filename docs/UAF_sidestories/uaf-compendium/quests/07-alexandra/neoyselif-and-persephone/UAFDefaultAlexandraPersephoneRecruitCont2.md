# UAFDefaultAlexandraPersephoneRecruitCont2

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1118 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneRecruitCont2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneRecruitChoiceACont1`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneRecruitCont1](UAFDefaultAlexandraPersephoneRecruitCont1.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneRecruitChoiceACont1
```

Variables / flags checked: `$option`

## Text shown

> Alexandra sees you off, yelling.
>
> "Take care of each other! Don’t forget to get me some booze!"

Extra text added by script:

```
AddTextSmall "Persephone Natasya has joined your crew." good
```

## Images shown

- Illustration `persephone_cg` → `graphics/illustrations/persephone_recruitment.png`

## Player options

- **"Continue"** (`UAFDefaultAlexandraPersephoneRecruitChoiceACont2`)
  - Leads to: [UAFDefaultAlexandraPersephoneRecruitCont3](UAFDefaultAlexandraPersephoneRecruitCont3.md)
  - Availability: always shown

## Full script

```
ShowImageVisual persephone_cg
UAFAddOfficer uaf_capt_persephone
AddTextSmall "Persephone Natasya has joined your crew." good
```
