package br.com.xpinc.acquisition.commons.test;

import androidx.view.Observer;
import io.mockk.MockKVerificationScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class BaseVMTestExtKt$$ExternalSyntheticLambda7 implements Function1 {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ Object ColorUtils;
    public final /* synthetic */ Observer FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unitFlutterError;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            unitFlutterError = BaseVMTestExtKt.FlutterError(this.FlutterError, this.ColorUtils, (MockKVerificationScope) obj);
            int i3 = 37 / 0;
        } else {
            unitFlutterError = BaseVMTestExtKt.FlutterError(this.FlutterError, this.ColorUtils, (MockKVerificationScope) obj);
        }
        int i4 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }
}
