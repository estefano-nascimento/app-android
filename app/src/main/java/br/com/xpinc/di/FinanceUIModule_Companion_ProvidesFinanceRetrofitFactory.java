package br.com.xpinc.di;

import br.com.xpinc.di.FinanceUIModule;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class FinanceUIModule_Companion_ProvidesFinanceRetrofitFactory implements Factory<Retrofit> {
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<SelectedEnvironment> ColorUtils;
    private final FinanceUIModule.Companion FlutterError;
    private final Provider<CommonsNetworkWrapper> IsEnabledMessage;
    private final Provider<CustomerCache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils();
            throw null;
        }
        Retrofit retrofitColorUtils = ColorUtils();
        int i3 = ColorUtilsCompanion + 39;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return retrofitColorUtils;
        }
        throw null;
    }

    private Retrofit ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(this.FlutterError, this.IsEnabledMessage.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Retrofit retrofitColorUtils = ColorUtils(this.FlutterError, this.IsEnabledMessage.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i3 = ColorUtilsCompanion + 59;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return retrofitColorUtils;
    }

    private static Retrofit ColorUtils(FinanceUIModule.Companion companion, CommonsNetworkWrapper commonsNetworkWrapper, SelectedEnvironment selectedEnvironment, CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.IsEnabledMessage(commonsNetworkWrapper, selectedEnvironment, customerCache), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            throw null;
        }
        Retrofit retrofit = (Retrofit) objIsEnabledMessage;
        int i4 = ToggleMessageCompanion + 7;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 82 / 0;
        }
        return retrofit;
    }
}
