package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import androidx.camera.camera2.impl.Camera2ImplConfig;
import androidx.camera.camera2.impl.CameraEventCallback;
import androidx.camera.camera2.impl.CameraEventCallbacks;
import androidx.camera.camera2.internal.CameraBurstCaptureCallback;
import androidx.camera.camera2.internal.CaptureSession;
import androidx.camera.camera2.internal.SynchronizedCaptureSession;
import androidx.camera.camera2.internal.SynchronizedCaptureSessionStateCallbacks;
import androidx.camera.camera2.internal.compat.params.OutputConfigurationCompat;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.camera.camera2.internal.compat.workaround.StillCaptureFlow;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.CameraCaptureCallback;
import androidx.camera.core.impl.CaptureConfig;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.MutableOptionsBundle;
import androidx.camera.core.impl.OptionsBundle;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.utils.futures.AsyncFunction;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.FutureChain;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes6.dex */
final class CaptureSession {
    CallbackToFutureAdapter.Completer<Void> FlutterError;
    ListenableFuture<Void> IsEnabledMessage;
    State ToggleMessage;
    volatile SessionConfig ToggleMessageCompanion;
    SynchronizedCaptureSession WakelockPlusApiCompanion;
    SynchronizedCaptureSessionOpener WakelockPlusApiCompanionExternalSyntheticLambda1;
    final Object Messages_gKt = new Object();
    private final List<CaptureConfig> ArtificialStackFrames = new ArrayList();
    private final CameraCaptureSession.CaptureCallback WakelockPlusApiCodec = new CameraCaptureSession.CaptureCallback() { // from class: androidx.camera.camera2.internal.CaptureSession.1
        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        }
    };
    volatile Config ColorUtils = OptionsBundle.FlutterError();
    CameraEventCallbacks ColorUtilsCompanion = CameraEventCallbacks.ColorUtils();
    private Map<DeferrableSurface, Surface> WakelockPlusApiCompanionExternalSyntheticLambda0 = new HashMap();
    List<DeferrableSurface> IsEnabledMessageCompanion = Collections.emptyList();
    final StillCaptureFlow WakelockPlusApi = new StillCaptureFlow();
    private final StateCallback WakelockPlusApiCompanioncodec2 = new StateCallback();

    enum State {
        UNINITIALIZED,
        INITIALIZED,
        GET_SURFACE,
        OPENING,
        OPENED,
        CLOSED,
        RELEASING,
        RELEASED
    }

    CaptureSession() {
        this.ToggleMessage = State.UNINITIALIZED;
        this.ToggleMessage = State.INITIALIZED;
    }

    final SessionConfig ColorUtilsCompanion() {
        SessionConfig sessionConfig;
        synchronized (this.Messages_gKt) {
            sessionConfig = this.ToggleMessageCompanion;
        }
        return sessionConfig;
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.internal.CaptureSession$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] FlutterError;

        static {
            int[] iArr = new int[State.values().length];
            FlutterError = iArr;
            try {
                iArr[State.UNINITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                FlutterError[State.INITIALIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                FlutterError[State.GET_SURFACE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                FlutterError[State.OPENING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                FlutterError[State.OPENED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                FlutterError[State.CLOSED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                FlutterError[State.RELEASING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                FlutterError[State.RELEASED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    final void ColorUtils(SessionConfig sessionConfig) {
        synchronized (this.Messages_gKt) {
            switch (AnonymousClass3.FlutterError[this.ToggleMessage.ordinal()]) {
                case 1:
                    StringBuilder sb = new StringBuilder("setSessionConfig() should not be possible in state: ");
                    sb.append(this.ToggleMessage);
                    throw new IllegalStateException(sb.toString());
                case 2:
                case 3:
                case 4:
                    this.ToggleMessageCompanion = sessionConfig;
                    break;
                case 5:
                    this.ToggleMessageCompanion = sessionConfig;
                    if (!this.WakelockPlusApiCompanionExternalSyntheticLambda0.keySet().containsAll(Collections.unmodifiableList(sessionConfig.WakelockPlusApiCompanion))) {
                        Logger.FlutterError();
                        return;
                    } else {
                        Logger.ColorUtilsCompanion();
                        WakelockPlusApi();
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    throw new IllegalStateException("Session configuration cannot be set on a closed/released session.");
            }
        }
    }

    final ListenableFuture<Void> IsEnabledMessageCompanion(final SessionConfig sessionConfig, final CameraDevice cameraDevice, SynchronizedCaptureSessionOpener synchronizedCaptureSessionOpener) {
        synchronized (this.Messages_gKt) {
            if (AnonymousClass3.FlutterError[this.ToggleMessage.ordinal()] == 2) {
                this.ToggleMessage = State.GET_SURFACE;
                ArrayList arrayList = new ArrayList(Collections.unmodifiableList(sessionConfig.WakelockPlusApiCompanion));
                this.IsEnabledMessageCompanion = arrayList;
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = synchronizedCaptureSessionOpener;
                FutureChain futureChain = (FutureChain) Futures.ColorUtils(FutureChain.IsEnabledMessageCompanion(synchronizedCaptureSessionOpener.IsEnabledMessage.FlutterError(arrayList, 5000L)), new AsyncFunction() { // from class: androidx.camera.camera2.internal.CaptureSession$$ExternalSyntheticLambda0
                    @Override // androidx.camera.core.impl.utils.futures.AsyncFunction
                    public final ListenableFuture IsEnabledMessage(Object obj) {
                        return this.IsEnabledMessage.ColorUtilsCompanion((List) obj, sessionConfig, cameraDevice);
                    }
                }, this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage.ToggleMessageCompanion());
                Futures.ColorUtils(futureChain, new FutureCallback<Void>() { // from class: androidx.camera.camera2.internal.CaptureSession.2
                    @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                    public final /* bridge */ /* synthetic */ void IsEnabledMessageCompanion(Void r1) {
                    }

                    @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                    public final void FlutterError(Throwable th) {
                        CaptureSession.this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1();
                        synchronized (CaptureSession.this.Messages_gKt) {
                            int i = AnonymousClass3.FlutterError[CaptureSession.this.ToggleMessage.ordinal()];
                            if ((i == 4 || i == 6 || i == 7) && !(th instanceof CancellationException)) {
                                State state = CaptureSession.this.ToggleMessage;
                                Logger.ColorUtilsCompanion("CaptureSession");
                                CaptureSession.this.IsEnabledMessage();
                            }
                        }
                    }
                }, this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage.ToggleMessageCompanion());
                return Futures.ColorUtils(futureChain);
            }
            Logger.FlutterError();
            StringBuilder sb = new StringBuilder("open() should not allow the state: ");
            sb.append(this.ToggleMessage);
            return Futures.ColorUtils(new IllegalStateException(sb.toString()));
        }
    }

    final ListenableFuture<Void> ColorUtilsCompanion(List<Surface> list, SessionConfig sessionConfig, CameraDevice cameraDevice) {
        synchronized (this.Messages_gKt) {
            int i = AnonymousClass3.FlutterError[this.ToggleMessage.ordinal()];
            if (i != 1 && i != 2) {
                if (i == 3) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0.clear();
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        this.WakelockPlusApiCompanionExternalSyntheticLambda0.put(this.IsEnabledMessageCompanion.get(i2), list.get(i2));
                    }
                    ArrayList arrayList = new ArrayList(new HashSet(list));
                    this.ToggleMessage = State.OPENING;
                    Logger.ColorUtilsCompanion();
                    SynchronizedCaptureSession.StateCallback stateCallbackIsEnabledMessageCompanion = SynchronizedCaptureSessionStateCallbacks.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2, new SynchronizedCaptureSessionStateCallbacks.Adapter(sessionConfig.IsEnabledMessageCompanion));
                    CameraEventCallbacks cameraEventCallbacks = (CameraEventCallbacks) new Camera2ImplConfig(sessionConfig.IsEnabledMessage.FlutterError).ToggleMessage.IsEnabledMessageCompanion(Camera2ImplConfig.ColorUtilsCompanion, CameraEventCallbacks.ColorUtils());
                    this.ColorUtilsCompanion = cameraEventCallbacks;
                    CameraEventCallbacks.ComboCameraEventCallback comboCameraEventCallback = new CameraEventCallbacks.ComboCameraEventCallback(Collections.unmodifiableList(new ArrayList(cameraEventCallbacks.IsEnabledMessage)));
                    ArrayList arrayList2 = new ArrayList();
                    for (CameraEventCallback cameraEventCallback : comboCameraEventCallback.IsEnabledMessage) {
                    }
                    CaptureConfig.Builder builderIsEnabledMessage = CaptureConfig.Builder.IsEnabledMessage(sessionConfig.IsEnabledMessage);
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        builderIsEnabledMessage.IsEnabledMessageCompanion(((CaptureConfig) it.next()).FlutterError);
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(new OutputConfigurationCompat((Surface) it2.next()));
                    }
                    SessionConfigurationCompat sessionConfigurationCompatFlutterError = this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage.FlutterError(0, arrayList3, stateCallbackIsEnabledMessageCompanion);
                    try {
                        CaptureRequest captureRequestIsEnabledMessage = Camera2CaptureRequestBuilder.IsEnabledMessage(builderIsEnabledMessage.FlutterError(), cameraDevice);
                        if (captureRequestIsEnabledMessage != null) {
                            sessionConfigurationCompatFlutterError.ColorUtils(captureRequestIsEnabledMessage);
                        }
                        return this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage.IsEnabledMessageCompanion(cameraDevice, sessionConfigurationCompatFlutterError, this.IsEnabledMessageCompanion);
                    } catch (CameraAccessException e) {
                        return Futures.ColorUtils(e);
                    }
                }
                if (i != 5) {
                    StringBuilder sb = new StringBuilder("openCaptureSession() not execute in state: ");
                    sb.append(this.ToggleMessage);
                    return Futures.ColorUtils(new CancellationException(sb.toString()));
                }
            }
            StringBuilder sb2 = new StringBuilder("openCaptureSession() should not be possible in state: ");
            sb2.append(this.ToggleMessage);
            return Futures.ColorUtils(new IllegalStateException(sb2.toString()));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0049 A[Catch: all -> 0x009e, TryCatch #1 {, blocks: (B:4:0x0003, B:5:0x000d, B:7:0x0012, B:10:0x0018, B:13:0x0021, B:12:0x001c, B:14:0x0026, B:16:0x0049, B:17:0x004d, B:19:0x0051, B:20:0x005c, B:23:0x0060, B:24:0x007c, B:25:0x0081, B:26:0x0096), top: B:35:0x0003, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0051 A[Catch: all -> 0x009e, TryCatch #1 {, blocks: (B:4:0x0003, B:5:0x000d, B:7:0x0012, B:10:0x0018, B:13:0x0021, B:12:0x001c, B:14:0x0026, B:16:0x0049, B:17:0x004d, B:19:0x0051, B:20:0x005c, B:23:0x0060, B:24:0x007c, B:25:0x0081, B:26:0x0096), top: B:35:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final com.google.common.util.concurrent.ListenableFuture<java.lang.Void> IsEnabledMessageCompanion(boolean r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.Messages_gKt
            monitor-enter(r0)
            int[] r1 = androidx.camera.camera2.internal.CaptureSession.AnonymousClass3.FlutterError     // Catch: java.lang.Throwable -> L9e
            androidx.camera.camera2.internal.CaptureSession$State r2 = r3.ToggleMessage     // Catch: java.lang.Throwable -> L9e
            int r2 = r2.ordinal()     // Catch: java.lang.Throwable -> L9e
            r1 = r1[r2]     // Catch: java.lang.Throwable -> L9e
            switch(r1) {
                case 1: goto L81;
                case 2: goto L7c;
                case 3: goto L60;
                case 4: goto L26;
                case 5: goto L12;
                case 6: goto L12;
                case 7: goto L4d;
                default: goto L10;
            }     // Catch: java.lang.Throwable -> L9e
        L10:
            goto L97
        L12:
            androidx.camera.camera2.internal.SynchronizedCaptureSession r1 = r3.WakelockPlusApiCompanion     // Catch: java.lang.Throwable -> L9e
            if (r1 == 0) goto L26
            if (r4 == 0) goto L21
            r1.ColorUtils()     // Catch: android.hardware.camera2.CameraAccessException -> L1c java.lang.Throwable -> L9e
            goto L21
        L1c:
            java.lang.String r4 = "CaptureSession"
            androidx.camera.core.Logger.IsEnabledMessage(r4)     // Catch: java.lang.Throwable -> L9e
        L21:
            androidx.camera.camera2.internal.SynchronizedCaptureSession r4 = r3.WakelockPlusApiCompanion     // Catch: java.lang.Throwable -> L9e
            r4.ColorUtilsCompanion()     // Catch: java.lang.Throwable -> L9e
        L26:
            androidx.camera.camera2.internal.CaptureSession$State r4 = androidx.camera.camera2.internal.CaptureSession.State.RELEASING     // Catch: java.lang.Throwable -> L9e
            r3.ToggleMessage = r4     // Catch: java.lang.Throwable -> L9e
            androidx.camera.camera2.internal.SynchronizedCaptureSessionOpener r4 = r3.WakelockPlusApiCompanionExternalSyntheticLambda1     // Catch: java.lang.Throwable -> L9e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9e
            java.lang.String r2 = "The Opener shouldn't null in state:"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L9e
            androidx.camera.camera2.internal.CaptureSession$State r2 = r3.ToggleMessage     // Catch: java.lang.Throwable -> L9e
            r1.append(r2)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L9e
            androidx.core.util.Preconditions.IsEnabledMessageCompanion(r4, r1)     // Catch: java.lang.Throwable -> L9e
            androidx.camera.camera2.internal.SynchronizedCaptureSessionOpener r4 = r3.WakelockPlusApiCompanionExternalSyntheticLambda1     // Catch: java.lang.Throwable -> L9e
            androidx.camera.camera2.internal.SynchronizedCaptureSessionOpener$OpenerImpl r4 = r4.IsEnabledMessage     // Catch: java.lang.Throwable -> L9e
            boolean r4 = r4.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> L9e
            if (r4 == 0) goto L4d
            r3.IsEnabledMessage()     // Catch: java.lang.Throwable -> L9e
            goto L97
        L4d:
            com.google.common.util.concurrent.ListenableFuture<java.lang.Void> r4 = r3.IsEnabledMessage     // Catch: java.lang.Throwable -> L9e
            if (r4 != 0) goto L5c
            androidx.camera.camera2.internal.CaptureSession$$ExternalSyntheticLambda1 r4 = new androidx.camera.camera2.internal.CaptureSession$$ExternalSyntheticLambda1     // Catch: java.lang.Throwable -> L9e
            r4.<init>()     // Catch: java.lang.Throwable -> L9e
            com.google.common.util.concurrent.ListenableFuture r4 = androidx.concurrent.futures.CallbackToFutureAdapter.FlutterError(r4)     // Catch: java.lang.Throwable -> L9e
            r3.IsEnabledMessage = r4     // Catch: java.lang.Throwable -> L9e
        L5c:
            com.google.common.util.concurrent.ListenableFuture<java.lang.Void> r4 = r3.IsEnabledMessage     // Catch: java.lang.Throwable -> L9e
            monitor-exit(r0)
            return r4
        L60:
            androidx.camera.camera2.internal.SynchronizedCaptureSessionOpener r4 = r3.WakelockPlusApiCompanionExternalSyntheticLambda1     // Catch: java.lang.Throwable -> L9e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9e
            java.lang.String r2 = "The Opener shouldn't null in state:"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L9e
            androidx.camera.camera2.internal.CaptureSession$State r2 = r3.ToggleMessage     // Catch: java.lang.Throwable -> L9e
            r1.append(r2)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L9e
            androidx.core.util.Preconditions.IsEnabledMessageCompanion(r4, r1)     // Catch: java.lang.Throwable -> L9e
            androidx.camera.camera2.internal.SynchronizedCaptureSessionOpener r4 = r3.WakelockPlusApiCompanionExternalSyntheticLambda1     // Catch: java.lang.Throwable -> L9e
            androidx.camera.camera2.internal.SynchronizedCaptureSessionOpener$OpenerImpl r4 = r4.IsEnabledMessage     // Catch: java.lang.Throwable -> L9e
            r4.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> L9e
        L7c:
            androidx.camera.camera2.internal.CaptureSession$State r4 = androidx.camera.camera2.internal.CaptureSession.State.RELEASED     // Catch: java.lang.Throwable -> L9e
            r3.ToggleMessage = r4     // Catch: java.lang.Throwable -> L9e
            goto L97
        L81:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L9e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9e
            java.lang.String r2 = "release() should not be possible in state: "
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L9e
            androidx.camera.camera2.internal.CaptureSession$State r2 = r3.ToggleMessage     // Catch: java.lang.Throwable -> L9e
            r1.append(r2)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L9e
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L9e
            throw r4     // Catch: java.lang.Throwable -> L9e
        L97:
            monitor-exit(r0)
            r4 = 0
            com.google.common.util.concurrent.ListenableFuture r4 = androidx.camera.core.impl.utils.futures.Futures.ColorUtilsCompanion(r4)
            return r4
        L9e:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.CaptureSession.IsEnabledMessageCompanion(boolean):com.google.common.util.concurrent.ListenableFuture");
    }

    final /* synthetic */ Object IsEnabledMessageCompanion(CallbackToFutureAdapter.Completer completer) throws Exception {
        String string;
        synchronized (this.Messages_gKt) {
            Preconditions.IsEnabledMessage(this.FlutterError == null, "Release completer expected to be null");
            this.FlutterError = completer;
            StringBuilder sb = new StringBuilder("Release[session=");
            sb.append(this);
            sb.append("]");
            string = sb.toString();
        }
        return string;
    }

    final void ColorUtilsCompanion(List<CaptureConfig> list) {
        synchronized (this.Messages_gKt) {
            switch (AnonymousClass3.FlutterError[this.ToggleMessage.ordinal()]) {
                case 1:
                    StringBuilder sb = new StringBuilder("issueCaptureRequests() should not be possible in state: ");
                    sb.append(this.ToggleMessage);
                    throw new IllegalStateException(sb.toString());
                case 2:
                case 3:
                case 4:
                    this.ArtificialStackFrames.addAll(list);
                    break;
                case 5:
                    this.ArtificialStackFrames.addAll(list);
                    FlutterError();
                    break;
                case 6:
                case 7:
                case 8:
                    throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
            }
        }
    }

    final List<CaptureConfig> ColorUtils() {
        List<CaptureConfig> listUnmodifiableList;
        synchronized (this.Messages_gKt) {
            listUnmodifiableList = Collections.unmodifiableList(this.ArtificialStackFrames);
        }
        return listUnmodifiableList;
    }

    final void IsEnabledMessage() {
        if (this.ToggleMessage == State.RELEASED) {
            Logger.ColorUtilsCompanion();
            return;
        }
        this.ToggleMessage = State.RELEASED;
        this.WakelockPlusApiCompanion = null;
        CallbackToFutureAdapter.Completer<Void> completer = this.FlutterError;
        if (completer != null) {
            completer.FlutterError((Void) null);
            this.FlutterError = null;
        }
    }

    final void WakelockPlusApi() {
        if (this.ToggleMessageCompanion == null) {
            Logger.ColorUtilsCompanion();
            return;
        }
        CaptureConfig captureConfig = this.ToggleMessageCompanion.IsEnabledMessage;
        if (Collections.unmodifiableList(captureConfig.ColorUtilsCompanion).isEmpty()) {
            Logger.ColorUtilsCompanion();
            try {
                this.WakelockPlusApiCompanion.Messages_gKt();
                return;
            } catch (CameraAccessException e) {
                e.getMessage();
                Logger.FlutterError();
                Thread.dumpStack();
                return;
            }
        }
        try {
            Logger.ColorUtilsCompanion();
            CaptureConfig.Builder builderIsEnabledMessage = CaptureConfig.Builder.IsEnabledMessage(captureConfig);
            CameraEventCallbacks.ComboCameraEventCallback comboCameraEventCallback = new CameraEventCallbacks.ComboCameraEventCallback(Collections.unmodifiableList(new ArrayList(this.ColorUtilsCompanion.IsEnabledMessage)));
            ArrayList arrayList = new ArrayList();
            for (CameraEventCallback cameraEventCallback : comboCameraEventCallback.IsEnabledMessage) {
            }
            MutableOptionsBundle mutableOptionsBundleColorUtils = MutableOptionsBundle.ColorUtils();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Config config = ((CaptureConfig) it.next()).FlutterError;
                for (Config.Option<?> option : config.Messages_gKt()) {
                    Object objIsEnabledMessageCompanion = config.IsEnabledMessageCompanion(option, (Object) null);
                    if (mutableOptionsBundleColorUtils.ColorUtils(option)) {
                        if (!Objects.equals(mutableOptionsBundleColorUtils.IsEnabledMessageCompanion(option, (Object) null), objIsEnabledMessageCompanion)) {
                            option.IsEnabledMessage();
                            Logger.ColorUtilsCompanion();
                        }
                    } else {
                        mutableOptionsBundleColorUtils.FlutterError(option, objIsEnabledMessageCompanion);
                    }
                }
            }
            this.ColorUtils = mutableOptionsBundleColorUtils;
            builderIsEnabledMessage.IsEnabledMessageCompanion(this.ColorUtils);
            CaptureRequest captureRequestIsEnabledMessageCompanion = Camera2CaptureRequestBuilder.IsEnabledMessageCompanion(builderIsEnabledMessage.FlutterError(), this.WakelockPlusApiCompanion.IsEnabledMessage(), this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            if (captureRequestIsEnabledMessageCompanion == null) {
                Logger.ColorUtilsCompanion();
                return;
            }
            List<CameraCaptureCallback> list = captureConfig.ColorUtils;
            CameraCaptureSession.CaptureCallback[] captureCallbackArr = {this.WakelockPlusApiCodec};
            ArrayList arrayList2 = new ArrayList(list.size() + 1);
            Iterator<CameraCaptureCallback> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(CaptureCallbackConverter.IsEnabledMessage(it2.next()));
            }
            Collections.addAll(arrayList2, captureCallbackArr);
            this.WakelockPlusApiCompanion.ColorUtils(captureRequestIsEnabledMessageCompanion, Camera2CaptureCallbacks.FlutterError(arrayList2));
        } catch (CameraAccessException e2) {
            e2.getMessage();
            Logger.FlutterError();
            Thread.dumpStack();
        }
    }

    final void FlutterError() {
        if (this.ArtificialStackFrames.isEmpty()) {
            return;
        }
        try {
            IsEnabledMessageCompanion(this.ArtificialStackFrames);
        } finally {
            this.ArtificialStackFrames.clear();
        }
    }

    final void IsEnabledMessageCompanion(List<CaptureConfig> list) {
        if (list.isEmpty()) {
            return;
        }
        try {
            CameraBurstCaptureCallback cameraBurstCaptureCallback = new CameraBurstCaptureCallback();
            ArrayList arrayList = new ArrayList();
            Logger.ColorUtilsCompanion();
            boolean z = false;
            for (CaptureConfig captureConfig : list) {
                if (Collections.unmodifiableList(captureConfig.ColorUtilsCompanion).isEmpty()) {
                    Logger.ColorUtilsCompanion();
                } else {
                    Iterator it = Collections.unmodifiableList(captureConfig.ColorUtilsCompanion).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!this.WakelockPlusApiCompanionExternalSyntheticLambda0.containsKey((DeferrableSurface) it.next())) {
                                Logger.ColorUtilsCompanion();
                                break;
                            }
                        } else {
                            if (captureConfig.WakelockPlusApiCompanion == 2) {
                                z = true;
                            }
                            CaptureConfig.Builder builderIsEnabledMessage = CaptureConfig.Builder.IsEnabledMessage(captureConfig);
                            if (this.ToggleMessageCompanion != null) {
                                builderIsEnabledMessage.IsEnabledMessageCompanion(this.ToggleMessageCompanion.IsEnabledMessage.FlutterError);
                            }
                            builderIsEnabledMessage.IsEnabledMessageCompanion(this.ColorUtils);
                            builderIsEnabledMessage.IsEnabledMessageCompanion(captureConfig.FlutterError);
                            CaptureRequest captureRequestIsEnabledMessageCompanion = Camera2CaptureRequestBuilder.IsEnabledMessageCompanion(builderIsEnabledMessage.FlutterError(), this.WakelockPlusApiCompanion.IsEnabledMessage(), this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                            if (captureRequestIsEnabledMessageCompanion == null) {
                                Logger.ColorUtilsCompanion();
                                return;
                            }
                            ArrayList arrayList2 = new ArrayList();
                            Iterator<CameraCaptureCallback> it2 = captureConfig.ColorUtils.iterator();
                            while (it2.hasNext()) {
                                CaptureCallbackConverter.ColorUtilsCompanion(it2.next(), arrayList2);
                            }
                            List<CameraCaptureSession.CaptureCallback> list2 = cameraBurstCaptureCallback.ColorUtils.get(captureRequestIsEnabledMessageCompanion);
                            if (list2 != null) {
                                ArrayList arrayList3 = new ArrayList(arrayList2.size() + list2.size());
                                arrayList3.addAll(arrayList2);
                                arrayList3.addAll(list2);
                                cameraBurstCaptureCallback.ColorUtils.put(captureRequestIsEnabledMessageCompanion, arrayList3);
                            } else {
                                cameraBurstCaptureCallback.ColorUtils.put(captureRequestIsEnabledMessageCompanion, arrayList2);
                            }
                            arrayList.add(captureRequestIsEnabledMessageCompanion);
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                if (this.WakelockPlusApi.IsEnabledMessage && z) {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        int iIntValue = ((Integer) ((CaptureRequest) it3.next()).get(CaptureRequest.CONTROL_AE_MODE)).intValue();
                        if (iIntValue == 2 || iIntValue == 3) {
                            this.WakelockPlusApiCompanion.Messages_gKt();
                            cameraBurstCaptureCallback.IsEnabledMessageCompanion = new CameraBurstCaptureCallback.CaptureSequenceCallback() { // from class: androidx.camera.camera2.internal.CaptureSession$$ExternalSyntheticLambda2
                                @Override // androidx.camera.camera2.internal.CameraBurstCaptureCallback.CaptureSequenceCallback
                                public final void IsEnabledMessage() {
                                    CaptureSession captureSession = this.IsEnabledMessageCompanion;
                                    synchronized (captureSession.Messages_gKt) {
                                        if (captureSession.ToggleMessage == CaptureSession.State.OPENED) {
                                            captureSession.WakelockPlusApi();
                                        }
                                    }
                                }
                            };
                            break;
                        }
                    }
                }
                this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(arrayList, cameraBurstCaptureCallback);
                return;
            }
            Logger.ColorUtilsCompanion();
        } catch (CameraAccessException e) {
            e.getMessage();
            Logger.FlutterError();
            Thread.dumpStack();
        }
    }

    final void IsEnabledMessageCompanion() {
        if (this.ArtificialStackFrames.isEmpty()) {
            return;
        }
        Iterator<CaptureConfig> it = this.ArtificialStackFrames.iterator();
        while (it.hasNext()) {
            Iterator<CameraCaptureCallback> it2 = it.next().ColorUtils.iterator();
            while (it2.hasNext()) {
                it2.next().IsEnabledMessage();
            }
        }
        this.ArtificialStackFrames.clear();
    }

    final class StateCallback extends SynchronizedCaptureSession.StateCallback {
        StateCallback() {
        }

        @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
        public final void ColorUtilsCompanion(SynchronizedCaptureSession synchronizedCaptureSession) {
            synchronized (CaptureSession.this.Messages_gKt) {
                switch (AnonymousClass3.FlutterError[CaptureSession.this.ToggleMessage.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 5:
                    case 8:
                        StringBuilder sb = new StringBuilder("onConfigured() should not be possible in state: ");
                        sb.append(CaptureSession.this.ToggleMessage);
                        throw new IllegalStateException(sb.toString());
                    case 4:
                        CaptureSession.this.ToggleMessage = State.OPENED;
                        CaptureSession.this.WakelockPlusApiCompanion = synchronizedCaptureSession;
                        if (CaptureSession.this.ToggleMessageCompanion != null) {
                            CameraEventCallbacks.ComboCameraEventCallback comboCameraEventCallback = new CameraEventCallbacks.ComboCameraEventCallback(Collections.unmodifiableList(new ArrayList(CaptureSession.this.ColorUtilsCompanion.IsEnabledMessage)));
                            ArrayList arrayList = new ArrayList();
                            for (CameraEventCallback cameraEventCallback : comboCameraEventCallback.IsEnabledMessage) {
                            }
                            if (!arrayList.isEmpty()) {
                                CaptureSession captureSession = CaptureSession.this;
                                captureSession.IsEnabledMessageCompanion(captureSession.IsEnabledMessage(arrayList));
                            }
                        }
                        Logger.ColorUtilsCompanion();
                        CaptureSession.this.WakelockPlusApi();
                        CaptureSession.this.FlutterError();
                        break;
                    case 6:
                        CaptureSession.this.WakelockPlusApiCompanion = synchronizedCaptureSession;
                        break;
                    case 7:
                        synchronizedCaptureSession.ColorUtilsCompanion();
                        break;
                }
                State state = CaptureSession.this.ToggleMessage;
                Logger.ColorUtilsCompanion();
            }
        }

        @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
        public final void ColorUtils(SynchronizedCaptureSession synchronizedCaptureSession) {
            synchronized (CaptureSession.this.Messages_gKt) {
                if (AnonymousClass3.FlutterError[CaptureSession.this.ToggleMessage.ordinal()] == 1) {
                    StringBuilder sb = new StringBuilder("onReady() should not be possible in state: ");
                    sb.append(CaptureSession.this.ToggleMessage);
                    throw new IllegalStateException(sb.toString());
                }
                State state = CaptureSession.this.ToggleMessage;
                Logger.ColorUtilsCompanion();
            }
        }

        @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
        public final void IsEnabledMessageCompanion(SynchronizedCaptureSession synchronizedCaptureSession) {
            synchronized (CaptureSession.this.Messages_gKt) {
                if (CaptureSession.this.ToggleMessage == State.UNINITIALIZED) {
                    StringBuilder sb = new StringBuilder("onSessionFinished() should not be possible in state: ");
                    sb.append(CaptureSession.this.ToggleMessage);
                    throw new IllegalStateException(sb.toString());
                }
                Logger.ColorUtilsCompanion();
                CaptureSession.this.IsEnabledMessage();
            }
        }

        @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
        public final void IsEnabledMessage(SynchronizedCaptureSession synchronizedCaptureSession) {
            synchronized (CaptureSession.this.Messages_gKt) {
                switch (AnonymousClass3.FlutterError[CaptureSession.this.ToggleMessage.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 5:
                    case 8:
                        StringBuilder sb = new StringBuilder("onConfigureFailed() should not be possible in state: ");
                        sb.append(CaptureSession.this.ToggleMessage);
                        throw new IllegalStateException(sb.toString());
                    case 4:
                    case 6:
                    case 7:
                        CaptureSession.this.IsEnabledMessage();
                        break;
                }
                State state = CaptureSession.this.ToggleMessage;
                Logger.FlutterError();
            }
        }
    }

    final List<CaptureConfig> IsEnabledMessage(List<CaptureConfig> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<CaptureConfig> it = list.iterator();
        while (it.hasNext()) {
            CaptureConfig.Builder builderIsEnabledMessage = CaptureConfig.Builder.IsEnabledMessage(it.next());
            builderIsEnabledMessage.FlutterError = 1;
            Iterator it2 = Collections.unmodifiableList(this.ToggleMessageCompanion.IsEnabledMessage.ColorUtilsCompanion).iterator();
            while (it2.hasNext()) {
                builderIsEnabledMessage.IsEnabledMessageCompanion.add((DeferrableSurface) it2.next());
            }
            arrayList.add(builderIsEnabledMessage.FlutterError());
        }
        return arrayList;
    }
}
