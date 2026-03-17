package androidx.camera.core.impl;

/* JADX INFO: loaded from: classes6.dex */
public final class CameraCaptureFailure {
    public final Reason IsEnabledMessageCompanion;

    public enum Reason {
        ERROR
    }

    public CameraCaptureFailure(Reason reason) {
        this.IsEnabledMessageCompanion = reason;
    }
}
