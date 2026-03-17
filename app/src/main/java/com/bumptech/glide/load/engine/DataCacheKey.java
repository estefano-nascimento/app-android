package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
final class DataCacheKey implements Key {
    private final Key IsEnabledMessage;
    private final Key IsEnabledMessageCompanion;

    DataCacheKey(Key key, Key key2) {
        this.IsEnabledMessage = key;
        this.IsEnabledMessageCompanion = key2;
    }

    @Override // com.bumptech.glide.load.Key
    public final boolean equals(Object obj) {
        if (!(obj instanceof DataCacheKey)) {
            return false;
        }
        DataCacheKey dataCacheKey = (DataCacheKey) obj;
        return this.IsEnabledMessage.equals(dataCacheKey.IsEnabledMessage) && this.IsEnabledMessageCompanion.equals(dataCacheKey.IsEnabledMessageCompanion);
    }

    @Override // com.bumptech.glide.load.Key
    public final int hashCode() {
        return (this.IsEnabledMessage.hashCode() * 31) + this.IsEnabledMessageCompanion.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataCacheKey{sourceKey=");
        sb.append(this.IsEnabledMessage);
        sb.append(", signature=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append('}');
        return sb.toString();
    }

    @Override // com.bumptech.glide.load.Key
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        this.IsEnabledMessage.updateDiskCacheKey(messageDigest);
        this.IsEnabledMessageCompanion.updateDiskCacheKey(messageDigest);
    }
}
