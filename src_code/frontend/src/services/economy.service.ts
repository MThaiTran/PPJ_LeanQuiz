import type {
  ChestResponse,
  PaymentPacketResponse,
} from "../types/economy.types";
import { apiClient } from "./api";
import { apiConfig } from "../config/api";
import { economyMockService } from "./services.mock/economy.mock";

export const economyService = {
  async getAllPaymentPackets(): Promise<PaymentPacketResponse[]> {
    console.log("Fetching payment packets...", {
      useMock: import.meta.env.VITE_USE_MOCK,
    });
    if (apiConfig.useMock) {
      return economyMockService.getAllPaymentPackets();
    }

    try {
      return await apiClient.get<PaymentPacketResponse[]>("/payment-packets");
    } catch (error) {
      console.error("Error fetching payment packets from API:", error);
      return economyMockService.getAllPaymentPackets();
    }
  },

  async getAllChests(): Promise<ChestResponse[]> {
    console.log("Fetching chests...", { useMock: apiConfig.useMock });
    if (apiConfig.useMock) {
      console.log("Using mock chest data (VITE_USE_MOCK=true)");
      return economyMockService.getAllChests();
    }

    try {
      return await apiClient.get<ChestResponse[]>("/chests");
    } catch (error) {
      console.error("Error fetching chests from API:", error);
      console.log("Falling back to mock data...");
      return economyMockService.getAllChests();
    }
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
