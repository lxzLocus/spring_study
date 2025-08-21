FROM openjdk:21-slim

# Spring開発に必要なパッケージをインストール
RUN apt-get update && apt-get install -y \
    git \
    sudo \
    curl \
    wget \
    vim \
    maven \
    unzip \
    zip \
    && apt-get clean \
    && rm -rf /var/lib/apt/lists/*

# Gradleをインストール
RUN curl -s "https://get.sdkman.io" | bash \
    && bash -c "source ~/.sdkman/bin/sdkman-init.sh && sdk install gradle" \
    && bash -c "source ~/.sdkman/bin/sdkman-init.sh && sdk current gradle"

# 作業ディレクトリを設定
WORKDIR /app

# パスにGradleを追加
ENV PATH="/root/.sdkman/candidates/gradle/current/bin:${PATH}"

# ビルドツールの設定を確認（デバッグ用）
RUN bash -c "source ~/.sdkman/bin/sdkman-init.sh && mvn --version && gradle --version"

