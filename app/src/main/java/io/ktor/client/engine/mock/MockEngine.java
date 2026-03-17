package io.ktor.client.engine.mock;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import io.ktor.client.engine.HttpClientEngine;
import io.ktor.client.engine.HttpClientEngineBase;
import io.ktor.client.engine.HttpClientEngineFactory;
import io.ktor.client.features.HttpTimeout;
import io.ktor.client.request.HttpRequestData;
import io.ktor.client.request.HttpResponseData;
import io.ktor.util.Lock;
import io.ktor.util.collections.ConcurrentList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 52\u00020\u0001:\u00015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0019\u001a\u00020\u00188\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR+\u0010%\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d8C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020&8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0)8G¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000b0)8G¢\u0006\u0006\u001a\u0004\b-\u0010+R \u00101\u001a\b\u0012\u0004\u0012\u0002000/8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/client/engine/mock/MockEngine;", "Lio/ktor/client/engine/HttpClientEngineBase;", "Lio/ktor/client/engine/mock/MockEngineConfig;", ConfigurationDownloader.CONFIG_CACHE_NAME, "<init>", "(Lio/ktor/client/engine/mock/MockEngineConfig;)V", "", "close", "()V", "Lio/ktor/client/request/HttpRequestData;", "data", "Lio/ktor/client/request/HttpResponseData;", "execute", "(Lio/ktor/client/request/HttpRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "_requestsHistory", "Ljava/util/List;", "_responseHistory", "Lio/ktor/client/engine/mock/MockEngineConfig;", "getConfig", "()Lio/ktor/client/engine/mock/MockEngineConfig;", "Lkotlinx/coroutines/CompletableJob;", "contextState", "Lkotlinx/coroutines/CompletableJob;", "Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "getDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "", "<set-?>", "invocationCount$delegate", "Lkotlin/properties/ReadWriteProperty;", "getInvocationCount", "()I", "setInvocationCount", "(I)V", "invocationCount", "Lio/ktor/util/Lock;", "mutex", "Lio/ktor/util/Lock;", "", "getRequestHistory", "()Ljava/util/List;", "requestHistory", "getResponseHistory", "responseHistory", "", "Lio/ktor/client/features/HttpTimeout$Feature;", "supportedCapabilities", "Ljava/util/Set;", "getSupportedCapabilities", "()Ljava/util/Set;", "Companion"}, k = 1, mv = {1, 4, 1})
public final class MockEngine extends HttpClientEngineBase {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(MockEngine.class, "invocationCount", "getInvocationCount()I", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<HttpRequestData> _requestsHistory;
    private final List<HttpResponseData> _responseHistory;
    private final MockEngineConfig config;
    private final CompletableJob contextState;
    private final CoroutineDispatcher dispatcher;

    /* JADX INFO: renamed from: invocationCount$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty invocationCount;
    private final Lock mutex;
    private final Set<HttpTimeout.Companion> supportedCapabilities;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MockEngine(MockEngineConfig mockEngineConfig) {
        super("ktor-mock");
        Intrinsics.checkNotNullParameter(mockEngineConfig, "");
        this.config = mockEngineConfig;
        this.dispatcher = Dispatchers.ColorUtils();
        this.supportedCapabilities = SetsKt.setOf(HttpTimeout.INSTANCE);
        this.mutex = new Lock();
        this.contextState = JobKt__JobKt.IsEnabledMessage$default(null, 1, null);
        this._requestsHistory = new ConcurrentList();
        this._responseHistory = new ConcurrentList();
        final int i = 0;
        this.invocationCount = new ReadWriteProperty<Object, Integer>(i) { // from class: io.ktor.client.engine.mock.MockEngine$$special$$inlined$shared$1
            final /* synthetic */ Object $value;
            private Integer value;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$value = i;
                this.value = i;
            }

