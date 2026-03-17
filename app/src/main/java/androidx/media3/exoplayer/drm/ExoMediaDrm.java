package androidx.media3.exoplayer.drm;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import androidx.media3.common.DrmInitData;
import androidx.media3.decoder.CryptoConfig;
import androidx.media3.exoplayer.analytics.PlayerId;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public interface ExoMediaDrm {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.ExoMediaDrm$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void IsEnabledMessageCompanion() {
        }
    }

    public interface OnEventListener {
        void ColorUtilsCompanion(byte[] bArr, int i);
    }

    public interface OnExpirationUpdateListener {
    }

    public interface OnKeyStatusChangeListener {
    }

    public interface Provider {
        ExoMediaDrm IsEnabledMessage(UUID uuid);
    }

    ProvisionRequest ColorUtils();

    void ColorUtils(byte[] bArr) throws DeniedByServerException;

    void ColorUtils(byte[] bArr, PlayerId playerId);

    boolean ColorUtils(byte[] bArr, String str);

    byte[] ColorUtilsCompanion() throws MediaDrmException;

    int FlutterError();

    void FlutterError(OnEventListener onEventListener);

    void FlutterError(byte[] bArr);

    void FlutterError(byte[] bArr, byte[] bArr2);

    KeyRequest IsEnabledMessage(byte[] bArr, List<DrmInitData.SchemeData> list, int i, HashMap<String, String> map) throws NotProvisionedException;

    Map<String, String> IsEnabledMessage(byte[] bArr);

    void IsEnabledMessage();

    byte[] IsEnabledMessage(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException;

    CryptoConfig IsEnabledMessageCompanion(byte[] bArr) throws MediaCryptoException;

    void IsEnabledMessageCompanion();

    public static final class AppManagedProvider implements Provider {
        private final ExoMediaDrm IsEnabledMessage;

        @Override // androidx.media3.exoplayer.drm.ExoMediaDrm.Provider
        public final ExoMediaDrm IsEnabledMessage(UUID uuid) {
            this.IsEnabledMessage.IsEnabledMessageCompanion();
            return this.IsEnabledMessage;
        }
    }

    public static final class KeyStatus {
        private final int ColorUtilsCompanion;
        private final byte[] FlutterError;

        public KeyStatus(int i, byte[] bArr) {
            this.ColorUtilsCompanion = i;
            this.FlutterError = bArr;
        }
    }

    public static final class KeyRequest {
        final byte[] ColorUtilsCompanion;
        private final int FlutterError;
        final String IsEnabledMessage;

        /* JADX INFO: loaded from: classes2.dex */
        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface RequestType {
        }

        public KeyRequest(byte[] bArr, String str, int i) {
            this.ColorUtilsCompanion = bArr;
            this.IsEnabledMessage = str;
            this.FlutterError = i;
        }
    }

    public static final class ProvisionRequest {
        final String FlutterError;
        final byte[] IsEnabledMessageCompanion;

        public ProvisionRequest(byte[] bArr, String str) {
            this.IsEnabledMessageCompanion = bArr;
            this.FlutterError = str;
        }
    }
}
