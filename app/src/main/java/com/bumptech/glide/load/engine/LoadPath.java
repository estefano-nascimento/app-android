package com.bumptech.glide.load.engine;

import androidx.core.util.Pools;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.util.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class LoadPath<Data, ResourceType, Transcode> {
    private final List<? extends DecodePath<Data, ResourceType, Transcode>> ColorUtils;
    private final String ColorUtilsCompanion;
    private final Class<Data> IsEnabledMessage;
    private final Pools.Pool<List<Throwable>> IsEnabledMessageCompanion;

    public LoadPath(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<DecodePath<Data, ResourceType, Transcode>> list, Pools.Pool<List<Throwable>> pool) {
        this.IsEnabledMessage = cls;
        this.IsEnabledMessageCompanion = pool;
        this.ColorUtils = (List) Preconditions.FlutterError(list);
        StringBuilder sb = new StringBuilder("Failed LoadPath{");
        sb.append(cls.getSimpleName());
        sb.append("->");
        sb.append(cls2.getSimpleName());
        sb.append("->");
        sb.append(cls3.getSimpleName());
        sb.append("}");
        this.ColorUtilsCompanion = sb.toString();
    }

    public final Resource<Transcode> ColorUtilsCompanion(DataRewinder<Data> dataRewinder, Options options, int i, int i2, DecodePath.DecodeCallback<ResourceType> decodeCallback) throws GlideException {
        List<Throwable> list = (List) Preconditions.IsEnabledMessage(this.IsEnabledMessageCompanion.acquire());
        try {
            return FlutterError(dataRewinder, options, i, i2, decodeCallback, list);
        } finally {
            this.IsEnabledMessageCompanion.release(list);
        }
    }

    private Resource<Transcode> FlutterError(DataRewinder<Data> dataRewinder, Options options, int i, int i2, DecodePath.DecodeCallback<ResourceType> decodeCallback, List<Throwable> list) throws GlideException {
        int size = this.ColorUtils.size();
        Resource<Transcode> resourceIsEnabledMessage = null;
        for (int i3 = 0; i3 < size; i3++) {
            DecodePath<Data, ResourceType, Transcode> decodePath = this.ColorUtils.get(i3);
            try {
                resourceIsEnabledMessage = decodePath.FlutterError.IsEnabledMessage(decodeCallback.ColorUtils(decodePath.FlutterError(dataRewinder, i, i2, options)), options);
            } catch (GlideException e) {
                list.add(e);
            }
            if (resourceIsEnabledMessage != null) {
                break;
            }
        }
        if (resourceIsEnabledMessage != null) {
            return resourceIsEnabledMessage;
        }
        throw new GlideException(this.ColorUtilsCompanion, new ArrayList(list));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LoadPath{decodePaths=");
        sb.append(Arrays.toString(this.ColorUtils.toArray()));
        sb.append('}');
        return sb.toString();
    }
}
