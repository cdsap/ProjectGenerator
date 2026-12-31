FROM node:26-bookworm-slim

RUN apt-get update && apt-get install -y --no-install-recommends \
    openjdk-17-jre-headless ca-certificates curl zip \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /usr/src/app
COPY package*.json ./
RUN npm install --omit=dev
COPY . .

# A locally staged fat binary lets the backend track the CLI before the next release.
ARG GENERATOR_VERSION=v0.7.4
RUN if [ -f projectGenerator ]; then \
      mv projectGenerator /usr/local/bin/projectGenerator; \
    else \
      curl -fsSL "https://github.com/cdsap/ProjectGenerator/releases/download/${GENERATOR_VERSION}/projectGenerator" \
        -o /usr/local/bin/projectGenerator; \
    fi && chmod 0755 /usr/local/bin/projectGenerator && projectGenerator --help >/dev/null

ENV PORT=8080
EXPOSE 8080
CMD ["node", "server.cjs"]
