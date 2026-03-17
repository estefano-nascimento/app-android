package com.jakewharton.retrofit2.adapter.rxjava2;

import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
public final class HttpException extends Exception {
    public final int ColorUtils;
    public final transient Response<?> ColorUtilsCompanion;
    private final String FlutterError;

    public HttpException(Response<?> response) {
        if (response == null) {
            throw new NullPointerException("response == null");
        }
        StringBuilder sb = new StringBuilder("HTTP ");
        sb.append(response.rawResponse.code());
        sb.append(" ");
        sb.append(response.rawResponse.message());
        super(sb.toString());
        this.ColorUtils = response.rawResponse.code();
        this.FlutterError = response.rawResponse.message();
        this.ColorUtilsCompanion = response;
    }
}
