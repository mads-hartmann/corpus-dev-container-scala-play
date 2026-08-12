FROM mcr.microsoft.com/devcontainers/java:1-21-bookworm

ARG SBT_VERSION=1.10.11

USER root
RUN curl --fail --silent --show-error --location \
      "https://github.com/sbt/sbt/releases/download/v${SBT_VERSION}/sbt-${SBT_VERSION}.tgz" \
      --output /tmp/sbt.tgz \
    && tar --extract --gzip --file /tmp/sbt.tgz --directory /opt \
    && ln --symbolic /opt/sbt/bin/sbt /usr/local/bin/sbt \
    && rm /tmp/sbt.tgz

USER vscode
