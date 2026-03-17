package br.com.xpinc.credit.rotativeloan.presentation.automaticpayment;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanAutomaticPaymentActivityKt$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final /* synthetic */ Function1 ColorUtils;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.invoke(obj);
        int i4 = IsEnabledMessage + 89;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            iHashCode = getFunctionDelegate().hashCode();
            int i3 = 63 / 0;
        } else {
            iHashCode = getFunctionDelegate().hashCode();
        }
        int i4 = FlutterError + 53;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Function1 function1 = this.ColorUtils;
        if (i3 == 0) {
            int i4 = 61 / 0;
        }
        return function1;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        boolean zAreEqual = false;
        Object obj2 = null;
        if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
            int i2 = FlutterError + 17;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                obj2.hashCode();
                throw null;
            }
            zAreEqual = Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        int i3 = IsEnabledMessage + 111;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return zAreEqual;
        }
        throw null;
    }

    RotativeLoanAutomaticPaymentActivityKt$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtils = function1;
    }
}
