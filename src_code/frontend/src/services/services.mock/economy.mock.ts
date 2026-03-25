import type {
  ChestResponse,
  PaymentPacketResponse,
} from "../../types/economy.types";

/**
 * Mock data service for development
 * Use when backend is unavailable or for testing
 * Enable via VITE_USE_MOCK=true environment variable
 */

export const mockChestData: ChestResponse[] = [
  {
    id: "550e8400-e29b-41d4-a716-446655440001",
    name: "Bronze Chest",
    description: "A modest chest containing basic gems.",
    price: 50,
  },
  {
    id: "550e8400-e29b-41d4-a716-446655440002",
    name: "Silver Chest",
    description: "A shiny chest with more valuable gems.",
    price: 100,
  },
  {
    id: "550e8400-e29b-41d4-a716-446655440003",
    name: "Gold Chest",
    description: "A prestigious chest filled with rare gems.",
    price: 250,
  },
  {
    id: "550e8400-e29b-41d4-a716-446655440004",
    name: "Diamond Chest",
    description: "The ultimate chest with legendary gems.",
    price: 500,
  },
  {
    id: "550e8400-e29b-41d4-a716-446655440005",
    name: "Platinum Chest",
    description: "An exclusive chest with exclusive rewards.",
    price: 1000,
  },
  {
    id: "550e8400-e29b-41d4-a716-446655440006",
    name: "Mystical Chest",
    description: "A mysterious chest with rare enchanted items.",
    price: 750,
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

export const economyMockService = {
  async getAllPaymentPackets(): Promise<PaymentPacketResponse[]> {
    await new Promise((resolve) => setTimeout(resolve, 0));
    return mockPaymentPacketData;
  },

  /**
   * Return mock chest list
   */
  async getAllChests(): Promise<ChestResponse[]> {
    // Simulate network delay
    await new Promise((resolve) => setTimeout(resolve, 0));
    return mockChestData;
  },

  /**
   * Simulate opening a chest
   */
  async openChest(chestId: string): Promise<{ message: string }> {
    await new Promise((resolve) => setTimeout(resolve, 50));
    const chest = mockChestData.find((c) => c.id === chestId);
    if (!chest) {
      throw new Error(`Chest with ID ${chestId} not found`);
    }
    return { message: `Successfully opened ${chest.name}!` };
  },
};
