package com.microsoft.signalr;

import io.reactivex.Single;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
abstract class HttpClient implements AutoCloseable {
    public abstract HttpClient cloneWithTimeOut(int i);

    @Override // java.lang.AutoCloseable
    public abstract void close();

    public abstract WebSocketWrapper createWebSocket(String str, Map<String, String> map);

    public abstract Single<HttpResponse> send(HttpRequest httpRequest);

    public abstract Single<HttpResponse> send(HttpRequest httpRequest, ByteBuffer byteBuffer);

    HttpClient() {
    }

    public Single<HttpResponse> get(String str) {
        HttpRequest httpRequest = new HttpRequest();
        httpRequest.setUrl(str);
        httpRequest.setMethod("GET");
        return send(httpRequest);
    }

    public Single<HttpResponse> get(String str, HttpRequest httpRequest) {
        httpRequest.setUrl(str);
        httpRequest.setMethod("GET");
        return send(httpRequest);
    }

    public Single<HttpResponse> post(String str) {
        HttpRequest httpRequest = new HttpRequest();
        httpRequest.setUrl(str);
        httpRequest.setMethod("POST");
        return send(httpRequest);
    }

    public Single<HttpResponse> post(String str, ByteBuffer byteBuffer, HttpRequest httpRequest) {
        httpRequest.setUrl(str);
        httpRequest.setMethod("POST");
        return send(httpRequest, byteBuffer);
    }

    public Single<HttpResponse> post(String str, HttpRequest httpRequest) {
        httpRequest.setUrl(str);
        httpRequest.setMethod("POST");
        return send(httpRequest);
    }

    public Single<HttpResponse> delete(String str) {
        HttpRequest httpRequest = new HttpRequest();
        httpRequest.setUrl(str);
        httpRequest.setMethod("DELETE");
        return send(httpRequest);
    }

    public Single<HttpResponse> delete(String str, HttpRequest httpRequest) {
        httpRequest.setUrl(str);
        httpRequest.setMethod("DELETE");
        return send(httpRequest);
    }
}
