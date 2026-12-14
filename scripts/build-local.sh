#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
rm -rf target
mkdir -p target/classes target/test-classes
printf '[1/4] Compile Java sources (release 17)\n'
javac --release 17 -d target/classes $(find src/main/java -name '*.java' | sort)
printf '[2/4] Compile test sources\n'
javac --release 17 -cp target/classes -d target/test-classes $(find src/test/java -name '*.java' | sort)
printf '[3/4] Run functional test\n'
java -cp target/classes:target/test-classes edu.tasks.TaskServiceTest
printf '[4/4] Package JAR\n'
jar --create --file target/task-manager-1.0.0.jar --main-class edu.tasks.Main -C target/classes .
ls -lh target/task-manager-1.0.0.jar
printf 'BUILD SUCCESS (local JDK pipeline)\n'
