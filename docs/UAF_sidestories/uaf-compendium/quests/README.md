# UAF quest lines (from `rules.csv`)

Generated from the UAF mod's `data/campaign/rules.csv` (UAF v0.8.5). Each folder is one quest line; each file is one rule (event) with its trigger, conditions, flags, text, images and options. Each folder's README has a Mermaid flow chart (renders on GitHub and in Obsidian).

Grouping follows the developer's section comments in rules.csv. Option availability comes from the `SetEnabled` / `SetStoryOption` / `SetTooltip` rules that target each option. Options that point to "no rule in rules.csv" are handled by the mod's Java code.

| Quest line | Parts | Events |
|---|---|---|
| [Fleet greetings, Nia commission intro, keycard turn-in](01-greetings-commission-keycard-turnin/README.md) | 1 | 27 |
| [Tilted Dagger (Yimie & Mizuki quest)](02-tilted-dagger/README.md) | 3 | 280 |
| [Mysterious Kitten (cat chase minigame)](03-mysterious-kitten/README.md) | 1 | 87 |
| [Project Lynx upgrades and final mission](04-project-lynx/README.md) | 1 | 65 |
| [Nia Auroria: chat hub, gifts, access levels, commission, missions](05-nia-vnsector-hub/README.md) | 4 | 134 |
| [Inari conversations](06-inari/README.md) | 1 | 10 |
| [Alexandra: conversations, missions, Persephone, rep rewards](07-alexandra/README.md) | 4 | 167 |
| [Favonius: affiliate program and war memorial](08-favonius/README.md) | 2 | 27 |
| [Queen Aeria and Roboqueen](09-queens/README.md) | 3 | 77 |
| [Ice Cream Red Flag event and Mayu](10-ice-cream-red-flag-and-mayu/README.md) | 3 | 114 |
| [Solvernia (Solvy) chat and recruitment](11-solvy-recruitment/README.md) | 1 | 38 |
| [Keycard store, Sophia, crates and misc hooks](12-keycards-sophia-crates-misc/README.md) | 1 | 39 |
| [Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress](13-lingering-echoes/README.md) | 4 | 83 |
| [Market flavour text and VNSector framework](14-market-text-and-vnsector-framework/README.md) | 1 | 13 |

Total: 1161 events, 62 commented-out rules listed but not given files.
