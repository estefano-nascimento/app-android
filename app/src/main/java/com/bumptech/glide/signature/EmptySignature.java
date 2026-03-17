package com.bumptech.glide.signature;

import com.bumptech.glide.load.Key;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public final class EmptySignature implements Key {
    private static final EmptySignature FlutterError = new EmptySignature();

    @Override // com.bumptech.glide.load.Key
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
    }

    private EmptySignature() {
    }

    public final String toString() {
        return "EmptySignature";
    }

    public static EmptySignature IsEnabledMessage() {
        return FlutterError;
    }
}
