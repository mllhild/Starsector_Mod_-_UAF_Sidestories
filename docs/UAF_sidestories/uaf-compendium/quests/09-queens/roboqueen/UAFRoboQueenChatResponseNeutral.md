# UAFRoboQueenChatResponseNeutral

_Quest line: Queen Aeria and Roboqueen / Roboqueen conversations · rules.csv row 1171 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenChatResponseNeutral`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNS_Converse`.
- **Reached from:**
  - [VNSectorChatInd](../../05-nia-vnsector-hub/chat-and-questions/VNSectorChatInd.md) (option: "<Chat>") _[Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions]_

## Conditions and variables checked

```
$option == UAF_VNS_Converse score:100
$id == uaf_roboqueen
UAFRelationCheck ">" 0
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> "Apologies, starfarer. This unit is currently in the process of optimising station output. Projected efficiency gains are 0.0000000000000000001% in all areas. Please return when optimization procedures are concluded."
> OR
> "Apologies, starfarer. Several priority orders have been submitted. As a result, production is underway at 150% capacity and all central departments have been placed under administrative supervision until production quotas have been fulfilled."
> OR
> "Lunamun has some of the best hardware the Auroran Federation has to offer. Please direct all inquiries to sanctioned markets for all your hardware needs."
> OR
> "Starfarer. This unit has managed to increase efficiency in three departments. This has allowed for reallocation of an additional 60 minutes to your current visit." You have a nice conversation with AER-1A.
> OR
> "Starfarer, I detect no less than three compartments which could be improved. Hmm… Apologies, the optimization procedure is incompatible. I will research a better solution. Was there anything else you wanted?"
> OR
> "I hope you enjoyed your visit. I have taken the liberty of overseeing maintenance and sanitation of your ship myself. Scans indicate .000001% more contaminants have been removed than usual. Safe travels, starfarer."
> OR
> "Compliments are unnecessary, starfarer. Such concepts are inefficient for this unit."
> OR
> "Apologies, starfarer. This unit is unable to partake in refreshments at this time. The offer is appreciated, however. Enjoy them in place of this unit."
> OR
> "Greetings, starfarer. Your arrival is within calculations. Ready to receive you."
> OR
> "Persean Sector has always had high threat levels. This unit recommends acquiring suitable armaments for self-defence. Consider purchasing weapon systems from Lunamun markets. I can assure their durability, if not their efficiency."
> OR
> As you transmit your message, you hear a musical chime play as you receive their reply. On your main viewing screen, you see a standard Neuko appear, odd given that you had contacted AER-1A. "Greetings, starfarer. You wish to gain access to the command center? May I inquire why?" Her voice synthesizer is perfect, save for the intonation. You look at her in confusion. The Permaisuri said the Robo-Queen had given you permission to contact her.
>
> "I am merely joking with you." It’s voice had suddenly shifted, matching AER-1A’s perfectly. Your whole bridge crew perks up. While you were aware AER-1A has quirks, you hadn’t expected her to play jokes like this. "Standby for clearance, starfarer" 
>
> As your comms officer receives the clearance to do so, you initiate docking procedures and board the station for a meeting with the Robo-Queen.

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
