package br.com.xpinc.mobile.commons.network.crypto;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes.dex */
public final class XPCipherImpl_Factory implements Factory<XPCipherImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessage;
    private static final XPCipherImpl_Factory IsEnabledMessageCompanion = new XPCipherImpl_Factory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        XPCipherImpl xPCipherImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 == 0) {
            int i4 = 58 / 0;
        }
        return xPCipherImplIsEnabledMessageCompanion;
    }

    static {
        int i = ColorUtilsCompanion + 79;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    private static XPCipherImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        XPCipherImpl xPCipherImpl = new XPCipherImpl();
        int i2 = IsEnabledMessage + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return xPCipherImpl;
    }

    public static XPCipherImpl_Factory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
