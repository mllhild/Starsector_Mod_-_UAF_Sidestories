# UAFBarLingeringEchoesReturnToNewAuroraStartOptions

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1650 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesReturnToNewAuroraStartOptions`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoesMissionReturnToNewAurora_BarEventOptions`.
- **Reached from:**
  - [UAFBarLingeringEchoesReturnToNewAuroraStart](UAFBarLingeringEchoesReturnToNewAuroraStart.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFLingeringEchoesMissionReturnToNewAurora_BarEventOptions
```

Variables / flags checked: `$option`

## Text shown

> "Starfarer. I’d like to introduce you to-" The man in white interrupts Naggy as he raises his hand, his stern eyes signalling the Vice Admiral to stop. "Vice Admiral, I will take over from here. My name is Crow and this is my superior, Mantis. We are interested to hear your report regarding the latest encounter that took place in the neighboring Caeli star system."

## Images shown

- Conversation with (portrait) `uaf_rear_admiral_davos_tamor`
- Second portrait `uaf_admiral_alyssa_pyre`
- Third portrait `uaf_admiral_naggy_na`

## Player options

- **""What's with the nicknames?""** (`UAFLingeringEchoesMissionReturnToNewAurora_BarEventOptA`)
  - Leads to: [UAFBarLingeringEchoesReturnToNewAuroraStartOptionA](UAFBarLingeringEchoesReturnToNewAuroraStartOptionA.md)
  - Availability: always shown
- **""Which fleet do you serve with?""** (`UAFLingeringEchoesMissionReturnToNewAurora_BarEventOptB`)
  - Leads to: [UAFBarLingeringEchoesReturnToNewAuroraStartOptionB](UAFBarLingeringEchoesReturnToNewAuroraStartOptionB.md)
  - Availability: always shown
- **""Hello, beautiful!""** (`UAFLingeringEchoesMissionReturnToNewAurora_BarEventOptC`)
  - Leads to: [UAFBarLingeringEchoesReturnToNewAuroraStartOptionC](UAFBarLingeringEchoesReturnToNewAuroraStartOptionC.md)
  - Availability: always shown
- **"Present your report to Crow and Mantis"** (`UAFLingeringEchoesMissionReturnToNewAurora_BarEventOptD`)
  - Leads to: [UAFBarLingeringEchoesReturnToNewAuroraStartOptionD](UAFBarLingeringEchoesReturnToNewAuroraStartOptionD.md)
  - Availability: always shown

## Full script

```
BeginConversation uaf_rear_admiral_davos_tamor true true
ShowSecondPerson uaf_admiral_alyssa_pyre
ShowThirdPerson uaf_admiral_naggy_na
```
