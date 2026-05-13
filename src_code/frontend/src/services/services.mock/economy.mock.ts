import type {
  ChestResponse,
  PaymentPacketResponse,
  UserItemResponse,
} from "../../types/economy.types";
import { mockApiHelper } from "../../utils/apiHelper";
import {
  mockChestData,
  mockPaymentPacketData,
  mockUserInventoryData,
} from "./mock.data";

/**
 * Mock data service for development
 * Use when backend is unavailable or for testing
 * Enable via VITE_USE_MOCK=true environment variable
 */

export const economyMockService = {
  async getAllPaymentPackets(): Promise<PaymentPacketResponse[]> {
    return await mockApiHelper<PaymentPacketResponse[]>(mockPaymentPacketData);
  },

  async getAllChests(): Promise<ChestResponse[]> {
    return await mockApiHelper<ChestResponse[]>(mockChestData);
  },

  async getUserInventory(): Promise<UserItemResponse[]> {
    return await mockApiHelper<UserItemResponse[]>(mockUserInventoryData);
  },

  async openChest(chestId: string): Promise<{ message: string }> {
    await new Promise((resolve) => setTimeout(resolve, 50));
    const chest = mockChestData.find((c) => c.id === chestId);
    if (!chest) {
      throw new Error(`Chest with ID ${chestId} not found`);
    }
    return { message: `Successfully opened ${chest.name}!` };
  },
};
