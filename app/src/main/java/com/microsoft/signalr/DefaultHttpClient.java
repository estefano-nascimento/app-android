package com.microsoft.signalr;

import io.reactivex.Single;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes5.dex */
final class DefaultHttpClient extends HttpClient {
    private OkHttpClient client;

    public DefaultHttpClient(Action1<OkHttpClient.Builder> action1) {
        this(null, action1);
    }

    @Override // com.microsoft.signalr.HttpClient
    public final DefaultHttpClient cloneWithTimeOut(int i) {
        return new DefaultHttpClient(this.client.newBuilder().readTimeout(i, TimeUnit.MILLISECONDS).build(), null);
    }

    @Override // com.microsoft.signalr.HttpClient, java.lang.AutoCloseable
    public final void close() {
        OkHttpClient okHttpClient = this.client;
        if (okHttpClient != null) {
            okHttpClient.dispatcher().executorService().shutdown();
        }
    }

    public DefaultHttpClient(OkHttpClient okHttpClient, Action1<OkHttpClient.Builder> action1) {
        this.client = null;
        if (okHttpClient != null) {
            this.client = okHttpClient;
            return;
        }
        OkHttpClient.Builder builderCookieJar = new OkHttpClient.Builder().cookieJar(new CookieJar() { // from class: com.microsoft.signalr.DefaultHttpClient.1
            private List<Cookie> cookieList = new ArrayList();
            private Lock cookieLock = new ReentrantLock();

            @Override // okhttp3.CookieJar
            public void saveFromResponse(HttpUrl httpUrl, List<Cookie> list) {
                this.cookieLock.lock();
                try {
                    for (Cookie cookie : list) {
                        int i = 0;
                        while (true) {
                            if (i < this.cookieList.size()) {
                                Cookie cookie2 = this.cookieList.get(i);
                                if (cookie.name().equals(cookie2.name()) && cookie2.matches(httpUrl)) {
                                    this.cookieList.set(i, cookie2);
                                    break;
                                }
                                i++;
                            } else {
                                this.cookieList.add(cookie);
                                break;
                            }
                        }
                    }
                } finally {
                    this.cookieLock.unlock();
                }
            }

            @Override // okhttp3.CookieJar
            public List<Cookie> loadForRequest(HttpUrl httpUrl) {
                this.cookieLock.lock();
                try {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (Cookie cookie : this.cookieList) {
                        if (cookie.expiresAt() < System.currentTimeMillis()) {
                            arrayList2.add(cookie);
                        } else if (cookie.matches(httpUrl)) {
                            arrayList.add(cookie);
                        }
                    }
                    this.cookieList.removeAll(arrayList2);
                    return arrayList;
                } finally {
                    this.cookieLock.unlock();
                }
            }
        });
        if (action1 != null) {
            action1.invoke(builderCookieJar);
        }
        this.client = builderCookieJar.build();
    }

    @Override // com.microsoft.signalr.HttpClient
    public final Single<HttpResponse> send(HttpRequest httpRequest) {
        return send(httpRequest, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    @Override // com.microsoft.signalr.HttpClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Single<com.microsoft.signalr.HttpResponse> send(com.microsoft.signalr.HttpRequest r8, java.nio.ByteBuffer r9) {
        /*
            r7 = this;
            okhttp3.Request$Builder r0 = new okhttp3.Request$Builder
            r0.<init>()
            java.lang.String r1 = r8.getUrl()
            okhttp3.Request$Builder r0 = r0.url(r1)
            java.lang.String r1 = r8.getMethod()
            r1.hashCode()
            int r2 = r1.hashCode()
            r3 = 70454(0x11336, float:9.8727E-41)
            r4 = 0
            r5 = 2
            r6 = 1
            if (r2 == r3) goto L3f
            r3 = 2461856(0x2590a0, float:3.449795E-39)
            if (r2 == r3) goto L35
            r3 = 2012838315(0x77f979ab, float:1.0119919E34)
            if (r2 == r3) goto L2b
            goto L49
        L2b:
            java.lang.String r2 = "DELETE"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L49
            r1 = r5
            goto L4a
        L35:
            java.lang.String r2 = "POST"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L49
            r1 = r6
            goto L4a
        L3f:
            java.lang.String r2 = "GET"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L49
            r1 = r4
            goto L4a
        L49:
            r1 = -1
        L4a:
            if (r1 == 0) goto L71
            if (r1 == r6) goto L55
            if (r1 == r5) goto L51
            goto L74
        L51:
            r0.delete()
            goto L74
        L55:
            if (r9 == 0) goto L66
            java.lang.String r1 = "text/plain"
            okhttp3.MediaType r1 = okhttp3.MediaType.parse(r1)
            okio.ByteString r9 = okio.ByteString.FlutterError(r9)
            okhttp3.RequestBody r9 = okhttp3.RequestBody.create(r1, r9)
            goto L6d
        L66:
            byte[] r9 = new byte[r4]
            r1 = 0
            okhttp3.RequestBody r9 = okhttp3.RequestBody.create(r1, r9)
        L6d:
            r0.post(r9)
            goto L74
        L71:
            r0.get()
        L74:
            java.util.Map r9 = r8.getHeaders()
            if (r9 == 0) goto La0
            java.util.Map r9 = r8.getHeaders()
            java.util.Set r9 = r9.keySet()
            java.util.Iterator r9 = r9.iterator()
        L86:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto La0
            java.lang.Object r1 = r9.next()
            java.lang.String r1 = (java.lang.String) r1
            java.util.Map r2 = r8.getHeaders()
            java.lang.Object r2 = r2.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            r0.addHeader(r1, r2)
            goto L86
        La0:
            okhttp3.Request r8 = r0.build()
            io.reactivex.subjects.SingleSubject r9 = io.reactivex.subjects.SingleSubject.IsEnabledMessageCompanion()
            okhttp3.OkHttpClient r0 = r7.client
            okhttp3.Call r8 = r0.newCall(r8)
            com.microsoft.signalr.DefaultHttpClient$2 r0 = new com.microsoft.signalr.DefaultHttpClient$2
            r0.<init>()
            com.dynatrace.android.callback.OkCallback.enqueue(r8, r0)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.signalr.DefaultHttpClient.send(com.microsoft.signalr.HttpRequest, java.nio.ByteBuffer):io.reactivex.Single");
    }

    @Override // com.microsoft.signalr.HttpClient
    public final WebSocketWrapper createWebSocket(String str, Map<String, String> map) {
        return new OkHttpWebSocketWrapper(str, map, this.client);
    }
}
