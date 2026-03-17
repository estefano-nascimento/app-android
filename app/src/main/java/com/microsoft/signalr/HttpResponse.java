package com.microsoft.signalr;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
class HttpResponse {
    private final ByteBuffer content;
    private final int statusCode;
    private final String statusText;

    public HttpResponse(int i) {
        this(i, "");
    }

    public HttpResponse(int i, String str) {
        this(i, str, ByteBuffer.wrap(new byte[0]));
    }

    public HttpResponse(int i, String str, ByteBuffer byteBuffer) {
        this.statusCode = i;
        this.statusText = str;
        this.content = byteBuffer;
    }

    public String getStatusText() {
        return this.statusText;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public ByteBuffer getContent() {
        return this.content;
    }
}
