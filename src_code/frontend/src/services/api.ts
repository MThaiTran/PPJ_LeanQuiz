import { apiConfig } from "../config/api";

export interface RequestOptions {
  method?: "GET" | "POST" | "PUT" | "PATCH" | "DELETE";
  headers?: Record<string, string>;
  body?: unknown;
  timeout?: number;
}

export interface ApiResponse<T = unknown> {
  status?: number;
  data?: T;
  errors?: string[];
}

export const apiClient = {
  async request<T = unknown>(
    endpoint: string,
    options: RequestOptions = {},
  ): Promise<T> {
    const url = `${apiConfig.baseUrl}${endpoint}`;
    const method = options.method || "GET";
    const headers = {
      ...apiConfig.defaultHeaders,
      ...options.headers,
    };

    const requestOptions: RequestInit = {
      method,
      headers,
      signal: AbortSignal.timeout(options.timeout || apiConfig.timeout),
    };

    if (options.body) {
      requestOptions.body = JSON.stringify(options.body);
    }

    let lastError: Error | null = null;

    // Retry logic
    for (let attempt = 1; attempt <= apiConfig.retry.maxAttempts; attempt++) {
      try {
        console.log(`API Request [Attempt ${attempt}]: ${method} ${url}`);
        const response = await fetch(url, requestOptions);

        if (!response.ok) {
          throw new Error(`HTTP ${response.status}: ${response.statusText}`);
        }

        const data = await response.json();
        // Handle both raw data and ApiResponse wrapper
        return (data.data || data) as T;
      } catch (error) {
        lastError = error instanceof Error ? error : new Error(String(error));
        console.error(
          `API Request [Attempt ${attempt}]: ${method} ${url} failed:`,
          lastError,
        );

        // Don't retry on client errors (4xx)
        if (
          error instanceof TypeError ||
          (error instanceof Error && error.message.includes("HTTP 4"))
        ) {
          throw lastError;
        }

        // Retry on server errors or network issues
        if (attempt < apiConfig.retry.maxAttempts) {
          await new Promise((resolve) =>
            setTimeout(resolve, apiConfig.retry.delayMs),
          );
        }
      }
    }

    throw lastError || new Error("Request failed");
  },

  async get<T = unknown>(
    endpoint: string,
    options?: Omit<RequestOptions, "method" | "body">,
  ): Promise<T> {
    return this.request<T>(endpoint, { ...options, method: "GET" });
  },

  async post<T = unknown>(
    endpoint: string,
    body?: unknown,
    options?: Omit<RequestOptions, "method" | "body">,
  ): Promise<T> {
    return this.request<T>(endpoint, {
      ...options,
      method: "POST",
      body,
    });
  },

  async put<T = unknown>(
    endpoint: string,
    body?: unknown,
    options?: Omit<RequestOptions, "method" | "body">,
  ): Promise<T> {
    return this.request<T>(endpoint, {
      ...options,
      method: "PUT",
      body,
    });
  },

  async patch<T = unknown>(
    endpoint: string,
    body?: unknown,
    options?: Omit<RequestOptions, "method" | "body">,
  ): Promise<T> {
    return this.request<T>(endpoint, {
      ...options,
      method: "PATCH",
      body,
    });
  },

  async delete<T = unknown>(
    endpoint: string,
    options?: Omit<RequestOptions, "method" | "body">,
  ): Promise<T> {
    return this.request<T>(endpoint, { ...options, method: "DELETE" });
  },
};
