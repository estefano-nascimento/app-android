package br.com.xpinc.stock.home.presentation.view;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class HomeFragment$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.invoke(obj);
        int i4 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = getFunctionDelegate().hashCode();
        int i4 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Function1 function1 = this.ColorUtilsCompanion;
        if (i3 != 0) {
            return function1;
        }
        throw null;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean zAreEqual = false;
        if ((obj instanceof Observer) && !(!(obj instanceof FunctionAdapter))) {
            int i5 = i3 + 25;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            zAreEqual = Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            int i7 = IsEnabledMessage + 63;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 5 / 5;
            }
        }
        return zAreEqual;
    }

    HomeFragment$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtilsCompanion = function1;
    }
}
