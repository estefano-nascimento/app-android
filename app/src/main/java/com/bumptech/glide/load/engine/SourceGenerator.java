package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.engine.DataFetcherGenerator;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.util.LogTime;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class SourceGenerator implements DataFetcherGenerator, DataFetcherGenerator.FetcherReadyCallback {
    DataCacheKey ColorUtils;
    final DecodeHelper<?> ColorUtilsCompanion;
    final DataFetcherGenerator.FetcherReadyCallback FlutterError;
    Object IsEnabledMessage;
    volatile ModelLoader.LoadData<?> IsEnabledMessageCompanion;
    private DataCacheGenerator ToggleMessage;
    private int WakelockPlusApi;

    SourceGenerator(DecodeHelper<?> decodeHelper, DataFetcherGenerator.FetcherReadyCallback fetcherReadyCallback) {
        this.ColorUtilsCompanion = decodeHelper;
        this.FlutterError = fetcherReadyCallback;
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    public final void IsEnabledMessageCompanion() {
        ModelLoader.LoadData<?> loadData = this.IsEnabledMessageCompanion;
        if (loadData != null) {
            loadData.fetcher.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    public final void ColorUtils() {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    public final void FlutterError(Key key, Object obj, DataFetcher<?> dataFetcher, DataSource dataSource, Key key2) {
        this.FlutterError.FlutterError(key, obj, dataFetcher, this.IsEnabledMessageCompanion.fetcher.getDataSource(), key);
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    public final void FlutterError(Key key, Exception exc, DataFetcher<?> dataFetcher, DataSource dataSource) {
        this.FlutterError.FlutterError(key, exc, dataFetcher, this.IsEnabledMessageCompanion.fetcher.getDataSource());
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    public final boolean IsEnabledMessage() {
        Object obj = this.IsEnabledMessage;
        if (obj != null) {
            this.IsEnabledMessage = null;
            long jFlutterError = LogTime.FlutterError();
            try {
                Encoder encoderColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion.ToggleMessage.ColorUtilsCompanion.ColorUtilsCompanion(obj.getClass());
                if (encoderColorUtilsCompanion != null) {
                    DataCacheWriter dataCacheWriter = new DataCacheWriter(encoderColorUtilsCompanion, obj, this.ColorUtilsCompanion.WakelockPlusApi);
                    this.ColorUtils = new DataCacheKey(this.IsEnabledMessageCompanion.sourceKey, this.ColorUtilsCompanion.WakelockPlusApiCompanioncodec2);
                    this.ColorUtilsCompanion.ColorUtils.IsEnabledMessageCompanion().FlutterError(this.ColorUtils, dataCacheWriter);
                    if (Log.isLoggable("SourceGenerator", 2)) {
                        LogTime.IsEnabledMessage(jFlutterError);
                    }
                    this.IsEnabledMessageCompanion.fetcher.cleanup();
                    this.ToggleMessage = new DataCacheGenerator(Collections.singletonList(this.IsEnabledMessageCompanion.sourceKey), this.ColorUtilsCompanion, this);
                } else {
                    throw new Registry.NoSourceEncoderAvailableException(obj.getClass());
                }
            } catch (Throwable th) {
                this.IsEnabledMessageCompanion.fetcher.cleanup();
                throw th;
            }
        }
        DataCacheGenerator dataCacheGenerator = this.ToggleMessage;
        if (dataCacheGenerator != null && dataCacheGenerator.IsEnabledMessage()) {
            return true;
        }
        this.ToggleMessage = null;
        this.IsEnabledMessageCompanion = null;
        boolean z = false;
        while (!z && this.WakelockPlusApi < this.ColorUtilsCompanion.IsEnabledMessageCompanion().size()) {
            List<ModelLoader.LoadData<?>> listIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
            int i = this.WakelockPlusApi;
            this.WakelockPlusApi = i + 1;
            this.IsEnabledMessageCompanion = listIsEnabledMessageCompanion.get(i);
            if (this.IsEnabledMessageCompanion != null && (this.ColorUtilsCompanion.IsEnabledMessageCompanion.ColorUtilsCompanion(this.IsEnabledMessageCompanion.fetcher.getDataSource()) || this.ColorUtilsCompanion.ColorUtils(this.IsEnabledMessageCompanion.fetcher.getDataClass()))) {
                final ModelLoader.LoadData<?> loadData = this.IsEnabledMessageCompanion;
                this.IsEnabledMessageCompanion.fetcher.loadData(this.ColorUtilsCompanion.Messages_gKt, new DataFetcher.DataCallback<Object>() { // from class: com.bumptech.glide.load.engine.SourceGenerator.1
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
                    public void onDataReady(Object obj2) {
                        SourceGenerator sourceGenerator = SourceGenerator.this;
                        ModelLoader.LoadData<?> loadData2 = loadData;
                        ModelLoader.LoadData<?> loadData3 = sourceGenerator.IsEnabledMessageCompanion;
                        if (loadData3 == null || loadData3 != loadData2) {
                            return;
                        }
                        SourceGenerator sourceGenerator2 = SourceGenerator.this;
                        ModelLoader.LoadData loadData4 = loadData;
                        DiskCacheStrategy diskCacheStrategy = sourceGenerator2.ColorUtilsCompanion.IsEnabledMessageCompanion;
                        if (obj2 != null && diskCacheStrategy.ColorUtilsCompanion(loadData4.fetcher.getDataSource())) {
                            sourceGenerator2.IsEnabledMessage = obj2;
                            sourceGenerator2.FlutterError.ColorUtils();
                        } else {
                            sourceGenerator2.FlutterError.FlutterError(loadData4.sourceKey, obj2, loadData4.fetcher, loadData4.fetcher.getDataSource(), sourceGenerator2.ColorUtils);
                        }
                    }

                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
                    public void onLoadFailed(Exception exc) {
                        SourceGenerator sourceGenerator = SourceGenerator.this;
                        ModelLoader.LoadData<?> loadData2 = loadData;
                        ModelLoader.LoadData<?> loadData3 = sourceGenerator.IsEnabledMessageCompanion;
                        if (loadData3 == null || loadData3 != loadData2) {
                            return;
                        }
                        SourceGenerator sourceGenerator2 = SourceGenerator.this;
                        ModelLoader.LoadData loadData4 = loadData;
                        sourceGenerator2.FlutterError.FlutterError(sourceGenerator2.ColorUtils, exc, loadData4.fetcher, loadData4.fetcher.getDataSource());
                    }
                });
                z = true;
            }
        }
        return z;
    }
}
