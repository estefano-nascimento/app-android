package br.com.xpinc.financecomponenents.qrcode;

import android.content.ContentResolver;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class QRCodeDecoder_Factory implements Factory<QRCodeDecoder> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<ContentResolver> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        QRCodeDecoder qRCodeDecoderColorUtils;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            qRCodeDecoderColorUtils = ColorUtils();
            int i3 = 41 / 0;
        } else {
            qRCodeDecoderColorUtils = ColorUtils();
        }
        int i4 = IsEnabledMessage + 71;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return qRCodeDecoderColorUtils;
    }

    private QRCodeDecoder ColorUtils() {
        int i = 2 % 2;
        QRCodeDecoder qRCodeDecoder = new QRCodeDecoder(this.FlutterError.get());
        int i2 = IsEnabledMessage + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return qRCodeDecoder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
