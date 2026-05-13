import type {
  ChestItemResponse,
  ChestResponse,
} from "../../types/economy.types";

interface ChestCardItemDetailPreviewProps {
  selectedChest: ChestResponse | null;
  chestItems: ChestItemResponse[];
  onClose: () => void;
}

export default function ChestCardItemDetailPreview({
  selectedChest,
  chestItems,
  onClose,
}: ChestCardItemDetailPreviewProps) {
  const getDropRateText = (dropRate: number): string => {
    const normalizedRate = dropRate > 1 ? dropRate : dropRate * 100;
    return `${Math.round(normalizedRate)}%`;
  };

  if (!selectedChest) {
    return null;
  }

  return (
    <div
      className="fixed inset-0 z-50 flex items-center justify-center bg-black/60 px-4"
      onClick={onClose}
      role="presentation"
    >
      <div
        className="w-full max-w-2xl rounded-2xl border border-brand/40 bg-surface-card p-6 shadow-2xl"
        onClick={(event) => event.stopPropagation()}
        role="dialog"
        aria-modal="true"
        aria-label="Chest details"
      >
        <div className="mb-4 flex items-start justify-between gap-4">
          <div>
            <h3 className="text-2xl font-extrabold text-white">
              {selectedChest.name?.trim() || "Unnamed Chest"}
            </h3>
            <p className="mt-2 text-sm text-slate-300">
              {selectedChest.description?.trim() ||
                "No description available for this chest."}
            </p>
          </div>

          <button
            type="button"
            className="rounded-lg border border-white/20 px-3 py-2 text-sm font-semibold text-white transition-colors hover:bg-white/10"
            onClick={onClose}
          >
            Close
          </button>
        </div>

        <div className="mb-4 flex items-center justify-between rounded-xl bg-black/20 px-4 py-3">
          <span className="text-sm text-slate-300">Price</span>
          <span className="text-xl font-black text-white">
            {selectedChest.price && selectedChest.price > 0
              ? `${selectedChest.price} gems`
              : "Free"}
          </span>
        </div>

        <h4 className="text-lg font-bold text-white">Possible rewards</h4>
        <p className="mb-3 mt-1 text-sm text-slate-300">
          These are preview drop rates and may vary by event modifiers.
        </p>

        <div className="overflow-hidden rounded-xl border border-white/10">
          <table className="w-full text-left">
            <thead className="bg-black/25">
              <tr>
                <th className="px-4 py-3 text-xs font-semibold uppercase tracking-wider text-slate-300">
                  Item
                </th>
                <th className="px-4 py-3 text-xs font-semibold uppercase tracking-wider text-slate-300">
                  Tier
                </th>
                <th className="px-4 py-3 text-xs font-semibold uppercase tracking-wider text-slate-300">
                  Drop rate
                </th>
              </tr>
            </thead>
            <tbody className="bg-black/15">
              {chestItems.map((chestItem) => (
                <tr
                  key={
                    chestItem.item?.id ??
                    `${chestItem.item?.name}-${chestItem.dropRate}`
                  }
                >
                  <td className="border-t border-white/10 px-4 py-3 text-sm text-white">
                    {chestItem.item?.name || "Unknown Item"}
                  </td>
                  <td className="border-t border-white/10 px-4 py-3 text-sm text-slate-200">
                    {chestItem.item?.tier ?? "N/A"}
                  </td>
                  <td className="border-t border-white/10 px-4 py-3 text-sm font-semibold text-emerald-300">
                    {getDropRateText(chestItem.dropRate)}
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
}
