# UAFBarLingeringEchoesBarMoreInfoAboutTargetAlt

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1624 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesBarMoreInfoAboutTargetAlt`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_LingeringEcho_MoreIntel`.
- **Reached from:**
  - [UAFBarLingeringEchoesBarAfterReady2](UAFBarLingeringEchoesBarAfterReady2.md) (option: ""Tell me more about this target."")

## Conditions and variables checked

```
$option == UAF_LingeringEcho_MoreIntel score:1000
$faction.rel == FRIENDLY
```

Variables / flags checked: `$faction.rel`, `$option`

## Text shown

> The Vice Admiral hesitates at first but shares more details to you that are otherwise classified and restricted from non-military personnel. "We're about to wage a hunt against a fleet of our own. We'd like to presume that they are captured ships, piloted by the Persean Sector adversaries… but both the IDENT and DNS codes showed all green. We also have no reports of any missing navy assets as of late."
>
> "Commodore Lyora, conduct internal security checks and report back to me as soon as possible. I will order the Third Fleet to do the same."
>
> Lyora salutes and proceeds to call her command staff. "Understood, sir."

## Images shown

_No image change._

## Player options

- **"Ask what to expect"** (`UAF_LingeringEcho_AskWhatToExpect`)
  - Leads to: [UAFBarLingeringEchoesBarExpectationsPart1](UAFBarLingeringEchoesBarExpectationsPart1.md)
  - Availability: always shown

## Full script

```
(empty)
```
