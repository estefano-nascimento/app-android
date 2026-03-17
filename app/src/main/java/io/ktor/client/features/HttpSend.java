package io.ktor.client.features;

import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.utils.SharedCollectionsKt;
import io.ktor.util.AttributeKey;
import io.ktor.util.KtorExperimentalAPI;
import io.ktor.utils.io.NativeUtilsJvmKt;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@KtorExperimentalAPI
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\n\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001bB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JE\u0010\u000e\u001a\u00020\r23\u0010\f\u001a/\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006¢\u0006\u0002\b\u000bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJA\u0010\u000e\u001a\u00020\r2-\u0010\f\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010¢\u0006\u0002\b\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u0011RJ\u0010\u0013\u001a5\u00121\u0012/\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006¢\u0006\u0002\b\u000b0\u00128\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R+\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00028G@GX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/client/features/HttpSend;", "", "", "maxSendCount", "<init>", "(I)V", "Lkotlin/Function4;", "Lio/ktor/client/features/Sender;", "Lio/ktor/client/call/HttpClientCall;", "Lio/ktor/client/request/HttpRequestBuilder;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "block", "", "intercept", "(Lkotlin/jvm/functions/Function4;)V", "Lkotlin/Function3;", "(Lkotlin/jvm/functions/Function3;)V", "", "interceptors", "Ljava/util/List;", "<set-?>", "maxSendCount$delegate", "Lkotlin/properties/ReadWriteProperty;", "getMaxSendCount", "()I", "setMaxSendCount", "Feature", "DefaultSender"}, k = 1, mv = {1, 4, 1})
public final class HttpSend {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(HttpSend.class, "maxSendCount", "getMaxSendCount()I", 0))};

    /* JADX INFO: renamed from: Feature, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AttributeKey<HttpSend> key = new AttributeKey<>("HttpSend");
    private final List<Function4<Sender, HttpClientCall, HttpRequestBuilder, Continuation<? super HttpClientCall>, Object>> interceptors;

    /* JADX INFO: renamed from: maxSendCount$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty maxSendCount;

    public HttpSend(int i) {
        final Integer numValueOf = Integer.valueOf(i);
        this.maxSendCount = new ReadWriteProperty<Object, Integer>(numValueOf) { // from class: io.ktor.client.features.HttpSend$$special$$inlined$shared$1
            final /* synthetic */ Object $value;
            private Integer value;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$value = numValueOf;
                this.value = numValueOf;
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
        this.interceptors = SharedCollectionsKt.sharedList();
        NativeUtilsJvmKt.makeShared(this);
    }

    public /* synthetic */ HttpSend(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 20 : i);
    }

    public final void intercept(Function4<? super Sender, ? super HttpClientCall, ? super HttpRequestBuilder, ? super Continuation<? super HttpClientCall>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "");
        this.interceptors.add(block);
    }

    /* JADX INFO: renamed from: io.ktor.client.features.HttpSend$intercept$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/client/features/Sender;", "Lio/ktor/client/call/HttpClientCall;", "call", "Lio/ktor/client/request/HttpRequestBuilder;", "<anonymous parameter 1>", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "HttpSend.kt", FlutterError = "io.ktor.client.features.HttpSend$intercept$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {68}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function4<Sender, HttpClientCall, HttpRequestBuilder, Continuation<? super HttpClientCall>, Object> {
        final /* synthetic */ Function3 $block;
        private /* synthetic */ Object L$0;
        private /* synthetic */ Object L$1;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Sender sender = (Sender) this.L$0;
                HttpClientCall httpClientCall = (HttpClientCall) this.L$1;
                Function3 function3 = this.$block;
                this.L$0 = null;
                this.label = 1;
                obj = function3.invoke(sender, httpClientCall, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Sender sender, HttpClientCall httpClientCall, HttpRequestBuilder httpRequestBuilder, Continuation<? super HttpClientCall> continuation) {
            return ((AnonymousClass1) create(sender, httpClientCall, httpRequestBuilder, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Sender sender, HttpClientCall httpClientCall, HttpRequestBuilder httpRequestBuilder, Continuation<? super HttpClientCall> continuation) {
            Intrinsics.checkNotNullParameter(sender, "");
            Intrinsics.checkNotNullParameter(httpClientCall, "");
            Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
            Intrinsics.checkNotNullParameter(continuation, "");
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$block, continuation);
            anonymousClass1.L$0 = sender;
            anonymousClass1.L$1 = httpClientCall;
            return anonymousClass1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Function3 function3, Continuation continuation) {
            super(4, continuation);
            this.$block = function3;
        }
    }

    @Deprecated(message = "Intercept with one parameter is deprecated, use both call and request builder as parameters.")
    public final void intercept(Function3<? super Sender, ? super HttpClientCall, ? super Continuation<? super HttpClientCall>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "");
        this.interceptors.add(new AnonymousClass1(block, null));
    }

    /* JADX INFO: renamed from: io.ktor.client.features.HttpSend$Feature, reason: from kotlin metadata */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ(\u0010\u000e\u001a\u00020\u00022\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u000b¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00108\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014"}, d2 = {"Lio/ktor/client/features/HttpSend$Feature;", "Lio/ktor/client/features/HttpClientFeature;", "Lio/ktor/client/features/HttpSend;", "<init>", "()V", "feature", "Lio/ktor/client/HttpClient;", "scope", "", "install", "(Lio/ktor/client/features/HttpSend;Lio/ktor/client/HttpClient;)V", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", "prepare", "(Lkotlin/jvm/functions/Function1;)Lio/ktor/client/features/HttpSend;", "Lio/ktor/util/AttributeKey;", Constants.KEY, "Lio/ktor/util/AttributeKey;", "getKey", "()Lio/ktor/util/AttributeKey;"}, k = 1, mv = {1, 4, 1})
    public static final class Companion implements HttpClientFeature<HttpSend, HttpSend> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // io.ktor.client.features.HttpClientFeature
        public final AttributeKey<HttpSend> getKey() {
            return HttpSend.key;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.ktor.client.features.HttpClientFeature
        public final HttpSend prepare(Function1<? super HttpSend, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "");
            HttpSend httpSend = new HttpSend(0, 1, null);
            block.invoke(httpSend);
            return httpSend;
        }

        @Override // io.ktor.client.features.HttpClientFeature
        public final void install(HttpSend feature, HttpClient scope) {
            Intrinsics.checkNotNullParameter(feature, "");
            Intrinsics.checkNotNullParameter(scope, "");
            scope.getRequestPipeline().intercept(HttpRequestPipeline.INSTANCE.getSend(), new HttpSend$Feature$install$1(feature, scope, null));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0016\u0010\u0011\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/client/features/HttpSend$DefaultSender;", "Lio/ktor/client/features/Sender;", "", "maxSendCount", "Lio/ktor/client/HttpClient;", "client", "<init>", "(ILio/ktor/client/HttpClient;)V", "Lio/ktor/client/request/HttpRequestBuilder;", "requestBuilder", "Lio/ktor/client/call/HttpClientCall;", "execute", "(Lio/ktor/client/request/HttpRequestBuilder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/client/HttpClient;", "currentCall", "Lio/ktor/client/call/HttpClientCall;", "I", "sentCount"}, k = 1, mv = {1, 4, 1})
    static final class DefaultSender implements Sender {
        private final HttpClient client;
        private HttpClientCall currentCall;
        private final int maxSendCount;
        private int sentCount;

        public DefaultSender(int i, HttpClient httpClient) {
            Intrinsics.checkNotNullParameter(httpClient, "");
            this.maxSendCount = i;
            this.client = httpClient;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
        @Override // io.ktor.client.features.Sender
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object execute(io.ktor.client.request.HttpRequestBuilder r5, kotlin.coroutines.Continuation<? super io.ktor.client.call.HttpClientCall> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof io.ktor.client.features.HttpSend$DefaultSender$execute$1
                if (r0 == 0) goto L14
                r0 = r6
                io.ktor.client.features.HttpSend$DefaultSender$execute$1 r0 = (io.ktor.client.features.HttpSend$DefaultSender$execute$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L14
                int r6 = r0.label
                int r6 = r6 + r2
                r0.label = r6
                goto L19
            L14:
                io.ktor.client.features.HttpSend$DefaultSender$execute$1 r0 = new io.ktor.client.features.HttpSend$DefaultSender$execute$1
                r0.<init>(r4, r6)
            L19:
                java.lang.Object r6 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L36
                if (r2 != r3) goto L2e
                java.lang.Object r5 = r0.L$0
                io.ktor.client.features.HttpSend$DefaultSender r5 = (io.ktor.client.features.HttpSend.DefaultSender) r5
                kotlin.ResultKt.throwOnFailure(r6)
                goto L61
            L2e:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L36:
                kotlin.ResultKt.throwOnFailure(r6)
                io.ktor.client.call.HttpClientCall r6 = r4.currentCall
                if (r6 == 0) goto L42
                kotlinx.coroutines.CoroutineScope r6 = (kotlinx.coroutines.CoroutineScope) r6
                kotlinx.coroutines.CoroutineScopeKt.IsEnabledMessage(r6)
            L42:
                int r6 = r4.sentCount
                int r2 = r4.maxSendCount
                if (r6 >= r2) goto L89
                int r6 = r6 + r3
                r4.sentCount = r6
                io.ktor.client.HttpClient r6 = r4.client
                io.ktor.client.request.HttpSendPipeline r6 = r6.getSendPipeline()
                java.lang.Object r2 = r5.getBody()
                r0.L$0 = r4
                r0.label = r3
                java.lang.Object r6 = r6.execute(r5, r2, r0)
                if (r6 != r1) goto L60
                return r1
            L60:
                r5 = r4
            L61:
                boolean r0 = r6 instanceof io.ktor.client.call.HttpClientCall
                if (r0 == 0) goto L67
                r0 = r6
                goto L68
            L67:
                r0 = 0
            L68:
                io.ktor.client.call.HttpClientCall r0 = (io.ktor.client.call.HttpClientCall) r0
                if (r0 == 0) goto L6f
                r5.currentCall = r0
                return r0
            L6f:
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r0 = "Failed to execute send pipeline. Expected to got [HttpClientCall], but received "
                r5.<init>(r0)
                r5.append(r6)
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r5 = r5.toString()
                java.lang.String r5 = r5.toString()
                r6.<init>(r5)
                java.lang.Throwable r6 = (java.lang.Throwable) r6
                throw r6
            L89:
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r6 = "Max send count "
                r5.<init>(r6)
                int r6 = r4.maxSendCount
                r5.append(r6)
                java.lang.String r6 = " exceeded"
                r5.append(r6)
                io.ktor.client.features.SendCountExceedException r6 = new io.ktor.client.features.SendCountExceedException
                java.lang.String r5 = r5.toString()
                r6.<init>(r5)
                java.lang.Throwable r6 = (java.lang.Throwable) r6
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.features.HttpSend.DefaultSender.execute(io.ktor.client.request.HttpRequestBuilder, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public final void setMaxSendCount(int i) {
        this.maxSendCount.setValue(this, $$delegatedProperties[0], Integer.valueOf(i));
    }

    public final int getMaxSendCount() {
        return ((Number) this.maxSendCount.getValue(this, $$delegatedProperties[0])).intValue();
    }

    public HttpSend() {
        this(0, 1, null);
    }
}
