package br.com.xpinc.acquisition.commons.test;

import androidx.view.Observer;
import io.mockk.MockKVerificationScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class BaseVMTestExtKt$$ExternalSyntheticLambda0 implements Function1 {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ Object ColorUtils;
    public final /* synthetic */ Observer IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            BaseVMTestExtKt.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.ColorUtils, (MockKVerificationScope) obj);
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = BaseVMTestExtKt.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.ColorUtils, (MockKVerificationScope) obj);
        int i3 = FlutterError + 1;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        throw null;
    }
}
