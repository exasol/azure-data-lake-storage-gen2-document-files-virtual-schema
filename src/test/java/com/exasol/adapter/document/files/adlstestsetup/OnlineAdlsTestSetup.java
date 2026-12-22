package com.exasol.adapter.document.files.adlstestsetup;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

import com.azure.storage.common.StorageSharedKeyCredential;
import com.azure.storage.file.datalake.DataLakeServiceClient;
import com.azure.storage.file.datalake.DataLakeServiceClientBuilder;

public class OnlineAdlsTestSetup implements AdlsTestSetup {
    private static final String ACCOUNTKEY_FILE = "accountkey.txt";
    private static final String ACCOUNTNAME_FILE = "accountname.txt";
    private final DataLakeServiceClient dataLakeServiceClient;
    private final String accountKey;
    private final String accountName;

    public OnlineAdlsTestSetup() {
        this(Path.of(ACCOUNTNAME_FILE), Path.of(ACCOUNTKEY_FILE));
    }

    OnlineAdlsTestSetup(final Path accountNameFile, final Path accountKeyFile) {
        try {
            this.accountName = readCredential(accountNameFile);
            this.accountKey = readCredential(accountKeyFile);
            final StorageSharedKeyCredential sharedKeyCredential = new StorageSharedKeyCredential(this.accountName, accountKey);
            final DataLakeServiceClientBuilder builder = new DataLakeServiceClientBuilder();

            builder.credential(sharedKeyCredential);
            final String endPointStr = "https://" + this.accountName + ".dfs.core.windows.net";
            builder.endpoint(endPointStr);
            this.dataLakeServiceClient = builder.buildClient();

        } catch (final IOException exception) {
            throw new UncheckedIOException("Failed to read ADLS credentials from file.", exception);
        }
    }

    private static String readCredential(final Path file) throws IOException {
        if (!Files.exists(file)) {
            throw new IllegalStateException("Azure Data Lake credential file '" + file + "' is missing. "
                    + "Provide the credential in this file");
        }
        final String value = Files.readString(file).replace("\n", "").replace("\r", "");
        if (value.isBlank()) {
            throw new IllegalStateException("Azure Data Lake credential file '" + file + "' is empty. "
                    + "Provide the credential in this file");
        }
        return value;
    }

    @Override
    public DataLakeServiceClient getAdlsServiceClient() {
        return this.dataLakeServiceClient;
    }

    @Override
    public String getStorageAccountName() {
        return accountName;
    }

    @Override
    public String getStorageAccountKey() {
        return accountKey;
    }

    @Override
    public void close() {
        // nothing to do
    }

    @Override
    public boolean useSsl() {
        return true;
    }

    @Override
    public Optional<String> getHostOverride() {
        return Optional.empty();
    }
}
