package br.com.xpinc.financeui.bankcontacts.contacts.presentation.analytics;

import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.BankTransferContactsLobbyType;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BankContactsAnalytics_Factory implements Factory<BankContactsAnalytics> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<BankTransferContactsLobbyType> ColorUtilsCompanion;
    private final Provider<BankContactsActivity> FlutterError;
    private final Provider<IAnalytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        BankContactsAnalytics bankContactsAnalyticsColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = IsEnabledMessage + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return bankContactsAnalyticsColorUtilsCompanion;
    }

    private BankContactsAnalytics_Factory(Provider<IAnalytics> provider, Provider<BankContactsActivity> provider2, Provider<BankTransferContactsLobbyType> provider3) {
        this.IsEnabledMessageCompanion = provider;
        this.FlutterError = provider2;
        this.ColorUtilsCompanion = provider3;
    }

    private BankContactsAnalytics ColorUtilsCompanion() {
        int i = 2 % 2;
        BankContactsAnalytics bankContactsAnalytics = new BankContactsAnalytics(this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i2 = ColorUtils + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return bankContactsAnalytics;
    }

    public static BankContactsAnalytics_Factory ColorUtils(Provider<IAnalytics> provider, Provider<BankContactsActivity> provider2, Provider<BankTransferContactsLobbyType> provider3) {
        int i = 2 % 2;
        BankContactsAnalytics_Factory bankContactsAnalytics_Factory = new BankContactsAnalytics_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessage + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return bankContactsAnalytics_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
