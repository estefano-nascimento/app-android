package androidx.paging;

import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¸\u0006\u0007"}, d2 = {"Lkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1;", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/FlowCollector;", "p0", "", "collect", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1"}, k = 1, mv = {1, 4, 2})
public final class PagingDataTransforms$transform$$inlined$map$1<R> implements Flow<PageEvent<R>> {
    final /* synthetic */ Flow FlutterError;
    final /* synthetic */ Function2 IsEnabledMessageCompanion;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.paging.PagingDataTransforms$transform$$inlined$map$1$2, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¸\u0006\u0006"}, d2 = {"Lkotlinx/coroutines/flow/FlowKt__CollectKt$collect$3;", "Lkotlinx/coroutines/flow/FlowCollector;", "p0", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 1, mv = {1, 4, 2})
    public static final class AnonymousClass2<T> implements FlowCollector<PageEvent<T>> {
        final /* synthetic */ FlowCollector ColorUtils;
        final /* synthetic */ PagingDataTransforms$transform$$inlined$map$1 IsEnabledMessageCompanion;

        /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof androidx.paging.PagingDataTransforms$transform$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L14
                r0 = r8
                androidx.paging.PagingDataTransforms$transform$$inlined$map$1$2$1 r0 = (androidx.paging.PagingDataTransforms$transform$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.IsEnabledMessageCompanion
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L14
                int r8 = r0.IsEnabledMessageCompanion
                int r8 = r8 + r2
                r0.IsEnabledMessageCompanion = r8
                goto L19
            L14:
                androidx.paging.PagingDataTransforms$transform$$inlined$map$1$2$1 r0 = new androidx.paging.PagingDataTransforms$transform$$inlined$map$1$2$1
                r0.<init>(r8)
            L19:
                java.lang.Object r8 = r0.ColorUtilsCompanion
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.IsEnabledMessageCompanion
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L3d
                if (r2 == r4) goto L35
                if (r2 != r3) goto L2d
                kotlin.ResultKt.throwOnFailure(r8)
                goto L65
            L2d:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L35:
                java.lang.Object r7 = r0.IsEnabledMessage
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                kotlin.ResultKt.throwOnFailure(r8)
                goto L59
            L3d:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r8 = r6.ColorUtils
                r2 = r0
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                androidx.paging.PageEvent r7 = (androidx.paging.PageEvent) r7
                androidx.paging.PagingDataTransforms$transform$$inlined$map$1 r2 = r6.IsEnabledMessageCompanion
                kotlin.jvm.functions.Function2 r2 = r2.IsEnabledMessageCompanion
                r0.IsEnabledMessage = r8
                r0.IsEnabledMessageCompanion = r4
                java.lang.Object r7 = r2.invoke(r7, r0)
                if (r7 != r1) goto L56
                return r1
            L56:
                r5 = r8
                r8 = r7
                r7 = r5
            L59:
                r2 = 0
                r0.IsEnabledMessage = r2
                r0.IsEnabledMessageCompanion = r3
                java.lang.Object r7 = r7.emit(r8, r0)
                if (r7 != r1) goto L65
                return r1
            L65:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PagingDataTransforms$transform$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public AnonymousClass2(FlowCollector flowCollector, PagingDataTransforms$transform$$inlined$map$1 pagingDataTransforms$transform$$inlined$map$1) {
            this.ColorUtils = flowCollector;
            this.IsEnabledMessageCompanion = pagingDataTransforms$transform$$inlined$map$1;
        }

        /* JADX INFO: renamed from: androidx.paging.PagingDataTransforms$transform$$inlined$map$1$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096@¨\u0006\u0006"}, d2 = {"T", "value", "Lkotlin/coroutines/Continuation;", "", "continuation", "", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2$1", "emit"}, k = 3, mv = {1, 4, 2})
        @DebugMetadata(ColorUtils = "emit", ColorUtilsCompanion = "PagingDataTransforms.kt", FlutterError = "androidx.paging.PagingDataTransforms$transform$$inlined$map$1$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {TsExtractor.TS_STREAM_TYPE_E_AC3, TsExtractor.TS_STREAM_TYPE_E_AC3}, ToggleMessage = {}, ToggleMessageCompanion = {})
        public static final class AnonymousClass1 extends ContinuationImpl {
            /* synthetic */ Object ColorUtilsCompanion;
            Object IsEnabledMessage;
            int IsEnabledMessageCompanion;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.ColorUtilsCompanion = obj;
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
        Object objCollect = this.FlutterError.collect(new AnonymousClass2(flowCollector, this), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: androidx.paging.PagingDataTransforms$transform$$inlined$map$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0096@¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"T", "Lkotlinx/coroutines/flow/FlowCollector;", "p0", "Lkotlin/coroutines/Continuation;", "", "p1", "", "collect", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
    public static final class AnonymousClass1 extends ContinuationImpl {
        final /* synthetic */ PagingDataTransforms$transform$$inlined$map$1 ColorUtilsCompanion;
        /* synthetic */ Object IsEnabledMessage;
        int IsEnabledMessageCompanion;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.IsEnabledMessage = obj;
            this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
            return this.ColorUtilsCompanion.collect(null, this);
        }
    }
}
