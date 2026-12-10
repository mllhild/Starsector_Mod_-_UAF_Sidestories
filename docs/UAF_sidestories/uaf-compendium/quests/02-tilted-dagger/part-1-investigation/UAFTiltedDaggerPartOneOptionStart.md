# UAFTiltedDaggerPartOneOptionStart

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 39 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneOptionStart`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_BarEvent`.
- **Reached from:**
  - [UAFBarTiltedDaggerPartOneInitialize](UAFBarTiltedDaggerPartOneInitialize.md) (bar event: "Attempt to communicate with the nervous pilot")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_BarEvent
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFTiltedDaggerHasMetYimie = true
```

## Text shown

> As you approach the pilot, before you can even open your mouth, she grabs you and pulls you into the booth, and hugs you tightly. You are surprised at first, when you hear some Military Police officers walking past, questioning other patrons about a blonde woman. As they approach, you instinctively put your arms around her.
>
> You take advantage of a passing group of off-duty crew, using them to mask your escape. A few enthusiastic ones jovially bump into you, and they engage you and your companion in spontaneous conversation. In a matter of minutes you blend in with the throng travelling with them to destinations unknown. The woman grips your hand tightly even after you leave the MPs and the crowd far behind.

## Images shown

- Conversation with (portrait) `uaf_yimie`

## Player options

- **"Continue"** (`UAFTiltedDaggerPartOne_YimieIntroduction`)
  - Leads to: [UAFTiltedDaggerPartOneYimieIntroduction](UAFTiltedDaggerPartOneYimieIntroduction.md)
  - Availability: always shown

## Full script

```
BeginConversation uaf_yimie true true
$player.UAFTiltedDaggerHasMetYimie = true
```
