package br.com.xpinc.pix.withdraw.search.domain.presentation;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class PixWithdrawSearchActivity$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final /* synthetic */ Function1 IsEnabledMessage;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.invoke(obj);
            int i3 = 70 / 0;
        } else {
            this.IsEnabledMessage.invoke(obj);
        }
        int i4 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            getFunctionDelegate().hashCode();
            throw null;
        }
        int iHashCode = getFunctionDelegate().hashCode();
        int i3 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return iHashCode;
        }
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.IsEnabledMessage;
        int i5 = i3 + 97;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }

    public final boolean equals(Object obj) {
        boolean zAreEqual;
        int i = 2 % 2;
        boolean z = false;
        if (obj instanceof Observer) {
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 123;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (!(!(obj instanceof FunctionAdapter))) {
                int i5 = i2 + 111;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    zAreEqual = Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                    int i6 = 46 / 0;
                } else {
                    zAreEqual = Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                }
                z = zAreEqual;
            }
        }
        int i7 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return z;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    PixWithdrawSearchActivity$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessage = function1;
    }
}
