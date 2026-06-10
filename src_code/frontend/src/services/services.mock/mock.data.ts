import type {
  ChestResponse,
  PaymentPacketResponse,
  UserItemResponse,
} from "../../types/economy.types";

export const mockChestData: ChestResponse[] = [
  {
    id: "550e8400-e29b-41d4-a716-446655440001",
    name: "Bronze Chest",
    description: "A modest chest containing basic gems.",
    price: 50,
    chestItems: [
      {
        dropRate: 0.55,
        minDropQuantity: 30,
        maxDropQuantity: 80,
        item: {
          id: "item-gem-small",
          name: "Small Gem Bundle",
          description: "A handful of gems for quick upgrades.",
          price: 0,
          tier: 1,
          itemType: {
            id: "type-currency",
            name: "Currency",
          },
        },
      },
      {
        dropRate: 0.25,
        minDropQuantity: 1,
        maxDropQuantity: 2,
        item: {
          id: "item-xp-scroll",
          name: "XP Scroll",
          description: "Boosts lesson XP gains for a short duration.",
          price: 0,
          tier: 1,
          itemType: {
            id: "type-booster",
            name: "Booster",
          },
        },
      },
      {
        dropRate: 0.15,
        minDropQuantity: 1,
        maxDropQuantity: 1,
        item: {
          id: "item-lucky-key",
          name: "Lucky Key",
          description: "Unlocks bonus challenge rooms.",
          price: 0,
          tier: 2,
          itemType: {
            id: "type-key",
            name: "Key",
          },
        },
      },
      {
        dropRate: 0.05,
        minDropQuantity: 1,
        maxDropQuantity: 1,
        item: {
          id: "item-arena-ticket",
          name: "Arena Ticket",
          description: "Entry ticket for ranked arena.",
          price: 0,
          tier: 3,
          itemType: {
            id: "type-ticket",
            name: "Ticket",
          },
        },
      },
    ],
  },
  {
    id: "550e8400-e29b-41d4-a716-446655440002",
    name: "Silver Chest",
    description: "A shiny chest with more valuable gems.",
    price: 100,
    chestItems: [
      {
        dropRate: 0.4,
        minDropQuantity: 80,
        maxDropQuantity: 150,
        item: {
          id: "item-gem-medium",
          name: "Gem Bundle",
          description: "A medium bundle of gems.",
          price: 0,
          tier: 1,
          itemType: {
            id: "type-currency",
            name: "Currency",
          },
        },
      },
      {
        dropRate: 0.3,
        minDropQuantity: 1,
        maxDropQuantity: 1,
        item: {
          id: "item-practice-booster",
          name: "Practice Booster",
          description: "Boosts practice rewards.",
          price: 0,
          tier: 2,
          itemType: {
            id: "type-booster",
            name: "Booster",
          },
        },
      },
      {
        dropRate: 0.2,
        minDropQuantity: 1,
        maxDropQuantity: 3,
        item: {
          id: "item-skill-shard",
          name: "Skill Shard",
          description: "Used to enhance skill cards.",
          price: 0,
          tier: 2,
          itemType: {
            id: "type-material",
            name: "Material",
          },
        },
      },
      {
        dropRate: 0.1,
        minDropQuantity: 1,
        maxDropQuantity: 1,
        item: {
          id: "item-heroic-token",
          name: "Heroic Token",
          description: "Token for special event exchange.",
          price: 0,
          tier: 3,
          itemType: {
            id: "type-token",
            name: "Token",
          },
        },
      },
    ],
  },
  {
    id: "550e8400-e29b-41d4-a716-446655440003",
    name: "Gold Chest",
    description: "A prestigious chest filled with rare gems.",
    price: 250,
    chestItems: [
      {
        dropRate: 0.35,
        minDropQuantity: 180,
        maxDropQuantity: 320,
        item: {
          id: "item-gem-large",
          name: "Large Gem Bundle",
          description: "A large bundle of gems.",
          price: 0,
          tier: 2,
          itemType: {
            id: "type-currency",
            name: "Currency",
          },
        },
      },
      {
        dropRate: 0.25,
        minDropQuantity: 1,
        maxDropQuantity: 1,
        item: {
          id: "item-streak-protector",
          name: "Streak Protector",
          description: "Protects your win streak from one loss.",
          price: 0,
          tier: 2,
          itemType: {
            id: "type-protection",
            name: "Protection",
          },
        },
      },
      {
        dropRate: 0.25,
        minDropQuantity: 1,
        maxDropQuantity: 1,
        item: {
          id: "item-mastery-badge",
          name: "Mastery Badge",
          description: "Badge used for mastery progression.",
          price: 0,
          tier: 3,
          itemType: {
            id: "type-badge",
            name: "Badge",
          },
        },
      },
      {
        dropRate: 0.15,
        minDropQuantity: 1,
        maxDropQuantity: 1,
        item: {
          id: "item-mythic-fragment",
          name: "Mythic Fragment",
          description: "Rare fragment for mythic crafting.",
          price: 0,
          tier: 4,
          itemType: {
            id: "type-fragment",
            name: "Fragment",
          },
        },
      },
    ],
  },
  {
    id: "550e8400-e29b-41d4-a716-446655440004",
    name: "Diamond Chest",
    description: "The ultimate chest with legendary gems.",
    price: 500,
    chestItems: [
      {
        dropRate: 0.4,
        minDropQuantity: 300,
        maxDropQuantity: 520,
        item: {
          id: "item-gem-premium",
          name: "Premium Gem Bundle",
          description: "A premium bundle of gems.",
          price: 0,
          tier: 3,
          itemType: {
            id: "type-currency",
            name: "Currency",
          },
        },
      },
      {
        dropRate: 0.3,
        minDropQuantity: 1,
        maxDropQuantity: 1,
        item: {
          id: "item-rank-guard",
          name: "Rank Guard",
          description: "Prevents rank loss for one match.",
          price: 0,
          tier: 3,
          itemType: {
            id: "type-protection",
            name: "Protection",
          },
        },
      },
      {
        dropRate: 0.2,
        minDropQuantity: 1,
        maxDropQuantity: 1,
        item: {
          id: "item-legend-core",
          name: "Legend Core",
          description: "Core component for legendary upgrades.",
          price: 0,
          tier: 4,
          itemType: {
            id: "type-core",
            name: "Core",
          },
        },
      },
      {
        dropRate: 0.1,
        minDropQuantity: 1,
        maxDropQuantity: 1,
        item: {
          id: "item-ascension-sigil",
          name: "Ascension Sigil",
          description: "Mythic sigil used for ascension.",
          price: 0,
          tier: 5,
          itemType: {
            id: "type-sigil",
            name: "Sigil",
          },
        },
      },
    ],
  },
  {
    id: "550e8400-e29b-41d4-a716-446655440005",
    name: "Platinum Chest",
    description: "An exclusive chest with exclusive rewards.",
    price: 1000,
    chestItems: [
      {
        dropRate: 0.5,
        minDropQuantity: 250,
        maxDropQuantity: 450,
        item: {
          id: "item-gem-elite",
          name: "Elite Gem Bundle",
          description: "Large amount of gems.",
          price: 0,
          tier: 3,
          itemType: {
            id: "type-currency",
            name: "Currency",
          },
        },
      },
      {
        dropRate: 0.3,
        minDropQuantity: 1,
        maxDropQuantity: 2,
        item: {
          id: "item-knowledge-tome",
          name: "Knowledge Tome",
          description: "Improves learning rewards.",
          price: 0,
          tier: 3,
          itemType: {
            id: "type-booster",
            name: "Booster",
          },
        },
      },
      {
        dropRate: 0.15,
        minDropQuantity: 1,
        maxDropQuantity: 1,
        item: {
          id: "item-legend-token",
          name: "Legend Token",
          description: "Token for limited exchanges.",
          price: 0,
          tier: 4,
          itemType: {
            id: "type-token",
            name: "Token",
          },
        },
      },
      {
        dropRate: 0.05,
        minDropQuantity: 1,
        maxDropQuantity: 1,
        item: {
          id: "item-mythic-emblem",
          name: "Mythic Emblem",
          description: "Ultra-rare emblem collectible.",
          price: 0,
          tier: 5,
          itemType: {
            id: "type-emblem",
            name: "Emblem",
          },
        },
      },
    ],
  },
  {
    id: "550e8400-e29b-41d4-a716-446655440006",
    name: "Mystical Chest",
    description: "A mysterious chest with rare enchanted items.",
    price: 750,
    chestItems: [
      {
        dropRate: 0.45,
        minDropQuantity: 150,
        maxDropQuantity: 280,
        item: {
          id: "item-gem-arcane",
          name: "Arcane Gem Bundle",
          description: "A magical bundle of gems.",
          price: 0,
          tier: 2,
          itemType: {
            id: "type-currency",
            name: "Currency",
          },
        },
      },
      {
        dropRate: 0.3,
        minDropQuantity: 1,
        maxDropQuantity: 1,
        item: {
          id: "item-enchanted-key",
          name: "Enchanted Key",
          description: "Key infused with arcane energy.",
          price: 0,
          tier: 3,
          itemType: {
            id: "type-key",
            name: "Key",
          },
        },
      },
      {
        dropRate: 0.2,
        minDropQuantity: 1,
        maxDropQuantity: 1,
        item: {
          id: "item-rune-fragment",
          name: "Rune Fragment",
          description: "Fragment used for rune crafting.",
          price: 0,
          tier: 4,
          itemType: {
            id: "type-fragment",
            name: "Fragment",
          },
        },
      },
      {
        dropRate: 0.05,
        minDropQuantity: 1,
        maxDropQuantity: 1,
        item: {
          id: "item-celestial-orb",
          name: "Celestial Orb",
          description: "A mythic orb from ancient vaults.",
          price: 0,
          tier: 5,
          itemType: {
            id: "type-orb",
            name: "Orb",
          },
        },
      },
    ],
  },
];

