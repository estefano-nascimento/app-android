package com.bumptech.glide.load.engine;

import android.os.Process;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.EngineResource;
import com.bumptech.glide.util.Preconditions;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes4.dex */
final class ActiveResources {
    final Map<Key, ResourceWeakReference> ColorUtils;
    EngineResource.ResourceListener ColorUtilsCompanion;
    final ReferenceQueue<EngineResource<?>> FlutterError;
    volatile DequeuedResourceCallback IsEnabledMessage;
    volatile boolean IsEnabledMessageCompanion;
    private final Executor ToggleMessage;
    private final boolean WakelockPlusApi;

    interface DequeuedResourceCallback {
    }

    ActiveResources(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.bumptech.glide.load.engine.ActiveResources.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(final Runnable runnable) {
                return new Thread(new Runnable() { // from class: com.bumptech.glide.load.engine.ActiveResources.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Process.setThreadPriority(10);
                        runnable.run();
                    }
                }, "glide-active-resources");
            }
        }));
    }

    private ActiveResources(boolean z, Executor executor) {
        this.ColorUtils = new HashMap();
        this.FlutterError = new ReferenceQueue<>();
        this.WakelockPlusApi = z;
        this.ToggleMessage = executor;
        executor.execute(new Runnable() { // from class: com.bumptech.glide.load.engine.ActiveResources.2
            @Override // java.lang.Runnable
            public void run() {
                ActiveResources activeResources = ActiveResources.this;
                while (!activeResources.IsEnabledMessageCompanion) {
                    try {
                        activeResources.ColorUtilsCompanion((ResourceWeakReference) activeResources.FlutterError.remove());
                        DequeuedResourceCallback dequeuedResourceCallback = activeResources.IsEnabledMessage;
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        });
    }

    final void IsEnabledMessageCompanion(Key key, EngineResource<?> engineResource) {
        synchronized (this) {
            ResourceWeakReference resourceWeakReferencePut = this.ColorUtils.put(key, new ResourceWeakReference(key, engineResource, this.FlutterError, this.WakelockPlusApi));
            if (resourceWeakReferencePut != null) {
                resourceWeakReferencePut.FlutterError = null;
                resourceWeakReferencePut.clear();
            }
        }
    }

    final EngineResource<?> IsEnabledMessageCompanion(Key key) {
        synchronized (this) {
            ResourceWeakReference resourceWeakReference = this.ColorUtils.get(key);
            if (resourceWeakReference == null) {
                return null;
            }
            EngineResource<?> engineResource = resourceWeakReference.get();
            if (engineResource == null) {
                ColorUtilsCompanion(resourceWeakReference);
            }
            return engineResource;
        }
    }

    final void ColorUtilsCompanion(ResourceWeakReference resourceWeakReference) {
        synchronized (this) {
            this.ColorUtils.remove(resourceWeakReference.IsEnabledMessage);
            if (resourceWeakReference.ColorUtilsCompanion) {
                if (resourceWeakReference.FlutterError != null) {
                    this.ColorUtilsCompanion.IsEnabledMessage(resourceWeakReference.IsEnabledMessage, new EngineResource<>(resourceWeakReference.FlutterError, true, false, resourceWeakReference.IsEnabledMessage, this.ColorUtilsCompanion));
                }
            }
        }
    }

    static final class ResourceWeakReference extends WeakReference<EngineResource<?>> {
        final boolean ColorUtilsCompanion;
        Resource<?> FlutterError;
        final Key IsEnabledMessage;

        ResourceWeakReference(Key key, EngineResource<?> engineResource, ReferenceQueue<? super EngineResource<?>> referenceQueue, boolean z) {
            super(engineResource, referenceQueue);
            this.IsEnabledMessage = (Key) Preconditions.IsEnabledMessage(key);
            this.FlutterError = (engineResource.IsEnabledMessageCompanion && z) ? (Resource) Preconditions.IsEnabledMessage(engineResource.FlutterError) : null;
            this.ColorUtilsCompanion = engineResource.IsEnabledMessageCompanion;
        }
    }
}
