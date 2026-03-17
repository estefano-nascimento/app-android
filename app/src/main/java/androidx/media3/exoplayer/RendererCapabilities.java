package androidx.media3.exoplayer;

import androidx.media3.common.Format;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
public interface RendererCapabilities {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.RendererCapabilities$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static int ColorUtils(int i) {
            return i & 7;
        }

        public static int ColorUtils(int i, int i2, int i3, int i4, int i5, int i6) {
            return i | i2 | i3 | i4 | i5 | i6;
        }

        public static int ColorUtilsCompanion(int i) {
            return i | 128;
        }

        public static int ColorUtilsCompanion(int i, int i2, int i3, int i4) {
            return i3 | 140 | i4;
        }

        public static int ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5) {
            return i | i2 | i3 | i4 | i5;
        }

        public static boolean ColorUtilsCompanion(int i, boolean z) {
            int i2 = i & 7;
            return i2 == 4 || (z && i2 == 3);
        }

        public static int FlutterError(int i) {
            return i & 384;
        }

        public static int IsEnabledMessage(int i) {
            return i & 3584;
        }

        public static int IsEnabledMessageCompanion(int i) {
            return i & 24;
        }

        public static int ToggleMessageCompanion(int i) {
            return i & 32;
        }

        public static int WakelockPlusApi(int i) {
            return i & 64;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface AdaptiveSupport {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface AudioOffloadSupport {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Capabilities {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface DecoderSupport {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface HardwareAccelerationSupport {
    }

    public interface Listener {
        void ColorUtils(Renderer renderer);
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface TunnelingSupport {
    }

    void ColorUtils();

    void FlutterError(Listener listener);

    int IEngagementSignalsCallbackStub() throws ExoPlaybackException;

    String IPostMessageService();

    int IsEnabledMessage(Format format) throws ExoPlaybackException;

    int WakelockPlusApiCompanioncodec2();
}
