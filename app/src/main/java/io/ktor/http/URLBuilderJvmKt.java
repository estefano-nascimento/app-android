package io.ktor.http;

import io.ktor.http.URLBuilder;
import io.ktor.http.Url;
import java.net.URI;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\u0002¢\u0006\u0004\b\u0004\u0010\u0005\"\u001a\u0010\t\u001a\u0004\u0018\u00010\u0001*\u00020\u00068AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lio/ktor/http/Url$Companion;", "", "fullUrl", "Lio/ktor/http/Url;", "invoke", "(Lio/ktor/http/Url$Companion;Ljava/lang/String;)Lio/ktor/http/Url;", "Lio/ktor/http/URLBuilder$Companion;", "getOriginHost", "(Lio/ktor/http/URLBuilder$Companion;)Ljava/lang/String;", "originHost"}, k = 2, mv = {1, 4, 1})
public final class URLBuilderJvmKt {
    public static final Url invoke(Url.Companion companion, String str) {
        Intrinsics.checkNotNullParameter(companion, "");
        Intrinsics.checkNotNullParameter(str, "");
        URLBuilder uRLBuilder = new URLBuilder(null, null, 0, null, null, null, null, null, false, 511, null);
        URLUtilsJvmKt.takeFrom(uRLBuilder, new URI(str));
        return uRLBuilder.build();
    }

    public static final String getOriginHost(URLBuilder.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "");
        return null;
    }
}
