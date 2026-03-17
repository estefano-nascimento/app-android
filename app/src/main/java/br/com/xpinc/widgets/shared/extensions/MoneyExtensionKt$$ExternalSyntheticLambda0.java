package br.com.xpinc.widgets.shared.extensions;

import androidx.view.MutableLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class MoneyExtensionKt$$ExternalSyntheticLambda0 implements Function0 {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ Object ColorUtils;
    public final /* synthetic */ MutableLiveData FlutterError;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = MoneyExtensionKt.IsEnabledMessage(this.FlutterError, this.ColorUtils);
        int i4 = IsEnabledMessage + 61;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
