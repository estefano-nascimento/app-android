package androidx.camera.camera2.internal;

import android.content.Context;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.CameraManagerCompat;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.CameraFactory;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.CameraStateRegistry;
import androidx.camera.core.impl.CameraThreadConfig;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class Camera2CameraFactory implements CameraFactory {
    private final List<String> ColorUtilsCompanion;
    private final CameraThreadConfig FlutterError;
    final CameraManagerCompat IsEnabledMessageCompanion;
    private final Map<String, Camera2CameraInfoImpl> IsEnabledMessage = new HashMap();
    private final CameraStateRegistry ColorUtils = new CameraStateRegistry();

    public Camera2CameraFactory(Context context, CameraThreadConfig cameraThreadConfig, CameraSelector cameraSelector) throws InitializationException {
        this.FlutterError = cameraThreadConfig;
        this.IsEnabledMessageCompanion = CameraManagerCompat.ColorUtils(context, cameraThreadConfig.IsEnabledMessageCompanion());
        this.ColorUtilsCompanion = CameraSelectionOptimizer.ColorUtilsCompanion(this, cameraSelector);
    }

    @Override // androidx.camera.core.impl.CameraFactory
    public final CameraInternal FlutterError(String str) throws CameraUnavailableException {
        if (!this.ColorUtilsCompanion.contains(str)) {
            throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
        }
        return new Camera2CameraImpl(this.IsEnabledMessageCompanion, str, IsEnabledMessageCompanion(str), this.ColorUtils, this.FlutterError.IsEnabledMessage(), this.FlutterError.IsEnabledMessageCompanion());
    }

    final Camera2CameraInfoImpl IsEnabledMessageCompanion(String str) throws CameraUnavailableException {
        try {
            Camera2CameraInfoImpl camera2CameraInfoImpl = this.IsEnabledMessage.get(str);
            if (camera2CameraInfoImpl != null) {
                return camera2CameraInfoImpl;
            }
            Camera2CameraInfoImpl camera2CameraInfoImpl2 = new Camera2CameraInfoImpl(str, this.IsEnabledMessageCompanion.FlutterError(str));
            this.IsEnabledMessage.put(str, camera2CameraInfoImpl2);
            return camera2CameraInfoImpl2;
        } catch (CameraAccessExceptionCompat e) {
            throw CameraUnavailableExceptionHelper.FlutterError(e);
        }
    }

    @Override // androidx.camera.core.impl.CameraFactory
    public final Set<String> IsEnabledMessage() {
        return new LinkedHashSet(this.ColorUtilsCompanion);
    }

    @Override // androidx.camera.core.impl.CameraFactory
    public final /* bridge */ /* synthetic */ Object IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
