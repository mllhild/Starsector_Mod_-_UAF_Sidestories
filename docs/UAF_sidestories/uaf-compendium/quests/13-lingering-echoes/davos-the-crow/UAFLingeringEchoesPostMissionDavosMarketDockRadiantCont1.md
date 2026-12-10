# UAFLingeringEchoesPostMissionDavosMarketDockRadiantCont1

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Davos 'The Crow' Tamor · rules.csv row 1683 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFLingeringEchoesPostMissionDavosMarketDockRadiantCont1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoesDavosExtraSceneRadiant_Continue1`.
- **Reached from:**
  - [UAFLingeringEchoesPostMissionDavosMarketDockRadiantCont](UAFLingeringEchoesPostMissionDavosMarketDockRadiantCont.md) (option: "Follow Crow")

## Conditions and variables checked

```
$option == UAFLingeringEchoesDavosExtraSceneRadiant_Continue1
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFLingeringEchoesDavosAskedAboutRadiant = true
```

## Text shown

> He gestures to the marines, and they seem content to leave you in Crow's company. The pair take you to a secluded lounge, out of sight. About an hour passes by in silence. Mantis checks her holopad, nodding at Crow. "Seems like we're done here." Crow seems to have returned to his usual callousness. "Do let me know if something like this happens again." He and Mantis stand to leave.

## Images shown

_No image change._

## Player options

- **""What made everyone so angry?""** (`UAFLingeringEchoesDavosExtraSceneRadiant_CrowOptA`)
  - Leads to: [UAFLingeringEchoesPostMissionDavosMarketDockRadiantOptionA](UAFLingeringEchoesPostMissionDavosMarketDockRadiantOptionA.md)
  - Availability: always shown
- **""Why did you look at me like that?""** (`UAFLingeringEchoesDavosExtraSceneRadiant_CrowOptB`)
  - Leads to: [UAFLingeringEchoesPostMissionDavosMarketDockRadiantOptionB](UAFLingeringEchoesPostMissionDavosMarketDockRadiantOptionB.md)
  - Availability: always shown
- **"Stay silent"** (`UAFLingeringEchoesDavosExtraSceneRadiant_CrowOptC`)
  - Leads to: [UAFLingeringEchoesPostMissionDavosMarketDockRadiantOptionC](UAFLingeringEchoesPostMissionDavosMarketDockRadiantOptionC.md)
  - Availability: always shown

## Full script

```
$player.UAFLingeringEchoesDavosAskedAboutRadiant = true
```
