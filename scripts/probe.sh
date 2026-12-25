#!/bin/bash
# PORT-26.4 helper: prints signatures of the classes in probe.txt from the cached Minecraft jar.
# "class%regex" prints matching members only, "~regex" lists class names that match.
JARS=$(find ~/.gradle/caches/fabric-loom .gradle -name '*.jar' 2>/dev/null | grep -i minecraft | grep -v sources)
CP=$(echo "$JARS" | tr '\n' ':')
for j in $JARS; do unzip -Z1 "$j" 2>/dev/null; done | grep '\.class$' | sed 's/\.class$//; s#/#.#g' | sort -u > /tmp/classes.txt
while read -r c; do
  [ -z "$c" ] && continue
  echo "@@ $c"
  case "$c" in
    *!*) javap -p -c -cp "$CP" "${c%%!*}" 2>&1 | awk -v m="${c#*!}" '$0 ~ " "m"[(]" && !/^    /{f=1} f{print} /^$/{f=0}' ;;
    *%*) javap -p -cp "$CP" "${c%%%*}" 2>&1 | grep -E "${c#*%}" | grep -v 'lambda\$' | sed 's/net\.minecraft\./nm./g; s/java\.lang\.//g; s/java\.util\.//g' ;;
    ~*) grep -E "${c#\~}" /tmp/classes.txt ;;
    *) javap -p -cp "$CP" "$c" 2>&1 | grep -vE 'Compiled|lambda\$' | sed 's/net\.minecraft\./nm./g; s/java\.lang\.//g; s/java\.util\.//g' ;;
  esac
done < scripts/probe.txt

python3 scripts/check_mixins.py "$CP" $(find Xplat/src/main Fabric/src/main -type d -name mixin)
