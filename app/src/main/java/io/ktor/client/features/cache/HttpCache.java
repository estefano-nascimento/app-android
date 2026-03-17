package io.ktor.client.features.cache;

import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.client.HttpClient;
import io.ktor.client.features.HttpClientFeature;
import io.ktor.client.features.cache.storage.HttpCacheStorage;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpSendPipeline;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.AttributeKey;
import io.ktor.util.pipeline.InvalidPhaseException;
import io.ktor.util.pipeline.PipelinePhase;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 !2\u00020\u0001:\u0002!\"B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0082@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000f\u001a\u00020\u00022\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u0016\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b \u0010\u001f\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/client/features/cache/HttpCache;", "", "Lio/ktor/client/features/cache/storage/HttpCacheStorage;", "publicStorage", "privateStorage", "<init>", "(Lio/ktor/client/features/cache/storage/HttpCacheStorage;Lio/ktor/client/features/cache/storage/HttpCacheStorage;)V", "Lio/ktor/client/statement/HttpResponse;", "response", "cacheResponse", "(Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/client/request/HttpRequest;", "request", "findAndRefresh", "(Lio/ktor/client/request/HttpRequest;Lio/ktor/client/statement/HttpResponse;)Lio/ktor/client/statement/HttpResponse;", "storage", "", "", "varyKeys", "Lio/ktor/http/Url;", "url", "Lio/ktor/client/features/cache/HttpCacheEntry;", "findResponse", "(Lio/ktor/client/features/cache/storage/HttpCacheStorage;Ljava/util/Map;Lio/ktor/http/Url;Lio/ktor/client/request/HttpRequest;)Lio/ktor/client/features/cache/HttpCacheEntry;", "Lio/ktor/client/request/HttpRequestBuilder;", "context", "Lio/ktor/http/content/OutgoingContent;", "content", "(Lio/ktor/client/request/HttpRequestBuilder;Lio/ktor/http/content/OutgoingContent;)Lio/ktor/client/features/cache/HttpCacheEntry;", "Lio/ktor/client/features/cache/storage/HttpCacheStorage;", "getPrivateStorage", "()Lio/ktor/client/features/cache/storage/HttpCacheStorage;", "getPublicStorage", "Companion", "Config"}, k = 1, mv = {1, 4, 1})
public final class HttpCache {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AttributeKey<HttpCache> key = new AttributeKey<>("HttpCache");
    private final HttpCacheStorage privateStorage;
    private final HttpCacheStorage publicStorage;

