package br.com.xpinc.finance.digitalaccount.home.domain.pattern;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ShowDigitalHomeAccountDisclaimer_Factory implements Factory<ShowDigitalHomeAccountDisclaimer> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<SharedPreferences> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            throw null;
        }
        ShowDigitalHomeAccountDisclaimer showDigitalHomeAccountDisclaimerIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return showDigitalHomeAccountDisclaimerIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    private ShowDigitalHomeAccountDisclaimer_Factory(Provider<SharedPreferences> provider) {
        this.ColorUtils = provider;
    }

    private ShowDigitalHomeAccountDisclaimer IsEnabledMessage() {
        int i = 2 % 2;
        ShowDigitalHomeAccountDisclaimer showDigitalHomeAccountDisclaimer = new ShowDigitalHomeAccountDisclaimer(this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return showDigitalHomeAccountDisclaimer;
    }

    public static ShowDigitalHomeAccountDisclaimer_Factory ColorUtilsCompanion(Provider<SharedPreferences> provider) {
        int i = 2 % 2;
        ShowDigitalHomeAccountDisclaimer_Factory showDigitalHomeAccountDisclaimer_Factory = new ShowDigitalHomeAccountDisclaimer_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return showDigitalHomeAccountDisclaimer_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
