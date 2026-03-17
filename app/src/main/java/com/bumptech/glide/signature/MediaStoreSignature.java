package com.bumptech.glide.signature;

import com.bumptech.glide.load.Key;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes9.dex */
public class MediaStoreSignature implements Key {
    private final String ColorUtilsCompanion;
    private final int IsEnabledMessage;
    private final long IsEnabledMessageCompanion;

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MediaStoreSignature mediaStoreSignature = (MediaStoreSignature) obj;
        return this.IsEnabledMessageCompanion == mediaStoreSignature.IsEnabledMessageCompanion && this.IsEnabledMessage == mediaStoreSignature.IsEnabledMessage && this.ColorUtilsCompanion.equals(mediaStoreSignature.ColorUtilsCompanion);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        long j = this.IsEnabledMessageCompanion;
        return (((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.IsEnabledMessage;
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(ByteBuffer.allocate(12).putLong(this.IsEnabledMessageCompanion).putInt(this.IsEnabledMessage).array());
        messageDigest.update(this.ColorUtilsCompanion.getBytes(ColorUtils));
    }
}
