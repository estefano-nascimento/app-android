package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.util.LruCache;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
final class ResourceCacheKey implements Key {
    private static final LruCache<Class<?>, byte[]> IsEnabledMessage = new LruCache<>(50);
    private final Class<?> ColorUtilsCompanion;
    private final ArrayPool FlutterError;
    private final int IsEnabledMessageCompanion;
    private final Key Messages_gKt;
    private final Options ToggleMessage;
    private final int ToggleMessageCompanion;
    private final Key WakelockPlusApi;
    private final Transformation<?> WakelockPlusApiCompanion;

    ResourceCacheKey(ArrayPool arrayPool, Key key, Key key2, int i, int i2, Transformation<?> transformation, Class<?> cls, Options options) {
        this.FlutterError = arrayPool;
        this.WakelockPlusApi = key;
        this.Messages_gKt = key2;
        this.ToggleMessageCompanion = i;
        this.IsEnabledMessageCompanion = i2;
        this.WakelockPlusApiCompanion = transformation;
        this.ColorUtilsCompanion = cls;
        this.ToggleMessage = options;
    }

    @Override // com.bumptech.glide.load.Key
    public final boolean equals(Object obj) {
        if (!(obj instanceof ResourceCacheKey)) {
            return false;
        }
        ResourceCacheKey resourceCacheKey = (ResourceCacheKey) obj;
        return this.IsEnabledMessageCompanion == resourceCacheKey.IsEnabledMessageCompanion && this.ToggleMessageCompanion == resourceCacheKey.ToggleMessageCompanion && Util.ColorUtilsCompanion(this.WakelockPlusApiCompanion, resourceCacheKey.WakelockPlusApiCompanion) && this.ColorUtilsCompanion.equals(resourceCacheKey.ColorUtilsCompanion) && this.WakelockPlusApi.equals(resourceCacheKey.WakelockPlusApi) && this.Messages_gKt.equals(resourceCacheKey.Messages_gKt) && this.ToggleMessage.equals(resourceCacheKey.ToggleMessage);
    }

    @Override // com.bumptech.glide.load.Key
    public final int hashCode() {
        int iHashCode = (((((this.WakelockPlusApi.hashCode() * 31) + this.Messages_gKt.hashCode()) * 31) + this.ToggleMessageCompanion) * 31) + this.IsEnabledMessageCompanion;
        Transformation<?> transformation = this.WakelockPlusApiCompanion;
        if (transformation != null) {
            iHashCode = (iHashCode * 31) + transformation.hashCode();
        }
        return (((iHashCode * 31) + this.ColorUtilsCompanion.hashCode()) * 31) + this.ToggleMessage.hashCode();
    }

    @Override // com.bumptech.glide.load.Key
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.FlutterError.IsEnabledMessageCompanion(byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.ToggleMessageCompanion).putInt(this.IsEnabledMessageCompanion).array();
        this.Messages_gKt.updateDiskCacheKey(messageDigest);
        this.WakelockPlusApi.updateDiskCacheKey(messageDigest);
        messageDigest.update(bArr);
        Transformation<?> transformation = this.WakelockPlusApiCompanion;
        if (transformation != null) {
            transformation.updateDiskCacheKey(messageDigest);
        }
        this.ToggleMessage.updateDiskCacheKey(messageDigest);
        LruCache<Class<?>, byte[]> lruCache = IsEnabledMessage;
        byte[] bytes = lruCache.get(this.ColorUtilsCompanion);
        if (bytes == null) {
            bytes = this.ColorUtilsCompanion.getName().getBytes(ColorUtils);
            lruCache.put(this.ColorUtilsCompanion, bytes);
        }
        messageDigest.update(bytes);
        this.FlutterError.FlutterError(bArr);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ResourceCacheKey{sourceKey=");
        sb.append(this.WakelockPlusApi);
        sb.append(", signature=");
        sb.append(this.Messages_gKt);
        sb.append(", width=");
        sb.append(this.ToggleMessageCompanion);
        sb.append(", height=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", decodedResourceClass=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", transformation='");
        sb.append(this.WakelockPlusApiCompanion);
        sb.append("', options=");
        sb.append(this.ToggleMessage);
        sb.append('}');
        return sb.toString();
    }
}
