#!/usr/bin/env bash
# Runs once when the codespace is created.
# It installs the Python tools, downloads the Java tools and waits for Juice Shop.
set -e

echo "Installing the Python tools (pytest, requests) ..."
pip install --no-cache-dir -r requirements.txt

echo "Downloading the Java tools (JUnit, Mockito, REST Assured) ..."
cd java
mvn -B -q dependency:go-offline test-compile > /dev/null
cd ..

echo "Waiting for Juice Shop on port 3000 ..."
for i in $(seq 1 60); do
  if curl -s http://localhost:3000/rest/admin/application-version > /dev/null; then
    echo "Juice Shop answers: $(curl -s http://localhost:3000/rest/admin/application-version)"
    break
  fi
  sleep 3
done
rm -rf .pytest_cache __pycache__

echo
echo "Lab 6 is ready. Open README.md and follow the steps."
