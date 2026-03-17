package br.com.xpinc.finance.transference.ted.presentation;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class TransferenceUsingAgencyAndAccountActivity$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final /* synthetic */ Function1 IsEnabledMessageCompanion;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        this.IsEnabledMessageCompanion.invoke(obj);
        int i3 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = getFunctionDelegate().hashCode();
        int i4 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        Function1 function1;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            function1 = this.IsEnabledMessageCompanion;
            int i4 = 49 / 0;
        } else {
            function1 = this.IsEnabledMessageCompanion;
        }
        int i5 = i2 + 115;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return function1;
        }
        throw null;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 91;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (!(obj instanceof Observer)) {
            return false;
        }
        int i5 = i2 + 25;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        if (!(obj instanceof FunctionAdapter)) {
            return false;
        }
        boolean zAreEqual = Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        int i7 = IsEnabledMessage + 105;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return zAreEqual;
    }

    TransferenceUsingAgencyAndAccountActivity$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessageCompanion = function1;
    }
}
