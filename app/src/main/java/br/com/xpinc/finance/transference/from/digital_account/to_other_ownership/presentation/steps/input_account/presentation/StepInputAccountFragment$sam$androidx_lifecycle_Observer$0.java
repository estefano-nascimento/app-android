package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputAccountFragment$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final /* synthetic */ Function1 IsEnabledMessageCompanion;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.invoke(obj);
        int i4 = ColorUtilsCompanion + 81;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = getFunctionDelegate().hashCode();
        int i4 = FlutterError + 61;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            Function1 function1 = this.IsEnabledMessageCompanion;
            obj.hashCode();
            throw null;
        }
        Function1 function12 = this.IsEnabledMessageCompanion;
        int i4 = i3 + 113;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return function12;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        boolean zAreEqual = false;
        if (obj instanceof Observer) {
            int i2 = FlutterError + 69;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (obj instanceof FunctionAdapter) {
                zAreEqual = Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
        }
        int i4 = FlutterError + 107;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return zAreEqual;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    StepInputAccountFragment$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessageCompanion = function1;
    }
}
