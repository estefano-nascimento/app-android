package androidx.camera.camera2.internal;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.impl.CameraEventCallback;
import androidx.camera.camera2.impl.CameraEventCallbacks;
import androidx.camera.camera2.internal.Camera2CameraImpl;
import androidx.camera.camera2.internal.CaptureSession;
import androidx.camera.camera2.internal.SynchronizedCaptureSessionOpener;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.CameraManagerCompat;
import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.Logger;
import androidx.camera.core.Preview;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.CameraInfoInternal;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.CameraStateRegistry;
import androidx.camera.core.impl.CaptureConfig;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.ImmediateSurface;
import androidx.camera.core.impl.LiveDataObservable;
import androidx.camera.core.impl.Observable;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseAttachState;
import androidx.camera.core.impl.UseCaseAttachState$$ExternalSyntheticLambda0;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Preconditions;
import com.google.android.recaptcha.RecaptchaDefinitions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
final class Camera2CameraImpl implements CameraInternal {
    final StateCallback ArtificialStackFrames;
    final Camera2CameraInfoImpl ColorUtils;
    final Camera2CameraControlImpl ColorUtilsCompanion;
    private final CameraManagerCompat CoroutineDebuggingKt;
    SessionConfig FlutterError;
    private final CaptureSessionRepository ICustomTabsCallback;
    private final CameraStateRegistry ICustomTabsCallbackDefault;
    private MeteringRepeatingSession ICustomTabsCallbackStub;
    private final LiveDataObservable<CameraInternal.State> ICustomTabsCallback_Parcel;
    private final Set<String> ICustomTabsServiceDefault;
    int IsEnabledMessage;
    CameraDevice IsEnabledMessageCompanion;
    final Executor Messages_gKt;
    final Map<CaptureSession, ListenableFuture<Void>> ToggleMessage;
    final AtomicInteger ToggleMessageCompanion;
    final Set<CaptureSession> WakelockPlusApi;
    CallbackToFutureAdapter.Completer<Void> WakelockPlusApiCodec;
    CaptureSession WakelockPlusApiCompanion;
    final UseCaseAttachState WakelockPlusApiCompanionExternalSyntheticLambda0;
    volatile InternalState WakelockPlusApiCompanionExternalSyntheticLambda1 = InternalState.INITIALIZED;
    ListenableFuture<Void> WakelockPlusApiCompanioncodec2;
    private final SynchronizedCaptureSessionOpener.Builder _BOUNDARY;
    private final CameraAvailability _CREATION;

    enum InternalState {
        INITIALIZED,
        PENDING_OPEN,
        OPENING,
        OPENED,
        CLOSING,
        REOPENING,
        RELEASING,
        RELEASED
    }

