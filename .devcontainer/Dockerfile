FROM mcr.microsoft.com/devcontainers/java:17-bookworm

RUN su vscode -c "bash -lc 'source /usr/local/sdkman/bin/sdkman-init.sh && sdk install sbt 1.10.11'" \
    && ln -s /usr/local/sdkman/candidates/sbt/current/bin/sbt /usr/local/bin/sbt
