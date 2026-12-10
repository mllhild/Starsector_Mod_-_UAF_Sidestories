# UAFAlexandraChatResponseNeutral

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Conversation and tutorial delivery mission · rules.csv row 913 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraChatResponseNeutral`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNS_Converse`.
- **Reached from:**
  - [VNSectorChatInd](../../05-nia-vnsector-hub/chat-and-questions/VNSectorChatInd.md) (option: "<Chat>") _[Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions]_

## Conditions and variables checked

```
$option == UAF_VNS_Converse score:100
$id == uaf_alexandra
UAFRelationCheck ">" 0
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> You make your way to the administration building, remembering to call it the palace when confirming directions. You made sure not to damage the choco lava cakes and chocolate donuts as you navigate toward your destination. Alexandra, impeccable in her uniform, meets you at the gate of her building. Her guards accept them for you, and she checks something off her holo-pad as she ascertains their condition. 
>
> She gives you a bottle from her drinking cabinet as thanks.
> OR
> "Hey, try not to die too early. One of my booze-runners just quit and you’re one of the few who can navigate through those storms." Alexandra looks agitated as she plays with an empty bottle labelled with Tri-Tac stylings. "You wouldn’t happen to have a spare drink on your ship, would you?"
> OR
> "Heading out soon? There are a lot of ruthless killers out on this side of the sector. No, I don’t mean my guards!" She crosses her arms, double checking that no else is around. "I could have thrown you to hard labor for that. Just try not to get killed. I need someone to deliver some special cargo for the Permaisuri. I’d do it myself, but my presence tends to attract unwanted attention, and my associates aren’t exactly welcome at the palace."
> OR
> You run into the administrator as she exits the administration building. She looks dignified in her office uniform, contrasted by the very rough looking hulking guards next to her.
> "Off-duty? I can show you a good place for you and your crew." She smiles. This is one of the few instances you’ve seen her express joy.
> OR
> The administrator leans in. "Listen, starfarer. If you ever need a cannon or two to keep people off your back, don’t hesitate to buy them from the market here. They’re good quality and while they may not be as advanced as some of the newer Auroran stuff, it sure beats a naked hull." 
> OR
> During one of your first visits to the administrator’s office located in her palace complex.
>
> "Good morning, administrator. You look–"
>
> "Please, stop." Alexandra Yamato holds up her hand in protest. "I told you not to say these type of things. Do this again and I will shoot you." She gives you a disdainful look.
> OR
> "Starfarer, you free? I just got off work and I need a drink to take off the edge. You won’t say no, right?" You awkwardly accept and join the administrator and her guards for a drink. You wake up the next day with a hangover and a lower credit balance.
> OR
> As you walk around Nur station, you recognize the familiar figure of the station administrator, Alexandra Yamato. You decide to surprise her and approach from behind, but this gets you mistaken for an assailant and you find yourself under a pile of burly bodyguards. After clearing the misunderstanding with the security team, you are taken to the medical section to receive treatment.
> OR
> "How do you feel about hijacking some ships, starfarer?" The administrator asks you suddenly. Her amber eyes blaze with calculation, a wry smile on her face as she formulates a plan in her head. "I may have a job or two for you and your crew in the near future."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
