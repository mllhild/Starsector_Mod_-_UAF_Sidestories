# UAFTiltedDaggerPartTwoMizukiMissionMethodARaidStart

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 2: Vindication · rules.csv row 202 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartTwoMizukiMissionMethodARaidStart`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodACallRaid`.
- **Reached from:**
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodA](UAFTiltedDaggerPartTwoMizukiMissionMethodA.md) (option: "Start the raid")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartTwo_MizukiNurMissionOperationMethodACallRaid
```

Variables / flags checked: `$option`

Variables / flags set:

```
$raidDifficulty = 300 0
$raidGoBackTrigger = PopulateOptions 0
$raidContinueTrigger = UAFTiltedDaggerPartTwoNurRaidFinishedA 0
$raidRestrictToTrigger = UAFTiltedDaggerPartTwoNurRaidFinishedB 0
```

## Text shown

> The troops do a thorough check of their gear before making for their transports and it isn't long before they get underway.

## Images shown

- Illustration `raid_prepare` (vanilla/other illustration id)

## Player options

- **"Continue"** (`mktRaidNonMarket`)
  - Leads to: no rule in rules.csv (handled by Java code or the base game)
  - Availability: always shown

## Full script

```
$raidDifficulty = 300 0
$raidGoBackTrigger = PopulateOptions 0
$raidContinueTrigger = UAFTiltedDaggerPartTwoNurRaidFinishedA 0
$raidRestrictToTrigger = UAFTiltedDaggerPartTwoNurRaidFinishedB 0
AddRaidObjective genericIcon "Free Yimie Thompson from captivity" LOW 3000 UAFTiltedDaggerPartTwoNurRaidFinishedB true
ShowImageVisual raid_prepare
#Icon, raid objective string, raid danger level, dialogoption to fire, i don't know what the fuck is this shit
```
