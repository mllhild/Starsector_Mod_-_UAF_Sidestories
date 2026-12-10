# UAFTiltedDaggerPartOneYimieOptionA

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 46 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneYimieOptionA`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_YimieOptionA`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneYimieIntroductionDecide](UAFTiltedDaggerPartOneYimieIntroductionDecide.md) (option: "Promise to find someone or something to prove her innocence")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_YimieOptionA
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFTiltedDaggerPart1RouteAEnd = true
$global.UAFTiltedDaggerPart1ProceedToWreckage = true
```

## Text shown

> You take Yimie’s arm and pull her close. Draping your coat over her shoulders, you swiftly lead her out the back door of the bar. Moments later, the MPs arrive at the booth where the two of you had been. Outside, you tell her that the two of you can search for proof of her innocence together, but she pulls away, shaking her head. "The flight data has been stolen, and no doubt someone is looking to sell it. As much as I want to, someone has to stay here and keep an ear to the ground for any suspicious sales of classified data, and between the two of us, only I know what to look out for." Your Tri-pad pings as some coordinates show up on local star charts, out near Entiaris. "You’ll find the Resolution there," Yimie says as the two of you part ways. Hopefully, you’ll be able to find something, a video log, a survivor, anything to help.
>
> You say resolutely, "I promise to help you get out of this."

## Images shown

_No image change._

## Player options

- **"Leave"** (`UAFTiltedDaggerPartOne_YimieOptionA_End`)
  - Leads to: [UAFTiltedDaggerPartOneYimieOptionAEnd](UAFTiltedDaggerPartOneYimieOptionAEnd.md)
  - Availability: always shown

## Full script

```
AdjustRepPerson uaf_yimie COOPERATIVE 3
#$player.kantaProtection = true
$global.UAFTiltedDaggerPart1RouteAEnd = true
$global.UAFTiltedDaggerPart1ProceedToWreckage = true
UAFTiltedDaggerSpawnZepporiaDerelict
UAFTiltedDaggerSpawnFleet spawnEntiarisPirateFleet
BeginMission UAFTiltedDaggerMission
```
