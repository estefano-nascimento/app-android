package com.bumptech.glide.load.engine.bitmap_recycle;

/* JADX INFO: loaded from: classes4.dex */
public final class ByteArrayAdapter implements ArrayAdapterInterface<byte[]> {
    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayAdapterInterface
    public final int IsEnabledMessageCompanion() {
        return 1;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayAdapterInterface
    public final /* bridge */ /* synthetic */ int IsEnabledMessage(byte[] bArr) {
        return bArr.length;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayAdapterInterface
    public final /* bridge */ /* synthetic */ byte[] IsEnabledMessage(int i) {
        return new byte[i];
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayAdapterInterface
    public final String ColorUtils() {
        return "ByteArrayPool";
    }
}
