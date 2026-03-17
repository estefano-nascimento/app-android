package androidx.camera.camera2.impl;

import androidx.camera.core.impl.MultiValueSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class CameraEventCallbacks extends MultiValueSet<CameraEventCallback> {
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private CameraEventCallbacks(CameraEventCallback... cameraEventCallbackArr) {
        this.IsEnabledMessage.addAll(Arrays.asList(cameraEventCallbackArr));
    }

    public static CameraEventCallbacks ColorUtils() {
        return new CameraEventCallbacks(new CameraEventCallback[0]);
    }

    public static final class ComboCameraEventCallback {
        public final List<CameraEventCallback> IsEnabledMessage = new ArrayList();

        public ComboCameraEventCallback(List<CameraEventCallback> list) {
            Iterator<CameraEventCallback> it = list.iterator();
            while (it.hasNext()) {
                this.IsEnabledMessage.add(it.next());
            }
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // androidx.camera.core.impl.MultiValueSet
    /* JADX INFO: renamed from: FlutterError */
    public final MultiValueSet<CameraEventCallback> clone() {
        CameraEventCallbacks cameraEventCallbacks = new CameraEventCallbacks(new CameraEventCallback[0]);
        cameraEventCallbacks.IsEnabledMessage.addAll(Collections.unmodifiableList(new ArrayList(this.IsEnabledMessage)));
        return cameraEventCallbacks;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // androidx.camera.core.impl.MultiValueSet
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        CameraEventCallbacks cameraEventCallbacks = new CameraEventCallbacks(new CameraEventCallback[0]);
        cameraEventCallbacks.IsEnabledMessage.addAll(Collections.unmodifiableList(new ArrayList(this.IsEnabledMessage)));
        return cameraEventCallbacks;
    }
}
