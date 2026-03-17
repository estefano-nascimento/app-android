package br.com.xpinc.acquisition.commons.test;

import androidx.view.Observer;
import io.mockk.MockKVerificationScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class BaseVMTestExtKt$$ExternalSyntheticLambda3 implements Function1 {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ Observer ColorUtilsCompanion;
    public final /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unitColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            unitColorUtilsCompanion = BaseVMTestExtKt.ColorUtilsCompanion(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, (MockKVerificationScope) obj);
            int i3 = 0 / 0;
        } else {
            unitColorUtilsCompanion = BaseVMTestExtKt.ColorUtilsCompanion(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, (MockKVerificationScope) obj);
        }
        int i4 = FlutterError + 19;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 5 / 0;
        }
        return unitColorUtilsCompanion;
    }
}
