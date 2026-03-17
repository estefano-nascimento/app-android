package br.com.xpinc.stock.home.products.presentation.view;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class ProductsFragment$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final /* synthetic */ Function1 IsEnabledMessageCompanion;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.invoke(obj);
        int i4 = IsEnabledMessage + 13;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 32 / 0;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessage = i2 % 128;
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
        int i2 = IsEnabledMessage + 5;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.IsEnabledMessageCompanion;
        int i5 = i3 + 75;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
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
            if (r1 == 0) goto L27
            int r1 = br.com.xpinc.stock.home.products.presentation.view.ProductsFragment$sam$androidx_lifecycle_Observer$0.ColorUtils
            int r1 = r1 + 21
            int r3 = r1 % 128
            br.com.xpinc.stock.home.products.presentation.view.ProductsFragment$sam$androidx_lifecycle_Observer$0.IsEnabledMessage = r3
            int r1 = r1 % r0
            boolean r1 = r5 instanceof kotlin.jvm.internal.FunctionAdapter
            if (r1 == 0) goto L27
            r1 = r4
            kotlin.jvm.internal.FunctionAdapter r1 = (kotlin.jvm.internal.FunctionAdapter) r1
            kotlin.Function r1 = r1.getFunctionDelegate()
            kotlin.jvm.internal.FunctionAdapter r5 = (kotlin.jvm.internal.FunctionAdapter) r5
            kotlin.Function r5 = r5.getFunctionDelegate()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            goto L28
        L27:
            r5 = r2
        L28:
            int r1 = br.com.xpinc.stock.home.products.presentation.view.ProductsFragment$sam$androidx_lifecycle_Observer$0.IsEnabledMessage
            int r1 = r1 + 119
            int r3 = r1 % 128
            br.com.xpinc.stock.home.products.presentation.view.ProductsFragment$sam$androidx_lifecycle_Observer$0.ColorUtils = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L36
            r0 = 25
            int r0 = r0 / r2
        L36:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.products.presentation.view.ProductsFragment$sam$androidx_lifecycle_Observer$0.equals(java.lang.Object):boolean");
    }

    ProductsFragment$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessageCompanion = function1;
    }
}
