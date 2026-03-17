package br.com.xp.repository.network;

import br.com.xp.repository.network.NetworkModule;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class NetworkModule_Companion_ProvideMoshiFactory implements Factory<Moshi> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final NetworkModule.Companion ColorUtils;
    private final Provider<Moshi> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            throw null;
        }
        Moshi moshiIsEnabledMessage = IsEnabledMessage();
        int i3 = FlutterError + 73;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 31 / 0;
        }
        return moshiIsEnabledMessage;
    }

    private Moshi IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(this.ColorUtils, this.IsEnabledMessage.get());
        }
        IsEnabledMessageCompanion(this.ColorUtils, this.IsEnabledMessage.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static Moshi IsEnabledMessageCompanion(NetworkModule.Companion companion, Moshi moshi) {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.FlutterError(moshi), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        Moshi moshi2 = (Moshi) objIsEnabledMessage;
        int i4 = IsEnabledMessageCompanion + 109;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return moshi2;
        }
        obj.hashCode();
        throw null;
    }
}
