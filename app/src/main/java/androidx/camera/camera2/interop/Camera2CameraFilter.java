package androidx.camera.camera2.interop;

import androidx.camera.core.CameraInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class Camera2CameraFilter {

    public interface Camera2Filter {
        List<Camera2CameraInfo> ColorUtils();
    }

    static /* synthetic */ List IsEnabledMessage(Camera2Filter camera2Filter, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Camera2CameraInfo.IsEnabledMessageCompanion((CameraInfo) it.next()));
        }
        Collections.unmodifiableList(arrayList);
        List<Camera2CameraInfo> listColorUtils = camera2Filter.ColorUtils();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            CameraInfo cameraInfo = (CameraInfo) it2.next();
            if (listColorUtils.contains(Camera2CameraInfo.IsEnabledMessageCompanion(cameraInfo))) {
                arrayList2.add(cameraInfo);
            }
        }
        return arrayList2;
    }

    private Camera2CameraFilter() {
    }
}
