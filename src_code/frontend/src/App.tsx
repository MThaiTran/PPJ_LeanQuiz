import Header from "./components/layout/Header.tsx";
import Footer from "./components/layout/Footer.tsx";
import { Navigate, Route, Routes } from "react-router-dom";
import ShopPage from "./pages/shop/ShopPage";
import InventoryPage from "./pages/shop/InventoryPage.tsx";
import { APP_ROUTES } from "./config/routes";

function App() {
  return (
    <div>
      <Header />

      <Routes>
        <Route path="/" element={<Navigate to={APP_ROUTES.SHOP} replace />} />
        <Route path={APP_ROUTES.SHOP} element={<ShopPage />} />
        <Route path={APP_ROUTES.INVENTORY} element={<InventoryPage />} />
        <Route path="*" element={<Navigate to={APP_ROUTES.SHOP} replace />} />
      </Routes>

      <Footer />
    </div>
  );
}

export default App;
