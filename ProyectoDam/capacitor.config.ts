import type { CapacitorConfig } from '@capacitor/cli';

const config: CapacitorConfig = {
  appId: 'io.ionic.starter',
  appName: 'Proyecto Dam Portatil',
  webDir: 'www',
  server: {
  url: 'http://192.168.1.133:8100', // tu IP externa
  cleartext: true
},
plugins: { //Se supone que esto es para quitar la barra lateral de zoom pero no funciona
    Keyboard: {
      resize: 'none'
    }
  }
};

export default config;
