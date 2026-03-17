package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.engine.DataFetcherGenerator;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class DataCacheGenerator implements DataFetcherGenerator, DataFetcher.DataCallback<Object> {
    private File ColorUtils;
    private final DataFetcherGenerator.FetcherReadyCallback ColorUtilsCompanion;
    private final List<Key> FlutterError;
    private volatile ModelLoader.LoadData<?> IsEnabledMessage;
    private final DecodeHelper<?> IsEnabledMessageCompanion;
    private List<ModelLoader<File, ?>> Messages_gKt;
    private int ToggleMessage;
    private Key ToggleMessageCompanion;
    private int WakelockPlusApiCompanion;

    DataCacheGenerator(DecodeHelper<?> decodeHelper, DataFetcherGenerator.FetcherReadyCallback fetcherReadyCallback) {
        this(decodeHelper.ColorUtilsCompanion(), decodeHelper, fetcherReadyCallback);
    }

    DataCacheGenerator(List<Key> list, DecodeHelper<?> decodeHelper, DataFetcherGenerator.FetcherReadyCallback fetcherReadyCallback) {
        this.ToggleMessage = -1;
        this.FlutterError = list;
        this.IsEnabledMessageCompanion = decodeHelper;
        this.ColorUtilsCompanion = fetcherReadyCallback;
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    public final boolean IsEnabledMessage() {
        while (true) {
            List<ModelLoader<File, ?>> list = this.Messages_gKt;
            boolean z = false;
            if (list != null && this.WakelockPlusApiCompanion < list.size()) {
                this.IsEnabledMessage = null;
                while (!z && this.WakelockPlusApiCompanion < this.Messages_gKt.size()) {
                    List<ModelLoader<File, ?>> list2 = this.Messages_gKt;
                    int i = this.WakelockPlusApiCompanion;
                    this.WakelockPlusApiCompanion = i + 1;
                    this.IsEnabledMessage = list2.get(i).buildLoadData(this.ColorUtils, this.IsEnabledMessageCompanion.WakelockPlusApiCodec, this.IsEnabledMessageCompanion.IsEnabledMessage, this.IsEnabledMessageCompanion.WakelockPlusApi);
                    if (this.IsEnabledMessage != null) {
                        DecodeHelper<?> decodeHelper = this.IsEnabledMessageCompanion;
                        if (decodeHelper.ColorUtilsCompanion.ToggleMessage.IsEnabledMessageCompanion(this.IsEnabledMessage.fetcher.getDataClass(), decodeHelper.WakelockPlusApiCompanion, decodeHelper.ArtificialStackFrames) != null) {
                            this.IsEnabledMessage.fetcher.loadData(this.IsEnabledMessageCompanion.Messages_gKt, this);
                            z = true;
                        }
                    }
                }
                return z;
            }
            int i2 = this.ToggleMessage + 1;
            this.ToggleMessage = i2;
            if (i2 >= this.FlutterError.size()) {
                return false;
            }
            Key key = this.FlutterError.get(this.ToggleMessage);
            File fileColorUtils = this.IsEnabledMessageCompanion.ColorUtils.IsEnabledMessageCompanion().ColorUtils(new DataCacheKey(key, this.IsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2));
            this.ColorUtils = fileColorUtils;
            if (fileColorUtils != null) {
                this.ToggleMessageCompanion = key;
                this.Messages_gKt = this.IsEnabledMessageCompanion.ColorUtilsCompanion.ToggleMessage.ColorUtils.getModelLoaders(fileColorUtils);
                this.WakelockPlusApiCompanion = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    public final void IsEnabledMessageCompanion() {
        ModelLoader.LoadData<?> loadData = this.IsEnabledMessage;
        if (loadData != null) {
            loadData.fetcher.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
    public void onDataReady(Object obj) {
        this.ColorUtilsCompanion.FlutterError(this.ToggleMessageCompanion, obj, this.IsEnabledMessage.fetcher, DataSource.DATA_DISK_CACHE, this.ToggleMessageCompanion);
    }

    @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
    public void onLoadFailed(Exception exc) {
        this.ColorUtilsCompanion.FlutterError(this.ToggleMessageCompanion, exc, this.IsEnabledMessage.fetcher, DataSource.DATA_DISK_CACHE);
    }
}
