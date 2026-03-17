package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceDataFragment$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.invoke(obj);
        int i4 = IsEnabledMessage + 115;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            getFunctionDelegate().hashCode();
            throw null;
        }
        int iHashCode = getFunctionDelegate().hashCode();
        int i3 = ColorUtils + 93;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Function1 function1 = this.ColorUtilsCompanion;
        int i5 = i2 + 79;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return function1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        if (!(obj instanceof Observer)) {
            return false;
        }
        int i2 = ColorUtils;
        int i3 = i2 + 45;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (!(obj instanceof FunctionAdapter)) {
            return false;
        }
        int i5 = i2 + 111;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        Function<?> functionDelegate = getFunctionDelegate();
        Function<?> functionDelegate2 = ((FunctionAdapter) obj).getFunctionDelegate();
        if (i6 == 0) {
            return Intrinsics.areEqual(functionDelegate, functionDelegate2);
        }
        Intrinsics.areEqual(functionDelegate, functionDelegate2);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    StepInputTransferenceDataFragment$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtilsCompanion = function1;
    }
}
