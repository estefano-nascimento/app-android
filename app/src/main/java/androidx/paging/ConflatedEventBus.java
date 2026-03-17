package androidx.paging;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\u0005R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR(\u0010\u0011\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000e0\r8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010"}, d2 = {"Landroidx/paging/ConflatedEventBus;", "", "T", "p0", "<init>", "(Ljava/lang/Object;)V", "", "ColorUtilsCompanion", "Lkotlinx/coroutines/flow/Flow;", "IsEnabledMessage", "Lkotlinx/coroutines/flow/Flow;", "FlutterError", "()Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlin/Pair;", "", "Lkotlinx/coroutines/flow/MutableStateFlow;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 4, 2})
public final class ConflatedEventBus<T> {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableStateFlow<Pair<Integer, T>> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Flow<T> ColorUtilsCompanion;

    private ConflatedEventBus(T t) {
        MutableStateFlow<Pair<Integer, T>> mutableStateFlowIsEnabledMessage = StateFlowKt.IsEnabledMessage(new Pair(Integer.MIN_VALUE, t));
        this.IsEnabledMessageCompanion = mutableStateFlowIsEnabledMessage;
        final MutableStateFlow<Pair<Integer, T>> mutableStateFlow = mutableStateFlowIsEnabledMessage;
        this.ColorUtilsCompanion = new Flow<T>() { // from class: androidx.paging.ConflatedEventBus$$special$$inlined$mapNotNull$1

            /* JADX INFO: renamed from: androidx.paging.ConflatedEventBus$$special$$inlined$mapNotNull$1$2, reason: invalid class name */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¸\u0006\u0006"}, d2 = {"Lkotlinx/coroutines/flow/FlowKt__CollectKt$collect$3;", "Lkotlinx/coroutines/flow/FlowCollector;", "p0", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2"}, k = 1, mv = {1, 4, 2})
            public static final class AnonymousClass2 implements FlowCollector<Pair<? extends Integer, ? extends T>> {
                final /* synthetic */ ConflatedEventBus$$special$$inlined$mapNotNull$1 ColorUtilsCompanion;
                final /* synthetic */ FlowCollector IsEnabledMessage;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof androidx.paging.ConflatedEventBus$$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L14
                        r0 = r6
                        androidx.paging.ConflatedEventBus$$special$$inlined$mapNotNull$1$2$1 r0 = (androidx.paging.ConflatedEventBus$$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.IsEnabledMessageCompanion
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r1 = r1 & r2
                        if (r1 == 0) goto L14
                        int r6 = r0.IsEnabledMessageCompanion
                        int r6 = r6 + r2
                        r0.IsEnabledMessageCompanion = r6
                        goto L19
                    L14:
                        androidx.paging.ConflatedEventBus$$special$$inlined$mapNotNull$1$2$1 r0 = new androidx.paging.ConflatedEventBus$$special$$inlined$mapNotNull$1$2$1
                        r0.<init>(r6)
                    L19:
                        java.lang.Object r6 = r0.IsEnabledMessage
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.IsEnabledMessageCompanion
                        r3 = 1
                        if (r2 == 0) goto L32
                        if (r2 != r3) goto L2a
                        kotlin.ResultKt.throwOnFailure(r6)
                        goto L4b
                    L2a:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L32:
                        kotlin.ResultKt.throwOnFailure(r6)
                        kotlinx.coroutines.flow.FlowCollector r6 = r4.IsEnabledMessage
                        r2 = r0
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        kotlin.Pair r5 = (kotlin.Pair) r5
                        java.lang.Object r5 = r5.getSecond()
                        if (r5 == 0) goto L4e
                        r0.IsEnabledMessageCompanion = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L4b
                        return r1
                    L4b:
                        kotlin.Unit r5 = kotlin.Unit.INSTANCE
                        goto L50
                    L4e:
                        kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    L50:
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.paging.ConflatedEventBus$$special$$inlined$mapNotNull$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }

                public AnonymousClass2(FlowCollector flowCollector, ConflatedEventBus$$special$$inlined$mapNotNull$1 conflatedEventBus$$special$$inlined$mapNotNull$1) {
                    this.IsEnabledMessage = flowCollector;
                    this.ColorUtilsCompanion = conflatedEventBus$$special$$inlined$mapNotNull$1;
                }

                /* JADX INFO: renamed from: androidx.paging.ConflatedEventBus$$special$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                @Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096@¨\u0006\u0006"}, d2 = {"T", "value", "Lkotlin/coroutines/Continuation;", "", "continuation", "", "kotlinx/coroutines/flow/FlowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2$1", "emit"}, k = 3, mv = {1, 4, 2})
                @DebugMetadata(ColorUtils = "emit", ColorUtilsCompanion = "ConflatedEventBus.kt", FlutterError = "androidx.paging.ConflatedEventBus$$special$$inlined$mapNotNull$1$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {136}, ToggleMessage = {}, ToggleMessageCompanion = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    /* synthetic */ Object IsEnabledMessage;
                    int IsEnabledMessageCompanion;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.IsEnabledMessage = obj;
                        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = mutableStateFlow.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public /* synthetic */ ConflatedEventBus(Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : obj);
    }

    public final void ColorUtilsCompanion(T p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(new Pair<>(Integer.valueOf(this.IsEnabledMessageCompanion.ColorUtilsCompanion().getFirst().intValue() + 1), p0));
    }

    public final Flow<T> FlutterError() {
        return this.ColorUtilsCompanion;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ConflatedEventBus() {
        DefaultConstructorMarker defaultConstructorMarker = null;
        this(defaultConstructorMarker, 1, defaultConstructorMarker);
    }
}
