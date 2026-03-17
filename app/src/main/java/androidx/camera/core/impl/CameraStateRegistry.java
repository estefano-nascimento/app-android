package androidx.camera.core.impl;

import androidx.camera.core.Camera;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.CameraInternal;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes6.dex */
public final class CameraStateRegistry {
    private int IsEnabledMessageCompanion;
    private final StringBuilder FlutterError = new StringBuilder();
    public final Object ColorUtilsCompanion = new Object();
    public final Map<Camera, CameraRegistration> IsEnabledMessage = new HashMap();
    private final int ColorUtils = 1;

    public interface OnOpenAvailableListener {
        void ColorUtilsCompanion();
    }

    public CameraStateRegistry() {
        synchronized ("mLock") {
            this.IsEnabledMessageCompanion = 1;
        }
    }

    public final boolean IsEnabledMessage(Camera camera) {
        boolean z;
        CameraInternal.State state;
        synchronized (this.ColorUtilsCompanion) {
            CameraRegistration cameraRegistration = (CameraRegistration) Preconditions.IsEnabledMessageCompanion(this.IsEnabledMessage.get(camera), "Camera must first be registered with registerCamera()");
            if (Logger.FlutterError("CameraStateRegistry")) {
                this.FlutterError.setLength(0);
                StringBuilder sb = this.FlutterError;
                Locale locale = Locale.US;
                Object[] objArr = new Object[4];
                objArr[0] = camera;
                objArr[1] = Integer.valueOf(this.IsEnabledMessageCompanion);
                CameraInternal.State state2 = cameraRegistration.ColorUtilsCompanion;
                objArr[2] = Boolean.valueOf(state2 != null && state2.ToggleMessage);
                objArr[3] = cameraRegistration.ColorUtilsCompanion;
                sb.append(String.format(locale, "tryOpenCamera(%s) [Available Cameras: %d, Already Open: %b (Previous state: %s)]", objArr));
            }
            if (this.IsEnabledMessageCompanion > 0 || ((state = cameraRegistration.ColorUtilsCompanion) != null && state.ToggleMessage)) {
                CameraInternal.State state3 = CameraInternal.State.OPENING;
                CameraInternal.State state4 = cameraRegistration.ColorUtilsCompanion;
                cameraRegistration.ColorUtilsCompanion = state3;
                z = true;
            } else {
                z = false;
            }
            if (Logger.FlutterError("CameraStateRegistry")) {
                StringBuilder sb2 = this.FlutterError;
                Locale locale2 = Locale.US;
                Object[] objArr2 = new Object[1];
                objArr2[0] = z ? "SUCCESS" : "FAIL";
                sb2.append(String.format(locale2, " --> %s", objArr2));
                Logger.ColorUtilsCompanion();
            }
            if (z) {
                IsEnabledMessage();
            }
        }
        return z;
    }

    public final void ColorUtilsCompanion(Camera camera, CameraInternal.State state) {
        CameraInternal.State stateIsEnabledMessage;
        synchronized (this.ColorUtilsCompanion) {
            int i = this.IsEnabledMessageCompanion;
            List listSingletonList = null;
            if (state != CameraInternal.State.RELEASED) {
                stateIsEnabledMessage = IsEnabledMessage(camera, state);
            } else {
                CameraRegistration cameraRegistrationRemove = this.IsEnabledMessage.remove(camera);
                if (cameraRegistrationRemove != null) {
                    IsEnabledMessage();
                    stateIsEnabledMessage = cameraRegistrationRemove.ColorUtilsCompanion;
                } else {
                    stateIsEnabledMessage = null;
                }
            }
            if (stateIsEnabledMessage == state) {
                return;
            }
            if (i <= 0 && this.IsEnabledMessageCompanion > 0) {
                listSingletonList = new ArrayList();
                for (Map.Entry<Camera, CameraRegistration> entry : this.IsEnabledMessage.entrySet()) {
                    if (entry.getValue().ColorUtilsCompanion == CameraInternal.State.PENDING_OPEN) {
                        listSingletonList.add(entry.getValue());
                    }
                }
            } else if (state == CameraInternal.State.PENDING_OPEN && this.IsEnabledMessageCompanion > 0) {
                listSingletonList = Collections.singletonList(this.IsEnabledMessage.get(camera));
            }
            if (listSingletonList != null) {
                Iterator it = listSingletonList.iterator();
                while (it.hasNext()) {
                    ((CameraRegistration) it.next()).IsEnabledMessage();
                }
            }
        }
    }

