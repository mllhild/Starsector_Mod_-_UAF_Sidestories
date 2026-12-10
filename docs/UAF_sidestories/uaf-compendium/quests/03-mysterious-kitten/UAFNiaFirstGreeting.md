# UAFNiaFirstGreeting

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 473 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaFirstGreeting`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_niaauroria score:100
!$player.metUAFNiaAuroria
```

Variables / flags checked: `$id`, `$player.metUAFNiaAuroria`

Variables / flags set:

```
$player.metUAFNiaAuroria = true
```

## Text shown

Extra text added by script:

```
AddText "You see many people from numerous worlds seems to be queueing in front of you, took the ticket and wait in the queue bench. Looking up there is a large sign laced with neon lights underneath with a text saying \"Aurora Diplomatic Bureau\"."
AddText "Not long after, your number got called, you walk over to the counter and open the communication device that is now available to you"
AddText ""\"Bzzt!!"\"" highlight
AddText "A woman with a tied up white hair can now be seen appearing in your monitor, wearing a dark officer uniform with badges that appear quite high in rank on her shawl. A small text also appeared on the down-left side of your screen, identifying the person as Nia Auroria, the Administrator of this station as well as the current Head of The Bureau."
AddText "\"Well, you may speak your business now, if not then I'll have something else to do.\" the woman speaks in a strict manner, only slightly staring at you."
```

## Images shown

- Portrait of `(active person)`

## Player options

- **"Cut the comm link"** (`cutCommLinkPolite`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
ShowPersonVisual
FireAll PopulateOptions
$player.metUAFNiaAuroria = true
AddText "You see many people from numerous worlds seems to be queueing in front of you, took the ticket and wait in the queue bench. Looking up there is a large sign laced with neon lights underneath with a text saying \"Aurora Diplomatic Bureau\"."

AddText "Not long after, your number got called, you walk over to the counter and open the communication device that is now available to you"

AddText ""\"Bzzt!!"\"" highlight

AddText "A woman with a tied up white hair can now be seen appearing in your monitor, wearing a dark officer uniform with badges that appear quite high in rank on her shawl. A small text also appeared on the down-left side of your screen, identifying the person as Nia Auroria, the Administrator of this station as well as the current Head of The Bureau."

AddText "\"Well, you may speak your business now, if not then I'll have something else to do.\" the woman speaks in a strict manner, only slightly staring at you."
```
