#!/bin/sh
MAVEN_VERSION="3.9.6"
WRAPPER_DIR="${HOME}/.m2/wrapper/apache-maven-${MAVEN_VERSION}"
if [ ! -f "${WRAPPER_DIR}/bin/mvn" ]; then
  echo "Downloading Apache Maven ${MAVEN_VERSION}..."
  mkdir -p "${WRAPPER_DIR}"
  curl -sL "https://downloads.apache.org/maven/maven-3/${MAVEN_VERSION}/binaries/apache-maven-${MAVEN_VERSION}-bin.tar.gz" | tar -xz -C "${WRAPPER_DIR}" --strip-components=1
fi
exec "${WRAPPER_DIR}/bin/mvn" "$@"
