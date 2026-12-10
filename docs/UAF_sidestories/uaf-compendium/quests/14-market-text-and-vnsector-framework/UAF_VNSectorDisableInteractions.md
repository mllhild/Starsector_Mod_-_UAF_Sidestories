# UAF_VNSectorDisableInteractions

_Quest line: Market flavour text and VNSector framework · rules.csv row 1743 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAF_VNSectorDisableInteractions`

## How it starts / trigger

- **Trigger:** `UAF_PopulateVNSector`
- Fired by the game or the mod's Java code whenever `UAF_PopulateVNSector` runs and the conditions below are true.

## Conditions and variables checked

```
$UAF_VNS_Interacted
```

Variables / flags checked: `$UAF_VNS_Interacted`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
UAF_VNSectorTime "$UAF_VNS_Interacted" "$UAF_VNS_InteractedDGS"
SetTooltip UAF_VNS_ComplimentReply "It is too soon to use this action again. You must wait for $UAF_VNS_InteractedDGS."
SetTooltipHighlights UAF_VNS_ComplimentReply $UAF_VNS_InteractedDGS
SetEnabled UAF_VNS_ComplimentReply false
SetTooltip UAF_VNS_InsultReply "It is too soon to use this action again. You must wait for $UAF_VNS_InteractedDGS."
SetTooltipHighlights UAF_VNS_InsultReply $UAF_VNS_InteractedDGS
SetEnabled UAF_VNS_InsultReply false
```
