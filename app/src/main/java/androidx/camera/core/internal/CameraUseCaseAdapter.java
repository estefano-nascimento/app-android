package androidx.camera.core.internal;

import androidx.camera.core.Camera;
import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.Logger;
import androidx.camera.core.UseCase;
import androidx.camera.core.ViewPort;
import androidx.camera.core.impl.CameraConfig;
import androidx.camera.core.impl.CameraConfigs;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.CameraDeviceSurfaceManager;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.UseCaseConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class CameraUseCaseAdapter implements Camera {
    public final CameraDeviceSurfaceManager ColorUtils;
    public final CameraId FlutterError;
    public CameraInternal IsEnabledMessageCompanion;
    public final UseCaseConfigFactory Messages_gKt;
    private final LinkedHashSet<CameraInternal> ToggleMessage;
    public ViewPort WakelockPlusApiCompanion;
    public final List<UseCase> WakelockPlusApi = new ArrayList();
    public CameraConfig IsEnabledMessage = CameraConfigs.ColorUtils();
    public final Object ToggleMessageCompanion = new Object();
    public boolean ColorUtilsCompanion = true;
    private Config WakelockPlusApiCompanioncodec2 = null;

    public CameraUseCaseAdapter(LinkedHashSet<CameraInternal> linkedHashSet, CameraDeviceSurfaceManager cameraDeviceSurfaceManager, UseCaseConfigFactory useCaseConfigFactory) {
        this.IsEnabledMessageCompanion = linkedHashSet.iterator().next();
        LinkedHashSet<CameraInternal> linkedHashSet2 = new LinkedHashSet<>(linkedHashSet);
        this.ToggleMessage = linkedHashSet2;
        this.FlutterError = new CameraId(linkedHashSet2);
        this.ColorUtils = cameraDeviceSurfaceManager;
        this.Messages_gKt = useCaseConfigFactory;
    }

    public static CameraId FlutterError(LinkedHashSet<CameraInternal> linkedHashSet) {
        return new CameraId(linkedHashSet);
    }

    public final void FlutterError(Collection<UseCase> collection) {
        synchronized (this.ToggleMessageCompanion) {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(collection);
            for (UseCase useCase : collection) {
                if (!this.WakelockPlusApi.contains(useCase)) {
                    Logger.FlutterError();
                } else {
                    CameraInternal cameraInternal = this.IsEnabledMessageCompanion;
                    useCase.ColorUtils();
                    useCase.WakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion();
                    synchronized (useCase.ArtificialStackFrames) {
                        Preconditions.ColorUtils(cameraInternal == useCase.WakelockPlusApiCompanioncodec2);
                        useCase._BOUNDARY.remove(useCase.WakelockPlusApiCompanioncodec2);
                        useCase.WakelockPlusApiCompanioncodec2 = null;
                    }
                    useCase.Messages_gKt = null;
                    useCase._CREATION = null;
                    useCase.WakelockPlusApiCompanionExternalSyntheticLambda0 = useCase.ICustomTabsCallback;
                    useCase.CoroutineDebuggingKt = null;
                    useCase.WakelockPlusApiCodec = null;
                }
            }
            this.WakelockPlusApi.removeAll(collection);
        }
    }

    public final List<UseCase> IsEnabledMessageCompanion() {
        ArrayList arrayList;
        synchronized (this.ToggleMessageCompanion) {
            arrayList = new ArrayList(this.WakelockPlusApi);
        }
        return arrayList;
    }

    public final void IsEnabledMessage() {
        synchronized (this.ToggleMessageCompanion) {
            if (!this.ColorUtilsCompanion) {
                this.IsEnabledMessageCompanion.ColorUtilsCompanion(this.WakelockPlusApi);
                synchronized (this.ToggleMessageCompanion) {
                    if (this.WakelockPlusApiCompanioncodec2 != null) {
                        this.IsEnabledMessageCompanion.ToggleMessageCompanion().IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2);
                    }
                }
                Iterator<UseCase> it = this.WakelockPlusApi.iterator();
                while (it.hasNext()) {
                    it.next().ICustomTabsCallback();
                }
                this.ColorUtilsCompanion = true;
            }
        }
    }

    public final void FlutterError() {
        synchronized (this.ToggleMessageCompanion) {
            if (this.ColorUtilsCompanion) {
                synchronized (this.ToggleMessageCompanion) {
                    CameraControlInternal cameraControlInternalToggleMessageCompanion = this.IsEnabledMessageCompanion.ToggleMessageCompanion();
                    this.WakelockPlusApiCompanioncodec2 = cameraControlInternalToggleMessageCompanion.IsEnabledMessageCompanion();
                    cameraControlInternalToggleMessageCompanion.FlutterError();
                }
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(new ArrayList(this.WakelockPlusApi));
                this.ColorUtilsCompanion = false;
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static class ConfigPair {
        public UseCaseConfig<?> ColorUtilsCompanion;
        public UseCaseConfig<?> FlutterError;

        public ConfigPair(UseCaseConfig<?> useCaseConfig, UseCaseConfig<?> useCaseConfig2) {
            this.FlutterError = useCaseConfig;
            this.ColorUtilsCompanion = useCaseConfig2;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class CameraId {
        private final List<String> IsEnabledMessageCompanion = new ArrayList();

        CameraId(LinkedHashSet<CameraInternal> linkedHashSet) {
            Iterator<CameraInternal> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                this.IsEnabledMessageCompanion.add(it.next().WakelockPlusApi().FlutterError());
            }
        }

        public final boolean equals(Object obj) {
            if (obj instanceof CameraId) {
                return this.IsEnabledMessageCompanion.equals(((CameraId) obj).IsEnabledMessageCompanion);
            }
            return false;
        }

        public final int hashCode() {
            return this.IsEnabledMessageCompanion.hashCode() * 53;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class CameraException extends Exception {
        public CameraException() {
        }

        public CameraException(String str) {
            super(str);
        }
    }

    @Override // androidx.camera.core.Camera
    public final CameraControl Messages_gKt() {
        return this.IsEnabledMessageCompanion.ToggleMessageCompanion();
    }

    @Override // androidx.camera.core.Camera
    public final CameraInfo ToggleMessage() {
        return this.IsEnabledMessageCompanion.WakelockPlusApi();
    }
}
