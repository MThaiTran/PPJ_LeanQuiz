export interface ChestResponse {
  id?: string;
  name?: string;
  description?: string;
  price?: number;
}

export interface PaymentPacketResponse {
  id: string;
  gemGain: number;
  amount: number;
  currency: string;
  status: "pending" | "completed" | "failed";
  createdAt: string;
}
