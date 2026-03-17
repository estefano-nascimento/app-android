package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.data.mapper;

import android.content.res.Resources;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ToInvestmentAccountHomeMapper_Factory implements Factory<ToInvestmentAccountHomeMapper> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<Resources> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ToInvestmentAccountHomeMapper toInvestmentAccountHomeMapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 105;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return toInvestmentAccountHomeMapperIsEnabledMessageCompanion;
        }
        throw null;
    }

    private ToInvestmentAccountHomeMapper_Factory(Provider<Resources> provider) {
        this.IsEnabledMessage = provider;
    }

    private ToInvestmentAccountHomeMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ToInvestmentAccountHomeMapper toInvestmentAccountHomeMapper = new ToInvestmentAccountHomeMapper(this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 5 / 0;
        }
        return toInvestmentAccountHomeMapper;
    }

    public static ToInvestmentAccountHomeMapper_Factory ColorUtils(Provider<Resources> provider) {
        int i = 2 % 2;
        ToInvestmentAccountHomeMapper_Factory toInvestmentAccountHomeMapper_Factory = new ToInvestmentAccountHomeMapper_Factory(provider);
        int i2 = FlutterError + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return toInvestmentAccountHomeMapper_Factory;
    }
}
