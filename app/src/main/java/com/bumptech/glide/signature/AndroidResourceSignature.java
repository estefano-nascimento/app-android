package com.bumptech.glide.signature;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes9.dex */
public final class AndroidResourceSignature implements Key {
    private final int ColorUtilsCompanion;
    private final Key IsEnabledMessageCompanion;

    @Override // com.bumptech.glide.load.Key
    public final boolean equals(Object obj) {
        if (!(obj instanceof AndroidResourceSignature)) {
            return false;
        }
        AndroidResourceSignature androidResourceSignature = (AndroidResourceSignature) obj;
        return this.ColorUtilsCompanion == androidResourceSignature.ColorUtilsCompanion && this.IsEnabledMessageCompanion.equals(androidResourceSignature.IsEnabledMessageCompanion);
    }

    @Override // com.bumptech.glide.load.Key
    public final int hashCode() {
        return Util.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion);
    }

    @Override // com.bumptech.glide.load.Key
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        this.IsEnabledMessageCompanion.updateDiskCacheKey(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.ColorUtilsCompanion).array());
    }
}
