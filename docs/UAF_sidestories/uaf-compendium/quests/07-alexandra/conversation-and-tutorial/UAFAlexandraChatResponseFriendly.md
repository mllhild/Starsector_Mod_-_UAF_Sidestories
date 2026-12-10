# UAFAlexandraChatResponseFriendly

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Conversation and tutorial delivery mission · rules.csv row 916 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraChatResponseFriendly`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNS_Converse`.
- **Reached from:**
  - [VNSectorChatInd](../../05-nia-vnsector-hub/chat-and-questions/VNSectorChatInd.md) (option: "<Chat>") _[Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions]_

## Conditions and variables checked

```
$option == UAF_VNS_Converse score:100
$id == uaf_alexandra
UAFRelationCheck ">" 49
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> You were walking around the station, procuring supplies when you feel someone brush up against you. A woman with dark hair, dressed in a black suit and sunglasses puts a finger on her lips. You hesitate on how to handle the situation. "Play along." She whispers. You recognize the administrator immediately. She inches closer. From a distance it would look as if two people were holding each other. A moment passes. From her lips, you imagine she has her usual stiff expression. Was she waiting for something?
>
> From the corner of your eye, you see movement. Two unremarkable men pass by both of you. As soon as they pass her, she whips out a pistol gunning them down. Two shots to the body each and the collapse to the ground. A clean-up crew passes by soon after, and she thanks you for your assistance.
>
> Without a word, she bids you goodbye. You overhear her speak of another target, though you know better than to inquire. You decide to forget all about the incident.
> OR
> Alexandra meets you at the planetside dock. She must have had some time away from the office, waving at you as your shuttle touches down on the landing pad. You greet her, and she gives a look like she noticed something.
>
> "More new faces? Something happen?" 
>
> "Business as usual," you say with a shrug.
>
> Pleasantries over, the two of you and your security teams continue on your way. You recount to her yet another misadventure as you two walk to another bar. Lately, Alexandra has been taking you to more and more private establishments, all under her explicit protection. These locales are generally higher end, and you can see her networking skills at work. She greets the bouncer, asks how the staff’s families are, advises some acquaintances and checks on business associates, all in a matter of minutes. The owner ingratiates himself by giving her, and by extension you and the security teams, the best tables in the establishment. You can’t help but notice an increase in the quality of the decor, and interior design. It almost rivals the best Tri-tachyon has to offer.
>
> Alexandra seems as jovial as always but she keeps an eye on your newer guards. Once she outdrinks them, just as she always does, she sits beside you to talk.
>
> "Apologies if I seemed cautious, but I can’t be too careful. I may trust you, but pragmatism is what has gotten me this far." She leans on your shoulder, suddenly finding interest in the half-filled glass on the table.
>
> "You’re quite the interesting one, $playerName. Not many live to see me like this. In my line of work, friends either turn out to be traitors, or wind up as cadavers. Such is the life we live." She smiles bitterly as she looks at you. "Yet look at them," Alexandra turns her head toward both your security teams, half drunk asleep, and the rest enjoying UAF cuisine. "Even here on Nur, her dream persists. Quite infectious." She nuzzles deep into your shoulder, lulling herself to sleep.
>
> You and your teams escort her home after finishing your meals.
> OR
> The comm link opens and Alexandra seems to be in the middle of paperwork.
>
> "Ah, $playerName, do you have a moment?" She grabs a hold of her holo-pad and taps a few keys. A moment later, an image of two dresses appears on your terminal. "Which one should I wear to Aeria’s birthday ball? I know it’s a long way away but I want to look my best." You help advise her on fashion for a few hours.
> OR
> "$playerName, you’ve arrived. Come to my palace, I have something to share with you."
>
> You are escorted by her guard through the palace gate and left at the door to her main office. You find Alexandra with a steaming steel mug. She hands it to you. 
>
> "Careful, it’s hot." You cautiously sip the murky brown liquid. Its bitter taste causes you to wince. 
>
> "Strong, isn’t it?" She shrugs. "Not quite the family recipe but it’s close. Feel free to have some more. We made too much." You and Alexandra distribute mugs of hot chocolate to the administration staff.
> OR
> On one of your visits to the administration complex, you find Alexandra not in her usual office but in her court, dressed in strange armor. She is locked in combat, duelling a hulking man with staves to an audience of hundreds of her subordinates. Her opponent is all muscle. The armor struggles to contain his frame. Alexandra is at a disadvantage, struggling to block his blows due to his advantage in strength and reach, she is slowly pushed back. She dives, rolls and attacks behind one of her opponents knees causing him to fall to the floor. Her assault continues, now focusing on the man’s back and then places her staff on his neck. The match has concluded. The audience cheers in praise. She smiles as she helps up her foe, grabbing a drink each for the two of them.
>
> "Ad Astra!" She yells before downing it.
>
> The response she receives is louder than Sindria’s fanatics, prouder than Hegemony’s loyalists, and more terrifying than the howls of Ludd’s zealots.
>
> "AD ASTRA! TO THE STARS!"
> OR
> As you are approaching Nur Station to dock with it, you receive a message from Alexandra on your Tri-Pad. "You are cordially invited to the Administrator of Nur Station’s Night of Merriment. Contained in this invitation are specifics to be adhered to…" It was a long and particular list about formal wear and where to purchase said items. The time for Alexandra’s party had arrived.
> OR
> In one of the many zones against sobriety aboard Nur Station, you wind up escorting Alexandra, steadying her by being her support. Though she usually can handle her liquor, repeated visits from business associates seem to have taken a toll on her. Thus, she is oversaturated by alcohol to the point of losing her balance.
>
> "I appreciate the escort, $playerName." She says. Your security team forms an outer ring around the two of you, while Alexandra’s hulking guards form the middle ring. "I know you’re curious. Why let you tag along when I have my own security services? Insurance." She giggles, poking your side a little too harshly. Her sharp fingernail is an annoyance you tolerate.
>
> "Tell me, $playerName, am I beautiful?" The questions stuns you. Looking at Alexandra, her face is anything but bashful. She bears a grim expression, demanding complete honesty.
>
> You reply, and she giggles again, seemingly pleased.
>
> "Thank you. I appreciate your candor. Now if only, she’d say those words…"
>
> The walk back to the palace is soft in its tranquillity.

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
