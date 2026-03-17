package com.google.zxing.oned.rss.expanded.decoders;

import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public final class DecodedChar extends DecodedObject {
    public static int ColorUtils = 0;
    static final char FNC1 = '$';
    public static int IsEnabledMessageCompanion;
    private final char value;

    DecodedChar(int i, char c) {
        super(i);
        this.value = c;
    }

    public static int FlutterError() {
        int i = IsEnabledMessageCompanion;
        int i2 = i % 7708102;
        IsEnabledMessageCompanion = i + 1;
        if (i2 != 0) {
            return ColorUtils;
        }
        int iNextInt = new Random().nextInt();
        ColorUtils = iNextInt;
        return iNextInt;
    }

    final boolean isFNC1() {
        return this.value == '$';
    }

    final char getValue() {
        return this.value;
    }
}
