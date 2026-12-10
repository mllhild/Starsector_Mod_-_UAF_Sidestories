# UAFDefaultAlexandraPersephoneStartIntro

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1003 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneStartIntro`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneStartOption`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneContentInd2](UAFDefaultAlexandraPersephoneContentInd2.md) (option: "She wants you to meet someone")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneStartOption
!$global.AlexandraPersephoneRecruit
```

Variables / flags checked: `$global.AlexandraPersephoneRecruit`, `$option`

## Text shown

> You arrive at the administration section of the station, navigating toward her so-called palace like many times before. The guard lets you in, escorting you to a separate private office, past various works of art depicting ancient battles.
>
> Tracked vehicles, laser-fire and anguished faces seem to be a recurring theme. The guard rhythmically knocks on the door for you, and you are let inside with the whoosh of the door. Stacks of documents and folders are everywhere, covering the side tables and polished stone floor.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFDefaultAlexandraPersephoneStartCont`)
  - Leads to: [UAFDefaultAlexandraPersephoneStartCont](UAFDefaultAlexandraPersephoneStartCont.md)
  - Availability: always shown

## Full script

```
(empty)
```
