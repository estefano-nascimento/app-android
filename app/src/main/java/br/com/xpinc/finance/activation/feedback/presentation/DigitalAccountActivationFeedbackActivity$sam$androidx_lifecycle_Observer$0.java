package br.com.xpinc.finance.activation.feedback.presentation;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountActivationFeedbackActivity$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final /* synthetic */ Function1 ColorUtils;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.invoke(obj);
        int i4 = ColorUtilsCompanion + 95;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 79 / 0;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = getFunctionDelegate().hashCode();
        int i4 = FlutterError + 63;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Function1 function1 = this.ColorUtils;
        int i5 = i2 + 29;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }

    public final boolean equals(Object obj) {
        boolean zAreEqual;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        int i3 = i2 % 128;
        FlutterError = i3;
        boolean z = false;
        if (i2 % 2 == 0 ? (obj instanceof Observer) : !(!(obj instanceof Observer))) {
            if (obj instanceof FunctionAdapter) {
                int i4 = i3 + 29;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                Function<?> functionDelegate = getFunctionDelegate();
                if (i5 == 0) {
                    zAreEqual = Intrinsics.areEqual(functionDelegate, ((FunctionAdapter) obj).getFunctionDelegate());
                    int i6 = 79 / 0;
                } else {
                    zAreEqual = Intrinsics.areEqual(functionDelegate, ((FunctionAdapter) obj).getFunctionDelegate());
                }
                z = zAreEqual;
                int i7 = FlutterError + 89;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 4 / 5;
                }
            }
        }
        return z;
    }

    DigitalAccountActivationFeedbackActivity$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtils = function1;
    }
}
