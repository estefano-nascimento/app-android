package br.com.xpinc.di;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class FinanceUIModule_ProvidesFinanceApiGeeRetrofitFactory implements Factory<Retrofit> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<CommonsNetworkWrapper> ColorUtils;
    private final Provider<SelectedEnvironment> ColorUtilsCompanion;
    private final Provider<CustomerCache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            throw null;
        }
        Retrofit retrofitColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = FlutterError + 5;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return retrofitColorUtilsCompanion;
    }

    private Retrofit ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitColorUtils = ColorUtils(this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i4 = IsEnabledMessage + 87;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 68 / 0;
        }
        return retrofitColorUtils;
    }

    private static Retrofit ColorUtils(CommonsNetworkWrapper commonsNetworkWrapper, SelectedEnvironment selectedEnvironment, CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofit = (Retrofit) Preconditions.IsEnabledMessage(FinanceUIModule.FlutterError(commonsNetworkWrapper, selectedEnvironment, customerCache), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 47;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 42 / 0;
        }
        return retrofit;
    }
}
