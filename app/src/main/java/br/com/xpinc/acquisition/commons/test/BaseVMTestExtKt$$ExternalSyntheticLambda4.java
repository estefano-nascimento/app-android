package br.com.xpinc.acquisition.commons.test;

import androidx.view.Observer;
import io.mockk.MockKVerificationScope;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class BaseVMTestExtKt$$ExternalSyntheticLambda4 implements Function1 {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ Object ColorUtilsCompanion;
    public final /* synthetic */ Observer FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Observer observer = this.FlutterError;
        if (i3 == 0) {
            return BaseVMTestExtKt.IsEnabledMessage(observer, this.ColorUtilsCompanion, (MockKVerificationScope) obj);
        }
        BaseVMTestExtKt.IsEnabledMessage(observer, this.ColorUtilsCompanion, (MockKVerificationScope) obj);
        throw null;
    }
}
