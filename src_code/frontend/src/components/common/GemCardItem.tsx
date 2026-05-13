import gemMainImage from "../../assets/images/gem_purple_glow.png";
import gemImage from "../../assets/images/gem_no_glow.png";
import type { PaymentPacketResponse } from "../../types/economy.types";

interface GemCardItemProps {
  paymentPacketResponse: PaymentPacketResponse;
  onBuyPacket: (packetId: string) => void;
}

export default function GemCardItem({
  paymentPacketResponse,
  onBuyPacket,
}: GemCardItemProps) {
  if (!paymentPacketResponse) {
    return (
      <div className="rounded-xl bg-brand hover:bg-brand-hover transition-colors p-4 flex flex-col items-center w-64 shadow-lg shadow-brand/20">
        <p>Chest not available</p>
      </div>
    );
  }

  return (
    <div className=" rounded-xl bg-brand hover:bg-brand-hover transition-colors p-4 flex flex-col items-center w-64 shadow-lg shadow-brand/20">
      <div className="relative w-full flex justify-center mt-4">
        <div className="absolute -top-4 left-1/2 -translate-x-1/2 flex items-center gap-1 z-10 drop-shadow-md">
          <img src={gemImage} alt="Gem" className="size-8" />
          <h3 className="text-2xl font-black text-white drop-shadow-md tracking-wide">
            {paymentPacketResponse.gemGain !== undefined &&
            paymentPacketResponse.gemGain > 0
              ? paymentPacketResponse.gemGain
              : "0"}
          </h3>
        </div>

        <img
          src={gemMainImage}
          alt="chest"
          className="size-48 object-contain relative z-0 hover:scale-105 transition-transform cursor-pointer"
        />
      </div>

      <div className="w-full flex flex-col items-center mt-2">
        <button
          className="w-full bg-white hover:bg-surface-card hover:text-white text-brand font-bold py-2.5 px-4 rounded-lg transition-all shadow-md active:scale-95"
          onClick={() =>
            onBuyPacket(
              (paymentPacketResponse.id ?? paymentPacketResponse.id)
                ? paymentPacketResponse.id
                : "",
            )
          }
        >
          {(paymentPacketResponse.amount ?? paymentPacketResponse.amount)
            ? paymentPacketResponse.amount
            : "0"}
          {} {paymentPacketResponse.currency}
        </button>
      </div>
    </div>
  );
}