    public HttpCache(HttpCacheStorage httpCacheStorage, HttpCacheStorage httpCacheStorage2) {
        Intrinsics.checkNotNullParameter(httpCacheStorage, "");
        Intrinsics.checkNotNullParameter(httpCacheStorage2, "");
        this.publicStorage = httpCacheStorage;
        this.privateStorage = httpCacheStorage2;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u000f\u001a\u00020\u00032\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\f¢\u0006\u0002\b\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00118\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015"}, d2 = {"Lio/ktor/client/features/cache/HttpCache$Companion;", "Lio/ktor/client/features/HttpClientFeature;", "Lio/ktor/client/features/cache/HttpCache$Config;", "Lio/ktor/client/features/cache/HttpCache;", "<init>", "()V", "feature", "Lio/ktor/client/HttpClient;", "scope", "", "install", "(Lio/ktor/client/features/cache/HttpCache;Lio/ktor/client/HttpClient;)V", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", "prepare", "(Lkotlin/jvm/functions/Function1;)Lio/ktor/client/features/cache/HttpCache;", "Lio/ktor/util/AttributeKey;", Constants.KEY, "Lio/ktor/util/AttributeKey;", "getKey", "()Lio/ktor/util/AttributeKey;"}, k = 1, mv = {1, 4, 1})
    public static final class Companion implements HttpClientFeature<Config, HttpCache> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // io.ktor.client.features.HttpClientFeature
        public final AttributeKey<HttpCache> getKey() {
            return HttpCache.key;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.ktor.client.features.HttpClientFeature
        public final HttpCache prepare(Function1<? super Config, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "");
            Config config = new Config();
            block.invoke(config);
            return new HttpCache(config.getPublicStorage(), config.getPrivateStorage());
        }

        @Override // io.ktor.client.features.HttpClientFeature
        public final void install(HttpCache feature, HttpClient scope) throws InvalidPhaseException {
            Intrinsics.checkNotNullParameter(feature, "");
            Intrinsics.checkNotNullParameter(scope, "");
            PipelinePhase pipelinePhase = new PipelinePhase("Cache");
            scope.getSendPipeline().insertPhaseAfter(HttpSendPipeline.INSTANCE.getState(), pipelinePhase);
            scope.getSendPipeline().intercept(pipelinePhase, new HttpCache$Companion$install$1(feature, null));
            scope.getReceivePipeline().intercept(HttpReceivePipeline.INSTANCE.getState(), new HttpCache$Companion$install$2(feature, null));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final /* synthetic */ java.lang.Object cacheResponse(io.ktor.client.statement.HttpResponse r7, kotlin.coroutines.Continuation<? super io.ktor.client.statement.HttpResponse> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof io.ktor.client.features.cache.HttpCache.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r8
            io.ktor.client.features.cache.HttpCache$cacheResponse$1 r0 = (io.ktor.client.features.cache.HttpCache.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 + r2
            r0.label = r8
            goto L19
        L14:
            io.ktor.client.features.cache.HttpCache$cacheResponse$1 r0 = new io.ktor.client.features.cache.HttpCache$cacheResponse$1
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6f
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            kotlin.ResultKt.throwOnFailure(r8)
            io.ktor.client.call.HttpClientCall r8 = r7.getCall()
            io.ktor.client.request.HttpRequest r8 = r8.getRequest()
            r2 = r7
            io.ktor.http.HttpMessage r2 = (io.ktor.http.HttpMessage) r2
            java.util.List r2 = io.ktor.http.HttpMessagePropertiesKt.cacheControl(r2)
            io.ktor.client.features.cache.CacheControl r4 = io.ktor.client.features.cache.CacheControl.INSTANCE
            io.ktor.http.HeaderValue r4 = r4.getPRIVATE$ktor_client_core()
            boolean r4 = r2.contains(r4)
            if (r4 == 0) goto L53
            io.ktor.client.features.cache.storage.HttpCacheStorage r4 = r6.privateStorage
            goto L55
        L53:
            io.ktor.client.features.cache.storage.HttpCacheStorage r4 = r6.publicStorage
        L55:
            io.ktor.client.features.cache.CacheControl r5 = io.ktor.client.features.cache.CacheControl.INSTANCE
            io.ktor.http.HeaderValue r5 = r5.getNO_STORE$ktor_client_core()
            boolean r2 = r2.contains(r5)
            if (r2 == 0) goto L62
            return r7
        L62:
            io.ktor.http.Url r8 = r8.getUrl()
            r0.label = r3
            java.lang.Object r8 = io.ktor.client.features.cache.storage.HttpCacheStorageKt.store(r4, r8, r7, r0)
            if (r8 != r1) goto L6f
            return r1
        L6f:
            io.ktor.client.features.cache.HttpCacheEntry r8 = (io.ktor.client.features.cache.HttpCacheEntry) r8
            io.ktor.client.statement.HttpResponse r7 = r8.produceResponse$ktor_client_core()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.features.cache.HttpCache.cacheResponse(io.ktor.client.statement.HttpResponse, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HttpResponse findAndRefresh(HttpRequest request, HttpResponse response) {
        Url url = response.getCall().getRequest().getUrl();
        HttpCacheStorage httpCacheStorage = HttpMessagePropertiesKt.cacheControl(response).contains(CacheControl.INSTANCE.getPRIVATE$ktor_client_core()) ? this.privateStorage : this.publicStorage;
        Map<String, String> mapVaryKeys = HttpCacheEntryKt.varyKeys(response);
        HttpCacheEntry httpCacheEntryFindResponse = findResponse(httpCacheStorage, mapVaryKeys, url, request);
        if (httpCacheEntryFindResponse == null) {
            return null;
        }
        if (mapVaryKeys == null || mapVaryKeys.isEmpty()) {
            mapVaryKeys = httpCacheEntryFindResponse.getVaryKeys();
        }
        httpCacheStorage.store(url, new HttpCacheEntry(HttpCacheEntryKt.cacheExpires$default(response, null, 1, null), mapVaryKeys, httpCacheEntryFindResponse.getResponse(), httpCacheEntryFindResponse.getBody()));
        return httpCacheEntryFindResponse.produceResponse$ktor_client_core();
    }

    private final HttpCacheEntry findResponse(HttpCacheStorage storage, Map<String, String> varyKeys, Url url, HttpRequest request) {
        Object next;
        if (!(!varyKeys.isEmpty())) {
            Function1 function1MergedHeadersLookup = HttpCacheKt.mergedHeadersLookup(request.getContent(), new HttpCache$findResponse$requestHeaders$1(request.getHeaders()), new HttpCache$findResponse$requestHeaders$2(request.getHeaders()));
            Iterator it = CollectionsKt.sortedWith(storage.findByUrl(url), new Comparator<T>() { // from class: io.ktor.client.features.cache.HttpCache$findResponse$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((HttpCacheEntry) t2).getResponse().getResponseTime(), ((HttpCacheEntry) t).getResponse().getResponseTime());
                }
            }).iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Map<String, String> varyKeys2 = ((HttpCacheEntry) next).getVaryKeys();
                if (!varyKeys2.isEmpty()) {
                    for (Map.Entry<String, String> entry : varyKeys2.entrySet()) {
                        if (!Intrinsics.areEqual((String) function1MergedHeadersLookup.invoke(entry.getKey()), entry.getValue())) {
                            break;
                        }
                    }
                    break loop0;
                }
                break;
            }
            return (HttpCacheEntry) next;
        }
        return storage.find(url, varyKeys);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HttpCacheEntry findResponse(HttpRequestBuilder context, OutgoingContent content) {
        Url Url = URLUtilsKt.Url(context.getUrl());
        Function1 function1MergedHeadersLookup = HttpCacheKt.mergedHeadersLookup(content, new HttpCache$findResponse$lookup$1(context.getHeaders()), new HttpCache$findResponse$lookup$2(context.getHeaders()));
        for (HttpCacheEntry httpCacheEntry : SetsKt.plus((Set) this.privateStorage.findByUrl(Url), (Iterable) this.publicStorage.findByUrl(Url))) {
            Map<String, String> varyKeys = httpCacheEntry.getVaryKeys();
            if (!varyKeys.isEmpty() && !varyKeys.isEmpty()) {
                for (Map.Entry<String, String> entry : varyKeys.entrySet()) {
                    String key2 = entry.getKey();
                    if (!Intrinsics.areEqual((String) function1MergedHeadersLookup.invoke(key2), entry.getValue())) {
                        break;
                    }
                }
            }
            return httpCacheEntry;
        }
        return null;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n"}, d2 = {"Lio/ktor/client/features/cache/HttpCache$Config;", "", "<init>", "()V", "Lio/ktor/client/features/cache/storage/HttpCacheStorage;", "privateStorage", "Lio/ktor/client/features/cache/storage/HttpCacheStorage;", "getPrivateStorage", "()Lio/ktor/client/features/cache/storage/HttpCacheStorage;", "setPrivateStorage", "(Lio/ktor/client/features/cache/storage/HttpCacheStorage;)V", "publicStorage", "getPublicStorage", "setPublicStorage"}, k = 1, mv = {1, 4, 1})
    public static final class Config {
        private HttpCacheStorage publicStorage = HttpCacheStorage.INSTANCE.getUnlimited().invoke();
        private HttpCacheStorage privateStorage = HttpCacheStorage.INSTANCE.getUnlimited().invoke();

        public final void setPublicStorage(HttpCacheStorage httpCacheStorage) {
            Intrinsics.checkNotNullParameter(httpCacheStorage, "");
            this.publicStorage = httpCacheStorage;
        }

        public final void setPrivateStorage(HttpCacheStorage httpCacheStorage) {
            Intrinsics.checkNotNullParameter(httpCacheStorage, "");
            this.privateStorage = httpCacheStorage;
        }

        public final HttpCacheStorage getPublicStorage() {
            return this.publicStorage;
        }

        public final HttpCacheStorage getPrivateStorage() {
            return this.privateStorage;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.features.cache.HttpCache$cacheResponse$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002H\u0082@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/client/statement/HttpResponse;", "response", "Lkotlin/coroutines/Continuation;", "continuation", "", "cacheResponse", "(Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "cacheResponse", ColorUtilsCompanion = "HttpCache.kt", FlutterError = "io.ktor.client.features.cache.HttpCache", IsEnabledMessage = {}, IsEnabledMessageCompanion = {121}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpCache.this.cacheResponse(null, this);
        }

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }
    }

    public final HttpCacheStorage getPublicStorage() {
        return this.publicStorage;
    }

    public final HttpCacheStorage getPrivateStorage() {
        return this.privateStorage;
    }
}
