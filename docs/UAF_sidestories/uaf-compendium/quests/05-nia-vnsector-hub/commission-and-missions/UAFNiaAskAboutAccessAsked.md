# UAFNiaAskAboutAccessAsked

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list · rules.csv row 840 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAboutAccessAsked`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_askhowtocomm`.
- **Reached from:**
  - [UAFNiaAskAboutAccess](UAFNiaAskAboutAccess.md) (option: ""How do I gain access to UAF infrastructures?"")

## Conditions and variables checked

```
$option == uaf_askhowtocomm
```

Variables / flags checked: `$option`

## Text shown

Extra text added by script:

```
AddText "\"Oh, you are interested in accessing those? Well..\""
AddText "\"I'll need to assess your capability first, most people don't really get to access UAF infrastructure, you see. We only grant those with UAF Commissions the access. Unfortunately, you are not a suitable candidate for now, if you can help this station with some of its problem, I'll consider it."
```

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
AddText "\"Oh, you are interested in accessing those? Well..\""
AddText "\"I'll need to assess your capability first, most people don't really get to access UAF infrastructure, you see. We only grant those with UAF Commissions the access. Unfortunately, you are not a suitable candidate for now, if you can help this station with some of its problem, I'll consider it."
SetTextHighlights "UAF Commissions\""
```
