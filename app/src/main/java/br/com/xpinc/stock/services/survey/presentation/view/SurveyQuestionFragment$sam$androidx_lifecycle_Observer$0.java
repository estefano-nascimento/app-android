package br.com.xpinc.stock.services.survey.presentation.view;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class SurveyQuestionFragment$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final /* synthetic */ Function1 ColorUtils;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.invoke(obj);
        int i4 = FlutterError + 89;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = getFunctionDelegate().hashCode();
        int i4 = IsEnabledMessage + 93;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        Function1 function1;
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            function1 = this.ColorUtils;
            int i4 = 92 / 0;
        } else {
            function1 = this.ColorUtils;
        }
        int i5 = i3 + 107;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return function1;
        }
        throw null;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        if (!(obj instanceof Observer)) {
            return false;
        }
        int i2 = IsEnabledMessage;
        int i3 = i2 + 89;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (!(obj instanceof FunctionAdapter)) {
            return false;
        }
        int i5 = i2 + 13;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        Function<?> functionDelegate = getFunctionDelegate();
        Function<?> functionDelegate2 = ((FunctionAdapter) obj).getFunctionDelegate();
        if (i6 == 0) {
            return Intrinsics.areEqual(functionDelegate, functionDelegate2);
        }
        Intrinsics.areEqual(functionDelegate, functionDelegate2);
        throw null;
    }

    SurveyQuestionFragment$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtils = function1;
    }
}
