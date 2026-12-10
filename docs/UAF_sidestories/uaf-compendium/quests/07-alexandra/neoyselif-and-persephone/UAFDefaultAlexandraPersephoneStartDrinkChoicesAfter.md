# UAFDefaultAlexandraPersephoneStartDrinkChoicesAfter

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1011 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneStartDrinkChoicesAfter`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneDrinkChoicesAfter`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneStartDrinccChoicesYes](UAFDefaultAlexandraPersephoneStartDrinccChoicesYes.md) (option: "Continue")
  - [UAFDefaultAlexandraPersephoneStartDrinccChoicesNo](UAFDefaultAlexandraPersephoneStartDrinccChoicesNo.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneDrinkChoicesAfter
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.AlexandraPersephoneRecruitIntro = true
```

## Text shown

> She seats herself at her desk, pouring a glass for herself.
> "To business, then." Her lips are curled upward yet the warmth from earlier is now gone. She gestures toward the unknown figure.
>
> "This is Vice Admiral Persephone Natasya. She is..." Alexandra plays with the glass in her hand, trying to find the right word. "A friend." The word hangs in the air as if waiting for a correction. None arrives.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFDefaultAlexandraPersephoneDrinkChoicesAfterCont`)
  - Leads to: [UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont](UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont.md)
  - Availability: always shown

## Full script

```
$global.AlexandraPersephoneRecruitIntro = true
```
