package br.com.xpinc.mobile.commons.session.wlobservablecache.data;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class WLObservableCacheImpl_Factory<T> implements Factory<WLObservableCacheImpl<T>> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<String> ColorUtilsCompanion;
    private final Provider<SharedPreferences> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        WLObservableCacheImpl<T> wLObservableCacheImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 13;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return wLObservableCacheImplColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private WLObservableCacheImpl<T> ColorUtilsCompanion() {
        int i = 2 % 2;
        WLObservableCacheImpl<T> wLObservableCacheImpl = new WLObservableCacheImpl<>(this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return wLObservableCacheImpl;
    }
}
