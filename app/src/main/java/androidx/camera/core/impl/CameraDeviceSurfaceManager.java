package androidx.camera.core.impl;

import android.content.Context;
import android.util.Size;
import androidx.camera.core.InitializationException;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public interface CameraDeviceSurfaceManager {

    public interface Provider {
        CameraDeviceSurfaceManager IsEnabledMessageCompanion(Context context, Object obj, Set<String> set) throws InitializationException;
    }

    SurfaceConfig FlutterError(String str, int i, Size size);

    Map<UseCaseConfig<?>, Size> FlutterError(String str, List<SurfaceConfig> list, List<UseCaseConfig<?>> list2);
}
