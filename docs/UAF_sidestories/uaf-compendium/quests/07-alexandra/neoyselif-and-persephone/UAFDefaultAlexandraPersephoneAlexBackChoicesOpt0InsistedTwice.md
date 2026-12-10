# UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedTwice

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1104 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedTwice`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneAlexandraBackOpt0`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneAlexBackChoices](UAFDefaultAlexandraPersephoneAlexBackChoices.md) (option: ""I think we’ll get along well."")

## Conditions and variables checked

```
$player.insistedFamily
$player.insistedLovedOnes
$option == UAFDefaultAlexandraPersephoneAlexandraBackOpt0
```

Variables / flags checked: `$option`, `$player.insistedFamily`, `$player.insistedLovedOnes`

## Text shown

> "But $playerName, how insipid of you. You still asked sensitive questions despite my warning." You can see the disappointment in her eyes. "You did not listen at all." You are unsure if she really did leave earlier or was somewhere nearby to eavesdrop your conversation.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFDefaultAlexandraPersephoneAlexandraAnswered`)
  - Leads to: [UAFDefaultAlexandraPersephoneAlexBackAnswered](UAFDefaultAlexandraPersephoneAlexBackAnswered.md)
  - Availability: always shown

## Full script

```
AdjustRepPerson uaf_alexandra HOSTILE -15
```
