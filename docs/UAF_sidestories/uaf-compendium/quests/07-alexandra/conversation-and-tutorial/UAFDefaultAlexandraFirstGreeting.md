# UAFDefaultAlexandraFirstGreeting

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Conversation and tutorial delivery mission · rules.csv row 896 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraFirstGreeting`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_alexandra score:100
$player.UAFNiaRecommendation
!$player.metUAFAlexandra
```

Variables / flags checked: `$id`, `$player.UAFNiaRecommendation`, `$player.metUAFAlexandra`

Variables / flags set:

```
$player.metUAFAlexandra = true
```

## Text shown

> "So, you've finally come to Nur Station, huh?" a raspy voice calls out to you. "The administrator in the diplomatic bureau recommended your services to me, no idea what you did to gain such recognition, but we will see what you can do."
>
> You turn to find a woman approaching you, flanked by numerous guards with various cybernetics installed on their body. With you and your security team vastly outnumbered, you decide it's better to not mess with her or get on her bad side. "Don't be so tense, welcome to Nur Processing Plant, here we ensure that UAF always gets the resources it needs, especially rare ores and minerals. But before anything else, I would like to test your capabilities, $playerName." Despite her egalitarian speech, her face stays serious the whole time.
>
> "Since you are here, I need someone who can deliver these materials to somewhere, are you up to the task?"

## Images shown

- Portrait of `(active person)`

## Player options

_No options of its own._

Also runs: `FireAll AlexandraTutorialIntro` → [UAFAlexandraMiningAsk](UAFAlexandraMiningAsk.md)

## Full script

```
ShowPersonVisual
FireAll AlexandraTutorialIntro
#FireAll AlexandraMineAsk
$player.metUAFAlexandra = true
```
