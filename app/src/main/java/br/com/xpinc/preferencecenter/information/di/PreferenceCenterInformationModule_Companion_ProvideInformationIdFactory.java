package br.com.xpinc.preferencecenter.information.di;

import br.com.xpinc.preferencecenter.information.di.PreferenceCenterInformationModule;
import br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class PreferenceCenterInformationModule_Companion_ProvideInformationIdFactory implements Factory<String> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<PreferenceCenterInformationActivity> ColorUtilsCompanion;
    private final PreferenceCenterInformationModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private String FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
        }
        int i3 = 12 / 0;
        return ColorUtils(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
    }

    private static String ColorUtils(PreferenceCenterInformationModule.Companion companion, PreferenceCenterInformationActivity preferenceCenterInformationActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = companion.IsEnabledMessageCompanion(preferenceCenterInformationActivity);
        int i4 = IsEnabledMessage + 69;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return strIsEnabledMessageCompanion;
        }
        throw null;
    }
}
