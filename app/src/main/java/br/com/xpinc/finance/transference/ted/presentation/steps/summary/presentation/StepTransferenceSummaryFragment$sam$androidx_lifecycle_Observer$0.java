package br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepTransferenceSummaryFragment$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.invoke(obj);
        if (i3 != 0) {
            int i4 = 7 / 0;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            getFunctionDelegate().hashCode();
            obj.hashCode();
            throw null;
        }
        int iHashCode = getFunctionDelegate().hashCode();
        int i3 = IsEnabledMessage + 61;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode;
        }
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        Function1 function1;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            function1 = this.ColorUtilsCompanion;
            int i4 = 83 / 0;
        } else {
            function1 = this.ColorUtilsCompanion;
        }
        int i5 = i3 + 113;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 75 / 0;
        }
        return function1;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            if (!(obj instanceof Observer)) {
                return false;
            }
        } else if (!(obj instanceof Observer)) {
            return false;
        }
        int i4 = i3 + 77;
        IsEnabledMessage = i4 % 128;
        boolean z = obj instanceof FunctionAdapter;
        if (i4 % 2 == 0) {
            if (!z) {
                return false;
            }
        } else if (!z) {
            return false;
        }
        return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
    }

    StepTransferenceSummaryFragment$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtilsCompanion = function1;
    }
}
