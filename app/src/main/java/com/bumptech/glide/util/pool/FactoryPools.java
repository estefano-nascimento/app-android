package com.bumptech.glide.util.pool;

import android.util.Log;
import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class FactoryPools {
    private static final Resetter<Object> ColorUtils = new Resetter<Object>() { // from class: com.bumptech.glide.util.pool.FactoryPools.1
        @Override // com.bumptech.glide.util.pool.FactoryPools.Resetter
        public final void IsEnabledMessage(Object obj) {
        }
    };

    public interface Factory<T> {
        T IsEnabledMessage();
    }

    public interface Poolable {
        StateVerifier J_();
    }

    public interface Resetter<T> {
        void IsEnabledMessage(T t);
    }

    private FactoryPools() {
    }

    public static <T extends Poolable> Pools.Pool<T> IsEnabledMessage(int i, Factory<T> factory) {
        return new FactoryPool(new Pools.SynchronizedPool(i), factory, ColorUtils);
    }

    static final class FactoryPool<T> implements Pools.Pool<T> {
        private final Resetter<T> ColorUtils;
        private final Pools.Pool<T> FlutterError;
        private final Factory<T> IsEnabledMessageCompanion;

        FactoryPool(Pools.Pool<T> pool, Factory<T> factory, Resetter<T> resetter) {
            this.FlutterError = pool;
            this.IsEnabledMessageCompanion = factory;
            this.ColorUtils = resetter;
        }

        @Override // androidx.core.util.Pools.Pool
        public final T acquire() {
            T tAcquire = this.FlutterError.acquire();
            if (tAcquire == null) {
                tAcquire = this.IsEnabledMessageCompanion.IsEnabledMessage();
                Log.isLoggable("FactoryPools", 2);
            }
            if (tAcquire instanceof Poolable) {
                ((Poolable) tAcquire).J_().ColorUtilsCompanion(false);
            }
            return tAcquire;
        }

        @Override // androidx.core.util.Pools.Pool
        public final boolean release(T t) {
            if (t instanceof Poolable) {
                ((Poolable) t).J_().ColorUtilsCompanion(true);
            }
            this.ColorUtils.IsEnabledMessage(t);
            return this.FlutterError.release(t);
        }
    }

    public static <T> Pools.Pool<List<T>> FlutterError() {
        return new FactoryPool(new Pools.SynchronizedPool(20), new Factory<List<T>>() { // from class: com.bumptech.glide.util.pool.FactoryPools.2
            @Override // com.bumptech.glide.util.pool.FactoryPools.Factory
            public final /* synthetic */ Object IsEnabledMessage() {
                return new ArrayList();
            }
        }, new Resetter<List<T>>() { // from class: com.bumptech.glide.util.pool.FactoryPools.3
            @Override // com.bumptech.glide.util.pool.FactoryPools.Resetter
            public final /* synthetic */ void IsEnabledMessage(Object obj) {
                ((List) obj).clear();
            }
        });
    }
}
