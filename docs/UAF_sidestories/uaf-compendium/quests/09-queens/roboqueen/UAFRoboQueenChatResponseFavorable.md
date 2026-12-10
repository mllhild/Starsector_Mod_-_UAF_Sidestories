# UAFRoboQueenChatResponseFavorable

_Quest line: Queen Aeria and Roboqueen / Roboqueen conversations · rules.csv row 1172 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenChatResponseFavorable`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNS_Converse`.
- **Reached from:**
  - [VNSectorChatInd](../../05-nia-vnsector-hub/chat-and-questions/VNSectorChatInd.md) (option: "<Chat>") _[Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions]_

## Conditions and variables checked

```
$option == UAF_VNS_Converse score:100
$id == uaf_roboqueen
UAFRelationCheck ">" 9
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> "Greetings, starfarer. Your arrival is within calculations. I am glad to see you arrive safely." 
> OR
> "Hello, starfarer. I am practicing alternative greetings. Surveying for increase in positive rapport. I thank you for your participation."
> OR
> "Good day, starfarer. I offer you safe harbor for you and your crew."
> OR
> "Starfarer, how are you?" While her face remains the same as ever, the slight shifts in her movements betray a hint of curiosity.
> OR
> "Greetings, starfarer. Docking clearance granted. May I make a few inquiries?"
> OR
> "Greetings, starfarer. Feel free to repair and resupply at Lunamun. There is no need to worry. Your safety is guaranteed here." 
> OR
> "Analyzing... Analysis of starfarer complete. No foreign pathogens or structural damage detected."
> OR
> "Greetings, Captain $playerName. I took the liberty of using your name, I hope you don’t mind me using it in the future."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
