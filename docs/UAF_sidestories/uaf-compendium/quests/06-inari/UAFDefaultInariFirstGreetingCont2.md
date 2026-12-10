# UAFDefaultInariFirstGreetingCont2

_Quest line: Inari conversations · rules.csv row 885 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultInariFirstGreetingCont2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `InariGreetingCont2`.
- **Reached from:**
  - [UAFDefaultInariFirstGreetingCont](UAFDefaultInariFirstGreetingCont.md) (option: "Continue")

## Conditions and variables checked

```
$option == InariGreetingCont2
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.metUAFInari = true
```

## Text shown

> She smiles cordially as she nods with approval
>
> "Nia was right about you being a captain of potential and respectable qualities, and I sure hope such talents could aid not only her majesty, but myself included."
>
> She suddenly burst into a hearty laugh as she realized she forgot some important details to tell you. "OH! Forgive me, where are my manners.~ My name is Inari "Masoko" LaFayette, the current leading administrator and the main ruling house of the Stjarna Sector."
>
> "If you have not been brought up to speed Captain, this is Hem Fayette Station. We are the main providers of fuel for the Federation, but this station also serves as a main military garrison for the current solar system. And to most of my staff and the people under my governance, it is our home away from home."

## Images shown

_No image change._

## Player options

- **"Continue"** (`InariGreetingCont3`)
  - Leads to: [UAFDefaultInariFirstGreetingCont3](UAFDefaultInariFirstGreetingCont3.md)
  - Availability: always shown

## Full script

```
$player.metUAFInari = true
AdjustRepActivePerson NEUTRAL 5
```
