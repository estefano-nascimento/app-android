package com.bumptech.glide.load;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class HttpException extends IOException {
    private final int IsEnabledMessage;

    public HttpException(int i) {
        StringBuilder sb = new StringBuilder("Http request failed with status code: ");
        sb.append(i);
        this(sb.toString(), i);
    }

    public HttpException(String str) {
        this(str, -1);
    }

    public HttpException(String str, int i) {
        this(str, i, (byte) 0);
    }

    private HttpException(String str, int i, byte b) {
        super(str, null);
        this.IsEnabledMessage = i;
    }
}
