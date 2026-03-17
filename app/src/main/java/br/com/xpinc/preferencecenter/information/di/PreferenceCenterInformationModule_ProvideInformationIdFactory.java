package br.com.xpinc.preferencecenter.information.di;

import br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PreferenceCenterInformationModule_ProvideInformationIdFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<PreferenceCenterInformationActivity> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtilsCompanion;
    }

    private PreferenceCenterInformationModule_ProvideInformationIdFactory(Provider<PreferenceCenterInformationActivity> provider) {
        this.ColorUtils = provider;
    }

    private String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(this.ColorUtils.get());
        }
        int i3 = 84 / 0;
        return IsEnabledMessage(this.ColorUtils.get());
    }

    public static PreferenceCenterInformationModule_ProvideInformationIdFactory IsEnabledMessageCompanion(Provider<PreferenceCenterInformationActivity> provider) {
        int i = 2 % 2;
        PreferenceCenterInformationModule_ProvideInformationIdFactory preferenceCenterInformationModule_ProvideInformationIdFactory = new PreferenceCenterInformationModule_ProvideInformationIdFactory(provider);
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterInformationModule_ProvideInformationIdFactory;
    }

    private static String IsEnabledMessage(PreferenceCenterInformationActivity preferenceCenterInformationActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = PreferenceCenterInformationModule.ColorUtils(preferenceCenterInformationActivity);
        if (i3 != 0) {
            int i4 = 76 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 65 / 0;
        }
        return strColorUtils;
    }
}
