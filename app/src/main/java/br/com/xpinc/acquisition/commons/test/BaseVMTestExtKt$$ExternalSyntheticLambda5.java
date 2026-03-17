package br.com.xpinc.acquisition.commons.test;

import androidx.view.Observer;
import io.mockk.MockKVerificationScope;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class BaseVMTestExtKt$$ExternalSyntheticLambda5 implements Function1 {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ Observer FlutterError;
    public final /* synthetic */ List IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        List list = this.IsEnabledMessageCompanion;
        if (i3 == 0) {
            return BaseVMTestExtKt.IsEnabledMessageCompanion(list, this.FlutterError, (MockKVerificationScope) obj);
        }
        BaseVMTestExtKt.IsEnabledMessageCompanion(list, this.FlutterError, (MockKVerificationScope) obj);
        throw null;
    }
}
