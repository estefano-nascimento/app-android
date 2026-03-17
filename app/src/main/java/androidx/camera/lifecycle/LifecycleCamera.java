package androidx.camera.lifecycle;

import androidx.camera.core.Camera;
import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.UseCase;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.view.Lifecycle;
import androidx.view.LifecycleObserver;
import androidx.view.LifecycleOwner;
import androidx.view.OnLifecycleEvent;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class LifecycleCamera implements LifecycleObserver, Camera {
    final CameraUseCaseAdapter ColorUtilsCompanion;
    final LifecycleOwner IsEnabledMessage;
    final Object FlutterError = new Object();
    private volatile boolean IsEnabledMessageCompanion = false;
    boolean ColorUtils = false;
    private boolean Messages_gKt = false;

    LifecycleCamera(LifecycleOwner lifecycleOwner, CameraUseCaseAdapter cameraUseCaseAdapter) {
        this.IsEnabledMessage = lifecycleOwner;
        this.ColorUtilsCompanion = cameraUseCaseAdapter;
        if (lifecycleOwner.getLifecycle().getState().isAtLeast(Lifecycle.State.STARTED)) {
            cameraUseCaseAdapter.IsEnabledMessage();
        } else {
            cameraUseCaseAdapter.FlutterError();
        }
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart(LifecycleOwner lifecycleOwner) {
        synchronized (this.FlutterError) {
            if (!this.ColorUtils && !this.Messages_gKt) {
                this.ColorUtilsCompanion.IsEnabledMessage();
                this.IsEnabledMessageCompanion = true;
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop(LifecycleOwner lifecycleOwner) {
        synchronized (this.FlutterError) {
            if (!this.ColorUtils && !this.Messages_gKt) {
                this.ColorUtilsCompanion.FlutterError();
                this.IsEnabledMessageCompanion = false;
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        synchronized (this.FlutterError) {
            CameraUseCaseAdapter cameraUseCaseAdapter = this.ColorUtilsCompanion;
            cameraUseCaseAdapter.FlutterError(cameraUseCaseAdapter.IsEnabledMessageCompanion());
        }
    }

    public final void FlutterError() {
        synchronized (this.FlutterError) {
            if (this.ColorUtils) {
                return;
            }
            onStop(this.IsEnabledMessage);
            this.ColorUtils = true;
        }
    }

    public final boolean IsEnabledMessage(UseCase useCase) {
        boolean zContains;
        synchronized (this.FlutterError) {
            zContains = this.ColorUtilsCompanion.IsEnabledMessageCompanion().contains(useCase);
        }
        return zContains;
    }

    public final List<UseCase> IsEnabledMessage() {
        List<UseCase> listUnmodifiableList;
        synchronized (this.FlutterError) {
            listUnmodifiableList = Collections.unmodifiableList(this.ColorUtilsCompanion.IsEnabledMessageCompanion());
        }
        return listUnmodifiableList;
    }

    public final LifecycleOwner IsEnabledMessageCompanion() {
        LifecycleOwner lifecycleOwner;
        synchronized (this.FlutterError) {
            lifecycleOwner = this.IsEnabledMessage;
        }
        return lifecycleOwner;
    }

    @Override // androidx.camera.core.Camera
    public final CameraControl Messages_gKt() {
        return this.ColorUtilsCompanion.IsEnabledMessageCompanion.ToggleMessageCompanion();
    }

    @Override // androidx.camera.core.Camera
    public final CameraInfo ToggleMessage() {
        return this.ColorUtilsCompanion.IsEnabledMessageCompanion.WakelockPlusApi();
    }
}
