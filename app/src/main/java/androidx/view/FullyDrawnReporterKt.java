package androidx.view;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a2\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001H\u0086H¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/activity/FullyDrawnReporter;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "p0", "ColorUtils", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FullyDrawnReporterKt {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object ColorUtils(kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
        /*
            boolean r0 = r3 instanceof androidx.view.FullyDrawnReporterKt$reportWhenComplete$1
            if (r0 == 0) goto L14
            r0 = r3
            androidx.activity.FullyDrawnReporterKt$reportWhenComplete$1 r0 = (androidx.view.FullyDrawnReporterKt$reportWhenComplete$1) r0
            int r1 = r0.FlutterError
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r3 = r0.FlutterError
            int r3 = r3 + r2
            r0.FlutterError = r3
            goto L19
        L14:
            androidx.activity.FullyDrawnReporterKt$reportWhenComplete$1 r0 = new androidx.activity.FullyDrawnReporterKt$reportWhenComplete$1
            r0.<init>(r3)
        L19:
            java.lang.Object r3 = r0.ColorUtilsCompanion
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.FlutterError
            if (r1 == 0) goto L4b
            r2 = 1
            if (r1 != r2) goto L43
            java.lang.Object r0 = r0.IsEnabledMessage
            androidx.activity.FullyDrawnReporter r0 = (androidx.view.FullyDrawnReporter) r0
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Throwable -> L38
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r0.ColorUtilsCompanion()
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        L38:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r0.ColorUtilsCompanion()
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            throw r3
        L43:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r0)
            throw r3
        L4b:
            kotlin.ResultKt.throwOnFailure(r3)
            r3 = 0
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.view.FullyDrawnReporterKt.ColorUtils(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
