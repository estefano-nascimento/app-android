package io.ktor.client.features.websocket;

import io.ktor.http.cio.websocket.ExperimentalWebSocketExtensionApi;
import io.ktor.http.cio.websocket.WebSocketExtension;
import io.ktor.util.AttributeKey;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\"*\u0010\u0003\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00010\u00008\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/util/AttributeKey;", "", "Lio/ktor/http/cio/websocket/WebSocketExtension;", "REQUEST_EXTENSIONS_KEY", "Lio/ktor/util/AttributeKey;", "getREQUEST_EXTENSIONS_KEY$annotations", "()V"}, k = 2, mv = {1, 4, 1})
public final class WebSocketsKt {
    private static final AttributeKey<List<WebSocketExtension<?>>> REQUEST_EXTENSIONS_KEY = new AttributeKey<>("Websocket extensions");

    @ExperimentalWebSocketExtensionApi
    private static /* synthetic */ void getREQUEST_EXTENSIONS_KEY$annotations() {
    }
}
