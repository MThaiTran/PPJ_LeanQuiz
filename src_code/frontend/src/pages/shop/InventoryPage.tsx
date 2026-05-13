import { useEffect, useMemo, useState } from "react";
import { economyService } from "../../services/economy.service";
import type { UserItemResponse } from "../../types/economy.types";
import UserInventoryCardItem from "../../components/common/UserInventoryCardItem";

export default function InventoryPage() {
  const [inventoryItems, setInventoryItems] = useState<UserItemResponse[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    const fetchUserInventory = async () => {
      try {
        setLoading(true);
        setError(null);
        const data = await economyService.getUserInventory();
        setInventoryItems(data);
      } catch (err) {
        setError(
          err instanceof Error ? err.message : "Failed to load user inventory",
        );
        console.error("Error loading user inventory:", err);
      } finally {
        setLoading(false);
      }
    };

    fetchUserInventory();
  }, []);

  const totalItems = useMemo(
    () =>
      inventoryItems.reduce(
        (total, userInventory) => total + userInventory.quantity,
        0,
      ),
    [inventoryItems],
  );

  if (loading) {
    return (
      <div className="flex items-center justify-center p-4">
        <p className="text-lg text-gray-500">Loading inventory...</p>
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
      <div className="mb-6 flex flex-wrap items-center justify-between gap-3">
        <div>
          <h1 className="text-3xl font-bold text-white">User Inventory</h1>
          <p className="mt-2 text-sm text-slate-300">
            Your collected User Items are listed below.
          </p>
        </div>

        <div className="rounded-xl border border-white/10 bg-surface-card px-4 py-3 shadow-lg">
          <p className="text-xs uppercase tracking-wider text-slate-400">
            Total Quantity
          </p>
          <p className="text-2xl font-black text-white">{totalItems}</p>
        </div>
      </div>

      {inventoryItems.length === 0 ? (
        <div className="rounded-2xl border border-white/10 bg-surface-card p-8 text-center">
          <p className="text-lg text-slate-300">No inventory items found.</p>
        </div>
      ) : (
        <div className="grid grid-cols-5 gap-4">
          {inventoryItems.map((userInventory) => (
            <UserInventoryCardItem
              key={userInventory.id}
              userInventory={userInventory}
            />
          ))}
        </div>
      )}
    </div>
  );
}
