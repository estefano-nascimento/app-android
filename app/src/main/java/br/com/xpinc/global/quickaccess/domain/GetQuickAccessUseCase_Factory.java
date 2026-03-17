package br.com.xpinc.global.quickaccess.domain;

import br.com.xpinc.global.quickaccess.data.QuickAccessRepository;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.widgets.data.WidgetsCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class GetQuickAccessUseCase_Factory implements Factory<GetQuickAccessUseCase> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<QuickAccessRepository> ColorUtils;
    private final Provider<CustomerCache> ColorUtilsCompanion;
    private final Provider<WidgetsCache> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        GetQuickAccessUseCase getQuickAccessUseCaseColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return getQuickAccessUseCaseColorUtils;
    }

    private GetQuickAccessUseCase ColorUtils() {
        int i = 2 % 2;
        GetQuickAccessUseCase getQuickAccessUseCase = new GetQuickAccessUseCase(this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return getQuickAccessUseCase;
    }
}
