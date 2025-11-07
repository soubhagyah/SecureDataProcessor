#!/bin/sh
# Maven wrapper script

MAVEN_VERSION="3.9.5"
MAVEN_HOME="${HOME}/.m2/apache-maven-${MAVEN_VERSION}"
MAVEN_BIN="${MAVEN_HOME}/bin/mvn"

if [ ! -f "$MAVEN_BIN" ]; then
    echo "Downloading Maven ${MAVEN_VERSION}..."
    mkdir -p "${HOME}/.m2"
    cd "${HOME}/.m2"
    
    if [ ! -f "apache-maven-${MAVEN_VERSION}-bin.tar.gz" ]; then
        curl -O "https://archive.apache.org/dist/maven/maven-3/${MAVEN_VERSION}/binaries/apache-maven-${MAVEN_VERSION}-bin.tar.gz"
    fi
    
    if [ ! -d "apache-maven-${MAVEN_VERSION}" ]; then
        tar -xzf "apache-maven-${MAVEN_VERSION}-bin.tar.gz"
    fi
fi

export MAVEN_HOME="$MAVEN_HOME"
export PATH="${MAVEN_HOME}/bin:$PATH"

"$MAVEN_BIN" "$@"