package io.ktor.client.features.cache;

import com.dynatrace.android.agent.AdkSettings;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.DateUtilsKt;
import io.ktor.http.HeaderValue;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaderValueParserKt;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.DateKt;
import io.ktor.util.date.GMTDate;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001b\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\b\u001a\u00020\u0006*\u00020\u00002\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\u0002H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r*\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/client/statement/HttpResponse;", "response", "Lio/ktor/client/features/cache/HttpCacheEntry;", "HttpCacheEntry", "(Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function0;", "Lio/ktor/util/date/GMTDate;", "fallback", "cacheExpires", "(Lio/ktor/client/statement/HttpResponse;Lkotlin/jvm/functions/Function0;)Lio/ktor/util/date/GMTDate;", "", "shouldValidate", "(Lio/ktor/client/features/cache/HttpCacheEntry;)Z", "", "", "varyKeys", "(Lio/ktor/client/statement/HttpResponse;)Ljava/util/Map;"}, k = 2, mv = {1, 4, 1})
public final class HttpCacheEntryKt {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object HttpCacheEntry(io.ktor.client.statement.HttpResponse r4, kotlin.coroutines.Continuation<? super io.ktor.client.features.cache.HttpCacheEntry> r5) {
        /*
            boolean r0 = r5 instanceof io.ktor.client.features.cache.HttpCacheEntryKt.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r5
            io.ktor.client.features.cache.HttpCacheEntryKt$HttpCacheEntry$1 r0 = (io.ktor.client.features.cache.HttpCacheEntryKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 + r2
            r0.label = r5
            goto L19
        L14:
            io.ktor.client.features.cache.HttpCacheEntryKt$HttpCacheEntry$1 r0 = new io.ktor.client.features.cache.HttpCacheEntryKt$HttpCacheEntry$1
            r0.<init>(r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            io.ktor.client.statement.HttpResponse r4 = (io.ktor.client.statement.HttpResponse) r4
            kotlin.ResultKt.throwOnFailure(r5)
            goto L48
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            io.ktor.utils.io.ByteReadChannel r5 = r4.getContent()
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = io.ktor.utils.io.ByteReadChannelKt.readRemaining(r5, r0)
            if (r5 != r1) goto L48
            return r1
        L48:
            io.ktor.utils.io.core.ByteReadPacket r5 = (io.ktor.utils.io.core.ByteReadPacket) r5
            r0 = 0
            r1 = 0
            byte[] r5 = io.ktor.utils.io.core.StringsKt.readBytes$default(r5, r0, r3, r1)
            io.ktor.client.statement.HttpResponseKt.complete(r4)
            io.ktor.client.features.cache.HttpCacheEntry r0 = new io.ktor.client.features.cache.HttpCacheEntry
            io.ktor.util.date.GMTDate r1 = cacheExpires$default(r4, r1, r3, r1)
            java.util.Map r2 = varyKeys(r4)
            r0.<init>(r1, r2, r4, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.features.cache.HttpCacheEntryKt.HttpCacheEntry(io.ktor.client.statement.HttpResponse, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Map<String, String> varyKeys(HttpResponse httpResponse) {
        Intrinsics.checkNotNullParameter(httpResponse, "");
        List<String> listVary = HttpMessagePropertiesKt.vary(httpResponse);
        if (listVary == null) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Headers headers = httpResponse.getCall().getRequest().getHeaders();
        for (String str : listVary) {
            String str2 = headers.get(str);
            if (str2 == null) {
                str2 = "";
            }
            linkedHashMap.put(str, str2);
        }
        return linkedHashMap;
    }

    public static /* synthetic */ GMTDate cacheExpires$default(HttpResponse httpResponse, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = new Function0<GMTDate>() { // from class: io.ktor.client.features.cache.HttpCacheEntryKt.cacheExpires.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final GMTDate invoke() {
                    return DateJvmKt.GMTDate$default(null, 1, null);
                }
            };
        }
        return cacheExpires(httpResponse, function0);
    }

    public static final GMTDate cacheExpires(HttpResponse httpResponse, Function0<GMTDate> function0) {
        Integer numValueOf;
        Object next;
        String value;
        List listSplit$default;
        String str;
        Intrinsics.checkNotNullParameter(httpResponse, "");
        Intrinsics.checkNotNullParameter(function0, "");
        List<HeaderValue> listCacheControl = HttpMessagePropertiesKt.cacheControl(httpResponse);
        String str2 = listCacheControl.contains(CacheControl.INSTANCE.getPRIVATE$ktor_client_core()) ? "s-max-age" : io.ktor.client.utils.CacheControl.MAX_AGE;
        Iterator<T> it = listCacheControl.iterator();
        while (true) {
            numValueOf = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (StringsKt.startsWith$default(((HeaderValue) next).getValue(), str2, false, 2, (Object) null)) {
                break;
            }
        }
        HeaderValue headerValue = (HeaderValue) next;
        if (headerValue != null && (value = headerValue.getValue()) != null && (listSplit$default = StringsKt.split$default((CharSequence) value, new String[]{"="}, false, 0, 6, (Object) null)) != null && (str = (String) listSplit$default.get(1)) != null) {
            numValueOf = Integer.valueOf(Integer.parseInt(str));
        }
        if (numValueOf != null) {
            return DateKt.plus(httpResponse.getCall().getResponse().getRequestTime(), ((long) numValueOf.intValue()) * 1000);
        }
        String str3 = httpResponse.getHeaders().get(HttpHeaders.INSTANCE.getExpires());
        if (str3 != null) {
            if (Intrinsics.areEqual(str3, AdkSettings.PLATFORM_TYPE_MOBILE) || StringsKt.isBlank(str3)) {
                return function0.invoke();
            }
            try {
                return DateUtilsKt.fromHttpToGmtDate(str3);
            } catch (Throwable unused) {
                return function0.invoke();
            }
        }
        return function0.invoke();
    }

    public static final boolean shouldValidate(HttpCacheEntry httpCacheEntry) {
        List<HeaderValue> listEmptyList;
        Intrinsics.checkNotNullParameter(httpCacheEntry, "");
        String str = httpCacheEntry.getResponseHeaders().get(HttpHeaders.INSTANCE.getCacheControl());
        if (str == null || (listEmptyList = HttpHeaderValueParserKt.parseHeaderValue(str)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return DateJvmKt.GMTDate$default(null, 1, null).compareTo(httpCacheEntry.getExpires()) > 0 || listEmptyList.contains(CacheControl.INSTANCE.getNO_CACHE$ktor_client_core());
    }

    /* JADX INFO: renamed from: io.ktor.client.features.cache.HttpCacheEntryKt$HttpCacheEntry$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0080@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lio/ktor/client/statement/HttpResponse;", "response", "Lkotlin/coroutines/Continuation;", "Lio/ktor/client/features/cache/HttpCacheEntry;", "continuation", "", "HttpCacheEntry", "(Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "HttpCacheEntry", ColorUtilsCompanion = "HttpCacheEntry.kt", FlutterError = "io.ktor.client.features.cache.HttpCacheEntryKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {16}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"response"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpCacheEntryKt.HttpCacheEntry(null, this);
        }

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }
    }
}
