#!/bin/bash
# check-java-config.sh

echo "🔎 Checking Java & Maven versions..."
java -version
mvn -v

echo
echo "🔎 Checking Maven compiler properties..."
mvn -q -DskipTests -DforceStdout help:evaluate -Dexpression=maven.compiler.source
mvn -q -DskipTests -DforceStdout help:evaluate -Dexpression=maven.compiler.target
mvn -q -DskipTests -DforceStdout help:evaluate -Dexpression=maven.compiler.release

echo
echo "🔎 Searching for Java 8 pins in pom.xml and configs..."
grep -Rni --include=pom.xml "<source>8</source>\|<target>8</target>" . || echo "No <source>/<target> 8 found"
grep -Rni --include=pom.xml "maven-compiler-plugin" . || true
grep -Rni ".mvn/maven.config" . 2>/dev/null || true
grep -Rni "maven.compiler.source=8\|maven.compiler.target=8" .mvn ~/.m2 2>/dev/null || echo "No overrides found"

echo
echo "🔎 Generating effective POM (to see inherited compiler settings)..."
mvn -q help:effective-pom > effective-pom.xml
grep -n "maven-compiler-plugin\|<source>\|<target>\|<release>" effective-pom.xml || echo "No compiler config found in effective POM"

echo
echo "✅ Check finished. Inspect output above."
