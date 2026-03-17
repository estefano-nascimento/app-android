package br.com.xpinc.pix.withdraw.places.domain.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class PixCoordinatesMapper_Factory implements Factory<PixCoordinatesMapper> {
    private static int ColorUtils = 0;
    private static final PixCoordinatesMapper_Factory ColorUtilsCompanion = new PixCoordinatesMapper_Factory();
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PixCoordinatesMapper pixCoordinatesMapperColorUtils = ColorUtils();
        int i4 = ColorUtils + 21;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return pixCoordinatesMapperColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static PixCoordinatesMapper ColorUtils() {
        int i = 2 % 2;
        PixCoordinatesMapper pixCoordinatesMapper = new PixCoordinatesMapper();
        int i2 = ColorUtils + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return pixCoordinatesMapper;
        }
        throw null;
    }

    public static PixCoordinatesMapper_Factory FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 61;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        PixCoordinatesMapper_Factory pixCoordinatesMapper_Factory = ColorUtilsCompanion;
        int i5 = i2 + 125;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return pixCoordinatesMapper_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
