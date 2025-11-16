#!/usr/bin/env bash

# ===========================================
#  Simple build script for educational use
#  NOT for production environments.
# ===========================================

# ---- CONFIGURATION ----

SRC_MAIN="src/main/java"
SRC_TEST="src/test/java"
RESOURCES="src/main/resources"

TARGET="target"
CLASSES_DIR="${TARGET}/classes"
TEST_CLASSES_DIR="${TARGET}/test"
JAR_FILE="${TARGET}/paginator.jar"
MANIFEST="${RESOURCES}/MANIFEST.MF"

LIB_DIR="lib"

JUNIT_API_VERSION=5.11.4
JUNIT_ENGINE_VERSION=5.11.4
JUNIT_PLATFORM_VERSION=1.11.4

MAIN_CLASS="com.github.vmssilva.paginator.App"
BASE_PACKAGE="com.github.vmssilva.paginator"

# Test dependencies map
declare -A TEST_DEPS=(
  [API]="${LIB_DIR}/junit-jupiter-api-${JUNIT_API_VERSION}.jar"
  [ENGINE]="${LIB_DIR}/junit-jupiter-engine-${JUNIT_ENGINE_VERSION}.jar"
  [PLATFORM]="${LIB_DIR}/junit-platform-console-standalone-${JUNIT_PLATFORM_VERSION}.jar"
)

TEST_CLASSPATH=$(tr ' ' ':' <<<"${TEST_CLASSES_DIR}:${CLASSES_DIR}:${TEST_DEPS[@]}")
MAIN_CLASSPATH="${CLASSES_DIR}"

# ---- FUNCTIONS ----

clean() {
  echo "Cleaning target directory..."
  rm -rf "${TARGET}"
  echo "Done."
}

compile() {
  echo "Compiling main sources..."
  mkdir -p "${CLASSES_DIR}"
  javac -d "${CLASSES_DIR}" $(find "${SRC_MAIN}" -name '*.java')

  echo "Copying resources..."
  cp -v "${RESOURCES}"/* "${CLASSES_DIR}" 2>/dev/null || true
}

compile_test() {
  echo "Compiling test sources..."
  mkdir -p "${TEST_CLASSES_DIR}"
  javac -d "${TEST_CLASSES_DIR}" -cp "${TEST_CLASSPATH}" \
       $(find "${SRC_MAIN}" "${SRC_TEST}" -name '*.java')

  echo "Copying resources..."
  cp -v "${RESOURCES}"/* "${TEST_CLASSES_DIR}" 2>/dev/null || true
}

run() {
  echo "Running application..."
  java -cp "${MAIN_CLASSPATH}" "${MAIN_CLASS}"
}

run_test() {
  echo "Running tests..."
  java -jar "${TEST_DEPS[PLATFORM]}" -cp "${TEST_CLASSPATH}" \
       --select-package "${BASE_PACKAGE}"
}

build() {
  echo "Building project..."
  compile
  compile_test
  run_test
  echo "Build finished."
}

build_jar() {
  echo "Building JAR at ${JAR_FILE} ..."
  mkdir -p "${TARGET}"
  jar -cvfm "${JAR_FILE}" "${MANIFEST}" -C "${CLASSES_DIR}" .
  echo "JAR created successfully!"
}

help_menu() {
  echo "Usage: ./build.sh [command]"
  echo
  echo "Commands:"
  echo "  --compile        Compile main sources"
  echo "  --compile-test   Compile tests"
  echo "  --test           Compile and run tests"
  echo "  --run            Run the application"
  echo "  --jar            Build jar file"
  echo "  --clean          Remove target directory"
  echo "  --help           Show this help menu"
  echo
}

# ---- EXECUTION ----

case "$1" in
  --compile)        compile ;;
  --compile-test)   compile_test ;;
  --test)           run_test ;;
  --run)            run ;;
  --run-java)       run_java ;;
  --jar)            compile && build_jar ;;
  --clean)          clean ;;
  --all)            build ;;
  --help)           help_menu ;;
  *)
    echo "No valid command supplied. Running build by default."
    build
  ;;
esac
