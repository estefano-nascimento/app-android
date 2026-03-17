package androidx.collection;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00030\u0002H\u008a@"}, d2 = {"K", "V", "Lkotlin/sequences/SequenceScope;", "", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "ScatterMap.kt", FlutterError = "androidx.collection.ScatterMap$MapWrapper$entries$1$iterator$1", IsEnabledMessage = {0, 0, 0, 0, 0, 0, 0}, IsEnabledMessageCompanion = {701}, ToggleMessage = {"L$0", "L$2", "I$0", "I$1", "J$0", "I$2", "I$3"}, ToggleMessageCompanion = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"})
final class ScatterMap$MapWrapper$entries$1$iterator$1<K, V> extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Map.Entry<? extends K, ? extends V>>, Continuation<? super Unit>, Object> {
    int ColorUtils;
    int ColorUtilsCompanion;
    long FlutterError;
    int IsEnabledMessage;
    int IsEnabledMessageCompanion;
    private /* synthetic */ Object Messages_gKt;
    Object ToggleMessage;
    final /* synthetic */ ScatterMap<K, V> ToggleMessageCompanion;
    int WakelockPlusApi;
    Object WakelockPlusApiCompanion;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a6  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0051 -> B:23:0x00a4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0053 -> B:14:0x0067). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0070 -> B:20:0x009b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0098 -> B:20:0x009b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.WakelockPlusApi
            r4 = 8
            r5 = 1
            if (r2 == 0) goto L32
            if (r2 != r5) goto L2a
            int r2 = r0.IsEnabledMessageCompanion
            int r6 = r0.IsEnabledMessage
            long r7 = r0.FlutterError
            int r9 = r0.ColorUtilsCompanion
            int r10 = r0.ColorUtils
            java.lang.Object r11 = r0.ToggleMessage
            long[] r11 = (long[]) r11
            java.lang.Object r12 = r0.WakelockPlusApiCompanion
            androidx.collection.ScatterMap r12 = (androidx.collection.ScatterMap) r12
            java.lang.Object r13 = r0.Messages_gKt
            kotlin.sequences.SequenceScope r13 = (kotlin.sequences.SequenceScope) r13
            kotlin.ResultKt.throwOnFailure(r22)
            goto L9b
        L2a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L32:
            kotlin.ResultKt.throwOnFailure(r22)
            java.lang.Object r2 = r0.Messages_gKt
            kotlin.sequences.SequenceScope r2 = (kotlin.sequences.SequenceScope) r2
            androidx.collection.ScatterMap<K, V> r6 = r0.ToggleMessageCompanion
            long[] r7 = r6.FlutterError
            int r8 = r7.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto La9
            r9 = 0
        L43:
            r10 = r7[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto La4
            int r12 = r9 - r8
            int r12 = ~r12
            int r12 = r12 >>> 31
            int r12 = 8 - r12
            r13 = r2
            r2 = 0
            r18 = r12
            r12 = r6
            r6 = r18
            r19 = r10
            r11 = r7
            r10 = r8
            r7 = r19
        L67:
            if (r2 >= r6) goto L9e
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r7
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L9b
            int r14 = r9 << 3
            int r14 = r14 + r2
            java.lang.Object[] r15 = r12.IsEnabledMessage
            r15 = r15[r14]
            java.lang.Object[] r3 = r12.IsEnabledMessageCompanion
            r3 = r3[r14]
            androidx.collection.MapEntry r14 = new androidx.collection.MapEntry
            r14.<init>(r15, r3)
            r0.Messages_gKt = r13
            r0.WakelockPlusApiCompanion = r12
            r0.ToggleMessage = r11
            r0.ColorUtils = r10
            r0.ColorUtilsCompanion = r9
            r0.FlutterError = r7
            r0.IsEnabledMessage = r6
            r0.IsEnabledMessageCompanion = r2
            r0.WakelockPlusApi = r5
            java.lang.Object r3 = r13.yield(r14, r0)
            if (r3 != r1) goto L9b
            return r1
        L9b:
            long r7 = r7 >> r4
            int r2 = r2 + r5
            goto L67
        L9e:
            if (r6 != r4) goto La9
            r8 = r10
            r7 = r11
            r6 = r12
            r2 = r13
        La4:
            if (r9 == r8) goto La9
            int r9 = r9 + 1
            goto L43
        La9:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ScatterMap$MapWrapper$entries$1$iterator$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return ((ScatterMap$MapWrapper$entries$1$iterator$1) create((SequenceScope) obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ScatterMap$MapWrapper$entries$1$iterator$1 scatterMap$MapWrapper$entries$1$iterator$1 = new ScatterMap$MapWrapper$entries$1$iterator$1(this.ToggleMessageCompanion, continuation);
        scatterMap$MapWrapper$entries$1$iterator$1.Messages_gKt = obj;
        return scatterMap$MapWrapper$entries$1$iterator$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScatterMap$MapWrapper$entries$1$iterator$1(ScatterMap<K, V> scatterMap, Continuation<? super ScatterMap$MapWrapper$entries$1$iterator$1> continuation) {
        super(2, continuation);
        this.ToggleMessageCompanion = scatterMap;
    }
}
