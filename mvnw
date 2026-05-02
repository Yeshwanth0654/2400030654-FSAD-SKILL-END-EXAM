#!/usr/bin/env sh
# ----------------------------------------------------------------------------
# Maven wrapper script
# ----------------------------------------------------------------------------
MAVEN_PROJECTBASEDir="$(cd "$(dirname "$0")" && pwd)"
exec "$MAVEN_PROJECTBASEDir/.mvn/wrapper/maven-wrapper.sh" "$@"
