package br.com.xpinc.finance.extensions;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
@DebugMetadata(ColorUtils = "runOn", ColorUtilsCompanion = "FinanceCoroutinesExt.kt", FlutterError = "br.com.xpinc.finance.extensions.FinanceCoroutinesExtKt", IsEnabledMessage = {}, IsEnabledMessageCompanion = {17}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class FinanceCoroutinesExtKt$runOn$1<R, T> extends ContinuationImpl {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    /* synthetic */ Object ColorUtilsCompanion;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        Object objColorUtils = FinanceCoroutinesExtKt.ColorUtils(this);
        if (objColorUtils == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            int i2 = IsEnabledMessageCompanion + 73;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 83 / 0;
            }
            return objColorUtils;
        }
        Result resultM1871boximpl = Result.m1871boximpl(objColorUtils);
        int i4 = IsEnabledMessageCompanion + 49;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return resultM1871boximpl;
    }

    FinanceCoroutinesExtKt$runOn$1(Continuation<? super FinanceCoroutinesExtKt$runOn$1> continuation) {
        super(continuation);
    }
}
