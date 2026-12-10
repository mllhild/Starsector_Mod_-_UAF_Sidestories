# UAFTiltedDaggerPartOneYimieIntroductionDecide

_Quest line: Tilted Dagger (Yimie & Mizuki quest) / Part 1: Investigation · rules.csv row 44 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTiltedDaggerPartOneYimieIntroductionDecide`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFTiltedDaggerPartOne_YimieIntroductionDecide`.
- **Reached from:**
  - [UAFTiltedDaggerPartOneYimieIntroductionAsk](UAFTiltedDaggerPartOneYimieIntroductionAsk.md) (option: "Continue listening")

## Conditions and variables checked

```
$option == UAFTiltedDaggerPartOne_YimieIntroductionDecide
```

Variables / flags checked: `$option`

## Text shown

> Yimie's fingers dig into her arms as she clenches. "She left before me to get some help. But even after a few days, no ships came to our rescue. Some of us assumed that she had been killed in transit, but when we checked her quarters, it had been ransacked! Her holopad had been wiped clean, save for a few access records. But checking the ship's data logs, it had been the last thing to access our flight data for the experimental aircraft." She scowls. "I didn't want to believe that she had been a spy. But when I got here, the authorities were already looking for me! They said a survivor from the Resolution had come here, and they pinned me as the traitor!"
>
> Yimie slams her fist into the table. From somewhere above you, you can hear urgent voices. You had a feeling that the MPs would come back. Yimie seemed to sense this too, and grabs your arm. "Please! You have to help me prove that it wasn't me! I know it’s been days, but there has to be somebody still alive on the Resolution! They can vouch for me." The pounding of boots is getting louder. You only have a split second to decide.

## Images shown

_No image change._

## Player options

- **"Promise to find someone or something to prove her innocence"** (`UAFTiltedDaggerPartOne_YimieOptionA`)
  - Leads to: [UAFTiltedDaggerPartOneYimieOptionA](UAFTiltedDaggerPartOneYimieOptionA.md)
  - Availability: always shown
- **"Say you can look into it"** (`UAFTiltedDaggerPartOne_YimieOptionB`)
  - Leads to: [UAFTiltedDaggerPartOneYimieOptionB](UAFTiltedDaggerPartOneYimieOptionB.md)
  - Availability: always shown
- **"Pull away, saying that this is none of your business"** (`UAFTiltedDaggerPartOne_YimieOptionC`)
  - Leads to: [UAFTiltedDaggerPartOneYimieOptionC](UAFTiltedDaggerPartOneYimieOptionC.md)
  - Availability: always shown

## Full script

```
SetOptionColor UAFTiltedDaggerPartOne_YimieOptionC bad
```

## Developer notes

> Three options presented. The last one will end the mission abruptly and there's no take back.
