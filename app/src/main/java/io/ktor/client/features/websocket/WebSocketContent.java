package io.ktor.client.features.websocket;

import io.ktor.client.request.ClientUpgradeContent;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.websocket.UtilsKt;
import io.ktor.util.Base64Kt;
import io.ktor.util.CryptoKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\b\u001a\u00020\u00078\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lio/ktor/client/features/websocket/WebSocketContent;", "Lio/ktor/client/request/ClientUpgradeContent;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "Lio/ktor/http/Headers;", "headers", "", "verify", "(Lio/ktor/http/Headers;)V", "Lio/ktor/http/Headers;", "getHeaders", "()Lio/ktor/http/Headers;", "nonce", "Ljava/lang/String;"}, k = 1, mv = {1, 4, 1})
public final class WebSocketContent extends ClientUpgradeContent {
    private final Headers headers;
    private final String nonce;

    public WebSocketContent() {
        StringBuilder sb = new StringBuilder();
        sb.append(Base64Kt.encodeBase64(CryptoKt.generateNonce(16)));
        Unit unit = Unit.INSTANCE;
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        this.nonce = string;
        HeadersBuilder headersBuilder = new HeadersBuilder(0, 1, null);
        headersBuilder.append(HttpHeaders.INSTANCE.getUpgrade(), "websocket");
        headersBuilder.append(HttpHeaders.INSTANCE.getConnection(), "upgrade");
        headersBuilder.append(HttpHeaders.INSTANCE.getSecWebSocketKey(), string);
        headersBuilder.append(HttpHeaders.INSTANCE.getSecWebSocketVersion(), "13");
        Unit unit2 = Unit.INSTANCE;
        this.headers = headersBuilder.build();
    }

    @Override // io.ktor.client.request.ClientUpgradeContent
    public final void verify(Headers headers) {
        Intrinsics.checkNotNullParameter(headers, "");
        String str = headers.get(HttpHeaders.INSTANCE.getSecWebSocketAccept());
        if (str == null) {
            StringBuilder sb = new StringBuilder("Server should specify header ");
            sb.append(HttpHeaders.INSTANCE.getSecWebSocketAccept());
            throw new IllegalStateException(sb.toString().toString());
        }
        String strWebsocketServerAccept = UtilsKt.websocketServerAccept(this.nonce);
        if (Intrinsics.areEqual(strWebsocketServerAccept, str)) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Failed to verify server accept header. Expected: ");
        sb2.append(strWebsocketServerAccept);
        sb2.append(", received: ");
        sb2.append(str);
        throw new IllegalStateException(sb2.toString().toString());
    }

    public final String toString() {
        return "WebSocketContent";
    }

    @Override // io.ktor.http.content.OutgoingContent
    public final Headers getHeaders() {
        return this.headers;
    }
}
