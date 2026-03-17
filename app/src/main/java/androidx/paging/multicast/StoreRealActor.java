package androidx.paging.multicast;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b \u0018\u0000 \u0016*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0016B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\b\u001a\u00020\u0007H\u0086@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00028\u0000H¦@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\nJ\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u000bJ\u001b\u0010\f\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00028\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\nR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\f\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/paging/multicast/StoreRealActor;", "T", "", "Lkotlinx/coroutines/CoroutineScope;", "p0", "<init>", "(Lkotlinx/coroutines/CoroutineScope;)V", "", "IsEnabledMessageCompanion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "()V", "ColorUtils", "Lkotlinx/coroutines/CompletableDeferred;", "ColorUtilsCompanion", "Lkotlinx/coroutines/CompletableDeferred;", "FlutterError", "Ljava/util/concurrent/atomic/AtomicBoolean;", "IsEnabledMessage", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lkotlinx/coroutines/channels/Channel;", "Lkotlinx/coroutines/channels/Channel;", "Companion"}, k = 1, mv = {1, 4, 2})
public abstract class StoreRealActor<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Object IsEnabledMessageCompanion = new Object();

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CompletableDeferred<Unit> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final Channel<Object> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AtomicBoolean ColorUtils;

    public abstract Object IsEnabledMessageCompanion(T t, Continuation<? super Unit> continuation);

    public void IsEnabledMessageCompanion() {
    }

    public StoreRealActor(CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        Channel<Object> channelColorUtilsCompanion = ChannelKt.ColorUtilsCompanion(0, null, 6);
        this.IsEnabledMessage = channelColorUtilsCompanion;
        this.FlutterError = CompletableDeferredKt.IsEnabledMessageCompanion();
        this.ColorUtils = new AtomicBoolean(false);
        FlowKt.IsEnabledMessage(FlowKt.ColorUtilsCompanion(FlowKt.IsEnabledMessage(FlowKt.IsEnabledMessage((ReceiveChannel) channelColorUtilsCompanion), (Function2) new AnonymousClass1(null)), (Function3) new AnonymousClass2(null)), coroutineScope);
    }

    public static final /* synthetic */ void IsEnabledMessage(StoreRealActor storeRealActor) {
        if (storeRealActor.ColorUtils.compareAndSet(false, true)) {
            try {
                storeRealActor.IsEnabledMessageCompanion();
            } finally {
                storeRealActor.IsEnabledMessage.ColorUtilsCompanion((Throwable) null);
                storeRealActor.FlutterError.ColorUtilsCompanion(Unit.INSTANCE);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.paging.multicast.StoreRealActor$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "p0", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "StoreRealActor.kt", FlutterError = "androidx.paging.multicast.StoreRealActor$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {45}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<Object, Continuation<? super Unit>, Object> {
        int ColorUtils;
        private /* synthetic */ Object ColorUtilsCompanion;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ColorUtils;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = this.ColorUtilsCompanion;
                Companion companion = StoreRealActor.INSTANCE;
                if (obj2 == Companion.ColorUtilsCompanion()) {
                    StoreRealActor.IsEnabledMessage(StoreRealActor.this);
                } else {
                    StoreRealActor storeRealActor = StoreRealActor.this;
                    this.ColorUtils = 1;
                    if (storeRealActor.IsEnabledMessageCompanion(obj2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.checkNotNullParameter(continuation, "");
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.ColorUtilsCompanion = obj;
            return anonymousClass1;
        }

        AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }
    }

    /* JADX INFO: renamed from: androidx.paging.multicast.StoreRealActor$2, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "Lkotlinx/coroutines/flow/FlowCollector;", "", "", "p0", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "StoreRealActor.kt", FlutterError = "androidx.paging.multicast.StoreRealActor$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super Object>, Throwable, Continuation<? super Unit>, Object> {
        int IsEnabledMessage;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.IsEnabledMessage != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            StoreRealActor.IsEnabledMessage(StoreRealActor.this);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super Object> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            Continuation<? super Unit> continuation2 = continuation;
            Intrinsics.checkNotNullParameter(flowCollector, "");
            Intrinsics.checkNotNullParameter(continuation2, "");
            return new AnonymousClass2(continuation2).invokeSuspend(Unit.INSTANCE);
        }

        AnonymousClass2(Continuation continuation) {
            super(3, continuation);
        }
    }

    public final Object ColorUtils(T t, Continuation<? super Unit> continuation) {
        Object objIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage(t, continuation);
        return objIsEnabledMessage == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessage : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessageCompanion(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof androidx.paging.multicast.StoreRealActor$close$1
            if (r0 == 0) goto L14
            r0 = r6
            androidx.paging.multicast.StoreRealActor$close$1 r0 = (androidx.paging.multicast.StoreRealActor$close$1) r0
            int r1 = r0.IsEnabledMessage
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.IsEnabledMessage
            int r6 = r6 + r2
            r0.IsEnabledMessage = r6
            goto L19
        L14:
            androidx.paging.multicast.StoreRealActor$close$1 r0 = new androidx.paging.multicast.StoreRealActor$close$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.ColorUtils
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessage
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5e
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L35:
            java.lang.Object r2 = r0.FlutterError
            androidx.paging.multicast.StoreRealActor r2 = (androidx.paging.multicast.StoreRealActor) r2
            kotlin.ResultKt.throwOnFailure(r6)
            goto L50
        L3d:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.channels.Channel<java.lang.Object> r6 = r5.IsEnabledMessage
            java.lang.Object r2 = androidx.paging.multicast.StoreRealActor.IsEnabledMessageCompanion
            r0.FlutterError = r5
            r0.IsEnabledMessage = r4
            java.lang.Object r6 = r6.IsEnabledMessage(r2, r0)
            if (r6 != r1) goto L4f
            return r1
        L4f:
            r2 = r5
        L50:
            kotlinx.coroutines.CompletableDeferred<kotlin.Unit> r6 = r2.FlutterError
            r2 = 0
            r0.FlutterError = r2
            r0.IsEnabledMessage = r3
            java.lang.Object r6 = r6.IsEnabledMessageCompanion(r0)
            if (r6 != r1) goto L5e
            return r1
        L5e:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.multicast.StoreRealActor.IsEnabledMessageCompanion(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0006\u001a\u00020\u00018\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/paging/multicast/StoreRealActor$Companion;", "", "<init>", "()V", "IsEnabledMessageCompanion", "Ljava/lang/Object;", "ColorUtilsCompanion", "()Ljava/lang/Object;"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static Object ColorUtilsCompanion() {
            return StoreRealActor.IsEnabledMessageCompanion;
        }
    }
}
