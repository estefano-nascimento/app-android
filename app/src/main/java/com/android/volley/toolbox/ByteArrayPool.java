package com.android.volley.toolbox;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ByteArrayPool {
    protected static final Comparator<byte[]> ColorUtilsCompanion = new Comparator<byte[]>() { // from class: com.android.volley.toolbox.ByteArrayPool.1
        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(byte[] bArr, byte[] bArr2) {
            return bArr.length - bArr2.length;
        }
    };
    private final List<byte[]> FlutterError = new ArrayList();
    private final List<byte[]> IsEnabledMessage = new ArrayList(64);
    private int ColorUtils = 0;
    private final int IsEnabledMessageCompanion = 4096;

    public final byte[] IsEnabledMessageCompanion(int i) {
        synchronized (this) {
            for (int i2 = 0; i2 < this.IsEnabledMessage.size(); i2++) {
                byte[] bArr = this.IsEnabledMessage.get(i2);
                if (bArr.length >= i) {
                    this.ColorUtils -= bArr.length;
                    this.IsEnabledMessage.remove(i2);
                    this.FlutterError.remove(bArr);
                    return bArr;
                }
            }
            return new byte[i];
        }
    }

    public final void IsEnabledMessage(byte[] bArr) {
        synchronized (this) {
            if (bArr != null) {
                if (bArr.length <= this.IsEnabledMessageCompanion) {
                    this.FlutterError.add(bArr);
                    int iBinarySearch = Collections.binarySearch(this.IsEnabledMessage, bArr, ColorUtilsCompanion);
                    if (iBinarySearch < 0) {
                        iBinarySearch = (-iBinarySearch) - 1;
                    }
                    this.IsEnabledMessage.add(iBinarySearch, bArr);
                    this.ColorUtils += bArr.length;
                    synchronized (this) {
                        while (this.ColorUtils > this.IsEnabledMessageCompanion) {
                            byte[] bArrRemove = this.FlutterError.remove(0);
                            this.IsEnabledMessage.remove(bArrRemove);
                            this.ColorUtils -= bArrRemove.length;
                        }
                    }
                }
            }
        }
    }
}
