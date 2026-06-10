import { apiConfig } from "../config/api";
import { logger } from "./logger";

export async function apiHelper<T>(
  mockApiCall: Function,
  apiCall: Function,
): Promise<T> {
  if (apiConfig.useMock) return mockApiCall();

  try {
    return await apiCall();
  } catch (error) {
    logger.error(error);
    return mockApiCall();
  }
}

export async function mockApiHelper<T>(mockData: T): Promise<T> {
  const mockLatency = 100;

  await new Promise((resolve) => setTimeout(resolve, mockLatency));
  return mockData;
}
