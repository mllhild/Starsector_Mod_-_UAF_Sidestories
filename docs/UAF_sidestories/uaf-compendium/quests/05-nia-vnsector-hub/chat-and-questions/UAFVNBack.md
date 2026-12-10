# UAFVNBack

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 695 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFVNBack`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFVNBackOption`.
- **Reached from:**
  - [UAFVNAskMarketRoboResp](UAFVNAskMarketRoboResp.md) (option: ""I see, thanks!"")
  - [UAFVNAskMarketQueenResp](UAFVNAskMarketQueenResp.md) (option: ""I see, thanks!"")
  - [UAFVNAskAlexandraResonatorRespNo](UAFVNAskAlexandraResonatorRespNo.md) (option: ""I see, thanks!"")
  - [UAFVNAskAlexandraResonatorResp](UAFVNAskAlexandraResonatorResp.md) (option: ""Thank you!"")
  - [UAFVNAskSnackNia](UAFVNAskSnackNia.md) (option: ""I see. Thank you for indulging my curiosity."")
  - [UAFVNAskSnackAlexandra](UAFVNAskSnackAlexandra.md) (option: ""I'll see what I can do. Thank you for your time, Lady Alexandra."")
  - [UAFVNAskSnackQueen](UAFVNAskSnackQueen.md) (option: ""I will consult my quartermaster, your majesty."")
  - [UAFVNAskSnackRoboQueen](UAFVNAskSnackRoboQueen.md) (option: ""Thank you for your time."")
  - [UAFVNAskSnackInari](UAFVNAskSnackInari.md) (option: ""I see, thanks!"")
  - [UAFVNAskSnackGeneral](UAFVNAskSnackGeneral.md) (option: ""Okay."")

## Conditions and variables checked

```
$option == UAFVNBackOption
```

Variables / flags checked: `$option`

## Text shown

_No text._

## Images shown

_No image change._

## Player options

_No options of its own._

Also runs: `FireAll UAF_PopulateVNSector` (generic/shared menu trigger)

## Full script

```
FireAll UAF_PopulateVNSector
```
