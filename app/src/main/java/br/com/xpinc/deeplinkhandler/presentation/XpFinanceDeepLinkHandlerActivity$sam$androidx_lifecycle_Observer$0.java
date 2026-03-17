package br.com.xpinc.deeplinkhandler.presentation;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class XpFinanceDeepLinkHandlerActivity$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final /* synthetic */ Function1 FlutterError;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.invoke(obj);
        if (i3 == 0) {
            throw null;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = getFunctionDelegate().hashCode();
        int i4 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Function1 function1 = this.FlutterError;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Function1 function12 = this.FlutterError;
        int i4 = i3 + 63;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return function12;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zAreEqual = false;
        if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
            zAreEqual = Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        int i4 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zAreEqual;
    }

    XpFinanceDeepLinkHandlerActivity$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.FlutterError = function1;
    }
}
