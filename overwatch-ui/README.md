# Overwatch UI

This is a Vue 3 + Vite frontend for the Overwatch Monitoring System.

## Setup

1.  **Install Node.js**: Ensure you have Node.js (v16+) installed.
2.  **Install Dependencies**:
    ```bash
    npm install
    ```

## Development

Run the development server with hot-reload:

```bash
npm run dev
```

The app will be available at `http://localhost:3000`.
It proxies API requests to `http://localhost:8080`.

## Production Build

Build for Nginx:

```bash
npm run build
```

This will generate a `dist` folder.

## Nginx Configuration

Deploy the `dist` folder to your Nginx root (e.g., `/usr/share/nginx/html`).
Add proxy configuration for the backend:

```nginx
server {
    listen 80;
    server_name your-domain.com;

    location / {
        root /usr/share/nginx/html;
        index index.html;
        try_files $uri $uri/ /index.html;
    }

    location /api/ {
        proxy_pass http://localhost:8080/;
        proxy_set_header Host $host;
    }
}
```