export const mockPaymentPacketData: PaymentPacketResponse[] = [
  {
    id: "2e2e1f54-5da1-4316-a203-03edfacf1001",
    gemGain: 50,
    amount: 29999,
    currency: "VND",
    status: "completed",
    createdAt: "2026-03-25T10:00:00.000Z",
  },
  {
    id: "2e2e1f54-5da1-4316-a203-03edfacf1002",
    gemGain: 120,
    amount: 99,
    currency: "VND",
    status: "completed",
    createdAt: "2026-03-25T10:05:00.000Z",
  },
  {
    id: "2e2e1f54-5da1-4316-a203-03edfacf1003",
    gemGain: 300,
    amount: 199,
    currency: "VND",
    status: "pending",
    createdAt: "2026-03-25T10:10:00.000Z",
  },
  {
    id: "2e2e1f54-5da1-4316-a203-03edfacf1004",
    gemGain: 700,
    amount: 349,
    currency: "VND",
    status: "completed",
    createdAt: "2026-03-25T10:15:00.000Z",
  },
  {
    id: "2e2e1f54-5da1-4316-a203-03edfacf1005",
    gemGain: 1500,
    amount: 699,
    currency: "VND",
    status: "failed",
    createdAt: "2026-03-25T10:20:00.000Z",
  },
];

