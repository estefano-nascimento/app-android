package br.com.xpinc.mobile.commons.deeplink.presentation;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class BaseDeeplinkActivity$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final /* synthetic */ Function1 ColorUtils;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 77 / 0;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = getFunctionDelegate().hashCode();
        int i4 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.ColorUtils;
        int i5 = i3 + 71;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return function1;
        }
        throw null;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            if (!(obj instanceof Observer)) {
                return true;
            }
        } else if (!(obj instanceof Observer)) {
            return false;
        }
        if (!(obj instanceof FunctionAdapter)) {
            return false;
        }
        boolean zAreEqual = Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        int i3 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return zAreEqual;
    }

    BaseDeeplinkActivity$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtils = function1;
    }
}
