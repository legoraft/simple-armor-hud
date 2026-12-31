default:
    @just --list

reset:
    ./gradlew "Reset active project"

fmt:
    find src -type f -name "*.java" -print0 | \
        xargs -0 google-java-format \
            -a -i \
            --skip-sorting-imports \
            --skip-reflowing-long-strings \
            --max-line-length 120

fmt-check:
    find src -type f -name "*.java" -print0 | \
        xargs -0 google-java-format \
            -a -n \
            --skip-sorting-imports \
            --skip-reflowing-long-strings \
            --max-line-length 120 \
            --set-exit-if-changed
