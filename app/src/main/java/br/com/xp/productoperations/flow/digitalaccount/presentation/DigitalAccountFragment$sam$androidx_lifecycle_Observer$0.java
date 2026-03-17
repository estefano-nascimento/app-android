package br.com.xp.productoperations.flow.digitalaccount.presentation;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountFragment$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.invoke(obj);
        if (i3 != 0) {
            int i4 = 66 / 0;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = getFunctionDelegate().hashCode();
        int i4 = ColorUtils + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.ColorUtilsCompanion;
        int i5 = i3 + 25;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 5 / 0;
        }
        return function1;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 31;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (!(obj instanceof Observer)) {
            return false;
        }
        int i5 = i2 + 31;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        if (obj instanceof FunctionAdapter) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    DigitalAccountFragment$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtilsCompanion = function1;
    }
}
