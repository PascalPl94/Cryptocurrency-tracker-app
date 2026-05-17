# CryptoTracker

Production-oriented Android cryptocurrency tracker built in Java with XML and Material Design 3.

## Features

- Market dashboard for Top 100, Trending, Gainers, and Losers.
- Real-time CoinGecko integration for markets, trending, coin details, search, and historical prices.
- Room-backed offline cache for coins, watchlists, portfolio assets, alerts, and chart history.
- Advanced search with price range filtering, sort controls, and list/grid switching.
- Coin details with collapsing toolbar, 24h stats, supply, ATH/ATL, description, and cached chart.
- Multiple watchlists with drag reorder, swipe-left delete, and swipe-right portfolio add.
- OkHttp response cache, request throttling, retry with exponential backoff, and detailed error messages.
- Material You dynamic color support and tablet Navigation Rail layout.

## Build

Open the folder in Android Studio, let Gradle sync, then run the `app` configuration.

The project expects:

- JDK 17
- Android Studio with Android SDK 35
- Network access for Gradle dependency resolution and CoinGecko API calls

No API key is required for CoinGecko free tier endpoints. The app throttles requests and continues to serve cached Room data when offline or rate-limited.
