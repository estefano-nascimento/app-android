package androidx.camera.core.impl;

import androidx.camera.core.impl.CaptureConfig;

/* JADX INFO: loaded from: classes2.dex */
public interface CaptureStage {
    CaptureConfig ColorUtilsCompanion();

    int FlutterError();

    public static final class DefaultCaptureStage implements CaptureStage {
        private final CaptureConfig ColorUtilsCompanion = new CaptureConfig.Builder().FlutterError();

        @Override // androidx.camera.core.impl.CaptureStage
        public final int FlutterError() {
            return 0;
        }

        @Override // androidx.camera.core.impl.CaptureStage
        public final CaptureConfig ColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }
    }
}
