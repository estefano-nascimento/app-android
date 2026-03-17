package br.com.xp.shared.repositories.warnings;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class WarningConfigImpl_Factory implements Factory<WarningConfigImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<SharedPreferences> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        WarningConfigImpl warningConfigImplIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 5;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return warningConfigImplIsEnabledMessage;
    }

    private WarningConfigImpl IsEnabledMessage() {
        int i = 2 % 2;
        WarningConfigImpl warningConfigImpl = new WarningConfigImpl(this.IsEnabledMessage.get());
        int i2 = ColorUtils + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return warningConfigImpl;
    }
}
