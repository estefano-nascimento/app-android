package com.bumptech.glide.load;

import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public interface ImageHeaderParser {
    int ColorUtils(InputStream inputStream, ArrayPool arrayPool) throws IOException;

    ImageType ColorUtils(InputStream inputStream) throws IOException;

    ImageType ColorUtils(ByteBuffer byteBuffer) throws IOException;

    public enum ImageType {
        GIF(true),
        JPEG(false),
        RAW(false),
        PNG_A(true),
        PNG(false),
        WEBP_A(true),
        WEBP(false),
        UNKNOWN(false);

        private final boolean ColorUtils;

        ImageType(boolean z) {
            this.ColorUtils = z;
        }

        public final boolean hasAlpha() {
            return this.ColorUtils;
        }
    }
}
