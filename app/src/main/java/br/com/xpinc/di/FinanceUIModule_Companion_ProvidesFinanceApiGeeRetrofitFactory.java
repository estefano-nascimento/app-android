package br.com.xpinc.di;

import br.com.xpinc.di.FinanceUIModule;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.flutter.plugins.webviewflutter.ResultCompat;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class FinanceUIModule_Companion_ProvidesFinanceApiGeeRetrofitFactory implements Factory<Retrofit> {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<CustomerCache> ColorUtils;
    private final Provider<SelectedEnvironment> ColorUtilsCompanion;
    private final Provider<CommonsNetworkWrapper> FlutterError;
    private final FinanceUIModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 1;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return retrofitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private Retrofit FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitFlutterError = FlutterError(this.IsEnabledMessageCompanion, this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i4 = IsEnabledMessage + 87;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return retrofitFlutterError;
    }

    private static Retrofit FlutterError(FinanceUIModule.Companion companion, CommonsNetworkWrapper commonsNetworkWrapper, SelectedEnvironment selectedEnvironment, CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = ResultCompat.Companion.IsEnabledMessage();
        Retrofit retrofit = (Retrofit) Preconditions.IsEnabledMessage((Retrofit) FinanceUIModule.Companion.IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{companion, commonsNetworkWrapper, selectedEnvironment, customerCache}, 405616182, -405616181, ResultCompat.Companion.IsEnabledMessage(), iIsEnabledMessage), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 65;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return retrofit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
