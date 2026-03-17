package com.bumptech.glide.gifdecoder;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class GifHeaderParser {
    public ByteBuffer ColorUtils;
    public GifHeader IsEnabledMessage;
    public final byte[] IsEnabledMessageCompanion = new byte[256];
    public int ColorUtilsCompanion = 0;

    public final int[] IsEnabledMessage(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.ColorUtils.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i3 < i) {
                byte b = bArr[i2];
                byte b2 = bArr[i2 + 1];
                int i4 = i2 + 3;
                iArr[i3] = (bArr[i2 + 2] & 255) | ((b & 255) << 16) | (-16777216) | ((b2 & 255) << 8);
                i3++;
                i2 = i4;
            }
        } catch (BufferUnderflowException unused) {
            this.IsEnabledMessage.WakelockPlusApiCodec = 1;
        }
        return iArr;
    }

    public final void IsEnabledMessage() {
        int iColorUtilsCompanion;
        do {
            iColorUtilsCompanion = ColorUtilsCompanion();
            this.ColorUtils.position(Math.min(this.ColorUtils.position() + iColorUtilsCompanion, this.ColorUtils.limit()));
        } while (iColorUtilsCompanion > 0);
    }

    public final void IsEnabledMessageCompanion() {
        int iColorUtilsCompanion = ColorUtilsCompanion();
        this.ColorUtilsCompanion = iColorUtilsCompanion;
        if (iColorUtilsCompanion <= 0) {
            return;
        }
        int i = 0;
        while (true) {
            try {
                int i2 = this.ColorUtilsCompanion;
                if (i >= i2) {
                    return;
                }
                int i3 = i2 - i;
                this.ColorUtils.get(this.IsEnabledMessageCompanion, i, i3);
                i += i3;
            } catch (Exception unused) {
                Log.isLoggable("GifHeaderParser", 3);
                this.IsEnabledMessage.WakelockPlusApiCodec = 1;
                return;
            }
        }
    }

    public final int ColorUtilsCompanion() {
        try {
            return this.ColorUtils.get() & 255;
        } catch (Exception unused) {
            this.IsEnabledMessage.WakelockPlusApiCodec = 1;
            return 0;
        }
    }
}
