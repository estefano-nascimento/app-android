package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class ToOtherOwnershipTransferenceActivity$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.invoke(obj);
            int i3 = 13 / 0;
        } else {
            this.ColorUtilsCompanion.invoke(obj);
        }
        int i4 = FlutterError + 45;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 23 / 0;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Function<?> functionDelegate = getFunctionDelegate();
        if (i3 == 0) {
            return functionDelegate.hashCode();
        }
        int i4 = 21 / 0;
        return functionDelegate.hashCode();
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Function1 function1 = this.ColorUtilsCompanion;
        int i5 = i2 + 77;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return function1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        FlutterError = i2 % 128;
        boolean zAreEqual = false;
        if (i2 % 2 != 0 ? (obj instanceof Observer) : !(!(obj instanceof Observer))) {
            if (obj instanceof FunctionAdapter) {
                zAreEqual = Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
        }
        int i3 = IsEnabledMessageCompanion + 63;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return zAreEqual;
    }

    ToOtherOwnershipTransferenceActivity$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtilsCompanion = function1;
    }
}
