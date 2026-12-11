# Inari LaFayette: missing quests and player choices

Gaps found while splitting the Gemini session into [Quests/](Quests/README.md). Each item says where it plugs in. Priorities are a suggestion: **A** = the line doesn't work without it, **B** = a clear gap a player will notice, **C** = nice to have.

## 1. Missing quests

| # | Pri | Idea | Plugs into |
|---|---|---|---|
| 1.1 | **A** | **A quest that starts the Entiaris invasion.** Chain 3 only has failure states. Suggest: Inari lobbies the Admiralty for a strike on Entiaris and asks the player to scout the defences, raid its orbital station, or lead the invasion. This is also where "player took part but did not fight" becomes a real choice. | 07 |
| 1.2 | **A** | **Concrete Entiaris governing missions.** "Supply runs, bounties and gifts" is all there is. Canon gives material: the colony fell because only officers governed and refugees were neglected. Missions: relief convoy for the miners, negotiating with miner representatives, hunting the Kanta-backed insurgent cell, a hearing where she chooses martial law vs a refugee council. | 07 |
| 1.3 | **A** | **Named rivals.** The cliques are faceless. Give at least two: a shipyard admiral who blocked funding, and the court lady who leads the social clique. They can recur in Chain 2, the treason trial, Ghosts of the Ledger and Sanctions & Sabotage, and the player gets someone to confront. | 06, 09, 12 |
| 1.4 | B | **"John Starsector" banter as a real scene.** The joke about storing ships in her station is in the backstory but has no trigger. Make it a bar scene after Bar Event 1 if the player has anything stored there, with a small relationship reward. | 01, 04 |
| 1.5 | B | **Return the brass nameplate.** Stage 3 of the station puts a torn nameplate on a desk. Let the player take it and hand it to her later (relationship gain, a memory about her father). | 01, 00 |
| 1.6 | B | **Treason trial rescue.** Releasing or ransoming her from Entiaris always ends in execution. Add a short window where the player can intervene: deliver evidence (from 2B logs or Ghosts of the Ledger), petition Nia or the Queen, or break her out of New Aurora custody. | 09 |
| 1.7 | B | **Path to Very High importance.** Vanilla has five tiers; the design uses four. Clearing the family name (Ghosts of the Ledger) or finishing Hem Fayette while she is still a UAF officer could reach Very High. | 04, 12 |
| 1.8 | B | **What happens if Entiaris is never conquered.** She stays Medium forever. A late-game event (Admiralty finally restores a command billet, or offers her a station posting) would give that branch an ending. | 07, 10 |
| 1.9 | B | **Romance path for the successful Inari.** "Become mine" is only available after she has failed Chain 2 twice. A player who helped her succeed has no equivalent. Suggest a 90+ scene once she is administrator or governor. | 06, 10, 12 |
| 1.10 | C | **Inari as an officer: personal scenes.** After she joins as officer or partner there is no content until Entiaris or Hem Fayette. Short scenes after battles or at level-ups would carry the "regains confidence" arc that leads to the level-6 administrator offer. | 10 |
| 1.11 | C | **Restoring her shuttle.** If the player returned the shuttle (1C), a later scene where she flies it again, or gives it back as a gift at High importance. | 02 |
| 1.12 | C | **Crossovers.** Miss Choco Lava (governor of Favonius) as a drinking friend or rival; Nia's view of Inari (old rules.csv had them as friends on calls); Alexandra and Inari as the two co-signers of the Limen Abyssi deed. | 04, 11 |
| 1.13 | C | **The crew-member Inari.** After Final Mercy or the crew berth she is "+1 crew" and vanishes. One or two later lines (seen on deck, a news item about her rivals) would close her story. | 03, 06 |

## 2. Missing player choices

| # | Pri | Where | Missing choice |
|---|---|---|---|
| 2.1 | **A** | Bar Event 1 | **Decline the contract.** What happens: re-offer after a cooldown, or lost for good? |
| 2.2 | **A** | Bar Event 1 | **Fleet fits neither branch** (big combat fleet, no freighters). Needs a third pitch, or she simply ignores the player. |
| 2.3 | B | Bar Event 1 | **Return the shuttle before she asks.** A player who recognised the emblem could offer it back at signing, for a bigger relationship gain. |
| 2.4 | B | Bar Event 1 | **The shuttle was sold or lost** before returning. She could find out from registry records later. |
| 2.5 | B | Chain 1, 1A | **Report her to UAF customs.** A betrayal that gives UAF reputation and sends her to the stockade, for players who are UAF-commissioned. |
| 2.6 | B | Chain 1, 1C | **Spare, recruit or bribe the thief.** He may have his own reason to run (debts, a family). Letting him go could cost Inari relationship but give a story beat. |
| 2.7 | B | Chain 2, 2B | **What to do with the recovered logs**: give them to Inari, expose the rivals publicly, blackmail them for credits, or sell them back. Each changes how Hem Fayette's Sanctions & Sabotage plays. |
| 2.8 | B | Chain 2 | **Side with her rivals.** The rivals could offer the player money to make a delivery fail on purpose. Gives the failure branch a deliberate route. |
| 2.9 | B | Ruin spiral | **Pay her debts at Stage 3** instead of only offering a crew berth. Could restore her as a Very Low contact for a large sum. |
| 2.10 | B | Ruin spiral, breakdown | **Refuse or ignore her.** No end state is defined if the player walks away. |
| 2.11 | B | Entiaris governorship | **Governing style** (harsh vs reconciliation with the miners) as a choice she asks the player's opinion on. Feeds into whether Entiaris rebels again under Nexerelin. |
| 2.12 | C | Fox Pelt Mantle | **Reactions** from Nia, Alexandra and the Queen. Killing a named UAF character should show up in their dialogue. |
| 2.13 | C | Player takes Entiaris | **Release her somewhere other than New Aurora** (an independent world), avoiding the execution at a relationship cost. |
| 2.14 | C | Hem Fayette | **Who governs the finished station** if Inari is dead, crew, or a UAF governor elsewhere. |
| 2.15 | C | Limen Abyssi and Hem Fayette | **Both, or one?** If the player can do both, should Inari choose where she administers? |

## 3. Design questions to settle

1. **Rewrite the station's in-game description.** `uaf_abandoned_decom_space_habitat` calls it a Domain-era O'Neill cylinder abandoned before the UAF arrived.
2. **Remove or rewrite the old Inari rows in rules.csv** that place her as ruler of a thriving Hem Fayette in Stjarna.
3. **Which Queen** sells Limen Abyssi: Aeria Charlotte (Permaisuri) or AER-1A (Roboqueen)?
4. **Officer level 6** needs Officer Training in vanilla; pick a reachable threshold.
5. **Sultry Fox** at +15 % CR is very strong; decide scope (her ship only, or fleet-wide at a lower value).
6. **Stable points** of Limen Abyssi: base 0 (Gemini) or 1 (your system note).
7. **Chain order**: can a Low contact start Chain 2 without Chain 1? The drafts assume Chain 1 first.
8. **Player gender**: the brainstorm assumes a male captain; final text should stay neutral.
