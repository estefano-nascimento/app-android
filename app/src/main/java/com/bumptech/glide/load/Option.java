package com.bumptech.glide.load;

import com.bumptech.glide.util.Preconditions;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public final class Option<T> {
    private static final CacheKeyUpdater<Object> IsEnabledMessageCompanion = new CacheKeyUpdater<Object>() { // from class: com.bumptech.glide.load.Option.1
        @Override // com.bumptech.glide.load.Option.CacheKeyUpdater
        public final void IsEnabledMessage(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    };
    volatile byte[] ColorUtils;
    final String ColorUtilsCompanion;
    public final T FlutterError;
    final CacheKeyUpdater<T> IsEnabledMessage;

    public interface CacheKeyUpdater<T> {
        void IsEnabledMessage(byte[] bArr, T t, MessageDigest messageDigest);
    }

    public static <T> Option<T> IsEnabledMessageCompanion(String str) {
        return new Option<>(str, null, IsEnabledMessageCompanion);
    }

    public static <T> Option<T> IsEnabledMessageCompanion(String str, T t) {
        return new Option<>(str, t, IsEnabledMessageCompanion);
    }

    public static <T> Option<T> IsEnabledMessageCompanion(String str, T t, CacheKeyUpdater<T> cacheKeyUpdater) {
        return new Option<>(str, t, cacheKeyUpdater);
    }

    private Option(String str, T t, CacheKeyUpdater<T> cacheKeyUpdater) {
        this.ColorUtilsCompanion = Preconditions.FlutterError(str);
        this.FlutterError = t;
        this.IsEnabledMessage = (CacheKeyUpdater) Preconditions.IsEnabledMessage(cacheKeyUpdater);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Option) {
            return this.ColorUtilsCompanion.equals(((Option) obj).ColorUtilsCompanion);
        }
        return false;
    }

    public final int hashCode() {
        return this.ColorUtilsCompanion.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Option{key='");
        sb.append(this.ColorUtilsCompanion);
        sb.append("'}");
        return sb.toString();
    }
}
