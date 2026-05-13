import { useEffect, useState } from "react";
import type { ChestResponse } from "../../types/economy.types.ts";
import { economyService } from "../../services/economy.service.ts";
import ChestCardItem from "../../components/common/ChestCardItem.tsx";
import ChestCardItemDetailPreview from "../../components/common/ChestCardItemDetailPreview.tsx";

export default function ChestShopPage() {
  const [chestResponses, setChestResponses] = useState<ChestResponse[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [selectedChest, setSelectedChest] = useState<ChestResponse | null>(
    null,
  );

  useEffect(() => {
    const fetchChests = async () => {
      try {
        setLoading(true);
        setError(null);
        const data = await economyService.getAllChests();
        setChestResponses(data);
      } catch (err) {
        setError(err instanceof Error ? err.message : "Failed to load chests");
        console.error("Error loading chests:", err);
      } finally {
        setLoading(false);
      }
    };

    fetchChests();
  }, []);

  const handleBuyChest = async (chestId: string) => {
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
      {chestResponses.length === 0 ? (
        <p className="text-gray-500">No chests available.</p>
      ) : (
        <div className="grid grid-cols-5 gap-4">
          {chestResponses.map((chestResponse) => (
            <ChestCardItem
              key={chestResponse.id}
              chestResponse={chestResponse}
              onBuyChest={handleBuyChest}
              onViewDetails={setSelectedChest}
            />
          ))}
        </div>
      )}

      {selectedChest && (
        <ChestCardItemDetailPreview
          selectedChest={selectedChest}
          chestItems={selectedChest.chestItems || []}
          onClose={() => setSelectedChest(null)}
        />
      )}
    </div>
  );
}
