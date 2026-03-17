package br.com.xpinc.financeui.bankcontacts.contacts.presentation;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class BankContactsActivity$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final /* synthetic */ Function1 FlutterError;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            this.FlutterError.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        this.FlutterError.invoke(obj);
        int i3 = ColorUtilsCompanion + 93;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = getFunctionDelegate().hashCode();
        int i4 = IsEnabledMessage + 61;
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
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.FlutterError;
        int i5 = i3 + 77;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        if (!(obj instanceof Observer)) {
            return false;
        }
        int i2 = IsEnabledMessage + 87;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            if (!(obj instanceof FunctionAdapter)) {
                return false;
            }
        } else if (!(obj instanceof FunctionAdapter)) {
            return false;
        }
        int i4 = i3 + 109;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        boolean zAreEqual = Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        if (i5 == 0) {
            int i6 = 33 / 0;
        }
        return zAreEqual;
    }

    BankContactsActivity$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.FlutterError = function1;
    }
}
