package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.SynchronizedCaptureSession;
import androidx.camera.camera2.internal.SynchronizedCaptureSessionOpener;
import androidx.camera.camera2.internal.compat.CameraCaptureSessionCompat;
import androidx.camera.camera2.internal.compat.CameraDeviceCompat;
import androidx.camera.camera2.internal.compat.params.OutputConfigurationCompat;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.DeferrableSurfaces;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.AsyncFunction;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.FutureChain;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes6.dex */
class SynchronizedCaptureSessionBaseImpl extends SynchronizedCaptureSession.StateCallback implements SynchronizedCaptureSession, SynchronizedCaptureSessionOpener.OpenerImpl {
    private final ScheduledExecutorService ArtificialStackFrames;
    final Handler ColorUtils;
    SynchronizedCaptureSession.StateCallback ColorUtilsCompanion;
    CameraCaptureSessionCompat FlutterError;
    final Executor IsEnabledMessage;
    final CaptureSessionRepository IsEnabledMessageCompanion;
    CallbackToFutureAdapter.Completer<Void> ToggleMessage;
    ListenableFuture<Void> ToggleMessageCompanion;
    private ListenableFuture<List<Surface>> WakelockPlusApiCodec;
    final Object WakelockPlusApi = new Object();
    private List<DeferrableSurface> WakelockPlusApiCompanion = null;
    private boolean Messages_gKt = false;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
    private boolean WakelockPlusApiCompanioncodec2 = false;

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession
    public final SynchronizedCaptureSession.StateCallback FlutterError() {
        return this;
    }

