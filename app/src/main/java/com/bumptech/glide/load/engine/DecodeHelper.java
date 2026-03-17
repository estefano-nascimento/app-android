package com.bumptech.glide.load.engine;

import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.resource.UnitTransformation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class DecodeHelper<Transcode> {
    Class<Transcode> ArtificialStackFrames;
    DecodeJob.DiskCacheProvider ColorUtils;
    GlideContext ColorUtilsCompanion;
    boolean FlutterError;
    private boolean ICustomTabsCallback;
    private boolean ICustomTabsCallbackDefault;
    int IsEnabledMessage;
    DiskCacheStrategy IsEnabledMessageCompanion;
    Priority Messages_gKt;
    Object ToggleMessage;
    boolean ToggleMessageCompanion;
    Options WakelockPlusApi;
    int WakelockPlusApiCodec;
    Class<?> WakelockPlusApiCompanion;
    Map<Class<?>, Transformation<?>> WakelockPlusApiCompanionExternalSyntheticLambda0;
    Key WakelockPlusApiCompanioncodec2;
    private final List<ModelLoader.LoadData<?>> _BOUNDARY = new ArrayList();
    private final List<Key> WakelockPlusApiCompanionExternalSyntheticLambda1 = new ArrayList();

    DecodeHelper() {
    }

    final void IsEnabledMessage() {
        this.ColorUtilsCompanion = null;
        this.ToggleMessage = null;
        this.WakelockPlusApiCompanioncodec2 = null;
        this.WakelockPlusApiCompanion = null;
        this.ArtificialStackFrames = null;
        this.WakelockPlusApi = null;
        this.Messages_gKt = null;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
        this.IsEnabledMessageCompanion = null;
        this._BOUNDARY.clear();
        this.ICustomTabsCallback = false;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.clear();
        this.ICustomTabsCallbackDefault = false;
    }

    final boolean ColorUtils(Class<?> cls) {
        return this.ColorUtilsCompanion.ToggleMessage.IsEnabledMessageCompanion(cls, this.WakelockPlusApiCompanion, this.ArtificialStackFrames) != null;
    }

    final <Z> Transformation<Z> IsEnabledMessage(Class<Z> cls) {
        Transformation<Z> transformation = (Transformation) this.WakelockPlusApiCompanionExternalSyntheticLambda0.get(cls);
        if (transformation == null) {
            Iterator<Map.Entry<Class<?>, Transformation<?>>> it = this.WakelockPlusApiCompanionExternalSyntheticLambda0.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, Transformation<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    transformation = (Transformation) next.getValue();
                    break;
                }
            }
        }
        if (transformation != null) {
            return transformation;
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.isEmpty() && this.ToggleMessageCompanion) {
            StringBuilder sb = new StringBuilder("Missing transformation for ");
            sb.append(cls);
            sb.append(". If you wish to ignore unknown resource types, use the optional transformation methods.");
            throw new IllegalArgumentException(sb.toString());
        }
        return UnitTransformation.IsEnabledMessage();
    }

    final List<ModelLoader.LoadData<?>> IsEnabledMessageCompanion() {
        if (!this.ICustomTabsCallback) {
            this.ICustomTabsCallback = true;
            this._BOUNDARY.clear();
            Registry registry = this.ColorUtilsCompanion.ToggleMessage;
            List modelLoaders = registry.ColorUtils.getModelLoaders(this.ToggleMessage);
            int size = modelLoaders.size();
            for (int i = 0; i < size; i++) {
                ModelLoader.LoadData<?> loadDataBuildLoadData = ((ModelLoader) modelLoaders.get(i)).buildLoadData(this.ToggleMessage, this.WakelockPlusApiCodec, this.IsEnabledMessage, this.WakelockPlusApi);
                if (loadDataBuildLoadData != null) {
                    this._BOUNDARY.add(loadDataBuildLoadData);
                }
            }
        }
        return this._BOUNDARY;
    }

    final List<Key> ColorUtilsCompanion() {
        if (!this.ICustomTabsCallbackDefault) {
            this.ICustomTabsCallbackDefault = true;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.clear();
            List<ModelLoader.LoadData<?>> listIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int size = listIsEnabledMessageCompanion.size();
            for (int i = 0; i < size; i++) {
                ModelLoader.LoadData<?> loadData = listIsEnabledMessageCompanion.get(i);
                if (!this.WakelockPlusApiCompanionExternalSyntheticLambda1.contains(loadData.sourceKey)) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.add(loadData.sourceKey);
                }
                for (int i2 = 0; i2 < loadData.alternateKeys.size(); i2++) {
                    if (!this.WakelockPlusApiCompanionExternalSyntheticLambda1.contains(loadData.alternateKeys.get(i2))) {
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1.add(loadData.alternateKeys.get(i2));
                    }
                }
            }
        }
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }
}
