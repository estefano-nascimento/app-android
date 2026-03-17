package io.grpc.okhttp.internal.proxy;

import io.grpc.okhttp.internal.Headers;

/* JADX INFO: loaded from: classes5.dex */
public final class Request {
    public final Headers ColorUtils;
    public final HttpUrl ColorUtilsCompanion;

    public /* synthetic */ Request(Builder builder, byte b) {
        this(builder);
    }

    private Request(Builder builder) {
        this.ColorUtilsCompanion = builder.ColorUtils;
        this.ColorUtils = new Headers(builder.ColorUtilsCompanion, (byte) 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{url=");
        sb.append(this.ColorUtilsCompanion);
        sb.append('}');
        return sb.toString();
    }

    public static class Builder {
        public HttpUrl ColorUtils;
        public Headers.Builder ColorUtilsCompanion = new Headers.Builder();
    }
}
