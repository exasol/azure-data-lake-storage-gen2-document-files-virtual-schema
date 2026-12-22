# Virtual Schema for Document Data in Files on Azure Data Lake Storage Gen 2 4.0.1, released 2026-12-22

Code name: Fix Vulnerabilities in Dependencies

## Summary

This release fixes reported vulnerabilities in compile, runtime, and test dependencies.

## Security

* #243: Fixed CVE-2026-147419 (HTTP request smuggling) in `io.netty:netty-codec-http:jar:4.2.19.Final:compile` — CWE-444, 7.5
* #244: Fixed CVE-2026-147420 (HTTP request smuggling) in `io.netty:netty-codec-http:jar:4.2.19.Final:compile` — CWE-444, 7.5
* #245: Fixed CVE-2026-147426 (algorithmic complexity) in `io.netty:netty-codec-http:jar:4.2.19.Final:compile` — CWE-407, 5.3
* #246: Fixed CVE-2026-147427 (resource exhaustion) in `io.netty:netty-codec-http:jar:4.2.19.Final:compile` — CWE-400, 5.3
* #249: Fixed CVE-2026-147403 (memory leak) in `io.netty:netty-codec-http3:jar:4.2.19.Final:compile` — CWE-401, 8.7
* #250: Fixed CVE-2026-147408 (unbounded QPACK table allocation) in `io.netty:netty-codec-http3:jar:4.2.19.Final:compile` — CWE-770, 5.3
* #251: Fixed CVE-2026-147414 (QPACK table CPU exhaustion) in `io.netty:netty-codec-http3:jar:4.2.19.Final:compile` — CWE-400, 5.3
* #252: Fixed CVE-2026-147415 (repeated QPACK decoding) in `io.netty:netty-codec-http3:jar:4.2.19.Final:compile` — CWE-1176, 5.3
* #253: Fixed CVE-2026-147430 (HTTP authority confusion) in `io.netty:netty-codec-http3:jar:4.2.19.Final:compile` — CWE-20, 7.5
* #254: Fixed CVE-2026-150713 (use after free) in `com.github.luben:zstd-jni:jar:1.5.7-15:compile` — CWE-416, 6.7
* #255: Fixed CVE-2026-150714 (time-of-check to time-of-use race) in `com.github.luben:zstd-jni:jar:1.5.7-15:compile` — CWE-367, 9.5
* #256: Fixed CVE-2026-150715 (unreleased resource) in `com.github.luben:zstd-jni:jar:1.5.7-15:compile` — CWE-772, 4.0
* #257: Fixed CVE-2026-150716 (race condition) in `com.github.luben:zstd-jni:jar:1.5.7-15:compile` — CWE-362, 6.7
* #247: Fixed CVE-2026-142546 (rebuffering denial of service) in `com.fasterxml.jackson.core:jackson-databind:jar:2.22.4:compile` — CWE-407, 8.7
* #259: Fixed CVE-2026-142548 (unsafe default typing) in `com.fasterxml.jackson.core:jackson-databind:jar:2.22.4:compile` — CWE-440, 5.6
* #260: Fixed CVE-2026-150521 (unsafe polymorphic deserialization) in `com.fasterxml.jackson.core:jackson-databind:jar:2.22.4:compile` — CWE-502, 6.3
* #236: Fixed CVE-2026-147418 (unbounded SETTINGS queue) in `io.netty:netty-codec-http2:jar:4.2.19.Final:compile` — CWE-400, 5.3
* #237: Fixed CVE-2026-147423 (untrusted HTTP/2 format string) in `io.netty:netty-codec-http2:jar:4.2.19.Final:compile` — CWE-134, 7.5
* #238: Fixed CVE-2026-147431 (HTTP authority confusion) in `io.netty:netty-codec-http2:jar:4.2.19.Final:compile` — CWE-20, 7.5
* #248: Fixed CVE-2026-137408 (large number parsing CPU exhaustion) in `org.eclipse.yasson:yasson:jar:3.0.5:test` — CWE-400, 8.7; fixed upstream in 3.0.7
* #225: Fixed CVE-2026-119078 (misleading key derivation documentation) in `commons-codec:commons-codec:jar:1.19.0:test` — CWE-1068, CWE-684, 6.9; documentation corrected in 1.23.0, but upgrading alone does not fix affected code
* #233: Fixed CVE-2026-147412 (QUIC datagram memory leak) in `io.netty:netty-codec-classes-quic:jar:4.2.19.Final:compile` — CWE-401, 5.3
* #234: Fixed CVE-2026-147422 (QUIC SSL task race) in `io.netty:netty-codec-classes-quic:jar:4.2.19.Final:compile` — CWE-362, 5.9
* #235: Fixed CVE-2026-147417 (DNS response forgery) in `io.netty:netty-resolver-dns:jar:4.2.19.Final:compile` — CWE-330, 4.3
* #258: Fixed CVE-2026-142547 (JSON property hash collision denial of service) in `com.fasterxml.jackson.core:jackson-core:jar:2.22.4:compile` — CWE-407, 8.7
* #227: Fixed CVE-2026-147406 (kqueue socket descriptor leak) in `io.netty:netty-transport-classes-kqueue:jar:4.2.19.Final:runtime` — CWE-775, 7.5
* #228: Fixed CVE-2026-147410 (kqueue connection reset resource leak) in `io.netty:netty-transport-classes-kqueue:jar:4.2.19.Final:runtime` — CWE-775, 7.5
* #239: Fixed CVE-2026-147409 (race condition) in `io.netty:netty-buffer:jar:4.2.19.Final:compile` — CWE-362, 7.0
* #240: Fixed CVE-2026-147413 (out-of-bounds read) in `io.netty:netty-buffer:jar:4.2.19.Final:compile` — CWE-125, 5.9
* #241: Fixed CVE-2026-147416 (out-of-bounds read) in `io.netty:netty-buffer:jar:4.2.19.Final:compile` — CWE-125, 5.9
* #242: Fixed CVE-2026-147424 (out-of-bounds write) in `io.netty:netty-buffer:jar:4.2.19.Final:compile` — CWE-787, 7.5
* #229: Fixed CVE-2026-147404 (inefficient regular expression processing) in `io.netty:netty-handler:jar:4.2.19.Final:compile` — CWE-1333, 2.3
* #230: Fixed CVE-2026-147405 (resource exhaustion) in `io.netty:netty-handler:jar:4.2.19.Final:compile` — CWE-400, 5.3
* #231: Fixed CVE-2026-147407 (improper certificate validation) in `io.netty:netty-handler:jar:4.2.19.Final:compile` — CWE-295, 7.4
* #232: Fixed CVE-2026-147429 (improper authentication) in `io.netty:netty-handler:jar:4.2.19.Final:compile` — CWE-287, 9.1

