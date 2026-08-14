FROM mcr.microsoft.com/devcontainers/java:1-21-bookworm

ARG SBT_VERSION=1.10.11

RUN curl -fsSL "https://github.com/sbt/sbt/releases/download/v${SBT_VERSION}/sbt-${SBT_VERSION}.tgz" \
    | tar -xz -C /usr/local \
    && ln -s /usr/local/sbt/bin/sbt /usr/local/bin/sbt
