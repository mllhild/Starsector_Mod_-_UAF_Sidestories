# UAFRoboQueenAskingPermit

_Quest line: Queen Aeria and Roboqueen / Roboqueen conversations · rules.csv row 1178 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenAskingPermit`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFRoboqueenAskPermit`.
- **Reached from:**
  - [UAFRoboQueenAskPermit](UAFRoboQueenAskPermit.md) (option: "Ask for access to the Automata Surplus market")

## Conditions and variables checked

```
$option == UAFRoboqueenAskPermit
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFAutomataSubmarketPermit = true
```

## Text shown

> "How bold of you to request access to the surplus market of our experimental cutting-edge Automata hardware. Please wait a moment while I check on your profile." the Automata Queen said as she opened and scrolled along your profile. You feel like she doesn't need to do all that physically as she is after all, connected to the whole network but she is probably doing it just to give you a sense of familiarity. 
>
> When she's done, she closed it down and transferred the display to the holo-pad on the table. Allowing you to see that you have been given approval to access to the Lunamun's Automata logistics hub. "Request approved, you have been higher clearance level which will allow you to purchase our high-end hardware."
>
> "Is there anything else you need?"

## Images shown

_No image change._

## Player options

- **"Thank you!"** (`UAFRoboqueenAskPermitDone`)
  - Leads to: [UAFRoboQueenAskingPermitDone](UAFRoboQueenAskingPermitDone.md)
  - Availability: always shown

## Full script

```
$player.UAFAutomataSubmarketPermit = true
```
