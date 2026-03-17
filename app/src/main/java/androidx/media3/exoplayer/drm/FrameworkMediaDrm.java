package androidx.media3.exoplayer.drm;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.media.metrics.LogSessionId;
import androidx.media3.common.C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.CryptoConfig;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.ExoMediaDrm;
import androidx.transition.ImageViewUtils$$ExternalSyntheticApiModelOutline0;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public final class FrameworkMediaDrm implements ExoMediaDrm {
    public static final ExoMediaDrm.Provider ColorUtilsCompanion = new ExoMediaDrm.Provider() { // from class: androidx.media3.exoplayer.drm.FrameworkMediaDrm$$ExternalSyntheticLambda4
        @Override // androidx.media3.exoplayer.drm.ExoMediaDrm.Provider
        public final ExoMediaDrm IsEnabledMessage(UUID uuid) {
            return FrameworkMediaDrm.IsEnabledMessage(uuid);
        }
    };
    private int ColorUtils;
    private final UUID FlutterError;
    private final MediaDrm IsEnabledMessageCompanion;

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final int FlutterError() {
        return 2;
    }

    static /* synthetic */ ExoMediaDrm IsEnabledMessage(UUID uuid) {
        try {
            return FlutterError(uuid);
        } catch (UnsupportedDrmException unused) {
            StringBuilder sb = new StringBuilder("Failed to instantiate a FrameworkMediaDrm for uuid: ");
            sb.append(uuid);
            sb.append(".");
            Log.FlutterError("FrameworkMediaDrm", sb.toString());
            return new DummyExoMediaDrm();
        }
    }

    private static FrameworkMediaDrm FlutterError(UUID uuid) throws UnsupportedDrmException {
        try {
            return new FrameworkMediaDrm(uuid);
        } catch (UnsupportedSchemeException e) {
            throw new UnsupportedDrmException(1, e);
        } catch (Exception e2) {
            throw new UnsupportedDrmException(2, e2);
        }
    }

    private FrameworkMediaDrm(UUID uuid) throws UnsupportedSchemeException {
        Assertions.FlutterError(uuid);
        Assertions.FlutterError(!C.IsEnabledMessage.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.FlutterError = uuid;
        MediaDrm mediaDrm = new MediaDrm((Util.ToggleMessage >= 27 || !C.ColorUtilsCompanion.equals(uuid)) ? uuid : C.IsEnabledMessage);
        this.IsEnabledMessageCompanion = mediaDrm;
        this.ColorUtils = 1;
        if (C.FlutterError.equals(uuid) && "ASUS_Z00AD".equals(Util.Messages_gKt)) {
            mediaDrm.setPropertyString("securityLevel", "L3");
        }
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final void FlutterError(final ExoMediaDrm.OnEventListener onEventListener) {
        this.IsEnabledMessageCompanion.setOnEventListener(new MediaDrm.OnEventListener() { // from class: androidx.media3.exoplayer.drm.FrameworkMediaDrm$$ExternalSyntheticLambda5
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                onEventListener.ColorUtilsCompanion(bArr, i);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final byte[] ColorUtilsCompanion() throws MediaDrmException {
        return this.IsEnabledMessageCompanion.openSession();
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final void FlutterError(byte[] bArr) {
        this.IsEnabledMessageCompanion.closeSession(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final void ColorUtils(byte[] bArr, PlayerId playerId) {
        if (Util.ToggleMessage >= 31) {
            try {
                Api31.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, bArr, playerId);
            } catch (UnsupportedOperationException unused) {
                Log.ColorUtils("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final byte[] IsEnabledMessage(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException {
        if (C.ColorUtilsCompanion.equals(this.FlutterError)) {
            bArr2 = ClearKeyUtil.FlutterError(bArr2);
        }
        return this.IsEnabledMessageCompanion.provideKeyResponse(bArr, bArr2);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final ExoMediaDrm.ProvisionRequest ColorUtils() {
        MediaDrm.ProvisionRequest provisionRequest = this.IsEnabledMessageCompanion.getProvisionRequest();
        return new ExoMediaDrm.ProvisionRequest(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final void ColorUtils(byte[] bArr) throws DeniedByServerException {
        this.IsEnabledMessageCompanion.provideProvisionResponse(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final Map<String, String> IsEnabledMessage(byte[] bArr) {
        return this.IsEnabledMessageCompanion.queryKeyStatus(bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006d  */
    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean ColorUtils(byte[] r4, java.lang.String r5) throws java.lang.Throwable {
        /*
            r3 = this;
            int r0 = androidx.media3.common.util.Util.ToggleMessage
            r1 = 31
            if (r0 < r1) goto L4a
            java.util.UUID r0 = r3.FlutterError
            java.util.UUID r1 = androidx.media3.common.C.FlutterError
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L39
            java.lang.String r0 = "version"
            android.media.MediaDrm r1 = r3.IsEnabledMessageCompanion
            java.lang.String r0 = r1.getPropertyString(r0)
            java.lang.String r1 = "v5."
            boolean r1 = r0.startsWith(r1)
            if (r1 != 0) goto L4a
            java.lang.String r1 = "14."
            boolean r1 = r0.startsWith(r1)
            if (r1 != 0) goto L4a
            java.lang.String r1 = "15."
            boolean r1 = r0.startsWith(r1)
            if (r1 != 0) goto L4a
            java.lang.String r1 = "16.0"
            boolean r0 = r0.startsWith(r1)
            if (r0 != 0) goto L4a
            goto L43
        L39:
            java.util.UUID r0 = r3.FlutterError
            java.util.UUID r1 = androidx.media3.common.C.ColorUtilsCompanion
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L4a
        L43:
            android.media.MediaDrm r4 = r3.IsEnabledMessageCompanion
            boolean r4 = androidx.media3.exoplayer.drm.FrameworkMediaDrm.Api31.ColorUtilsCompanion(r4, r5)
            goto L59
        L4a:
            r0 = 0
            android.media.MediaCrypto r1 = new android.media.MediaCrypto     // Catch: java.lang.Throwable -> L61 android.media.MediaCryptoException -> L68
            java.util.UUID r2 = r3.FlutterError     // Catch: java.lang.Throwable -> L61 android.media.MediaCryptoException -> L68
            r1.<init>(r2, r4)     // Catch: java.lang.Throwable -> L61 android.media.MediaCryptoException -> L68
            boolean r4 = r1.requiresSecureDecoderComponent(r5)     // Catch: java.lang.Throwable -> L5c android.media.MediaCryptoException -> L5f
            r1.release()
        L59:
            if (r4 == 0) goto L75
            goto L6d
        L5c:
            r4 = move-exception
            r0 = r1
            goto L62
        L5f:
            r0 = r1
            goto L68
        L61:
            r4 = move-exception
        L62:
            if (r0 == 0) goto L67
            r0.release()
        L67:
            throw r4
        L68:
            if (r0 == 0) goto L6d
            r0.release()
        L6d:
            boolean r4 = r3.ToggleMessageCompanion()
            if (r4 != 0) goto L75
            r4 = 1
            goto L76
        L75:
            r4 = 0
        L76:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.drm.FrameworkMediaDrm.ColorUtils(byte[], java.lang.String):boolean");
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final void IsEnabledMessageCompanion() {
        synchronized (this) {
            Assertions.FlutterError(this.ColorUtils > 0);
            this.ColorUtils++;
        }
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final void IsEnabledMessage() {
        synchronized (this) {
            int i = this.ColorUtils - 1;
            this.ColorUtils = i;
            if (i == 0) {
                this.IsEnabledMessageCompanion.release();
            }
        }
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final void FlutterError(byte[] bArr, byte[] bArr2) {
        this.IsEnabledMessageCompanion.restoreKeys(bArr, bArr2);
    }

    private boolean ToggleMessageCompanion() {
        return Util.ToggleMessage < 21 && C.FlutterError.equals(this.FlutterError) && "L3".equals(this.IsEnabledMessageCompanion.getPropertyString("securityLevel"));
    }

    static class Api31 {
        private Api31() {
        }

        public static boolean ColorUtilsCompanion(MediaDrm mediaDrm, String str) {
            return mediaDrm.requiresSecureDecoder(str);
        }

        public static void IsEnabledMessageCompanion(MediaDrm mediaDrm, byte[] bArr, PlayerId playerId) {
            LogSessionId logSessionId = ((PlayerId.LogSessionIdApi31) Assertions.FlutterError(playerId.ColorUtilsCompanion)).ColorUtilsCompanion;
            if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            ImageViewUtils$$ExternalSyntheticApiModelOutline0.nr_(Assertions.FlutterError(mediaDrm.getPlaybackComponent(bArr))).setLogSessionId(logSessionId);
        }
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final /* synthetic */ CryptoConfig IsEnabledMessageCompanion(byte[] bArr) throws MediaCryptoException {
        boolean zToggleMessageCompanion = ToggleMessageCompanion();
        UUID uuid = this.FlutterError;
        if (Util.ToggleMessage < 27 && C.ColorUtilsCompanion.equals(uuid)) {
            uuid = C.IsEnabledMessage;
        }
        return new FrameworkCryptoConfig(uuid, bArr, zToggleMessageCompanion);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x020c  */
    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.media3.exoplayer.drm.ExoMediaDrm.KeyRequest IsEnabledMessage(byte[] r17, java.util.List<androidx.media3.common.DrmInitData.SchemeData> r18, int r19, java.util.HashMap<java.lang.String, java.lang.String> r20) throws android.media.NotProvisionedException {
        /*
            Method dump skipped, instruction units count: 602
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.drm.FrameworkMediaDrm.IsEnabledMessage(byte[], java.util.List, int, java.util.HashMap):androidx.media3.exoplayer.drm.ExoMediaDrm$KeyRequest");
    }
}
