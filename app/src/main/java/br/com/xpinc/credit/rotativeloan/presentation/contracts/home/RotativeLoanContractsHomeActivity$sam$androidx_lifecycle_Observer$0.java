package br.com.xpinc.credit.rotativeloan.presentation.contracts.home;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanContractsHomeActivity$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final /* synthetic */ Function1 IsEnabledMessageCompanion;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.invoke(obj);
        int i4 = FlutterError + 27;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            iHashCode = getFunctionDelegate().hashCode();
            int i3 = 99 / 0;
        } else {
            iHashCode = getFunctionDelegate().hashCode();
        }
        int i4 = FlutterError + 67;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 56 / 0;
        }
        return iHashCode;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Function1 function1 = this.IsEnabledMessageCompanion;
        if (i3 == 0) {
            return function1;
        }
        throw null;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        boolean zAreEqual = false;
        if (obj instanceof Observer) {
            int i2 = ColorUtilsCompanion + 117;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            if (obj instanceof FunctionAdapter) {
                int i5 = i3 + 35;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                    throw null;
                }
                zAreEqual = Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
        }
        int i6 = FlutterError + 83;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return zAreEqual;
    }

    RotativeLoanContractsHomeActivity$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessageCompanion = function1;
    }
}
