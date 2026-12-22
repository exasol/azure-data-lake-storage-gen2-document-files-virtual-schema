# Developers Guide

This guide contains information for developers.

## Credentials

The integration tests use an existing Azure Data Lake Storage Gen2 account. To obtain its credentials and run the tests locally:

1. In the [Azure portal](https://portal.azure.com/), open **Storage accounts** and select the test storage account.
2. Copy the storage account name and save it in `accountname.txt` in the project root.
3. In the account's menu, select **Security + networking** > **Access keys**, then select **Show keys**.
4. Copy the **Key** value for `key1` or `key2` and save it in `accountkey.txt` in the project root. Use the key itself, not the connection string.

## Running Regression Test

This project contains some regression tests to monitor the performance cross releases. To run them locally use:

```shell
mvn verify -PregressionTests
```

However, a local run won't give you reliable numbers, since it's dependent on your local hardware configuration.

## Getting Debug Output

You can control the log output produced by the Virtual Schema with the following system properties:

| System property                          | Meaning                                  | Default value |
|------------------------------------------|------------------------------------------|---------------|
| `com.exasol.virtualschema.debug.address` | Sets host and port of the log receiver   | `null`        |
| `com.exasol.virtualschema.debug.level`   | Sets the log level                       | `ALL`         |

See also: [Remote Logging](https://docs.exasol.com/db/latest/database_concepts/virtual_schema/logging.htm)

## Debugging & Profiling

You can use a remote debugger and profiler for this project's integration tests. To do so, use the system properties from [UDF debugging Java](https://github.com/exasol/udf-debugging-java/).

When you enable debugging or profiling, this project's test will set the UDF concurrency to 1. Debugging concurrent UDFs is currently not possible due to reverse connection.
