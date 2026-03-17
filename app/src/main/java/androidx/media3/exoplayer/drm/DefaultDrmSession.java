package androidx.media3.exoplayer.drm;

import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.C;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.CopyOnWriteMultiset;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.CryptoConfig;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.ExoMediaDrm;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes6.dex */
class DefaultDrmSession implements DrmSession {
    private DrmSession.DrmSessionException ArtificialStackFrames;
    public final List<DrmInitData.SchemeData> ColorUtils;
    int ColorUtilsCompanion;
    private int CoroutineDebuggingKt;
    final int FlutterError;
    private final Looper ICustomTabsCallback;
    private final ProvisioningManager ICustomTabsCallbackDefault;
    private final ResponseHandler ICustomTabsCallbackStub;
    private HandlerThread ICustomTabsCallbackStubProxy;
    private final ReferenceCountListener ICustomTabsCallback_Parcel;
    private RequestHandler ICustomTabsService;
    private final UUID ICustomTabsServiceDefault;
    byte[] IsEnabledMessage;
    private final MediaDrmCallback IsEnabledMessageCompanion;
    private ExoMediaDrm.ProvisionRequest Messages_gKt;
    private final CopyOnWriteMultiset<DrmSessionEventListener.EventDispatcher> ToggleMessage;
    private final boolean ToggleMessageCompanion;
    private CryptoConfig WakelockPlusApi;
    private byte[] WakelockPlusApiCodec;
    private ExoMediaDrm.KeyRequest WakelockPlusApiCompanion;
    private final ExoMediaDrm WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final HashMap<String, String> WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final LoadErrorHandlingPolicy WakelockPlusApiCompanioncodec2;
    private final PlayerId _BOUNDARY;
    private final boolean _CREATION;

    public interface ProvisioningManager {
        void ColorUtils(Exception exc, boolean z);

        void IsEnabledMessageCompanion();

        void IsEnabledMessageCompanion(DefaultDrmSession defaultDrmSession);
    }

    public interface ReferenceCountListener {
        void ColorUtils(DefaultDrmSession defaultDrmSession);

        void IsEnabledMessage(DefaultDrmSession defaultDrmSession, int i);
    }

    static /* synthetic */ void ColorUtils(DefaultDrmSession defaultDrmSession, Object obj, Object obj2) {
        if (obj == defaultDrmSession.Messages_gKt) {
            int i = defaultDrmSession.ColorUtilsCompanion;
            if (i == 2 || i == 3 || i == 4) {
                defaultDrmSession.Messages_gKt = null;
                if (obj2 instanceof Exception) {
                    defaultDrmSession.ICustomTabsCallbackDefault.ColorUtils((Exception) obj2, false);
                    return;
                }
                try {
                    defaultDrmSession.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils((byte[]) obj2);
                    defaultDrmSession.ICustomTabsCallbackDefault.IsEnabledMessageCompanion();
                } catch (Exception e) {
                    defaultDrmSession.ICustomTabsCallbackDefault.ColorUtils(e, true);
                }
            }
        }
    }

    static /* synthetic */ void IsEnabledMessage(DefaultDrmSession defaultDrmSession, Object obj, Object obj2) {
        if (obj == defaultDrmSession.WakelockPlusApiCompanion) {
            int i = defaultDrmSession.ColorUtilsCompanion;
            if (i == 3 || i == 4) {
                defaultDrmSession.WakelockPlusApiCompanion = null;
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    defaultDrmSession.ColorUtilsCompanion((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] bArr = (byte[]) obj2;
                    if (defaultDrmSession.FlutterError == 3) {
                        defaultDrmSession.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage((byte[]) Util.ColorUtilsCompanion(defaultDrmSession.WakelockPlusApiCodec), bArr);
                        defaultDrmSession.IsEnabledMessageCompanion(new Consumer() { // from class: androidx.media3.exoplayer.drm.DefaultDrmSession$$ExternalSyntheticLambda3
                            @Override // androidx.media3.common.util.Consumer
                            public final void FlutterError(Object obj3) {
                                ((DrmSessionEventListener.EventDispatcher) obj3).ColorUtils();
                            }
                        });
                        return;
                    }
                    byte[] bArrIsEnabledMessage = defaultDrmSession.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(defaultDrmSession.IsEnabledMessage, bArr);
                    int i2 = defaultDrmSession.FlutterError;
                    if ((i2 == 2 || (i2 == 0 && defaultDrmSession.WakelockPlusApiCodec != null)) && bArrIsEnabledMessage != null && bArrIsEnabledMessage.length != 0) {
                        defaultDrmSession.WakelockPlusApiCodec = bArrIsEnabledMessage;
                    }
                    defaultDrmSession.ColorUtilsCompanion = 4;
                    defaultDrmSession.IsEnabledMessageCompanion(new Consumer() { // from class: androidx.media3.exoplayer.drm.DefaultDrmSession$$ExternalSyntheticLambda4
                        @Override // androidx.media3.common.util.Consumer
                        public final void FlutterError(Object obj3) {
                            ((DrmSessionEventListener.EventDispatcher) obj3).ColorUtilsCompanion();
                        }
                    });
                } catch (Exception | NoSuchMethodError e) {
                    defaultDrmSession.ColorUtilsCompanion(e, true);
                }
            }
        }
    }

