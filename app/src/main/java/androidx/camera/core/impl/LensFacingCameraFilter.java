package androidx.camera.core.impl;

import androidx.camera.core.CameraFilter;
import androidx.camera.core.CameraInfo;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class LensFacingCameraFilter implements CameraFilter {
    public int IsEnabledMessage;

    public LensFacingCameraFilter(int i) {
        this.IsEnabledMessage = i;
    }

    @Override // androidx.camera.core.CameraFilter
    public final List<CameraInfo> FlutterError(List<CameraInfo> list) {
        ArrayList arrayList = new ArrayList();
        for (CameraInfo cameraInfo : list) {
            Preconditions.FlutterError(cameraInfo instanceof CameraInfoInternal, "The camera info doesn't contain internal implementation.");
            Integer numColorUtilsCompanion = ((CameraInfoInternal) cameraInfo).ColorUtilsCompanion();
            if (numColorUtilsCompanion != null && numColorUtilsCompanion.intValue() == this.IsEnabledMessage) {
                arrayList.add(cameraInfo);
            }
        }
        return arrayList;
    }
}