    Camera2CameraImpl(CameraManagerCompat cameraManagerCompat, String str, Camera2CameraInfoImpl camera2CameraInfoImpl, CameraStateRegistry cameraStateRegistry, Executor executor, Handler handler) throws CameraUnavailableException {
        LiveDataObservable<CameraInternal.State> liveDataObservable = new LiveDataObservable<>();
        this.ICustomTabsCallback_Parcel = liveDataObservable;
        this.IsEnabledMessage = 0;
        this.FlutterError = SessionConfig.FlutterError();
        this.ToggleMessageCompanion = new AtomicInteger(0);
        this.ToggleMessage = new LinkedHashMap();
        this.WakelockPlusApi = new HashSet();
        this.ICustomTabsServiceDefault = new HashSet();
        this.CoroutineDebuggingKt = cameraManagerCompat;
        this.ICustomTabsCallbackDefault = cameraStateRegistry;
        ScheduledExecutorService scheduledExecutorServiceIsEnabledMessageCompanion = CameraXExecutors.IsEnabledMessageCompanion(handler);
        Executor executorIsEnabledMessageCompanion = CameraXExecutors.IsEnabledMessageCompanion(executor);
        this.Messages_gKt = executorIsEnabledMessageCompanion;
        this.ArtificialStackFrames = new StateCallback(executorIsEnabledMessageCompanion, scheduledExecutorServiceIsEnabledMessageCompanion);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new UseCaseAttachState(str);
        liveDataObservable.IsEnabledMessage.postValue(LiveDataObservable.Result.IsEnabledMessage(CameraInternal.State.CLOSED));
        CaptureSessionRepository captureSessionRepository = new CaptureSessionRepository(executorIsEnabledMessageCompanion);
        this.ICustomTabsCallback = captureSessionRepository;
        this.WakelockPlusApiCompanion = new CaptureSession();
        try {
            Camera2CameraControlImpl camera2CameraControlImpl = new Camera2CameraControlImpl(cameraManagerCompat.FlutterError(str), scheduledExecutorServiceIsEnabledMessageCompanion, executorIsEnabledMessageCompanion, new ControlUpdateListenerInternal(), camera2CameraInfoImpl.FlutterError);
            this.ColorUtilsCompanion = camera2CameraControlImpl;
            this.ColorUtils = camera2CameraInfoImpl;
            camera2CameraInfoImpl.FlutterError(camera2CameraControlImpl);
            Integer num = (Integer) camera2CameraInfoImpl.IsEnabledMessageCompanion.IsEnabledMessageCompanion(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            Preconditions.IsEnabledMessage(num);
            this._BOUNDARY = new SynchronizedCaptureSessionOpener.Builder(executorIsEnabledMessageCompanion, scheduledExecutorServiceIsEnabledMessageCompanion, handler, captureSessionRepository, num.intValue());
            CameraAvailability cameraAvailability = new CameraAvailability(str);
            this._CREATION = cameraAvailability;
            synchronized (cameraStateRegistry.ColorUtilsCompanion) {
                boolean zContainsKey = cameraStateRegistry.IsEnabledMessage.containsKey(this);
                StringBuilder sb = new StringBuilder("Camera is already registered: ");
                sb.append(this);
                Preconditions.IsEnabledMessage(!zContainsKey, sb.toString());
                cameraStateRegistry.IsEnabledMessage.put(this, new CameraStateRegistry.CameraRegistration(executorIsEnabledMessageCompanion, cameraAvailability));
            }
            cameraManagerCompat.ColorUtilsCompanion(executorIsEnabledMessageCompanion, cameraAvailability);
        } catch (CameraAccessExceptionCompat e) {
            throw CameraUnavailableExceptionHelper.FlutterError(e);
        }
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.internal.Camera2CameraImpl$3 */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] ColorUtilsCompanion;

        static {
            int[] iArr = new int[InternalState.values().length];
            ColorUtilsCompanion = iArr;
            try {
                iArr[InternalState.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtilsCompanion[InternalState.CLOSING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ColorUtilsCompanion[InternalState.OPENED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ColorUtilsCompanion[InternalState.OPENING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                ColorUtilsCompanion[InternalState.REOPENING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                ColorUtilsCompanion[InternalState.PENDING_OPEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                ColorUtilsCompanion[InternalState.RELEASING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                ColorUtilsCompanion[InternalState.RELEASED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public final void ColorUtils() {
        int i = AnonymousClass3.ColorUtilsCompanion[this.WakelockPlusApiCompanionExternalSyntheticLambda1.ordinal()];
        if (i == 1) {
            ColorUtils(false);
            return;
        }
        if (i == 2) {
            ColorUtils(InternalState.REOPENING);
            if (ArtificialStackFrames() || this.IsEnabledMessage != 0) {
                return;
            }
            Preconditions.IsEnabledMessage(this.IsEnabledMessageCompanion != null, "Camera Device should be open if session close is not complete");
            ColorUtils(InternalState.OPENED);
            WakelockPlusApiCompanioncodec2();
            return;
        }
        StringBuilder sb = new StringBuilder("open() ignored due to being in state: ");
        sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        sb.toString();
        toString();
        Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
    }

    private void IsEnabledMessage(boolean z) {
        final CaptureSession captureSession = new CaptureSession();
        this.WakelockPlusApi.add(captureSession);
        IsEnabledMessageCompanion(false);
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(640, 480);
        final Surface surface = new Surface(surfaceTexture);
        final Runnable runnable = new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                Camera2CameraImpl.IsEnabledMessageCompanion(surface, surfaceTexture);
            }
        };
        SessionConfig.Builder builder = new SessionConfig.Builder();
        final ImmediateSurface immediateSurface = new ImmediateSurface(surface);
        builder.WakelockPlusApi.add(immediateSurface);
        builder.ColorUtilsCompanion.FlutterError = 1;
        toString();
        Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
        captureSession.IsEnabledMessageCompanion(builder.FlutterError(), (CameraDevice) Preconditions.IsEnabledMessage(this.IsEnabledMessageCompanion), this._BOUNDARY.IsEnabledMessage()).addListener(new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                Camera2CameraImpl camera2CameraImpl = this.ColorUtilsCompanion;
                CaptureSession captureSession2 = captureSession;
                DeferrableSurface deferrableSurface = immediateSurface;
                Runnable runnable2 = runnable;
                camera2CameraImpl.WakelockPlusApi.remove(captureSession2);
                ListenableFuture<Void> listenableFutureIsEnabledMessageCompanion = camera2CameraImpl.IsEnabledMessageCompanion(captureSession2, false);
                deferrableSurface.ColorUtils();
                Futures.FlutterError(Arrays.asList(listenableFutureIsEnabledMessageCompanion, Futures.ColorUtils(deferrableSurface.WakelockPlusApiCompanioncodec2))).addListener(runnable2, CameraXExecutors.FlutterError());
            }
        }, this.Messages_gKt);
    }

    static /* synthetic */ void IsEnabledMessageCompanion(Surface surface, SurfaceTexture surfaceTexture) {
        surface.release();
        surfaceTexture.release();
    }

    final boolean ArtificialStackFrames() {
        return this.ToggleMessage.isEmpty() && this.WakelockPlusApi.isEmpty();
    }

    final void FlutterError() {
        Preconditions.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1 == InternalState.RELEASING || this.WakelockPlusApiCompanionExternalSyntheticLambda1 == InternalState.CLOSING);
        Preconditions.ColorUtilsCompanion(this.ToggleMessage.isEmpty());
        this.IsEnabledMessageCompanion = null;
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 == InternalState.CLOSING) {
            ColorUtils(InternalState.INITIALIZED);
            return;
        }
        this.CoroutineDebuggingKt.FlutterError(this._CREATION);
        ColorUtils(InternalState.RELEASED);
        CallbackToFutureAdapter.Completer<Void> completer = this.WakelockPlusApiCodec;
        if (completer != null) {
            completer.FlutterError((Void) null);
            this.WakelockPlusApiCodec = null;
        }
    }

    final void IsEnabledMessageCompanion() {
        boolean z = this.WakelockPlusApiCompanionExternalSyntheticLambda1 == InternalState.CLOSING || this.WakelockPlusApiCompanionExternalSyntheticLambda1 == InternalState.RELEASING || (this.WakelockPlusApiCompanionExternalSyntheticLambda1 == InternalState.REOPENING && this.IsEnabledMessage != 0);
        StringBuilder sb = new StringBuilder("closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: ");
        sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        sb.append(" (error: ");
        sb.append(ColorUtils(this.IsEnabledMessage));
        sb.append(")");
        Preconditions.IsEnabledMessage(z, sb.toString());
        if (Build.VERSION.SDK_INT > 23 && Build.VERSION.SDK_INT < 29 && _CREATION() && this.IsEnabledMessage == 0) {
            IsEnabledMessage(false);
        } else {
            IsEnabledMessageCompanion(false);
        }
        this.WakelockPlusApiCompanion.IsEnabledMessageCompanion();
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final ListenableFuture<Void> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticLambda8
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(final CallbackToFutureAdapter.Completer completer) {
                final Camera2CameraImpl camera2CameraImpl = this.ColorUtilsCompanion;
                camera2CameraImpl.Messages_gKt.execute(new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticLambda11
                    @Override // java.lang.Runnable
                    public final void run() {
                        final Camera2CameraImpl camera2CameraImpl2 = camera2CameraImpl;
                        CallbackToFutureAdapter.Completer completer2 = completer;
                        if (camera2CameraImpl2.WakelockPlusApiCompanioncodec2 == null) {
                            if (camera2CameraImpl2.WakelockPlusApiCompanionExternalSyntheticLambda1 != Camera2CameraImpl.InternalState.RELEASED) {
                                camera2CameraImpl2.WakelockPlusApiCompanioncodec2 = CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticLambda7
                                    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
                                    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer3) {
                                        Camera2CameraImpl camera2CameraImpl3 = camera2CameraImpl2;
                                        Preconditions.IsEnabledMessage(camera2CameraImpl3.WakelockPlusApiCodec == null, "Camera can only be released once, so release completer should be null on creation.");
                                        camera2CameraImpl3.WakelockPlusApiCodec = completer3;
                                        StringBuilder sb = new StringBuilder("Release[camera=");
                                        sb.append(camera2CameraImpl3);
                                        sb.append("]");
                                        return sb.toString();
                                    }
                                });
                            } else {
                                camera2CameraImpl2.WakelockPlusApiCompanioncodec2 = Futures.ColorUtilsCompanion((Object) null);
                            }
                        }
                        ListenableFuture<Void> listenableFuture = camera2CameraImpl2.WakelockPlusApiCompanioncodec2;
                        switch (Camera2CameraImpl.AnonymousClass3.ColorUtilsCompanion[camera2CameraImpl2.WakelockPlusApiCompanionExternalSyntheticLambda1.ordinal()]) {
                            case 1:
                            case 6:
                                Preconditions.ColorUtilsCompanion(camera2CameraImpl2.IsEnabledMessageCompanion == null);
                                camera2CameraImpl2.ColorUtils(Camera2CameraImpl.InternalState.RELEASING);
                                Preconditions.ColorUtilsCompanion(camera2CameraImpl2.ArtificialStackFrames());
                                camera2CameraImpl2.FlutterError();
                                break;
                            case 2:
                            case 4:
                            case 5:
                            case 7:
                                boolean zColorUtils = camera2CameraImpl2.ArtificialStackFrames.ColorUtils();
                                camera2CameraImpl2.ColorUtils(Camera2CameraImpl.InternalState.RELEASING);
                                if (zColorUtils) {
                                    Preconditions.ColorUtilsCompanion(camera2CameraImpl2.ArtificialStackFrames());
                                    camera2CameraImpl2.FlutterError();
                                }
                                break;
                            case 3:
                                camera2CameraImpl2.ColorUtils(Camera2CameraImpl.InternalState.RELEASING);
                                camera2CameraImpl2.IsEnabledMessageCompanion();
                                break;
                            default:
                                StringBuilder sb = new StringBuilder("release() ignored due to being in state: ");
                                sb.append(camera2CameraImpl2.WakelockPlusApiCompanionExternalSyntheticLambda1);
                                sb.toString();
                                camera2CameraImpl2.toString();
                                Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
                                break;
                        }
                        Futures.FlutterError(listenableFuture, completer2);
                    }
                });
                StringBuilder sb = new StringBuilder("Release[request=");
                sb.append(camera2CameraImpl.ToggleMessageCompanion.getAndIncrement());
                sb.append("]");
                return sb.toString();
            }
        });
    }

    final ListenableFuture<Void> IsEnabledMessageCompanion(CaptureSession captureSession, boolean z) {
        synchronized (captureSession.Messages_gKt) {
            int i = CaptureSession.AnonymousClass3.FlutterError[captureSession.ToggleMessage.ordinal()];
            if (i == 1) {
                StringBuilder sb = new StringBuilder("close() should not be possible in state: ");
                sb.append(captureSession.ToggleMessage);
                throw new IllegalStateException(sb.toString());
            }
            if (i == 2) {
                captureSession.ToggleMessage = CaptureSession.State.RELEASED;
            } else if (i == 3) {
                SynchronizedCaptureSessionOpener synchronizedCaptureSessionOpener = captureSession.WakelockPlusApiCompanionExternalSyntheticLambda1;
                StringBuilder sb2 = new StringBuilder("The Opener shouldn't null in state:");
                sb2.append(captureSession.ToggleMessage);
                Preconditions.IsEnabledMessageCompanion(synchronizedCaptureSessionOpener, sb2.toString());
                captureSession.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1();
                captureSession.ToggleMessage = CaptureSession.State.RELEASED;
            } else if (i == 4) {
                SynchronizedCaptureSessionOpener synchronizedCaptureSessionOpener2 = captureSession.WakelockPlusApiCompanionExternalSyntheticLambda1;
                StringBuilder sb3 = new StringBuilder("The Opener shouldn't null in state:");
                sb3.append(captureSession.ToggleMessage);
                Preconditions.IsEnabledMessageCompanion(synchronizedCaptureSessionOpener2, sb3.toString());
                captureSession.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1();
                captureSession.ToggleMessage = CaptureSession.State.CLOSED;
                captureSession.ToggleMessageCompanion = null;
            } else if (i == 5) {
                if (captureSession.ToggleMessageCompanion != null) {
                    CameraEventCallbacks.ComboCameraEventCallback comboCameraEventCallback = new CameraEventCallbacks.ComboCameraEventCallback(Collections.unmodifiableList(new ArrayList(captureSession.ColorUtilsCompanion.IsEnabledMessage)));
                    ArrayList arrayList = new ArrayList();
                    for (CameraEventCallback cameraEventCallback : comboCameraEventCallback.IsEnabledMessage) {
                    }
                    if (!arrayList.isEmpty()) {
                        try {
                            captureSession.ColorUtilsCompanion(captureSession.IsEnabledMessage(arrayList));
                        } catch (IllegalStateException unused) {
                            Logger.IsEnabledMessage("CaptureSession");
                        }
                    }
                }
                SynchronizedCaptureSessionOpener synchronizedCaptureSessionOpener22 = captureSession.WakelockPlusApiCompanionExternalSyntheticLambda1;
                StringBuilder sb32 = new StringBuilder("The Opener shouldn't null in state:");
                sb32.append(captureSession.ToggleMessage);
                Preconditions.IsEnabledMessageCompanion(synchronizedCaptureSessionOpener22, sb32.toString());
                captureSession.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1();
                captureSession.ToggleMessage = CaptureSession.State.CLOSED;
                captureSession.ToggleMessageCompanion = null;
            }
        }
        ListenableFuture<Void> listenableFutureIsEnabledMessageCompanion = captureSession.IsEnabledMessageCompanion(z);
        StringBuilder sb4 = new StringBuilder("Releasing session in state ");
        sb4.append(this.WakelockPlusApiCompanionExternalSyntheticLambda1.name());
        sb4.toString();
        toString();
        Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
        this.ToggleMessage.put(captureSession, listenableFutureIsEnabledMessageCompanion);
        Futures.ColorUtils(listenableFutureIsEnabledMessageCompanion, new FutureCallback<Void>() { // from class: androidx.camera.camera2.internal.Camera2CameraImpl.1
            final /* synthetic */ CaptureSession ColorUtilsCompanion;

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public final void FlutterError(Throwable th) {
            }

            AnonymousClass1(CaptureSession captureSession2) {
                captureSession = captureSession2;
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public final /* synthetic */ void IsEnabledMessageCompanion(Void r2) {
                Camera2CameraImpl.this.ToggleMessage.remove(captureSession);
                int i2 = AnonymousClass3.ColorUtilsCompanion[Camera2CameraImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda1.ordinal()];
                if (i2 != 2) {
                    if (i2 != 5) {
                        if (i2 != 7) {
                            return;
                        }
                    } else if (Camera2CameraImpl.this.IsEnabledMessage == 0) {
                        return;
                    }
                }
                if (!Camera2CameraImpl.this.ArtificialStackFrames() || Camera2CameraImpl.this.IsEnabledMessageCompanion == null) {
                    return;
                }
                Camera2CameraImpl.this.IsEnabledMessageCompanion.close();
                Camera2CameraImpl.this.IsEnabledMessageCompanion = null;
            }
        }, CameraXExecutors.FlutterError());
        return listenableFutureIsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.internal.Camera2CameraImpl$1 */
    class AnonymousClass1 implements FutureCallback<Void> {
        final /* synthetic */ CaptureSession ColorUtilsCompanion;

        @Override // androidx.camera.core.impl.utils.futures.FutureCallback
        public final void FlutterError(Throwable th) {
        }

        AnonymousClass1(CaptureSession captureSession2) {
            captureSession = captureSession2;
        }

        @Override // androidx.camera.core.impl.utils.futures.FutureCallback
        public final /* synthetic */ void IsEnabledMessageCompanion(Void r2) {
            Camera2CameraImpl.this.ToggleMessage.remove(captureSession);
            int i2 = AnonymousClass3.ColorUtilsCompanion[Camera2CameraImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda1.ordinal()];
            if (i2 != 2) {
                if (i2 != 5) {
                    if (i2 != 7) {
                        return;
                    }
                } else if (Camera2CameraImpl.this.IsEnabledMessage == 0) {
                    return;
                }
            }
            if (!Camera2CameraImpl.this.ArtificialStackFrames() || Camera2CameraImpl.this.IsEnabledMessageCompanion == null) {
                return;
            }
            Camera2CameraImpl.this.IsEnabledMessageCompanion.close();
            Camera2CameraImpl.this.IsEnabledMessageCompanion = null;
        }
    }

    @Override // androidx.camera.core.UseCase.StateChangeCallback
    public final void ColorUtils(final UseCase useCase) {
        Preconditions.IsEnabledMessage(useCase);
        this.Messages_gKt.execute(new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                Camera2CameraImpl camera2CameraImpl = this.ColorUtilsCompanion;
                UseCase useCase2 = useCase;
                StringBuilder sb = new StringBuilder("Use case ");
                sb.append(useCase2);
                sb.append(" ACTIVE");
                sb.toString();
                camera2CameraImpl.toString();
                Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
                try {
                    UseCaseAttachState useCaseAttachState = camera2CameraImpl.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(useCase2.ArtificialStackFrames());
                    sb2.append(useCase2.hashCode());
                    useCaseAttachState.ColorUtils(sb2.toString(), useCase2.WakelockPlusApiCompanionExternalSyntheticLambda1).IsEnabledMessage = true;
                    UseCaseAttachState useCaseAttachState2 = camera2CameraImpl.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(useCase2.ArtificialStackFrames());
                    sb3.append(useCase2.hashCode());
                    useCaseAttachState2.IsEnabledMessage(sb3.toString(), useCase2.WakelockPlusApiCompanionExternalSyntheticLambda1);
                    camera2CameraImpl.WakelockPlusApiCompanionExternalSyntheticLambda0();
                } catch (NullPointerException unused) {
                    camera2CameraImpl.toString();
                    Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
                }
            }
        });
    }

    @Override // androidx.camera.core.UseCase.StateChangeCallback
    public final void FlutterError(final UseCase useCase) {
        Preconditions.IsEnabledMessage(useCase);
        this.Messages_gKt.execute(new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Camera2CameraImpl camera2CameraImpl = this.IsEnabledMessageCompanion;
                UseCase useCase2 = useCase;
                StringBuilder sb = new StringBuilder("Use case ");
                sb.append(useCase2);
                sb.append(" INACTIVE");
                sb.toString();
                camera2CameraImpl.toString();
                Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
                UseCaseAttachState useCaseAttachState = camera2CameraImpl.WakelockPlusApiCompanionExternalSyntheticLambda0;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(useCase2.ArtificialStackFrames());
                sb2.append(useCase2.hashCode());
                useCaseAttachState.IsEnabledMessageCompanion(sb2.toString());
                camera2CameraImpl.WakelockPlusApiCompanionExternalSyntheticLambda0();
            }
        });
    }

    @Override // androidx.camera.core.UseCase.StateChangeCallback
    public final void ColorUtilsCompanion(final UseCase useCase) {
        Preconditions.IsEnabledMessage(useCase);
        this.Messages_gKt.execute(new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                Camera2CameraImpl camera2CameraImpl = this.ColorUtils;
                UseCase useCase2 = useCase;
                StringBuilder sb = new StringBuilder("Use case ");
                sb.append(useCase2);
                sb.append(" UPDATED");
                sb.toString();
                camera2CameraImpl.toString();
                Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
                UseCaseAttachState useCaseAttachState = camera2CameraImpl.WakelockPlusApiCompanionExternalSyntheticLambda0;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(useCase2.ArtificialStackFrames());
                sb2.append(useCase2.hashCode());
                useCaseAttachState.IsEnabledMessage(sb2.toString(), useCase2.WakelockPlusApiCompanionExternalSyntheticLambda1);
                camera2CameraImpl.WakelockPlusApiCompanionExternalSyntheticLambda0();
            }
        });
    }

    @Override // androidx.camera.core.UseCase.StateChangeCallback
    public final void IsEnabledMessageCompanion(final UseCase useCase) {
        Preconditions.IsEnabledMessage(useCase);
        this.Messages_gKt.execute(new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                Camera2CameraImpl camera2CameraImpl = this.ColorUtilsCompanion;
                UseCase useCase2 = useCase;
                StringBuilder sb = new StringBuilder("Use case ");
                sb.append(useCase2);
                sb.append(" RESET");
                sb.toString();
                camera2CameraImpl.toString();
                Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
                UseCaseAttachState useCaseAttachState = camera2CameraImpl.WakelockPlusApiCompanionExternalSyntheticLambda0;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(useCase2.ArtificialStackFrames());
                sb2.append(useCase2.hashCode());
                useCaseAttachState.IsEnabledMessage(sb2.toString(), useCase2.WakelockPlusApiCompanionExternalSyntheticLambda1);
                camera2CameraImpl.IsEnabledMessageCompanion(false);
                camera2CameraImpl.WakelockPlusApiCompanionExternalSyntheticLambda0();
                if (camera2CameraImpl.WakelockPlusApiCompanionExternalSyntheticLambda1 == Camera2CameraImpl.InternalState.OPENED) {
                    camera2CameraImpl.WakelockPlusApiCompanioncodec2();
                }
            }
        });
    }

    final /* synthetic */ Object IsEnabledMessageCompanion(final UseCase useCase, final CallbackToFutureAdapter.Completer completer) throws Exception {
        try {
            this.Messages_gKt.execute(new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    Camera2CameraImpl camera2CameraImpl = this.IsEnabledMessageCompanion;
                    CallbackToFutureAdapter.Completer completer2 = completer;
                    UseCase useCase2 = useCase;
                    UseCaseAttachState useCaseAttachState = camera2CameraImpl.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    StringBuilder sb = new StringBuilder();
                    sb.append(useCase2.ArtificialStackFrames());
                    sb.append(useCase2.hashCode());
                    String string = sb.toString();
                    completer2.FlutterError(Boolean.valueOf(!useCaseAttachState.IsEnabledMessage.containsKey(string) ? false : useCaseAttachState.IsEnabledMessage.get(string).ColorUtils));
                }
            });
            return "isUseCaseAttached";
        } catch (RejectedExecutionException unused) {
            completer.FlutterError((Throwable) new RuntimeException("Unable to check if use case is attached. Camera executor shut down."));
            return "isUseCaseAttached";
        }
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final void ColorUtilsCompanion(final Collection<UseCase> collection) {
        if (collection.isEmpty()) {
            return;
        }
        Camera2CameraControlImpl camera2CameraControlImpl = this.ColorUtilsCompanion;
        synchronized (camera2CameraControlImpl.ToggleMessageCompanion) {
            camera2CameraControlImpl.WakelockPlusApiCompanionExternalSyntheticLambda1++;
        }
        for (UseCase useCase : new ArrayList(collection)) {
            Set<String> set = this.ICustomTabsServiceDefault;
            StringBuilder sb = new StringBuilder();
            sb.append(useCase.ArtificialStackFrames());
            sb.append(useCase.hashCode());
            if (!set.contains(sb.toString())) {
                Set<String> set2 = this.ICustomTabsServiceDefault;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(useCase.ArtificialStackFrames());
                sb2.append(useCase.hashCode());
                set2.add(sb2.toString());
                useCase._BOUNDARY();
            }
        }
        try {
            this.Messages_gKt.execute(new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    Camera2CameraImpl camera2CameraImpl = this.IsEnabledMessageCompanion;
                    Collection<UseCase> collection2 = collection;
                    try {
                        boolean zIsEmpty = Collections.unmodifiableCollection(camera2CameraImpl.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils(new UseCaseAttachState$$ExternalSyntheticLambda0())).isEmpty();
                        ArrayList arrayList = new ArrayList();
                        for (UseCase useCase2 : collection2) {
                            UseCaseAttachState useCaseAttachState = camera2CameraImpl.WakelockPlusApiCompanionExternalSyntheticLambda0;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(useCase2.ArtificialStackFrames());
                            sb3.append(useCase2.hashCode());
                            String string = sb3.toString();
                            if (!useCaseAttachState.IsEnabledMessage.containsKey(string) || !useCaseAttachState.IsEnabledMessage.get(string).ColorUtils) {
                                try {
                                    UseCaseAttachState useCaseAttachState2 = camera2CameraImpl.WakelockPlusApiCompanionExternalSyntheticLambda0;
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append(useCase2.ArtificialStackFrames());
                                    sb4.append(useCase2.hashCode());
                                    useCaseAttachState2.ColorUtils(sb4.toString(), useCase2.WakelockPlusApiCompanionExternalSyntheticLambda1).ColorUtils = true;
                                    arrayList.add(useCase2);
                                } catch (NullPointerException unused) {
                                    camera2CameraImpl.toString();
                                    Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
                                }
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            StringBuilder sb5 = new StringBuilder("Use cases [");
                            sb5.append(TextUtils.join(", ", arrayList));
                            sb5.append("] now ATTACHED");
                            sb5.toString();
                            camera2CameraImpl.toString();
                            Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
                            if (zIsEmpty) {
                                camera2CameraImpl.ColorUtilsCompanion.IsEnabledMessage(true);
                                Camera2CameraControlImpl camera2CameraControlImpl2 = camera2CameraImpl.ColorUtilsCompanion;
                                synchronized (camera2CameraControlImpl2.ToggleMessageCompanion) {
                                    camera2CameraControlImpl2.WakelockPlusApiCompanionExternalSyntheticLambda1++;
                                }
                            }
                            camera2CameraImpl.IsEnabledMessage();
                            camera2CameraImpl.WakelockPlusApiCompanionExternalSyntheticLambda0();
                            camera2CameraImpl.IsEnabledMessageCompanion(false);
                            if (camera2CameraImpl.WakelockPlusApiCompanionExternalSyntheticLambda1 == Camera2CameraImpl.InternalState.OPENED) {
                                camera2CameraImpl.WakelockPlusApiCompanioncodec2();
                            } else {
                                camera2CameraImpl.ColorUtils();
                            }
                            Iterator it = arrayList.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                UseCase useCase3 = (UseCase) it.next();
                                if (useCase3 instanceof Preview) {
                                    Size size = useCase3.Messages_gKt;
                                    if (size != null) {
                                        camera2CameraImpl.ColorUtilsCompanion.ToggleMessage = new Rational(size.getWidth(), size.getHeight());
                                    }
                                }
                            }
                        }
                    } finally {
                        camera2CameraImpl.ColorUtilsCompanion.ColorUtils();
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
            toString();
            Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
            this.ColorUtilsCompanion.ColorUtils();
        }
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final void IsEnabledMessageCompanion(final Collection<UseCase> collection) {
        if (collection.isEmpty()) {
            return;
        }
        for (UseCase useCase : new ArrayList(collection)) {
            Set<String> set = this.ICustomTabsServiceDefault;
            StringBuilder sb = new StringBuilder();
            sb.append(useCase.ArtificialStackFrames());
            sb.append(useCase.hashCode());
            if (set.contains(sb.toString())) {
                useCase.WakelockPlusApiCompanion();
                Set<String> set2 = this.ICustomTabsServiceDefault;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(useCase.ArtificialStackFrames());
                sb2.append(useCase.hashCode());
                set2.remove(sb2.toString());
            }
        }
        this.Messages_gKt.execute(new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                Camera2CameraImpl camera2CameraImpl = this.ColorUtils;
                Collection<UseCase> collection2 = collection;
                ArrayList arrayList = new ArrayList();
                for (UseCase useCase2 : collection2) {
                    UseCaseAttachState useCaseAttachState = camera2CameraImpl.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(useCase2.ArtificialStackFrames());
                    sb3.append(useCase2.hashCode());
                    String string = sb3.toString();
                    if (useCaseAttachState.IsEnabledMessage.containsKey(string) && useCaseAttachState.IsEnabledMessage.get(string).ColorUtils) {
                        UseCaseAttachState useCaseAttachState2 = camera2CameraImpl.WakelockPlusApiCompanionExternalSyntheticLambda0;
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(useCase2.ArtificialStackFrames());
                        sb4.append(useCase2.hashCode());
                        useCaseAttachState2.IsEnabledMessage.remove(sb4.toString());
                        arrayList.add(useCase2);
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                StringBuilder sb5 = new StringBuilder("Use cases [");
                sb5.append(TextUtils.join(", ", arrayList));
                sb5.append("] now DETACHED for camera");
                sb5.toString();
                camera2CameraImpl.toString();
                Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((UseCase) it.next()) instanceof Preview) {
                            camera2CameraImpl.ColorUtilsCompanion.ToggleMessage = null;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                camera2CameraImpl.IsEnabledMessage();
                if (Collections.unmodifiableCollection(camera2CameraImpl.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils(new UseCaseAttachState$$ExternalSyntheticLambda0())).isEmpty()) {
                    camera2CameraImpl.ColorUtilsCompanion.ColorUtils();
                    camera2CameraImpl.IsEnabledMessageCompanion(false);
                    camera2CameraImpl.ColorUtilsCompanion.IsEnabledMessage(false);
                    camera2CameraImpl.WakelockPlusApiCompanion = new CaptureSession();
                    camera2CameraImpl.ColorUtilsCompanion();
                    return;
                }
                camera2CameraImpl.WakelockPlusApiCompanionExternalSyntheticLambda0();
                camera2CameraImpl.IsEnabledMessageCompanion(false);
                if (camera2CameraImpl.WakelockPlusApiCompanionExternalSyntheticLambda1 == Camera2CameraImpl.InternalState.OPENED) {
                    camera2CameraImpl.WakelockPlusApiCompanioncodec2();
                }
            }
        });
    }

    final void IsEnabledMessage() {
        SessionConfig sessionConfigIsEnabledMessage = this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage().IsEnabledMessage();
        CaptureConfig captureConfig = sessionConfigIsEnabledMessage.IsEnabledMessage;
        int size = Collections.unmodifiableList(captureConfig.ColorUtilsCompanion).size();
        int size2 = Collections.unmodifiableList(sessionConfigIsEnabledMessage.WakelockPlusApiCompanion).size();
        if (Collections.unmodifiableList(sessionConfigIsEnabledMessage.WakelockPlusApiCompanion).isEmpty()) {
            return;
        }
        if (!Collections.unmodifiableList(captureConfig.ColorUtilsCompanion).isEmpty()) {
            if (size2 == 1 && size == 1) {
                _BOUNDARY();
                return;
            } else if (size >= 2) {
                _BOUNDARY();
                return;
            } else {
                Logger.ColorUtilsCompanion();
                return;
            }
        }
        if (this.ICustomTabsCallbackStub == null) {
            this.ICustomTabsCallbackStub = new MeteringRepeatingSession(this.ColorUtils.IsEnabledMessageCompanion);
        }
        if (this.ICustomTabsCallbackStub != null) {
            UseCaseAttachState useCaseAttachState = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            StringBuilder sb = new StringBuilder();
            sb.append(MeteringRepeatingSession.ColorUtilsCompanion());
            sb.append(this.ICustomTabsCallbackStub.hashCode());
            useCaseAttachState.ColorUtils(sb.toString(), this.ICustomTabsCallbackStub.IsEnabledMessage).ColorUtils = true;
            UseCaseAttachState useCaseAttachState2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(MeteringRepeatingSession.ColorUtilsCompanion());
            sb2.append(this.ICustomTabsCallbackStub.hashCode());
            useCaseAttachState2.ColorUtils(sb2.toString(), this.ICustomTabsCallbackStub.IsEnabledMessage).IsEnabledMessage = true;
        }
    }

    private void _BOUNDARY() {
        if (this.ICustomTabsCallbackStub != null) {
            UseCaseAttachState useCaseAttachState = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            StringBuilder sb = new StringBuilder();
            sb.append(MeteringRepeatingSession.ColorUtilsCompanion());
            sb.append(this.ICustomTabsCallbackStub.hashCode());
            useCaseAttachState.ColorUtilsCompanion(sb.toString());
            UseCaseAttachState useCaseAttachState2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(MeteringRepeatingSession.ColorUtilsCompanion());
            sb2.append(this.ICustomTabsCallbackStub.hashCode());
            useCaseAttachState2.IsEnabledMessageCompanion(sb2.toString());
            MeteringRepeatingSession meteringRepeatingSession = this.ICustomTabsCallbackStub;
            Logger.ColorUtilsCompanion();
            DeferrableSurface deferrableSurface = meteringRepeatingSession.ColorUtils;
            if (deferrableSurface != null) {
                deferrableSurface.ColorUtils();
            }
            meteringRepeatingSession.ColorUtils = null;
            this.ICustomTabsCallbackStub = null;
        }
    }

    final void ColorUtils(boolean z) {
        if (!z) {
            this.ArtificialStackFrames.ColorUtilsCompanion.ColorUtils = -1L;
        }
        this.ArtificialStackFrames.ColorUtils();
        if (this._CREATION.ColorUtils && this.ICustomTabsCallbackDefault.IsEnabledMessage(this)) {
            ColorUtils(InternalState.OPENING);
            toString();
            Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
            try {
                this.CoroutineDebuggingKt.ColorUtils(this.ColorUtils.IsEnabledMessage, this.Messages_gKt, WakelockPlusApiCodec());
                return;
            } catch (CameraAccessExceptionCompat e) {
                StringBuilder sb = new StringBuilder("Unable to open camera due to ");
                sb.append(e.getMessage());
                sb.toString();
                toString();
                Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
                if (e.FlutterError() == 10001) {
                    ColorUtils(InternalState.INITIALIZED);
                    return;
                }
                return;
            } catch (SecurityException e2) {
                StringBuilder sb2 = new StringBuilder("Unable to open camera due to ");
                sb2.append(e2.getMessage());
                sb2.toString();
                toString();
                Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
                ColorUtils(InternalState.REOPENING);
                this.ArtificialStackFrames.IsEnabledMessageCompanion();
                return;
            }
        }
        toString();
        Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
        ColorUtils(InternalState.PENDING_OPEN);
    }

    final void WakelockPlusApiCompanioncodec2() {
        Preconditions.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1 == InternalState.OPENED);
        SessionConfig.ValidatingBuilder validatingBuilderIsEnabledMessage = this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage();
        if (validatingBuilderIsEnabledMessage.WakelockPlusApiCompanion && validatingBuilderIsEnabledMessage.ToggleMessageCompanion) {
            Futures.ColorUtils(this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(validatingBuilderIsEnabledMessage.IsEnabledMessage(), (CameraDevice) Preconditions.IsEnabledMessage(this.IsEnabledMessageCompanion), this._BOUNDARY.IsEnabledMessage()), new FutureCallback<Void>() { // from class: androidx.camera.camera2.internal.Camera2CameraImpl.2
                AnonymousClass2() {
                }

                @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                public final /* bridge */ /* synthetic */ void IsEnabledMessageCompanion(Void r1) {
                }

                @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                public final void FlutterError(Throwable th) {
                    final SessionConfig sessionConfig;
                    if (th instanceof CameraAccessException) {
                        Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
                        StringBuilder sb = new StringBuilder("Unable to configure camera due to ");
                        sb.append(th.getMessage());
                        sb.toString();
                        camera2CameraImpl.toString();
                        Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
                        return;
                    }
                    if (!(th instanceof CancellationException)) {
                        if (!(th instanceof DeferrableSurface.SurfaceClosedException)) {
                            if (!(th instanceof TimeoutException)) {
                                throw new RuntimeException(th);
                            }
                            String str = Camera2CameraImpl.this.ColorUtils.IsEnabledMessage;
                            Logger.FlutterError();
                            return;
                        }
                        Camera2CameraImpl camera2CameraImpl2 = Camera2CameraImpl.this;
                        DeferrableSurface deferrableSurface = ((DeferrableSurface.SurfaceClosedException) th).ColorUtils;
                        Iterator it = Collections.unmodifiableCollection(camera2CameraImpl2.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils(new UseCaseAttachState$$ExternalSyntheticLambda0())).iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                sessionConfig = null;
                                break;
                            } else {
                                sessionConfig = (SessionConfig) it.next();
                                if (Collections.unmodifiableList(sessionConfig.WakelockPlusApiCompanion).contains(deferrableSurface)) {
                                    break;
                                }
                            }
                        }
                        if (sessionConfig != null) {
                            Camera2CameraImpl camera2CameraImpl3 = Camera2CameraImpl.this;
                            ScheduledExecutorService scheduledExecutorServiceColorUtilsCompanion = CameraXExecutors.ColorUtilsCompanion();
                            List<SessionConfig.ErrorListener> list = sessionConfig.FlutterError;
                            if (list.isEmpty()) {
                                return;
                            }
                            final SessionConfig.ErrorListener errorListener = list.get(0);
                            camera2CameraImpl3.toString();
                            Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
                            scheduledExecutorServiceColorUtilsCompanion.execute(new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticLambda10
                                @Override // java.lang.Runnable
                                public final void run() {
                                    errorListener.FlutterError(sessionConfig, SessionConfig.SessionError.SESSION_ERROR_SURFACE_NEEDS_RESET);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    Camera2CameraImpl.this.toString();
                    Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
                }
            }, this.Messages_gKt);
        } else {
            toString();
            Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
        }
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.internal.Camera2CameraImpl$2 */
    class AnonymousClass2 implements FutureCallback<Void> {
        AnonymousClass2() {
        }

        @Override // androidx.camera.core.impl.utils.futures.FutureCallback
        public final /* bridge */ /* synthetic */ void IsEnabledMessageCompanion(Void r1) {
        }

        @Override // androidx.camera.core.impl.utils.futures.FutureCallback
        public final void FlutterError(Throwable th) {
            final SessionConfig sessionConfig;
            if (th instanceof CameraAccessException) {
                Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
                StringBuilder sb = new StringBuilder("Unable to configure camera due to ");
                sb.append(th.getMessage());
                sb.toString();
                camera2CameraImpl.toString();
                Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
                return;
            }
            if (!(th instanceof CancellationException)) {
                if (!(th instanceof DeferrableSurface.SurfaceClosedException)) {
                    if (!(th instanceof TimeoutException)) {
                        throw new RuntimeException(th);
                    }
                    String str = Camera2CameraImpl.this.ColorUtils.IsEnabledMessage;
                    Logger.FlutterError();
                    return;
                }
                Camera2CameraImpl camera2CameraImpl2 = Camera2CameraImpl.this;
                DeferrableSurface deferrableSurface = ((DeferrableSurface.SurfaceClosedException) th).ColorUtils;
                Iterator it = Collections.unmodifiableCollection(camera2CameraImpl2.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils(new UseCaseAttachState$$ExternalSyntheticLambda0())).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        sessionConfig = null;
                        break;
                    } else {
                        sessionConfig = (SessionConfig) it.next();
                        if (Collections.unmodifiableList(sessionConfig.WakelockPlusApiCompanion).contains(deferrableSurface)) {
                            break;
                        }
                    }
                }
                if (sessionConfig != null) {
                    Camera2CameraImpl camera2CameraImpl3 = Camera2CameraImpl.this;
                    ScheduledExecutorService scheduledExecutorServiceColorUtilsCompanion = CameraXExecutors.ColorUtilsCompanion();
                    List<SessionConfig.ErrorListener> list = sessionConfig.FlutterError;
                    if (list.isEmpty()) {
                        return;
                    }
                    final SessionConfig.ErrorListener errorListener = list.get(0);
                    camera2CameraImpl3.toString();
                    Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
                    scheduledExecutorServiceColorUtilsCompanion.execute(new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticLambda10
                        @Override // java.lang.Runnable
                        public final void run() {
                            errorListener.FlutterError(sessionConfig, SessionConfig.SessionError.SESSION_ERROR_SURFACE_NEEDS_RESET);
                        }
                    });
                    return;
                }
                return;
            }
            Camera2CameraImpl.this.toString();
            Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
        }
    }

    final void IsEnabledMessageCompanion(boolean z) {
        Preconditions.ColorUtilsCompanion(this.WakelockPlusApiCompanion != null);
        toString();
        Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
        CaptureSession captureSession = this.WakelockPlusApiCompanion;
        SessionConfig sessionConfigColorUtilsCompanion = captureSession.ColorUtilsCompanion();
        List<CaptureConfig> listColorUtils = captureSession.ColorUtils();
        CaptureSession captureSession2 = new CaptureSession();
        this.WakelockPlusApiCompanion = captureSession2;
        captureSession2.ColorUtils(sessionConfigColorUtilsCompanion);
        this.WakelockPlusApiCompanion.ColorUtilsCompanion(listColorUtils);
        IsEnabledMessageCompanion(captureSession, z);
    }

    private CameraDevice.StateCallback WakelockPlusApiCodec() {
        ArrayList arrayList = new ArrayList(this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage().IsEnabledMessage().ColorUtilsCompanion);
        arrayList.add(this.ICustomTabsCallback.IsEnabledMessageCompanion);
        arrayList.add(this.ArtificialStackFrames);
        return CameraDeviceStateCallbacks.IsEnabledMessage(arrayList);
    }

    public final String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.ColorUtils.IsEnabledMessage);
    }

    final void ColorUtils(InternalState internalState) {
        CameraInternal.State state;
        StringBuilder sb = new StringBuilder("Transitioning camera internal state: ");
        sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        sb.append(" --> ");
        sb.append(internalState);
        sb.toString();
        toString();
        Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = internalState;
        switch (AnonymousClass3.ColorUtilsCompanion[internalState.ordinal()]) {
            case 1:
                state = CameraInternal.State.CLOSED;
                break;
            case 2:
                state = CameraInternal.State.CLOSING;
                break;
            case 3:
                state = CameraInternal.State.OPEN;
                break;
            case 4:
            case 5:
                state = CameraInternal.State.OPENING;
                break;
            case 6:
                state = CameraInternal.State.PENDING_OPEN;
                break;
            case 7:
                state = CameraInternal.State.RELEASING;
                break;
            case 8:
                state = CameraInternal.State.RELEASED;
                break;
            default:
                StringBuilder sb2 = new StringBuilder("Unknown state: ");
                sb2.append(internalState);
                throw new IllegalStateException(sb2.toString());
        }
        this.ICustomTabsCallbackDefault.ColorUtilsCompanion(this, state);
        this.ICustomTabsCallback_Parcel.IsEnabledMessage.postValue(LiveDataObservable.Result.IsEnabledMessage(state));
    }

    final class StateCallback extends CameraDevice.StateCallback {
        final CameraReopenMonitor ColorUtilsCompanion = new CameraReopenMonitor();
        private ScheduledReopen FlutterError;
        private final Executor IsEnabledMessage;
        ScheduledFuture<?> IsEnabledMessageCompanion;
        private final ScheduledExecutorService ToggleMessageCompanion;

        StateCallback(Executor executor, ScheduledExecutorService scheduledExecutorService) {
            this.IsEnabledMessage = executor;
            this.ToggleMessageCompanion = scheduledExecutorService;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onError(CameraDevice cameraDevice, int i) {
            Camera2CameraImpl.this.IsEnabledMessageCompanion = cameraDevice;
            Camera2CameraImpl.this.IsEnabledMessage = i;
            int i2 = AnonymousClass3.ColorUtilsCompanion[Camera2CameraImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda1.ordinal()];
            if (i2 != 2) {
                if (i2 == 3 || i2 == 4 || i2 == 5) {
                    cameraDevice.getId();
                    Camera2CameraImpl.ColorUtils(i);
                    Camera2CameraImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda1.name();
                    Logger.ColorUtilsCompanion();
                    boolean z = Camera2CameraImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda1 == InternalState.OPENING || Camera2CameraImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda1 == InternalState.OPENED || Camera2CameraImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda1 == InternalState.REOPENING;
                    StringBuilder sb = new StringBuilder("Attempt to handle open error from non open state: ");
                    sb.append(Camera2CameraImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                    Preconditions.IsEnabledMessage(z, sb.toString());
                    if (i == 1 || i == 2 || i == 4) {
                        cameraDevice.getId();
                        Camera2CameraImpl.ColorUtils(i);
                        Logger.ColorUtilsCompanion();
                        Preconditions.IsEnabledMessage(Camera2CameraImpl.this.IsEnabledMessage != 0, "Can only reopen camera device after error if the camera device is actually in an error state.");
                        Camera2CameraImpl.this.ColorUtils(InternalState.REOPENING);
                        Camera2CameraImpl.this.IsEnabledMessageCompanion();
                        return;
                    }
                    cameraDevice.getId();
                    Camera2CameraImpl.ColorUtils(i);
                    Logger.FlutterError();
                    Camera2CameraImpl.this.ColorUtils(InternalState.CLOSING);
                    Camera2CameraImpl.this.IsEnabledMessageCompanion();
                    return;
                }
                if (i2 != 7) {
                    StringBuilder sb2 = new StringBuilder("onError() should not be possible from state: ");
                    sb2.append(Camera2CameraImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                    throw new IllegalStateException(sb2.toString());
                }
            }
            cameraDevice.getId();
            Camera2CameraImpl.ColorUtils(i);
            Camera2CameraImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda1.name();
            Logger.FlutterError();
            Camera2CameraImpl.this.IsEnabledMessageCompanion();
        }

        final void IsEnabledMessageCompanion() {
            Preconditions.ColorUtilsCompanion(this.FlutterError == null);
            Preconditions.ColorUtilsCompanion(this.IsEnabledMessageCompanion == null);
            if (this.ColorUtilsCompanion.ColorUtils()) {
                this.FlutterError = new ScheduledReopen(this.IsEnabledMessage);
                Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
                StringBuilder sb = new StringBuilder("Attempting camera re-open in 700ms: ");
                sb.append(this.FlutterError);
                sb.toString();
                camera2CameraImpl.toString();
                Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
                this.IsEnabledMessageCompanion = this.ToggleMessageCompanion.schedule(this.FlutterError, 700L, TimeUnit.MILLISECONDS);
                return;
            }
            Logger.FlutterError();
            Camera2CameraImpl.this.ColorUtils(InternalState.INITIALIZED);
        }

        final boolean ColorUtils() {
            if (this.IsEnabledMessageCompanion == null) {
                return false;
            }
            Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
            StringBuilder sb = new StringBuilder("Cancelling scheduled re-open: ");
            sb.append(this.FlutterError);
            sb.toString();
            camera2CameraImpl.toString();
            Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
            this.FlutterError.IsEnabledMessage = true;
            this.FlutterError = null;
            this.IsEnabledMessageCompanion.cancel(false);
            this.IsEnabledMessageCompanion = null;
            return true;
        }

        class ScheduledReopen implements Runnable {
            private Executor ColorUtilsCompanion;
            boolean IsEnabledMessage = false;

            ScheduledReopen(Executor executor) {
                this.ColorUtilsCompanion = executor;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.ColorUtilsCompanion.execute(new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraImpl$StateCallback$ScheduledReopen$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        Camera2CameraImpl.StateCallback.ScheduledReopen scheduledReopen = this.ColorUtils;
                        if (scheduledReopen.IsEnabledMessage) {
                            return;
                        }
                        Preconditions.ColorUtilsCompanion(Camera2CameraImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda1 == Camera2CameraImpl.InternalState.REOPENING);
                        Camera2CameraImpl.this.ColorUtils(true);
                    }
                });
            }
        }

        class CameraReopenMonitor {
            long ColorUtils = -1;

            CameraReopenMonitor() {
            }

            final boolean ColorUtils() {
                long jUptimeMillis = SystemClock.uptimeMillis();
                long j = this.ColorUtils;
                if (j == -1) {
                    this.ColorUtils = jUptimeMillis;
                    return true;
                }
                if (jUptimeMillis - j < RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT) {
                    return true;
                }
                this.ColorUtils = -1L;
                return false;
            }
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onClosed(CameraDevice cameraDevice) {
            Camera2CameraImpl.this.toString();
            Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
            boolean z = Camera2CameraImpl.this.IsEnabledMessageCompanion == null;
            StringBuilder sb = new StringBuilder("Unexpected onClose callback on camera device: ");
            sb.append(cameraDevice);
            Preconditions.IsEnabledMessage(z, sb.toString());
            int i = AnonymousClass3.ColorUtilsCompanion[Camera2CameraImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda1.ordinal()];
            if (i != 2) {
                if (i == 5) {
                    if (Camera2CameraImpl.this.IsEnabledMessage != 0) {
                        Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
                        StringBuilder sb2 = new StringBuilder("Camera closed due to error: ");
                        sb2.append(Camera2CameraImpl.ColorUtils(Camera2CameraImpl.this.IsEnabledMessage));
                        sb2.toString();
                        camera2CameraImpl.toString();
                        Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
                        IsEnabledMessageCompanion();
                        return;
                    }
                    Camera2CameraImpl.this.ColorUtils(false);
                    return;
                }
                if (i != 7) {
                    StringBuilder sb3 = new StringBuilder("Camera closed while in state: ");
                    sb3.append(Camera2CameraImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                    throw new IllegalStateException(sb3.toString());
                }
            }
            Preconditions.ColorUtilsCompanion(Camera2CameraImpl.this.ArtificialStackFrames());
            Camera2CameraImpl.this.FlutterError();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onDisconnected(CameraDevice cameraDevice) {
            Camera2CameraImpl.this.toString();
            Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
            onError(cameraDevice, 1);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onOpened(CameraDevice cameraDevice) {
            Camera2CameraImpl.this.toString();
            Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
            Camera2CameraImpl.this.IsEnabledMessageCompanion = cameraDevice;
            Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
            try {
                Camera2CameraControlImpl camera2CameraControlImpl = camera2CameraImpl.ColorUtilsCompanion;
                CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(1);
                FocusMeteringControl focusMeteringControl = camera2CameraImpl.ColorUtilsCompanion.Messages_gKt;
                focusMeteringControl.WakelockPlusApiCompanion = (MeteringRectangle[]) builderCreateCaptureRequest.get(CaptureRequest.CONTROL_AF_REGIONS);
                focusMeteringControl.Messages_gKt = (MeteringRectangle[]) builderCreateCaptureRequest.get(CaptureRequest.CONTROL_AE_REGIONS);
                focusMeteringControl.ToggleMessage = (MeteringRectangle[]) builderCreateCaptureRequest.get(CaptureRequest.CONTROL_AWB_REGIONS);
            } catch (CameraAccessException unused) {
                Logger.IsEnabledMessage("Camera2CameraImpl");
            }
            Camera2CameraImpl.this.IsEnabledMessage = 0;
            int i = AnonymousClass3.ColorUtilsCompanion[Camera2CameraImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda1.ordinal()];
            if (i == 2 || i == 7) {
                Preconditions.ColorUtilsCompanion(Camera2CameraImpl.this.ArtificialStackFrames());
                Camera2CameraImpl.this.IsEnabledMessageCompanion.close();
                Camera2CameraImpl.this.IsEnabledMessageCompanion = null;
            } else if (i == 4 || i == 5) {
                Camera2CameraImpl.this.ColorUtils(InternalState.OPENED);
                Camera2CameraImpl.this.WakelockPlusApiCompanioncodec2();
            } else {
                StringBuilder sb = new StringBuilder("onOpened() should not be possible from state: ");
                sb.append(Camera2CameraImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                throw new IllegalStateException(sb.toString());
            }
        }
    }

    final class CameraAvailability extends CameraManager.AvailabilityCallback implements CameraStateRegistry.OnOpenAvailableListener {
        boolean ColorUtils = true;
        private final String IsEnabledMessage;

        CameraAvailability(String str) {
            this.IsEnabledMessage = str;
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public final void onCameraAvailable(String str) {
            if (this.IsEnabledMessage.equals(str)) {
                this.ColorUtils = true;
                if (Camera2CameraImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda1 == InternalState.PENDING_OPEN) {
                    Camera2CameraImpl.this.ColorUtils(false);
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public final void onCameraUnavailable(String str) {
            if (this.IsEnabledMessage.equals(str)) {
                this.ColorUtils = false;
            }
        }

        @Override // androidx.camera.core.impl.CameraStateRegistry.OnOpenAvailableListener
        public final void ColorUtilsCompanion() {
            if (Camera2CameraImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda1 == InternalState.PENDING_OPEN) {
                Camera2CameraImpl.this.ColorUtils(false);
            }
        }
    }

    final class ControlUpdateListenerInternal implements CameraControlInternal.ControlUpdateCallback {
        ControlUpdateListenerInternal() {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal.ControlUpdateCallback
        public final void ColorUtils(SessionConfig sessionConfig) {
            Camera2CameraImpl.this.FlutterError = (SessionConfig) Preconditions.IsEnabledMessage(sessionConfig);
            Camera2CameraImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda0();
        }

        @Override // androidx.camera.core.impl.CameraControlInternal.ControlUpdateCallback
        public final void FlutterError(List<CaptureConfig> list) {
            Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
            List<CaptureConfig> list2 = (List) Preconditions.IsEnabledMessage(list);
            ArrayList arrayList = new ArrayList();
            for (CaptureConfig captureConfig : list2) {
                CaptureConfig.Builder builderIsEnabledMessage = CaptureConfig.Builder.IsEnabledMessage(captureConfig);
                if (Collections.unmodifiableList(captureConfig.ColorUtilsCompanion).isEmpty() && captureConfig.ToggleMessageCompanion) {
                    if (!builderIsEnabledMessage.IsEnabledMessageCompanion.isEmpty()) {
                        Logger.IsEnabledMessageCompanion();
                    } else {
                        Iterator it = Collections.unmodifiableCollection(camera2CameraImpl.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils(new UseCaseAttachState.AttachStateFilter() { // from class: androidx.camera.core.impl.UseCaseAttachState$$ExternalSyntheticLambda1
                            @Override // androidx.camera.core.impl.UseCaseAttachState.AttachStateFilter
                            public final boolean ColorUtilsCompanion(UseCaseAttachState.UseCaseAttachInfo useCaseAttachInfo) {
                                return UseCaseAttachState.IsEnabledMessage(useCaseAttachInfo);
                            }
                        })).iterator();
                        while (it.hasNext()) {
                            List listUnmodifiableList = Collections.unmodifiableList(((SessionConfig) it.next()).IsEnabledMessage.ColorUtilsCompanion);
                            if (!listUnmodifiableList.isEmpty()) {
                                Iterator it2 = listUnmodifiableList.iterator();
                                while (it2.hasNext()) {
                                    builderIsEnabledMessage.IsEnabledMessageCompanion.add((DeferrableSurface) it2.next());
                                }
                            }
                        }
                        if (builderIsEnabledMessage.IsEnabledMessageCompanion.isEmpty()) {
                            Logger.IsEnabledMessageCompanion();
                        }
                    }
                }
                arrayList.add(builderIsEnabledMessage.FlutterError());
            }
            camera2CameraImpl.toString();
            Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
            camera2CameraImpl.WakelockPlusApiCompanion.ColorUtilsCompanion(arrayList);
        }
    }

    public final void ColorUtilsCompanion() {
        toString();
        Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
        int i = AnonymousClass3.ColorUtilsCompanion[this.WakelockPlusApiCompanionExternalSyntheticLambda1.ordinal()];
        if (i == 3) {
            ColorUtils(InternalState.CLOSING);
            IsEnabledMessageCompanion();
            return;
        }
        if (i == 4 || i == 5) {
            boolean zColorUtils = this.ArtificialStackFrames.ColorUtils();
            ColorUtils(InternalState.CLOSING);
            if (zColorUtils) {
                Preconditions.ColorUtilsCompanion(ArtificialStackFrames());
                FlutterError();
                return;
            }
            return;
        }
        if (i == 6) {
            Preconditions.ColorUtilsCompanion(this.IsEnabledMessageCompanion == null);
            ColorUtils(InternalState.INITIALIZED);
            return;
        }
        StringBuilder sb = new StringBuilder("close() ignored due to being in state: ");
        sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        sb.toString();
        toString();
        Logger.IsEnabledMessageCompanion("Camera2CameraImpl");
    }

    private boolean _CREATION() {
        Integer num = (Integer) this.ColorUtils.IsEnabledMessageCompanion.IsEnabledMessageCompanion(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        Preconditions.IsEnabledMessage(num);
        return num.intValue() == 2;
    }

    final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        UseCaseAttachState useCaseAttachState = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        SessionConfig.ValidatingBuilder validatingBuilder = new SessionConfig.ValidatingBuilder();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, UseCaseAttachState.UseCaseAttachInfo> entry : useCaseAttachState.IsEnabledMessage.entrySet()) {
            UseCaseAttachState.UseCaseAttachInfo value = entry.getValue();
            if (value.IsEnabledMessage && value.ColorUtils) {
                String key = entry.getKey();
                validatingBuilder.ColorUtilsCompanion(value.FlutterError);
                arrayList.add(key);
            }
        }
        String str = useCaseAttachState.ColorUtils;
        Logger.ColorUtilsCompanion();
        if (validatingBuilder.WakelockPlusApiCompanion && validatingBuilder.ToggleMessageCompanion) {
            validatingBuilder.ColorUtilsCompanion(this.FlutterError);
            this.WakelockPlusApiCompanion.ColorUtils(validatingBuilder.IsEnabledMessage());
            return;
        }
        this.WakelockPlusApiCompanion.ColorUtils(this.FlutterError);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final Observable<CameraInternal.State> WakelockPlusApiCompanion() {
        return this.ICustomTabsCallback_Parcel;
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final CameraInfoInternal WakelockPlusApi() {
        return this.ColorUtils;
    }

    @Override // androidx.camera.core.impl.CameraInternal, androidx.camera.core.Camera
    public final /* synthetic */ CameraInfo ToggleMessage() {
        return CameraInternal.CC.FlutterError(this);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final CameraControlInternal ToggleMessageCompanion() {
        return this.ColorUtilsCompanion;
    }

    @Override // androidx.camera.core.Camera
    public final /* synthetic */ CameraControl Messages_gKt() {
        return CameraInternal.CC.ColorUtils(this);
    }

    static String ColorUtils(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "UNKNOWN ERROR" : "ERROR_CAMERA_SERVICE" : "ERROR_CAMERA_DEVICE" : "ERROR_CAMERA_DISABLED" : "ERROR_MAX_CAMERAS_IN_USE" : "ERROR_CAMERA_IN_USE" : "ERROR_NONE";
    }
}
