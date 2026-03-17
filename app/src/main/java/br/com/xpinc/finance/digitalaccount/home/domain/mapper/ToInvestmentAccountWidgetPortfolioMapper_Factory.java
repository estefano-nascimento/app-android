package br.com.xpinc.finance.digitalaccount.home.domain.mapper;

import android.content.res.Resources;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ToInvestmentAccountWidgetPortfolioMapper_Factory implements Factory<ToInvestmentAccountWidgetPortfolioMapper> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Resources> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ToInvestmentAccountWidgetPortfolioMapper toInvestmentAccountWidgetPortfolioMapperColorUtils = ColorUtils();
        int i4 = FlutterError + 53;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return toInvestmentAccountWidgetPortfolioMapperColorUtils;
    }

    private ToInvestmentAccountWidgetPortfolioMapper_Factory(Provider<Resources> provider) {
        this.IsEnabledMessage = provider;
    }

    private ToInvestmentAccountWidgetPortfolioMapper ColorUtils() {
        int i = 2 % 2;
        ToInvestmentAccountWidgetPortfolioMapper toInvestmentAccountWidgetPortfolioMapper = new ToInvestmentAccountWidgetPortfolioMapper(this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return toInvestmentAccountWidgetPortfolioMapper;
    }

    public static ToInvestmentAccountWidgetPortfolioMapper_Factory ColorUtils(Provider<Resources> provider) {
        int i = 2 % 2;
        ToInvestmentAccountWidgetPortfolioMapper_Factory toInvestmentAccountWidgetPortfolioMapper_Factory = new ToInvestmentAccountWidgetPortfolioMapper_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 49 / 0;
        }
        return toInvestmentAccountWidgetPortfolioMapper_Factory;
    }
}