## Dependency Updates

### Compile Dependency Updates

* Updated `com.azure:azure-core:1.60.0` to `1.62.0`
* Updated `com.azure:azure-identity:1.18.7` to `1.19.1`
* Updated `com.azure:azure-storage-file-datalake:12.29.0` to `12.30.3`
* Updated `com.exasol:virtual-schema-common-document-files:10.0.1` to `10.0.2`

### Test Dependency Updates

* Updated `com.exasol:hamcrest-resultset-matcher:1.7.4` to `1.7.6`
* Updated `com.exasol:test-db-builder-java:4.0.3` to `5.0.0`
* Updated `com.exasol:udf-debugging-java:0.6.22` to `1.0.0`
* Updated `com.exasol:virtual-schema-common-document-files:10.0.1` to `10.0.2`
* Updated `org.jacoco:org.jacoco.agent:0.8.15` to `0.8.16`
* Updated `org.mockito:mockito-junit-jupiter:5.24.0` to `5.25.0`

### Plugin Dependency Updates

* Added `com.diffplug.spotless:spotless-maven-plugin:3.12.0`
* Updated `com.exasol:error-code-crawler-maven-plugin:2.1.2` to `2.1.3`
* Updated `com.exasol:project-keeper-maven-plugin:5.8.1` to `5.9.0`
* Updated `io.github.git-commit-id:git-commit-id-maven-plugin:10.0.1` to `10.0.2`
* Updated `org.apache.maven.plugins:maven-enforcer-plugin:3.6.3` to `3.7.0`
* Updated `org.apache.maven.plugins:maven-failsafe-plugin:3.6.0` to `3.6.1`
* Updated `org.apache.maven.plugins:maven-surefire-plugin:3.6.0` to `3.6.1`
* Updated `org.codehaus.mojo:flatten-maven-plugin:1.8.0` to `1.10.1`
* Updated `org.codehaus.mojo:versions-maven-plugin:2.23.0` to `2.26.0`
* Updated `org.jacoco:jacoco-maven-plugin:0.8.15` to `0.8.16`
* Updated `org.sonarsource.scanner.maven:sonar-maven-plugin:5.8.0.7211` to `5.9.0.7382`
