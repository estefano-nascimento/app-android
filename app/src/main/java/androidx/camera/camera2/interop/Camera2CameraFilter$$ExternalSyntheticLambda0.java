package androidx.camera.camera2.interop;

import androidx.camera.camera2.interop.Camera2CameraFilter;
import androidx.camera.core.CameraFilter;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class Camera2CameraFilter$$ExternalSyntheticLambda0 implements CameraFilter {
    public final /* synthetic */ Camera2CameraFilter.Camera2Filter ColorUtils;

    @Override // androidx.camera.core.CameraFilter
    public final List FlutterError(List list) {
        return Camera2CameraFilter.IsEnabledMessage(this.ColorUtils, list);
    }
}
