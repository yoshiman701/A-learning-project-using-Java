import { defineConfig } from 'vitest/config'
import vue from '@vitejs/plugin-vue'
import vuetify from 'vite-plugin-vuetify'

export default defineConfig({
  plugins: [vue(), vuetify()],
  test: {
    globals: true,
    environment: 'jsdom',
    // CSSや画像のインポートを無視
    css: false,
    setupFiles: ["./vitest-setup.ts"], 
    server: { // 追加
				deps: {
					inline: ["vuetify"],
				},
			},
  },
  // もしくは
  // assetsInclude: ['**/*.css']
})
