package br.com.xpinc.stock.home.content.presentation.view;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class ContentFragment$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final /* synthetic */ Function1 ColorUtils;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.invoke(obj);
            int i3 = 26 / 0;
        } else {
            this.ColorUtils.invoke(obj);
        }
        int i4 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = getFunctionDelegate().hashCode();
        int i4 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.ColorUtils;
        int i5 = i3 + 117;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 29 / 0;
        }
        return function1;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        if (!(obj instanceof Observer)) {
            return false;
        }
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            if (!(obj instanceof FunctionAdapter)) {
                return false;
            }
        } else if (!(obj instanceof FunctionAdapter)) {
            return false;
        }
        boolean zAreEqual = Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        int i3 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return zAreEqual;
    }

    ContentFragment$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtils = function1;
    }
}
