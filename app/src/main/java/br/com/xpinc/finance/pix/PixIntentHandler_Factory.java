package br.com.xpinc.finance.pix;

import br.com.xpinc.finance.appconfig.firebase.pix.new_experience.IPixTransferFlowInFlutterFeatureToggle;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class PixIntentHandler_Factory implements Factory<PixIntentHandler> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<FlutterCrossingManager> ColorUtils;
    private final Provider<IPixTransferFlowInFlutterFeatureToggle> FlutterError;
    private final Provider<String> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixIntentHandler pixIntentHandlerIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pixIntentHandlerIsEnabledMessageCompanion;
    }

    private PixIntentHandler IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PixIntentHandler pixIntentHandler = new PixIntentHandler(this.IsEnabledMessage.get(), this.ColorUtils.get(), this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixIntentHandler;
    }
}
