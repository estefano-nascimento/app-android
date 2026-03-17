package com.jakewharton.retrofit2.adapter.rxjava2;

import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
public final class Result<T> {
    private final Throwable ColorUtilsCompanion;
    private final Response<T> IsEnabledMessageCompanion;

    public static <T> Result<T> ColorUtilsCompanion(Throwable th) {
        if (th == null) {
            throw new NullPointerException("error == null");
        }
        return new Result<>(null, th);
    }

    public static <T> Result<T> FlutterError(Response<T> response) {
        if (response == null) {
            throw new NullPointerException("response == null");
        }
        return new Result<>(response, null);
    }

    private Result(Response<T> response, Throwable th) {
        this.IsEnabledMessageCompanion = response;
        this.ColorUtilsCompanion = th;
    }
}
