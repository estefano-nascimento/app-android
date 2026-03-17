package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.cache.DiskCache;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
class DataCacheWriter<DataType> implements DiskCache.Writer {
    private final Options ColorUtils;
    private final Encoder<DataType> ColorUtilsCompanion;
    private final DataType IsEnabledMessageCompanion;

    DataCacheWriter(Encoder<DataType> encoder, DataType datatype, Options options) {
        this.ColorUtilsCompanion = encoder;
        this.IsEnabledMessageCompanion = datatype;
        this.ColorUtils = options;
    }

    @Override // com.bumptech.glide.load.engine.cache.DiskCache.Writer
    public final boolean IsEnabledMessage(File file) {
        return this.ColorUtilsCompanion.encode(this.IsEnabledMessageCompanion, file, this.ColorUtils);
    }
}
