package com.bumptech.glide.load.resource.bytes;

import com.bumptech.glide.load.data.DataRewinder;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class ByteBufferRewinder implements DataRewinder<ByteBuffer> {
    private final ByteBuffer ColorUtilsCompanion;

    @Override // com.bumptech.glide.load.data.DataRewinder
    public final void FlutterError() {
    }

    @Override // com.bumptech.glide.load.data.DataRewinder
    public final /* synthetic */ ByteBuffer ColorUtilsCompanion() throws IOException {
        this.ColorUtilsCompanion.position(0);
        return this.ColorUtilsCompanion;
    }

    public ByteBufferRewinder(ByteBuffer byteBuffer) {
        this.ColorUtilsCompanion = byteBuffer;
    }

    public static class Factory implements DataRewinder.Factory<ByteBuffer> {
        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        public final /* synthetic */ DataRewinder<ByteBuffer> FlutterError(ByteBuffer byteBuffer) {
            return new ByteBufferRewinder(byteBuffer);
        }

        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        public final Class<ByteBuffer> FlutterError() {
            return ByteBuffer.class;
        }
    }
}
