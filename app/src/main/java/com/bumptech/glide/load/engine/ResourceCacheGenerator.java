package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.engine.DataFetcherGenerator;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class ResourceCacheGenerator implements DataFetcherGenerator, DataFetcher.DataCallback<Object> {
    private File ColorUtils;
    private final DataFetcherGenerator.FetcherReadyCallback ColorUtilsCompanion;
    private volatile ModelLoader.LoadData<?> FlutterError;
    private final DecodeHelper<?> IsEnabledMessage;
    private ResourceCacheKey IsEnabledMessageCompanion;
    private int Messages_gKt;
    private Key ToggleMessage;
    private int ToggleMessageCompanion;
    private List<ModelLoader<File, ?>> WakelockPlusApi;
    private int WakelockPlusApiCompanion = -1;

    ResourceCacheGenerator(DecodeHelper<?> decodeHelper, DataFetcherGenerator.FetcherReadyCallback fetcherReadyCallback) {
        this.IsEnabledMessage = decodeHelper;
        this.ColorUtilsCompanion = fetcherReadyCallback;
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    public final boolean IsEnabledMessage() {
        List<Key> listColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion();
        boolean z = false;
        if (listColorUtilsCompanion.isEmpty()) {
            return false;
        }
        DecodeHelper<?> decodeHelper = this.IsEnabledMessage;
        List<Class<?>> listColorUtils = decodeHelper.ColorUtilsCompanion.ToggleMessage.ColorUtils(decodeHelper.ToggleMessage.getClass(), decodeHelper.WakelockPlusApiCompanion, decodeHelper.ArtificialStackFrames);
        if (listColorUtils.isEmpty()) {
            if (File.class.equals(this.IsEnabledMessage.ArtificialStackFrames)) {
                return false;
            }
            StringBuilder sb = new StringBuilder("Failed to find any load path from ");
            sb.append(this.IsEnabledMessage.ToggleMessage.getClass());
            sb.append(" to ");
            sb.append(this.IsEnabledMessage.ArtificialStackFrames);
            throw new IllegalStateException(sb.toString());
        }
        while (true) {
            List<ModelLoader<File, ?>> list = this.WakelockPlusApi;
            if (list != null && this.Messages_gKt < list.size()) {
                this.FlutterError = null;
                while (!z && this.Messages_gKt < this.WakelockPlusApi.size()) {
                    List<ModelLoader<File, ?>> list2 = this.WakelockPlusApi;
                    int i = this.Messages_gKt;
                    this.Messages_gKt = i + 1;
                    this.FlutterError = list2.get(i).buildLoadData(this.ColorUtils, this.IsEnabledMessage.WakelockPlusApiCodec, this.IsEnabledMessage.IsEnabledMessage, this.IsEnabledMessage.WakelockPlusApi);
                    if (this.FlutterError != null && this.IsEnabledMessage.ColorUtils(this.FlutterError.fetcher.getDataClass())) {
                        this.FlutterError.fetcher.loadData(this.IsEnabledMessage.Messages_gKt, this);
                        z = true;
                    }
                }
                return z;
            }
            int i2 = this.WakelockPlusApiCompanion + 1;
            this.WakelockPlusApiCompanion = i2;
            if (i2 >= listColorUtils.size()) {
                int i3 = this.ToggleMessageCompanion + 1;
                this.ToggleMessageCompanion = i3;
                if (i3 >= listColorUtilsCompanion.size()) {
                    return false;
                }
                this.WakelockPlusApiCompanion = 0;
            }
            Key key = listColorUtilsCompanion.get(this.ToggleMessageCompanion);
            Class<?> cls = listColorUtils.get(this.WakelockPlusApiCompanion);
            this.IsEnabledMessageCompanion = new ResourceCacheKey(this.IsEnabledMessage.ColorUtilsCompanion.IsEnabledMessageCompanion, key, this.IsEnabledMessage.WakelockPlusApiCompanioncodec2, this.IsEnabledMessage.WakelockPlusApiCodec, this.IsEnabledMessage.IsEnabledMessage, this.IsEnabledMessage.IsEnabledMessage(cls), cls, this.IsEnabledMessage.WakelockPlusApi);
            File fileColorUtils = this.IsEnabledMessage.ColorUtils.IsEnabledMessageCompanion().ColorUtils(this.IsEnabledMessageCompanion);
            this.ColorUtils = fileColorUtils;
            if (fileColorUtils != null) {
                this.ToggleMessage = key;
                this.WakelockPlusApi = this.IsEnabledMessage.ColorUtilsCompanion.ToggleMessage.ColorUtils.getModelLoaders(fileColorUtils);
                this.Messages_gKt = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    public final void IsEnabledMessageCompanion() {
        ModelLoader.LoadData<?> loadData = this.FlutterError;
        if (loadData != null) {
            loadData.fetcher.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
    public void onDataReady(Object obj) {
        this.ColorUtilsCompanion.FlutterError(this.ToggleMessage, obj, this.FlutterError.fetcher, DataSource.RESOURCE_DISK_CACHE, this.IsEnabledMessageCompanion);
    }

    @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
    public void onLoadFailed(Exception exc) {
        this.ColorUtilsCompanion.FlutterError(this.IsEnabledMessageCompanion, exc, this.FlutterError.fetcher, DataSource.RESOURCE_DISK_CACHE);
    }
}
