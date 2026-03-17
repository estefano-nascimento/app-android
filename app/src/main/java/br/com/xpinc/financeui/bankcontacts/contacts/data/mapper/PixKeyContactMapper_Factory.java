package br.com.xpinc.financeui.bankcontacts.contacts.data.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class PixKeyContactMapper_Factory implements Factory<PixKeyContactMapper> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static final PixKeyContactMapper_Factory IsEnabledMessageCompanion = new PixKeyContactMapper_Factory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PixKeyContactMapper pixKeyContactMapperColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 53;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return pixKeyContactMapperColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 103;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static PixKeyContactMapper ColorUtilsCompanion() {
        int i = 2 % 2;
        PixKeyContactMapper pixKeyContactMapper = new PixKeyContactMapper();
        int i2 = ColorUtils + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return pixKeyContactMapper;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PixKeyContactMapper_Factory ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PixKeyContactMapper_Factory pixKeyContactMapper_Factory = IsEnabledMessageCompanion;
        int i4 = i3 + 39;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return pixKeyContactMapper_Factory;
    }
}
