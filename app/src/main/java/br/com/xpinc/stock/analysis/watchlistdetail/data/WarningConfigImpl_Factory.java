package br.com.xpinc.stock.analysis.watchlistdetail.data;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class WarningConfigImpl_Factory implements Factory<WarningConfigImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<SharedPreferences> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        WarningConfigImpl warningConfigImplIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 83;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 35 / 0;
        }
        return warningConfigImplIsEnabledMessage;
    }

    private WarningConfigImpl_Factory(Provider<SharedPreferences> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private WarningConfigImpl IsEnabledMessage() {
        int i = 2 % 2;
        WarningConfigImpl warningConfigImpl = new WarningConfigImpl(this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 121;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 34 / 0;
        }
        return warningConfigImpl;
    }

    public static WarningConfigImpl_Factory IsEnabledMessage(Provider<SharedPreferences> provider) {
        int i = 2 % 2;
        WarningConfigImpl_Factory warningConfigImpl_Factory = new WarningConfigImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return warningConfigImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
