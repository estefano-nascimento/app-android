package androidx.camera.core.impl;

import androidx.camera.core.CameraFilter;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class CameraFilters {
    public static final CameraFilter IsEnabledMessage = new CameraFilter() { // from class: androidx.camera.core.impl.CameraFilters$$ExternalSyntheticLambda0
        @Override // androidx.camera.core.CameraFilter
        public final List FlutterError(List list) {
            return CameraFilters.ColorUtilsCompanion(list);
        }
    };
    public static final CameraFilter IsEnabledMessageCompanion = new CameraFilter() { // from class: androidx.camera.core.impl.CameraFilters$$ExternalSyntheticLambda1
        @Override // androidx.camera.core.CameraFilter
        public final List FlutterError(List list) {
            return Collections.emptyList();
        }
    };

    static /* synthetic */ List ColorUtilsCompanion(List list) {
        return list;
    }

    private CameraFilters() {
    }
}
