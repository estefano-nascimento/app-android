package br.com.xpinc.credit.rotativeloan.presentation.home;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanHomeActivityKt$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final /* synthetic */ Function1 IsEnabledMessage;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.invoke(obj);
            int i3 = 8 / 0;
        } else {
            this.IsEnabledMessage.invoke(obj);
        }
        int i4 = ColorUtils + 43;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Function<?> functionDelegate = getFunctionDelegate();
        if (i3 == 0) {
            return functionDelegate.hashCode();
        }
        int i4 = 89 / 0;
        return functionDelegate.hashCode();
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Function1 function1 = this.IsEnabledMessage;
        if (i3 == 0) {
            return function1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            boolean r1 = r5 instanceof androidx.view.Observer
            r2 = 0
            if (r1 == 0) goto L29
            int r1 = br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivityKt$sam$androidx_lifecycle_Observer$0.FlutterError
            int r1 = r1 + 45
            int r3 = r1 % 128
            br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivityKt$sam$androidx_lifecycle_Observer$0.ColorUtils = r3
            int r1 = r1 % r0
            boolean r1 = r5 instanceof kotlin.jvm.internal.FunctionAdapter
            r3 = 1
            r1 = r1 ^ r3
            if (r1 == r3) goto L29
            r1 = r4
            kotlin.jvm.internal.FunctionAdapter r1 = (kotlin.jvm.internal.FunctionAdapter) r1
            kotlin.Function r1 = r1.getFunctionDelegate()
            kotlin.jvm.internal.FunctionAdapter r5 = (kotlin.jvm.internal.FunctionAdapter) r5
            kotlin.Function r5 = r5.getFunctionDelegate()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            goto L2a
        L29:
            r5 = r2
        L2a:
            int r1 = br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivityKt$sam$androidx_lifecycle_Observer$0.FlutterError
            int r1 = r1 + 71
            int r3 = r1 % 128
            br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivityKt$sam$androidx_lifecycle_Observer$0.ColorUtils = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L38
            r0 = 36
            int r0 = r0 / r2
        L38:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivityKt$sam$androidx_lifecycle_Observer$0.equals(java.lang.Object):boolean");
    }

    RotativeLoanHomeActivityKt$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessage = function1;
    }
}
