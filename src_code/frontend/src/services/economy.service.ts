import type {
  ChestResponse,
  PaymentPacketResponse,
  UserItemResponse,
} from "../types/economy.types";
import { apiClient } from "./api";
import { apiConfig } from "../config/api";
import { economyMockService } from "./services.mock/economy.mock";
import { apiHelper } from "../utils/apiHelper";

export const economyService = {
  async getAllPaymentPackets(): Promise<PaymentPacketResponse[]> {
    return await apiHelper<PaymentPacketResponse[]>(
      () => economyMockService.getAllPaymentPackets(),
      () => apiClient.get<PaymentPacketResponse[]>("/payment-packets"),
    );
  },

  async getAllChests(): Promise<ChestResponse[]> {
    return await apiHelper<ChestResponse[]>(
      () => economyMockService.getAllChests(),
      () => apiClient.get<ChestResponse[]>("/chests"),
    );
  },

  async getUserInventory(): Promise<UserItemResponse[]> {
    return await apiHelper<UserItemResponse[]>(
      () => economyMockService.getUserInventory(),
      () => apiClient.get<UserItemResponse[]>("/users/me/inventory"),
    );
  },

  async openChest(chestId: string): Promise<void> {
    if (apiConfig.useMock) {
      console.log("Using mock chest open (VITE_USE_MOCK=true)");
      await economyMockService.openChest(chestId);
      return;
    }

    try {
      await apiClient.post("/economy-manager/open-chest", { chestId });
    } catch (error) {
      console.error("Error opening chest via API:", error);
      console.log("Falling back to mock service...");
      await economyMockService.openChest(chestId);
    }
  },
};
