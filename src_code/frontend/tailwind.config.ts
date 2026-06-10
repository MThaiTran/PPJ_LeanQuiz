/** @type {import('tailwindcss').Config} */
export default {
  content: ["./index.html", "./src/**/*.{js,ts,jsx,tsx}"],
  theme: {
    extend: {
      colors: {
        // 1. The 60% - Backgrounds & Containers
        surface: {
          DEFAULT: "#0F172A", // Deep modern slate (Main background)
          card: "#1E293B", // Lighter slate (Navbars, item cards, modals)
        },

        // 2. The 10% & 30% - Your Brand Oranges
        // 2. The 10% & 30% - Your Brand Oranges
        brand: {
          DEFAULT: "#FF9500", // Creates 'bg-brand', 'border-brand'
          hover: "#E68600", // Creates 'bg-brand-hover', 'text-brand-hover'
          light: "#FFD599", // Creates 'bg-brand-light'
        },

        // 3. The Text Hierarchy (Off-whites and cool greys)
        content: {
          primary: "#F1F5F9", // High contrast (Headings, titles, important numbers)
          secondary: "#94A3B8", // Medium contrast (Paragraphs, descriptions, subtitles)
          muted: "#64748B", // Low contrast (Placeholders, disabled text, footers)
        },

        // 4. Semantic Game Colors (For feedback and economy tiers)
        game: {
          success: "#22C55E", // Correct answers, successful purchases
          error: "#EF4444", // Wrong answers, insufficient coins
          warning: "#F97316", // Match starting soon, connection issues
          legendary: "#FACC15", // Gold glow for top-tier chest items
        },
      },
      // Optional: A custom box shadow for your Legendary items!
      boxShadow: {
        legendary: "0 0 15px rgba(250, 204, 21, 0.5)",
      },
      fontSize: {
        nav: ["15px", { lineHeight: "1.25rem" }],
      },
    },
  },
  plugins: [],
};
