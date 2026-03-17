package br.com.xpinc.acquisition.commons.test;

import androidx.view.Observer;
import io.mockk.MockKVerificationScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class BaseVMTestExtKt$$ExternalSyntheticLambda2 implements Function1 {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ Object ColorUtils;
    public final /* synthetic */ Observer IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = BaseVMTestExtKt.WakelockPlusApi(this.IsEnabledMessage, this.ColorUtils, (MockKVerificationScope) obj);
        int i4 = ColorUtilsCompanion + 49;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApi;
    }
}
