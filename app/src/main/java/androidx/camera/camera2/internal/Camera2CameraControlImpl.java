package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Looper;
import android.util.ArrayMap;
import android.util.Rational;
import androidx.camera.camera2.impl.Camera2ImplConfig;
import androidx.camera.camera2.internal.Camera2CameraControlImpl;
import androidx.camera.camera2.internal.Camera2CameraControlImpl$$ExternalSyntheticLambda5;
import androidx.camera.camera2.internal.compat.CameraCharacteristicsCompat;
import androidx.camera.camera2.internal.compat.workaround.AeFpsRange;
import androidx.camera.camera2.internal.compat.workaround.AutoFlashAEModeDisabler;
import androidx.camera.camera2.interop.Camera2CameraControl;
import androidx.camera.camera2.interop.CaptureRequestOptions;
import androidx.camera.core.CameraControl;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.FocusMeteringResult;
import androidx.camera.core.Logger;
import androidx.camera.core.MeteringPoint;
import androidx.camera.core.ZoomState;
import androidx.camera.core.impl.CameraCaptureCallback;
import androidx.camera.core.impl.CameraCaptureFailure;
import androidx.camera.core.impl.CameraCaptureResult;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.CaptureConfig;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.MutableOptionsBundle;
import androidx.camera.core.impl.OptionsBundle;
import androidx.camera.core.impl.Quirks;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.camera.core.internal.ImmutableZoomState;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class Camera2CameraControlImpl implements CameraControlInternal {
    private final AeFpsRange ArtificialStackFrames;
    public final Executor ColorUtils;
    final CameraCaptureCallbackSet ColorUtilsCompanion;
    private volatile int CoroutineDebuggingKt;
    final CameraControlInternal.ControlUpdateCallback FlutterError;
    private final ExposureControl ICustomTabsCallback;
    private volatile boolean ICustomTabsCallbackDefault;
    final Camera2CameraControl IsEnabledMessage;
    final CameraCharacteristicsCompat IsEnabledMessageCompanion;
    final FocusMeteringControl Messages_gKt;
    volatile Rational ToggleMessage;
    final Object ToggleMessageCompanion = new Object();
    final TorchControl WakelockPlusApi;
    final CameraControlSessionCallback WakelockPlusApiCompanion;
    final ZoomControl WakelockPlusApiCompanionExternalSyntheticLambda0;
    int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final AutoFlashAEModeDisabler WakelockPlusApiCompanioncodec2;
    private final SessionConfig.Builder _CREATION;

    public interface CaptureResultListener {
        boolean FlutterError(TotalCaptureResult totalCaptureResult);
    }

    static /* synthetic */ void ColorUtilsCompanion() {
    }

    static /* synthetic */ void IsEnabledMessage() {
    }

    Camera2CameraControlImpl(CameraCharacteristicsCompat cameraCharacteristicsCompat, ScheduledExecutorService scheduledExecutorService, Executor executor, CameraControlInternal.ControlUpdateCallback controlUpdateCallback, Quirks quirks) {
        SessionConfig.Builder builder = new SessionConfig.Builder();
        this._CREATION = builder;
        this.ToggleMessage = null;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
        this.ICustomTabsCallbackDefault = false;
        this.CoroutineDebuggingKt = 2;
        this.WakelockPlusApiCompanioncodec2 = new AutoFlashAEModeDisabler();
        CameraCaptureCallbackSet cameraCaptureCallbackSet = new CameraCaptureCallbackSet();
        this.ColorUtilsCompanion = cameraCaptureCallbackSet;
        this.IsEnabledMessageCompanion = cameraCharacteristicsCompat;
        this.FlutterError = controlUpdateCallback;
        this.ColorUtils = executor;
        CameraControlSessionCallback cameraControlSessionCallback = new CameraControlSessionCallback(executor);
        this.WakelockPlusApiCompanion = cameraControlSessionCallback;
        builder.ColorUtilsCompanion.FlutterError = 1;
        builder.ColorUtilsCompanion.IsEnabledMessageCompanion(CaptureCallbackContainer.FlutterError(cameraControlSessionCallback));
        builder.ColorUtilsCompanion.IsEnabledMessageCompanion(cameraCaptureCallbackSet);
        this.ICustomTabsCallback = new ExposureControl(this, cameraCharacteristicsCompat, executor);
        this.Messages_gKt = new FocusMeteringControl(this, scheduledExecutorService, executor);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new ZoomControl(this, cameraCharacteristicsCompat, executor);
        this.WakelockPlusApi = new TorchControl(this, cameraCharacteristicsCompat, executor);
        this.ArtificialStackFrames = new AeFpsRange(quirks);
        this.IsEnabledMessage = new Camera2CameraControl(this, executor);
        executor.execute(new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraControlImpl$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                Camera2CameraControlImpl camera2CameraControlImpl = this.ColorUtils;
                camera2CameraControlImpl.WakelockPlusApiCompanion.IsEnabledMessageCompanion.add(camera2CameraControlImpl.IsEnabledMessage.IsEnabledMessageCompanion);
            }
        });
        executor.execute(new Camera2CameraControlImpl$$ExternalSyntheticLambda5(this));
    }

    final void ColorUtils() {
        synchronized (this.ToggleMessageCompanion) {
            int i = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (i == 0) {
                throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i - 1;
        }
    }

    private int WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i;
        synchronized (this.ToggleMessageCompanion) {
            i = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        return i;
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public final void IsEnabledMessageCompanion(Config config) {
        final Camera2CameraControl camera2CameraControl = this.IsEnabledMessage;
        CaptureRequestOptions captureRequestOptions = new CaptureRequestOptions(OptionsBundle.ColorUtils(CaptureRequestOptions.Builder.FlutterError(config).IsEnabledMessageCompanion));
        synchronized (camera2CameraControl.ToggleMessage) {
            for (Config.Option option : captureRequestOptions.Messages_gKt()) {
                camera2CameraControl.ColorUtilsCompanion.ColorUtils.FlutterError(option, captureRequestOptions.FlutterError(option));
            }
        }
        Futures.ColorUtils(CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.camera2.interop.Camera2CameraControl$$ExternalSyntheticLambda3
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(final CallbackToFutureAdapter.Completer completer) {
                final Camera2CameraControl camera2CameraControl2 = camera2CameraControl;
                camera2CameraControl2.IsEnabledMessage.execute(new Runnable() { // from class: androidx.camera.camera2.interop.Camera2CameraControl$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        camera2CameraControl2.ColorUtilsCompanion(completer);
                    }
                });
                return "addCaptureRequestOptions";
            }
        })).addListener(new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraControlImpl$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                Camera2CameraControlImpl.ColorUtilsCompanion();
            }
        }, CameraXExecutors.FlutterError());
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public final Config IsEnabledMessageCompanion() {
        return this.IsEnabledMessage.IsEnabledMessage();
    }

    final void IsEnabledMessage(final boolean z) {
        ZoomState zoomStateIsEnabledMessage;
        FocusMeteringControl focusMeteringControl = this.Messages_gKt;
        if (z != focusMeteringControl.WakelockPlusApiCompanioncodec2) {
            focusMeteringControl.WakelockPlusApiCompanioncodec2 = z;
            if (!focusMeteringControl.WakelockPlusApiCompanioncodec2) {
                focusMeteringControl.ColorUtilsCompanion(null);
            }
        }
        ZoomControl zoomControl = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (zoomControl.IsEnabledMessage != z) {
            zoomControl.IsEnabledMessage = z;
            if (!z) {
                synchronized (zoomControl.FlutterError) {
                    zoomControl.FlutterError.FlutterError(1.0f);
                    zoomStateIsEnabledMessage = ImmutableZoomState.IsEnabledMessage(zoomControl.FlutterError);
                }
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    zoomControl.WakelockPlusApi.setValue(zoomStateIsEnabledMessage);
                } else {
                    zoomControl.WakelockPlusApi.postValue(zoomStateIsEnabledMessage);
                }
                zoomControl.ColorUtils.ColorUtils();
                zoomControl.IsEnabledMessageCompanion.ToggleMessageCompanion();
            }
        }
        TorchControl torchControl = this.WakelockPlusApi;
        if (torchControl.IsEnabledMessage != z) {
            torchControl.IsEnabledMessage = z;
            if (!z) {
                if (torchControl.WakelockPlusApi) {
                    torchControl.WakelockPlusApi = false;
                    torchControl.FlutterError.FlutterError(false);
                    TorchControl.IsEnabledMessage(torchControl.WakelockPlusApiCompanion, 0);
                }
                CallbackToFutureAdapter.Completer<Void> completer = torchControl.ColorUtils;
                if (completer != null) {
                    completer.FlutterError(new CameraControl.OperationCanceledException("Camera is not active."));
                    torchControl.ColorUtils = null;
                }
            }
        }
        ExposureControl exposureControl = this.ICustomTabsCallback;
        if (z != exposureControl.FlutterError) {
            exposureControl.FlutterError = z;
            if (!z) {
                ExposureStateImpl exposureStateImpl = exposureControl.IsEnabledMessage;
                synchronized (exposureStateImpl.IsEnabledMessageCompanion) {
                    exposureStateImpl.ColorUtils = 0;
                }
                exposureControl.ColorUtilsCompanion();
            }
        }
        final Camera2CameraControl camera2CameraControl = this.IsEnabledMessage;
        camera2CameraControl.IsEnabledMessage.execute(new Runnable() { // from class: androidx.camera.camera2.interop.Camera2CameraControl$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                Camera2CameraControl camera2CameraControl2 = camera2CameraControl;
                boolean z2 = z;
                if (camera2CameraControl2.ToggleMessageCompanion != z2) {
                    camera2CameraControl2.ToggleMessageCompanion = z2;
                    if (z2) {
                        if (camera2CameraControl2.Messages_gKt) {
                            Camera2CameraControlImpl camera2CameraControlImpl = camera2CameraControl2.ColorUtils;
                            camera2CameraControlImpl.ColorUtils.execute(new Camera2CameraControlImpl$$ExternalSyntheticLambda5(camera2CameraControlImpl));
                            camera2CameraControl2.Messages_gKt = false;
                            return;
                        }
                        return;
                    }
                    synchronized (camera2CameraControl2.ToggleMessage) {
                        camera2CameraControl2.ColorUtilsCompanion = new Camera2ImplConfig.Builder();
                    }
                    CallbackToFutureAdapter.Completer<Void> completer2 = camera2CameraControl2.FlutterError;
                    if (completer2 != null) {
                        completer2.FlutterError(new CameraControl.OperationCanceledException("The camera control has became inactive."));
                        camera2CameraControl2.FlutterError = null;
                    }
                }
            }
        });
    }

    final void ToggleMessageCompanion() {
        SessionConfig.Builder builder = this._CREATION;
        Config configMessages_gKt = Messages_gKt();
        builder.ColorUtilsCompanion.IsEnabledMessage = MutableOptionsBundle.ColorUtilsCompanion(configMessages_gKt);
        Object objIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessage().ToggleMessage.IsEnabledMessageCompanion(Camera2ImplConfig.IsEnabledMessageCompanion, (Object) null);
        if (objIsEnabledMessageCompanion != null && (objIsEnabledMessageCompanion instanceof Integer)) {
            this._CREATION.ColorUtilsCompanion.ColorUtilsCompanion.FlutterError("Camera2CameraControl", (Integer) objIsEnabledMessageCompanion);
        }
        this.FlutterError.ColorUtils(this._CREATION.FlutterError());
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public final Rect WakelockPlusApiCompanion() {
        return (Rect) Preconditions.IsEnabledMessage((Rect) this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }

    final void FlutterError(boolean z) {
        this.ICustomTabsCallbackDefault = z;
        if (!z) {
            CaptureConfig.Builder builder = new CaptureConfig.Builder();
            builder.FlutterError = 1;
            builder.ColorUtils = true;
            Camera2ImplConfig.Builder builder2 = new Camera2ImplConfig.Builder();
            CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
            Integer numValueOf = Integer.valueOf(IsEnabledMessageCompanion(1));
            builder2.ColorUtils.FlutterError(Camera2ImplConfig.ColorUtilsCompanion(key), numValueOf);
            builder2.ColorUtils.FlutterError(Camera2ImplConfig.ColorUtilsCompanion(CaptureRequest.FLASH_MODE), 0);
            builder.IsEnabledMessageCompanion(new Camera2ImplConfig(OptionsBundle.ColorUtils(builder2.ColorUtils)));
            this.FlutterError.FlutterError(Collections.singletonList(builder.FlutterError()));
        }
        ToggleMessageCompanion();
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0119 A[LOOP:1: B:96:0x0113->B:98:0x0119, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private androidx.camera.core.impl.Config Messages_gKt() {
        /*
            Method dump skipped, instruction units count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.Camera2CameraControlImpl.Messages_gKt():androidx.camera.core.impl.Config");
    }

    final int ColorUtils(int i) {
        int[] iArr = (int[]) this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        for (int i2 : iArr) {
            if (i == i2) {
                return i;
            }
        }
        for (int i3 : iArr) {
            if (4 == i3) {
                return 4;
            }
        }
        for (int i4 : iArr) {
            if (1 == i4) {
                return 1;
            }
        }
        return 0;
    }

    private int IsEnabledMessageCompanion(int i) {
        int[] iArr = (int[]) this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        for (int i2 : iArr) {
            if (i == i2) {
                return i;
            }
        }
        for (int i3 : iArr) {
            if (1 == i3) {
                return 1;
            }
        }
        return 0;
    }

    static final class CameraControlSessionCallback extends CameraCaptureSession.CaptureCallback {
        private final Executor IsEnabledMessage;
        final Set<CaptureResultListener> IsEnabledMessageCompanion = new HashSet();

        CameraControlSessionCallback(Executor executor) {
            this.IsEnabledMessage = executor;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, final TotalCaptureResult totalCaptureResult) {
            this.IsEnabledMessage.execute(new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraControlImpl$CameraControlSessionCallback$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Camera2CameraControlImpl.CameraControlSessionCallback cameraControlSessionCallback = this.IsEnabledMessage;
                    TotalCaptureResult totalCaptureResult2 = totalCaptureResult;
                    HashSet hashSet = new HashSet();
                    for (Camera2CameraControlImpl.CaptureResultListener captureResultListener : cameraControlSessionCallback.IsEnabledMessageCompanion) {
                        if (captureResultListener.FlutterError(totalCaptureResult2)) {
                            hashSet.add(captureResultListener);
                        }
                    }
                    if (hashSet.isEmpty()) {
                        return;
                    }
                    cameraControlSessionCallback.IsEnabledMessageCompanion.removeAll(hashSet);
                }
            });
        }
    }

    static final class CameraCaptureCallbackSet extends CameraCaptureCallback {
        Set<CameraCaptureCallback> ColorUtils = new HashSet();
        Map<CameraCaptureCallback, Executor> ColorUtilsCompanion = new ArrayMap();

        CameraCaptureCallbackSet() {
        }

        @Override // androidx.camera.core.impl.CameraCaptureCallback
        public final void IsEnabledMessageCompanion(final CameraCaptureResult cameraCaptureResult) {
            for (final CameraCaptureCallback cameraCaptureCallback : this.ColorUtils) {
                try {
                    this.ColorUtilsCompanion.get(cameraCaptureCallback).execute(new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraControlImpl$CameraCaptureCallbackSet$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            cameraCaptureCallback.IsEnabledMessageCompanion(cameraCaptureResult);
                        }
                    });
                } catch (RejectedExecutionException unused) {
                    Logger.IsEnabledMessage("Camera2CameraControlImp");
                }
            }
        }

        @Override // androidx.camera.core.impl.CameraCaptureCallback
        public final void IsEnabledMessageCompanion(final CameraCaptureFailure cameraCaptureFailure) {
            for (final CameraCaptureCallback cameraCaptureCallback : this.ColorUtils) {
                try {
                    this.ColorUtilsCompanion.get(cameraCaptureCallback).execute(new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraControlImpl$CameraCaptureCallbackSet$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            cameraCaptureCallback.IsEnabledMessageCompanion(cameraCaptureFailure);
                        }
                    });
                } catch (RejectedExecutionException unused) {
                    Logger.IsEnabledMessage("Camera2CameraControlImp");
                }
            }
        }

        @Override // androidx.camera.core.impl.CameraCaptureCallback
        public final void IsEnabledMessage() {
            for (final CameraCaptureCallback cameraCaptureCallback : this.ColorUtils) {
                try {
                    this.ColorUtilsCompanion.get(cameraCaptureCallback).execute(new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraControlImpl$CameraCaptureCallbackSet$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            cameraCaptureCallback.IsEnabledMessage();
                        }
                    });
                } catch (RejectedExecutionException unused) {
                    Logger.IsEnabledMessage("Camera2CameraControlImp");
                }
            }
        }
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public final void FlutterError(final boolean z, final boolean z2) {
        if (WakelockPlusApiCompanionExternalSyntheticLambda1() <= 0) {
            Logger.IsEnabledMessageCompanion();
        } else {
            this.ColorUtils.execute(new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraControlImpl$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    Camera2CameraControlImpl camera2CameraControlImpl = this.ColorUtils;
                    camera2CameraControlImpl.Messages_gKt.IsEnabledMessage(z, z2);
                }
            });
        }
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public final void FlutterError() {
        final Camera2CameraControl camera2CameraControl = this.IsEnabledMessage;
        synchronized (camera2CameraControl.ToggleMessage) {
            camera2CameraControl.ColorUtilsCompanion = new Camera2ImplConfig.Builder();
        }
        Futures.ColorUtils(CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.camera2.interop.Camera2CameraControl$$ExternalSyntheticLambda2
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(final CallbackToFutureAdapter.Completer completer) {
                final Camera2CameraControl camera2CameraControl2 = camera2CameraControl;
                camera2CameraControl2.IsEnabledMessage.execute(new Runnable() { // from class: androidx.camera.camera2.interop.Camera2CameraControl$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        camera2CameraControl2.ColorUtilsCompanion(completer);
                    }
                });
                return "clearCaptureRequestOptions";
            }
        })).addListener(new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraControlImpl$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                Camera2CameraControlImpl.IsEnabledMessage();
            }
        }, CameraXExecutors.FlutterError());
    }

    @Override // androidx.camera.core.CameraControl
    public final ListenableFuture<Void> ColorUtils(final boolean z) {
        ListenableFuture listenableFutureFlutterError;
        if (WakelockPlusApiCompanionExternalSyntheticLambda1() > 0) {
            final TorchControl torchControl = this.WakelockPlusApi;
            if (!torchControl.IsEnabledMessageCompanion) {
                Logger.ColorUtilsCompanion();
                listenableFutureFlutterError = Futures.ColorUtils(new IllegalStateException("No flash unit"));
            } else {
                TorchControl.IsEnabledMessage(torchControl.WakelockPlusApiCompanion, Integer.valueOf(z ? 1 : 0));
                listenableFutureFlutterError = CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.camera2.internal.TorchControl$$ExternalSyntheticLambda0
                    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
                    public final Object attachCompleter(final CallbackToFutureAdapter.Completer completer) {
                        final TorchControl torchControl2 = torchControl;
                        final boolean z2 = z;
                        torchControl2.ColorUtilsCompanion.execute(new Runnable() { // from class: androidx.camera.camera2.internal.TorchControl$$ExternalSyntheticLambda1
                            /* JADX WARN: Type inference fix 'apply assigned field type' failed
                            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                             */
                            @Override // java.lang.Runnable
                            public final void run() {
                                TorchControl torchControl3 = torchControl2;
                                CallbackToFutureAdapter.Completer<Void> completer2 = completer;
                                boolean z3 = z2;
                                if (!torchControl3.IsEnabledMessage) {
                                    TorchControl.IsEnabledMessage(torchControl3.WakelockPlusApiCompanion, 0);
                                    completer2.FlutterError(new CameraControl.OperationCanceledException("Camera is not active."));
                                    return;
                                }
                                torchControl3.WakelockPlusApi = z3;
                                torchControl3.FlutterError.FlutterError(z3);
                                TorchControl.IsEnabledMessage(torchControl3.WakelockPlusApiCompanion, Integer.valueOf(z3 ? 1 : 0));
                                CallbackToFutureAdapter.Completer<Void> completer3 = torchControl3.ColorUtils;
                                if (completer3 != null) {
                                    completer3.FlutterError(new CameraControl.OperationCanceledException("There is a new enableTorch being set"));
                                }
                                torchControl3.ColorUtils = completer2;
                            }
                        });
                        StringBuilder sb = new StringBuilder("enableTorch: ");
                        sb.append(z2);
                        return sb.toString();
                    }
                });
            }
            return Futures.ColorUtils(listenableFutureFlutterError);
        }
        return Futures.ColorUtils(new CameraControl.OperationCanceledException("Camera is not active."));
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public final void IsEnabledMessage(int i) {
        if (WakelockPlusApiCompanionExternalSyntheticLambda1() > 0) {
            this.CoroutineDebuggingKt = i;
            this.ColorUtils.execute(new Camera2CameraControlImpl$$ExternalSyntheticLambda5(this));
        } else {
            Logger.IsEnabledMessageCompanion();
        }
    }

    @Override // androidx.camera.core.CameraControl
    public final ListenableFuture<Void> IsEnabledMessage(float f) {
        if (WakelockPlusApiCompanionExternalSyntheticLambda1() <= 0) {
            return Futures.ColorUtils(new CameraControl.OperationCanceledException("Camera is not active."));
        }
        return Futures.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion(f));
    }

    @Override // androidx.camera.core.CameraControl
    public final ListenableFuture<FocusMeteringResult> ColorUtils(final FocusMeteringAction focusMeteringAction) {
        if (WakelockPlusApiCompanionExternalSyntheticLambda1() > 0) {
            final FocusMeteringControl focusMeteringControl = this.Messages_gKt;
            final Rational rational = this.ToggleMessage;
            return Futures.ColorUtils(CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.camera2.internal.FocusMeteringControl$$ExternalSyntheticLambda0
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
                public final Object attachCompleter(final CallbackToFutureAdapter.Completer completer) {
                    final FocusMeteringControl focusMeteringControl2 = focusMeteringControl;
                    final FocusMeteringAction focusMeteringAction2 = focusMeteringAction;
                    final Rational rational2 = rational;
                    focusMeteringControl2.ToggleMessageCompanion.execute(new Runnable() { // from class: androidx.camera.camera2.internal.FocusMeteringControl$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            final FocusMeteringControl focusMeteringControl3 = focusMeteringControl2;
                            CallbackToFutureAdapter.Completer<FocusMeteringResult> completer2 = completer;
                            FocusMeteringAction focusMeteringAction3 = focusMeteringAction2;
                            Rational rational3 = rational2;
                            if (!focusMeteringControl3.WakelockPlusApiCompanioncodec2) {
                                completer2.FlutterError(new CameraControl.OperationCanceledException("Camera is not active."));
                                return;
                            }
                            if (focusMeteringAction3.IsEnabledMessage.isEmpty() && focusMeteringAction3.ColorUtils.isEmpty() && focusMeteringAction3.FlutterError.isEmpty()) {
                                completer2.FlutterError(new IllegalArgumentException("No AF/AE/AWB MeteringPoints are added."));
                                return;
                            }
                            int size = focusMeteringAction3.IsEnabledMessage.size();
                            Integer num = (Integer) focusMeteringControl3.IsEnabledMessageCompanion.IsEnabledMessageCompanion.IsEnabledMessageCompanion(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
                            int iMin = Math.min(size, num == null ? 0 : num.intValue());
                            int size2 = focusMeteringAction3.ColorUtils.size();
                            Integer num2 = (Integer) focusMeteringControl3.IsEnabledMessageCompanion.IsEnabledMessageCompanion.IsEnabledMessageCompanion(CameraCharacteristics.CONTROL_MAX_REGIONS_AE);
                            int iMin2 = Math.min(size2, num2 == null ? 0 : num2.intValue());
                            int size3 = focusMeteringAction3.FlutterError.size();
                            Integer num3 = (Integer) focusMeteringControl3.IsEnabledMessageCompanion.IsEnabledMessageCompanion.IsEnabledMessageCompanion(CameraCharacteristics.CONTROL_MAX_REGIONS_AWB);
                            int iMin3 = Math.min(size3, num3 == null ? 0 : num3.intValue());
                            if (iMin + iMin2 + iMin3 <= 0) {
                                completer2.FlutterError(new IllegalArgumentException("None of the specified AF/AE/AWB MeteringPoints is supported on this camera."));
                                return;
                            }
                            ArrayList<MeteringPoint> arrayList = new ArrayList();
                            ArrayList<MeteringPoint> arrayList2 = new ArrayList();
                            ArrayList<MeteringPoint> arrayList3 = new ArrayList();
                            if (iMin > 0) {
                                arrayList.addAll(focusMeteringAction3.IsEnabledMessage.subList(0, iMin));
                            }
                            if (iMin2 > 0) {
                                arrayList2.addAll(focusMeteringAction3.ColorUtils.subList(0, iMin2));
                            }
                            if (iMin3 > 0) {
                                arrayList3.addAll(focusMeteringAction3.FlutterError.subList(0, iMin3));
                            }
                            Rect rectIsEnabledMessageCompanion = focusMeteringControl3.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils.IsEnabledMessageCompanion();
                            Rational rational4 = new Rational(rectIsEnabledMessageCompanion.width(), rectIsEnabledMessageCompanion.height());
                            if (rational3 == null) {
                                rational3 = rational4;
                            }
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = new ArrayList();
                            for (MeteringPoint meteringPoint : arrayList) {
                                if (FocusMeteringControl.IsEnabledMessage(meteringPoint)) {
                                    MeteringRectangle meteringRectangleIsEnabledMessage = FocusMeteringControl.IsEnabledMessage(meteringPoint, FocusMeteringControl.IsEnabledMessageCompanion(meteringPoint, rational4, rational3), rectIsEnabledMessageCompanion);
                                    if (meteringRectangleIsEnabledMessage.getWidth() != 0 && meteringRectangleIsEnabledMessage.getHeight() != 0) {
                                        arrayList4.add(meteringRectangleIsEnabledMessage);
                                    }
                                }
                            }
                            for (MeteringPoint meteringPoint2 : arrayList2) {
                                if (FocusMeteringControl.IsEnabledMessage(meteringPoint2)) {
                                    MeteringRectangle meteringRectangleIsEnabledMessage2 = FocusMeteringControl.IsEnabledMessage(meteringPoint2, FocusMeteringControl.IsEnabledMessageCompanion(meteringPoint2, rational4, rational3), rectIsEnabledMessageCompanion);
                                    if (meteringRectangleIsEnabledMessage2.getWidth() != 0 && meteringRectangleIsEnabledMessage2.getHeight() != 0) {
                                        arrayList5.add(meteringRectangleIsEnabledMessage2);
                                    }
                                }
                            }
                            for (MeteringPoint meteringPoint3 : arrayList3) {
                                if (FocusMeteringControl.IsEnabledMessage(meteringPoint3)) {
                                    MeteringRectangle meteringRectangleIsEnabledMessage3 = FocusMeteringControl.IsEnabledMessage(meteringPoint3, FocusMeteringControl.IsEnabledMessageCompanion(meteringPoint3, rational4, rational3), rectIsEnabledMessageCompanion);
                                    if (meteringRectangleIsEnabledMessage3.getWidth() != 0 && meteringRectangleIsEnabledMessage3.getHeight() != 0) {
                                        arrayList6.add(meteringRectangleIsEnabledMessage3);
                                    }
                                }
                            }
                            if (arrayList4.isEmpty() && arrayList5.isEmpty() && arrayList6.isEmpty()) {
                                completer2.FlutterError(new IllegalArgumentException("None of the specified AF/AE/AWB MeteringPoints are valid."));
                                return;
                            }
                            focusMeteringControl3.ColorUtils("Cancelled by another startFocusAndMetering()");
                            focusMeteringControl3.IsEnabledMessage("Cancelled by another startFocusAndMetering()");
                            ScheduledFuture<?> scheduledFuture = focusMeteringControl3.FlutterError;
                            if (scheduledFuture != null) {
                                scheduledFuture.cancel(true);
                                focusMeteringControl3.FlutterError = null;
                            }
                            focusMeteringControl3.ICustomTabsCallback = completer2;
                            final MeteringRectangle[] meteringRectangleArr = (MeteringRectangle[]) arrayList4.toArray(new MeteringRectangle[0]);
                            final MeteringRectangle[] meteringRectangleArr2 = (MeteringRectangle[]) arrayList5.toArray(new MeteringRectangle[0]);
                            final MeteringRectangle[] meteringRectangleArr3 = (MeteringRectangle[]) arrayList6.toArray(new MeteringRectangle[0]);
                            focusMeteringControl3.IsEnabledMessageCompanion.WakelockPlusApiCompanion.IsEnabledMessageCompanion.remove(focusMeteringControl3.ICustomTabsCallbackDefault);
                            ScheduledFuture<?> scheduledFuture2 = focusMeteringControl3.FlutterError;
                            if (scheduledFuture2 != null) {
                                scheduledFuture2.cancel(true);
                                focusMeteringControl3.FlutterError = null;
                            }
                            focusMeteringControl3.IsEnabledMessage = meteringRectangleArr;
                            focusMeteringControl3.ColorUtilsCompanion = meteringRectangleArr2;
                            focusMeteringControl3.ColorUtils = meteringRectangleArr3;
                            if (focusMeteringControl3.IsEnabledMessage.length > 0) {
                                focusMeteringControl3.ArtificialStackFrames = true;
                                focusMeteringControl3.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
                                focusMeteringControl3.WakelockPlusApiCodec = false;
                                focusMeteringControl3.IsEnabledMessageCompanion.ToggleMessageCompanion();
                                focusMeteringControl3.ColorUtils((CallbackToFutureAdapter.Completer<CameraCaptureResult>) null);
                            } else {
                                focusMeteringControl3.ArtificialStackFrames = false;
                                focusMeteringControl3.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
                                focusMeteringControl3.WakelockPlusApiCodec = false;
                                focusMeteringControl3.IsEnabledMessageCompanion.ToggleMessageCompanion();
                            }
                            focusMeteringControl3.WakelockPlusApi = 0;
                            final boolean z = focusMeteringControl3.IsEnabledMessageCompanion.ColorUtils(1) == 1;
                            Camera2CameraControlImpl.CaptureResultListener captureResultListener = new Camera2CameraControlImpl.CaptureResultListener() { // from class: androidx.camera.camera2.internal.FocusMeteringControl$$ExternalSyntheticLambda6
                                /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
                                @Override // androidx.camera.camera2.internal.Camera2CameraControlImpl.CaptureResultListener
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                                */
                                public final boolean FlutterError(android.hardware.camera2.TotalCaptureResult r10) {
                                    /*
                                        r9 = this;
                                        androidx.camera.camera2.internal.FocusMeteringControl r0 = r1
                                        boolean r1 = r2
                                        android.hardware.camera2.params.MeteringRectangle[] r2 = r3
                                        android.hardware.camera2.params.MeteringRectangle[] r3 = r4
                                        android.hardware.camera2.params.MeteringRectangle[] r4 = r5
                                        android.hardware.camera2.CaptureResult$Key r5 = android.hardware.camera2.CaptureResult.CONTROL_AF_STATE
                                        java.lang.Object r5 = r10.get(r5)
                                        java.lang.Integer r5 = (java.lang.Integer) r5
                                        android.hardware.camera2.params.MeteringRectangle[] r6 = r0.IsEnabledMessage
                                        int r6 = r6.length
                                        r7 = 0
                                        r8 = 1
                                        if (r6 <= 0) goto L3b
                                        if (r1 == 0) goto L37
                                        if (r5 == 0) goto L37
                                        java.lang.Integer r1 = r0.WakelockPlusApi
                                        int r1 = r1.intValue()
                                        r6 = 3
                                        if (r1 != r6) goto L3b
                                        int r1 = r5.intValue()
                                        r6 = 4
                                        if (r1 == r6) goto L37
                                        int r1 = r5.intValue()
                                        r6 = 5
                                        if (r1 != r6) goto L3b
                                        r0.WakelockPlusApiCodec = r7
                                        goto L39
                                    L37:
                                        r0.WakelockPlusApiCodec = r8
                                    L39:
                                        r0.WakelockPlusApiCompanionExternalSyntheticLambda1 = r8
                                    L3b:
                                        boolean r1 = r0.WakelockPlusApiCompanionExternalSyntheticLambda1
                                        if (r1 == 0) goto L93
                                        android.hardware.camera2.CaptureRequest r1 = r10.getRequest()
                                        if (r1 == 0) goto L93
                                        int r1 = r2.length
                                        if (r1 != 0) goto L4a
                                        android.hardware.camera2.params.MeteringRectangle[] r2 = r0.WakelockPlusApiCompanion
                                    L4a:
                                        int r1 = r3.length
                                        if (r1 != 0) goto L4f
                                        android.hardware.camera2.params.MeteringRectangle[] r3 = r0.Messages_gKt
                                    L4f:
                                        int r1 = r4.length
                                        if (r1 != 0) goto L54
                                        android.hardware.camera2.params.MeteringRectangle[] r4 = r0.ToggleMessage
                                    L54:
                                        android.hardware.camera2.CaptureRequest r10 = r10.getRequest()
                                        android.hardware.camera2.CaptureRequest$Key r1 = android.hardware.camera2.CaptureRequest.CONTROL_AF_REGIONS
                                        java.lang.Object r1 = r10.get(r1)
                                        android.hardware.camera2.params.MeteringRectangle[] r1 = (android.hardware.camera2.params.MeteringRectangle[]) r1
                                        boolean r1 = androidx.camera.camera2.internal.FocusMeteringControl.ColorUtils(r1, r2)
                                        if (r1 == 0) goto L93
                                        android.hardware.camera2.CaptureRequest$Key r1 = android.hardware.camera2.CaptureRequest.CONTROL_AE_REGIONS
                                        java.lang.Object r1 = r10.get(r1)
                                        android.hardware.camera2.params.MeteringRectangle[] r1 = (android.hardware.camera2.params.MeteringRectangle[]) r1
                                        boolean r1 = androidx.camera.camera2.internal.FocusMeteringControl.ColorUtils(r1, r3)
                                        if (r1 == 0) goto L93
                                        android.hardware.camera2.CaptureRequest$Key r1 = android.hardware.camera2.CaptureRequest.CONTROL_AWB_REGIONS
                                        java.lang.Object r10 = r10.get(r1)
                                        android.hardware.camera2.params.MeteringRectangle[] r10 = (android.hardware.camera2.params.MeteringRectangle[]) r10
                                        boolean r10 = androidx.camera.camera2.internal.FocusMeteringControl.ColorUtils(r10, r4)
                                        if (r10 == 0) goto L93
                                        boolean r10 = r0.WakelockPlusApiCodec
                                        androidx.concurrent.futures.CallbackToFutureAdapter$Completer<androidx.camera.core.FocusMeteringResult> r1 = r0.ICustomTabsCallback
                                        if (r1 == 0) goto L92
                                        androidx.camera.core.FocusMeteringResult r10 = androidx.camera.core.FocusMeteringResult.FlutterError(r10)
                                        r1.FlutterError(r10)
                                        r10 = 0
                                        r0.ICustomTabsCallback = r10
                                    L92:
                                        return r8
                                    L93:
                                        java.lang.Integer r10 = r0.WakelockPlusApi
                                        boolean r10 = r10.equals(r5)
                                        if (r10 != 0) goto L9f
                                        if (r5 == 0) goto L9f
                                        r0.WakelockPlusApi = r5
                                    L9f:
                                        return r7
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.FocusMeteringControl$$ExternalSyntheticLambda6.FlutterError(android.hardware.camera2.TotalCaptureResult):boolean");
                                }
                            };
                            focusMeteringControl3.ICustomTabsCallbackDefault = captureResultListener;
                            focusMeteringControl3.IsEnabledMessageCompanion.WakelockPlusApiCompanion.IsEnabledMessageCompanion.add(captureResultListener);
                            if (focusMeteringAction3.ColorUtilsCompanion > 0) {
                                final long j = focusMeteringControl3.WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
                                focusMeteringControl3.WakelockPlusApiCompanionExternalSyntheticLambda0 = j;
                                focusMeteringControl3.FlutterError = focusMeteringControl3._BOUNDARY.schedule(new Runnable() { // from class: androidx.camera.camera2.internal.FocusMeteringControl$$ExternalSyntheticLambda7
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        final FocusMeteringControl focusMeteringControl4 = focusMeteringControl3;
                                        final long j2 = j;
                                        focusMeteringControl4.ToggleMessageCompanion.execute(new Runnable() { // from class: androidx.camera.camera2.internal.FocusMeteringControl$$ExternalSyntheticLambda4
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                FocusMeteringControl focusMeteringControl5 = focusMeteringControl4;
                                                if (j2 == focusMeteringControl5.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                                                    focusMeteringControl5.ColorUtilsCompanion(null);
                                                }
                                            }
                                        });
                                    }
                                }, focusMeteringAction3.ColorUtilsCompanion, TimeUnit.MILLISECONDS);
                            }
                        }
                    });
                    return "startFocusAndMetering";
                }
            }));
        }
        return Futures.ColorUtils(new CameraControl.OperationCanceledException("Camera is not active."));
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public final void IsEnabledMessage(final List<CaptureConfig> list) {
        if (WakelockPlusApiCompanionExternalSyntheticLambda1() <= 0) {
            Logger.IsEnabledMessageCompanion();
        } else {
            this.ColorUtils.execute(new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraControlImpl$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    Camera2CameraControlImpl camera2CameraControlImpl = this.IsEnabledMessageCompanion;
                    camera2CameraControlImpl.FlutterError.FlutterError(list);
                }
            });
        }
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public final ListenableFuture<CameraCaptureResult> WakelockPlusApi() {
        if (WakelockPlusApiCompanionExternalSyntheticLambda1() <= 0) {
            return Futures.ColorUtils(new CameraControl.OperationCanceledException("Camera is not active."));
        }
        return Futures.ColorUtils(CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.camera2.internal.Camera2CameraControlImpl$$ExternalSyntheticLambda10
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(final CallbackToFutureAdapter.Completer completer) {
                final Camera2CameraControlImpl camera2CameraControlImpl = this.IsEnabledMessage;
                camera2CameraControlImpl.ColorUtils.execute(new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraControlImpl$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        Camera2CameraControlImpl camera2CameraControlImpl2 = camera2CameraControlImpl;
                        CallbackToFutureAdapter.Completer completer2 = completer;
                        FocusMeteringControl focusMeteringControl = camera2CameraControlImpl2.Messages_gKt;
                        if (!focusMeteringControl.WakelockPlusApiCompanioncodec2) {
                            if (completer2 != null) {
                                completer2.FlutterError((Throwable) new CameraControl.OperationCanceledException("Camera is not active."));
                                return;
                            }
                            return;
                        }
                        CaptureConfig.Builder builder = new CaptureConfig.Builder();
                        builder.FlutterError = 1;
                        builder.ColorUtils = true;
                        Camera2ImplConfig.Builder builder2 = new Camera2ImplConfig.Builder();
                        builder2.ColorUtils.FlutterError(Camera2ImplConfig.ColorUtilsCompanion(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER), 1);
                        builder.IsEnabledMessageCompanion(new Camera2ImplConfig(OptionsBundle.ColorUtils(builder2.ColorUtils)));
                        builder.IsEnabledMessageCompanion(new CameraCaptureCallback() { // from class: androidx.camera.camera2.internal.FocusMeteringControl.2
                            final /* synthetic */ CallbackToFutureAdapter.Completer ColorUtilsCompanion;

                            AnonymousClass2(CallbackToFutureAdapter.Completer completer22) {
                                completer = completer22;
                            }

                            @Override // androidx.camera.core.impl.CameraCaptureCallback
                            public final void IsEnabledMessageCompanion(CameraCaptureResult cameraCaptureResult) {
                                CallbackToFutureAdapter.Completer completer3 = completer;
                                if (completer3 != null) {
                                    completer3.FlutterError(cameraCaptureResult);
                                }
                            }

                            @Override // androidx.camera.core.impl.CameraCaptureCallback
                            public final void IsEnabledMessageCompanion(CameraCaptureFailure cameraCaptureFailure) {
                                CallbackToFutureAdapter.Completer completer3 = completer;
                                if (completer3 != null) {
                                    completer3.FlutterError((Throwable) new CameraControlInternal.CameraControlException(cameraCaptureFailure));
                                }
                            }

                            @Override // androidx.camera.core.impl.CameraCaptureCallback
                            public final void IsEnabledMessage() {
                                CallbackToFutureAdapter.Completer completer3 = completer;
                                if (completer3 != null) {
                                    completer3.FlutterError((Throwable) new CameraControl.OperationCanceledException("Camera is closed"));
                                }
                            }
                        });
                        Camera2CameraControlImpl camera2CameraControlImpl3 = focusMeteringControl.IsEnabledMessageCompanion;
                        camera2CameraControlImpl3.FlutterError.FlutterError(Collections.singletonList(builder.FlutterError()));
                    }
                });
                return "triggerAePrecapture";
            }
        }));
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public final ListenableFuture<CameraCaptureResult> ToggleMessage() {
        if (WakelockPlusApiCompanionExternalSyntheticLambda1() <= 0) {
            return Futures.ColorUtils(new CameraControl.OperationCanceledException("Camera is not active."));
        }
        return Futures.ColorUtils(CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.camera2.internal.Camera2CameraControlImpl$$ExternalSyntheticLambda11
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(final CallbackToFutureAdapter.Completer completer) {
                final Camera2CameraControlImpl camera2CameraControlImpl = this.IsEnabledMessage;
                camera2CameraControlImpl.ColorUtils.execute(new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraControlImpl$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        Camera2CameraControlImpl camera2CameraControlImpl2 = camera2CameraControlImpl;
                        camera2CameraControlImpl2.Messages_gKt.ColorUtils(completer);
                    }
                });
                return "triggerAf";
            }
        }));
    }
}
