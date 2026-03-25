import Header from "./components/layout/Header.tsx";
import Footer from "./components/layout/Footer.tsx";
import DashboardPage from "./pages/dashboard/Dashboard";
import ShopPage from "./pages/shop/ShopPage";

function App() {
  return (
    <div>
      <Header />
      <ShopPage />
      {/* <Footer /> */}
    </div>
  );
}

export default App;
