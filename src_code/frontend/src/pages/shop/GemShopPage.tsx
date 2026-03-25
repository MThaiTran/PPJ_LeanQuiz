import { useEffect, useState } from "react";
import GemCardItem from "../../components/common/GemCardItem.tsx";
import type { PaymentPacketResponse } from "../../types/economy.types.ts";
import { economyService } from "../../services/economy.service.ts";

export default function GemShopPage() {
  const [paymentPackets, setPaymentPackets] = useState<PaymentPacketResponse[]>(
    [],
  );
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    const fetchChests = async () => {
      try {
        setLoading(true);
        setError(null);
        const data = await economyService.getAllPaymentPackets();
        setPaymentPackets(data);
      } catch (err) {
        setError(
          err instanceof Error ? err.message : "Failed to load payment packets",
        );
        console.error("Error loading payment packets:", err);
      } finally {
        setLoading(false);
      }
    };

    fetchChests();
  }, []);

  const handleOpenChest = async (chestId: string) => {
    try {
      await economyService.openChest(chestId);
      console.log(`Successfully opened chest ${chestId}`);
      // TODO: Refresh chest list or show reward modal
    } catch (err) {
      console.error("Failed to open chest:", err);
    }
  };

  if (loading) {
    return (
      <div className="flex items-center justify-center p-4">
        <p className="text-lg text-gray-500">Loading chests...</p>
      </div>
    );
  }

  if (error) {
    return (
      <div className="p-4">
        <p className="text-lg text-red-500">Error: {error}</p>
      </div>
    );
  }

  return (
    <div className="p-4">
      <h2 className="mb-6 text-2xl font-bold">Shop</h2>
      {paymentPackets.length === 0 ? (
        <p className="text-gray-500">No payment packets available.</p>
      ) : (
        <div className="grid grid-cols-5 gap-4">
          {paymentPackets.map((packet) => (
            <GemCardItem
              key={packet.id}
              paymentPacketResponse={packet}
              onBuyPacket={handleOpenChest}
            />
          ))}
        </div>
      )}
    </div>
  );
}
