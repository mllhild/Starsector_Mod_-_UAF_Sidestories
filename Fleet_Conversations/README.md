# Fleet Conversations

A Starsector 0.98.5a mod that adds a **Fleet** tab to the intel screen, where you can talk to the people who serve and travel with you. It has four channels: Officers, Ship Crew, Passengers and Administrators.

On its own it lets you call every officer and administrator. Other mods add their own people and conversations; UAF Sidestories is the first to use it.

## Install

Copy the `Fleet_Conversations` folder into `Starsector/mods/` and enable it. It needs no other mod and can be added to an existing save. Don't remove it from a save that has used it.

## Add conversations from your mod

1. Add `{"id": "fleet_conversations", "name": "Fleet Conversations"}` to `dependencies` in your `mod_info.json`, and compile against `jars/Fleet_Conversations.jar`.
2. Implement `fleetconv.ConversationProvider` and register it in your mod plugin's `onApplicationLoad()`:

```java
FleetConversations.register(new ConversationProvider() {
    public List<Conversation> getConversations(Channel channel) {
        if (channel != Channel.CREW) return null;
        return Collections.singletonList(new Conversation("mymod_cook", "Talk to the cook"));
    }
});
```

3. Handle the option in your `rules.csv` (`DialogOptionSelected`, `$option == mymod_cook`). To end the conversation, offer `fleetconv_back` (back to the channel) and `fleetconv_close` (close the dialog), or run `FleetConv open` as a script.

| API | Does |
|---|---|
| `getConversations(channel)` | Options to add, asked for each time a channel is opened. The third argument of `Conversation` is an optional sentence for the channel's opening text. |
| `handlesPerson(person)` | Return true for an officer or administrator with their own conversation, so the generic one is left out. |
| `FleetConversations.requestAttention()` | Shows "Someone in your fleet asked for a word" on the tab until a channel is opened. |

## Build

`./build.sh "<path to the Starsector install>"` with a JDK 17 or newer.
