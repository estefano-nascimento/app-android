package br.com.xpinc.stock.services.serviceswidget.presentation.view;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class ServicesWidgetFragment$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final /* synthetic */ Function1 IsEnabledMessage;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.invoke(obj);
            int i3 = 79 / 0;
        } else {
            this.IsEnabledMessage.invoke(obj);
        }
        int i4 = ColorUtils + 51;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 71 / 0;
        }
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            iHashCode = getFunctionDelegate().hashCode();
            int i3 = 33 / 0;
        } else {
            iHashCode = getFunctionDelegate().hashCode();
        }
        int i4 = ColorUtils + 75;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.IsEnabledMessage;
        int i5 = i3 + 5;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 36 / 0;
        }
        return function1;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 7;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            if (!(obj instanceof Observer)) {
                return true;
            }
        } else if (!(obj instanceof Observer)) {
            return false;
        }
        if (!(obj instanceof FunctionAdapter)) {
            return false;
        }
        int i4 = i2 + 51;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
    }

    ServicesWidgetFragment$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessage = function1;
    }
}