export const mockUserInventoryData: UserItemResponse[] = [
  {
    id: "user-item-001",
    quantity: 240,
    isEquipped: false,
    item: {
      id: "item-gem-small",
      name: "Small Gem Bundle",
      description: "A handful of gems for quick upgrades.",
      price: 0,
      tier: 1,
      itemType: {
        id: "type-currency",
        name: "Currency",
      },
    },
  },
  {
    id: "user-item-002",
    quantity: 8,
    isEquipped: false,
    item: {
      id: "item-xp-scroll",
      name: "XP Scroll",
      description: "Boosts lesson XP gains for a short duration.",
      price: 0,
      tier: 1,
      itemType: {
        id: "type-booster",
        name: "Booster",
      },
    },
  },
  {
    id: "user-item-003",
    quantity: 3,
    isEquipped: true,
    item: {
      id: "item-rank-guard",
      name: "Rank Guard",
      description: "Prevents rank loss for one match.",
      price: 0,
      tier: 3,
      itemType: {
        id: "type-protection",
        name: "Protection",
      },
    },
  },
  {
    id: "user-item-004",
    quantity: 1,
    isEquipped: false,
    item: {
      id: "item-legend-core",
      name: "Legend Core",
      description: "Core component for legendary upgrades.",
      price: 0,
      tier: 4,
      itemType: {
        id: "type-core",
        name: "Core",
      },
    },
  },
  {
    id: "user-item-005",
    quantity: 1,
    isEquipped: true,
    item: {
      id: "item-mythic-emblem",
      name: "Mythic Emblem",
      description: "Ultra-rare emblem collectible.",
      price: 0,
      tier: 5,
      itemType: {
        id: "type-emblem",
        name: "Emblem",
      },
    },
  },
];
