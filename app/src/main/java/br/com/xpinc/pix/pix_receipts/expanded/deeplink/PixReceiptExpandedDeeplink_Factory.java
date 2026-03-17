package br.com.xpinc.pix.pix_receipts.expanded.deeplink;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class PixReceiptExpandedDeeplink_Factory implements Factory<PixReceiptExpandedDeeplink> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static final PixReceiptExpandedDeeplink_Factory IsEnabledMessageCompanion = new PixReceiptExpandedDeeplink_Factory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PixReceiptExpandedDeeplink pixReceiptExpandedDeeplinkFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 27;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 35 / 0;
        }
        return pixReceiptExpandedDeeplinkFlutterError;
    }

    static {
        int i = FlutterError + 119;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static PixReceiptExpandedDeeplink FlutterError() {
        int i = 2 % 2;
        PixReceiptExpandedDeeplink pixReceiptExpandedDeeplink = new PixReceiptExpandedDeeplink();
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 9 / 0;
        }
        return pixReceiptExpandedDeeplink;
    }

    public static PixReceiptExpandedDeeplink_Factory IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 19;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PixReceiptExpandedDeeplink_Factory pixReceiptExpandedDeeplink_Factory = IsEnabledMessageCompanion;
        int i4 = i2 + 9;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return pixReceiptExpandedDeeplink_Factory;
    }
}
