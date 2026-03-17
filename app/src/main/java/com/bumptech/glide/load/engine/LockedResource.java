package com.bumptech.glide.load.engine;

import androidx.core.util.Pools;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;

/* JADX INFO: loaded from: classes4.dex */
final class LockedResource<Z> implements Resource<Z>, FactoryPools.Poolable {
    private static final Pools.Pool<LockedResource<?>> FlutterError = FactoryPools.IsEnabledMessage(20, new FactoryPools.Factory<LockedResource<?>>() { // from class: com.bumptech.glide.load.engine.LockedResource.1
        @Override // com.bumptech.glide.util.pool.FactoryPools.Factory
        public final /* synthetic */ LockedResource<?> IsEnabledMessage() {
            return new LockedResource<>();
        }
    });
    private Resource<Z> ColorUtils;
    private final StateVerifier ColorUtilsCompanion = StateVerifier.IsEnabledMessage();
    private boolean IsEnabledMessage;
    private boolean IsEnabledMessageCompanion;

    static <Z> LockedResource<Z> IsEnabledMessage(Resource<Z> resource) {
        LockedResource<Z> lockedResource = (LockedResource) Preconditions.IsEnabledMessage(FlutterError.acquire());
        ((LockedResource) lockedResource).IsEnabledMessageCompanion = false;
        ((LockedResource) lockedResource).IsEnabledMessage = true;
        ((LockedResource) lockedResource).ColorUtils = resource;
        return lockedResource;
    }

    LockedResource() {
    }

    final void ColorUtils() {
        synchronized (this) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion();
            if (!this.IsEnabledMessage) {
                throw new IllegalStateException("Already unlocked");
            }
            this.IsEnabledMessage = false;
            if (this.IsEnabledMessageCompanion) {
                IsEnabledMessage();
            }
        }
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final Class<Z> ColorUtilsCompanion() {
        return this.ColorUtils.ColorUtilsCompanion();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final Z FlutterError() {
        return this.ColorUtils.FlutterError();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final int IsEnabledMessageCompanion() {
        return this.ColorUtils.IsEnabledMessageCompanion();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final void IsEnabledMessage() {
        synchronized (this) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion();
            this.IsEnabledMessageCompanion = true;
            if (!this.IsEnabledMessage) {
                this.ColorUtils.IsEnabledMessage();
                this.ColorUtils = null;
                FlutterError.release(this);
            }
        }
    }

    @Override // com.bumptech.glide.util.pool.FactoryPools.Poolable
    public final StateVerifier J_() {
        return this.ColorUtilsCompanion;
    }
}
