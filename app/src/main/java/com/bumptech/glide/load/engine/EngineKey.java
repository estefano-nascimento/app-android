package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.util.Preconditions;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class EngineKey implements Key {
    private int ColorUtilsCompanion;
    private final Object FlutterError;
    private final Options IsEnabledMessage;
    private final int IsEnabledMessageCompanion;
    private final Key Messages_gKt;
    private final Map<Class<?>, Transformation<?>> ToggleMessage;
    private final Class<?> ToggleMessageCompanion;
    private final Class<?> WakelockPlusApi;
    private final int WakelockPlusApiCompanion;

    EngineKey(Object obj, Key key, int i, int i2, Map<Class<?>, Transformation<?>> map, Class<?> cls, Class<?> cls2, Options options) {
        this.FlutterError = Preconditions.IsEnabledMessage(obj);
        this.Messages_gKt = (Key) Preconditions.IsEnabledMessageCompanion(key, "Signature must not be null");
        this.WakelockPlusApiCompanion = i;
        this.IsEnabledMessageCompanion = i2;
        this.ToggleMessage = (Map) Preconditions.IsEnabledMessage(map);
        this.ToggleMessageCompanion = (Class) Preconditions.IsEnabledMessageCompanion(cls, "Resource class must not be null");
        this.WakelockPlusApi = (Class) Preconditions.IsEnabledMessageCompanion(cls2, "Transcode class must not be null");
        this.IsEnabledMessage = (Options) Preconditions.IsEnabledMessage(options);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof EngineKey)) {
            return false;
        }
        EngineKey engineKey = (EngineKey) obj;
        return this.FlutterError.equals(engineKey.FlutterError) && this.Messages_gKt.equals(engineKey.Messages_gKt) && this.IsEnabledMessageCompanion == engineKey.IsEnabledMessageCompanion && this.WakelockPlusApiCompanion == engineKey.WakelockPlusApiCompanion && this.ToggleMessage.equals(engineKey.ToggleMessage) && this.ToggleMessageCompanion.equals(engineKey.ToggleMessageCompanion) && this.WakelockPlusApi.equals(engineKey.WakelockPlusApi) && this.IsEnabledMessage.equals(engineKey.IsEnabledMessage);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        if (this.ColorUtilsCompanion == 0) {
            int iHashCode = this.FlutterError.hashCode();
            this.ColorUtilsCompanion = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.Messages_gKt.hashCode()) * 31) + this.WakelockPlusApiCompanion) * 31) + this.IsEnabledMessageCompanion;
            this.ColorUtilsCompanion = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.ToggleMessage.hashCode();
            this.ColorUtilsCompanion = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.ToggleMessageCompanion.hashCode();
            this.ColorUtilsCompanion = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.WakelockPlusApi.hashCode();
            this.ColorUtilsCompanion = iHashCode5;
            this.ColorUtilsCompanion = (iHashCode5 * 31) + this.IsEnabledMessage.hashCode();
        }
        return this.ColorUtilsCompanion;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("EngineKey{model=");
        sb.append(this.FlutterError);
        sb.append(", width=");
        sb.append(this.WakelockPlusApiCompanion);
        sb.append(", height=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", resourceClass=");
        sb.append(this.ToggleMessageCompanion);
        sb.append(", transcodeClass=");
        sb.append(this.WakelockPlusApi);
        sb.append(", signature=");
        sb.append(this.Messages_gKt);
        sb.append(", hashCode=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", transformations=");
        sb.append(this.ToggleMessage);
        sb.append(", options=");
        sb.append(this.IsEnabledMessage);
        sb.append('}');
        return sb.toString();
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }
}
