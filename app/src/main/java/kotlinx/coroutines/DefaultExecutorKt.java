package kotlinx.coroutines;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\"\u001a\u0010\u0005\u001a\u00020\u00008\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Lkotlinx/coroutines/Delay;", "ColorUtilsCompanion", "Lkotlinx/coroutines/Delay;", "FlutterError", "()Lkotlinx/coroutines/Delay;", "IsEnabledMessageCompanion", "", "IsEnabledMessage", "Z"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DefaultExecutorKt {
    private static final Delay ColorUtilsCompanion;
    private static final boolean IsEnabledMessage;

    /* JADX WARN: Removed duplicated region for block: B:22:0x001e  */
    static {
        /*
            java.lang.String r0 = "kotlinx.coroutines.main.delay"
            r1 = 0
            boolean r0 = kotlinx.coroutines.internal.SystemPropsKt.ColorUtils(r0, r1)
            kotlinx.coroutines.DefaultExecutorKt.IsEnabledMessage = r0
            if (r0 != 0) goto L10
            kotlinx.coroutines.DefaultExecutor r0 = kotlinx.coroutines.DefaultExecutor.INSTANCE
            kotlinx.coroutines.Delay r0 = (kotlinx.coroutines.Delay) r0
            goto L22
        L10:
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.FlutterError()
            boolean r1 = kotlinx.coroutines.internal.MainDispatchersKt.IsEnabledMessage(r0)
            if (r1 != 0) goto L1e
            boolean r1 = r0 instanceof kotlinx.coroutines.Delay
            if (r1 != 0) goto L20
        L1e:
            kotlinx.coroutines.DefaultExecutor r0 = kotlinx.coroutines.DefaultExecutor.INSTANCE
        L20:
            kotlinx.coroutines.Delay r0 = (kotlinx.coroutines.Delay) r0
        L22:
            kotlinx.coroutines.DefaultExecutorKt.ColorUtilsCompanion = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.DefaultExecutorKt.<clinit>():void");
    }

    public static final Delay FlutterError() {
        return ColorUtilsCompanion;
    }
}
