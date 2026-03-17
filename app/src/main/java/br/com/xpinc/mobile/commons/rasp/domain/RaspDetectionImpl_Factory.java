package br.com.xpinc.mobile.commons.rasp.domain;

import android.content.Context;
import br.com.xpinc.mobile.commons.rasp.data.RaspCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class RaspDetectionImpl_Factory implements Factory<RaspDetectionImpl> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Context> ColorUtilsCompanion;
    private final Provider<RaspCache> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RaspDetectionImpl raspDetectionImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 97;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return raspDetectionImplColorUtilsCompanion;
        }
        throw null;
    }

    private RaspDetectionImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        RaspDetectionImpl raspDetectionImpl = new RaspDetectionImpl(this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return raspDetectionImpl;
        }
        throw null;
    }
}
