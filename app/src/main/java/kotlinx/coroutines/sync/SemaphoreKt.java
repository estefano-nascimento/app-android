package kotlinx.coroutines.sync;

import kotlin.Metadata;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.internal.SystemPropsKt__SystemProps_commonKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u001a8\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086Hø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b\"\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\b\"\u0014\u0010\u0007\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\f\"\u0014\u0010\u0004\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\b\"\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\f\"\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"T", "Lkotlinx/coroutines/sync/Semaphore;", "Lkotlin/Function0;", "p0", "IsEnabledMessage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/internal/Symbol;", "FlutterError", "Lkotlinx/coroutines/internal/Symbol;", "IsEnabledMessageCompanion", "ColorUtils", "", "I", "ColorUtilsCompanion", "WakelockPlusApiCompanion", "ToggleMessageCompanion"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SemaphoreKt {
    private static final int IsEnabledMessageCompanion = SystemPropsKt__SystemProps_commonKt.FlutterError$default("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);
    private static final Symbol ColorUtilsCompanion = new Symbol("PERMIT");
    private static final Symbol WakelockPlusApiCompanion = new Symbol("TAKEN");
    private static final Symbol FlutterError = new Symbol("BROKEN");
    private static final Symbol ColorUtils = new Symbol("CANCELLED");
    private static final int IsEnabledMessage = SystemPropsKt__SystemProps_commonKt.FlutterError$default("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T> java.lang.Object IsEnabledMessage(kotlin.coroutines.Continuation<? super T> r3) {
        /*
            boolean r0 = r3 instanceof kotlinx.coroutines.sync.SemaphoreKt$withPermit$1
            if (r0 == 0) goto L14
            r0 = r3
            kotlinx.coroutines.sync.SemaphoreKt$withPermit$1 r0 = (kotlinx.coroutines.sync.SemaphoreKt$withPermit$1) r0
            int r1 = r0.IsEnabledMessageCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r3 = r0.IsEnabledMessageCompanion
            int r3 = r3 + r2
            r0.IsEnabledMessageCompanion = r3
            goto L19
        L14:
            kotlinx.coroutines.sync.SemaphoreKt$withPermit$1 r0 = new kotlinx.coroutines.sync.SemaphoreKt$withPermit$1
            r0.<init>(r3)
        L19:
            java.lang.Object r3 = r0.IsEnabledMessage
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.IsEnabledMessageCompanion
            r2 = 1
            if (r1 == 0) goto L51
            if (r1 != r2) goto L49
            java.lang.Object r1 = r0.ColorUtils
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            java.lang.Object r0 = r0.ColorUtilsCompanion
            kotlinx.coroutines.sync.Semaphore r0 = (kotlinx.coroutines.sync.Semaphore) r0
            kotlin.ResultKt.throwOnFailure(r3)
            java.lang.Object r3 = r1.invoke()     // Catch: java.lang.Throwable -> L3e
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r0.ColorUtils()
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            return r3
        L3e:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r0.ColorUtils()
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            throw r3
        L49:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r0)
            throw r3
        L51:
            kotlin.ResultKt.throwOnFailure(r3)
            r3 = 0
            r0.ColorUtilsCompanion = r3
            r0.ColorUtils = r3
            r0.IsEnabledMessageCompanion = r2
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.sync.SemaphoreKt.IsEnabledMessage(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Semaphore FlutterError(int i) {
        return new SemaphoreImpl(i, 0);
    }

    public static final /* synthetic */ SemaphoreSegment IsEnabledMessage(long j, SemaphoreSegment semaphoreSegment) {
        return new SemaphoreSegment(j, semaphoreSegment, 0);
    }
}
