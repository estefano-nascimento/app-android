package com.bumptech.glide.load.resource.bytes;

import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public class BytesResource implements Resource<byte[]> {
    private final byte[] ColorUtils;

    @Override // com.bumptech.glide.load.engine.Resource
    public final void IsEnabledMessage() {
    }

    public BytesResource(byte[] bArr) {
        this.ColorUtils = (byte[]) Preconditions.IsEnabledMessage(bArr);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final int IsEnabledMessageCompanion() {
        return this.ColorUtils.length;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final /* bridge */ /* synthetic */ byte[] FlutterError() {
        return this.ColorUtils;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final Class<byte[]> ColorUtilsCompanion() {
        return byte[].class;
    }
}
