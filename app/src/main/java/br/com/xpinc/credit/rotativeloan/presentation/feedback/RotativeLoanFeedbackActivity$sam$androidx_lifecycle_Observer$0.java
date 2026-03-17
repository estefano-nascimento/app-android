package br.com.xpinc.credit.rotativeloan.presentation.feedback;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanFeedbackActivity$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final /* synthetic */ Function1 FlutterError;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.FlutterError.invoke(obj);
            throw null;
        }
        this.FlutterError.invoke(obj);
        int i3 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 59 / 0;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = getFunctionDelegate().hashCode();
        if (i3 != 0) {
            int i4 = 14 / 0;
        }
        return iHashCode;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.FlutterError;
        int i5 = i3 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        if (!(obj instanceof Observer)) {
            return false;
        }
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (!(obj instanceof FunctionAdapter)) {
            return false;
        }
        boolean zAreEqual = Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        int i4 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zAreEqual;
    }

    RotativeLoanFeedbackActivity$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.FlutterError = function1;
    }
}
