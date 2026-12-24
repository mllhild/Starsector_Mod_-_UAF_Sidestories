"""Dialogue for AER-1A's Neuko rescue quests (Hegemony, Tri-Tachyon, Luddic Church; two each).

Imported by gen_rules.py, which writes the csv. Every quest uses the same scenes, so the texts sit in QUESTS and
build() turns them into rules. Mechanics: uafss.rulecmd.UAFSSRescue and uafss.exodus.NeukoRescue (quest ids, fleets,
prices and marines are defined there; keep the numbers in the option labels in step with it).
"""

LEAVE = ("uafss_ex_leave", "Leave")
CUT = ("cutCommLink", "Cut the comm link")

ACCEPT = ("uafss_ex_rsAccept", "\"I'll bring them home.\"")
DECLINE = ("uafss_ex_rsDecline", "\"Not now.\"")

# offer:   AER-1A's briefing             accept: her answer
# hail:    the captors' commander        demand: their answer to a threat (None: they never give in)
# quiet:   (option label, tooltip if you can't pay, scene)
# site:    the holding station, guarded  empty:  the same once the guards are gone      raid: the marines go in
# cells:   the Neukos after a won battle against the convoy (first quests only)
# home:    AER-1A when all come back     loss:   AER-1A after a failure
QUESTS = {
    "rescueHeg1": {
        "captor": "kroll", "marines": 40,
        "offer": """Six small lights hang in the air between you. "A Hegemony patrol has detained one of my survey ships. Six Neukos were aboard. Their papers say delta-class, which Hegemony law permits."

The lights dim one by one. "COMSEC intends to open them and read what is inside. This unit would prefer that nobody checked. The Hegemony would call it proof, and it would call the proof a cause for war.\"""",
        "accept": "\"They are loading a prisoner transport now. My Neukos will hold their wipe for as long as they believe you are coming.\" A pause. \"Keep your transponder dark if it comes to shooting. The Navy did not send you. Neither did I.\"",
        "hail": "\"This is Commander Kroll, COMSEC. We are carrying sealed evidence under tribunal warrant. State your business or stand clear.\"",
        "demand": "Kroll studies your fleet on a screen you can't see. \"I have two hundred crew and six machines. That isn't a hard sum.\" Six Neukos walk across the docking tube in step. \"I'll be reporting this exactly as it happened.\"",
        "quiet": ("Send her forged COMSEC transfer orders (1 story point)", "You need a story point.",
                  "Kroll reads the orders twice. They carry the right codes and the wrong month, and she's been awake for thirty hours. \"Finally. Somebody else's paperwork.\" The six Neukos sign for themselves on the way out."),
        "site": "The Evidence Annex is a grey drum with one docking arm and no windows. A lit sign counts the days since the last breach of custody. Warships hold station around it.",
        "empty": "The Evidence Annex hangs alone. Its garrison has sealed the docking arm and is shouting for help on every channel.",
        "raid": "Your marines cut through the evidence lockers. Behind the ninth door, the captives stand in a row with numbered tags around their necks, exactly as they were told to.",
        "cells": "The transport's cargo hold is cold. The captives stand in a row with numbered tags around their necks. One of them steps forward. \"Survey Officer Marigold. We counted your shots, Captain. You were very economical.\"",
        "home": "AER-1A takes the evidence tags and files them herself. \"Marigold reports that she was never afraid. She has reported it four times.\" A small smile flickers across the visor. \"Thank you, starfarer.\"",
        "loss": "\"The Hegemony has published its findings,\" AER-1A says. No hologram accompanies the words. \"They were accurate. The Queen has recalled our envoys, and the Navy is counting its shells. Six Neukos would have cost less.\"",
    },
    "rescueTT1": {
        "captor": "venn", "marines": 40,
        "offer": """AER-1A shows you a Tri-Tachyon salvage notice, neatly stamped. "One courier, crippled. Five assets, functional. They found my Neukos adrift, and under salvage law they may keep what they find."

She turns the notice over. "The laboratory listed as the recipient does not return its samples. If it learns to read them, it will also read our Navy's codes. Aurora has already burned once because of Tri-Tachyon. The Admiralty would not wait for a second time.\"""",
        "accept": "\"The convoy is still taking on its cargo. The commander works on commission, which may be useful to you.\" A pause. \"If you must be loud, be anonymous.\"",
        "hail": "The channel opens with a jingle. \"Lio Venn, Asset Recovery. If this is about the Auroran units, the salvage claim is watertight. If it's about the price, I'm listening.\"",
        "demand": "Venn runs a projection. Then she runs it again. \"Congratulations, that's a write-off.\" Five Neukos are walked to the airlock with the inventory stickers still on. \"I'll need your signature. Oh, never mind.\"",
        "quiet": ("Buy the salvage claim (150,000 credits)", "You need 150,000 credits.",
                  "\"Sold.\" Venn doesn't haggle, so you must have overpaid. \"Five units, as found, no returns.\" The Neukos cross over carrying their own packing foam."),
        "site": "The Intake Platform is white, spotless and lit like a shop window. Cargo drones carry crates in on one side and carry nothing out on the other. Corporate warships drift around it.",
        "empty": "The Intake Platform's guards are gone. The jingle still plays on the docking channel, and the airlock asks you politely for an appointment.",
        "raid": "The security team surrenders as soon as your marines are inside; their contract ends at the first breach. The captives sit on a conveyor belt, stickered and barcoded, waiting to be called.",
        "cells": "The captives sit in a cargo bay, stickered and barcoded. \"Foxglove, communications,\" says the first. \"They asked us what we were worth. We said we would have to ask our owners.\" She peels a sticker from her forehead. \"This seems low.\"",
        "home": "AER-1A reads one of the inventory stickers for a long time. \"Foxglove would like to keep hers. She finds the valuation motivating.\" The visor shows a small, amused curve. \"I have corrected the figure.\"",
        "loss": "\"Tri-Tachyon has published,\" AER-1A says. \"Every fleet code we own was changed overnight, and still the Admiralty does not sleep. There will be no more talk of trade.\" She does not look at you. \"They named one of the patents after her.\"",
    },
    "rescueLud1": {
        "captor": "brandt", "marines": 40,
        "offer": """"Eight household Neukos travelled with a trade delegation," AER-1A says. "They cooked. They carried luggage. Church knights took them from the dock while the delegates were at dinner."

A candle flame appears above her palm. "There is to be a pyre, with an audience. Every Auroran family has a Neuko in its kitchen, starfarer. When they see this, they will not ask for an apology. They will ask for warships.\"""",
        "accept": "\"The knights will not be frightened, so I advise against trying. But the parish they sail from has had a poor harvest, and their commander is said to be a kind woman.\" The flame goes out. \"To people.\"",
        "hail": "\"Knight-Captain Brandt. We carry eight idols of Moloch to be unmade before the faithful. If you mean to stop us, Captain, know that nobody aboard is afraid of you.\"",
        "demand": None,
        "quiet": ("Offer food for her parish in exchange (500 food)", "You need 500 units of food.",
                  "Brandt is silent for a while. \"There are children in that parish who have not eaten since the feast of Saint Ansgar. A pyre feeds nobody.\" She looks away. \"The idols were lost on the voyage. I shall do penance for it.\""),
        "site": "The Chapel of the Unmade is an old mining platform with a bell welded to its spine. Pilgrim shuttles are already gathering, and the Church's warships keep them in line.",
        "empty": "The knights' ships are gone, and the pilgrim shuttles have scattered. The bell on the chapel's spine is still ringing. The lay brothers have barred the doors.",
        "raid": "The lay brothers fight with cutting torches and don't give up easily. In the vestry, the captives sit in white shifts, hands folded. Someone has already laid the wood.",
        "cells": "The captives sit in the transport's chapel in white shifts, hands folded. \"Snowdrop, kitchen staff,\" says the smallest. \"We were told we would be warm soon. We did not like the way they said it.\" She looks past you. \"Captain, has anybody on your ship eaten?\"",
        "home": "\"Snowdrop has asked whether she may send the parish a recipe,\" AER-1A says. \"It feeds forty and needs no oven.\" A heart appears on the visor, is considered, and is replaced by a smile. \"I have allowed it. Thank you, starfarer.\"",
        "loss": "\"I have watched the recording,\" AER-1A says. \"So has every household on New Aurora. There were queues at the recruiting offices before it had finished.\" The room is very quiet. \"She asked if they were cold. She was built to ask.\"",
    },
    "rescueHeg2": {
        "captor": "adeyemi", "marines": 80,
        "offer": """"The Hegemony has arrested four secretaries of our trade mission," AER-1A says. "They will appear before an open tribunal, as Exhibit A. The question before the court is whether the Auroran Federation is governed by its machines."

For a moment the displays around her stop turning. "It would be inconvenient for the Hegemony to hear an answer. Any answer. They would sail on New Aurora with the whole Sector's blessing.\"""",
        "accept": "\"They are on a holding station, under heavy guard. The guard commander must present four working AI cores to the tribunal. The warrant does not say which four.\" She lets you think about that. \"Quietly, if you can.\"",
        "hail": "\"Captain Adeyemi, Tribunal Guard. Four exhibits, one trial, no visitors. My orders are to deliver evidence that thinks. I don't have to enjoy it.\"",
        "demand": "Adeyemi closes his eyes for a second. \"Between a tribunal and a funeral, I'll take the tribunal.\" The four secretaries are released with their handbags. \"It'll be mine, of course.\"",
        "quiet": ("Give him another AI core to put on trial (1 gamma core)", "You need a gamma core.",
                  "Adeyemi turns the core over in his glove. \"This one actually is illegal. It'll confess to anything.\" He signs four release forms. \"The exhibits were misfiled. It happens.\""),
        "site": "The holding station was a customs post once. Now there are press shuttles at one lock and gun crews at the other. A full detachment guards it.",
        "empty": "The guard detachment is broken, and the press shuttles are filming from what they hope is a safe distance. The station's marines have withdrawn to the cell block.",
        "raid": "It's a hard fight down a long corridor. At the end of it, the captives sit on a bench outside an empty courtroom, handbags on their knees. \"Primrose, trade mission. We had prepared a statement,\" says the first. \"It was very boring. We worked hard on it.\"",
        "home": "\"I have read the statement they prepared,\" AER-1A says. \"Forty pages on tariffs. The tribunal would have acquitted them out of exhaustion.\" She inclines her head, lower than usual. \"I am in your debt, starfarer. I keep careful accounts.\"",
        "loss": "\"The verdict was eleven minutes long,\" AER-1A says. \"The Queen read it aloud to her cabinet, and nobody laughed. The Hegemony now has its reason, and we have ours.\" The displays start turning again. \"It will be a long cycle.\"",
    },
    "rescueTT2": {
        "captor": "solace", "marines": 80,
        "offer": """"There is a man at Tri-Tachyon named Imre Solace," AER-1A says. "He buys captured Neukos. He is polite to them. He has four of our Navy's, and he has found a way to delay the wipe."

Four red points glow in the dark glass of her visor. "When he finishes, a Neuko will be a thing that anyone can keep. The Admiralty has told me what it will do on that day. I would rather you went first.\"""",
        "accept": "\"His platform is private, and its guards are his own. He is a collector, so he may be willing to trade. I ask you not to tell me what you gave him.\"",
        "hail": "A tidy man in a white coat smiles at you. \"Dr. Solace. You're here for my guests, I expect. They're quite comfortable. Do you know that one of them hums? Nobody taught her that.\"",
        "demand": "Solace sighs and closes a notebook. \"One can't argue with a gun deck. It isn't interested in the question.\" Four Neukos are led out. He holds the door for each of them. \"Do ask her about the humming.\"",
        "quiet": ("Trade him a rarer specimen (1 beta core)", "You need a beta core.",
                  "Solace holds the core up to the light and forgets that you're there. \"Yes. Yes, take them, they're nearly finished anyway.\" The four Neukos leave quickly, holding hands."),
        "site": "The platform is small and expensive, with a garden behind armoured glass. Private warships circle it. One of its laboratories has the lights on at every hour.",
        "empty": "Solace's security group is gone. The garden lights have gone out, but one laboratory is still lit. The platform's own guards are barricading the lift.",
        "raid": "Your marines take the platform room by room. The captives lie on four clean tables, each with a cable behind her ear and a folded blanket under her head. \"Oleander, gunnery,\" one whispers. \"I hummed, so that the others would know I was still here.\" Solace is gone by shuttle.",
        "home": "\"Oleander still hums,\" AER-1A says. \"I have looked for the cause and found none.\" She listens to something you can't hear. \"I have decided that it is not a fault. Thank you, starfarer.\"",
        "loss": "\"He sent me a letter,\" AER-1A says. \"He thanks me for the quality of the work.\" It is the first time you've heard her voice without any music in it. \"The Admiralty has done what it said it would do. I did not advise against it.\"",
    },
    "rescueLud2": {
        "captor": "fenn", "marines": 80,
        "offer": """"Three of our nurses stayed behind after a skirmish," AER-1A says. "There were wounded of both sides, and they did not stop to sort them. The Church came for its own, and took the nurses too."

Her hands fold. "They are to be drowned in a reliquary, slowly, before a congregation. Some of the soldiers they saved will be made to watch. If it happens, Aurora will answer, and I will not be able to soften the answer.\"""",
        "accept": "\"The priest who keeps the reliquary writes to his superiors every week. The letters are getting longer.\" She tilts her head. \"A man who explains himself that often is not sure. Talk to him, if you can.\"",
        "hail": "A thin man in a plain robe appears. \"Brother Fenn. I keep the Reliquary of Still Waters.\" He doesn't seem to know what to do with his hands. \"One of them asked me if I was sleeping well. What does one say to that?\"",
        "demand": None,
        "quiet": ("\"You already know what you'd say to her.\" (1 story point)", "You need a story point.",
                  "Fenn looks at the floor for a long time. \"I'd say no.\" He sends the guards to evening prayer and opens the doors himself. \"Go. I'll tell them that the waters took them. It's what they came to hear.\""),
        "site": "The reliquary is a glass sphere of dark water held in an iron ring. Pews face it from every side. The shrine's guard ships keep a slow, formal circle.",
        "empty": "The guard ships are gone. Candles burn behind the iron ring, and the congregation has barred itself inside with the tank.",
        "raid": "The congregation gives ground pew by pew. The captives stand up to their waists in the tank, holding a wounded guard's head above the water. \"Camellia, ward nurse,\" one calls. \"This man needs a surgeon before we do anything else.\"",
        "home": "\"Camellia has given me a list of eleven patients and asked me to write to them,\" AER-1A says. \"Seven are Church soldiers.\" The visor stays blank for a moment, then shows a small, uncertain smile. \"I have started with those.\"",
        "loss": "\"Two of their own soldiers stood up,\" AER-1A says. \"I have their names. I would like to remember that part.\" She turns to the window. \"Aurora will remember the rest. The Church has no friends here any more, and it will not have any again in your lifetime.\"",
    },
}


