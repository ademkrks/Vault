import React from 'react';
import {
  NavigationContainer,
  DefaultTheme,
  DarkTheme,
} from '@react-navigation/native';
import { Provider } from 'react-redux';
import { StatusBar, useColorScheme } from 'react-native';
import { store } from './store/magaza';
import { KokStack } from './navigasyon/KokStack';

const karanlikTema = {
  ...DarkTheme,
  colors: {
    ...DarkTheme.colors,
    primary: '#8e7dff',
    background: '#0f111a',
    card: '#161927',
    text: '#f5f5f7',
    border: '#1f2233',
    notification: '#ffb84d',
  },
};

const aydinlikTema = {
  ...DefaultTheme,
  colors: {
    ...DefaultTheme.colors,
    primary: '#8e7dff',
    background: '#f3f4fb',
    card: '#ffffff',
    text: '#0f111a',
    border: '#e1e3eb',
    notification: '#ffb84d',
  },
};

const App = () => {
  const renk = useColorScheme();
  return (
    <Provider store={store}>
      <NavigationContainer
        theme={renk === 'dark' ? karanlikTema : aydinlikTema}
      >
        <StatusBar
          barStyle={renk === 'dark' ? 'light-content' : 'dark-content'}
        />
        <KokStack />
      </NavigationContainer>
    </Provider>
  );
};

export default App;
