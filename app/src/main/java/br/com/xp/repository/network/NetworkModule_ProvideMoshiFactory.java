package br.com.xp.repository.network;

import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import kotlinx.serialization.json.internal.JsonToStringWriter;

/* JADX INFO: loaded from: classes.dex */
public final class NetworkModule_ProvideMoshiFactory implements Factory<Moshi> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Moshi> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Moshi moshiFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return moshiFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private NetworkModule_ProvideMoshiFactory(Provider<Moshi> provider) {
        this.ColorUtils = provider;
    }

    private Moshi FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Moshi moshiColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils.get());
        int i4 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return moshiColorUtilsCompanion;
    }

    public static NetworkModule_ProvideMoshiFactory FlutterError(Provider<Moshi> provider) {
        int i = 2 % 2;
        NetworkModule_ProvideMoshiFactory networkModule_ProvideMoshiFactory = new NetworkModule_ProvideMoshiFactory(provider);
        int i2 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return networkModule_ProvideMoshiFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static Moshi ColorUtilsCompanion(Moshi moshi) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        Moshi moshi2 = (Moshi) Preconditions.IsEnabledMessage((Moshi) NetworkModule.ColorUtils(-2074293056, new Object[]{moshi}, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), 2074293056), "Cannot return null from a non-@Nullable @Provides method");
        int i3 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return moshi2;
    }
}
