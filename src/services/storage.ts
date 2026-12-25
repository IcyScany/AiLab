import AsyncStorage from '@react-native-async-storage/async-storage';

export interface Message {
  id: string;
  text: string;
  isUser: boolean;
}

export interface Conversation {
  id: string;
  title: string;
  createdAt: number;
}

const CONVERSATIONS_KEY = 'conversations';

export const getConversations = async (): Promise<Conversation[]> => {
  try {
    const data = await AsyncStorage.getItem(CONVERSATIONS_KEY);
    return data ? JSON.parse(data) : [];
  } catch (error) {
    console.error('Failed to get conversations:', error);
    return [];
  }
};

export const saveConversation = async (conversation: Conversation): Promise<void> => {
  try {
    const conversations = await getConversations();
    const updated = [conversation, ...conversations.filter((c) => c.id !== conversation.id)];
    await AsyncStorage.setItem(CONVERSATIONS_KEY, JSON.stringify(updated));
  } catch (error) {
    console.error('Failed to save conversation:', error);
  }
};

export const deleteConversation = async (id: string): Promise<void> => {
  try {
    const conversations = await getConversations();
    const updated = conversations.filter((c) => c.id !== id);
    await AsyncStorage.setItem(CONVERSATIONS_KEY, JSON.stringify(updated));
    await AsyncStorage.removeItem(`messages_${id}`);
  } catch (error) {
    console.error('Failed to delete conversation:', error);
  }
};

export const getMessages = async (conversationId: string): Promise<Message[]> => {
  try {
    const data = await AsyncStorage.getItem(`messages_${conversationId}`);
    return data ? JSON.parse(data) : [];
  } catch (error) {
    console.error('Failed to get messages:', error);
    return [];
  }
};

export const saveMessages = async (conversationId: string, messages: Message[]): Promise<void> => {
  try {
    await AsyncStorage.setItem(`messages_${conversationId}`, JSON.stringify(messages));
  } catch (error) {
    console.error('Failed to save messages:', error);
  }
};
