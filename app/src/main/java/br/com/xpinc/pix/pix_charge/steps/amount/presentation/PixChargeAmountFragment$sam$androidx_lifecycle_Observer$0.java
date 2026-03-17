package br.com.xpinc.pix.pix_charge.steps.amount.presentation;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class PixChargeAmountFragment$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final /* synthetic */ Function1 FlutterError;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.invoke(obj);
        if (i3 == 0) {
            int i4 = 28 / 0;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Function<?> functionDelegate = getFunctionDelegate();
        if (i3 == 0) {
            return functionDelegate.hashCode();
        }
        functionDelegate.hashCode();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Function1 function1 = this.FlutterError;
            throw null;
        }
        Function1 function12 = this.FlutterError;
        int i4 = i3 + 117;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return function12;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 23;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            if (!(obj instanceof Observer)) {
                return false;
            }
        } else if (!(obj instanceof Observer)) {
            return false;
        }
        if (!(obj instanceof FunctionAdapter)) {
            return false;
        }
        int i4 = i2 + 13;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        Function<?> functionDelegate = getFunctionDelegate();
        Function<?> functionDelegate2 = ((FunctionAdapter) obj).getFunctionDelegate();
        if (i5 != 0) {
            return Intrinsics.areEqual(functionDelegate, functionDelegate2);
        }
        Intrinsics.areEqual(functionDelegate, functionDelegate2);
        throw null;
    }

    PixChargeAmountFragment$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.FlutterError = function1;
    }
}
