package androidx.camera.core.impl;

import android.content.Context;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public interface CameraFactory {

    public interface Provider {
        CameraFactory IsEnabledMessageCompanion(Context context, CameraThreadConfig cameraThreadConfig, CameraSelector cameraSelector) throws InitializationException;
    }

    CameraInternal FlutterError(String str) throws CameraUnavailableException;

    Set<String> IsEnabledMessage();

    Object IsEnabledMessageCompanion();
}
