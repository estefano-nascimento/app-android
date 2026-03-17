package com.fasterxml.jackson.core;

import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes9.dex */
public enum JsonEncoding {
    UTF8("UTF-8", false, 8),
    UTF16_BE("UTF-16BE", true, 16),
    UTF16_LE(C.UTF16LE_NAME, false, 16),
    UTF32_BE("UTF-32BE", true, 32),
    UTF32_LE("UTF-32LE", false, 32);

    private final boolean _bigEndian;
    private final int _bits;
    private final String _javaName;

    JsonEncoding(String str, boolean z, int i) {
        this._javaName = str;
        this._bigEndian = z;
        this._bits = i;
    }

    public final boolean isBigEndian() {
        return this._bigEndian;
    }

    public final String getJavaName() {
        return this._javaName;
    }

    public final int bits() {
        return this._bits;
    }
}
