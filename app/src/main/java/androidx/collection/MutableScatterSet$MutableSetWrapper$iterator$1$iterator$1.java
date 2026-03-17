package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

/* JADX INFO: Add missing generic type declarations: [E] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@"}, d2 = {"E", "Lkotlin/sequences/SequenceScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "ScatterSet.kt", FlutterError = "androidx.collection.MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1", IsEnabledMessage = {0, 0, 0, 0, 0, 0, 0}, IsEnabledMessageCompanion = {1044}, ToggleMessage = {"L$0", "L$3", "I$0", "I$1", "J$0", "I$2", "I$3"}, ToggleMessageCompanion = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"})
final class MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1<E> extends RestrictedSuspendLambda implements Function2<SequenceScope<? super E>, Continuation<? super Unit>, Object> {
    int ColorUtils;
    int ColorUtilsCompanion;
    int FlutterError;
    long IsEnabledMessage;
    int IsEnabledMessageCompanion;
    Object Messages_gKt;
    final /* synthetic */ MutableScatterSet<E> ToggleMessage;
    Object ToggleMessageCompanion;
    Object WakelockPlusApi;
    int WakelockPlusApiCompanion;
    private /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0;
    final /* synthetic */ MutableScatterSet$MutableSetWrapper$iterator$1 WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX WARN: Removed duplicated region for block: B:13:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x005a -> B:23:0x00af). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x005c -> B:14:0x0072). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x007b -> B:20:0x00a1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x009e -> B:20:0x00a1). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            r22 = this;
            r0 = r22
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.WakelockPlusApiCompanion
            r4 = 8
            r5 = 1
            if (r2 == 0) goto L36
            if (r2 != r5) goto L2e
            int r2 = r0.ColorUtilsCompanion
            int r6 = r0.ColorUtils
            long r7 = r0.IsEnabledMessage
            int r9 = r0.FlutterError
            int r10 = r0.IsEnabledMessageCompanion
            java.lang.Object r11 = r0.Messages_gKt
            long[] r11 = (long[]) r11
            java.lang.Object r12 = r0.WakelockPlusApi
            androidx.collection.MutableScatterSet r12 = (androidx.collection.MutableScatterSet) r12
            java.lang.Object r13 = r0.ToggleMessageCompanion
            androidx.collection.MutableScatterSet$MutableSetWrapper$iterator$1 r13 = (androidx.collection.MutableScatterSet$MutableSetWrapper$iterator$1) r13
            java.lang.Object r14 = r0.WakelockPlusApiCompanionExternalSyntheticLambda0
            kotlin.sequences.SequenceScope r14 = (kotlin.sequences.SequenceScope) r14
            kotlin.ResultKt.throwOnFailure(r23)
            goto La1
        L2e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L36:
            kotlin.ResultKt.throwOnFailure(r23)
            java.lang.Object r2 = r0.WakelockPlusApiCompanionExternalSyntheticLambda0
            kotlin.sequences.SequenceScope r2 = (kotlin.sequences.SequenceScope) r2
            androidx.collection.MutableScatterSet<E> r6 = r0.ToggleMessage
            r7 = r6
            androidx.collection.ScatterSet r7 = (androidx.collection.ScatterSet) r7
            androidx.collection.MutableScatterSet$MutableSetWrapper$iterator$1 r8 = r0.WakelockPlusApiCompanionExternalSyntheticLambda1
            long[] r7 = r7.ColorUtils
            int r9 = r7.length
            int r9 = r9 + (-2)
            if (r9 < 0) goto Lb4
            r10 = 0
        L4c:
            r11 = r7[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto Laf
            int r13 = r10 - r9
            int r13 = ~r13
            int r13 = r13 >>> 31
            int r13 = 8 - r13
            r14 = r2
            r2 = 0
            r19 = r11
            r12 = r6
            r11 = r7
            r6 = r13
            r13 = r8
            r7 = r19
            r21 = r10
            r10 = r9
            r9 = r21
        L72:
            if (r2 >= r6) goto La4
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r7
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto La1
            int r15 = r9 << 3
            int r15 = r15 + r2
            r13.FlutterError = r15
            java.lang.Object[] r3 = r12.IsEnabledMessage
            r3 = r3[r15]
            r0.WakelockPlusApiCompanionExternalSyntheticLambda0 = r14
            r0.ToggleMessageCompanion = r13
            r0.WakelockPlusApi = r12
            r0.Messages_gKt = r11
            r0.IsEnabledMessageCompanion = r10
            r0.FlutterError = r9
            r0.IsEnabledMessage = r7
            r0.ColorUtils = r6
            r0.ColorUtilsCompanion = r2
            r0.WakelockPlusApiCompanion = r5
            java.lang.Object r3 = r14.yield(r3, r0)
            if (r3 != r1) goto La1
            return r1
        La1:
            long r7 = r7 >> r4
            int r2 = r2 + r5
            goto L72
        La4:
            if (r6 != r4) goto Lb4
            r7 = r11
            r6 = r12
            r8 = r13
            r2 = r14
            r19 = r10
            r10 = r9
            r9 = r19
        Laf:
            if (r10 == r9) goto Lb4
            int r10 = r10 + 1
            goto L4c
        Lb4:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return ((MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1) create((SequenceScope) obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1 mutableScatterSet$MutableSetWrapper$iterator$1$iterator$1 = new MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1(this.ToggleMessage, this.WakelockPlusApiCompanionExternalSyntheticLambda1, continuation);
        mutableScatterSet$MutableSetWrapper$iterator$1$iterator$1.WakelockPlusApiCompanionExternalSyntheticLambda0 = obj;
        return mutableScatterSet$MutableSetWrapper$iterator$1$iterator$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1(MutableScatterSet<E> mutableScatterSet, MutableScatterSet$MutableSetWrapper$iterator$1 mutableScatterSet$MutableSetWrapper$iterator$1, Continuation<? super MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1> continuation) {
        super(2, continuation);
        this.ToggleMessage = mutableScatterSet;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = mutableScatterSet$MutableSetWrapper$iterator$1;
    }
}
