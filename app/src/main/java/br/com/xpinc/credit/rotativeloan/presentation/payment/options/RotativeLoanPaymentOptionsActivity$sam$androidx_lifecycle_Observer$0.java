package br.com.xpinc.credit.rotativeloan.presentation.payment.options;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanPaymentOptionsActivity$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.invoke(obj);
        if (i3 == 0) {
            int i4 = 78 / 0;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = getFunctionDelegate().hashCode();
        int i4 = IsEnabledMessageCompanion + 31;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Function1 function1 = this.ColorUtilsCompanion;
        int i5 = i2 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 93;
        IsEnabledMessageCompanion = i3 % 128;
        boolean zAreEqual = false;
        if (i3 % 2 == 0 ? (obj instanceof Observer) : (obj instanceof Observer)) {
            if (obj instanceof FunctionAdapter) {
                int i4 = i2 + 41;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                zAreEqual = Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                int i6 = IsEnabledMessageCompanion + 113;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }
        }
        int i8 = ColorUtils + 41;
        IsEnabledMessageCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            return zAreEqual;
        }
        throw null;
    }

    RotativeLoanPaymentOptionsActivity$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtilsCompanion = function1;
    }
}
