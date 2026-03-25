import { useState } from "react";
import ChestShopPage from "./ChestShopPage";
import GemShopPage from "./GemShopPage";

type ShopTab = "Gems" | "Chests";

const activeTabStyles = "bg-brand text-white hover:bg-brand-hover";
const inactiveTabStyles = "hover:bg-brand-hover hover:text-white transition";
const tabs = {
  gems: "Gems" as ShopTab,
  chests: "Chests" as ShopTab,
};

export default function ShopPage() {
  const [activeTab, setActiveTab] = useState<ShopTab>("Gems");

  return (
    <div className="p-4">
      <nav className="mb-6">
        <ul className="flex items-center gap-3">
          {Object.values(tabs).map((tab) => (
            <li key={tab}>
              <button
                type="button"
                onClick={() => setActiveTab(tab)}
                className={`rounded-lg px-4 py-2 font-semibold transition-colors ${
                  activeTab === tab ? activeTabStyles : inactiveTabStyles
                }`}
              >
                {tab}
              </button>
            </li>
          ))}
        </ul>
      </nav>

      {activeTab === tabs.gems ? <GemShopPage /> : <ChestShopPage />}
    </div>
  );
}
