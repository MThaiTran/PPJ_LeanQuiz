import { useEffect, useState } from "react";
import type { ChestResponse } from "../../types/economy.types.ts";
import { economyService } from "../../services/economy.service.ts";
import ChestCardItem from "../../components/common/ChestCardItem.tsx";
import ChestCardItemDetailPreview from "../../components/common/ChestCardItemDetailPreview.tsx";

interface RewardPreview {
  item: string;
  rarity: string;
  dropRate: string;
}

const rewardProfiles: Record<string, RewardPreview[]> = {
  bronze: [
    { item: "Small Gem Bundle", rarity: "Common", dropRate: "55%" },
    { item: "XP Scroll", rarity: "Common", dropRate: "25%" },
    { item: "Lucky Key", rarity: "Rare", dropRate: "15%" },
    { item: "Lucky Key", rarity: "Rare", dropRate: "15%" },
    { item: "Lucky Key", rarity: "Rare", dropRate: "15%" },
    { item: "Arena Ticket", rarity: "Epic", dropRate: "5%" },
  ],
  silver: [
    { item: "Gem Bundle", rarity: "Common", dropRate: "40%" },
    { item: "Practice Booster", rarity: "Rare", dropRate: "30%" },
    { item: "Skill Shard", rarity: "Rare", dropRate: "20%" },
    { item: "Heroic Token", rarity: "Epic", dropRate: "10%" },
  ],
  gold: [
    { item: "Large Gem Bundle", rarity: "Rare", dropRate: "35%" },
    { item: "Streak Protector", rarity: "Rare", dropRate: "25%" },
    { item: "Mastery Badge", rarity: "Epic", dropRate: "25%" },
    { item: "Mythic Fragment", rarity: "Legendary", dropRate: "15%" },
  ],
  diamond: [
    { item: "Premium Gem Bundle", rarity: "Epic", dropRate: "40%" },
    { item: "Rank Guard", rarity: "Epic", dropRate: "30%" },
    { item: "Legend Core", rarity: "Legendary", dropRate: "20%" },
    { item: "Ascension Sigil", rarity: "Mythic", dropRate: "10%" },
  ],
  default: [
    { item: "Gem Bundle", rarity: "Common", dropRate: "50%" },
    { item: "Learning Booster", rarity: "Rare", dropRate: "30%" },
    { item: "Challenge Pass", rarity: "Epic", dropRate: "15%" },
    { item: "Collector Relic", rarity: "Legendary", dropRate: "5%" },
  ],
};

function getRewardPreview(chest: ChestResponse): RewardPreview[] {
  const name = chest.name?.toLowerCase() || "";

  if (name.includes("bronze")) {
    return rewardProfiles.bronze;
  }

  if (name.includes("silver")) {
    return rewardProfiles.silver;
  }

  if (name.includes("gold")) {
    return rewardProfiles.gold;
  }

  if (name.includes("diamond")) {
    return rewardProfiles.diamond;
  }

  return rewardProfiles.default;
}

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
          rewardPool={getRewardPreview(selectedChest)}
          onClose={() => setSelectedChest(null)}
        />
      )}
    </div>
  );
}
