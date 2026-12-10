# UAFSolvyHireIntroductionCont

_Quest line: Solvernia (Solvy) chat and recruitment · rules.csv row 1465 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSolvyHireIntroductionCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFSolvyHireIntroductionCont`.
- **Reached from:**
  - [UAFSolvyHireIntroduction](UAFSolvyHireIntroduction.md) (option: ""Yes, I am serious about it."")

## Conditions and variables checked

```
$option == UAFSolvyHireIntroductionCont
!$global.UAFSolverniaCaptRecruited
```

Variables / flags checked: `$global.UAFSolverniaCaptRecruited`, `$option`

## Text shown

> She squinted her eyes and glared for a brief moment as if she were looking straight into your soul before coming to her conclusion. "You are... Well, you realize that I am an honorary admiral of the Auroran Federation and cannot leave my post that easily, yes? Consider the amount of paperwork and bureaucratic disaster that I would have to deal with! Let alone, leaving my post to follow you around the Persean Sector." 
>
> After a moment of contemplation, the entire bridge is suddenly filled with an almost-blinding white light, stunning the entire bridge crew. Fortunately, everyone managed to shield their eyes in time. "Ah, my apologies, I thought of something just now," Solvernia said, her face flushed with embarrassment. Apparently, she had accidentally triggered one of her floodlights.
>
> "That idea being I could, somehow, try to convince the higher-ups and my fellow colleagues. Propose that I might gain invaluable experience by going out there if I'm allowed to tag along with you unofficially." She thought to herself out loud while browsing through your personal files over her holopad. "Besides, you've proven yourself to be quite a useful ally, not only to me, but also to others in the Federation."
>
> Then you also casually mentioned the endless donut delivery to her.
>
> She closed her eyes, the bridge lights dimming around her in response, the holopad shutting down as if forcefully disabled. "Well then, silly starfarer... If you're so proud of that achievement. How about you prove to me that you’ve got what it takes!"

## Images shown

_No image change._

## Player options

- **""Uhhh... How can I prove that to you?""** (`UAFSolvyHireProof`)
  - Leads to: [UAFSolvyHireIntroductionProveYourself](UAFSolvyHireIntroductionProveYourself.md)
  - Availability: always shown

## Full script

```
(empty)
```
