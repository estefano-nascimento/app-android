package io.grpc.okhttp.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public enum Protocol {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2");

    private final String ToggleMessageCompanion;

    Protocol(String str) {
        this.ToggleMessageCompanion = str;
    }

    public static Protocol ColorUtils(String str) throws IOException {
        Protocol protocol = HTTP_1_0;
        if (str.equals(protocol.ToggleMessageCompanion)) {
            return protocol;
        }
        Protocol protocol2 = HTTP_1_1;
        if (str.equals(protocol2.ToggleMessageCompanion)) {
            return protocol2;
        }
        Protocol protocol3 = HTTP_2;
        if (str.equals(protocol3.ToggleMessageCompanion)) {
            return protocol3;
        }
        Protocol protocol4 = SPDY_3;
        if (str.equals(protocol4.ToggleMessageCompanion)) {
            return protocol4;
        }
        StringBuilder sb = new StringBuilder("Unexpected protocol: ");
        sb.append(str);
        throw new IOException(sb.toString());
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.ToggleMessageCompanion;
    }
}