            @Override // kotlin.properties.ReadWriteProperty
            public final void setValue(Object thisRef, KProperty<?> property, Integer value) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                this.value = value;
            }

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public final Integer getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                return this.value;
            }
        };
        if (getConfig().getRequestHandlers().size() <= 0) {
            throw new IllegalStateException("No request handler provided in [MockEngineConfig], please provide at least one.".toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // io.ktor.client.engine.HttpClientEngine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object execute(io.ktor.client.request.HttpRequestData r9, kotlin.coroutines.Continuation<? super io.ktor.client.request.HttpResponseData> r10) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.engine.mock.MockEngine.execute(io.ktor.client.request.HttpRequestData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // io.ktor.client.engine.HttpClientEngineBase, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        super.close();
        CoroutineContext.Element element = getCoroutineContext().get(Job.FlutterError);
        Intrinsics.checkNotNull(element);
        ((Job) element).invokeOnCompletion(new Function1<Throwable, Unit>() { // from class: io.ktor.client.engine.mock.MockEngine.close.1
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                MockEngine.this.contextState.IsEnabledMessage();
            }

            {
                super(1);
            }
        });
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J(\u0010\n\u001a\u00020\t2\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJB\u0010\u0014\u001a\u00020\u00132-\u0010\u0012\u001a)\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00110\f¢\u0006\u0002\b\u0007H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/client/engine/mock/MockEngine$Companion;", "Lio/ktor/client/engine/HttpClientEngineFactory;", "Lio/ktor/client/engine/mock/MockEngineConfig;", "<init>", "()V", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "block", "Lio/ktor/client/engine/HttpClientEngine;", "create", "(Lkotlin/jvm/functions/Function1;)Lio/ktor/client/engine/HttpClientEngine;", "Lkotlin/Function3;", "Lio/ktor/client/engine/mock/MockRequestHandleScope;", "Lio/ktor/client/request/HttpRequestData;", "Lkotlin/coroutines/Continuation;", "Lio/ktor/client/request/HttpResponseData;", "", "handler", "Lio/ktor/client/engine/mock/MockEngine;", "invoke", "(Lkotlin/jvm/functions/Function3;)Lio/ktor/client/engine/mock/MockEngine;"}, k = 1, mv = {1, 4, 1})
    public static final class Companion implements HttpClientEngineFactory<MockEngineConfig> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // io.ktor.client.engine.HttpClientEngineFactory
        public final HttpClientEngine create(Function1<? super MockEngineConfig, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "");
            MockEngineConfig mockEngineConfig = new MockEngineConfig();
            block.invoke(mockEngineConfig);
            return new MockEngine(mockEngineConfig);
        }

        public final MockEngine invoke(Function3<? super MockRequestHandleScope, ? super HttpRequestData, ? super Continuation<? super HttpResponseData>, ? extends Object> handler) {
            Intrinsics.checkNotNullParameter(handler, "");
            MockEngineConfig mockEngineConfig = new MockEngineConfig();
            mockEngineConfig.getRequestHandlers().add(handler);
            Unit unit = Unit.INSTANCE;
            return new MockEngine(mockEngineConfig);
        }
    }

    @Override // io.ktor.client.engine.HttpClientEngineBase, io.ktor.client.engine.HttpClientEngine
    public final Set<HttpTimeout.Companion> getSupportedCapabilities() {
        return this.supportedCapabilities;
    }

    public final List<HttpResponseData> getResponseHistory() {
        return this._responseHistory;
    }

    public final List<HttpRequestData> getRequestHistory() {
        return this._requestsHistory;
    }

    @Override // io.ktor.client.engine.HttpClientEngine
    public final CoroutineDispatcher getDispatcher() {
        return this.dispatcher;
    }

    @Override // io.ktor.client.engine.HttpClientEngine
    public final MockEngineConfig getConfig() {
        return this.config;
    }

    /* JADX INFO: renamed from: io.ktor.client.engine.mock.MockEngine$execute$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lio/ktor/client/request/HttpRequestData;", "data", "Lkotlin/coroutines/Continuation;", "Lio/ktor/client/request/HttpResponseData;", "continuation", "", "execute", "(Lio/ktor/client/request/HttpRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "execute", ColorUtilsCompanion = "MockEngine.kt", FlutterError = "io.ktor.client.engine.mock.MockEngine", IsEnabledMessage = {0, 0, 1, 1}, IsEnabledMessageCompanion = {46, 60}, ToggleMessage = {"L$0", "L$1", "L$0", "L$1"}, ToggleMessageCompanion = {"this", "data", "this", "data"})
    static final class C03981 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MockEngine.this.execute(null, this);
        }

        C03981(Continuation continuation) {
            super(continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setInvocationCount(int i) {
        this.invocationCount.setValue(this, $$delegatedProperties[0], Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getInvocationCount() {
        return ((Number) this.invocationCount.getValue(this, $$delegatedProperties[0])).intValue();
    }
}
