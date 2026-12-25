const API_BASE_URL = 'http://localhost:8080/api';

export interface ChatApiRequest {
  message: string;
  conversationId: string;
}

export interface ChatApiResponse {
  reply: string;
  conversationId: string;
  error?: string;
}

export const chatApi = async (request: ChatApiRequest): Promise<ChatApiResponse> => {
  try {
    const response = await fetch(`${API_BASE_URL}/chat`, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify(request),
    });

    if (!response.ok) {
      throw new Error(`HTTP error! status: ${response.status}`);
    }

    const data: ChatApiResponse = await response.json();

    if (data.error) {
      throw new Error(data.error);
    }

    return data;
  } catch (error) {
    const message = error instanceof Error ? error.message : 'Failed to call API';
    console.error('API error:', message);
    throw error;
  }
};
