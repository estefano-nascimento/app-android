package br.com.xpinc.stock.presentation;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StockMarketFragment$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final /* synthetic */ Function1 ColorUtils;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.invoke(obj);
        int i4 = FlutterError + 97;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Function<?> functionDelegate = getFunctionDelegate();
        if (i3 != 0) {
            return functionDelegate.hashCode();
        }
        functionDelegate.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 7;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Function1 function1 = this.ColorUtils;
            throw null;
        }
        Function1 function12 = this.ColorUtils;
        int i4 = i2 + 7;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return function12;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        if (r0 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.presentation.StockMarketFragment$sam$androidx_lifecycle_Observer$0.IsEnabledMessage
            int r1 = r1 + 5
            int r2 = r1 % 128
            br.com.xpinc.stock.presentation.StockMarketFragment$sam$androidx_lifecycle_Observer$0.FlutterError = r2
            int r1 = r1 % r0
            boolean r1 = r6 instanceof androidx.view.Observer
            r3 = 1
            r1 = r1 ^ r3
            r4 = 0
            if (r1 == r3) goto L36
            int r2 = r2 + 21
            int r1 = r2 % 128
            br.com.xpinc.stock.presentation.StockMarketFragment$sam$androidx_lifecycle_Observer$0.IsEnabledMessage = r1
            int r2 = r2 % r0
            boolean r0 = r6 instanceof kotlin.jvm.internal.FunctionAdapter
            if (r2 == 0) goto L22
            r0 = r0 ^ r3
            if (r0 == r3) goto L37
            goto L24
        L22:
            if (r0 == 0) goto L36
        L24:
            r0 = r5
            kotlin.jvm.internal.FunctionAdapter r0 = (kotlin.jvm.internal.FunctionAdapter) r0
            kotlin.Function r0 = r0.getFunctionDelegate()
            kotlin.jvm.internal.FunctionAdapter r6 = (kotlin.jvm.internal.FunctionAdapter) r6
            kotlin.Function r6 = r6.getFunctionDelegate()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            goto L37
        L36:
            r3 = r4
        L37:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.presentation.StockMarketFragment$sam$androidx_lifecycle_Observer$0.equals(java.lang.Object):boolean");
    }

    StockMarketFragment$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtils = function1;
    }
}
