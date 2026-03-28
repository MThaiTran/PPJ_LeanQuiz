export interface ChestResponse {
  id?: string;
  name?: string;
  description?: string;
  price?: number;
  chestItems?: ChestItemResponse[];
}

export interface ChestItemResponse {
  dropRate: number;
  minDropQuantity: number;
  maxDropQuantity: number;
  item?: ItemResponse;
}

export interface ItemResponse {
  id: string;
  name: string;
  description: string;
  price: number;
  imageUrl?: string;
  tier: number;
  itemType?: ItemTypeResponse;
}

export interface ItemTypeResponse {
  id: string;
  name: string;
}

export interface PaymentPacketResponse {
  id: string;
  gemGain: number;
  amount: number;
  currency: string;
  status: "pending" | "completed" | "failed";
  createdAt: string;
}

export interface OpenedChestResultResponse {
  droppedItems: { [key: string]: number };
  droppedGems: number;
}

export interface UserResponse {
  id: string;
  username: string;
  email: string;
  gemBalance: number;
  userItems?: UserItemResponse[];
}

export interface UserItemResponse {
  id: string;
  quantity: number;
  isEquipped: boolean;
  item?: ItemResponse;
}
