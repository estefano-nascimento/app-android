package io.ktor.client.engine.android;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.dynatrace.android.callback.Callback;
import io.ktor.client.engine.HttpClientEngineBase;
import io.ktor.client.engine.HttpClientEngineCapability;
import io.ktor.client.features.HttpTimeout;
import io.ktor.client.request.HttpRequestData;
import io.ktor.client.request.HttpResponseData;
import io.ktor.client.utils.CoroutineDispatcherUtilsKt;
import io.ktor.util.date.GMTDate;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138WX\u0097\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R$\u0010\u001b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a0\u00198\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/client/engine/android/AndroidClientEngine;", "Lio/ktor/client/engine/HttpClientEngineBase;", "Lio/ktor/client/engine/android/AndroidEngineConfig;", ConfigurationDownloader.CONFIG_CACHE_NAME, "<init>", "(Lio/ktor/client/engine/android/AndroidEngineConfig;)V", "Lio/ktor/client/request/HttpRequestData;", "data", "Lio/ktor/client/request/HttpResponseData;", "execute", "(Lio/ktor/client/request/HttpRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "urlString", "Ljava/net/HttpURLConnection;", "getProxyAwareConnection", "(Ljava/lang/String;)Ljava/net/HttpURLConnection;", "Lio/ktor/client/engine/android/AndroidEngineConfig;", "getConfig", "()Lio/ktor/client/engine/android/AndroidEngineConfig;", "Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher$delegate", "Lkotlin/Lazy;", "getDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "", "Lio/ktor/client/engine/HttpClientEngineCapability;", "supportedCapabilities", "Ljava/util/Set;", "getSupportedCapabilities", "()Ljava/util/Set;"}, k = 1, mv = {1, 4, 1})
public final class AndroidClientEngine extends HttpClientEngineBase {
    private final AndroidEngineConfig config;

    /* JADX INFO: renamed from: dispatcher$delegate, reason: from kotlin metadata */
    private final Lazy dispatcher;
    private final Set<HttpClientEngineCapability<?>> supportedCapabilities;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidClientEngine(AndroidEngineConfig androidEngineConfig) {
        super("ktor-android");
        Intrinsics.checkNotNullParameter(androidEngineConfig, "");
        this.config = androidEngineConfig;
        this.dispatcher = LazyKt.lazy(new Function0<CoroutineDispatcher>() { // from class: io.ktor.client.engine.android.AndroidClientEngine$dispatcher$2
            @Override // kotlin.jvm.functions.Function0
            public final CoroutineDispatcher invoke() {
                return CoroutineDispatcherUtilsKt.clientDispatcher(Dispatchers.INSTANCE, this.this$0.getConfig().getThreadsCount(), "ktor-android-dispatcher");
            }

            {
                super(0);
            }
        });
        this.supportedCapabilities = SetsKt.setOf(HttpTimeout.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01da A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01db A[PHI: r1
      0x01db: PHI (r1v11 java.lang.Object) = (r1v9 java.lang.Object), (r1v1 java.lang.Object) binds: [B:101:0x01d8, B:65:0x0031] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0018  */
    @Override // io.ktor.client.engine.HttpClientEngine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object execute(io.ktor.client.request.HttpRequestData r26, kotlin.coroutines.Continuation<? super io.ktor.client.request.HttpResponseData> r27) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 476
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.engine.android.AndroidClientEngine.execute(io.ktor.client.request.HttpRequestData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: io.ktor.client.engine.android.AndroidClientEngine$execute$2 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljava/net/HttpURLConnection;", "connection", "Lio/ktor/client/request/HttpResponseData;", "invoke", "(Ljava/net/HttpURLConnection;)Lio/ktor/client/request/HttpResponseData;"}, k = 3, mv = {1, 4, 1})
    static final class AnonymousClass2 extends Lambda implements Function1<HttpURLConnection, HttpResponseData> {
        final /* synthetic */ HttpRequestData $data;
        final /* synthetic */ GMTDate $requestTime;

        /* JADX WARN: Removed duplicated region for block: B:53:0x006c  */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final io.ktor.client.request.HttpResponseData invoke(java.net.HttpURLConnection r12) throws java.lang.Exception {
            /*
                r11 = this;
                java.lang.String r0 = ""
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                int r1 = com.dynatrace.android.callback.Callback.getResponseCode(r12)
                java.lang.String r2 = r12.getResponseMessage()
                if (r2 == 0) goto L15
                io.ktor.http.HttpStatusCode r3 = new io.ktor.http.HttpStatusCode
                r3.<init>(r1, r2)
                goto L1b
            L15:
                io.ktor.http.HttpStatusCode$Companion r2 = io.ktor.http.HttpStatusCode.INSTANCE
                io.ktor.http.HttpStatusCode r3 = r2.fromValue(r1)
            L1b:
                r5 = r3
                kotlin.coroutines.CoroutineContext r1 = r1
                io.ktor.client.request.HttpRequestData r2 = r2
                io.ktor.utils.io.ByteReadChannel r9 = io.ktor.client.engine.android.AndroidURLConnectionUtilsKt.content(r12, r1, r2)
                java.util.Map r12 = r12.getHeaderFields()
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r0)
                java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
                int r2 = r12.size()
                int r2 = kotlin.collections.MapsKt.mapCapacity(r2)
                r1.<init>(r2)
                java.util.Map r1 = (java.util.Map) r1
                java.util.Set r12 = r12.entrySet()
                java.lang.Iterable r12 = (java.lang.Iterable) r12
                java.util.Iterator r12 = r12.iterator()
            L44:
                boolean r2 = r12.hasNext()
                if (r2 == 0) goto L75
                java.lang.Object r2 = r12.next()
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.lang.Object r3 = r2.getKey()
                java.lang.String r3 = (java.lang.String) r3
                if (r3 == 0) goto L6c
                if (r3 == 0) goto L64
                java.lang.String r3 = r3.toLowerCase()
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
                if (r3 == 0) goto L6c
                goto L6d
            L64:
                java.lang.NullPointerException r12 = new java.lang.NullPointerException
                java.lang.String r0 = "null cannot be cast to non-null type java.lang.String"
                r12.<init>(r0)
                throw r12
            L6c:
                r3 = r0
            L6d:
                java.lang.Object r2 = r2.getValue()
                r1.put(r3, r2)
                goto L44
            L75:
                java.util.LinkedHashMap r12 = new java.util.LinkedHashMap
                r12.<init>()
                java.util.Map r12 = (java.util.Map) r12
                java.util.Set r0 = r1.entrySet()
                java.util.Iterator r0 = r0.iterator()
            L84:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto Laa
                java.lang.Object r1 = r0.next()
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                java.lang.Object r2 = r1.getKey()
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                boolean r2 = kotlin.text.StringsKt.isBlank(r2)
                r2 = r2 ^ 1
                if (r2 == 0) goto L84
                java.lang.Object r2 = r1.getKey()
                java.lang.Object r1 = r1.getValue()
                r12.put(r2, r1)
                goto L84
            Laa:
                io.ktor.http.HttpProtocolVersion$Companion r0 = io.ktor.http.HttpProtocolVersion.INSTANCE
                io.ktor.http.HttpProtocolVersion r8 = r0.getHTTP_1_1()
                io.ktor.http.HeadersImpl r0 = new io.ktor.http.HeadersImpl
                r0.<init>(r12)
                io.ktor.client.request.HttpResponseData r12 = new io.ktor.client.request.HttpResponseData
                io.ktor.util.date.GMTDate r6 = r3
                r7 = r0
                io.ktor.http.Headers r7 = (io.ktor.http.Headers) r7
                kotlin.coroutines.CoroutineContext r10 = r1
                r4 = r12
                r4.<init>(r5, r6, r7, r8, r9, r10)
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.engine.android.AndroidClientEngine.AnonymousClass2.invoke(java.net.HttpURLConnection):io.ktor.client.request.HttpResponseData");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(HttpRequestData httpRequestData, GMTDate gMTDate) {
            super(1);
            httpRequestData = httpRequestData;
            gMTDate = gMTDate;
        }
    }

    private final HttpURLConnection getProxyAwareConnection(String urlString) throws IOException {
        URLConnection uRLConnectionOpenConnection;
        URL url = new URL(urlString);
        Proxy proxy = getConfig().getProxy();
        if (proxy == null || (uRLConnectionOpenConnection = url.openConnection(proxy)) == null) {
            uRLConnectionOpenConnection = url.openConnection();
            Callback.openConnection(uRLConnectionOpenConnection);
            Intrinsics.checkNotNullExpressionValue(uRLConnectionOpenConnection, "");
        }
        if (uRLConnectionOpenConnection != null) {
            return (HttpURLConnection) uRLConnectionOpenConnection;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
    }

    /* JADX INFO: renamed from: io.ktor.client.engine.android.AndroidClientEngine$execute$1 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lio/ktor/client/request/HttpRequestData;", "data", "Lkotlin/coroutines/Continuation;", "Lio/ktor/client/request/HttpResponseData;", "continuation", "", "execute", "(Lio/ktor/client/request/HttpRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "execute", ColorUtilsCompanion = "AndroidClientEngine.kt", FlutterError = "io.ktor.client.engine.android.AndroidClientEngine", IsEnabledMessage = {0, 0, 1, 1, 1}, IsEnabledMessageCompanion = {38, 79, 83}, ToggleMessage = {"L$0", "L$1", "L$0", "L$1", "L$2"}, ToggleMessageCompanion = {"this", "data", "data", "callContext", "requestTime"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidClientEngine.this.execute(null, this);
        }

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }
    }

    @Override // io.ktor.client.engine.HttpClientEngineBase, io.ktor.client.engine.HttpClientEngine
    public final Set<HttpClientEngineCapability<?>> getSupportedCapabilities() {
        return this.supportedCapabilities;
    }

    @Override // io.ktor.client.engine.HttpClientEngine
    public final CoroutineDispatcher getDispatcher() {
        return (CoroutineDispatcher) this.dispatcher.getValue();
    }

    @Override // io.ktor.client.engine.HttpClientEngine
    public final AndroidEngineConfig getConfig() {
        return this.config;
    }
}