    SynchronizedCaptureSessionBaseImpl(CaptureSessionRepository captureSessionRepository, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        this.IsEnabledMessageCompanion = captureSessionRepository;
        this.ColorUtils = handler;
        this.IsEnabledMessage = executor;
        this.ArtificialStackFrames = scheduledExecutorService;
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession
    public ListenableFuture<Void> IsEnabledMessageCompanion(String str) {
        return Futures.ColorUtilsCompanion((Object) null);
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSessionOpener.OpenerImpl
    public ListenableFuture<Void> IsEnabledMessageCompanion(CameraDevice cameraDevice, final SessionConfigurationCompat sessionConfigurationCompat, final List<DeferrableSurface> list) {
        synchronized (this.WakelockPlusApi) {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                return Futures.ColorUtils(new CancellationException("Opener is disabled"));
            }
            CaptureSessionRepository captureSessionRepository = this.IsEnabledMessageCompanion;
            synchronized (captureSessionRepository.ToggleMessage) {
                captureSessionRepository.ColorUtils.add(this);
            }
            final CameraDeviceCompat cameraDeviceCompatFlutterError = CameraDeviceCompat.FlutterError(cameraDevice, this.ColorUtils);
            ListenableFuture<Void> listenableFutureFlutterError = CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl$$ExternalSyntheticLambda2
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
                public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                    return this.IsEnabledMessageCompanion.IsEnabledMessage(list, cameraDeviceCompatFlutterError, sessionConfigurationCompat, completer);
                }
            });
            this.ToggleMessageCompanion = listenableFutureFlutterError;
            Futures.ColorUtils(listenableFutureFlutterError, new FutureCallback<Void>() { // from class: androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl.1
                @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                public final /* bridge */ /* synthetic */ void IsEnabledMessageCompanion(Void r1) {
                }

                @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                public final void FlutterError(Throwable th) {
                    SynchronizedCaptureSessionBaseImpl.this.ToggleMessage();
                    SynchronizedCaptureSessionBaseImpl.this.IsEnabledMessageCompanion.FlutterError(SynchronizedCaptureSessionBaseImpl.this);
                }
            }, CameraXExecutors.FlutterError());
            return Futures.ColorUtils(this.ToggleMessageCompanion);
        }
    }

    final /* synthetic */ Object IsEnabledMessage(List list, CameraDeviceCompat cameraDeviceCompat, SessionConfigurationCompat sessionConfigurationCompat, CallbackToFutureAdapter.Completer completer) throws Exception {
        String string;
        synchronized (this.WakelockPlusApi) {
            synchronized (this.WakelockPlusApi) {
                ToggleMessage();
                DeferrableSurfaces.ColorUtilsCompanion((List<DeferrableSurface>) list);
                this.WakelockPlusApiCompanion = list;
            }
            Preconditions.IsEnabledMessage(this.ToggleMessage == null, "The openCaptureSessionCompleter can only set once!");
            this.ToggleMessage = completer;
            cameraDeviceCompat.IsEnabledMessageCompanion(sessionConfigurationCompat);
            StringBuilder sb = new StringBuilder("openCaptureSession[session=");
            sb.append(this);
            sb.append("]");
            string = sb.toString();
        }
        return string;
    }

    final boolean WakelockPlusApiCompanion() {
        boolean z;
        synchronized (this.WakelockPlusApi) {
            z = this.ToggleMessageCompanion != null;
        }
        return z;
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSessionOpener.OpenerImpl
    public final SessionConfigurationCompat FlutterError(int i, List<OutputConfigurationCompat> list, SynchronizedCaptureSession.StateCallback stateCallback) {
        this.ColorUtilsCompanion = stateCallback;
        return new SessionConfigurationCompat(0, list, this.IsEnabledMessage, new CameraCaptureSession.StateCallback() { // from class: androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl.2
            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onReady(CameraCaptureSession cameraCaptureSession) {
                SynchronizedCaptureSessionBaseImpl synchronizedCaptureSessionBaseImpl = SynchronizedCaptureSessionBaseImpl.this;
                if (synchronizedCaptureSessionBaseImpl.FlutterError == null) {
                    synchronizedCaptureSessionBaseImpl.FlutterError = CameraCaptureSessionCompat.IsEnabledMessageCompanion(cameraCaptureSession, synchronizedCaptureSessionBaseImpl.ColorUtils);
                }
                SynchronizedCaptureSessionBaseImpl synchronizedCaptureSessionBaseImpl2 = SynchronizedCaptureSessionBaseImpl.this;
                synchronizedCaptureSessionBaseImpl2.ColorUtilsCompanion.ColorUtils(synchronizedCaptureSessionBaseImpl2);
            }

            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onActive(CameraCaptureSession cameraCaptureSession) {
                SynchronizedCaptureSessionBaseImpl synchronizedCaptureSessionBaseImpl = SynchronizedCaptureSessionBaseImpl.this;
                if (synchronizedCaptureSessionBaseImpl.FlutterError == null) {
                    synchronizedCaptureSessionBaseImpl.FlutterError = CameraCaptureSessionCompat.IsEnabledMessageCompanion(cameraCaptureSession, synchronizedCaptureSessionBaseImpl.ColorUtils);
                }
                SynchronizedCaptureSessionBaseImpl synchronizedCaptureSessionBaseImpl2 = SynchronizedCaptureSessionBaseImpl.this;
                synchronizedCaptureSessionBaseImpl2.ColorUtilsCompanion.FlutterError(synchronizedCaptureSessionBaseImpl2);
            }

            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
                SynchronizedCaptureSessionBaseImpl synchronizedCaptureSessionBaseImpl = SynchronizedCaptureSessionBaseImpl.this;
                if (synchronizedCaptureSessionBaseImpl.FlutterError == null) {
                    synchronizedCaptureSessionBaseImpl.FlutterError = CameraCaptureSessionCompat.IsEnabledMessageCompanion(cameraCaptureSession, synchronizedCaptureSessionBaseImpl.ColorUtils);
                }
                SynchronizedCaptureSessionBaseImpl synchronizedCaptureSessionBaseImpl2 = SynchronizedCaptureSessionBaseImpl.this;
                synchronizedCaptureSessionBaseImpl2.ColorUtilsCompanion.Messages_gKt(synchronizedCaptureSessionBaseImpl2);
            }

            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onSurfacePrepared(CameraCaptureSession cameraCaptureSession, Surface surface) {
                SynchronizedCaptureSessionBaseImpl synchronizedCaptureSessionBaseImpl = SynchronizedCaptureSessionBaseImpl.this;
                if (synchronizedCaptureSessionBaseImpl.FlutterError == null) {
                    synchronizedCaptureSessionBaseImpl.FlutterError = CameraCaptureSessionCompat.IsEnabledMessageCompanion(cameraCaptureSession, synchronizedCaptureSessionBaseImpl.ColorUtils);
                }
                SynchronizedCaptureSessionBaseImpl synchronizedCaptureSessionBaseImpl2 = SynchronizedCaptureSessionBaseImpl.this;
                synchronizedCaptureSessionBaseImpl2.ColorUtilsCompanion.ColorUtilsCompanion(synchronizedCaptureSessionBaseImpl2, surface);
            }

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
            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onConfigured(CameraCaptureSession cameraCaptureSession) {
                CallbackToFutureAdapter.Completer<Void> completer;
                try {
                    SynchronizedCaptureSessionBaseImpl synchronizedCaptureSessionBaseImpl = SynchronizedCaptureSessionBaseImpl.this;
                    if (synchronizedCaptureSessionBaseImpl.FlutterError == null) {
                        synchronizedCaptureSessionBaseImpl.FlutterError = CameraCaptureSessionCompat.IsEnabledMessageCompanion(cameraCaptureSession, synchronizedCaptureSessionBaseImpl.ColorUtils);
                    }
                    SynchronizedCaptureSessionBaseImpl synchronizedCaptureSessionBaseImpl2 = SynchronizedCaptureSessionBaseImpl.this;
                    synchronizedCaptureSessionBaseImpl2.ColorUtilsCompanion(synchronizedCaptureSessionBaseImpl2);
                    synchronized (SynchronizedCaptureSessionBaseImpl.this.WakelockPlusApi) {
                        Preconditions.IsEnabledMessageCompanion(SynchronizedCaptureSessionBaseImpl.this.ToggleMessage, "OpenCaptureSession completer should not null");
                        completer = SynchronizedCaptureSessionBaseImpl.this.ToggleMessage;
                        SynchronizedCaptureSessionBaseImpl.this.ToggleMessage = null;
                    }
                    completer.FlutterError((Void) null);
                } catch (Throwable th) {
                    synchronized (SynchronizedCaptureSessionBaseImpl.this.WakelockPlusApi) {
                        Preconditions.IsEnabledMessageCompanion(SynchronizedCaptureSessionBaseImpl.this.ToggleMessage, "OpenCaptureSession completer should not null");
                        CallbackToFutureAdapter.Completer<Void> completer2 = SynchronizedCaptureSessionBaseImpl.this.ToggleMessage;
                        SynchronizedCaptureSessionBaseImpl.this.ToggleMessage = null;
                        completer2.FlutterError((Void) null);
                        throw th;
                    }
                }
            }

            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
                CallbackToFutureAdapter.Completer<Void> completer;
                try {
                    SynchronizedCaptureSessionBaseImpl synchronizedCaptureSessionBaseImpl = SynchronizedCaptureSessionBaseImpl.this;
                    if (synchronizedCaptureSessionBaseImpl.FlutterError == null) {
                        synchronizedCaptureSessionBaseImpl.FlutterError = CameraCaptureSessionCompat.IsEnabledMessageCompanion(cameraCaptureSession, synchronizedCaptureSessionBaseImpl.ColorUtils);
                    }
                    SynchronizedCaptureSessionBaseImpl synchronizedCaptureSessionBaseImpl2 = SynchronizedCaptureSessionBaseImpl.this;
                    synchronizedCaptureSessionBaseImpl2.ToggleMessage();
                    synchronizedCaptureSessionBaseImpl2.IsEnabledMessageCompanion.FlutterError(synchronizedCaptureSessionBaseImpl2);
                    synchronizedCaptureSessionBaseImpl2.ColorUtilsCompanion.IsEnabledMessage(synchronizedCaptureSessionBaseImpl2);
                    synchronized (SynchronizedCaptureSessionBaseImpl.this.WakelockPlusApi) {
                        Preconditions.IsEnabledMessageCompanion(SynchronizedCaptureSessionBaseImpl.this.ToggleMessage, "OpenCaptureSession completer should not null");
                        completer = SynchronizedCaptureSessionBaseImpl.this.ToggleMessage;
                        SynchronizedCaptureSessionBaseImpl.this.ToggleMessage = null;
                    }
                    completer.FlutterError(new IllegalStateException("onConfigureFailed"));
                } catch (Throwable th) {
                    synchronized (SynchronizedCaptureSessionBaseImpl.this.WakelockPlusApi) {
                        Preconditions.IsEnabledMessageCompanion(SynchronizedCaptureSessionBaseImpl.this.ToggleMessage, "OpenCaptureSession completer should not null");
                        CallbackToFutureAdapter.Completer<Void> completer2 = SynchronizedCaptureSessionBaseImpl.this.ToggleMessage;
                        SynchronizedCaptureSessionBaseImpl.this.ToggleMessage = null;
                        completer2.FlutterError(new IllegalStateException("onConfigureFailed"));
                        throw th;
                    }
                }
            }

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
            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onClosed(CameraCaptureSession cameraCaptureSession) {
                SynchronizedCaptureSessionBaseImpl synchronizedCaptureSessionBaseImpl = SynchronizedCaptureSessionBaseImpl.this;
                if (synchronizedCaptureSessionBaseImpl.FlutterError == null) {
                    synchronizedCaptureSessionBaseImpl.FlutterError = CameraCaptureSessionCompat.IsEnabledMessageCompanion(cameraCaptureSession, synchronizedCaptureSessionBaseImpl.ColorUtils);
                }
                SynchronizedCaptureSessionBaseImpl synchronizedCaptureSessionBaseImpl2 = SynchronizedCaptureSessionBaseImpl.this;
                synchronizedCaptureSessionBaseImpl2.WakelockPlusApiCompanion(synchronizedCaptureSessionBaseImpl2);
            }
        });
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSessionOpener.OpenerImpl
    public ListenableFuture<List<Surface>> FlutterError(final List<DeferrableSurface> list, long j) {
        synchronized (this.WakelockPlusApi) {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                return Futures.ColorUtils(new CancellationException("Opener is disabled"));
            }
            FutureChain futureChain = (FutureChain) Futures.ColorUtils(FutureChain.IsEnabledMessageCompanion(DeferrableSurfaces.ColorUtilsCompanion(list, j, this.IsEnabledMessage, this.ArtificialStackFrames)), new AsyncFunction() { // from class: androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl$$ExternalSyntheticLambda1
                @Override // androidx.camera.core.impl.utils.futures.AsyncFunction
                public final ListenableFuture IsEnabledMessage(Object obj) {
                    List list2 = list;
                    List list3 = (List) obj;
                    Logger.ColorUtilsCompanion();
                    return list3.contains(null) ? Futures.ColorUtils(new DeferrableSurface.SurfaceClosedException("Surface closed", (DeferrableSurface) list2.get(list3.indexOf(null)))) : list3.isEmpty() ? Futures.ColorUtils(new IllegalArgumentException("Unable to open capture session without surfaces")) : Futures.ColorUtilsCompanion(list3);
                }
            }, this.IsEnabledMessage);
            this.WakelockPlusApiCodec = futureChain;
            return Futures.ColorUtils(futureChain);
        }
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSessionOpener.OpenerImpl
    public boolean WakelockPlusApiCompanionExternalSyntheticLambda1() {
        boolean zWakelockPlusApiCompanion;
        try {
            synchronized (this.WakelockPlusApi) {
                if (!this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                    ListenableFuture<List<Surface>> listenableFuture = this.WakelockPlusApiCodec;
                    listenableFuture = listenableFuture != null ? listenableFuture : null;
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
                }
                zWakelockPlusApiCompanion = WakelockPlusApiCompanion();
            }
            return true ^ zWakelockPlusApiCompanion;
        } finally {
            if (listenableFuture != null) {
                listenableFuture.cancel(true);
            }
        }
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession
    public final CameraCaptureSessionCompat WakelockPlusApi() {
        Preconditions.IsEnabledMessage(this.FlutterError);
        return this.FlutterError;
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession
    public final CameraDevice IsEnabledMessage() {
        Preconditions.IsEnabledMessage(this.FlutterError);
        return this.FlutterError.IsEnabledMessage().getDevice();
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession
    public final int IsEnabledMessageCompanion(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        Preconditions.IsEnabledMessageCompanion(this.FlutterError, "Need to call openCaptureSession before using this API.");
        return this.FlutterError.FlutterError(list, this.IsEnabledMessage, captureCallback);
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession
    public int ColorUtils(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        Preconditions.IsEnabledMessageCompanion(this.FlutterError, "Need to call openCaptureSession before using this API.");
        return this.FlutterError.IsEnabledMessageCompanion(captureRequest, this.IsEnabledMessage, captureCallback);
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession
    public final void Messages_gKt() throws CameraAccessException {
        Preconditions.IsEnabledMessageCompanion(this.FlutterError, "Need to call openCaptureSession before using this API.");
        this.FlutterError.IsEnabledMessage().stopRepeating();
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession
    public final void ColorUtils() throws CameraAccessException {
        Preconditions.IsEnabledMessageCompanion(this.FlutterError, "Need to call openCaptureSession before using this API.");
        this.FlutterError.IsEnabledMessage().abortCaptures();
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession
    public void ColorUtilsCompanion() {
        Preconditions.IsEnabledMessageCompanion(this.FlutterError, "Need to call openCaptureSession before using this API.");
        CaptureSessionRepository captureSessionRepository = this.IsEnabledMessageCompanion;
        synchronized (captureSessionRepository.ToggleMessage) {
            captureSessionRepository.ColorUtilsCompanion.add(this);
        }
        this.FlutterError.IsEnabledMessage().close();
        this.IsEnabledMessage.execute(new Runnable() { // from class: androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl$$ExternalSyntheticLambda4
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
                SynchronizedCaptureSessionBaseImpl synchronizedCaptureSessionBaseImpl = this.FlutterError;
                synchronizedCaptureSessionBaseImpl.IsEnabledMessageCompanion(synchronizedCaptureSessionBaseImpl);
            }
        });
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
    public final void ColorUtils(SynchronizedCaptureSession synchronizedCaptureSession) {
        this.ColorUtilsCompanion.ColorUtils(synchronizedCaptureSession);
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
    public final void FlutterError(SynchronizedCaptureSession synchronizedCaptureSession) {
        this.ColorUtilsCompanion.FlutterError(synchronizedCaptureSession);
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
    public final void Messages_gKt(SynchronizedCaptureSession synchronizedCaptureSession) {
        this.ColorUtilsCompanion.Messages_gKt(synchronizedCaptureSession);
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
    public final void ColorUtilsCompanion(SynchronizedCaptureSession synchronizedCaptureSession, Surface surface) {
        this.ColorUtilsCompanion.ColorUtilsCompanion(synchronizedCaptureSession, surface);
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
    public void ColorUtilsCompanion(SynchronizedCaptureSession synchronizedCaptureSession) {
        CaptureSessionRepository captureSessionRepository = this.IsEnabledMessageCompanion;
        synchronized (captureSessionRepository.ToggleMessage) {
            captureSessionRepository.IsEnabledMessage.add(this);
            captureSessionRepository.ColorUtils.remove(this);
        }
        captureSessionRepository.IsEnabledMessageCompanion(this);
        this.ColorUtilsCompanion.ColorUtilsCompanion(synchronizedCaptureSession);
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
    public void WakelockPlusApiCompanion(final SynchronizedCaptureSession synchronizedCaptureSession) {
        ListenableFuture<Void> listenableFuture;
        synchronized (this.WakelockPlusApi) {
            if (this.Messages_gKt) {
                listenableFuture = null;
            } else {
                this.Messages_gKt = true;
                Preconditions.IsEnabledMessageCompanion(this.ToggleMessageCompanion, "Need to call openCaptureSession before using this API.");
                listenableFuture = this.ToggleMessageCompanion;
            }
        }
        ToggleMessage();
        if (listenableFuture != null) {
            listenableFuture.addListener(new Runnable() { // from class: androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    SynchronizedCaptureSessionBaseImpl synchronizedCaptureSessionBaseImpl = this.FlutterError;
                    SynchronizedCaptureSession synchronizedCaptureSession2 = synchronizedCaptureSession;
                    CaptureSessionRepository captureSessionRepository = synchronizedCaptureSessionBaseImpl.IsEnabledMessageCompanion;
                    synchronized (captureSessionRepository.ToggleMessage) {
                        captureSessionRepository.IsEnabledMessage.remove(synchronizedCaptureSessionBaseImpl);
                        captureSessionRepository.ColorUtilsCompanion.remove(synchronizedCaptureSessionBaseImpl);
                    }
                    synchronizedCaptureSessionBaseImpl.IsEnabledMessageCompanion(synchronizedCaptureSession2);
                    synchronizedCaptureSessionBaseImpl.ColorUtilsCompanion.WakelockPlusApiCompanion(synchronizedCaptureSession2);
                }
            }, CameraXExecutors.FlutterError());
        }
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
    final void IsEnabledMessageCompanion(final SynchronizedCaptureSession synchronizedCaptureSession) {
        ListenableFuture<Void> listenableFuture;
        synchronized (this.WakelockPlusApi) {
            if (this.WakelockPlusApiCompanioncodec2) {
                listenableFuture = null;
            } else {
                this.WakelockPlusApiCompanioncodec2 = true;
                Preconditions.IsEnabledMessageCompanion(this.ToggleMessageCompanion, "Need to call openCaptureSession before using this API.");
                listenableFuture = this.ToggleMessageCompanion;
            }
        }
        if (listenableFuture != null) {
            listenableFuture.addListener(new Runnable() { // from class: androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    SynchronizedCaptureSessionBaseImpl synchronizedCaptureSessionBaseImpl = this.ColorUtils;
                    synchronizedCaptureSessionBaseImpl.ColorUtilsCompanion.IsEnabledMessageCompanion(synchronizedCaptureSession);
                }
            }, CameraXExecutors.FlutterError());
        }
    }

    final void ToggleMessage() {
        synchronized (this.WakelockPlusApi) {
            List<DeferrableSurface> list = this.WakelockPlusApiCompanion;
            if (list != null) {
                DeferrableSurfaces.FlutterError(list);
                this.WakelockPlusApiCompanion = null;
            }
        }
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession
    public final void IsEnabledMessageCompanion() {
        ToggleMessage();
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
    public final void IsEnabledMessage(SynchronizedCaptureSession synchronizedCaptureSession) {
        ToggleMessage();
        this.IsEnabledMessageCompanion.FlutterError(this);
        this.ColorUtilsCompanion.IsEnabledMessage(synchronizedCaptureSession);
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSessionOpener.OpenerImpl
    public final Executor ToggleMessageCompanion() {
        return this.IsEnabledMessage;
    }
}
