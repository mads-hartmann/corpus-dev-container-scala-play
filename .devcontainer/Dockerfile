FROM mcr.microsoft.com/devcontainers/java:21-bookworm

# sbt is not available as a devcontainer feature, so install the launcher here.
# The launcher bootstraps the sbt version declared in project/build.properties,
# so this pin only fixes the launcher itself.
ARG SBT_VERSION=1.10.11
RUN curl -fsSL "https://github.com/sbt/sbt/releases/download/v${SBT_VERSION}/sbt-${SBT_VERSION}.tgz" \
    | tar -xz -C /usr/local \
    && ln -s /usr/local/sbt/bin/sbt /usr/local/bin/sbt
