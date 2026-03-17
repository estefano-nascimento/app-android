package androidx.camera.lifecycle;

import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.core.util.Preconditions;
import androidx.view.Lifecycle;
import androidx.view.LifecycleObserver;
import androidx.view.LifecycleOwner;
import androidx.view.OnLifecycleEvent;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class LifecycleCameraRepository {
    final Object IsEnabledMessage = new Object();
    final Map<Key, LifecycleCamera> FlutterError = new HashMap();
    final Map<LifecycleCameraRepositoryObserver, Set<Key>> IsEnabledMessageCompanion = new HashMap();
    private final ArrayDeque<LifecycleOwner> ColorUtils = new ArrayDeque<>();

    LifecycleCameraRepository() {
    }

    final LifecycleCamera ColorUtils(LifecycleOwner lifecycleOwner, CameraUseCaseAdapter cameraUseCaseAdapter) {
        LifecycleCamera lifecycleCamera;
        Set<Key> hashSet;
        synchronized (this.IsEnabledMessage) {
            Preconditions.FlutterError(this.FlutterError.get(Key.ColorUtilsCompanion(lifecycleOwner, cameraUseCaseAdapter.FlutterError)) == null, "LifecycleCamera already exists for the given LifecycleOwner and set of cameras");
            if (lifecycleOwner.getLifecycle().getState() == Lifecycle.State.DESTROYED) {
                throw new IllegalArgumentException("Trying to create LifecycleCamera with destroyed lifecycle.");
            }
            lifecycleCamera = new LifecycleCamera(lifecycleOwner, cameraUseCaseAdapter);
            if (cameraUseCaseAdapter.IsEnabledMessageCompanion().isEmpty()) {
                lifecycleCamera.FlutterError();
            }
            synchronized (this.IsEnabledMessage) {
                LifecycleOwner lifecycleOwnerIsEnabledMessageCompanion = lifecycleCamera.IsEnabledMessageCompanion();
                Key keyColorUtilsCompanion = Key.ColorUtilsCompanion(lifecycleOwnerIsEnabledMessageCompanion, lifecycleCamera.ColorUtilsCompanion.FlutterError);
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverFlutterError = FlutterError(lifecycleOwnerIsEnabledMessageCompanion);
                if (lifecycleCameraRepositoryObserverFlutterError != null) {
                    hashSet = this.IsEnabledMessageCompanion.get(lifecycleCameraRepositoryObserverFlutterError);
                } else {
                    hashSet = new HashSet<>();
                }
                hashSet.add(keyColorUtilsCompanion);
                this.FlutterError.put(keyColorUtilsCompanion, lifecycleCamera);
                if (lifecycleCameraRepositoryObserverFlutterError == null) {
                    LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserver = new LifecycleCameraRepositoryObserver(lifecycleOwnerIsEnabledMessageCompanion, this);
                    this.IsEnabledMessageCompanion.put(lifecycleCameraRepositoryObserver, hashSet);
                    lifecycleOwnerIsEnabledMessageCompanion.getLifecycle().addObserver(lifecycleCameraRepositoryObserver);
                }
            }
        }
        return lifecycleCamera;
    }

    final LifecycleCamera FlutterError(LifecycleOwner lifecycleOwner, CameraUseCaseAdapter.CameraId cameraId) {
        LifecycleCamera lifecycleCamera;
        synchronized (this.IsEnabledMessage) {
            lifecycleCamera = this.FlutterError.get(Key.ColorUtilsCompanion(lifecycleOwner, cameraId));
        }
        return lifecycleCamera;
    }

    final Collection<LifecycleCamera> ColorUtils() {
        Collection<LifecycleCamera> collectionUnmodifiableCollection;
        synchronized (this.IsEnabledMessage) {
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(this.FlutterError.values());
        }
        return collectionUnmodifiableCollection;
    }

    final LifecycleCameraRepositoryObserver FlutterError(LifecycleOwner lifecycleOwner) {
        synchronized (this.IsEnabledMessage) {
            for (LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserver : this.IsEnabledMessageCompanion.keySet()) {
                if (lifecycleOwner.equals(lifecycleCameraRepositoryObserver.ColorUtilsCompanion)) {
                    return lifecycleCameraRepositoryObserver;
                }
            }
            return null;
        }
    }

    final void ColorUtilsCompanion(LifecycleOwner lifecycleOwner) {
        synchronized (this.IsEnabledMessage) {
            if (IsEnabledMessage(lifecycleOwner)) {
                if (this.ColorUtils.isEmpty()) {
                    this.ColorUtils.push(lifecycleOwner);
                } else {
                    LifecycleOwner lifecycleOwnerPeek = this.ColorUtils.peek();
                    if (!lifecycleOwner.equals(lifecycleOwnerPeek)) {
                        IsEnabledMessageCompanion(lifecycleOwnerPeek);
                        this.ColorUtils.remove(lifecycleOwner);
                        this.ColorUtils.push(lifecycleOwner);
                    }
                }
                ToggleMessageCompanion(lifecycleOwner);
            }
        }
    }

    final void ColorUtils(LifecycleOwner lifecycleOwner) {
        synchronized (this.IsEnabledMessage) {
            this.ColorUtils.remove(lifecycleOwner);
            IsEnabledMessageCompanion(lifecycleOwner);
            if (!this.ColorUtils.isEmpty()) {
                ToggleMessageCompanion(this.ColorUtils.peek());
            }
        }
    }

    private boolean IsEnabledMessage(LifecycleOwner lifecycleOwner) {
        synchronized (this.IsEnabledMessage) {
            LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverFlutterError = FlutterError(lifecycleOwner);
            if (lifecycleCameraRepositoryObserverFlutterError == null) {
                return false;
            }
            Iterator<Key> it = this.IsEnabledMessageCompanion.get(lifecycleCameraRepositoryObserverFlutterError).iterator();
            while (it.hasNext()) {
                if (!((LifecycleCamera) Preconditions.IsEnabledMessage(this.FlutterError.get(it.next()))).IsEnabledMessage().isEmpty()) {
                    return true;
                }
            }
            return false;
        }
    }

    private void IsEnabledMessageCompanion(LifecycleOwner lifecycleOwner) {
        synchronized (this.IsEnabledMessage) {
            Iterator<Key> it = this.IsEnabledMessageCompanion.get(FlutterError(lifecycleOwner)).iterator();
            while (it.hasNext()) {
                ((LifecycleCamera) Preconditions.IsEnabledMessage(this.FlutterError.get(it.next()))).FlutterError();
            }
        }
    }

    private void ToggleMessageCompanion(LifecycleOwner lifecycleOwner) {
        synchronized (this.IsEnabledMessage) {
            Iterator<Key> it = this.IsEnabledMessageCompanion.get(FlutterError(lifecycleOwner)).iterator();
            while (it.hasNext()) {
                LifecycleCamera lifecycleCamera = this.FlutterError.get(it.next());
                if (!((LifecycleCamera) Preconditions.IsEnabledMessage(lifecycleCamera)).IsEnabledMessage().isEmpty()) {
                    synchronized (lifecycleCamera.FlutterError) {
                        if (lifecycleCamera.ColorUtils) {
                            lifecycleCamera.ColorUtils = false;
                            if (lifecycleCamera.IsEnabledMessage.getLifecycle().getState().isAtLeast(Lifecycle.State.STARTED)) {
                                lifecycleCamera.onStart(lifecycleCamera.IsEnabledMessage);
                            }
                        }
                    }
                }
            }
        }
    }

    static abstract class Key {
        public abstract LifecycleOwner FlutterError();

        public abstract CameraUseCaseAdapter.CameraId IsEnabledMessage();

        Key() {
        }

        static Key ColorUtilsCompanion(LifecycleOwner lifecycleOwner, CameraUseCaseAdapter.CameraId cameraId) {
            return new AutoValue_LifecycleCameraRepository_Key(lifecycleOwner, cameraId);
        }
    }

    static class LifecycleCameraRepositoryObserver implements LifecycleObserver {
        final LifecycleOwner ColorUtilsCompanion;
        private final LifecycleCameraRepository IsEnabledMessageCompanion;

        LifecycleCameraRepositoryObserver(LifecycleOwner lifecycleOwner, LifecycleCameraRepository lifecycleCameraRepository) {
            this.ColorUtilsCompanion = lifecycleOwner;
            this.IsEnabledMessageCompanion = lifecycleCameraRepository;
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_START)
        public void onStart(LifecycleOwner lifecycleOwner) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(lifecycleOwner);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
        public void onStop(LifecycleOwner lifecycleOwner) {
            this.IsEnabledMessageCompanion.ColorUtils(lifecycleOwner);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public void onDestroy(LifecycleOwner lifecycleOwner) {
            LifecycleCameraRepository lifecycleCameraRepository = this.IsEnabledMessageCompanion;
            synchronized (lifecycleCameraRepository.IsEnabledMessage) {
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverFlutterError = lifecycleCameraRepository.FlutterError(lifecycleOwner);
                if (lifecycleCameraRepositoryObserverFlutterError == null) {
                    return;
                }
                lifecycleCameraRepository.ColorUtils(lifecycleOwner);
                Iterator<Key> it = lifecycleCameraRepository.IsEnabledMessageCompanion.get(lifecycleCameraRepositoryObserverFlutterError).iterator();
                while (it.hasNext()) {
                    lifecycleCameraRepository.FlutterError.remove(it.next());
                }
                lifecycleCameraRepository.IsEnabledMessageCompanion.remove(lifecycleCameraRepositoryObserverFlutterError);
                lifecycleCameraRepositoryObserverFlutterError.ColorUtilsCompanion.getLifecycle().removeObserver(lifecycleCameraRepositoryObserverFlutterError);
            }
        }
    }
}
