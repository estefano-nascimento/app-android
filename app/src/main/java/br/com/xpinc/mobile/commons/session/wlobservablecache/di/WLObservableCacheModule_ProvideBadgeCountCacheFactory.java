package br.com.xpinc.mobile.commons.session.wlobservablecache.di;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.session.wlobservablecache.data.WLObservableCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class WLObservableCacheModule_ProvideBadgeCountCacheFactory implements Factory<WLObservableCache<Integer>> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<SharedPreferences> ColorUtils;
    private final WLObservableCacheModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        WLObservableCache<Integer> wLObservableCacheFlutterError = FlutterError();
        int i3 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return wLObservableCacheFlutterError;
    }

    private WLObservableCache<Integer> FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        WLObservableCache<Integer> wLObservableCacheColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.ColorUtils.get());
        int i4 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return wLObservableCacheColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static WLObservableCache<Integer> ColorUtilsCompanion(WLObservableCacheModule wLObservableCacheModule, SharedPreferences sharedPreferences) {
        WLObservableCache<Integer> wLObservableCache;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(wLObservableCacheModule.IsEnabledMessageCompanion(sharedPreferences), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            wLObservableCache = (WLObservableCache) objIsEnabledMessage;
            int i4 = 14 / 0;
        } else {
            wLObservableCache = (WLObservableCache) objIsEnabledMessage;
        }
        int i5 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return wLObservableCache;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
