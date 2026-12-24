# Fleet Conversations

**Mod:** Fleet Conversations 1.0.0 (`fleet_conversations`), current on 2026-12-24. Source: `Fleet_Conversations/` in this repository.

A small mod of its own that adds a **Fleet** tab to the intel screen, where you talk to the people who serve and travel with you. It needs no other mod. UAF Sidestories 0.7.0 requires it, so both folders go into `mods/`.

It started as three "contacts" inside UAF Sidestories (design: [Missing quests, section 0](Brainstorming/Inari_LaFayette/Missing-quests-and-player-choices.md)). It moved out in 0.7.0 so other mods can use it, and it no longer shows under Contacts.

```mermaid
flowchart LR
  T["Intel screen<br/>Fleet tab"] --> O["Officers"]
  T --> C["Ship Crew"]
  T --> P["Passengers"]
  T --> A["Administrators"]
  O --> O1["Every officer<br/>(short generic talk)"]
  O --> O2["Inari as officer or partner"]
  O --> O3["Sumire"]
  C --> C1["The bosun, about Inari"]
  C --> C2["Teodor and Hana"]
  C --> C3["Survivors of the march"]
  P --> P1["Inari on a trip<br/>to an old friend"]
  A --> A1["Every administrator<br/>(short generic talk)"]
  A --> A2["Inari"]
```

## Who you can talk to

| Channel | From Fleet Conversations | Added by UAF Sidestories | When |
|---|---|---|---|
| Officers | Every officer, a short generic talk | Inari | She joined as officer or partner ([06](Brainstorming/Inari_LaFayette/Quests/06-upgrade-chain-2-auroran-politics.md)) |
| Officers | | Sumire | The Cook's Command, ending D ([quest](Brainstorming/Exodus/Quests/01-the-cooks-command.md)) |
| Ship Crew | | The bosun, about Inari | She joined as crew ([03](Brainstorming/Inari_LaFayette/Quests/03-ruin-spiral.md)) |
| Ship Crew | | Teodor and Hana | You signed them on ([quest](Brainstorming/Exodus/Quests/02-only-the-clothes-on-his-back.md)) |
| Ship Crew | | March survivors | You took them into your crew ([quests](Brainstorming/Exodus/Quests/README.md)) |
| Passengers | | Inari in the guest cabin | During a trip to Nia, Alexandra or Miss Choco Lava ([04](Brainstorming/Inari_LaFayette/Quests/04-contact-importance-track.md#connections)) |
| Administrators | Every administrator, a short generic talk | Inari | She runs a colony of yours ([10](Brainstorming/Inari_LaFayette/Quests/10-recruitment-administrator-and-officer.md)) |

When someone has something new to say, the tab shows that someone in your fleet asked for a word, until you open a channel.

## Adding people from another mod

1. Add `fleet_conversations` to the dependencies in `mod_info.json`.
2. Register a `fleetconv.ConversationProvider` in `onApplicationLoad()`. It returns the conversations for a channel, and says through `handlesPerson` which officers or administrators have their own talk so the generic one is left out.
3. Write the dialogue in `rules.csv`. End it with the option `fleetconv_back` (back to the channel) or `fleetconv_close`.
4. Call `FleetConversations.requestAttention()` to show the hint on the tab.

The full example is in `Fleet_Conversations/README.md`.
