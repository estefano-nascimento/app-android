package br.com.xpinc.di;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class FinanceUIModule_ProvidesFinanceRetrofitFactory implements Factory<Retrofit> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<SelectedEnvironment> ColorUtils;
    private final Provider<CustomerCache> FlutterError;
    private final Provider<CommonsNetworkWrapper> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            obj.hashCode();
            throw null;
        }
        Retrofit retrofitIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return retrofitIsEnabledMessageCompanion;
        }
        throw null;
    }

    private FinanceUIModule_ProvidesFinanceRetrofitFactory(Provider<CommonsNetworkWrapper> provider, Provider<SelectedEnvironment> provider2, Provider<CustomerCache> provider3) {
        this.IsEnabledMessage = provider;
        this.ColorUtils = provider2;
        this.FlutterError = provider3;
    }

    private Retrofit IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.IsEnabledMessage.get(), this.ColorUtils.get(), this.FlutterError.get());
        }
        ColorUtilsCompanion(this.IsEnabledMessage.get(), this.ColorUtils.get(), this.FlutterError.get());
        throw null;
    }

    public static FinanceUIModule_ProvidesFinanceRetrofitFactory FlutterError(Provider<CommonsNetworkWrapper> provider, Provider<SelectedEnvironment> provider2, Provider<CustomerCache> provider3) {
        int i = 2 % 2;
        FinanceUIModule_ProvidesFinanceRetrofitFactory financeUIModule_ProvidesFinanceRetrofitFactory = new FinanceUIModule_ProvidesFinanceRetrofitFactory(provider, provider2, provider3);
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return financeUIModule_ProvidesFinanceRetrofitFactory;
        }
        throw null;
    }

    private static Retrofit ColorUtilsCompanion(CommonsNetworkWrapper commonsNetworkWrapper, SelectedEnvironment selectedEnvironment, CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofit = (Retrofit) Preconditions.IsEnabledMessage(FinanceUIModule.IsEnabledMessage(commonsNetworkWrapper, selectedEnvironment, customerCache), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 39;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return retrofit;
    }
}
