mkdir -p dist
javac -d dist -cp lib/Pokemon.jar $(find src -name '*.java')

jar cfm output.jar MANIFEST.MF -C dist . -C . lib
