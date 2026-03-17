package com.bumptech.glide.load.engine;

import androidx.core.util.Pools;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;
import com.bumptech.glide.util.Preconditions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DecodePath<DataType, ResourceType, Transcode> {
    private final String ColorUtils;
    private final Class<DataType> ColorUtilsCompanion;
    final ResourceTranscoder<ResourceType, Transcode> FlutterError;
    private final List<? extends ResourceDecoder<DataType, ResourceType>> IsEnabledMessage;
    private final Pools.Pool<List<Throwable>> IsEnabledMessageCompanion;

    interface DecodeCallback<ResourceType> {
        Resource<ResourceType> ColorUtils(Resource<ResourceType> resource);
    }

    public DecodePath(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends ResourceDecoder<DataType, ResourceType>> list, ResourceTranscoder<ResourceType, Transcode> resourceTranscoder, Pools.Pool<List<Throwable>> pool) {
        this.ColorUtilsCompanion = cls;
        this.IsEnabledMessage = list;
        this.FlutterError = resourceTranscoder;
        this.IsEnabledMessageCompanion = pool;
        StringBuilder sb = new StringBuilder("Failed DecodePath{");
        sb.append(cls.getSimpleName());
        sb.append("->");
        sb.append(cls2.getSimpleName());
        sb.append("->");
        sb.append(cls3.getSimpleName());
        sb.append("}");
        this.ColorUtils = sb.toString();
    }

    final Resource<ResourceType> FlutterError(DataRewinder<DataType> dataRewinder, int i, int i2, Options options) throws GlideException {
        List<Throwable> list = (List) Preconditions.IsEnabledMessage(this.IsEnabledMessageCompanion.acquire());
        try {
            return ColorUtilsCompanion(dataRewinder, i, i2, options, list);
        } finally {
            this.IsEnabledMessageCompanion.release(list);
        }
    }

    private Resource<ResourceType> ColorUtilsCompanion(DataRewinder<DataType> dataRewinder, int i, int i2, Options options, List<Throwable> list) throws GlideException {
        int size = this.IsEnabledMessage.size();
        Resource<ResourceType> resourceIsEnabledMessageCompanion = null;
        for (int i3 = 0; i3 < size; i3++) {
            ResourceDecoder<DataType, ResourceType> resourceDecoder = this.IsEnabledMessage.get(i3);
            try {
                if (resourceDecoder.IsEnabledMessageCompanion(dataRewinder.ColorUtilsCompanion(), options)) {
                    resourceIsEnabledMessageCompanion = resourceDecoder.IsEnabledMessageCompanion(dataRewinder.ColorUtilsCompanion(), i, i2, options);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                list.add(e);
            }
            if (resourceIsEnabledMessageCompanion != null) {
                break;
            }
        }
        if (resourceIsEnabledMessageCompanion != null) {
            return resourceIsEnabledMessageCompanion;
        }
        throw new GlideException(this.ColorUtils, new ArrayList(list));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DecodePath{ dataClass=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", decoders=");
        sb.append(this.IsEnabledMessage);
        sb.append(", transcoder=");
        sb.append(this.FlutterError);
        sb.append('}');
        return sb.toString();
    }
}
