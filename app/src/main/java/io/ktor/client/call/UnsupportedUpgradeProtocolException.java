package io.ktor.client.call;

import io.ktor.http.Url;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/client/call/UnsupportedUpgradeProtocolException;", "Ljava/lang/IllegalArgumentException;", "Lkotlin/ToggleMessage;", "Lio/ktor/http/Url;", "url", "<init>", "(Lio/ktor/http/Url;)V"}, k = 1, mv = {1, 4, 1})
public final class UnsupportedUpgradeProtocolException extends IllegalArgumentException {
    public UnsupportedUpgradeProtocolException(Url url) {
        Intrinsics.checkNotNullParameter(url, "");
        StringBuilder sb = new StringBuilder("Unsupported upgrade protocol exception: ");
        sb.append(url);
        super(sb.toString());
    }
}
