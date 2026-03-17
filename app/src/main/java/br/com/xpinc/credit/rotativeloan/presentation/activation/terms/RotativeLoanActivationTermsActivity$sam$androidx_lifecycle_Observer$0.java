package br.com.xpinc.credit.rotativeloan.presentation.activation.terms;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanActivationTermsActivity$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final /* synthetic */ Function1 FlutterError;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.invoke(obj);
        int i4 = ColorUtils + 87;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = getFunctionDelegate().hashCode();
        int i4 = ColorUtils + 53;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Function1 function1 = this.FlutterError;
        if (i3 == 0) {
            return function1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        boolean zAreEqual = false;
        if ((obj instanceof Observer) && !(!(obj instanceof FunctionAdapter))) {
            int i2 = ColorUtils + 73;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                throw null;
            }
            zAreEqual = Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        int i3 = ColorUtilsCompanion + 109;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return zAreEqual;
        }
        throw null;
    }

    RotativeLoanActivationTermsActivity$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.FlutterError = function1;
    }
}
