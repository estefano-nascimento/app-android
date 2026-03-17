package br.com.xpinc.commons.geolocation;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class GeolocationUtilImpl_Factory implements Factory<GeolocationUtilImpl> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<Context> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        GeolocationUtilImpl geolocationUtilImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 31;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 15 / 0;
        }
        return geolocationUtilImplIsEnabledMessageCompanion;
    }

    private GeolocationUtilImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        GeolocationUtilImpl geolocationUtilImpl = new GeolocationUtilImpl(this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return geolocationUtilImpl;
    }
}
