package androidx.camera.core;

import androidx.camera.core.impl.CaptureBundle;
import androidx.camera.core.impl.CaptureStage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class CaptureBundles {
    static CaptureBundle IsEnabledMessage() {
        return new CaptureBundleImpl(Arrays.asList(new CaptureStage.DefaultCaptureStage()));
    }

    static CaptureBundle ColorUtils(List<CaptureStage> list) {
        return new CaptureBundleImpl(list);
    }

    static final class CaptureBundleImpl implements CaptureBundle {
        final List<CaptureStage> IsEnabledMessage;

        CaptureBundleImpl(List<CaptureStage> list) {
            if (list != null && !list.isEmpty()) {
                this.IsEnabledMessage = Collections.unmodifiableList(new ArrayList(list));
                return;
            }
            throw new IllegalArgumentException("Cannot set an empty CaptureStage list.");
        }

        @Override // androidx.camera.core.impl.CaptureBundle
        public final List<CaptureStage> ColorUtils() {
            return this.IsEnabledMessage;
        }
    }

    private CaptureBundles() {
    }
}
