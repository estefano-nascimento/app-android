package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RecognitionRouterViewModel$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final /* synthetic */ Function1 IsEnabledMessageCompanion;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.invoke(obj);
            throw null;
        }
        this.IsEnabledMessageCompanion.invoke(obj);
        int i3 = ColorUtilsCompanion + 37;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            getFunctionDelegate().hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iHashCode = getFunctionDelegate().hashCode();
        int i3 = FlutterError + 55;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 79 / 0;
        }
        return iHashCode;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        Function1 function1;
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            function1 = this.IsEnabledMessageCompanion;
            int i4 = 18 / 0;
        } else {
            function1 = this.IsEnabledMessageCompanion;
        }
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }

    public final boolean equals(Object obj) {
        boolean zAreEqual;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            if (!(obj instanceof Observer)) {
                return true;
            }
        } else if (!(obj instanceof Observer)) {
            return false;
        }
        if (!(obj instanceof FunctionAdapter)) {
            return false;
        }
        int i4 = i3 + 85;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        Function<?> functionDelegate = getFunctionDelegate();
        if (i5 != 0) {
            zAreEqual = Intrinsics.areEqual(functionDelegate, ((FunctionAdapter) obj).getFunctionDelegate());
            int i6 = 90 / 0;
        } else {
            zAreEqual = Intrinsics.areEqual(functionDelegate, ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return zAreEqual;
    }

    RecognitionRouterViewModel$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessageCompanion = function1;
    }
}
