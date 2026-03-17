package androidx.camera.core.impl;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class CameraCaptureCallbacks {
    private CameraCaptureCallbacks() {
    }

    static final class NoOpCameraCaptureCallback extends CameraCaptureCallback {
        @Override // androidx.camera.core.impl.CameraCaptureCallback
        public final void IsEnabledMessageCompanion(CameraCaptureFailure cameraCaptureFailure) {
        }

        @Override // androidx.camera.core.impl.CameraCaptureCallback
        public final void IsEnabledMessageCompanion(CameraCaptureResult cameraCaptureResult) {
        }

        NoOpCameraCaptureCallback() {
        }
    }

    public static final class ComboCameraCaptureCallback extends CameraCaptureCallback {
        public final List<CameraCaptureCallback> ColorUtils;

        @Override // androidx.camera.core.impl.CameraCaptureCallback
        public final void IsEnabledMessageCompanion(CameraCaptureResult cameraCaptureResult) {
            Iterator<CameraCaptureCallback> it = this.ColorUtils.iterator();
            while (it.hasNext()) {
                it.next().IsEnabledMessageCompanion(cameraCaptureResult);
            }
        }

        @Override // androidx.camera.core.impl.CameraCaptureCallback
        public final void IsEnabledMessageCompanion(CameraCaptureFailure cameraCaptureFailure) {
            Iterator<CameraCaptureCallback> it = this.ColorUtils.iterator();
            while (it.hasNext()) {
                it.next().IsEnabledMessageCompanion(cameraCaptureFailure);
            }
        }

        @Override // androidx.camera.core.impl.CameraCaptureCallback
        public final void IsEnabledMessage() {
            Iterator<CameraCaptureCallback> it = this.ColorUtils.iterator();
            while (it.hasNext()) {
                it.next().IsEnabledMessage();
            }
        }
    }
}
