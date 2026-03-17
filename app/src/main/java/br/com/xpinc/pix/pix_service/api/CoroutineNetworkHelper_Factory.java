package br.com.xpinc.pix.pix_service.api;

import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CoroutineNetworkHelper_Factory implements Factory<CoroutineNetworkHelper> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Moshi> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CoroutineNetworkHelper coroutineNetworkHelperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return coroutineNetworkHelperIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private CoroutineNetworkHelper_Factory(Provider<Moshi> provider) {
        this.IsEnabledMessage = provider;
    }

    private CoroutineNetworkHelper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        CoroutineNetworkHelper coroutineNetworkHelper = new CoroutineNetworkHelper(this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return coroutineNetworkHelper;
    }

    public static CoroutineNetworkHelper_Factory ColorUtils(Provider<Moshi> provider) {
        int i = 2 % 2;
        CoroutineNetworkHelper_Factory coroutineNetworkHelper_Factory = new CoroutineNetworkHelper_Factory(provider);
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 43 / 0;
        }
        return coroutineNetworkHelper_Factory;
    }
}
