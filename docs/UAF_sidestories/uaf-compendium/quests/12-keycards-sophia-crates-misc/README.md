# Keycard store, Sophia, crates and misc hooks

_[All quest lines](../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

```mermaid
flowchart TD
  n0["uaf_nex_NGCPickStartingShips"]
  n1["UAFKeycardStoreRumorsBarEvent"]
  n2["UAFKeycardStoreRumorsBarEventStart"]
  n3["UAFKeycardStoreRumorsBarEventCont"]
  n4["UAFKeycardStoreRumorsBarEventEnd"]
  n5["UAFdefaultNarumiGreeting"]
  n6["UAFKeycardPersonGreeting"]
  n7["UAFKeycardInit"]
  n8["UAFKeycardPersonInfo"]
  n9["UAFKeycardPlaceInfo"]
  n10["UAFKeycardAskForPermission"]
  n11["UAFKeycardPayForpermission"]
  n12["UAFDefaultScreenAfterDialogs"]
  n13["UAFSophiaEncounter"]
  n14["UAfSophiaEndOfEncounter1"]
  n15["UAfSophiaTotalEnd"]
  n16["UAFSophiaAcceptOffer"]
  n17["UAFSophiaAskedForDetails"]
  n18["UAFSophiaAskedForDetails2"]
  n19["UAFSophiaAskedForDetails3"]
  n20["UAFSophiaAskedForDetails4"]
  n21["UAFSophiaAskedForDetails5"]
  n22["UAfFSophiaAccept"]
  n23["UAFSophiaDecline"]
  n24["UAFPhanexInit"]
  n25["UafCratesInit"]
  n26["UafCratesTextInitBase"]
  n27["UafCratesTextInitGood"]
  n28["UafCratesTextInitVeryGood"]
  n29["UafCratesPasswordCheck"]
  n30["UafCraesPasswordHavePassword"]
  n31["UafCraesPasswordDontHavePassword"]
  n32["UafCratesLootGeneration"]
  n33["UafCratesPreLootGeneratiron"]
  n34["uaf_cmsn_askForCommissionOpt"]
  n35["UafOpenMhubOptionSel"]
  n36["UAFMarketBarManipulator"]
  n37["UAFAccessKeycardFromFavMenu"]
  n38["UAFAccessKeycardFromFavMenuOp"]
  s0(["▶ Trigger: ExerelinNGCStep3"])
  s0 --> n0
  s1(["▶ Trigger: AddBarEvents"])
  s1 --> n1
  s2(["▶ Trigger: PickGreeting"])
  s2 --> n5
  s3(["▶ Trigger: PopulateOptions"])
  s3 --> n6
  s4(["▶ Option added by Java code: UAF_keycard_init"])
  s4 --> n7
  s5(["▶ Option added by Java code: UAF_keycard_person_info"])
  s5 --> n8
  s6(["▶ Option added by Java code: UAF_keycard_place_info"])
  s6 --> n9
  s7(["▶ Option added by Java code: UAF_keycard_ask"])
  s7 --> n10
  s8(["▶ Option added by Java code: uaf_entry_fee_payment"])
  s8 --> n11
  s9(["▶ Option added by Java code: uaf_default_menu"])
  s9 --> n12
  s10(["▶ Option added by Java code: marketVisitBar"])
  s10 --> n13
  s11(["▶ Option added by Java code: uaf_solvi_guns_fire"])
  s11 --> n24
  s12(["▶ Trigger: OpenInteractionDialog"])
  s12 --> n25
  s3 --> n34
  s13(["▶ Option added by Java code: mh_open"])
  s13 --> n35
  s10 --> n36
  s3 --> n37
  n1 -->|"Take a seat near the group and listen"| n2
  n2 -->|"Continue listening"| n3
  n3 -->|"Keep listening"| n4
  n13 -->|"Accept her drink"| n16
  n13 -->|"Refuse"| n14
  n14 -->|"The strange woman leaves. You decide to not pay it any mind and go about your business"| n15
  n16 -->|"Who are you?"| n17
  n17 -->|"Continiue"| n18
  n18 -->|"Take a sip"| n19
  n19 -->|"So, what do you want to talk about?"| n20
  n20 -->|"What is offer then?"| n21
  n21 -->|"Accept"| n22
  n21 -->|"Refuse"| n23
  n22 -->|"Go back to bar"| n15
  n23 -->|"Go back to bar"| n15
  n24 -->|"Accept"| n22
  n24 -->|"Refuse"| n23
  n25 -->|"Proceed with the recovery and salvaging operation"| n29
  f0{{"⚙ UAFCrateInitText"}}
  f0 -.-> n26
  f0 -.-> n27
  f0 -.-> n28
  n25 -.-> f0
  f1{{"⚙ UAFAreCratesProtected"}}
  f1 -.-> n30
  f1 -.-> n31
  n29 -.-> f1
  n30 -->|"Attempt to open crates"| n32
  n31 -->|"Nods and acknowledges his concerns"| n33
  n33 -->|"Recover the materials"| n32
  x0>"↗ cmsn_meetsCriteria_uaf<br/>(Fleet greetings, Nia commission intro, keycard tu…)"]
  n34 -->|"#quot;I'd like to be commissioned by UAF#quot; (if $faction.id == uaf; Commission playerMeetsCriter…"| x0
  x1>"↗ UAFNiaAskForCommissionOptCriteriaMet<br/>(Nia Auroria: chat hub, gifts, access levels, comm…)"]
  n34 -->|"#quot;I'd like to be commissioned by UAF#quot; (if $id == uaf_niaauroria score:100; Commission play…"| x1
  x2>"↗ UAFNiaDoesNotMeetCriteria<br/>(Nia Auroria: chat hub, gifts, access levels, comm…)"]
  n34 -->|"#quot;I'd like to be commissioned by UAF#quot; (if $id == uaf_niaauroria; !UAFCommission playerMeet…"| x2
  x3>"↗ UAFNiaMeetsCriteria<br/>(Nia Auroria: chat hub, gifts, access levels, comm…)"]
  n34 -->|"#quot;I'd like to be commissioned by UAF#quot; (if $id == uaf_niaauroria; UAFCommission playerMeets…"| x3
  x4>"↗ UAFMimicCustomBountyBlurbMHOpenText<br/>(Lingering Echoes (Lyora), Davos 'The Crow', Mimic…)"]
  f2{{"⚙ MHOpenText"}}
  f2 -.-> x4
  n35 -.-> f2
  n37 -->|"Access the Special Trade Zone"| n38
  h0{{"↺ FireAll PopulateOptions"}}
  n5 -.-> h0
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class n15 endNode
  class s0,s1,s2,s3,s4,s5,s6,s7,s8,s9,s10,s11,s12,s13 startNode
```


## Events

- **NexHacks**
  - [uaf_nex_NGCPickStartingShips](uaf_nex_NGCPickStartingShips.md) · `ExerelinNGCStep3`
- _END NexHacks_
- **Keycard rumors**
  - [UAFKeycardStoreRumorsBarEvent](UAFKeycardStoreRumorsBarEvent.md) · `AddBarEvents`
  - [UAFKeycardStoreRumorsBarEventStart](UAFKeycardStoreRumorsBarEventStart.md) · `DialogOptionSelected` — ""Hey, you guys ever heard of a special economic zone on Favonius?" A guy takes a huge gulp…"
  - [UAFKeycardStoreRumorsBarEventCont](UAFKeycardStoreRumorsBarEventCont.md) · `DialogOptionSelected` — "He continues, "The trading zone doesn't accept standard sector credits. They only do trans…"
  - [UAFKeycardStoreRumorsBarEventEnd](UAFKeycardStoreRumorsBarEventEnd.md) · `DialogOptionSelected` — "The second man bursts out laughing. "Hah! I didn't know you were into Neukos. If your prev…"
- **Keycard Person**
  - [UAFdefaultNarumiGreeting](UAFdefaultNarumiGreeting.md) · `PickGreeting` — ""Greetings, starfarer. Might you be interested in this group discount for the new resort o…"
  - [UAFKeycardPersonGreeting](UAFKeycardPersonGreeting.md) · `PopulateOptions`
  - [UAFKeycardInit](UAFKeycardInit.md) · `DialogOptionSelected`
  - [UAFKeycardPersonInfo](UAFKeycardPersonInfo.md) · `DialogOptionSelected` — ""I am a Crown Princess-Type Neuko android model, NRU-M1, Narumi for short!" The bot answer…"
  - [UAFKeycardPlaceInfo](UAFKeycardPlaceInfo.md) · `DialogOptionSelected` — ""The Special Economics Zone is a place for commercial and cultural exchange; it is located…"
  - [UAFKeycardAskForPermission](UAFKeycardAskForPermission.md) · `DialogOptionSelected` — ""Ah, interested in checking out the trade hub? I would happily upgrade your clearance leve…"
  - [UAFKeycardPayForpermission](UAFKeycardPayForpermission.md) · `DialogOptionSelected` — ""A wise choice, starfarer-san~!" The cheerful android smiles and gestures to hand over you…"
  - [UAFDefaultScreenAfterDialogs](UAFDefaultScreenAfterDialogs.md) · `DialogOptionSelected`
- **Sophia Unlocking**
  - [UAFSophiaEncounter](UAFSophiaEncounter.md) · `DialogOptionSelected`
  - [UAfSophiaEndOfEncounter1](UAfSophiaEndOfEncounter1.md) · `DialogOptionSelected`
  - [UAfSophiaTotalEnd](UAfSophiaTotalEnd.md) · `DialogOptionSelected`
  - [UAFSophiaAcceptOffer](UAFSophiaAcceptOffer.md) · `DialogOptionSelected`
  - [UAFSophiaAskedForDetails](UAFSophiaAskedForDetails.md) · `DialogOptionSelected`
  - [UAFSophiaAskedForDetails2](UAFSophiaAskedForDetails2.md) · `DialogOptionSelected`
  - [UAFSophiaAskedForDetails3](UAFSophiaAskedForDetails3.md) · `DialogOptionSelected`
  - [UAFSophiaAskedForDetails4](UAFSophiaAskedForDetails4.md) · `DialogOptionSelected`
  - [UAFSophiaAskedForDetails5](UAFSophiaAskedForDetails5.md) · `DialogOptionSelected`
  - [UAfFSophiaAccept](UAfFSophiaAccept.md) · `DialogOptionSelected`
  - [UAFSophiaDecline](UAFSophiaDecline.md) · `DialogOptionSelected`
- **Phanex funny thing**
  - [UAFPhanexInit](UAFPhanexInit.md) · `DialogOptionSelected`
- **Uaf Crates**
  - [UafCratesInit](UafCratesInit.md) · `OpenInteractionDialog` — "Your $shipOrFleet approaches $aOrAn $nameInText.…"
  - [UafCratesTextInitBase](UafCratesTextInitBase.md) · `UAFCrateInitText` — "The identifier responds positively to the signals emitting from the unattended cargo crate…"
  - [UafCratesTextInitGood](UafCratesTextInitGood.md) · `UAFCrateInitText`
  - [UafCratesTextInitVeryGood](UafCratesTextInitVeryGood.md) · `UAFCrateInitText`
  - [UafCratesPasswordCheck](UafCratesPasswordCheck.md) · `DialogOptionSelected`
  - [UafCraesPasswordHavePassword](UafCraesPasswordHavePassword.md) · `UAFAreCratesProtected` — "There is password to…"
  - [UafCraesPasswordDontHavePassword](UafCraesPasswordDontHavePassword.md) · `UAFAreCratesProtected` — "Once confirming the crates and the surrounding area to be safe, you order for the crates’ …"
  - [UafCratesLootGeneration](UafCratesLootGeneration.md) · `DialogOptionSelected`
  - [UafCratesPreLootGeneratiron](UafCratesPreLootGeneratiron.md) · `DialogOptionSelected` — "You ask for the destruction of the crates once the materials are safely recovered. The que…"
- **UAF Commision**
  - [uaf_cmsn_askForCommissionOpt](uaf_cmsn_askForCommissionOpt.md) · `PopulateOptions`
- **UAF Bounty Hijacking**
  - [UafOpenMhubOptionSel](UafOpenMhubOptionSel.md) · `DialogOptionSelected`
  - [UAFMarketBarManipulator](UAFMarketBarManipulator.md) · `DialogOptionSelected`
- **UAF KeycardTwo**
  - [UAFAccessKeycardFromFavMenu](UAFAccessKeycardFromFavMenu.md) · `PopulateOptions`
  - [UAFAccessKeycardFromFavMenuOp](UAFAccessKeycardFromFavMenuOp.md) · `DialogOptionSelected`

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$faction.id` | – | [UAFKeycardStoreRumorsBarEvent](UAFKeycardStoreRumorsBarEvent.md), [UAFMarketBarManipulator](UAFMarketBarManipulator.md), [UAFSophiaEncounter](UAFSophiaEncounter.md), [uaf_cmsn_askForCommissionOpt](uaf_cmsn_askForCommissionOpt.md) |
| `$global.UAFKeycardStoreRumors` | [UAFKeycardStoreRumorsBarEventEnd](UAFKeycardStoreRumorsBarEventEnd.md) | [UAFKeycardStoreRumorsBarEvent](UAFKeycardStoreRumorsBarEvent.md) |
| `$global.UAFKeycardStoreUnlockedNarumi` | [UAFKeycardPayForpermission](UAFKeycardPayForpermission.md) | [UAFKeycardStoreRumorsBarEvent](UAFKeycardStoreRumorsBarEvent.md) |
| `$global.uaf_have_perm_for_shop` | – | [UAFAccessKeycardFromFavMenu](UAFAccessKeycardFromFavMenu.md) |
| `$global.uaf_sophia_init` | – | [UAFSophiaEncounter](UAFSophiaEncounter.md) |
| `$global.uaf_spoken_with_sophia` | [UAFSophiaEncounter](UAFSophiaEncounter.md) | [UAFSophiaEncounter](UAFSophiaEncounter.md) |
| `$market.id` | – | [UAFAccessKeycardFromFavMenu](UAFAccessKeycardFromFavMenu.md), [UAFKeycardStoreRumorsBarEvent](UAFKeycardStoreRumorsBarEvent.md) |
| `$market.isHidden` | – | [UAFKeycardStoreRumorsBarEvent](UAFKeycardStoreRumorsBarEvent.md) |
| `$personFaction.id` | – | [UafOpenMhubOptionSel](UafOpenMhubOptionSel.md) |
| `$playerFaction` | – | [uaf_nex_NGCPickStartingShips](uaf_nex_NGCPickStartingShips.md) |
