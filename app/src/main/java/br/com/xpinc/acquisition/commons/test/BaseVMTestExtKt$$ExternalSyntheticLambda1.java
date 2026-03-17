package br.com.xpinc.acquisition.commons.test;

import androidx.view.Observer;
import com.adobe.marketing.mobile.services.ui.common.PresentationObserver;
import io.mockk.MockKVerificationScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class BaseVMTestExtKt$$ExternalSyntheticLambda1 implements Function1 {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public final /* synthetic */ Object ColorUtils;
    public final /* synthetic */ Observer IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) BaseVMTestExtKt.ColorUtils(PresentationObserver.Companion.IsEnabledMessageCompanion(), 1724488407, PresentationObserver.Companion.IsEnabledMessageCompanion(), new Object[]{this.IsEnabledMessageCompanion, this.ColorUtils, (MockKVerificationScope) obj}, PresentationObserver.Companion.IsEnabledMessageCompanion(), -1724488407, PresentationObserver.Companion.IsEnabledMessageCompanion());
        int i4 = ColorUtilsCompanion + 9;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
