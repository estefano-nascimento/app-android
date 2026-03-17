package com.google.zxing.qrcode.encoder;

/* JADX INFO: loaded from: classes10.dex */
final class BlockPair {
    private final byte[] dataBytes;
    private final byte[] errorCorrectionBytes;

    BlockPair(byte[] bArr, byte[] bArr2) {
        this.dataBytes = bArr;
        this.errorCorrectionBytes = bArr2;
    }

    public final byte[] getErrorCorrectionBytes() {
        return this.errorCorrectionBytes;
    }

    public final byte[] getDataBytes() {
        return this.dataBytes;
    }
}
