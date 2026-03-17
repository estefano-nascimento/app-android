package br.com.xpinc.acquisition.commons.test;

import androidx.view.Observer;
import com.adobe.marketing.mobile.services.ui.common.PresentationObserver;
import io.mockk.MockKVerificationScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class BaseVMTestExtKt$$ExternalSyntheticLambda6 implements Function1 {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    public final /* synthetic */ Object FlutterError;
    public final /* synthetic */ Observer IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) BaseVMTestExtKt.ColorUtils(PresentationObserver.Companion.IsEnabledMessageCompanion(), -1984061217, PresentationObserver.Companion.IsEnabledMessageCompanion(), new Object[]{this.IsEnabledMessage, this.FlutterError, (MockKVerificationScope) obj}, PresentationObserver.Companion.IsEnabledMessageCompanion(), 1984061219, PresentationObserver.Companion.IsEnabledMessageCompanion());
        }
        throw null;
    }
}
