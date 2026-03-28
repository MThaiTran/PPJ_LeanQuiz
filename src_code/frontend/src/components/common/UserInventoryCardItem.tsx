import chestImage from "../../assets/images/common_no_glow.png";
import type { UserItemResponse } from "../../types/economy.types";

interface UserInventoryCardItemProps {
  userInventory: UserItemResponse;
}

export default function UserInventoryCardItem({
  userInventory,
}: UserInventoryCardItemProps) {
  if (!userInventory) {
    return (
      <div className="rounded-xl bg-surface-card hover:bg-surface transition-colors p-4 flex flex-col items-center w-64 shadow-lg shadow-brand/20">
        <p>Item not available</p>
      </div>
    );
  }

  return (
    <div className="group relative w-64 rounded-2xl border border-brand bg-brand p-2 shadow-[0_10px_24px_rgba(0,0,0,0.45)] transition-all duration-300 hover:-translate-y-1 hover:rotate-[0.4deg] hover:shadow-[0_18px_34px_rgba(0,0,0,0.5)]">
      <div className="absolute -left-2 -top-2 z-20 flex size-9 items-center justify-center rounded-lg border border-brand bg-brand-light text-sm font-black text-content-secondary-hover shadow-md">
        {userInventory.item?.tier ?? "N/A"}
      </div>

      <div className="absolute -bottom-2 -right-2 z-20 rounded-lg border border-brand bg-brand-light px-2 py-1 text-xs font-black text-content-secondary-hover shadow-md">
        x{userInventory.quantity}
      </div>

      <div className="relative overflow-hidden rounded-xl border border-brand bg-linear-to-b from-brand-light/95 via-brand-light/80 to-brand-light/90 p-4">
        <div className="pointer-events-none absolute inset-0 bg-[radial-gradient(circle_at_1px_1px,var(--color-brand)_1px,transparent_0)] bg-size-[10px_10px] opacity-12" />

        <div className="w-full flex flex-col items-center mt-1">
          <h2 className="text-xl font-black text-content-secondary-hover text-center mb-3 leading-tight drop-shadow-sm">
            {userInventory.item?.name || "Unknown Item"}
          </h2>

          <div className="relative w-full rounded-lg border border-brand bg-linear-to-b from-white/65 to-brand-light/60 p-2 mb-1">
            <img
              src={chestImage}
              alt={userInventory.item?.name || "Inventory item"}
              className="mx-auto size-44 object-contain relative z-0 transition-transform duration-300 group-hover:scale-105"
            />
          </div>

          <div className="mb-3 w-full rounded-md border border-brand bg-white/35 px-3 py-2 text-center">
            <p className="text-sm font-bold text-content-secondary-hover">
              {userInventory.item?.itemType?.name || "Unknown"}
            </p>
          </div>

          <p className="w-full text-center text-xs text-content-secondary-hover/85 line-clamp-3 min-h-12">
            {userInventory.item?.description || "No description available."}
          </p>
        </div>
      </div>
    </div>
  );
}
