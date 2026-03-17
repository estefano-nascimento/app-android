package br.com.xpinc.mobile.commons.network.di;

import br.com.xpinc.mobile.commons.network.di.CommonsNetworkBuilderModule;
import br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class CommonsNetworkBuilderModule_Companion_ProvidesRetrofitApiGeeFactory implements Factory<Retrofit> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final CommonsNetworkBuilderModule.Companion ColorUtils;
    private final Provider<CommonsNetworkWrapper> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 == 0) {
            int i4 = 14 / 0;
        }
        return retrofitIsEnabledMessageCompanion;
    }

    private Retrofit IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils, this.IsEnabledMessage.get());
        int i4 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return retrofitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static Retrofit ColorUtilsCompanion(CommonsNetworkBuilderModule.Companion companion, CommonsNetworkWrapper commonsNetworkWrapper) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofit = (Retrofit) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(commonsNetworkWrapper), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return retrofit;
    }
}
