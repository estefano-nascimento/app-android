package br.com.xpinc.finance.loading.data.datasource;

import br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler;
import br.com.xpinc.finance.financecomponents.allowlist.insurance.IInsuranceFeatureFlag;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ExperienceDataSource_Factory implements Factory<ExperienceDataSource> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<SchedulerFacade> ColorUtilsCompanion;
    private final Provider<IDigitalAccountRequestHandler> IsEnabledMessage;
    private final Provider<IInsuranceFeatureFlag> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ExperienceDataSource experienceDataSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 37;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return experienceDataSourceIsEnabledMessageCompanion;
        }
        throw null;
    }

    private ExperienceDataSource IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ExperienceDataSource experienceDataSource = new ExperienceDataSource(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return experienceDataSource;
    }
}
