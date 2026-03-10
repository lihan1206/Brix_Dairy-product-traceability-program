# 构建阶段
FROM node:20-alpine AS builder
WORKDIR /app

# 配置npm淘宝镜像
RUN npm config set registry https://registry.npmmirror.com

# 拷贝package文件
COPY package*.json ./

# 安装依赖
RUN npm install

# 拷贝源码并构建
COPY . .
RUN npm run build

# 生产阶段
FROM nginx:alpine
COPY --from=builder /app/dist /usr/share/nginx/html

# 配置nginx - 使用resolver来支持动态DNS解析
RUN echo 'server { \
    listen 80; \
    server_name localhost; \
    resolver 127.0.0.11 valid=30s; \
    location / { \
    root /usr/share/nginx/html; \
    index index.html; \
    try_files $uri $uri/ /index.html; \
    } \
    location /api/ { \
    set $backend backend:8080; \
    proxy_pass http://$backend; \
    proxy_set_header Host $host; \
    proxy_set_header X-Real-IP $remote_addr; \
    } \
    }' > /etc/nginx/conf.d/default.conf

EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]
