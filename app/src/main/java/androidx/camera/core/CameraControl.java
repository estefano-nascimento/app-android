package androidx.camera.core;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes.dex */
public interface CameraControl {
    ListenableFuture<FocusMeteringResult> ColorUtils(FocusMeteringAction focusMeteringAction);

    ListenableFuture<Void> ColorUtils(boolean z);

    ListenableFuture<Void> IsEnabledMessage(float f);

    /* JADX INFO: loaded from: classes2.dex */
    public static final class OperationCanceledException extends Exception {
        public OperationCanceledException(String str) {
            super(str);
        }
    }
}
