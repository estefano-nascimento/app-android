package kotlinx.coroutines.flow.internal;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H¤@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H$¢\u0006\u0004\b\f\u0010\u0015J\u0017\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0006\u0010\u0004\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u0013\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\rR\u0011\u0010\u0017\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b\f\u0010\u001fR\u0011\u0010\u0013\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b \u0010!R\u0011\u0010\f\u001a\u00020\u00078\u0006¢\u0006\u0006\n\u0004\b\u0019\u0010\"\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/coroutines/flow/internal/ChannelFlow;", "T", "Lkotlinx/coroutines/flow/internal/FusibleFlow;", "Lkotlin/coroutines/CoroutineContext;", "p0", "", "p1", "Lkotlinx/coroutines/channels/BufferOverflow;", "p2", "<init>", "(Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/BufferOverflow;)V", "", "IsEnabledMessageCompanion", "()Ljava/lang/String;", "Lkotlinx/coroutines/flow/FlowCollector;", "", "collect", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/ProducerScope;", "FlutterError", "(Lkotlinx/coroutines/channels/ProducerScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/BufferOverflow;)Lkotlinx/coroutines/flow/internal/ChannelFlow;", "Lkotlinx/coroutines/flow/Flow;", "IsEnabledMessage", "()Lkotlinx/coroutines/flow/Flow;", "ColorUtilsCompanion", "(Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/BufferOverflow;)Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "(Lkotlinx/coroutines/CoroutineScope;)Lkotlinx/coroutines/channels/ReceiveChannel;", "toString", "I", "ColorUtils", "Lkotlin/coroutines/CoroutineContext;", "Lkotlinx/coroutines/channels/BufferOverflow;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class ChannelFlow<T> implements FusibleFlow<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final CoroutineContext FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final BufferOverflow IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final int IsEnabledMessage;

    protected abstract Object FlutterError(ProducerScope<? super T> producerScope, Continuation<? super Unit> continuation);

    public Flow<T> IsEnabledMessage() {
        return null;
    }

    protected String IsEnabledMessageCompanion() {
        return null;
    }

    protected abstract ChannelFlow<T> IsEnabledMessageCompanion(CoroutineContext p0, int p1, BufferOverflow p2);

    public ChannelFlow(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        this.FlutterError = coroutineContext;
        this.IsEnabledMessage = i;
        this.IsEnabledMessageCompanion = bufferOverflow;
        if (DebugKt.IsEnabledMessage() && i == -1) {
            throw new AssertionError();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0051 A[PHI: r4
      0x0051: PHI (r4v4 int) = (r4v2 int), (r4v2 int), (r4v8 int) binds: [B:13:0x001f, B:17:0x0025, B:33:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlinx.coroutines.flow.internal.FusibleFlow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlinx.coroutines.flow.Flow<T> ColorUtilsCompanion(kotlin.coroutines.CoroutineContext r2, int r3, kotlinx.coroutines.channels.BufferOverflow r4) {
        /*
            r1 = this;
            boolean r0 = kotlinx.coroutines.DebugKt.IsEnabledMessage()
            if (r0 == 0) goto L10
            r0 = -1
            if (r3 == r0) goto La
            goto L10
        La:
            java.lang.AssertionError r2 = new java.lang.AssertionError
            r2.<init>()
            throw r2
        L10:
            kotlin.coroutines.CoroutineContext r0 = r1.FlutterError
            kotlin.coroutines.CoroutineContext r2 = r2.plus(r0)
            kotlinx.coroutines.channels.BufferOverflow r0 = kotlinx.coroutines.channels.BufferOverflow.SUSPEND
            if (r4 != r0) goto L54
            int r4 = r1.IsEnabledMessage
            r0 = -3
            if (r4 == r0) goto L52
            if (r3 != r0) goto L22
            goto L51
        L22:
            r0 = -2
            if (r4 == r0) goto L52
            if (r3 != r0) goto L28
            goto L51
        L28:
            boolean r4 = kotlinx.coroutines.DebugKt.IsEnabledMessage()
            if (r4 == 0) goto L39
            int r4 = r1.IsEnabledMessage
            if (r4 < 0) goto L33
            goto L39
        L33:
            java.lang.AssertionError r2 = new java.lang.AssertionError
            r2.<init>()
            throw r2
        L39:
            boolean r4 = kotlinx.coroutines.DebugKt.IsEnabledMessage()
            if (r4 == 0) goto L48
            if (r3 < 0) goto L42
            goto L48
        L42:
            java.lang.AssertionError r2 = new java.lang.AssertionError
            r2.<init>()
            throw r2
        L48:
            int r4 = r1.IsEnabledMessage
            int r4 = r4 + r3
            if (r4 >= 0) goto L51
            r3 = 2147483647(0x7fffffff, float:NaN)
            goto L52
        L51:
            r3 = r4
        L52:
            kotlinx.coroutines.channels.BufferOverflow r4 = r1.IsEnabledMessageCompanion
        L54:
            kotlin.coroutines.CoroutineContext r0 = r1.FlutterError
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L68
            int r0 = r1.IsEnabledMessage
            if (r3 != r0) goto L68
            kotlinx.coroutines.channels.BufferOverflow r0 = r1.IsEnabledMessageCompanion
            if (r4 != r0) goto L68
            r2 = r1
            kotlinx.coroutines.flow.Flow r2 = (kotlinx.coroutines.flow.Flow) r2
            return r2
        L68:
            kotlinx.coroutines.flow.internal.ChannelFlow r2 = r1.IsEnabledMessageCompanion(r2, r3, r4)
            kotlinx.coroutines.flow.Flow r2 = (kotlinx.coroutines.flow.Flow) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.ChannelFlow.ColorUtilsCompanion(kotlin.coroutines.CoroutineContext, int, kotlinx.coroutines.channels.BufferOverflow):kotlinx.coroutines.flow.Flow");
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.ChannelFlow$collect$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "ChannelFlow.kt", FlutterError = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {123}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ColorUtils;
        final /* synthetic */ ChannelFlow<T> FlutterError;
        private /* synthetic */ Object IsEnabledMessage;
        final /* synthetic */ FlowCollector<T> IsEnabledMessageCompanion;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ColorUtils;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.IsEnabledMessage;
                this.ColorUtils = 1;
                if (FlowKt.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.FlutterError.FlutterError(coroutineScope), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.IsEnabledMessageCompanion, this.FlutterError, continuation);
            anonymousClass2.IsEnabledMessage = obj;
            return anonymousClass2;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(FlowCollector<? super T> flowCollector, ChannelFlow<T> channelFlow, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.IsEnabledMessageCompanion = flowCollector;
            this.FlutterError = channelFlow;
        }
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (strIsEnabledMessageCompanion != null) {
            arrayList.add(strIsEnabledMessageCompanion);
        }
        if (this.FlutterError != EmptyCoroutineContext.INSTANCE) {
            StringBuilder sb = new StringBuilder("context=");
            sb.append(this.FlutterError);
            arrayList.add(sb.toString());
        }
        if (this.IsEnabledMessage != -3) {
            StringBuilder sb2 = new StringBuilder("capacity=");
            sb2.append(this.IsEnabledMessage);
            arrayList.add(sb2.toString());
        }
        if (this.IsEnabledMessageCompanion != BufferOverflow.SUSPEND) {
            StringBuilder sb3 = new StringBuilder("onBufferOverflow=");
            sb3.append(this.IsEnabledMessageCompanion);
            arrayList.add(sb3.toString());
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(DebugStringsKt.FlutterError(this));
        sb4.append('[');
        sb4.append(CollectionsKt.joinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null));
        sb4.append(']');
        return sb4.toString();
    }

    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
        Object objIsEnabledMessageCompanion = CoroutineScopeKt.IsEnabledMessageCompanion(new AnonymousClass2(flowCollector, this, null), continuation);
        return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
    }

    public ReceiveChannel<T> FlutterError(CoroutineScope p0) {
        CoroutineContext coroutineContext = this.FlutterError;
        int i = this.IsEnabledMessage;
        if (i == -3) {
            i = -2;
        }
        return ProduceKt.ColorUtilsCompanion(p0, coroutineContext, i, this.IsEnabledMessageCompanion, CoroutineStart.ATOMIC, null, new ChannelFlow$collectToFun$1(this, null));
    }
}
