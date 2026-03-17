package br.com.xpinc.finance.extensions;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001ac\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00028\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042)\b\u0004\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006¢\u0006\u0002\b\tH\u0086H¢\u0006\u0004\b\f\u0010\r"}, d2 = {CoreConstants.Wrapper.Type.REACT_NATIVE, "T", "Lkotlinx/coroutines/CoroutineDispatcher;", "p0", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p1", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "p2", "Lkotlin/Result;", "ColorUtils", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FinanceCoroutinesExtKt {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <R, T> java.lang.Object ColorUtils(kotlin.coroutines.Continuation<? super kotlin.Result<? extends R>> r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.extensions.FinanceCoroutinesExtKt.IsEnabledMessage
            int r1 = r1 + 123
            int r2 = r1 % 128
            br.com.xpinc.finance.extensions.FinanceCoroutinesExtKt.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L76
            boolean r1 = r6 instanceof br.com.xpinc.finance.extensions.FinanceCoroutinesExtKt$runOn$1
            if (r1 == 0) goto L2c
            r1 = r6
            br.com.xpinc.finance.extensions.FinanceCoroutinesExtKt$runOn$1 r1 = (br.com.xpinc.finance.extensions.FinanceCoroutinesExtKt$runOn$1) r1
            int r3 = r1.IsEnabledMessage
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r4
            if (r3 == 0) goto L2c
            int r6 = br.com.xpinc.finance.extensions.FinanceCoroutinesExtKt.ColorUtils
            int r6 = r6 + 51
            int r3 = r6 % 128
            br.com.xpinc.finance.extensions.FinanceCoroutinesExtKt.IsEnabledMessage = r3
            int r6 = r6 % r0
            int r6 = r1.IsEnabledMessage
            int r6 = r6 + r4
            r1.IsEnabledMessage = r6
            goto L31
        L2c:
            br.com.xpinc.finance.extensions.FinanceCoroutinesExtKt$runOn$1 r1 = new br.com.xpinc.finance.extensions.FinanceCoroutinesExtKt$runOn$1
            r1.<init>(r6)
        L31:
            java.lang.Object r6 = r1.ColorUtilsCompanion
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r1.IsEnabledMessage
            r5 = 1
            if (r4 == 0) goto L5c
            if (r4 != r5) goto L54
            int r1 = br.com.xpinc.finance.extensions.FinanceCoroutinesExtKt.ColorUtils
            int r1 = r1 + 31
            int r3 = r1 % 128
            br.com.xpinc.finance.extensions.FinanceCoroutinesExtKt.IsEnabledMessage = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L4d
            kotlin.ResultKt.throwOnFailure(r6)
            goto L6f
        L4d:
            kotlin.ResultKt.throwOnFailure(r6)
            r2.hashCode()
            throw r2
        L54:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L5c:
            kotlin.ResultKt.throwOnFailure(r6)
            br.com.xpinc.finance.extensions.FinanceCoroutinesExtKt$runOn$2 r6 = new br.com.xpinc.finance.extensions.FinanceCoroutinesExtKt$runOn$2
            r6.<init>(r2, r2, r2, r2)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r1.IsEnabledMessage = r5
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.IsEnabledMessageCompanion(r2, r6, r1)
            if (r6 != r3) goto L6f
            return r3
        L6f:
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r6 = r6.getValue()
            return r6
        L76:
            boolean r6 = r6 instanceof br.com.xpinc.finance.extensions.FinanceCoroutinesExtKt$runOn$1
            r2.hashCode()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.extensions.FinanceCoroutinesExtKt.ColorUtils(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
