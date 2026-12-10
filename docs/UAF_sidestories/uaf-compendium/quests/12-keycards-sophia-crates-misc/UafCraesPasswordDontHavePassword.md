# UafCraesPasswordDontHavePassword

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1589 · [back to chart](README.md)_

## Event name (rules.csv id)

`UafCraesPasswordDontHavePassword`

## How it starts / trigger

- **Trigger:** `UAFAreCratesProtected`
- **Reached from:**
  - [UafCratesPasswordCheck](UafCratesPasswordCheck.md) (script: "FireBest UAFAreCratesProtected")

## Conditions and variables checked

```
$tag:uaf_crate score:10000
!UAFPassword doesHavePassword
```

Variables / flags checked: `$tag`

## Text shown

> Once confirming the crates and the surrounding area to be safe, you order for the crates’ recovery and salvaging. On closer inspection once the crates are brought back onboard your ships, you discover that the crates are dated much older than expected. If the date is any indication, based on the Auroran’s own dating system, they were abandoned long before the Federation had made itself known to the Sector. 
>
> "They've been out here for so long, probably completely forgotten about them by now,” one of your officers notes. "We should remove any markings and destroy the crates after we finish recovering its contents. It would be troublesome if the Aurorans caught wind of us salvaging what’s technically still theirs.”

## Images shown

_No image change._

## Player options

- **"Nods and acknowledges his concerns"** (`uaf_salvage1`)
  - Leads to: [UafCratesPreLootGeneratiron](UafCratesPreLootGeneratiron.md)
  - Availability: always shown

## Full script

```
(empty)
```
