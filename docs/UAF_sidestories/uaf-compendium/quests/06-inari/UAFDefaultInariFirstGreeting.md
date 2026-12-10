# UAFDefaultInariFirstGreeting

_Quest line: Inari conversations · rules.csv row 883 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultInariFirstGreeting`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_inari score:100
$player.UAFNiaRecommendation
!$player.metUAFInari
```

Variables / flags checked: `$id`, `$player.UAFNiaRecommendation`, `$player.metUAFInari`

## Text shown

> You begin to make your approach towards an opulent white building with an exterior silver lettered sign that reads "Stjarna's House of Nobles. Home to House LaFayette Genetics'." You show your official invitation paperwork to a group of UAF soldiers guarding the door who analyze your credentials thoroughly before they nod and allowed you passage while giving directions to access the Main director's office. 
>
> Passing the main lobby and through a clean white hallway, what you do notice apart from the occasional noble representation is the number of scientists walking by you, some of them having animalistic features like the ears of a dog or tails like a cat, etc. Until finally, make it to the office of the current ruling noble of the station.

## Images shown

_No image change._

## Player options

- **"Continue"** (`InariGreetingCont`)
  - Leads to: [UAFDefaultInariFirstGreetingCont](UAFDefaultInariFirstGreetingCont.md)
  - Availability: always shown

## Full script

```
(empty)
```
