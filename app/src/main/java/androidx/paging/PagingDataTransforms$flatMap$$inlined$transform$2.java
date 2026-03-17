package androidx.paging;

import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¸\u0006\u0007"}, d2 = {"Lkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1;", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/FlowCollector;", "p0", "", "collect", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidx/paging/PagingDataTransforms$transform$$inlined$map$5"}, k = 1, mv = {1, 4, 2})
public final class PagingDataTransforms$flatMap$$inlined$transform$2<R> implements Flow<PageEvent<R>> {
    final /* synthetic */ Executor ColorUtils;
    final /* synthetic */ Function1 FlutterError;
    final /* synthetic */ Flow IsEnabledMessageCompanion;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$2$2, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¸\u0006\u0006"}, d2 = {"Lkotlinx/coroutines/flow/FlowKt__CollectKt$collect$3;", "Lkotlinx/coroutines/flow/FlowCollector;", "p0", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidx/paging/PagingDataTransforms$transform$$inlined$map$5$2"}, k = 1, mv = {1, 4, 2})
    public static final class AnonymousClass2<T> implements FlowCollector<PageEvent<T>> {
        final /* synthetic */ PagingDataTransforms$flatMap$$inlined$transform$2 FlutterError;
        final /* synthetic */ FlowCollector IsEnabledMessage;

        public AnonymousClass2(FlowCollector flowCollector, PagingDataTransforms$flatMap$$inlined$transform$2 pagingDataTransforms$flatMap$$inlined$transform$2) {
            this.IsEnabledMessage = flowCollector;
            this.FlutterError = pagingDataTransforms$flatMap$$inlined$transform$2;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$2.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L14
                r0 = r10
                androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$2$2$1 r0 = (androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$2.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.IsEnabledMessage
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L14
                int r10 = r0.IsEnabledMessage
                int r10 = r10 + r2
                r0.IsEnabledMessage = r10
                goto L19
            L14:
                androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$2$2$1 r0 = new androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$2$2$1
                r0.<init>(r10)
            L19:
                java.lang.Object r10 = r0.FlutterError
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.IsEnabledMessage
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L3e
                if (r2 == r4) goto L36
                if (r2 != r3) goto L2e
                kotlin.ResultKt.throwOnFailure(r10)
                goto L72
            L2e:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L36:
                java.lang.Object r9 = r0.IsEnabledMessageCompanion
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                kotlin.ResultKt.throwOnFailure(r10)
                goto L67
            L3e:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r10 = r8.IsEnabledMessage
                androidx.paging.PageEvent r9 = (androidx.paging.PageEvent) r9
                r2 = r0
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$2 r2 = r8.FlutterError
                java.util.concurrent.Executor r2 = r2.ColorUtils
                kotlinx.coroutines.CoroutineDispatcher r2 = kotlinx.coroutines.ExecutorsKt.IsEnabledMessageCompanion(r2)
                kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
                androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$2$2$lambda$1 r6 = new androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$2$2$lambda$1
                r6.<init>(r9, r5, r8)
                kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
                r0.IsEnabledMessageCompanion = r10
                r0.IsEnabledMessage = r4
                java.lang.Object r9 = kotlinx.coroutines.BuildersKt.IsEnabledMessageCompanion(r2, r6, r0)
                if (r9 != r1) goto L64
                return r1
            L64:
                r7 = r10
                r10 = r9
                r9 = r7
            L67:
                r0.IsEnabledMessageCompanion = r5
                r0.IsEnabledMessage = r3
                java.lang.Object r9 = r9.emit(r10, r0)
                if (r9 != r1) goto L72
                return r1
            L72:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX INFO: renamed from: androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$2$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096@¨\u0006\u0006"}, d2 = {"T", "value", "Lkotlin/coroutines/Continuation;", "", "continuation", "", "androidx/paging/PagingDataTransforms$transform$$inlined$map$5$2$1", "emit"}, k = 3, mv = {1, 4, 2})
        @DebugMetadata(ColorUtils = "emit", ColorUtilsCompanion = "PagingDataTransforms.kt", FlutterError = "androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$2$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {136, 136}, ToggleMessage = {}, ToggleMessageCompanion = {})
        public static final class AnonymousClass1 extends ContinuationImpl {
            /* synthetic */ Object FlutterError;
            int IsEnabledMessage;
            Object IsEnabledMessageCompanion;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.FlutterError = obj;
                this.IsEnabledMessage |= Integer.MIN_VALUE;
                return AnonymousClass2.this.emit(null, this);
            }

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Object objCollect = this.IsEnabledMessageCompanion.collect(new AnonymousClass2(flowCollector, this), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