    private CameraInternal.State IsEnabledMessage(Camera camera, CameraInternal.State state) {
        CameraRegistration cameraRegistration = (CameraRegistration) Preconditions.IsEnabledMessageCompanion(this.IsEnabledMessage.get(camera), "Cannot update state of camera which has not yet been registered. Register with CameraAvailabilityRegistry.registerCamera()");
        CameraInternal.State state2 = cameraRegistration.ColorUtilsCompanion;
        cameraRegistration.ColorUtilsCompanion = state;
        if (state == CameraInternal.State.OPENING) {
            Preconditions.IsEnabledMessage((state != null && state.ToggleMessage) || state2 == CameraInternal.State.OPENING, "Cannot mark camera as opening until camera was successful at calling CameraAvailabilityRegistry.tryOpen()");
        }
        if (state2 != state) {
            IsEnabledMessage();
        }
        return state2;
    }

    private void IsEnabledMessage() {
        if (Logger.FlutterError("CameraStateRegistry")) {
            this.FlutterError.setLength(0);
            this.FlutterError.append("Recalculating open cameras:\n");
            this.FlutterError.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            this.FlutterError.append("-------------------------------------------------------------------\n");
        }
        int i = 0;
        for (Map.Entry<Camera, CameraRegistration> entry : this.IsEnabledMessage.entrySet()) {
            if (Logger.FlutterError("CameraStateRegistry")) {
                this.FlutterError.append(String.format(Locale.US, "%-45s%-22s\n", entry.getKey().toString(), entry.getValue().ColorUtilsCompanion != null ? entry.getValue().ColorUtilsCompanion.toString() : "UNKNOWN"));
            }
            CameraInternal.State state = entry.getValue().ColorUtilsCompanion;
            if (state != null && state.ToggleMessage) {
                i++;
            }
        }
        if (Logger.FlutterError("CameraStateRegistry")) {
            this.FlutterError.append("-------------------------------------------------------------------\n");
            this.FlutterError.append(String.format(Locale.US, "Open count: %d (Max allowed: %d)", Integer.valueOf(i), Integer.valueOf(this.ColorUtils)));
            Logger.ColorUtilsCompanion();
        }
        this.IsEnabledMessageCompanion = Math.max(this.ColorUtils - i, 0);
    }

    public static class CameraRegistration {
        CameraInternal.State ColorUtilsCompanion = null;
        private final OnOpenAvailableListener FlutterError;
        private final Executor IsEnabledMessageCompanion;

        public CameraRegistration(Executor executor, OnOpenAvailableListener onOpenAvailableListener) {
            this.IsEnabledMessageCompanion = executor;
            this.FlutterError = onOpenAvailableListener;
        }

        final void IsEnabledMessage() {
            try {
                Executor executor = this.IsEnabledMessageCompanion;
                final OnOpenAvailableListener onOpenAvailableListener = this.FlutterError;
                Objects.requireNonNull(onOpenAvailableListener);
                executor.execute(new Runnable() { // from class: androidx.camera.core.impl.CameraStateRegistry$CameraRegistration$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        onOpenAvailableListener.ColorUtilsCompanion();
                    }
                });
            } catch (RejectedExecutionException unused) {
                Logger.IsEnabledMessage("CameraStateRegistry");
            }
        }
    }
}
