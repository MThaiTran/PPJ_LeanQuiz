export const logger = {
  info(message: String) {
    console.log("[INFO] " + message);
  },

  error(error: Error | unknown, message?: String) {
    console.error("[ERROR] " + message, error);
  },
};
