package io.grpc;

/* JADX INFO: loaded from: classes10.dex */
public final class TlsServerCredentials extends ServerCredentials {

    public enum ClientAuth {
        NONE,
        OPTIONAL,
        REQUIRE
    }

    public enum Feature {
        FAKE,
        MTLS,
        CUSTOM_MANAGERS
    }

    public static final class Builder {
        private ClientAuth ColorUtilsCompanion = ClientAuth.NONE;

        private Builder() {
        }
    }
}
