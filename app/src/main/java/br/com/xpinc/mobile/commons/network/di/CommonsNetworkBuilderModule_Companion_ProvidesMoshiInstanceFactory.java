package br.com.xpinc.mobile.commons.network.di;

import br.com.xpinc.mobile.commons.network.di.CommonsNetworkBuilderModule;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class CommonsNetworkBuilderModule_Companion_ProvidesMoshiInstanceFactory implements Factory<Moshi> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<Set<JsonAdapter.Factory>> FlutterError;
    private final CommonsNetworkBuilderModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            obj.hashCode();
            throw null;
        }
        Moshi moshiColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = IsEnabledMessage + 91;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return moshiColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private Moshi ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.FlutterError.get());
        }
        IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.FlutterError.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static Moshi IsEnabledMessageCompanion(CommonsNetworkBuilderModule.Companion companion, Set<JsonAdapter.Factory> set) {
        Moshi moshi;
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtils(set), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            moshi = (Moshi) objIsEnabledMessage;
            int i4 = 19 / 0;
        } else {
            moshi = (Moshi) objIsEnabledMessage;
        }
        int i5 = IsEnabledMessage + 71;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return moshi;
    }
}
