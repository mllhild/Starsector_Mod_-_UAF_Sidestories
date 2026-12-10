# UAFBarLingeringEchoesBarStartVarA

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1609 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesBarStartVarA`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoesMissionPartOneVarA_BarEvent`.
- **Reached from:**
  - [UAFBarLingeringEchoesBarPrelude](UAFBarLingeringEchoesBarPrelude.md) (option: "Proceed")

## Conditions and variables checked

```
$option == UAFLingeringEchoesMissionPartOneVarA_BarEvent
```

Variables / flags checked: `$option`

## Text shown

> A nice secluded spot, just outside the bar grants you a breathtaking view over New November City Spaceport. With a drink in hand, you admire its surrounding coastal cityscape and inviting waters. As you take a sip from your beverage, you are approached by a lone man in a well worn uniform.
>
> "Good afternoon. I see this place calls to you too. Comfortable? It used to be my favorite spot too. Nothing beats a view quite like this, hmm?" The man looked towards the spaceport as he leaned on the railing. "Tell you what - may I invite you upstairs? I have something I would like to discuss with you, but not here." You glance at your TriPad, and you have time to kill, so why not? 
>
> You agree and decide to follow him to the VIP section upstairs. There is a beautifully dressed Neuko waitress guarding the entrance to the VIP level. It requests verification from you and your companion. He pulls out a red keycard and shows it to the android. "Do not worry about it, friend. Consider this a professional courtesy." He smiles and nods, welcoming you in as the android stands aside.
>
> Inside, a female officer waves at both of you to come over.

## Images shown

- Conversation with (portrait) `uaf_admiral_naggy_na`
- Second portrait `uaf_commodore_lyora`

## Player options

- **""Hello there. Pleased to meet you, ma'am.""** (`UAF_Lingering_Echoes_GreetingA`)
  - Leads to: [UAFBarLingeringEchoesBarStartVarAOpt1A](UAFBarLingeringEchoesBarStartVarAOpt1A.md)
  - Availability: always shown
- **""Ah... I think I know where this is going.""** (`UAF_Lingering_Echoes_GreetingB`)
  - Leads to: [UAFBarLingeringEchoesBarStartVarAOpt2A](UAFBarLingeringEchoesBarStartVarAOpt2A.md)
  - Availability: always shown

## Full script

```
BeginConversation uaf_admiral_naggy_na true true
ShowSecondPerson uaf_commodore_lyora
```
