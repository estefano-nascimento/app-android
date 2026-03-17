package br.com.xpinc.stock.home.quickaccess.presentation.view;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class QuickAccessFragment$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.invoke(obj);
        if (i3 == 0) {
            int i4 = 46 / 0;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            getFunctionDelegate().hashCode();
            throw null;
        }
        int iHashCode = getFunctionDelegate().hashCode();
        int i3 = FlutterError + 75;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Function1 function1 = this.ColorUtilsCompanion;
        if (i3 == 0) {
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
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 71;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            if (!(obj instanceof FunctionAdapter)) {
                return false;
            }
        } else if (!(obj instanceof FunctionAdapter)) {
            return false;
        }
        int i4 = i2 + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            throw null;
        }
        boolean zAreEqual = Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        int i5 = IsEnabledMessageCompanion + 41;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return zAreEqual;
    }

    QuickAccessFragment$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtilsCompanion = function1;
    }
}
