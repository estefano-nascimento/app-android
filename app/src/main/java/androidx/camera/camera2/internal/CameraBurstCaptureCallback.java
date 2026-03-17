package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
class CameraBurstCaptureCallback extends CameraCaptureSession.CaptureCallback {
    CaptureSequenceCallback IsEnabledMessageCompanion = null;
    final Map<CaptureRequest, List<CameraCaptureSession.CaptureCallback>> ColorUtils = new HashMap();

    interface CaptureSequenceCallback {
        void IsEnabledMessage();
    }

    CameraBurstCaptureCallback() {
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j) {
        List<CameraCaptureSession.CaptureCallback> listEmptyList = this.ColorUtils.get(captureRequest);
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        Iterator<CameraCaptureSession.CaptureCallback> it = listEmptyList.iterator();
        while (it.hasNext()) {
            it.next().onCaptureBufferLost(cameraCaptureSession, captureRequest, surface, j);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        List<CameraCaptureSession.CaptureCallback> listEmptyList = this.ColorUtils.get(captureRequest);
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        Iterator<CameraCaptureSession.CaptureCallback> it = listEmptyList.iterator();
        while (it.hasNext()) {
            it.next().onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        List<CameraCaptureSession.CaptureCallback> listEmptyList = this.ColorUtils.get(captureRequest);
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        Iterator<CameraCaptureSession.CaptureCallback> it = listEmptyList.iterator();
        while (it.hasNext()) {
            it.next().onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
        List<CameraCaptureSession.CaptureCallback> listEmptyList = this.ColorUtils.get(captureRequest);
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        Iterator<CameraCaptureSession.CaptureCallback> it = listEmptyList.iterator();
        while (it.hasNext()) {
            it.next().onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
        List<CameraCaptureSession.CaptureCallback> listEmptyList = this.ColorUtils.get(captureRequest);
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        Iterator<CameraCaptureSession.CaptureCallback> it = listEmptyList.iterator();
        while (it.hasNext()) {
            it.next().onCaptureStarted(cameraCaptureSession, captureRequest, j, j2);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i) {
        CaptureSequenceCallback captureSequenceCallback = this.IsEnabledMessageCompanion;
        if (captureSequenceCallback != null) {
            captureSequenceCallback.IsEnabledMessage();
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i, long j) {
        CaptureSequenceCallback captureSequenceCallback = this.IsEnabledMessageCompanion;
        if (captureSequenceCallback != null) {
            captureSequenceCallback.IsEnabledMessage();
        }
    }
}
