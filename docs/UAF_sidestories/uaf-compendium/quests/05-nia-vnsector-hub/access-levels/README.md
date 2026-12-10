# Nia Auroria: chat hub, gifts, access levels, commission, missions: Access levels 1-3 and Omniscan

_[Nia Auroria: chat hub, gifts, access levels, commission, missions](../README.md) · [All quest lines](../../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

_Node names drop the shared prefix `UAFNiaAskAccess` (so `UAFNiaAskAccessXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["ISInd"]
  n1["Start"]
  n2["Cancel"]
  n3["CancelSelect"]
  n4["Lv1"]
  n5["Lv1Response"]
  n6["Lv1Response2"]
  n7["Lv1Grant"]
  n8["Lv1ResponseB"]
  n9["Lv2"]
  n10["Lv2Response"]
  n11["Lv2Sign"]
  n12["Lv2Cancel"]
  n13["Lv2ResponseB"]
  n14["Lv2ResponseB2"]
  n15["Lv2ResponseBDone"]
  n16["Lv2Bakery"]
  n17["Lv2BakeryResponse"]
  n18["Lv2BakerySign"]
  n19["Lv2BakeryCancel"]
  n20["Lv3"]
  n21["Lv3Response"]
  n22["Lv3Response2"]
  n23["Lv3Cancel"]
  n24["Lv3ResponseB"]
  n25["Lv3Response2B"]
  n26["Omniscan"]
  n27["Omniscan2"]
  n28["OmniscanOkResponse"]
  n29["OmniscanAcquired"]
  n30["OmniscanAcquiredB"]
  n31["OmniscanAcquiredC"]
  s0(["▶ Trigger: UAF_PopulateVNSector"])
  s0 --> n0
  n0 -->|"Ask about UAF Access"| n1
  f0{{"⚙ AskAccessOptions"}}
  f0 -.-> n2
  f0 -.-> n4
  f0 -.-> n9
  f0 -.-> n16
  f0 -.-> n20
  f0 -.-> n26
  n1 -.-> f0
  n2 -->|"Nevermind"| n3
  n4 -->|"Request the access of Nur Processing Plant (if $id == uaf_niaauroria)"| n5
  n4 -->|"Request the access of Nur Processing Plant (if $id == uaf_niaauroria; $player.betrayedUAF)"| n8
  n5 -->|"Continue"| n6
  n6 -->|"Say thank you and cut the comm link"| n7
  n8 -->|"Say thank you and cut the comm link"| n7
  n9 -->|"Ask about UAF Affiliate Program. (if $id == uaf_niaauroria)"| n10
  n9 -->|"Ask about UAF Affiliate Program. (if $id == uaf_niaauroria; $player.betrayedUAF)"| n13
  n10 -->|"Sign the papers right away"| n11
  n10 -->|"Nevermind, I changed my mind."| n12
  n13 -->|"Say you understand"| n14
  n14 -->|"Say thank you and cut the comm link"| n15
  n16 -->|"Ask about making a branch of UAF Interdimensional Confectionary"| n17
  n17 -->|"Sign the papers right away"| n18
  n17 -->|"Nevermind, I changed my mind."| n19
  n20 -->|"Request the audience with the Monarch (if $id == uaf_niaauroria)"| n21
  n20 -->|"Request the audience with the Monarch (if $id == uaf_niaauroria; $player.betrayedUAF)"| n24
  n21 -->|"Try to convince her (if $id == uaf_niaauroria)"| n22
  n21 -->|"Try to convince her (if $id == uaf_niaauroria; $player.betrayedUAF)"| n25
  n21 -->|"Don't push it further"| n23
  n24 -->|"Try to convince her (if $id == uaf_niaauroria)"| n22
  n24 -->|"Try to convince her (if $id == uaf_niaauroria; $player.betrayedUAF)"| n25
  n24 -->|"Don't push it further"| n23
  n26 -->|"Ask about the hidden Eyeseau feature (if !$player.UAFAcquiredResonator)"| n27
  n26 -->|"Ask about the hidden Eyeseau feature (if $player.UAFAcquiredResonator)"| n29
  n27 -->|"#quot;I'll get the device at Nur.#quot;"| n28
  n27 -->|"#quot;Nevermind.#quot;"| n3
  n29 -->|"Go towards the docking bay"| n30
  n30 -->|"Thank her"| n31
  h0{{"↺ FireAll UAF_PopulateVNSector"}}
  n3 -.-> h0
  h1{{"↺ FireAll PopulateOptions"}}
  n7 -.-> h1
  n11 -.-> h1
  n12 -.-> h1
  n15 -.-> h1
  n18 -.-> h1
  n19 -.-> h1
  n22 -.-> h1
  n23 -.-> h1
  n25 -.-> h1
  n28 -.-> h1
  n31 -.-> h1
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class s0 startNode
```


## Events

- **Nia - List of Access**
  - [UAFNiaAskAccessISInd](UAFNiaAskAccessISInd.md) · `UAF_PopulateVNSector`
  - [UAFNiaAskAccessStart](UAFNiaAskAccessStart.md) · `DialogOptionSelected`
  - [UAFNiaAskAccessCancel](UAFNiaAskAccessCancel.md) · `AskAccessOptions`
  - [UAFNiaAskAccessCancelSelect](UAFNiaAskAccessCancelSelect.md) · `DialogOptionSelected`
- **Level 1 - Meeting with Alexandra**
  - [UAFNiaAskAccessLv1](UAFNiaAskAccessLv1.md) · `AskAccessOptions`
  - [UAFNiaAskAccessLv1Response](UAFNiaAskAccessLv1Response.md) · `DialogOptionSelected` — ""So, you are telling me you want to have an access to the Nur Processing Plant? You are on…"
  - [UAFNiaAskAccessLv1Response2](UAFNiaAskAccessLv1Response2.md) · `DialogOptionSelected` — ""However, you have proven to be useful and loyal, atleast from my observation." She sighs …"
  - [UAFNiaAskAccessLv1Grant](UAFNiaAskAccessLv1Grant.md) · `DialogOptionSelected` — ""Anything else you need?"…"
  - [UAFNiaAskAccessLv1ResponseB](UAFNiaAskAccessLv1ResponseB.md) · `DialogOptionSelected` — ""I had to revoke your access since you were resigning your commission, but since you maint…"
- **Level 2 - Affiliate Bakery**
  - [UAFNiaAskAccessLv2](UAFNiaAskAccessLv2.md) · `AskAccessOptions`
  - [UAFNiaAskAccessLv2Response](UAFNiaAskAccessLv2Response.md) · `DialogOptionSelected` — ""Oh, so you've heard about the affiliate program? Yeah, its a new program proposed by the …"
  - [UAFNiaAskAccessLv2Sign](UAFNiaAskAccessLv2Sign.md) · `DialogOptionSelected` — ""Alright, good, you are now officially registered, don't forget to visit favonius to get y…"
  - [UAFNiaAskAccessLv2Cancel](UAFNiaAskAccessLv2Cancel.md) · `DialogOptionSelected` — ""That's fine, come back to me if you changed your mind later."…"
  - [UAFNiaAskAccessLv2ResponseB](UAFNiaAskAccessLv2ResponseB.md) · `DialogOptionSelected` — ""You understand that affiliate program is only available for those whom is commissioned by…"
  - [UAFNiaAskAccessLv2ResponseB2](UAFNiaAskAccessLv2ResponseB2.md) · `DialogOptionSelected` — ""Well, luckily, I still haven't burned your old papers" "Plus, you make up for resigning y…"
  - [UAFNiaAskAccessLv2ResponseBDone](UAFNiaAskAccessLv2ResponseBDone.md) · `DialogOptionSelected` — ""Anything else you need?"…"
  - [UAFNiaAskAccessLv2Bakery](UAFNiaAskAccessLv2Bakery.md) · `AskAccessOptions`
  - [UAFNiaAskAccessLv2BakeryResponse](UAFNiaAskAccessLv2BakeryResponse.md) · `DialogOptionSelected` — ""You are interested in making a branch? Great!" She ponders for a second, before continuin…"
  - [UAFNiaAskAccessLv2BakerySign](UAFNiaAskAccessLv2BakerySign.md) · `DialogOptionSelected` — ""Alright, good, you are now officially registered, don't forget to bring me your homemade …"
  - [UAFNiaAskAccessLv2BakeryCancel](UAFNiaAskAccessLv2BakeryCancel.md) · `DialogOptionSelected` — ""That's fine, come back to me if you changed your mind later."…"
- **Level 3 - Monarch's Audience**
  - [UAFNiaAskAccessLv3](UAFNiaAskAccessLv3.md) · `AskAccessOptions`
  - [UAFNiaAskAccessLv3Response](UAFNiaAskAccessLv3Response.md) · `DialogOptionSelected` — ""You want to have an audience with the queen?" The woman shakes her head in disbelief. "I …"
  - [UAFNiaAskAccessLv3Response2](UAFNiaAskAccessLv3Response2.md) · `DialogOptionSelected` — "The woman sighs. "Fine then, technically you are suitable to ask for such clearance anyway…"
  - [UAFNiaAskAccessLv3Cancel](UAFNiaAskAccessLv3Cancel.md) · `DialogOptionSelected`
  - [UAFNiaAskAccessLv3ResponseB](UAFNiaAskAccessLv3ResponseB.md) · `DialogOptionSelected` — ""Huh, you want to meet with the queen?" The woman sighs and shakes her head. "What a bold …"
  - [UAFNiaAskAccessLv3Response2B](UAFNiaAskAccessLv3Response2B.md) · `DialogOptionSelected` — "The woman sighs. "Fine then, technically you are suitable to ask for such clearance anyway…"
- **OMNISCAN**
  - [UAFNiaAskAccessOmniscan](UAFNiaAskAccessOmniscan.md) · `AskAccessOptions`
  - [UAFNiaAskAccessOmniscan2](UAFNiaAskAccessOmniscan2.md) · `DialogOptionSelected` — ""You want that activated? Hmm..." The administrator ponders for a moment. "Sure, I can act…"
  - [UAFNiaAskAccessOmniscanOkResponse](UAFNiaAskAccessOmniscanOkResponse.md) · `DialogOptionSelected` — ""Great, I'll be waiting for your return. Good luck out there."…"
  - [UAFNiaAskAccessOmniscanAcquired](UAFNiaAskAccessOmniscanAcquired.md) · `DialogOptionSelected` — ""I see, so you've acquired the device, then let us begin the preparation." "Please meet me…"
  - [UAFNiaAskAccessOmniscanAcquiredB](UAFNiaAskAccessOmniscanAcquiredB.md) · `DialogOptionSelected` — ""Here at last." You can see the figure of The Administrator already waiting on the docking…"
  - [UAFNiaAskAccessOmniscanAcquiredC](UAFNiaAskAccessOmniscanAcquiredC.md) · `DialogOptionSelected`
- _End catchup_

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$global.UAFNiaLynxQuestTrigger` | [UAFNiaAskAccessLv3Response2](UAFNiaAskAccessLv3Response2.md) | – |
| `$global.uaf_bakery_permit` | [UAFNiaAskAccessLv2BakerySign](UAFNiaAskAccessLv2BakerySign.md) | [UAFNiaAskAccessLv2Bakery](UAFNiaAskAccessLv2Bakery.md) |
| `$player.UAFAcquireResonatorStart` | [UAFNiaAskAccessOmniscanAcquiredB](UAFNiaAskAccessOmniscanAcquiredB.md), [UAFNiaAskAccessOmniscanOkResponse](UAFNiaAskAccessOmniscanOkResponse.md) | – |
| `$player.UAFAcquiredResonator` | [UAFNiaAskAccessOmniscanAcquiredB](UAFNiaAskAccessOmniscanAcquiredB.md) | [UAFNiaAskAccessOmniscan2](UAFNiaAskAccessOmniscan2.md), [UAFNiaAskAccessOmniscanAcquired](UAFNiaAskAccessOmniscanAcquired.md) |
| `$player.UAFNiaRecommendation` | – | [UAFNiaAskAccessLv1](UAFNiaAskAccessLv1.md), [UAFNiaAskAccessOmniscan](UAFNiaAskAccessOmniscan.md) |
| `$player.UAFNiaRecommendation2` | – | [UAFNiaAskAccessLv3](UAFNiaAskAccessLv3.md) |
| `$player.UAFNiaRecommendationInt` | – | [UAFNiaAskAccessLv2](UAFNiaAskAccessLv2.md) |
| `$player.UAFNiaSendingRegards` | [UAFNiaAskAccessLv3Response2](UAFNiaAskAccessLv3Response2.md), [UAFNiaAskAccessLv3Response2B](UAFNiaAskAccessLv3Response2B.md) | – |
| `$player.betrayedUAF` | – | [UAFNiaAskAccessLv1ResponseB](UAFNiaAskAccessLv1ResponseB.md), [UAFNiaAskAccessLv2ResponseB](UAFNiaAskAccessLv2ResponseB.md), [UAFNiaAskAccessLv2ResponseB2](UAFNiaAskAccessLv2ResponseB2.md), [UAFNiaAskAccessLv2ResponseBDone](UAFNiaAskAccessLv2ResponseBDone.md), [UAFNiaAskAccessLv3Response2B](UAFNiaAskAccessLv3Response2B.md), [UAFNiaAskAccessLv3ResponseB](UAFNiaAskAccessLv3ResponseB.md) |