    public static final class UnexpectedDrmSessionException extends IOException {
        public UnexpectedDrmSessionException(Throwable th) {
            super(th);
        }
    }

    public DefaultDrmSession(UUID uuid, ExoMediaDrm exoMediaDrm, ProvisioningManager provisioningManager, ReferenceCountListener referenceCountListener, List<DrmInitData.SchemeData> list, int i, boolean z, boolean z2, byte[] bArr, HashMap<String, String> map, MediaDrmCallback mediaDrmCallback, Looper looper, LoadErrorHandlingPolicy loadErrorHandlingPolicy, PlayerId playerId) {
        if (i == 1 || i == 3) {
            Assertions.FlutterError(bArr);
        }
        this.ICustomTabsServiceDefault = uuid;
        this.ICustomTabsCallbackDefault = provisioningManager;
        this.ICustomTabsCallback_Parcel = referenceCountListener;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = exoMediaDrm;
        this.FlutterError = i;
        this._CREATION = z;
        this.ToggleMessageCompanion = z2;
        if (bArr != null) {
            this.WakelockPlusApiCodec = bArr;
            this.ColorUtils = null;
        } else {
            this.ColorUtils = Collections.unmodifiableList((List) Assertions.FlutterError(list));
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = map;
        this.IsEnabledMessageCompanion = mediaDrmCallback;
        this.ToggleMessage = new CopyOnWriteMultiset<>();
        this.WakelockPlusApiCompanioncodec2 = loadErrorHandlingPolicy;
        this._BOUNDARY = playerId;
        this.ColorUtilsCompanion = 2;
        this.ICustomTabsCallback = looper;
        this.ICustomTabsCallbackStub = new ResponseHandler(looper);
    }

    final void Messages_gKt() {
        this.Messages_gKt = this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils();
        ((RequestHandler) Util.ColorUtilsCompanion(this.ICustomTabsService)).obtainMessage(1, new RequestTask(LoadEventInfo.IsEnabledMessage(), true, SystemClock.elapsedRealtime(), Assertions.FlutterError(this.Messages_gKt))).sendToTarget();
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final int ToggleMessage() {
        IsEnabledMessage();
        return this.ColorUtilsCompanion;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final boolean WakelockPlusApiCompanion() {
        IsEnabledMessage();
        return this._CREATION;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final DrmSession.DrmSessionException ColorUtils() {
        IsEnabledMessage();
        if (this.ColorUtilsCompanion == 1) {
            return this.ArtificialStackFrames;
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final UUID WakelockPlusApi() {
        IsEnabledMessage();
        return this.ICustomTabsServiceDefault;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final CryptoConfig IsEnabledMessageCompanion() {
        IsEnabledMessage();
        return this.WakelockPlusApi;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final Map<String, String> ToggleMessageCompanion() {
        IsEnabledMessage();
        byte[] bArr = this.IsEnabledMessage;
        if (bArr == null) {
            return null;
        }
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final byte[] ColorUtilsCompanion() {
        IsEnabledMessage();
        return this.WakelockPlusApiCodec;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final boolean FlutterError(String str) {
        IsEnabledMessage();
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils((byte[]) Assertions.IsEnabledMessageCompanion(this.IsEnabledMessage), str);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final void FlutterError(DrmSessionEventListener.EventDispatcher eventDispatcher) {
        int i;
        IsEnabledMessage();
        if (this.CoroutineDebuggingKt < 0) {
            StringBuilder sb = new StringBuilder("Session reference count less than zero: ");
            sb.append(this.CoroutineDebuggingKt);
            Log.FlutterError("DefaultDrmSession", sb.toString());
            this.CoroutineDebuggingKt = 0;
        }
        if (eventDispatcher != null) {
            CopyOnWriteMultiset<DrmSessionEventListener.EventDispatcher> copyOnWriteMultiset = this.ToggleMessage;
            synchronized (copyOnWriteMultiset.ColorUtils) {
                ArrayList arrayList = new ArrayList(copyOnWriteMultiset.IsEnabledMessageCompanion);
                arrayList.add(eventDispatcher);
                copyOnWriteMultiset.IsEnabledMessageCompanion = Collections.unmodifiableList(arrayList);
                Integer num = copyOnWriteMultiset.IsEnabledMessage.get(eventDispatcher);
                if (num == null) {
                    HashSet hashSet = new HashSet(copyOnWriteMultiset.ColorUtilsCompanion);
                    hashSet.add(eventDispatcher);
                    copyOnWriteMultiset.ColorUtilsCompanion = Collections.unmodifiableSet(hashSet);
                }
                copyOnWriteMultiset.IsEnabledMessage.put(eventDispatcher, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
            }
        }
        int i2 = this.CoroutineDebuggingKt + 1;
        this.CoroutineDebuggingKt = i2;
        if (i2 == 1) {
            Assertions.FlutterError(this.ColorUtilsCompanion == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.ICustomTabsCallbackStubProxy = handlerThread;
            handlerThread.start();
            this.ICustomTabsService = new RequestHandler(this.ICustomTabsCallbackStubProxy.getLooper());
            if (FlutterError()) {
                IsEnabledMessageCompanion(true);
            }
        } else if (eventDispatcher != null && (((i = this.ColorUtilsCompanion) == 3 || i == 4) && this.ToggleMessage.FlutterError(eventDispatcher) == 1)) {
            eventDispatcher.ColorUtils(this.ColorUtilsCompanion);
        }
        this.ICustomTabsCallback_Parcel.ColorUtils(this);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final void IsEnabledMessageCompanion(DrmSessionEventListener.EventDispatcher eventDispatcher) {
        IsEnabledMessage();
        int i = this.CoroutineDebuggingKt;
        if (i <= 0) {
            Log.FlutterError("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.CoroutineDebuggingKt = i2;
        if (i2 == 0) {
            this.ColorUtilsCompanion = 0;
            ((ResponseHandler) Util.ColorUtilsCompanion(this.ICustomTabsCallbackStub)).removeCallbacksAndMessages(null);
            RequestHandler requestHandler = (RequestHandler) Util.ColorUtilsCompanion(this.ICustomTabsService);
            synchronized (requestHandler) {
                requestHandler.removeCallbacksAndMessages(null);
                requestHandler.ColorUtils = true;
            }
            this.ICustomTabsService = null;
            ((HandlerThread) Util.ColorUtilsCompanion(this.ICustomTabsCallbackStubProxy)).quit();
            this.ICustomTabsCallbackStubProxy = null;
            this.WakelockPlusApi = null;
            this.ArtificialStackFrames = null;
            this.WakelockPlusApiCompanion = null;
            this.Messages_gKt = null;
            byte[] bArr = this.IsEnabledMessage;
            if (bArr != null) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError(bArr);
                this.IsEnabledMessage = null;
            }
        }
        if (eventDispatcher != null) {
            CopyOnWriteMultiset<DrmSessionEventListener.EventDispatcher> copyOnWriteMultiset = this.ToggleMessage;
            synchronized (copyOnWriteMultiset.ColorUtils) {
                Integer num = copyOnWriteMultiset.IsEnabledMessage.get(eventDispatcher);
                if (num != null) {
                    ArrayList arrayList = new ArrayList(copyOnWriteMultiset.IsEnabledMessageCompanion);
                    arrayList.remove(eventDispatcher);
                    copyOnWriteMultiset.IsEnabledMessageCompanion = Collections.unmodifiableList(arrayList);
                    if (num.intValue() == 1) {
                        copyOnWriteMultiset.IsEnabledMessage.remove(eventDispatcher);
                        HashSet hashSet = new HashSet(copyOnWriteMultiset.ColorUtilsCompanion);
                        hashSet.remove(eventDispatcher);
                        copyOnWriteMultiset.ColorUtilsCompanion = Collections.unmodifiableSet(hashSet);
                    } else {
                        copyOnWriteMultiset.IsEnabledMessage.put(eventDispatcher, Integer.valueOf(num.intValue() - 1));
                    }
                }
            }
            if (this.ToggleMessage.FlutterError(eventDispatcher) == 0) {
                eventDispatcher.IsEnabledMessageCompanion();
            }
        }
        this.ICustomTabsCallback_Parcel.IsEnabledMessage(this, this.CoroutineDebuggingKt);
    }

    @RequiresNonNull
    final void IsEnabledMessageCompanion(boolean z) {
        long jMin;
        if (this.ToggleMessageCompanion) {
            return;
        }
        byte[] bArr = (byte[]) Util.ColorUtilsCompanion(this.IsEnabledMessage);
        int i = this.FlutterError;
        if (i != 0 && i != 1) {
            if (i == 2) {
                if (this.WakelockPlusApiCodec == null || WakelockPlusApiCompanioncodec2()) {
                    IsEnabledMessage(bArr, 2, z);
                    return;
                }
                return;
            }
            if (i == 3) {
                Assertions.FlutterError(this.WakelockPlusApiCodec);
                Assertions.FlutterError(this.IsEnabledMessage);
                IsEnabledMessage(this.WakelockPlusApiCodec, 3, z);
                return;
            }
            return;
        }
        if (this.WakelockPlusApiCodec == null) {
            IsEnabledMessage(bArr, 1, z);
            return;
        }
        if (this.ColorUtilsCompanion == 4 || WakelockPlusApiCompanioncodec2()) {
            if (C.FlutterError.equals(this.ICustomTabsServiceDefault)) {
                Pair pair = (Pair) Assertions.FlutterError(WidevineUtil.IsEnabledMessage(this));
                jMin = Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
            } else {
                jMin = Long.MAX_VALUE;
            }
            if (this.FlutterError == 0 && jMin <= 60) {
                StringBuilder sb = new StringBuilder("Offline license has expired or will expire soon. Remaining seconds: ");
                sb.append(jMin);
                Log.IsEnabledMessage("DefaultDrmSession", sb.toString());
                IsEnabledMessage(bArr, 2, z);
                return;
            }
            if (jMin <= 0) {
                IsEnabledMessageCompanion(new KeysExpiredException(), 2);
            } else {
                this.ColorUtilsCompanion = 4;
                IsEnabledMessageCompanion(new Consumer() { // from class: androidx.media3.exoplayer.drm.DefaultDrmSession$$ExternalSyntheticLambda2
                    @Override // androidx.media3.common.util.Consumer
                    public final void FlutterError(Object obj) {
                        ((DrmSessionEventListener.EventDispatcher) obj).IsEnabledMessage();
                    }
                });
            }
        }
    }

    @RequiresNonNull
    private boolean WakelockPlusApiCompanioncodec2() {
        try {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError(this.IsEnabledMessage, this.WakelockPlusApiCodec);
            return true;
        } catch (Exception | NoSuchMethodError e) {
            IsEnabledMessageCompanion(e, 1);
            return false;
        }
    }

    private void IsEnabledMessage(byte[] bArr, int i, boolean z) {
        try {
            this.WakelockPlusApiCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(bArr, this.ColorUtils, i, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            ((RequestHandler) Util.ColorUtilsCompanion(this.ICustomTabsService)).obtainMessage(2, new RequestTask(LoadEventInfo.IsEnabledMessage(), z, SystemClock.elapsedRealtime(), Assertions.FlutterError(this.WakelockPlusApiCompanion))).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            ColorUtilsCompanion(e, true);
        }
    }

    private void ColorUtilsCompanion(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || DrmUtil.FlutterError(th)) {
            this.ICustomTabsCallbackDefault.IsEnabledMessageCompanion(this);
        } else {
            IsEnabledMessageCompanion(th, z ? 1 : 2);
        }
    }

    final void IsEnabledMessageCompanion(final Throwable th, int i) {
        this.ArtificialStackFrames = new DrmSession.DrmSessionException(th, DrmUtil.ColorUtilsCompanion(th, i));
        Log.ColorUtilsCompanion("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            IsEnabledMessageCompanion(new Consumer() { // from class: androidx.media3.exoplayer.drm.DefaultDrmSession$$ExternalSyntheticLambda0
                @Override // androidx.media3.common.util.Consumer
                public final void FlutterError(Object obj) {
                    ((DrmSessionEventListener.EventDispatcher) obj).ColorUtilsCompanion((Exception) th);
                }
            });
        } else if (th instanceof Error) {
            if (!DrmUtil.IsEnabledMessage(th) && !DrmUtil.FlutterError(th)) {
                throw ((Error) th);
            }
        } else {
            throw new IllegalStateException("Unexpected Throwable subclass", th);
        }
        if (this.ColorUtilsCompanion != 4) {
            this.ColorUtilsCompanion = 1;
        }
    }

    private void IsEnabledMessageCompanion(Consumer<DrmSessionEventListener.EventDispatcher> consumer) {
        Iterator<DrmSessionEventListener.EventDispatcher> it = this.ToggleMessage.IsEnabledMessageCompanion().iterator();
        while (it.hasNext()) {
            consumer.FlutterError(it.next());
        }
    }

    final void IsEnabledMessage() {
        if (Thread.currentThread() != this.ICustomTabsCallback.getThread()) {
            StringBuilder sb = new StringBuilder("DefaultDrmSession accessed on the wrong thread.\nCurrent thread: ");
            sb.append(Thread.currentThread().getName());
            sb.append("\nExpected thread: ");
            sb.append(this.ICustomTabsCallback.getThread().getName());
            Log.IsEnabledMessage("DefaultDrmSession", sb.toString(), new IllegalStateException());
        }
    }

    class ResponseHandler extends Handler {
        public ResponseHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i = message.what;
            if (i == 1) {
                DefaultDrmSession.ColorUtils(DefaultDrmSession.this, obj, obj2);
            } else if (i == 2) {
                DefaultDrmSession.IsEnabledMessage(DefaultDrmSession.this, obj, obj2);
            }
        }
    }

    class RequestHandler extends Handler {
        boolean ColorUtils;

        public RequestHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objFlutterError;
            RequestTask requestTask = (RequestTask) message.obj;
            try {
                int i = message.what;
                if (i == 1) {
                    MediaDrmCallback mediaDrmCallback = DefaultDrmSession.this.IsEnabledMessageCompanion;
                    UUID unused = DefaultDrmSession.this.ICustomTabsServiceDefault;
                    objFlutterError = mediaDrmCallback.FlutterError((ExoMediaDrm.ProvisionRequest) requestTask.ColorUtils);
                } else if (i == 2) {
                    objFlutterError = DefaultDrmSession.this.IsEnabledMessageCompanion.ColorUtilsCompanion(DefaultDrmSession.this.ICustomTabsServiceDefault, (ExoMediaDrm.KeyRequest) requestTask.ColorUtils);
                } else {
                    throw new RuntimeException();
                }
            } catch (MediaDrmCallbackException e) {
                boolean zIsEnabledMessage = IsEnabledMessage(message, e);
                objFlutterError = e;
                if (zIsEnabledMessage) {
                    return;
                }
            } catch (Exception e2) {
                Log.IsEnabledMessage("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                objFlutterError = e2;
            }
            LoadErrorHandlingPolicy loadErrorHandlingPolicy = DefaultDrmSession.this.WakelockPlusApiCompanioncodec2;
            long j = requestTask.IsEnabledMessage;
            loadErrorHandlingPolicy.ColorUtils();
            synchronized (this) {
                if (!this.ColorUtils) {
                    DefaultDrmSession.this.ICustomTabsCallbackStub.obtainMessage(message.what, Pair.create(requestTask.ColorUtils, objFlutterError)).sendToTarget();
                }
            }
        }

        private boolean IsEnabledMessage(Message message, MediaDrmCallbackException mediaDrmCallbackException) {
            IOException unexpectedDrmSessionException;
            RequestTask requestTask = (RequestTask) message.obj;
            if (!requestTask.FlutterError) {
                return false;
            }
            requestTask.ColorUtilsCompanion++;
            if (requestTask.ColorUtilsCompanion > DefaultDrmSession.this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion(3)) {
                return false;
            }
            LoadEventInfo loadEventInfo = new LoadEventInfo(requestTask.IsEnabledMessage, mediaDrmCallbackException.IsEnabledMessage, mediaDrmCallbackException.FlutterError, mediaDrmCallbackException.IsEnabledMessageCompanion, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - requestTask.IsEnabledMessageCompanion, mediaDrmCallbackException.ColorUtils);
            MediaLoadData mediaLoadData = new MediaLoadData(3);
            if (mediaDrmCallbackException.getCause() instanceof IOException) {
                unexpectedDrmSessionException = (IOException) mediaDrmCallbackException.getCause();
            } else {
                unexpectedDrmSessionException = new UnexpectedDrmSessionException(mediaDrmCallbackException.getCause());
            }
            long jFlutterError = DefaultDrmSession.this.WakelockPlusApiCompanioncodec2.FlutterError(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, mediaLoadData, unexpectedDrmSessionException, requestTask.ColorUtilsCompanion));
            if (jFlutterError == com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET) {
                return false;
            }
            synchronized (this) {
                if (this.ColorUtils) {
                    return false;
                }
                sendMessageDelayed(Message.obtain(message), jFlutterError);
                return true;
            }
        }
    }

    static final class RequestTask {
        public final Object ColorUtils;
        public int ColorUtilsCompanion;
        public final boolean FlutterError;
        public final long IsEnabledMessage;
        public final long IsEnabledMessageCompanion;

        public RequestTask(long j, boolean z, long j2, Object obj) {
            this.IsEnabledMessage = j;
            this.FlutterError = z;
            this.IsEnabledMessageCompanion = j2;
            this.ColorUtils = obj;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    @org.checkerframework.checker.nullness.qual.EnsuresNonNullIf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final boolean FlutterError() {
        /*
            r5 = this;
            int r0 = r5.ColorUtilsCompanion
            r1 = 1
            r2 = 3
            if (r0 == r2) goto L4c
            r3 = 4
            if (r0 == r3) goto L4c
            androidx.media3.exoplayer.drm.ExoMediaDrm r0 = r5.WakelockPlusApiCompanionExternalSyntheticLambda0     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            byte[] r0 = r0.ColorUtilsCompanion()     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            r5.IsEnabledMessage = r0     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            androidx.media3.exoplayer.drm.ExoMediaDrm r3 = r5.WakelockPlusApiCompanionExternalSyntheticLambda0     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            androidx.media3.exoplayer.analytics.PlayerId r4 = r5._BOUNDARY     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            r3.ColorUtils(r0, r4)     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            androidx.media3.exoplayer.drm.ExoMediaDrm r0 = r5.WakelockPlusApiCompanionExternalSyntheticLambda0     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            byte[] r3 = r5.IsEnabledMessage     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            androidx.media3.decoder.CryptoConfig r0 = r0.IsEnabledMessageCompanion(r3)     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            r5.WakelockPlusApi = r0     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            r5.ColorUtilsCompanion = r2     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            androidx.media3.exoplayer.drm.DefaultDrmSession$$ExternalSyntheticLambda1 r0 = new androidx.media3.exoplayer.drm.DefaultDrmSession$$ExternalSyntheticLambda1     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            r0.<init>()     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            r5.IsEnabledMessageCompanion(r0)     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            byte[] r0 = r5.IsEnabledMessage     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            androidx.media3.common.util.Assertions.FlutterError(r0)     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            return r1
        L32:
            r0 = move-exception
            goto L35
        L34:
            r0 = move-exception
        L35:
            boolean r2 = androidx.media3.exoplayer.drm.DrmUtil.FlutterError(r0)
            if (r2 == 0) goto L41
            androidx.media3.exoplayer.drm.DefaultDrmSession$ProvisioningManager r0 = r5.ICustomTabsCallbackDefault
            r0.IsEnabledMessageCompanion(r5)
            goto L4a
        L41:
            r5.IsEnabledMessageCompanion(r0, r1)
            goto L4a
        L45:
            androidx.media3.exoplayer.drm.DefaultDrmSession$ProvisioningManager r0 = r5.ICustomTabsCallbackDefault
            r0.IsEnabledMessageCompanion(r5)
        L4a:
            r0 = 0
            return r0
        L4c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.drm.DefaultDrmSession.FlutterError():boolean");
    }
}
