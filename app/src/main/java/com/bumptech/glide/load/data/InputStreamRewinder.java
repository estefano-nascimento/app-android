package com.bumptech.glide.load.data;

import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class InputStreamRewinder implements DataRewinder<InputStream> {
    public final RecyclableBufferedInputStream ColorUtilsCompanion;

    @Override // com.bumptech.glide.load.data.DataRewinder
    public final /* synthetic */ InputStream ColorUtilsCompanion() throws IOException {
        this.ColorUtilsCompanion.reset();
        return this.ColorUtilsCompanion;
    }

    public InputStreamRewinder(InputStream inputStream, ArrayPool arrayPool) {
        RecyclableBufferedInputStream recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream, arrayPool);
        this.ColorUtilsCompanion = recyclableBufferedInputStream;
        recyclableBufferedInputStream.mark(5242880);
    }

    @Override // com.bumptech.glide.load.data.DataRewinder
    public final void FlutterError() {
        this.ColorUtilsCompanion.IsEnabledMessage();
    }

    public static final class Factory implements DataRewinder.Factory<InputStream> {
        private final ArrayPool ColorUtilsCompanion;

        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        public final /* synthetic */ DataRewinder<InputStream> FlutterError(InputStream inputStream) {
            return new InputStreamRewinder(inputStream, this.ColorUtilsCompanion);
        }

        public Factory(ArrayPool arrayPool) {
            this.ColorUtilsCompanion = arrayPool;
        }

        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        public final Class<InputStream> FlutterError() {
            return InputStream.class;
        }
    }
}
