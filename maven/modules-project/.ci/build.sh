#!/bin/bash
set -e

./mvnw --show-version --batch-mode clean package 2>&1 | tee build.log

# Note: Remove the --add-modules option once PMD ships real module descriptors
output=$(java --module-path target/classes:target/lib \
    --add-modules ALL-MODULE-PATH,java.sql \
    --module net.sourceforge.pmd.examples.maven.modules/net.sourceforge.pmd.examples.maven.modules.Main \
    src/main/java)
echo -e "\n\n----------\nOutput:"
echo "$output"

if [[ "$output" != "2 classes, on average 1.0 methods per class (max: 1)" ]]; then
  echo -e "\n\n\x1b[31mUnexpected output\e[0m"
  exit 1
fi

echo -e "\n\n\x1b[32mTest successful\e[0m"
