package br.com.xpinc.stock.commonsui.onboarding.presentation.view;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StockOnboardingActivity$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.invoke(obj);
        int i4 = FlutterError + 57;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            getFunctionDelegate().hashCode();
            throw null;
        }
        int iHashCode = getFunctionDelegate().hashCode();
        int i3 = FlutterError + 73;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 125;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Function1 function1 = this.ColorUtilsCompanion;
        int i5 = i2 + 101;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        int i3 = i2 % 128;
        FlutterError = i3;
        boolean z = false;
        if (i2 % 2 != 0 ? !(!(obj instanceof Observer)) : (obj instanceof Observer)) {
            if (obj instanceof FunctionAdapter) {
                int i4 = i3 + 23;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                boolean zAreEqual = Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                if (i5 != 0) {
                    int i6 = 66 / 0;
                }
                z = zAreEqual;
                int i7 = FlutterError + 97;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 3 % 2;
                }
            }
        }
        return z;
    }

    StockOnboardingActivity$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtilsCompanion = function1;
    }
}
