module.exports = {
  presets: ['module:metro-react-native-babel-preset'],
  plugins: [
    [
      'module-resolver',
      {
        root: ['./src'],
        alias: {
          '@ozellikler': './src/ozellikler',
          '@ortak': './src/ortak',
          '@navigasyon': './src/navigasyon',
          '@store': './src/store',
          '@servisler': './src/servisler'
        }
      }
    ],
    'react-native-reanimated/plugin'
  ]
};
