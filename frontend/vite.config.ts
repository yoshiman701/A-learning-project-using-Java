/// <reference types="vitest" />
import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import vuetify from 'vite-plugin-vuetify'
import path from 'path'

// https://vite.dev/config/
export default defineConfig({
  plugins: [vue(), vuetify()],
  server: {
    host: true,
    port: 3000,
    watch: {
      usePolling: true,
      interval: 500,
    }
  },
  test: {
    globals: true,
    environment: "happy-dom",
    css: false,
    server: { // 追加
				deps: {
					inline: ["vuetify"],
				},
			},
  },
  resolve: {
    alias: {
      '@': path.resolve(__dirname, '../src'), // ルートディレクトリを@に設定
    },
  },
  build: { target: "esnext" },
})
