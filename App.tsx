import { useState } from 'react';
import HomeScreen from './src/screens/HomeScreen';
import ChatScreen from './src/screens/ChatScreen';

export default function App() {
  const [currentScreen, setCurrentScreen] = useState<'home' | 'chat'>('home');
  const [selectedConversationId, setSelectedConversationId] = useState('');

  const handleSelectConversation = (id: string) => {
    setSelectedConversationId(id);
    setCurrentScreen('chat');
  };

  const handleBack = () => {
    setCurrentScreen('home');
  };

  if (currentScreen === 'chat') {
    return (
      <ChatScreen
        conversationId={selectedConversationId}
        onBack={handleBack}
      />
    );
  }

  return <HomeScreen onSelectConversation={handleSelectConversation} />;
}
