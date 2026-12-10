# UAFSophiaAskedForDetails4

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1574 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSophiaAskedForDetails4`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_sophia_information`.
- **Reached from:**
  - [UAFSophiaAskedForDetails3](UAFSophiaAskedForDetails3.md) (option: "So, what do you want to talk about?")

## Conditions and variables checked

```
$option == uaf_sophia_information
```

Variables / flags checked: `$option`

## Text shown

Extra text added by script:

```
AddText "It has come to my attention that you have recently come into possession of a colony, on which lie some ruins of an old empire, one that ruled the stars before. What you call the Domain of Man. The state before the “Collapse”."
AddText "Since I have arrived in the Persean Sector, I have been studying its history. From all databanks, its neighboring settled planets, from various sources across the fringes of the sector, and of course, from the local populace."
AddText "The technologies were marvelous, but they were lost to time, a cautionary tale of fallen colossi"
AddText "But, getting to the point, what I want is to give you a very unique offer."
```

## Images shown

_No image change._

## Player options

- **"What is offer then?"** (`uaf_sophia_more_info`)
  - Leads to: [UAFSophiaAskedForDetails5](UAFSophiaAskedForDetails5.md)
  - Availability: always shown

## Full script

```
AddText "It has come to my attention that you have recently come into possession of a colony, on which lie some ruins of an old empire, one that ruled the stars before. What you call the Domain of Man. The state before the “Collapse”."
AddText "Since I have arrived in the Persean Sector, I have been studying its history. From all databanks, its neighboring settled planets, from various sources across the fringes of the sector, and of course, from the local populace."
AddText "The technologies were marvelous, but they were lost to time, a cautionary tale of fallen colossi"
AddText "But, getting to the point, what I want is to give you a very unique offer."
```