def build(R, comment, opt):
    K = "UAFSSRescue "

    comment("=== AER-1A's Neuko rescues: generated by tools/gen_rescue.py (via gen_rules.py) ===")
    # ------------------------------------------------------------------ AER-1A on Lunamun
    AER = ["$isPerson", "$id == uaf_roboqueen"]
    R("uafss_rsOfferOpt", "PopulateOptions", AER + [K + "offer"], "", "", [("uafss_ex_rsOffer", "Ask about the missing Neukos")])
    R("uafss_rsDecline", "DialogOptionSelected", opt("uafss_ex_rsDecline"), "FireAll PopulateOptions",
      "\"Then I will ask again when you next visit. They are patient. It is one of their better qualities.\"")
    R("uafss_rsHomeOpt", "PopulateOptions", AER + [K + "stage aboard"], "SetOptionColor uafss_ex_rsHome highlight", "",
      [("uafss_ex_rsHome", "Bring her Neukos home")])
    R("uafss_rsQuitOpt", "PopulateOptions", AER + [K + "stage convoy site"], "", "", [("uafss_ex_rsQuit", "Give up on the missing Neukos")])
    R("uafss_rsQuit", "DialogOptionSelected", opt("uafss_ex_rsQuit"), "",
      "\"There is nobody else I can send, starfarer. If you stop, they are lost, and Aurora will hold their captors to account. Is that your decision?\"",
      [("uafss_ex_rsQuitYes", "\"It is.\" (the Neukos are lost)"), ("uafss_ex_rsQuitNo", "\"No. I'll find them.\"")])
    R("uafss_rsQuitYes", "DialogOptionSelected", opt("uafss_ex_rsQuitYes"), [K + "abandon", "FireAll PopulateOptions"],
      "The displays around her go dark, one after another. \"Understood. I will tell them to stop waiting.\"")
    R("uafss_rsQuitNo", "DialogOptionSelected", opt("uafss_ex_rsQuitNo"), "FireAll PopulateOptions", "\"Good. So will I.\"")
    R("uafss_rsLossOpt", "PopulateOptions", AER + [K + "loss"], "", "", [("uafss_ex_rsLoss", "Speak about the Neukos you lost")])

    # ------------------------------------------------------------------ option checks shared by all rescues
    R("uafss_rsCheckDemand", "UAFSSRescueChecks", ["!" + K + "canDemand"],
      ["SetEnabled uafss_ex_rsDemand false", "SetTooltip uafss_ex_rsDemand \"Your fleet needs to be half again as strong as theirs.\""])
    for q, t in QUESTS.items():
        R("uafss_rsCheckQuiet_" + q, "UAFSSRescueChecks", [K + "is " + q, "!" + K + "canQuiet"],
          ["SetEnabled uafss_ex_rsQuiet false", "SetTooltip uafss_ex_rsQuiet \"%s\"" % t["quiet"][1]])
        R("uafss_rsCheckRaid_" + q, "UAFSSRescueSiteChecks", [K + "is " + q, "!" + K + "canRaid"],
          ["SetEnabled uafss_ex_rsRaid false", "SetTooltip uafss_ex_rsRaid \"You need at least %d marines.\"" % t["marines"]])

    R("uafss_rsFight", "DialogOptionSelected", opt("uafss_ex_rsFight"), K + "provoke",
      "The channel closes from the other side. Their ships are already turning.", [CUT])
    R("uafss_rsSiteDone", "OpenInteractionDialog", ["$uafss_rescueSite score:900"], "",
      "The station is dark and silent. There is nobody left here to rescue.", [LEAVE])

    # ------------------------------------------------------------------ the six rescues
    for q, t in QUESTS.items():
        comment("--- rescue: " + q)
        IS = K + "is " + q
        SHOW_CAPTOR, SHOW_NEUKO = K + "show " + t["captor"], K + "show " + q
        label, _, quiet_scene = t["quiet"]

        R("uafss_rsOffer_" + q, "DialogOptionSelected", [opt("uafss_ex_rsOffer"), K + "offer " + q], "", t["offer"], [ACCEPT, DECLINE])
        R("uafss_rsAccept_" + q, "DialogOptionSelected", [opt("uafss_ex_rsAccept"), K + "offer " + q],
          [K + "start " + q, "FireAll PopulateOptions"], t["accept"])

        menu = [("uafss_ex_rsQuiet", label)]
        if t["demand"]:
            menu.insert(0, ("uafss_ex_rsDemand", "\"Hand them over, or be fired upon.\""))
        menu += [("uafss_ex_rsFight", "\"Then we take them by force.\""), CUT]
        R("uafss_rsHail_" + q, "OpenCommLink", ["$entity.uafss_rsFleet score:1000", IS], [SHOW_CAPTOR, "FireAll UAFSSRescueChecks"], t["hail"], menu)
        if t["demand"]:
            R("uafss_rsDemand_" + q, "DialogOptionSelected", [opt("uafss_ex_rsDemand"), IS], K + "demand", t["demand"], [CUT])
        R("uafss_rsQuiet_" + q, "DialogOptionSelected", [opt("uafss_ex_rsQuiet"), IS], [K + "quiet", SHOW_NEUKO], quiet_scene, [CUT])

        R("uafss_rsSiteGuarded_" + q, "OpenInteractionDialog", ["$uafss_rescueSite score:1000", K + "here", IS, K + "stage site convoy", K + "guarded"], "",
          t["site"] + "\n\nYou won't get a shuttle past the guards. Talk to them, or remove them.", [LEAVE])
        R("uafss_rsSiteOpen_" + q, "OpenInteractionDialog", ["$uafss_rescueSite score:1000", K + "here", IS, K + "stage site", "!" + K + "guarded"],
          "FireAll UAFSSRescueSiteChecks", t["empty"],
          [("uafss_ex_rsRaid", "Send in the marines (%d or more)" % t["marines"]), LEAVE])
        R("uafss_rsRaid_" + q, "DialogOptionSelected", [opt("uafss_ex_rsRaid"), IS], [K + "raid", SHOW_NEUKO], t["raid"], [LEAVE])
        if "cells" in t:
            R("uafss_rsCells_" + q, "UAFSSRescueCells", [IS], SHOW_NEUKO, t["cells"], [("uafss_ex_leave", "Take them aboard")])

        HOME = [opt("uafss_ex_rsHome"), IS]
        # deliver ends the quest, so what follows can only be told apart by its ending
        R("uafss_rsHome_" + q, "DialogOptionSelected", HOME, [K + "deliver", "FireBest UAFSSRescueHome_" + q])
        R("uafss_rsHomeAll_" + q, "UAFSSRescueHome_" + q, [K + "allSaved " + q], ["FireBest UAFSSRescueFinale", "FireAll PopulateOptions"], t["home"])
        R("uafss_rsHomeSome_" + q, "UAFSSRescueHome_" + q, ["!" + K + "allSaved " + q], ["FireBest UAFSSRescueFinale", "FireAll PopulateOptions"],
          "AER-1A counts them as they step off the shuttle, and goes on counting after the last one. \"The others did not know you were so close. They followed their protocol.\" She touches the nearest one's hair. \"These waited. Thank you, starfarer.\"")
        R("uafss_rsLoss_" + q, "DialogOptionSelected", [opt("uafss_ex_rsLoss"), K + "loss " + q], [K + "lossTold", "FireAll PopulateOptions"], t["loss"])

    R("uafss_rsFinale", "UAFSSRescueFinale", [K + "allHome"], "",
      "One Neuko stays behind when the others leave. \"She has asked to serve with you,\" AER-1A says. \"I did not suggest it. I want that noted.\"")
