# UAFAlexandraChatResponseCooperative

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Conversation and tutorial delivery mission · rules.csv row 917 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraChatResponseCooperative`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNS_Converse`.
- **Reached from:**
  - [VNSectorChatInd](../../05-nia-vnsector-hub/chat-and-questions/VNSectorChatInd.md) (option: "<Chat>") _[Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions]_

## Conditions and variables checked

```
$option == UAF_VNS_Converse score:100
$id == uaf_alexandra
UAFRelationCheck ">" 75
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> As your fleet made its approach to dock, Alexandra suddenly contacted you. She was dressed in full combat gear, and her voice was terse. You could hear the sound of gunfire in the background.
>
> "$playerName, I’ll pay you! Shoot down any escaping craft! Let no ship leave the station!"
> You quickly order your crew to battle stations and maneuver your fleet for a blockade. Your ship’s sensors find three ships preparing to take off. Evacuating. One of the ships begins to ascend a few meters before a well placed shot from one of your escorts manages to cripple the engines, bursting into a fireball before exploding from the detonation of the rest of its fuel cells. Another, catching shrapnel, fails to take off. The last one disengages its thrusters after an hour of small arms fire. You decide to put your security teams and marines on alert as you wait for Alexandra to give you further instructions.
>
> "Good work out there. We managed to flush out the whole Pather network but they managed to sabotage a lot of my smaller escorts. Damn bastards. Thanks for the assist. I may have need of your fleet until we sort this out, so don’t go anywhere." She gives you a nod of approval before terminating the connection.
> OR
> "$playerName, come to my office. Don’t delay." Alexandra’s raspy voice was tinged with excitement.
>
> You find the administrator indulging in a hot beverage from a steel mug. "Ah, I think this is the one." She quickly hands you a cup for yourself.
>
> The taste of the hot chocolate is warm and bitter, though a very subtle sweetness makes itself known.
>
> "Good, isn’t it?" She asks, smiling, confident in your response. "My ancestors were proud warriors. They were knights, you see. My clan and their country were crushed in a matter of weeks. Resistance was futile. Such was the time during which the Permaisuri’s grandmother reigned." She takes a sip before continuing.
>
> "Bloodshed is all my clan has lived for, and this," She gestures to the drink in her hands. "Is but a hobby. Though the time of knights has long passed, there is still no shortage of enemies. That will never change. We do what we have to, in order to survive. Such is my way, and the way of the Permaisuri. I pray we never meet as foes, $playerName. I’d hate to kill a friend." She smiles bitterly. 
>
> You enjoy your drink with the administrator.
> OR
> As you make your way to the palace complex with your digital invitation, you are briefly inspected and allowed inside. Attendees dressed in strange fashions, and the air was filled with the scent of alcohol. You only recall meeting Alexandra and in a wonderful dress and a towering blue-haired woman.
>
> A night of revelry that you cannot comprehend ensues. You and Alexandra have an unforgettable evening as the closest of friends.
>
> It’s a shame you cannot remember any details from it. The morning greets you with a terrible hangover. Somehow, Alexandra, your security team and a few others managed to send you back to your ship. Asking the guards and the staff only earns you silence. 
>
> You enter Alexandra’s office finding her suffering to a lesser degree than you.
>
> "You don’t remember? A shame. We drank so much and you danced with quite a few notable figures." She says quite happy with herself. "It was a wonderful time. Suffice to say, I thank you for your companionship during the evening."
>
> Alexandra hums sweetly to herself in her chair.
> OR
> "$playerName, can you be my sparring partner?" You and Alexandra engage each other with staves, and in training armor. You both manage to batter and bruise each other, entertaining occasional onlookers.
>
> "You’d have made an excellent knight with enough training, $playerName." She says over drinks.
>
> The next morning, you are incapacitated for a few hours due to your injuries.
> OR
> "$playerName. I have an urgent mission for you." She sends you a digital invitation for Permaisuri Charlotte III’s birthday. "Though I could manage on my own, I refuse to leave anything to chance." Her face is of grim determination and resolve. How could you say no to a friend in need?
>
> You go through a lengthy fitting, sampling the best Alexandra’s money can buy. Fabrics from all across the Persean sector, from Tri-Tachyon synthetic weaves to painstakingly handwoven Luddic cloths, are considered for you and Alexandra’s attire. She has long prepared in advance for herself, now merely finalising the arrangements. You were a recent advantage that she decided to leverage. Your renown, your achievements, as well as the favor the UAF has for you, are valuable cards to play to earn Charlotte III’s favor. 
>
> You and Alexandra make quite an entrance clothed in classic black, accompanied by her personal security team of goliaths and olympians. You are handsome in your suit, cleaned up into refinement. Everyone is dressed to the nines, and the competition for extravagance is fierce. Guests get in line to greet the Permaisuri on her special day and one by one you all are introduced. Your turn comes. Alexandra grips your arm a little too tightly during the first few steps on the carpet heading toward the monarch of the UAF. 
>
> Permaisuri Aeria Charlotte Yuki, more popularly abbreviated to Charlotte III, is a blue-haired, chromatic-eyed, captivating giant of a woman. Her dress is simple yet elegant, classy yet functional. The grey-blue palette highlights her features well. Flanked by her Royal Guards, she commands respect.
>
> You and Alexandra draw close, the holo-screens failing to do her attractiveness justice.
>
> "Starfarer. Administrator. I thank you for the great service you have done for all Aurorans." She nods ever so slightly, a major acknowledgement to both your and Alexnadra’s efforts. Then she turns to Alexandra.
>
> "Though I will never truly know your sacrifices, I would not live to see another year were it not through your great contributions." Charlotte III smiles toward Alexandra, though her eyes are difficult to read. Alexandra is stunned for a brief second.
>
> "It is an honor to hear such words from you, Your Majesty. I have toiled to exceed your expectations." She says with more humility and embarrassment than you expected, lowering her head.
>
> "It is I who is honored by you and your service. Please, do not hesitate to contact me for assistance, if required." You bow and Alexandra curtsies as you give thanks to the Permaisuri, making your exit, joining the other guests.
>
> Once hidden behind the other guests, Alexandra loosens slightly, a huge burden off her shoulders. She is completely red from her neck to her ears.
>
> "What?" Alexandra asks sternly, unable to hide her flustered face.
>
> "Nothing. Nothing at all." 
>
> Alexandra drinks considerably after the party concludes.

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
