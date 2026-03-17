package br.com.xpinc.stock.home.automatedwallet.presentation.view;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class AutomatedWalletFragment$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final /* synthetic */ Function1 IsEnabledMessageCompanion;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.invoke(obj);
            throw null;
        }
        this.IsEnabledMessageCompanion.invoke(obj);
        int i3 = ColorUtilsCompanion + 113;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            getFunctionDelegate().hashCode();
            throw null;
        }
        int iHashCode = getFunctionDelegate().hashCode();
        int i3 = ColorUtils + 5;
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
        int i2 = ColorUtils + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.IsEnabledMessageCompanion;
        int i5 = i3 + 39;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        boolean zAreEqual = false;
        if (obj instanceof Observer) {
            int i2 = ColorUtils + 97;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (obj instanceof FunctionAdapter) {
                zAreEqual = Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
        }
        int i4 = ColorUtils + 117;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return zAreEqual;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    AutomatedWalletFragment$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessageCompanion = function1;
    }
}
