# UAFDefaultAlexandraPersephoneAlexBackChoices

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1099 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneAlexBackChoices`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAlexandraBack`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneAfterQuestions](UAFDefaultAlexandraPersephoneAfterQuestions.md) (option: "Keep it cool")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneAlexandraBack
```

Variables / flags checked: `$option`

## Text shown

> After some time Alexandra returns, the bottle emptied.
>
> "So what do you think?" She asks, hopeful.

## Images shown

- Portrait of `(active person)`
- Second portrait `uaf_capt_persephone`

## Player options

- **""I think we’ll get along well.""** (`UAFDefaultAlexandraPersephoneAlexandraBackOpt0`)
  - Leads to: [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0.md), [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedFamily](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedFamily.md), [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedLoved](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedLoved.md), [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedTwice](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedTwice.md)
  - Availability: always shown
- **""She is... something.""** (`UAFDefaultAlexandraPersephoneAlexandraBackOpt1`)
  - Leads to: [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1.md), [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedFamily](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedFamily.md), [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedLoved](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedLoved.md), [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedTwice](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedTwice.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual
ShowSecondPerson uaf_capt_persephone
```
