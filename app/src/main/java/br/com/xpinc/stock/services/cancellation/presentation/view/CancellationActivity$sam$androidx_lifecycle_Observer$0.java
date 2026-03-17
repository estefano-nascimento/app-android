package br.com.xpinc.stock.services.cancellation.presentation.view;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class CancellationActivity$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final /* synthetic */ Function1 IsEnabledMessageCompanion;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.invoke(obj);
            int i3 = 62 / 0;
        } else {
            this.IsEnabledMessageCompanion.invoke(obj);
        }
        int i4 = ColorUtilsCompanion + 117;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 45 / 0;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = getFunctionDelegate().hashCode();
        int i4 = ColorUtilsCompanion + 11;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 45;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Function1 function1 = this.IsEnabledMessageCompanion;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Function1 function12 = this.IsEnabledMessageCompanion;
        int i4 = i2 + 73;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return function12;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        if (!(obj instanceof Observer)) {
            return false;
        }
        int i2 = FlutterError + 41;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            if (!(obj instanceof FunctionAdapter)) {
                return false;
            }
        } else if (!(obj instanceof FunctionAdapter)) {
            return false;
        }
        int i4 = i3 + 125;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            throw null;
        }
        boolean zAreEqual = Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        int i5 = ColorUtilsCompanion + 121;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return zAreEqual;
    }

    CancellationActivity$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessageCompanion = function1;
    }
}
