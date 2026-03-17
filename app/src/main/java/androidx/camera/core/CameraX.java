package androidx.camera.core;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import androidx.arch.core.util.Function;
import androidx.camera.core.CameraXConfig;
import androidx.camera.core.impl.CameraDeviceSurfaceManager;
import androidx.camera.core.impl.CameraFactory;
import androidx.camera.core.impl.CameraRepository;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.AsyncFunction;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.FutureChain;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.os.HandlerCompat;
import androidx.core.util.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public final class CameraX {
    static CameraX ColorUtilsCompanion;
    private static CameraXConfig.Provider WakelockPlusApiCodec;
    final Handler ArtificialStackFrames;
    final Executor ColorUtils;
    Context FlutterError;
    CameraFactory IsEnabledMessageCompanion;
    public UseCaseConfigFactory ToggleMessage;
    final CameraXConfig WakelockPlusApiCompanion;
    final HandlerThread WakelockPlusApiCompanionExternalSyntheticLambda1;
    public CameraDeviceSurfaceManager WakelockPlusApiCompanioncodec2;
    static final Object IsEnabledMessage = new Object();
    private static ListenableFuture<Void> WakelockPlusApiCompanionExternalSyntheticLambda0 = Futures.ColorUtils(new IllegalStateException("CameraX is not initialized."));
    private static ListenableFuture<Void> _BOUNDARY = Futures.ColorUtilsCompanion((Object) null);
    public final CameraRepository Messages_gKt = new CameraRepository();
    final Object ToggleMessageCompanion = new Object();
    InternalInitState WakelockPlusApi = InternalInitState.UNINITIALIZED;
    private ListenableFuture<Void> ICustomTabsCallback = Futures.ColorUtilsCompanion((Object) null);

    enum InternalInitState {
        UNINITIALIZED,
        INITIALIZING,
        INITIALIZED,
        SHUTDOWN
    }

    static /* synthetic */ CameraX ColorUtilsCompanion(CameraX cameraX) {
        return cameraX;
    }

    static /* synthetic */ CameraXConfig ColorUtilsCompanion(CameraXConfig cameraXConfig) {
        return cameraXConfig;
    }

    static /* synthetic */ CameraXConfig IsEnabledMessageCompanion(CameraXConfig cameraXConfig) {
        return cameraXConfig;
    }

    private CameraX(CameraXConfig cameraXConfig) {
        this.WakelockPlusApiCompanion = (CameraXConfig) Preconditions.IsEnabledMessage(cameraXConfig);
        Executor executor = (Executor) cameraXConfig.ToggleMessage.IsEnabledMessageCompanion(CameraXConfig.ColorUtils, (Object) null);
        Handler handlerIsEnabledMessageCompanion = (Handler) cameraXConfig.ToggleMessage.IsEnabledMessageCompanion(CameraXConfig.ToggleMessageCompanion, (Object) null);
        this.ColorUtils = executor == null ? new CameraExecutor() : executor;
        if (handlerIsEnabledMessageCompanion == null) {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = handlerThread;
            handlerThread.start();
            handlerIsEnabledMessageCompanion = HandlerCompat.IsEnabledMessageCompanion(handlerThread.getLooper());
        } else {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
        }
        this.ArtificialStackFrames = handlerIsEnabledMessageCompanion;
    }

    static /* synthetic */ Object ColorUtilsCompanion(final CameraX cameraX, final Context context, CallbackToFutureAdapter.Completer completer) throws Exception {
        synchronized (IsEnabledMessage) {
            Futures.ColorUtils((FutureChain) Futures.ColorUtils(FutureChain.IsEnabledMessageCompanion(_BOUNDARY), new AsyncFunction() { // from class: androidx.camera.core.CameraX$$ExternalSyntheticLambda5
                @Override // androidx.camera.core.impl.utils.futures.AsyncFunction
                public final ListenableFuture IsEnabledMessage(Object obj) {
                    return this.FlutterError.IsEnabledMessageCompanion(context);
                }
            }, CameraXExecutors.FlutterError()), new FutureCallback<Void>() { // from class: androidx.camera.core.CameraX.1
                final /* synthetic */ CameraX ColorUtilsCompanion;

                AnonymousClass1(final CameraX cameraX2) {
                    cameraX = cameraX2;
                }

                @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                public final /* synthetic */ void IsEnabledMessageCompanion(Void r2) {
                    completer.FlutterError((Object) null);
                }

                @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                public final void FlutterError(Throwable th) {
                    Logger.ColorUtilsCompanion("CameraX");
                    synchronized (CameraX.IsEnabledMessage) {
                        if (CameraX.ColorUtilsCompanion == cameraX) {
                            CameraX.IsEnabledMessageCompanion();
                        }
                    }
                    completer.FlutterError(th);
                }
            }, CameraXExecutors.FlutterError());
        }
        return "CameraX-initialize";
    }

    /* JADX INFO: renamed from: androidx.camera.core.CameraX$1 */
    class AnonymousClass1 implements FutureCallback<Void> {
        final /* synthetic */ CameraX ColorUtilsCompanion;

        AnonymousClass1(final CameraX cameraX2) {
            cameraX = cameraX2;
        }

        @Override // androidx.camera.core.impl.utils.futures.FutureCallback
        public final /* synthetic */ void IsEnabledMessageCompanion(Void r2) {
            completer.FlutterError((Object) null);
        }

        @Override // androidx.camera.core.impl.utils.futures.FutureCallback
        public final void FlutterError(Throwable th) {
            Logger.ColorUtilsCompanion("CameraX");
            synchronized (CameraX.IsEnabledMessage) {
                if (CameraX.ColorUtilsCompanion == cameraX) {
                    CameraX.IsEnabledMessageCompanion();
                }
            }
            completer.FlutterError(th);
        }
    }

    static ListenableFuture<Void> IsEnabledMessageCompanion() {
        final CameraX cameraX = ColorUtilsCompanion;
        if (cameraX == null) {
            return _BOUNDARY;
        }
        ColorUtilsCompanion = null;
        ListenableFuture<Void> listenableFutureFlutterError = CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.core.CameraX$$ExternalSyntheticLambda11
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                return CameraX.ColorUtilsCompanion(this.FlutterError, completer);
            }
        });
        _BOUNDARY = listenableFutureFlutterError;
        return listenableFutureFlutterError;
    }

    static /* synthetic */ Object ColorUtilsCompanion(final CameraX cameraX, final CallbackToFutureAdapter.Completer completer) throws Exception {
        synchronized (IsEnabledMessage) {
            WakelockPlusApiCompanionExternalSyntheticLambda0.addListener(new Runnable() { // from class: androidx.camera.core.CameraX$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    Futures.FlutterError(this.ColorUtilsCompanion.ColorUtilsCompanion(), completer);
                }
            }, CameraXExecutors.FlutterError());
        }
        return "CameraX shutdown";
    }

    public static ListenableFuture<CameraX> FlutterError(final Context context) {
        ListenableFuture<CameraX> listenableFutureFlutterError;
        Preconditions.IsEnabledMessageCompanion(context, "Context must not be null.");
        synchronized (IsEnabledMessage) {
            boolean z = true;
            boolean z2 = WakelockPlusApiCodec != null;
            listenableFutureFlutterError = FlutterError();
            if (listenableFutureFlutterError.isDone()) {
                try {
                    listenableFutureFlutterError.get();
                } catch (InterruptedException e) {
                    throw new RuntimeException("Unexpected thread interrupt. Should not be possible since future is already complete.", e);
                } catch (ExecutionException unused) {
                    IsEnabledMessageCompanion();
                    listenableFutureFlutterError = null;
                }
            }
            if (listenableFutureFlutterError == null) {
                if (!z2) {
                    CameraXConfig.Provider providerColorUtils = ColorUtils(context);
                    if (providerColorUtils == null) {
                        throw new IllegalStateException("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
                    }
                    Preconditions.IsEnabledMessage(providerColorUtils);
                    Preconditions.IsEnabledMessage(WakelockPlusApiCodec == null, "CameraX has already been configured. To use a different configuration, shutdown() must be called.");
                    WakelockPlusApiCodec = providerColorUtils;
                    Integer num = (Integer) providerColorUtils.getCameraXConfig().IsEnabledMessageCompanion(CameraXConfig.IsEnabledMessage, (Object) null);
                    if (num != null) {
                        Logger.ColorUtils(num.intValue());
                    }
                }
                Preconditions.IsEnabledMessage(context);
                if (ColorUtilsCompanion != null) {
                    z = false;
                }
                Preconditions.IsEnabledMessage(z, "CameraX already initialized.");
                Preconditions.IsEnabledMessage(WakelockPlusApiCodec);
                final CameraX cameraX = new CameraX(WakelockPlusApiCodec.getCameraXConfig());
                ColorUtilsCompanion = cameraX;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.core.CameraX$$ExternalSyntheticLambda9
                    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
                    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                        return CameraX.ColorUtilsCompanion(this.FlutterError, context, completer);
                    }
                });
                listenableFutureFlutterError = FlutterError();
            }
        }
        return listenableFutureFlutterError;
    }

    private static CameraXConfig.Provider ColorUtils(Context context) {
        ComponentCallbacks2 componentCallbacks2IsEnabledMessage = IsEnabledMessage(context);
        if (componentCallbacks2IsEnabledMessage instanceof CameraXConfig.Provider) {
            return (CameraXConfig.Provider) componentCallbacks2IsEnabledMessage;
        }
        try {
            return (CameraXConfig.Provider) Class.forName(context.getApplicationContext().getResources().getString(R.string.ColorUtilsCompanion)).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Resources.NotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException unused) {
            Logger.IsEnabledMessage("CameraX");
            return null;
        }
    }

    static Application IsEnabledMessage(Context context) {
        for (Context applicationContext = context.getApplicationContext(); applicationContext instanceof ContextWrapper; applicationContext = ((ContextWrapper) applicationContext).getBaseContext()) {
            if (applicationContext instanceof Application) {
                return (Application) applicationContext;
            }
        }
        return null;
    }

    private static ListenableFuture<CameraX> FlutterError() {
        final CameraX cameraX = ColorUtilsCompanion;
        if (cameraX == null) {
            return Futures.ColorUtils(new IllegalStateException("Must call CameraX.initialize() first"));
        }
        return Futures.ColorUtils(WakelockPlusApiCompanionExternalSyntheticLambda0, new Function() { // from class: androidx.camera.core.CameraX$$ExternalSyntheticLambda1
            @Override // androidx.arch.core.util.Function
            public final Object FlutterError(Object obj) {
                return CameraX.ColorUtilsCompanion(this.FlutterError);
            }
        }, CameraXExecutors.FlutterError());
    }

    public ListenableFuture<Void> IsEnabledMessageCompanion(final Context context) {
        ListenableFuture<Void> listenableFutureFlutterError;
        synchronized (this.ToggleMessageCompanion) {
            Preconditions.IsEnabledMessage(this.WakelockPlusApi == InternalInitState.UNINITIALIZED, "CameraX.initInternal() should only be called once per instance");
            this.WakelockPlusApi = InternalInitState.INITIALIZING;
            listenableFutureFlutterError = CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.core.CameraX$$ExternalSyntheticLambda7
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
                public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                    CameraX cameraX = this.IsEnabledMessage;
                    Context context2 = context;
                    Executor executor = cameraX.ColorUtils;
                    executor.execute(new CameraX$$ExternalSyntheticLambda6(cameraX, context2, executor, completer, SystemClock.elapsedRealtime()));
                    return "CameraX initInternal";
                }
            });
        }
        return listenableFutureFlutterError;
    }

    final void ColorUtils() {
        synchronized (this.ToggleMessageCompanion) {
            this.WakelockPlusApi = InternalInitState.INITIALIZED;
        }
    }

    private ListenableFuture<Void> ColorUtilsCompanion() {
        synchronized (this.ToggleMessageCompanion) {
            this.ArtificialStackFrames.removeCallbacksAndMessages("retry_token");
            int i = AnonymousClass2.FlutterError[this.WakelockPlusApi.ordinal()];
            if (i == 1) {
                this.WakelockPlusApi = InternalInitState.SHUTDOWN;
                return Futures.ColorUtilsCompanion((Object) null);
            }
            if (i == 2) {
                throw new IllegalStateException("CameraX could not be shutdown when it is initializing.");
            }
            if (i == 3) {
                this.WakelockPlusApi = InternalInitState.SHUTDOWN;
                this.ICustomTabsCallback = CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.core.CameraX$$ExternalSyntheticLambda0
                    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
                    public final Object attachCompleter(final CallbackToFutureAdapter.Completer completer) {
                        final CameraX cameraX = this.ColorUtils;
                        cameraX.Messages_gKt.ColorUtils().addListener(new Runnable() { // from class: androidx.camera.core.CameraX$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() {
                                CameraX cameraX2 = cameraX;
                                CallbackToFutureAdapter.Completer completer2 = completer;
                                if (cameraX2.WakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
                                    Executor executor = cameraX2.ColorUtils;
                                    if (executor instanceof CameraExecutor) {
                                        CameraExecutor cameraExecutor = (CameraExecutor) executor;
                                        synchronized (cameraExecutor.IsEnabledMessage) {
                                            if (!cameraExecutor.ColorUtilsCompanion.isShutdown()) {
                                                cameraExecutor.ColorUtilsCompanion.shutdown();
                                            }
                                        }
                                    }
                                    cameraX2.WakelockPlusApiCompanionExternalSyntheticLambda1.quit();
                                    completer2.FlutterError((Object) null);
                                }
                            }
                        }, cameraX.ColorUtils);
                        return "CameraX shutdownInternal";
                    }
                });
            }
            return this.ICustomTabsCallback;
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.CameraX$2 */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] FlutterError;

        static {
            int[] iArr = new int[InternalInitState.values().length];
            FlutterError = iArr;
            try {
                iArr[InternalInitState.UNINITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                FlutterError[InternalInitState.INITIALIZING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                FlutterError[InternalInitState.INITIALIZED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                FlutterError[InternalInitState.SHUTDOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }
}
