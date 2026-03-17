package br.com.xpinc.mobile.commons.network.di;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsNetworkBuilderModule_ProvidesMoshiInstanceFactory implements Factory<Moshi> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Set<JsonAdapter.Factory>> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Moshi moshiColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return moshiColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private CommonsNetworkBuilderModule_ProvidesMoshiInstanceFactory(Provider<Set<JsonAdapter.Factory>> provider) {
        this.ColorUtils = provider;
    }

    private Moshi ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Moshi moshiIsEnabledMessage = IsEnabledMessage(this.ColorUtils.get());
        int i4 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return moshiIsEnabledMessage;
        }
        throw null;
    }

    public static CommonsNetworkBuilderModule_ProvidesMoshiInstanceFactory ColorUtils(Provider<Set<JsonAdapter.Factory>> provider) {
        int i = 2 % 2;
        CommonsNetworkBuilderModule_ProvidesMoshiInstanceFactory commonsNetworkBuilderModule_ProvidesMoshiInstanceFactory = new CommonsNetworkBuilderModule_ProvidesMoshiInstanceFactory(provider);
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return commonsNetworkBuilderModule_ProvidesMoshiInstanceFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static Moshi IsEnabledMessage(Set<JsonAdapter.Factory> set) {
        Moshi moshi;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(CommonsNetworkBuilderModule.FlutterError(set), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            moshi = (Moshi) objIsEnabledMessage;
            int i4 = 80 / 0;
        } else {
            moshi = (Moshi) objIsEnabledMessage;
        }
        int i5 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return moshi;
    }
}
