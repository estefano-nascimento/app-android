package br.com.xpinc.mobile.commons.useragent.data;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class UserAgentRepositoryImpl_Factory implements Factory<UserAgentRepositoryImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<String> ColorUtils;
    private final Provider<Context> ColorUtilsCompanion;
    private final Provider<String> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private UserAgentRepositoryImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        UserAgentRepositoryImpl userAgentRepositoryImpl = new UserAgentRepositoryImpl(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessage + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return userAgentRepositoryImpl;
    }
}
