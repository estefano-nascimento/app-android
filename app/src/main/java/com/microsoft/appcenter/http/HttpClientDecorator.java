package com.microsoft.appcenter.http;

import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
abstract class HttpClientDecorator implements HttpClient {
    final HttpClient ColorUtilsCompanion;

    HttpClientDecorator(HttpClient httpClient) {
        this.ColorUtilsCompanion = httpClient;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.ColorUtilsCompanion.close();
    }

    @Override // com.microsoft.appcenter.http.HttpClient
    public void FlutterError() {
        this.ColorUtilsCompanion.FlutterError();
    }
}
