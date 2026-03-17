package br.com.xpinc.pix.withdraw.places.presentation;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class PixWithdrawPlacesActivity$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final /* synthetic */ Function1 FlutterError;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.invoke(obj);
        if (i3 == 0) {
            throw null;
        }
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            iHashCode = getFunctionDelegate().hashCode();
            int i3 = 96 / 0;
        } else {
            iHashCode = getFunctionDelegate().hashCode();
        }
        int i4 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Function1 function1 = this.FlutterError;
        if (i3 != 0) {
            int i4 = 15 / 0;
        }
        return function1;
    }

    public final boolean equals(Object obj) {
        boolean zAreEqual;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            if (!(obj instanceof Observer)) {
                return false;
            }
        } else if (!(obj instanceof Observer)) {
            return false;
        }
        if (!(obj instanceof FunctionAdapter)) {
            return false;
        }
        int i4 = i3 + 45;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        Function<?> functionDelegate = getFunctionDelegate();
        if (i5 == 0) {
            zAreEqual = Intrinsics.areEqual(functionDelegate, ((FunctionAdapter) obj).getFunctionDelegate());
            int i6 = 23 / 0;
        } else {
            zAreEqual = Intrinsics.areEqual(functionDelegate, ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return zAreEqual;
    }

    PixWithdrawPlacesActivity$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.FlutterError = function1;
    }
}
