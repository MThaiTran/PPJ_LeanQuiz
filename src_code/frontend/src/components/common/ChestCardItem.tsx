import chestImage from "../../assets/images/common_no_glow.png";
import gemImage from "../../assets/images/gem_no_glow.png";
import type { ChestResponse } from "../../types/economy.types";

interface ChestCardItemProps {
  chestResponse: ChestResponse;
  onBuyChest: (chestId: string) => void;
  onViewDetails?: (chest: ChestResponse) => void;
}

export default function ChestCardItem({
  chestResponse,
  onBuyChest,
  onViewDetails,
}: ChestCardItemProps) {
  if (!chestResponse) {
    return (
      <div className="rounded-xl bg-brand hover:bg-brand-hover transition-colors p-4 flex flex-col items-center w-64 shadow-lg shadow-brand/20">
        <p>Chest not available</p>
      </div>
    );
  }

  return (
    <div
      className="rounded-xl bg-brand hover:bg-brand-hover transition-colors p-4 flex flex-col items-center w-64 shadow-lg shadow-brand/20 cursor-pointer"
      onClick={() => onViewDetails?.(chestResponse)}
      role="button"
      tabIndex={0}
      onKeyDown={(event) => {
        if (event.key === "Enter" || event.key === " ") {
          event.preventDefault();
          onViewDetails?.(chestResponse);
        }
      }}
    >
      <div className="relative w-full flex justify-center mt-4">
        <div className="absolute -top-4 left-1/2 -translate-x-1/2 flex items-center gap-1 z-10 drop-shadow-md">
          <img src={gemImage} alt="Gem" className="size-8" />
          <h3 className="text-2xl font-black text-white drop-shadow-md tracking-wide">
            {chestResponse.price !== undefined && chestResponse.price > 0
              ? chestResponse.price
              : "Free"}
          </h3>
        </div>

        <img
          src={chestImage}
          alt="chest"
          className="size-48 object-contain relative z-0 hover:scale-105 transition-transform cursor-pointer"
        />
      </div>

      <div className="w-full flex flex-col items-center mt-2">
        <h3 className="text-xl font-bold text-white text-center mb-4">
          {chestResponse.name ? chestResponse.name : "Unnamed Chest"}
        </h3>

        <button
          type="button"
          className="w-full bg-white hover:bg-surface-card hover:text-white text-brand font-bold py-2.5 px-4 rounded-lg transition-all shadow-md active:scale-95"
          onClick={(event) => {
            event.stopPropagation();
            onBuyChest(
              (chestResponse.id ?? chestResponse.id) ? chestResponse.id : "",
            );
          }}
        >
          Buy Chest
        </button>
      </div>
    </div>
  );
}
