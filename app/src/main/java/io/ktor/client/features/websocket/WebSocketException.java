package io.ktor.client.features.websocket;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/client/features/websocket/WebSocketException;", "Ljava/lang/IllegalStateException;", "Lkotlin/Messages_gKt;", "", "message", "<init>", "(Ljava/lang/String;)V"}, k = 1, mv = {1, 4, 1})
public final class WebSocketException extends IllegalStateException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSocketException(String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "");
    }
}
