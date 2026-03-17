package com.bumptech.glide.load;

import androidx.collection.ArrayMap;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public final class Options implements Key {
    public final ArrayMap<Option<?>, Object> IsEnabledMessage = new CachedHashCodeArrayMap();

    @Override // com.bumptech.glide.load.Key
    public final boolean equals(Object obj) {
        if (obj instanceof Options) {
            return this.IsEnabledMessage.equals(((Options) obj).IsEnabledMessage);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public final int hashCode() {
        return this.IsEnabledMessage.hashCode();
    }

    @Override // com.bumptech.glide.load.Key
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        for (int i = 0; i < this.IsEnabledMessage.getSize(); i++) {
            Option<?> optionKeyAt = this.IsEnabledMessage.keyAt(i);
            Object objValueAt = this.IsEnabledMessage.valueAt(i);
            Option.CacheKeyUpdater<?> cacheKeyUpdater = optionKeyAt.IsEnabledMessage;
            if (optionKeyAt.ColorUtils == null) {
                optionKeyAt.ColorUtils = optionKeyAt.ColorUtilsCompanion.getBytes(Key.ColorUtils);
            }
            cacheKeyUpdater.IsEnabledMessage(optionKeyAt.ColorUtils, objValueAt, messageDigest);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Options{values=");
        sb.append(this.IsEnabledMessage);
        sb.append('}');
        return sb.toString();
    }
}
