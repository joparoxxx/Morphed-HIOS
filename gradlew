#!/bin/sh
# Gradle wrapper startup script. Licensed under Apache-2.0.
APP_HOME=$(cd -P "${0%/*}" >/dev/null 2>&1 && pwd) || exit
if [ -n "$JAVA_HOME" ]; then
  JAVACMD="$JAVA_HOME/bin/java"
else
  JAVACMD=java
fi
if [ ! -x "$JAVACMD" ]; then
  echo "Java executable not found; set JAVA_HOME." >&2
  exit 1
fi
exec "$JAVACMD" -Dorg.gradle.appname=gradlew -jar "$APP_HOME/gradle/wrapper/gradle-wrapper.jar" "$@"
