package br.com.xpinc.credit.rotativeloan.data.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanHomeMapperImpl_Factory implements Factory<RotativeLoanHomeMapperImpl> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static final RotativeLoanHomeMapperImpl_Factory IsEnabledMessageCompanion = new RotativeLoanHomeMapperImpl_Factory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        RotativeLoanHomeMapperImpl rotativeLoanHomeMapperImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtils + 35;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return rotativeLoanHomeMapperImplIsEnabledMessageCompanion;
        }
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 53;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    private static RotativeLoanHomeMapperImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        RotativeLoanHomeMapperImpl rotativeLoanHomeMapperImpl = new RotativeLoanHomeMapperImpl();
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanHomeMapperImpl;
    }

    public static RotativeLoanHomeMapperImpl_Factory ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 57;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        RotativeLoanHomeMapperImpl_Factory rotativeLoanHomeMapperImpl_Factory = IsEnabledMessageCompanion;
        int i5 = i2 + 17;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return rotativeLoanHomeMapperImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
