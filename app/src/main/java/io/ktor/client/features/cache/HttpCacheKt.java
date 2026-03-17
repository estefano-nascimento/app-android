package io.ktor.client.features.cache;

import com.dynatrace.android.agent.Global;
import io.ktor.client.engine.UtilsKt;
import io.ktor.http.ContentType;
import io.ktor.http.HttpHeaders;
import io.ktor.http.URLProtocol;
import io.ktor.http.content.OutgoingContent;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aU\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00050\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lio/ktor/http/content/OutgoingContent;", "content", "Lkotlin/Function1;", "", "headerExtractor", "", "allHeadersExtractor", "mergedHeadersLookup", "(Lio/ktor/http/content/OutgoingContent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "Lio/ktor/http/URLProtocol;", "", "canStore", "(Lio/ktor/http/URLProtocol;)Z"}, k = 2, mv = {1, 4, 1})
public final class HttpCacheKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1<String, String> mergedHeadersLookup(final OutgoingContent outgoingContent, final Function1<? super String, String> function1, final Function1<? super String, ? extends List<String>> function12) {
        return new Function1<String, String>() { // from class: io.ktor.client.features.cache.HttpCacheKt.mergedHeadersLookup.1
            @Override // kotlin.jvm.functions.Function1
            public final String invoke(String str) {
                String string;
                Intrinsics.checkNotNullParameter(str, "");
                if (Intrinsics.areEqual(str, HttpHeaders.INSTANCE.getContentLength())) {
                    Long contentLength = outgoingContent.getContentLength();
                    if (contentLength == null || (string = String.valueOf(contentLength.longValue())) == null) {
                        return "";
                    }
                } else {
                    if (!Intrinsics.areEqual(str, HttpHeaders.INSTANCE.getContentType())) {
                        if (Intrinsics.areEqual(str, HttpHeaders.INSTANCE.getUserAgent())) {
                            String str2 = outgoingContent.getHeaders().get(HttpHeaders.INSTANCE.getUserAgent());
                            if (str2 == null) {
                                str2 = (String) function1.invoke(HttpHeaders.INSTANCE.getUserAgent());
                            }
                            String str3 = str2;
                            return str3 == null ? UtilsKt.getKTOR_DEFAULT_USER_AGENT() : str3;
                        }
                        List<String> all = outgoingContent.getHeaders().getAll(str);
                        if (all == null) {
                            all = (List) function12.invoke(str);
                        }
                        if (all == null) {
                            all = CollectionsKt.emptyList();
                        }
                        return CollectionsKt.joinToString$default(all, Global.SEMICOLON, null, null, 0, null, null, 62, null);
                    }
                    ContentType contentType = outgoingContent.getContentType();
                    if (contentType == null || (string = contentType.toString()) == null) {
                        return "";
                    }
                }
                return string;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean canStore(URLProtocol uRLProtocol) {
        return Intrinsics.areEqual(uRLProtocol.getName(), "http") || Intrinsics.areEqual(uRLProtocol.getName(), "https");
    }
}
