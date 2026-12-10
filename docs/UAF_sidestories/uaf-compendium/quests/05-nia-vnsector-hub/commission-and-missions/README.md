# Nia Auroria: chat hub, gifts, access levels, commission, missions: Commission, pardon, mission list

_[Nia Auroria: chat hub, gifts, access levels, commission, missions](../README.md) · [All quest lines](../../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

_Node names drop the shared prefix `UAFNia` (so `UAFNiaXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["AskAboutAccess"]
  n1["AskAboutAccessAsked"]
  n2["AskForCommissionOpt"]
  n3["AskForCommissionOptRec"]
  n4["ResignCommissionOpt"]
  n5["AskForCommissionOptCriteriaMet"]
  n6["AskForCommissionOptCriteriaMetRec"]
  n7["TextRejectHostile"]
  n8["TextHasOther"]
  n9["TextUnsuited"]
  n10["TextSuitedP1"]
  n11["TextSuitedP1WithRecommendation"]
  n12["TextSuitedP2"]
  n13["TextWelcomeP1"]
  n14["TextWelcomeP2"]
  n15["TextChangeMind"]
  n16["ResignAskToConfirm"]
  n17["ResignConfirmed"]
  n18["ResignCancelled"]
  n19["DoesNotMeetCriteria"]
  n20["MeetsCriteria"]
  n21["MeetsCriteria2"]
  n22["Accept"]
  n23["AskPardon"]
  n24["AskPardon2"]
  n25["AskPardon3"]
  n26["AskPardon4"]
  n27["AskPardonCancel"]
  n28["NoMissions"]
  n29["NoMissionsSuspend"]
  n30["OneMission"]
  n31["MultipleMission"]
  n32["ContactPrintAcceptText"]
  s0(["▶ Trigger: PopulateOptions"])
  s0 --> n0
  s0 --> n2
  s0 --> n3
  s0 --> n4
  s1(["▶ Trigger: CMSNTextRejectHostile"])
  s1 --> n7
  s2(["▶ Trigger: CMSNTextHasOther"])
  s2 --> n8
  s3(["▶ Trigger: CMSNTextUnsuited"])
  s3 --> n9
  s4(["▶ Trigger: CMSNTextSuitedPart1"])
  s4 --> n10
  s5(["▶ Trigger: CMSNTextSuitedPart2"])
  s5 --> n12
  s6(["▶ Trigger: CMSNTextWelcomePart1"])
  s6 --> n13
  s7(["▶ Trigger: CMSNTextWelcomePart2"])
  s7 --> n14
  s8(["▶ Trigger: CMSNTextChangeMind"])
  s8 --> n15
  s9(["▶ Trigger: CMSNResignAskToConfirm"])
  s9 --> n16
  s10(["▶ Trigger: CMSNResignConfirmed"])
  s10 --> n17
  s11(["▶ Trigger: CMSNResignCancelled"])
  s11 --> n18
  s0 --> n23
  s12(["▶ Trigger: ContactPreMissionListText"])
  s12 --> n28
  s12 --> n29
  s12 --> n30
  s13(["▶ Trigger: MHPostMissionListText"])
  s13 --> n31
  s14(["▶ Trigger: ContactPrintAcceptText"])
  s14 --> n32
  n0 -->|"#quot;How do I gain access to UAF infrastructures?#quot;"| n1
  x0>"↗ cmsn_meetsCriteria_uaf<br/>(Fleet greetings, Nia commission intro, keycard tu…)"]
  n2 -->|"#quot;I'd like to be commissioned by United Aurora Federation#quot; (if $faction.id == uaf; Commiss…"| x0
  n2 -->|"#quot;I'd like to be commissioned by United Aurora Federation#quot; (if $id == uaf_niaauroria score…"| n5
  n2 -->|"#quot;I'd like to be commissioned by United Aurora Federation#quot; (if $id == uaf_niaauroria; !UAF…"| n19
  n2 -->|"#quot;I'd like to be commissioned by United Aurora Federation#quot; (if $id == uaf_niaauroria; UAFC…"| n20
  n3 -->|"#quot;I have a recommendation to apply for UAF Commission from $global.UAF_RecommendationSeal#quot;"| n6
  n5 -->|"Continue"| n21
  n6 -->|"Continue"| n21
  f0{{"⚙ CMSNTextSuitedPart1Rec"}}
  f0 -.-> n11
  n6 -.-> f0
  n20 -->|"Continue"| n21
  n21 -->|"Accept UAF commission"| n22
  n23 -->|"Apologize for withdrawing commission from UAF"| n24
  n24 -->|"Offer contributions to make up for it (Costs 3 story points and 30.000 Credits)"| n25
  n24 -->|"Nevermind.."| n27
  n25 -->|"Continue"| n26
  h0{{"↺ FireBest CMSNTextSuitedPart1"}}
  n5 -.-> h0
  h1{{"↺ FireBest CMSNTextUnsuited"}}
  n19 -.-> h1
  n20 -.-> h0
  h2{{"↺ FireBest CMSNTextSuitedPart2"}}
  n21 -.-> h2
  h3{{"↺ FireBest CMSNTextWelcomePart1"}}
  n22 -.-> h3
  h4{{"↺ FireBest CMSNTextWelcomePart2"}}
  n22 -.-> h4
  h5{{"↺ FireAll PopulateOptions"}}
  n22 -.-> h5
  n26 -.-> h5
  n27 -.-> h5
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class s0,s1,s2,s3,s4,s5,s6,s7,s8,s9,s10,s11,s12,s13,s14 startNode
```


## Events

- **Commissions**
  - [UAFNiaAskAboutAccess](UAFNiaAskAboutAccess.md) · `PopulateOptions`
  - [UAFNiaAskAboutAccessAsked](UAFNiaAskAboutAccessAsked.md) · `DialogOptionSelected`
  - [UAFNiaAskForCommissionOpt](UAFNiaAskForCommissionOpt.md) · `PopulateOptions`
  - [UAFNiaAskForCommissionOptRec](UAFNiaAskForCommissionOptRec.md) · `PopulateOptions`
  - [UAFNiaResignCommissionOpt](UAFNiaResignCommissionOpt.md) · `PopulateOptions`
  - [UAFNiaAskForCommissionOptCriteriaMet](UAFNiaAskForCommissionOptCriteriaMet.md) · `DialogOptionSelected`
  - [UAFNiaAskForCommissionOptCriteriaMetRec](UAFNiaAskForCommissionOptCriteriaMetRec.md) · `DialogOptionSelected`
  - [UAFNiaTextRejectHostile](UAFNiaTextRejectHostile.md) · `CMSNTextRejectHostile` — ""No. You have been banned due to recent behaviors. Denied" The administrator said in stern…"
  - [UAFNiaTextHasOther](UAFNiaTextHasOther.md) · `CMSNTextHasOther` — ""According to my record, you are currently commissioned by $theOtherCommissionFaction. You…"
  - [UAFNiaTextUnsuited](UAFNiaTextUnsuited.md) · `CMSNTextUnsuited` — ""I am sorry, but analysis of your data has shown your potential to be lacking."…"
  - [UAFNiaTextSuitedP1](UAFNiaTextSuitedP1.md) · `CMSNTextSuitedPart1` — ""According to the record and the papers you have submitted, you are one of the suitable ca…"
  - [UAFNiaTextSuitedP1WithRecommendation](UAFNiaTextSuitedP1WithRecommendation.md) · `CMSNTextSuitedPart1Rec` — ""According to the record and the papers you have submitted along with the recommendation y…"
  - [UAFNiaTextSuitedP2](UAFNiaTextSuitedP2.md) · `CMSNTextSuitedPart2` — ""If you are absolutely sure, then you may sign the tablet in front of you" A tablet appear…"
  - [UAFNiaTextWelcomeP1](UAFNiaTextWelcomeP1.md) · `CMSNTextWelcomePart1` — ""Alright, with this you are now welcomed to UAF, access and privileges will now be availab…"
  - [UAFNiaTextWelcomeP2](UAFNiaTextWelcomeP2.md) · `CMSNTextWelcomePart2` — ""Anything else I can do for you?"…"
  - [UAFNiaTextChangeMind](UAFNiaTextChangeMind.md) · `CMSNTextChangeMind` — ""Ah, okay, I always have a suspicion that you were not ready for it anyway, as long as not…"
  - [UAFNiaResignAskToConfirm](UAFNiaResignAskToConfirm.md) · `CMSNResignAskToConfirm` — ""You are sure about this?" The administrator glares at you sharply.…"
  - [UAFNiaResignConfirmed](UAFNiaResignConfirmed.md) · `CMSNResignConfirmed` — ""Well, alright, your access to $theFaction 's Infrastructure and Facilities are now revoke…"
  - [UAFNiaResignCancelled](UAFNiaResignCancelled.md) · `CMSNResignCancelled` — ""Well, maybe stop playing pranks like this next time."…"
  - [UAFNiaDoesNotMeetCriteria](UAFNiaDoesNotMeetCriteria.md) · `DialogOptionSelected`
  - [UAFNiaMeetsCriteria](UAFNiaMeetsCriteria.md) · `DialogOptionSelected`
  - [UAFNiaMeetsCriteria2](UAFNiaMeetsCriteria2.md) · `DialogOptionSelected`
  - [UAFNiaAccept](UAFNiaAccept.md) · `DialogOptionSelected`
  - [UAFNiaAskPardon](UAFNiaAskPardon.md) · `PopulateOptions`
  - [UAFNiaAskPardon2](UAFNiaAskPardon2.md) · `DialogOptionSelected` — ""You know I am still disappointed in you, right?" She sighs and continues. "I had such a h…"
  - [UAFNiaAskPardon3](UAFNiaAskPardon3.md) · `DialogOptionSelected` — ""Well, I can see you are still willing to have a good relation, I understand." She finally…"
  - [UAFNiaAskPardon4](UAFNiaAskPardon4.md) · `DialogOptionSelected`
  - [UAFNiaAskPardonCancel](UAFNiaAskPardonCancel.md) · `DialogOptionSelected`
- _END Commissions_
- **Missions, change text for mission todo**
  - [UAFNiaNoMissions](UAFNiaNoMissions.md) · `ContactPreMissionListText` — ""There are no available missions for you at the moment, try coming back later." OR You can…"
  - [UAFNiaNoMissionsSuspend](UAFNiaNoMissionsSuspend.md) · `ContactPreMissionListText` — ""According to my files, there are no suitable mission that outsider like you might take ri…"
  - [UAFNiaOneMission](UAFNiaOneMission.md) · `ContactPreMissionListText` — ""That's one mission available, you might want to take it." Nia said as the prompt appears …"
  - [UAFNiaMultipleMission](UAFNiaMultipleMission.md) · `MHPostMissionListText` — ""So, anything sounds good for you right now?" Prompts appear shortly after her explainatio…"
  - [UAFNiaContactPrintAcceptText](UAFNiaContactPrintAcceptText.md) · `ContactPrintAcceptText` — ""Alright, hopefully you can do it well, $playerName." OR "Don't disappoint me, alright?" O…"
- _END Missions_

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$mh_doNotPrintBlurbs` | [UAFNiaOneMission](UAFNiaOneMission.md) | – |
| `$player.UAFNiaRecommendation` | [UAFNiaResignConfirmed](UAFNiaResignConfirmed.md) | – |
| `$player.UAFNiaRecommendation2` | [UAFNiaResignConfirmed](UAFNiaResignConfirmed.md) | – |
| `$player.UAFNiaRecommendationInt` | [UAFNiaResignConfirmed](UAFNiaResignConfirmed.md) | – |
| `$player.betrayedUAF` | [UAFNiaResignConfirmed](UAFNiaResignConfirmed.md) | [UAFNiaAskPardon](UAFNiaAskPardon.md) |
| `$player.hasUAFRecommendation` | – | [UAFNiaAskForCommissionOptCriteriaMetRec](UAFNiaAskForCommissionOptCriteriaMetRec.md), [UAFNiaAskForCommissionOptRec](UAFNiaAskForCommissionOptRec.md) |
