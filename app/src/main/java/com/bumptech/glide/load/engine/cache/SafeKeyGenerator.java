package com.bumptech.glide.load.engine.cache;

import androidx.core.util.Pools;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.LruCache;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes4.dex */
public class SafeKeyGenerator {
    private final LruCache<Key, String> ColorUtils = new LruCache<>(1000);
    private final Pools.Pool<PoolableDigestContainer> ColorUtilsCompanion = FactoryPools.IsEnabledMessage(10, new FactoryPools.Factory<PoolableDigestContainer>() { // from class: com.bumptech.glide.load.engine.cache.SafeKeyGenerator.1
        @Override // com.bumptech.glide.util.pool.FactoryPools.Factory
        public final /* synthetic */ PoolableDigestContainer IsEnabledMessage() {
            return ColorUtilsCompanion();
        }

        private static PoolableDigestContainer ColorUtilsCompanion() {
            try {
                return new PoolableDigestContainer(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    });

    public final String FlutterError(Key key) {
        String strIsEnabledMessageCompanion;
        synchronized (this.ColorUtils) {
            strIsEnabledMessageCompanion = this.ColorUtils.get(key);
        }
        if (strIsEnabledMessageCompanion == null) {
            strIsEnabledMessageCompanion = IsEnabledMessageCompanion(key);
        }
        synchronized (this.ColorUtils) {
            this.ColorUtils.put(key, strIsEnabledMessageCompanion);
        }
        return strIsEnabledMessageCompanion;
    }

    private String IsEnabledMessageCompanion(Key key) {
        PoolableDigestContainer poolableDigestContainer = (PoolableDigestContainer) Preconditions.IsEnabledMessage(this.ColorUtilsCompanion.acquire());
        try {
            key.updateDiskCacheKey(poolableDigestContainer.FlutterError);
            return Util.ColorUtilsCompanion(poolableDigestContainer.FlutterError.digest());
        } finally {
            this.ColorUtilsCompanion.release(poolableDigestContainer);
        }
    }

    static final class PoolableDigestContainer implements FactoryPools.Poolable {
        private final StateVerifier ColorUtilsCompanion = StateVerifier.IsEnabledMessage();
        final MessageDigest FlutterError;

        PoolableDigestContainer(MessageDigest messageDigest) {
            this.FlutterError = messageDigest;
        }

        @Override // com.bumptech.glide.util.pool.FactoryPools.Poolable
        public final StateVerifier J_() {
            return this.ColorUtilsCompanion;
        }
    }
}
