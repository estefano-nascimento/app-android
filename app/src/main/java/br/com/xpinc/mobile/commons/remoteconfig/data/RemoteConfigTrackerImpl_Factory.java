package br.com.xpinc.mobile.commons.remoteconfig.data;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class RemoteConfigTrackerImpl_Factory implements Factory<RemoteConfigTrackerImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<SharedPreferences> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RemoteConfigTrackerImpl remoteConfigTrackerImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return remoteConfigTrackerImplIsEnabledMessageCompanion;
    }

    private RemoteConfigTrackerImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        RemoteConfigTrackerImpl remoteConfigTrackerImpl = new RemoteConfigTrackerImpl(this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return remoteConfigTrackerImpl;
        }
        throw null;
    }
}
