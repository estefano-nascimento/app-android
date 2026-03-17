package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.CameraInfoInternal;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.MutableOptionsBundle;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.internal.TargetConfig;
import androidx.camera.core.internal.utils.UseCaseConfigUtil;
import androidx.core.util.Preconditions;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class UseCase {
    public UseCaseConfig<?> CoroutineDebuggingKt;
    public UseCaseConfig<?> ICustomTabsCallback;
    public Size Messages_gKt;
    public UseCaseConfig<?> WakelockPlusApiCodec;
    public UseCaseConfig<?> WakelockPlusApiCompanionExternalSyntheticLambda0;
    public CameraInternal WakelockPlusApiCompanioncodec2;
    public Rect _CREATION;
    public final Set<StateChangeCallback> _BOUNDARY = new HashSet();
    public final Object ArtificialStackFrames = new Object();
    private State FlutterError = State.INACTIVE;
    public SessionConfig WakelockPlusApiCompanionExternalSyntheticLambda1 = SessionConfig.FlutterError();

    /* JADX INFO: loaded from: classes2.dex */
    public interface EventCallback {
    }

    /* JADX INFO: loaded from: classes2.dex */
    enum State {
        ACTIVE,
        INACTIVE
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface StateChangeCallback {
        void ColorUtils(UseCase useCase);

        void ColorUtilsCompanion(UseCase useCase);

        void FlutterError(UseCase useCase);

        void IsEnabledMessageCompanion(UseCase useCase);
    }

    public abstract UseCaseConfig.Builder<?, ?, ?> ColorUtils(Config config);

    public abstract UseCaseConfig<?> ColorUtils(boolean z, UseCaseConfigFactory useCaseConfigFactory);

    public void ColorUtils() {
    }

    public void ColorUtilsCompanion() {
    }

    protected abstract Size IsEnabledMessage(Size size);

    protected void ToggleMessage() {
    }

    public void WakelockPlusApiCompanion() {
    }

    protected UseCase(UseCaseConfig<?> useCaseConfig) {
        this.ICustomTabsCallback = useCaseConfig;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = useCaseConfig;
    }

    public final UseCaseConfig<?> IsEnabledMessageCompanion(CameraInfoInternal cameraInfoInternal, UseCaseConfig<?> useCaseConfig, UseCaseConfig<?> useCaseConfig2) {
        MutableOptionsBundle mutableOptionsBundleColorUtils;
        if (useCaseConfig2 != null) {
            mutableOptionsBundleColorUtils = MutableOptionsBundle.ColorUtilsCompanion(useCaseConfig2);
            mutableOptionsBundleColorUtils.ColorUtilsCompanion(TargetConfig._BOUNDARY);
        } else {
            mutableOptionsBundleColorUtils = MutableOptionsBundle.ColorUtils();
        }
        for (Config.Option<?> option : this.ICustomTabsCallback.Messages_gKt()) {
            mutableOptionsBundleColorUtils.ColorUtilsCompanion(option, this.ICustomTabsCallback.IsEnabledMessage(option), this.ICustomTabsCallback.FlutterError(option));
        }
        if (useCaseConfig != null) {
            for (Config.Option<?> option2 : useCaseConfig.Messages_gKt()) {
                if (!option2.IsEnabledMessage().equals(TargetConfig._BOUNDARY.IsEnabledMessage())) {
                    mutableOptionsBundleColorUtils.ColorUtilsCompanion(option2, useCaseConfig.IsEnabledMessage(option2), useCaseConfig.FlutterError(option2));
                }
            }
        }
        if (mutableOptionsBundleColorUtils.ColorUtils(ImageOutputConfig.h_) && mutableOptionsBundleColorUtils.ColorUtils(ImageOutputConfig.g_)) {
            mutableOptionsBundleColorUtils.ColorUtilsCompanion(ImageOutputConfig.g_);
        }
        return IsEnabledMessage(cameraInfoInternal, ColorUtils(mutableOptionsBundleColorUtils));
    }

    UseCaseConfig<?> IsEnabledMessage(CameraInfoInternal cameraInfoInternal, UseCaseConfig.Builder<?, ?, ?> builder) {
        return builder.ColorUtilsCompanion();
    }

    protected final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        this.FlutterError = State.ACTIVE;
        ICustomTabsCallback();
    }

    protected final void WakelockPlusApiCompanioncodec2() {
        this.FlutterError = State.INACTIVE;
        ICustomTabsCallback();
    }

    protected final void _CREATION() {
        Iterator<StateChangeCallback> it = this._BOUNDARY.iterator();
        while (it.hasNext()) {
            it.next().IsEnabledMessageCompanion(this);
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.UseCase$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[State.values().length];
            IsEnabledMessageCompanion = iArr;
            try {
                iArr[State.INACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessageCompanion[State.ACTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public final void ICustomTabsCallback() {
        int i = AnonymousClass1.IsEnabledMessageCompanion[this.FlutterError.ordinal()];
        if (i == 1) {
            Iterator<StateChangeCallback> it = this._BOUNDARY.iterator();
            while (it.hasNext()) {
                it.next().FlutterError(this);
            }
        } else if (i == 2) {
            Iterator<StateChangeCallback> it2 = this._BOUNDARY.iterator();
            while (it2.hasNext()) {
                it2.next().ColorUtils(this);
            }
        }
    }

    protected final String WakelockPlusApiCodec() {
        CameraInternal cameraInternalWakelockPlusApi = WakelockPlusApi();
        StringBuilder sb = new StringBuilder("No camera attached to use case: ");
        sb.append(this);
        return ((CameraInternal) Preconditions.IsEnabledMessageCompanion(cameraInternalWakelockPlusApi, sb.toString())).WakelockPlusApi().FlutterError();
    }

    protected final boolean ColorUtilsCompanion(String str) {
        if (WakelockPlusApi() == null) {
            return false;
        }
        return Objects.equals(str, WakelockPlusApiCodec());
    }

    public final String ArtificialStackFrames() {
        UseCaseConfig<?> useCaseConfig = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        StringBuilder sb = new StringBuilder("<UnknownUseCase-");
        sb.append(hashCode());
        sb.append(">");
        return useCaseConfig.ColorUtilsCompanion(sb.toString());
    }

    public final CameraInternal WakelockPlusApi() {
        CameraInternal cameraInternal;
        synchronized (this.ArtificialStackFrames) {
            cameraInternal = this.WakelockPlusApiCompanioncodec2;
        }
        return cameraInternal;
    }

    public final void FlutterError(Size size) {
        this.Messages_gKt = IsEnabledMessage(size);
    }

    public final void _BOUNDARY() {
        ToggleMessage();
    }

    protected final CameraControlInternal WakelockPlusApiCompanionExternalSyntheticLambda1() {
        synchronized (this.ArtificialStackFrames) {
            CameraInternal cameraInternal = this.WakelockPlusApiCompanioncodec2;
            if (cameraInternal == null) {
                return CameraControlInternal.WakelockPlusApiCodec;
            }
            return cameraInternal.ToggleMessageCompanion();
        }
    }

    protected final boolean IsEnabledMessage(int i) {
        int iColorUtils = ((ImageOutputConfig) this.WakelockPlusApiCompanionExternalSyntheticLambda0).ColorUtils(-1);
        if (iColorUtils != -1 && iColorUtils == i) {
            return false;
        }
        UseCaseConfig.Builder<?, ?, ?> builderColorUtils = ColorUtils(this.ICustomTabsCallback);
        UseCaseConfigUtil.ColorUtilsCompanion(builderColorUtils, i);
        this.ICustomTabsCallback = builderColorUtils.ColorUtilsCompanion();
        CameraInternal cameraInternalWakelockPlusApi = WakelockPlusApi();
        if (cameraInternalWakelockPlusApi == null) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = this.ICustomTabsCallback;
            return true;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = IsEnabledMessageCompanion(cameraInternalWakelockPlusApi.WakelockPlusApi(), this.CoroutineDebuggingKt, this.WakelockPlusApiCodec);
        return true;
    }

    public void ColorUtils(Rect rect) {
        this._CREATION = rect;
    }
}
