/** @type {import('tailwindcss').Config} */
module.exports = {
  // Use class strategy for dark mode so toggling `document.documentElement.classList`
  // (e.g. `html.classList.add('dark')`) works as expected.
  darkMode: 'class',
  content: [
    "./src/main/resources/templates/**/*.{html,js}",
    "./src/main/resources/static/**/*.{html,js,css}"
  ],
  theme: {
    extend: {},
  },
  plugins: [],
}


