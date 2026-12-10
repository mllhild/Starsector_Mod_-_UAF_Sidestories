# Alexandra: conversations, missions, Persephone, rep rewards: Contact missions (extraction, dead drop, spysat, procurement)

_[Alexandra: conversations, missions, Persephone, rep rewards](../README.md) · [All quest lines](../../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

```mermaid
flowchart TD
  n0["UAFAlexandraNoMissions"]
  n1["UAFAlexandraNoMissionsSuspend"]
  n2["UAFAlexandraOneMission"]
  n3["UAFAlexandraMultipleMission"]
  n4["UAFAlexandraContactPrintAcceptText"]
  n5["UAFextrBlurb"]
  n6["UAFextrOfferOption"]
  n7["UAFextrOfferTextContact"]
  n8["UAFextrMissionReturn"]
  n9["UAFddroBlurb"]
  n10["UAFddroOfferOption"]
  n11["UAFddroOfferTextContact1"]
  n12["UAFddroPrintHostilesText"]
  n13["UAFddroObjectInteraction"]
  n14["UAFddroObjectScan"]
  n15["UAFssatBlurb"]
  n16["UAFssatOfferOption"]
  n17["UAFssatOfferTextContact"]
  n18["UAFAlexandraProcurementMissionproComBlurb"]
  n19["UAFAlexandraProcurementMissionproComOfferOption"]
  n20["UAFAlexandraProcurementMissionproComOfferBegin"]
  n21["UAFAlexandraProcurementMissionproComTextLocal"]
  n22["UAFAlexandraProcurementMissionproComTextRemote"]
  n23["UAFAlexandraProcurementMissionproComDeliverGreetingNotEnough"]
  n24["UAFAlexandraProcurementMissionproComDeliverGreeting"]
  n25["UAFAlexandraProcurementMissionproComDeliverOptionSel"]
  n26["UAFAlexandraProcurementMissionproComDeliverCompleted"]
  s0(["▶ Trigger: ContactPreMissionListText"])
  s0 --> n0
  s0 --> n1
  s0 --> n2
  s1(["▶ Trigger: MHPostMissionListText"])
  s1 --> n3
  s2(["▶ Trigger: ContactPrintAcceptText"])
  s2 --> n4
  s3(["▶ Trigger: UAFAlexandraExtractionMission_blurb"])
  s3 --> n5
  s4(["▶ Trigger: UAFAlexandraExtractionMission_option"])
  s4 --> n6
  s5(["▶ Trigger: PickGreeting"])
  s5 --> n8
  s6(["▶ Trigger: UAFAlexandraDeadDropMission_blurb"])
  s6 --> n9
  s7(["▶ Trigger: UAFAlexandraDeadDropMission_option"])
  s7 --> n10
  s8(["▶ Trigger: OpenInteractionDialog"])
  s8 --> n12
  s8 --> n13
  s9(["▶ Trigger: UAFAlexandraSpysatDeploymentMission_blurb"])
  s9 --> n15
  s10(["▶ Trigger: UAFAlexandraSpysatDeploymentMission_option"])
  s10 --> n16
  s11(["▶ Trigger: UAFAlexandraProcurementMission_blurb"])
  s11 --> n18
  s12(["▶ Trigger: UAFAlexandraProcurementMission_option"])
  s12 --> n19
  s5 --> n23
  s5 --> n24
  n6 -->|"Auroran operative rescue mission (Special)"| n7
  n10 -->|"Ask about the secret package delivery (Special)"| n11
  n13 -->|"Drop it off in a stable orbit"| n14
  n16 -->|"Ask about deploying the observation package (Special)"| n17
  n19 -->|"Ask about the $proCom_commodityName procurement (Special)"| n20
  f0{{"⚙ UAFProComOfferText"}}
  f0 -.-> n21
  f0 -.-> n22
  n20 -.-> f0
  n24 -->|"Deliver the $proCom_commodityName"| n25
  f1{{"⚙ UAFProComCompletedText"}}
  f1 -.-> n26
  n25 -.-> f1
  h0{{"↺ FireAll PopulateOptions"}}
  n23 -.-> h0
  n25 -.-> h0
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class s0,s1,s2,s3,s4,s5,s6,s7,s8,s9,s10,s11,s12 startNode
```


## Events

- **Alexandra Mission**
  - [UAFAlexandraNoMissions](UAFAlexandraNoMissions.md) · `ContactPreMissionListText` — ""There are no currently available missions, try another time, okay?" OR "We are currently …"
  - [UAFAlexandraNoMissionsSuspend](UAFAlexandraNoMissionsSuspend.md) · `ContactPreMissionListText` — ""None."…"
  - [UAFAlexandraOneMission](UAFAlexandraOneMission.md) · `ContactPreMissionListText` — ""Well, I do have a mission for you, if you are really bored with mining that is." OR "Ther…"
  - [UAFAlexandraMultipleMission](UAFAlexandraMultipleMission.md) · `MHPostMissionListText` — ""Missions, huh? let me check first.." She opens her holopad and appears to be contacting s…"
  - [UAFAlexandraContactPrintAcceptText](UAFAlexandraContactPrintAcceptText.md) · `ContactPrintAcceptText` — ""Alright, thanks for taking one burden off of us, hopefully you'll do well." OR "I know yo…"
- **Alexandra's Operative Extraction**
  - [UAFextrBlurb](UAFextrBlurb.md) · `UAFAlexandraExtractionMission_blurb` — ""The High Command has assigned me a somewhat atypical extraction mission. Due to certain..…"
  - [UAFextrOfferOption](UAFextrOfferOption.md) · `UAFAlexandraExtractionMission_option`
  - [UAFextrOfferTextContact](UAFextrOfferTextContact.md) · `DialogOptionSelected` — ""Captain $playerName," $heOrShe says. "As I said, we need the operative extracted from $ex…"
  - [UAFextrMissionReturn](UAFextrMissionReturn.md) · `PickGreeting` — ""Impressive work, captain," Alexandra Yamato says. "I'm told that you've helped us gathere…"
- **Alexandra's Dead Drop**
  - [UAFddroBlurb](UAFddroBlurb.md) · `UAFAlexandraDeadDropMission_blurb` — ""I need a package delivered. The destination must be kept a secret. Simple."…"
  - [UAFddroOfferOption](UAFddroOfferOption.md) · `UAFAlexandraDeadDropMission_option`
  - [UAFddroOfferTextContact1](UAFddroOfferTextContact1.md) · `DialogOptionSelected` — "$PersonName looks you over silently for a moment, then nods, seemingly satisfied. "I don't…"
  - [UAFddroPrintHostilesText](UAFddroPrintHostilesText.md) · `OpenInteractionDialog` — "Your $shipOrFleet was recently detected - or is currently being tracked by - a nearby flee…"
  - [UAFddroObjectInteraction](UAFddroObjectInteraction.md) · `OpenInteractionDialog` — "Your nav officer reports that your $shipOrFleet has arrived at the coordinates provided by…"
  - [UAFddroObjectScan](UAFddroObjectScan.md) · `DialogOptionSelected` — "The bay doors open, and the cargo drone extends its arms. Then, gently, its manipulators r…"
- **Alexandra's Spysat Deployment**
  - [UAFssatBlurb](UAFssatBlurb.md) · `UAFAlexandraSpysatDeploymentMission_blurb` — ""Fleet intel has requested discrete deployment of an observation package to $ssat_marketNa…"
  - [UAFssatOfferOption](UAFssatOfferOption.md) · `UAFAlexandraSpysatDeploymentMission_option`
  - [UAFssatOfferTextContact](UAFssatOfferTextContact.md) · `DialogOptionSelected` — ""The mission: enter a standard orbit of $ssat_marketName in the $ssat_systemName. Then dep…"
- **Alexandra's Procurement**
  - [UAFAlexandraProcurementMissionproComBlurb](UAFAlexandraProcurementMissionproComBlurb.md) · `UAFAlexandraProcurementMission_blurb` — ""I need to procure a quantity of $proCom_commodityName." OR "I require delivery of a cargo…"
  - [UAFAlexandraProcurementMissionproComOfferOption](UAFAlexandraProcurementMissionproComOfferOption.md) · `UAFAlexandraProcurementMission_option`
  - [UAFAlexandraProcurementMissionproComOfferBegin](UAFAlexandraProcurementMissionproComOfferBegin.md) · `DialogOptionSelected`
  - [UAFAlexandraProcurementMissionproComTextLocal](UAFAlexandraProcurementMissionproComTextLocal.md) · `UAFProComOfferText` — ""I require $proCom_quantity units of $proCom_commodityName delivered here as soon as possi…"
  - [UAFAlexandraProcurementMissionproComTextRemote](UAFAlexandraProcurementMissionproComTextRemote.md) · `UAFProComOfferText` — ""I need $proCom_quantity units of $proCom_commodityName delivered to $proCom_marketName - …"
  - [UAFAlexandraProcurementMissionproComDeliverGreetingNotEnough](UAFAlexandraProcurementMissionproComDeliverGreetingNotEnough.md) · `PickGreeting` — ""Yes, hello." $HeOrShe appears to be busy browsing a shipping manifest on an adjacent disp…"
  - [UAFAlexandraProcurementMissionproComDeliverGreeting](UAFAlexandraProcurementMissionproComDeliverGreeting.md) · `PickGreeting` — ""Ah, you must be $playerName. We've been expecting you." $personName reads a datapad, "And…"
  - [UAFAlexandraProcurementMissionproComDeliverOptionSel](UAFAlexandraProcurementMissionproComDeliverOptionSel.md) · `DialogOptionSelected`
  - [UAFAlexandraProcurementMissionproComDeliverCompleted](UAFAlexandraProcurementMissionproComDeliverCompleted.md) · `UAFProComCompletedText` — ""Thank you, this cargo of $proCom_commodityName is more important than you might think." O…"
- _End Alexandra Mission_

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$extr_completed` | [UAFextrMissionReturn](UAFextrMissionReturn.md) | – |
| `$mh_doNotPrintBlurbs` | [UAFAlexandraOneMission](UAFAlexandraOneMission.md) | – |
| `$missionId` | [UAFAlexandraProcurementMissionproComOfferBegin](UAFAlexandraProcurementMissionproComOfferBegin.md), [UAFddroOfferTextContact1](UAFddroOfferTextContact1.md), [UAFextrOfferTextContact](UAFextrOfferTextContact.md), [UAFssatOfferTextContact](UAFssatOfferTextContact.md) | – |
| `$player.UAFNiaRecommendation` | – | [UAFAlexandraContactPrintAcceptText](UAFAlexandraContactPrintAcceptText.md), [UAFAlexandraMultipleMission](UAFAlexandraMultipleMission.md), [UAFAlexandraNoMissions](UAFAlexandraNoMissions.md), [UAFAlexandraNoMissionsSuspend](UAFAlexandraNoMissionsSuspend.md), [UAFAlexandraOneMission](UAFAlexandraOneMission.md) |
| `$uaf_ddro_completed` | [UAFddroObjectScan](UAFddroObjectScan.md) | – |
| `$uaf_ddro_target` | – | [UAFddroObjectInteraction](UAFddroObjectInteraction.md), [UAFddroPrintHostilesText](UAFddroPrintHostilesText.md) |
| `$uaf_extr_returnHere` | – | [UAFextrMissionReturn](UAFextrMissionReturn.md) |
| `$uaf_proCom_completed` | [UAFAlexandraProcurementMissionproComDeliverOptionSel](UAFAlexandraProcurementMissionproComDeliverOptionSel.md) | – |
