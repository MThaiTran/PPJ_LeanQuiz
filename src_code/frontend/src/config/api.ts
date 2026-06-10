export const apiConfig = {
  baseUrl: import.meta.env.VITE_API_URL || "http://localhost:8080/api",

  useMock: import.meta.env.VITE_USE_MOCK_SERVICE === "true",

  defaultHeaders: {
    "Content-Type": "application/json",
  },

  timeout: parseInt(import.meta.env.VITE_TIMEOUT_TIMER) || 30000,

  retry: {
    maxAttempts: parseInt(import.meta.env.VITE_RETRY_ATTEMPTS) || 3,
    delayMs: parseInt(import.meta.env.VITE_RETRY_DELAY) || 1000,
  },
};
