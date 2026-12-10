# UAFMysteriousKittenSeen

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 489 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenSeen`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenSeen`.
- **Reached from:**
  - [UAFMysteriousKitten](UAFMysteriousKitten.md) (bar event: "Approach the shadowy silhouette ")

## Conditions and variables checked

```
$option == UAFMysteriousKittenSeen
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFSeenMysteriousFigure = true
```

## Text shown

> It quickly jumps away, faster than anything you have ever witnessed. You are now left wondering if it is a malevolent demon or a benevolent creature... thing.. The speed of that creature brings to mind a legendary ship that barrels toward an enemy fleet at lightspeed in order to escape encirclement.
>
> You blink. It seems to have disappeared from your vicinity.

## Images shown

_No image change._

## Player options

- **"Attempt to capture it"** (`UAFMysteriousKittenSeenAgain`)
  - Leads to: [UAFMysteriousKittenApproach](UAFMysteriousKittenApproach.md)
  - Availability: always shown

## Full script

```
$player.UAFSeenMysteriousFigure = true
```
