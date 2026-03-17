package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
class EngineResource<Z> implements Resource<Z> {
    private final boolean ColorUtils;
    private int ColorUtilsCompanion;
    final Resource<Z> FlutterError;
    private boolean IsEnabledMessage;
    final boolean IsEnabledMessageCompanion;
    private final Key WakelockPlusApi;
    private final ResourceListener WakelockPlusApiCompanion;

    interface ResourceListener {
        void IsEnabledMessage(Key key, EngineResource<?> engineResource);
    }

    EngineResource(Resource<Z> resource, boolean z, boolean z2, Key key, ResourceListener resourceListener) {
        this.FlutterError = (Resource) Preconditions.IsEnabledMessage(resource);
        this.IsEnabledMessageCompanion = z;
        this.ColorUtils = z2;
        this.WakelockPlusApi = key;
        this.WakelockPlusApiCompanion = (ResourceListener) Preconditions.IsEnabledMessage(resourceListener);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final Class<Z> ColorUtilsCompanion() {
        return this.FlutterError.ColorUtilsCompanion();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final Z FlutterError() {
        return this.FlutterError.FlutterError();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final int IsEnabledMessageCompanion() {
        return this.FlutterError.IsEnabledMessageCompanion();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final void IsEnabledMessage() {
        synchronized (this) {
            if (this.ColorUtilsCompanion > 0) {
                throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
            }
            if (this.IsEnabledMessage) {
                throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
            }
            this.IsEnabledMessage = true;
            if (this.ColorUtils) {
                this.FlutterError.IsEnabledMessage();
            }
        }
    }

    final void ColorUtils() {
        synchronized (this) {
            if (this.IsEnabledMessage) {
                throw new IllegalStateException("Cannot acquire a recycled resource");
            }
            this.ColorUtilsCompanion++;
        }
    }

    final void ToggleMessageCompanion() {
        boolean z;
        synchronized (this) {
            int i = this.ColorUtilsCompanion;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            int i2 = i - 1;
            this.ColorUtilsCompanion = i2;
            z = i2 == 0;
        }
        if (z) {
            this.WakelockPlusApiCompanion.IsEnabledMessage(this.WakelockPlusApi, this);
        }
    }

    public String toString() {
        String string;
        synchronized (this) {
            StringBuilder sb = new StringBuilder("EngineResource{isMemoryCacheable=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", listener=");
            sb.append(this.WakelockPlusApiCompanion);
            sb.append(", key=");
            sb.append(this.WakelockPlusApi);
            sb.append(", acquired=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(", isRecycled=");
            sb.append(this.IsEnabledMessage);
            sb.append(", resource=");
            sb.append(this.FlutterError);
            sb.append('}');
            string = sb.toString();
        }
        return string;
    }
}
