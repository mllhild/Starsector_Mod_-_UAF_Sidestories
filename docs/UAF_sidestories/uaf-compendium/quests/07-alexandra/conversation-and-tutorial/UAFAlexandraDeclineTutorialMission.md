# UAFAlexandraDeclineTutorialMission

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Conversation and tutorial delivery mission · rules.csv row 922 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraDeclineTutorialMission`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `AlexandraDeclineTutorial`.
- **Reached from:**
  - [UAFAlexandraMiningAsk](UAFAlexandraMiningAsk.md) (option: ""I don't think I can."")

## Conditions and variables checked

```
$option == AlexandraDeclineTutorial
```

Variables / flags checked: `$option`

## Text shown

> "Well, that's too bad, isn't it? I guess I expected a lot. I'll ask someone else." Disappointed, Alexandra taps her TriPad and a soft chime ring from your TriPad. "Regardless, I'll leave my contact details, perhaps I can offer different jobs that applies to your 'skills."
>
> You can hear a clear shift in her tone, perhaps it's not a good idea to turn her down, although she still looks lenient as usual. She soon leaves you on your own to explore the station.

## Images shown

_No image change._

## Player options

- **"Be on your way to the station"** (`cutCommLinkPolite`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

## Full script

```
SetTextHighlights "skills"
AddPotentialContact
```
