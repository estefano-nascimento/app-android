package androidx.media3.exoplayer.drm;

import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.media3.common.C;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DefaultDrmSession;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.drm.ExoMediaDrm;
import androidx.media3.exoplayer.upstream.DefaultLoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import com.appsamurai.storyly.exoplayer2.common.PlaybackException;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultDrmSessionManager implements DrmSessionManager {
    private Handler ArtificialStackFrames;
    volatile MediaDrmHandler ColorUtils;
    private final MediaDrmCallback ColorUtilsCompanion;
    private final ProvisioningManagerImpl CoroutineDebuggingKt;
    private final ExoMediaDrm.Provider FlutterError;
    private final Set<PreacquiredSessionReference> ICustomTabsCallback;
    private int ICustomTabsCallbackDefault;
    private final UUID ICustomTabsCallbackStub;
    private final long ICustomTabsCallbackStubProxy;
    private final int[] ICustomTabsCallback_Parcel;
    private final ReferenceCountListenerImpl ICustomTabsService;
    private final List<DefaultDrmSession> ICustomTabsServiceDefault;
    private ExoMediaDrm IsEnabledMessageCompanion;
    private int Messages_gKt;
    private final Set<DefaultDrmSession> ToggleMessage;
    private final HashMap<String, String> ToggleMessageCompanion;
    private final LoadErrorHandlingPolicy WakelockPlusApi;
    private DefaultDrmSession WakelockPlusApiCodec;
    private final boolean WakelockPlusApiCompanion;
    private byte[] WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    private DefaultDrmSession WakelockPlusApiCompanioncodec2;
    private Looper _BOUNDARY;
    private PlayerId _CREATION;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Mode {
    }

    /* synthetic */ DefaultDrmSessionManager(UUID uuid, ExoMediaDrm.Provider provider, MediaDrmCallback mediaDrmCallback, HashMap map, boolean z, int[] iArr, boolean z2, LoadErrorHandlingPolicy loadErrorHandlingPolicy, long j, byte b) {
        this(uuid, provider, mediaDrmCallback, map, z, iArr, z2, loadErrorHandlingPolicy, j);
    }

    static /* synthetic */ DefaultDrmSession ArtificialStackFrames(DefaultDrmSessionManager defaultDrmSessionManager) {
        defaultDrmSessionManager.WakelockPlusApiCompanioncodec2 = null;
        return null;
    }

    static /* synthetic */ DefaultDrmSession IsEnabledMessageCompanion(DefaultDrmSessionManager defaultDrmSessionManager) {
        defaultDrmSessionManager.WakelockPlusApiCodec = null;
        return null;
    }

    public static final class Builder {
        boolean FlutterError;
        final HashMap<String, String> ColorUtils = new HashMap<>();
        UUID WakelockPlusApi = C.FlutterError;
        ExoMediaDrm.Provider ColorUtilsCompanion = FrameworkMediaDrm.ColorUtilsCompanion;
        int[] Messages_gKt = new int[0];
        boolean IsEnabledMessageCompanion = true;
        LoadErrorHandlingPolicy IsEnabledMessage = new DefaultLoadErrorHandlingPolicy();
        long ToggleMessage = 300000;

        public final Builder ColorUtils(int... iArr) {
            for (int i : iArr) {
                boolean z = true;
                if (i != 2 && i != 1) {
                    z = false;
                }
                Assertions.ColorUtilsCompanion(z);
            }
            this.Messages_gKt = (int[]) iArr.clone();
            return this;
        }
    }

    public static final class MissingSchemeDataException extends Exception {
        /* synthetic */ MissingSchemeDataException(UUID uuid, byte b) {
            this(uuid);
        }

        private MissingSchemeDataException(UUID uuid) {
            StringBuilder sb = new StringBuilder("Media does not support uuid: ");
            sb.append(uuid);
            super(sb.toString());
        }
    }

    private DefaultDrmSessionManager(UUID uuid, ExoMediaDrm.Provider provider, MediaDrmCallback mediaDrmCallback, HashMap<String, String> map, boolean z, int[] iArr, boolean z2, LoadErrorHandlingPolicy loadErrorHandlingPolicy, long j) {
        Assertions.FlutterError(uuid);
        Assertions.FlutterError(!C.IsEnabledMessage.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.ICustomTabsCallbackStub = uuid;
        this.FlutterError = provider;
        this.ColorUtilsCompanion = mediaDrmCallback;
        this.ToggleMessageCompanion = map;
        this.WakelockPlusApiCompanion = z;
        this.ICustomTabsCallback_Parcel = iArr;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = z2;
        this.WakelockPlusApi = loadErrorHandlingPolicy;
        this.CoroutineDebuggingKt = new ProvisioningManagerImpl();
        this.ICustomTabsService = new ReferenceCountListenerImpl(this, (byte) 0);
        this.Messages_gKt = 0;
        this.ICustomTabsServiceDefault = new ArrayList();
        this.ICustomTabsCallback = Sets.newIdentityHashSet();
        this.ToggleMessage = Sets.newIdentityHashSet();
        this.ICustomTabsCallbackStubProxy = j;
    }

    public final void FlutterError(int i, byte[] bArr) {
        Assertions.FlutterError(this.ICustomTabsServiceDefault.isEmpty());
        if (i == 1 || i == 3) {
            Assertions.FlutterError(bArr);
        }
        this.Messages_gKt = i;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = bArr;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    public final void ColorUtils() {
        IsEnabledMessageCompanion(true);
        int i = this.ICustomTabsCallbackDefault;
        this.ICustomTabsCallbackDefault = i + 1;
        if (i != 0) {
            return;
        }
        if (this.IsEnabledMessageCompanion == null) {
            ExoMediaDrm exoMediaDrmIsEnabledMessage = this.FlutterError.IsEnabledMessage(this.ICustomTabsCallbackStub);
            this.IsEnabledMessageCompanion = exoMediaDrmIsEnabledMessage;
            exoMediaDrmIsEnabledMessage.FlutterError(new MediaDrmEventListener(this, (byte) 0));
        } else if (this.ICustomTabsCallbackStubProxy != com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET) {
            for (int i2 = 0; i2 < this.ICustomTabsServiceDefault.size(); i2++) {
                this.ICustomTabsServiceDefault.get(i2).FlutterError((DrmSessionEventListener.EventDispatcher) null);
            }
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    public final void ColorUtilsCompanion() {
        IsEnabledMessageCompanion(true);
        int i = this.ICustomTabsCallbackDefault - 1;
        this.ICustomTabsCallbackDefault = i;
        if (i != 0) {
            return;
        }
        if (this.ICustomTabsCallbackStubProxy != com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET) {
            ArrayList arrayList = new ArrayList(this.ICustomTabsServiceDefault);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((DefaultDrmSession) arrayList.get(i2)).IsEnabledMessageCompanion((DrmSessionEventListener.EventDispatcher) null);
            }
        }
        IsEnabledMessageCompanion();
        IsEnabledMessage();
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    public final void IsEnabledMessageCompanion(Looper looper, PlayerId playerId) {
        synchronized (this) {
            Looper looper2 = this._BOUNDARY;
            if (looper2 == null) {
                this._BOUNDARY = looper;
                this.ArtificialStackFrames = new Handler(looper);
            } else {
                Assertions.FlutterError(looper2 == looper);
                Assertions.FlutterError(this.ArtificialStackFrames);
            }
        }
        this._CREATION = playerId;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    public final DrmSessionManager.DrmSessionReference FlutterError(DrmSessionEventListener.EventDispatcher eventDispatcher, final Format format) {
        Assertions.FlutterError(this.ICustomTabsCallbackDefault > 0);
        Assertions.IsEnabledMessageCompanion(this._BOUNDARY);
        final PreacquiredSessionReference preacquiredSessionReference = new PreacquiredSessionReference(eventDispatcher);
        ((Handler) Assertions.FlutterError(DefaultDrmSessionManager.this.ArtificialStackFrames)).post(new Runnable() { // from class: androidx.media3.exoplayer.drm.DefaultDrmSessionManager$PreacquiredSessionReference$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                DefaultDrmSessionManager.PreacquiredSessionReference preacquiredSessionReference2 = preacquiredSessionReference;
                Format format2 = format;
                if (DefaultDrmSessionManager.this.ICustomTabsCallbackDefault == 0 || preacquiredSessionReference2.IsEnabledMessageCompanion) {
                    return;
                }
                DefaultDrmSessionManager defaultDrmSessionManager = DefaultDrmSessionManager.this;
                preacquiredSessionReference2.FlutterError = defaultDrmSessionManager.ColorUtils((Looper) Assertions.FlutterError(defaultDrmSessionManager._BOUNDARY), preacquiredSessionReference2.ColorUtils, format2, false);
                DefaultDrmSessionManager.this.ICustomTabsCallback.add(preacquiredSessionReference2);
            }
        });
        return preacquiredSessionReference;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    public final DrmSession ColorUtilsCompanion(DrmSessionEventListener.EventDispatcher eventDispatcher, Format format) {
        IsEnabledMessageCompanion(false);
        Assertions.FlutterError(this.ICustomTabsCallbackDefault > 0);
        Assertions.IsEnabledMessageCompanion(this._BOUNDARY);
        return ColorUtils(this._BOUNDARY, eventDispatcher, format, true);
    }

    public DrmSession ColorUtils(Looper looper, DrmSessionEventListener.EventDispatcher eventDispatcher, Format format, boolean z) {
        List<DrmInitData.SchemeData> listIsEnabledMessageCompanion;
        if (this.ColorUtils == null) {
            this.ColorUtils = new MediaDrmHandler(looper);
        }
        if (format.ITrustedWebActivityService == null) {
            return FlutterError(MimeTypes.IsEnabledMessageCompanion(format.MediaBrowserCompatApi21Impl), z);
        }
        DefaultDrmSession defaultDrmSessionColorUtilsCompanion = null;
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 == null) {
            listIsEnabledMessageCompanion = IsEnabledMessageCompanion((DrmInitData) Assertions.FlutterError(format.ITrustedWebActivityService), this.ICustomTabsCallbackStub, false);
            if (listIsEnabledMessageCompanion.isEmpty()) {
                MissingSchemeDataException missingSchemeDataException = new MissingSchemeDataException(this.ICustomTabsCallbackStub, (byte) 0);
                Log.ColorUtilsCompanion("DefaultDrmSessionMgr", "DRM error", missingSchemeDataException);
                if (eventDispatcher != null) {
                    eventDispatcher.ColorUtilsCompanion(missingSchemeDataException);
                }
                return new ErrorStateDrmSession(new DrmSession.DrmSessionException(missingSchemeDataException, PlaybackException.ERROR_CODE_DRM_CONTENT_ERROR));
            }
        } else {
            listIsEnabledMessageCompanion = null;
        }
        if (this.WakelockPlusApiCompanion) {
            Iterator<DefaultDrmSession> it = this.ICustomTabsServiceDefault.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DefaultDrmSession next = it.next();
                if (Util.IsEnabledMessageCompanion(next.ColorUtils, listIsEnabledMessageCompanion)) {
                    defaultDrmSessionColorUtilsCompanion = next;
                    break;
                }
            }
        } else {
            defaultDrmSessionColorUtilsCompanion = this.WakelockPlusApiCodec;
        }
        if (defaultDrmSessionColorUtilsCompanion == null) {
            defaultDrmSessionColorUtilsCompanion = ColorUtilsCompanion(listIsEnabledMessageCompanion, false, eventDispatcher, z);
            if (!this.WakelockPlusApiCompanion) {
                this.WakelockPlusApiCodec = defaultDrmSessionColorUtilsCompanion;
            }
            this.ICustomTabsServiceDefault.add(defaultDrmSessionColorUtilsCompanion);
        } else {
            defaultDrmSessionColorUtilsCompanion.FlutterError(eventDispatcher);
        }
        return defaultDrmSessionColorUtilsCompanion;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    public final int IsEnabledMessage(Format format) {
        String str;
        IsEnabledMessageCompanion(false);
        int iFlutterError = ((ExoMediaDrm) Assertions.FlutterError(this.IsEnabledMessageCompanion)).FlutterError();
        if (format.ITrustedWebActivityService == null) {
            if (Util.IsEnabledMessageCompanion(this.ICustomTabsCallback_Parcel, MimeTypes.IsEnabledMessageCompanion(format.MediaBrowserCompatApi21Impl)) != -1) {
                return iFlutterError;
            }
            return 0;
        }
        DrmInitData drmInitData = format.ITrustedWebActivityService;
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 != null) {
            return iFlutterError;
        }
        if (IsEnabledMessageCompanion(drmInitData, this.ICustomTabsCallbackStub, true).isEmpty()) {
            if (drmInitData.schemeDataCount == 1 && drmInitData.schemeDatas[0].FlutterError(C.IsEnabledMessage)) {
                StringBuilder sb = new StringBuilder("DrmInitData only contains common PSSH SchemeData. Assuming support for: ");
                sb.append(this.ICustomTabsCallbackStub);
                Log.ColorUtils("DefaultDrmSessionMgr", sb.toString());
                str = drmInitData.schemeType;
                return str == null ? iFlutterError : iFlutterError;
            }
        } else {
            str = drmInitData.schemeType;
            if (str == null && !com.appsamurai.storyly.exoplayer2.common.C.CENC_TYPE_cenc.equals(str)) {
                if (com.appsamurai.storyly.exoplayer2.common.C.CENC_TYPE_cbcs.equals(str)) {
                    if (Util.ToggleMessage >= 25) {
                        return iFlutterError;
                    }
                } else if (!com.appsamurai.storyly.exoplayer2.common.C.CENC_TYPE_cbc1.equals(str) && !com.appsamurai.storyly.exoplayer2.common.C.CENC_TYPE_cens.equals(str)) {
                    return iFlutterError;
                }
            }
        }
        return 1;
    }

    private DrmSession FlutterError(int i, boolean z) {
        ExoMediaDrm exoMediaDrm = (ExoMediaDrm) Assertions.FlutterError(this.IsEnabledMessageCompanion);
        if ((exoMediaDrm.FlutterError() == 2 && FrameworkCryptoConfig.ColorUtils) || Util.IsEnabledMessageCompanion(this.ICustomTabsCallback_Parcel, i) == -1 || exoMediaDrm.FlutterError() == 1) {
            return null;
        }
        DefaultDrmSession defaultDrmSession = this.WakelockPlusApiCompanioncodec2;
        if (defaultDrmSession == null) {
            DefaultDrmSession defaultDrmSessionColorUtilsCompanion = ColorUtilsCompanion((List<DrmInitData.SchemeData>) ImmutableList.of(), true, (DrmSessionEventListener.EventDispatcher) null, z);
            this.ICustomTabsServiceDefault.add(defaultDrmSessionColorUtilsCompanion);
            this.WakelockPlusApiCompanioncodec2 = defaultDrmSessionColorUtilsCompanion;
        } else {
            defaultDrmSession.FlutterError((DrmSessionEventListener.EventDispatcher) null);
        }
        return this.WakelockPlusApiCompanioncodec2;
    }

    private DefaultDrmSession ColorUtilsCompanion(List<DrmInitData.SchemeData> list, boolean z, DrmSessionEventListener.EventDispatcher eventDispatcher, boolean z2) {
        DefaultDrmSession defaultDrmSessionIsEnabledMessageCompanion = IsEnabledMessageCompanion(list, z, eventDispatcher);
        if (IsEnabledMessage(defaultDrmSessionIsEnabledMessageCompanion) && !this.ToggleMessage.isEmpty()) {
            FlutterError();
            defaultDrmSessionIsEnabledMessageCompanion.IsEnabledMessageCompanion(eventDispatcher);
            if (this.ICustomTabsCallbackStubProxy != com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET) {
                defaultDrmSessionIsEnabledMessageCompanion.IsEnabledMessageCompanion((DrmSessionEventListener.EventDispatcher) null);
            }
            defaultDrmSessionIsEnabledMessageCompanion = IsEnabledMessageCompanion(list, z, eventDispatcher);
        }
        if (!IsEnabledMessage(defaultDrmSessionIsEnabledMessageCompanion) || !z2 || this.ICustomTabsCallback.isEmpty()) {
            return defaultDrmSessionIsEnabledMessageCompanion;
        }
        IsEnabledMessageCompanion();
        if (!this.ToggleMessage.isEmpty()) {
            FlutterError();
        }
        defaultDrmSessionIsEnabledMessageCompanion.IsEnabledMessageCompanion(eventDispatcher);
        if (this.ICustomTabsCallbackStubProxy != com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET) {
            defaultDrmSessionIsEnabledMessageCompanion.IsEnabledMessageCompanion((DrmSessionEventListener.EventDispatcher) null);
        }
        return IsEnabledMessageCompanion(list, z, eventDispatcher);
    }

    private static boolean IsEnabledMessage(DrmSession drmSession) {
        if (drmSession.ToggleMessage() != 1) {
            return false;
        }
        Throwable cause = ((DrmSession.DrmSessionException) Assertions.FlutterError(drmSession.ColorUtils())).getCause();
        return (cause instanceof ResourceBusyException) || DrmUtil.IsEnabledMessage(cause);
    }

    private void FlutterError() {
        Iterator it = ImmutableSet.copyOf((Collection) this.ToggleMessage).iterator();
        while (it.hasNext()) {
            ((DrmSession) it.next()).IsEnabledMessageCompanion(null);
        }
    }

    private void IsEnabledMessageCompanion() {
        Iterator it = ImmutableSet.copyOf((Collection) this.ICustomTabsCallback).iterator();
        while (it.hasNext()) {
            PreacquiredSessionReference preacquiredSessionReference = (PreacquiredSessionReference) it.next();
            Util.FlutterError((Handler) Assertions.FlutterError(DefaultDrmSessionManager.this.ArtificialStackFrames), new DefaultDrmSessionManager$PreacquiredSessionReference$$ExternalSyntheticLambda0(preacquiredSessionReference));
        }
    }

    private DefaultDrmSession IsEnabledMessageCompanion(List<DrmInitData.SchemeData> list, boolean z, DrmSessionEventListener.EventDispatcher eventDispatcher) {
        Assertions.FlutterError(this.IsEnabledMessageCompanion);
        DefaultDrmSession defaultDrmSession = new DefaultDrmSession(this.ICustomTabsCallbackStub, this.IsEnabledMessageCompanion, this.CoroutineDebuggingKt, this.ICustomTabsService, list, this.Messages_gKt, this.WakelockPlusApiCompanionExternalSyntheticLambda1 | z, z, this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.ToggleMessageCompanion, this.ColorUtilsCompanion, (Looper) Assertions.FlutterError(this._BOUNDARY), this.WakelockPlusApi, (PlayerId) Assertions.FlutterError(this._CREATION));
        defaultDrmSession.FlutterError(eventDispatcher);
        if (this.ICustomTabsCallbackStubProxy != com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET) {
            defaultDrmSession.FlutterError((DrmSessionEventListener.EventDispatcher) null);
        }
        return defaultDrmSession;
    }

    public void IsEnabledMessage() {
        if (this.IsEnabledMessageCompanion != null && this.ICustomTabsCallbackDefault == 0 && this.ICustomTabsServiceDefault.isEmpty() && this.ICustomTabsCallback.isEmpty()) {
            ((ExoMediaDrm) Assertions.FlutterError(this.IsEnabledMessageCompanion)).IsEnabledMessage();
            this.IsEnabledMessageCompanion = null;
        }
    }

    private void IsEnabledMessageCompanion(boolean z) {
        if (z && this._BOUNDARY == null) {
            Log.IsEnabledMessage("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        if (Thread.currentThread() != ((Looper) Assertions.FlutterError(this._BOUNDARY)).getThread()) {
            StringBuilder sb = new StringBuilder("DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: ");
            sb.append(Thread.currentThread().getName());
            sb.append("\nExpected thread: ");
            sb.append(this._BOUNDARY.getThread().getName());
            Log.IsEnabledMessage("DefaultDrmSessionMgr", sb.toString(), new IllegalStateException());
        }
    }

    private static List<DrmInitData.SchemeData> IsEnabledMessageCompanion(DrmInitData drmInitData, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(drmInitData.schemeDataCount);
        for (int i = 0; i < drmInitData.schemeDataCount; i++) {
            DrmInitData.SchemeData schemeData = drmInitData.schemeDatas[i];
            if ((schemeData.FlutterError(uuid) || (C.ColorUtilsCompanion.equals(uuid) && schemeData.FlutterError(C.IsEnabledMessage))) && (schemeData.data != null || z)) {
                arrayList.add(schemeData);
            }
        }
        return arrayList;
    }

    class MediaDrmHandler extends Handler {
        public MediaDrmHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (DefaultDrmSession defaultDrmSession : DefaultDrmSessionManager.this.ICustomTabsServiceDefault) {
                defaultDrmSession.IsEnabledMessage();
                if (Arrays.equals(defaultDrmSession.IsEnabledMessage, bArr)) {
                    if (message.what == 2 && defaultDrmSession.FlutterError == 0 && defaultDrmSession.ColorUtilsCompanion == 4) {
                        Util.ColorUtilsCompanion(defaultDrmSession.IsEnabledMessage);
                        defaultDrmSession.IsEnabledMessageCompanion(false);
                        return;
                    }
                    return;
                }
            }
        }
    }

    class ProvisioningManagerImpl implements DefaultDrmSession.ProvisioningManager {
        final Set<DefaultDrmSession> ColorUtils = new HashSet();
        DefaultDrmSession ColorUtilsCompanion;

        public ProvisioningManagerImpl() {
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.ProvisioningManager
        public final void IsEnabledMessageCompanion(DefaultDrmSession defaultDrmSession) {
            this.ColorUtils.add(defaultDrmSession);
            if (this.ColorUtilsCompanion != null) {
                return;
            }
            this.ColorUtilsCompanion = defaultDrmSession;
            defaultDrmSession.Messages_gKt();
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.ProvisioningManager
        public final void IsEnabledMessageCompanion() {
            this.ColorUtilsCompanion = null;
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) this.ColorUtils);
            this.ColorUtils.clear();
            Iterator it = immutableListCopyOf.iterator();
            while (it.hasNext()) {
                DefaultDrmSession defaultDrmSession = (DefaultDrmSession) it.next();
                if (defaultDrmSession.FlutterError()) {
                    defaultDrmSession.IsEnabledMessageCompanion(true);
                }
            }
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.ProvisioningManager
        public final void ColorUtils(Exception exc, boolean z) {
            this.ColorUtilsCompanion = null;
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) this.ColorUtils);
            this.ColorUtils.clear();
            Iterator it = immutableListCopyOf.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).IsEnabledMessageCompanion(exc, z ? 1 : 3);
            }
        }
    }

    class ReferenceCountListenerImpl implements DefaultDrmSession.ReferenceCountListener {
        private ReferenceCountListenerImpl() {
        }

        /* synthetic */ ReferenceCountListenerImpl(DefaultDrmSessionManager defaultDrmSessionManager, byte b) {
            this();
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.ReferenceCountListener
        public final void ColorUtils(DefaultDrmSession defaultDrmSession) {
            if (DefaultDrmSessionManager.this.ICustomTabsCallbackStubProxy != com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET) {
                DefaultDrmSessionManager.this.ToggleMessage.remove(defaultDrmSession);
                ((Handler) Assertions.FlutterError(DefaultDrmSessionManager.this.ArtificialStackFrames)).removeCallbacksAndMessages(defaultDrmSession);
            }
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.ReferenceCountListener
        public final void IsEnabledMessage(final DefaultDrmSession defaultDrmSession, int i) {
            if (i == 1 && DefaultDrmSessionManager.this.ICustomTabsCallbackDefault > 0 && DefaultDrmSessionManager.this.ICustomTabsCallbackStubProxy != com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET) {
                DefaultDrmSessionManager.this.ToggleMessage.add(defaultDrmSession);
                ((Handler) Assertions.FlutterError(DefaultDrmSessionManager.this.ArtificialStackFrames)).postAtTime(new Runnable() { // from class: androidx.media3.exoplayer.drm.DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        defaultDrmSession.IsEnabledMessageCompanion((DrmSessionEventListener.EventDispatcher) null);
                    }
                }, defaultDrmSession, SystemClock.uptimeMillis() + DefaultDrmSessionManager.this.ICustomTabsCallbackStubProxy);
            } else if (i == 0) {
                DefaultDrmSessionManager.this.ICustomTabsServiceDefault.remove(defaultDrmSession);
                if (DefaultDrmSessionManager.this.WakelockPlusApiCompanioncodec2 == defaultDrmSession) {
                    DefaultDrmSessionManager.ArtificialStackFrames(DefaultDrmSessionManager.this);
                }
                if (DefaultDrmSessionManager.this.WakelockPlusApiCodec == defaultDrmSession) {
                    DefaultDrmSessionManager.IsEnabledMessageCompanion(DefaultDrmSessionManager.this);
                }
                ProvisioningManagerImpl provisioningManagerImpl = DefaultDrmSessionManager.this.CoroutineDebuggingKt;
                provisioningManagerImpl.ColorUtils.remove(defaultDrmSession);
                if (provisioningManagerImpl.ColorUtilsCompanion == defaultDrmSession) {
                    provisioningManagerImpl.ColorUtilsCompanion = null;
                    if (!provisioningManagerImpl.ColorUtils.isEmpty()) {
                        DefaultDrmSession next = provisioningManagerImpl.ColorUtils.iterator().next();
                        provisioningManagerImpl.ColorUtilsCompanion = next;
                        next.Messages_gKt();
                    }
                }
                if (DefaultDrmSessionManager.this.ICustomTabsCallbackStubProxy != com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET) {
                    ((Handler) Assertions.FlutterError(DefaultDrmSessionManager.this.ArtificialStackFrames)).removeCallbacksAndMessages(defaultDrmSession);
                    DefaultDrmSessionManager.this.ToggleMessage.remove(defaultDrmSession);
                }
            }
            DefaultDrmSessionManager.this.IsEnabledMessage();
        }
    }

    class MediaDrmEventListener implements ExoMediaDrm.OnEventListener {
        private MediaDrmEventListener() {
        }

        /* synthetic */ MediaDrmEventListener(DefaultDrmSessionManager defaultDrmSessionManager, byte b) {
            this();
        }

        @Override // androidx.media3.exoplayer.drm.ExoMediaDrm.OnEventListener
        public final void ColorUtilsCompanion(byte[] bArr, int i) {
            ((MediaDrmHandler) Assertions.FlutterError(DefaultDrmSessionManager.this.ColorUtils)).obtainMessage(i, bArr).sendToTarget();
        }
    }

    class PreacquiredSessionReference implements DrmSessionManager.DrmSessionReference {
        final DrmSessionEventListener.EventDispatcher ColorUtils;
        DrmSession FlutterError;
        boolean IsEnabledMessageCompanion;

        public PreacquiredSessionReference(DrmSessionEventListener.EventDispatcher eventDispatcher) {
            this.ColorUtils = eventDispatcher;
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionManager.DrmSessionReference
        public final void ColorUtilsCompanion() {
            Util.FlutterError((Handler) Assertions.FlutterError(DefaultDrmSessionManager.this.ArtificialStackFrames), new DefaultDrmSessionManager$PreacquiredSessionReference$$ExternalSyntheticLambda0(this));
        }
    }
}
