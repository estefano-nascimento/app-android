package androidx.media3.exoplayer.audio;

import android.media.AudioDeviceInfo;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.AuxEffectInfo;
import androidx.media3.common.Format;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.Clock;
import androidx.media3.exoplayer.analytics.PlayerId;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public interface AudioSink {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.audio.AudioSink$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void FlutterError() {
        }
    }

    public interface Listener {

        /* JADX INFO: renamed from: androidx.media3.exoplayer.audio.AudioSink$Listener$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void ColorUtils() {
            }

            public static void FlutterError() {
            }

            public static void IsEnabledMessage() {
            }
        }

        void ColorUtils();

        void ColorUtils(long j);

        void ColorUtilsCompanion();

        void ColorUtilsCompanion(AudioTrackConfig audioTrackConfig);

        void ColorUtilsCompanion(Exception exc);

        void FlutterError();

        void IsEnabledMessage();

        void IsEnabledMessage(int i, long j, long j2);

        void IsEnabledMessage(boolean z);

        void IsEnabledMessageCompanion();

        void IsEnabledMessageCompanion(AudioTrackConfig audioTrackConfig);
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface OffloadMode {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface SinkFormatSupport {
    }

    void ColorUtils();

    void ColorUtils(Format format, int i, int[] iArr) throws ConfigurationException;

    int ColorUtilsCompanion(Format format);

    PlaybackParameters ColorUtilsCompanion();

    void ColorUtilsCompanion(int i);

    void ColorUtilsCompanion(AuxEffectInfo auxEffectInfo);

    void ColorUtilsCompanion(Clock clock);

    long FlutterError(boolean z);

    AudioOffloadSupport FlutterError(Format format);

    void FlutterError();

    void FlutterError(int i);

    void FlutterError(long j);

    void IsEnabledMessage();

    void IsEnabledMessage(float f);

    void IsEnabledMessage(int i, int i2);

    void IsEnabledMessage(AudioAttributes audioAttributes);

    void IsEnabledMessage(Listener listener);

    void IsEnabledMessage(boolean z);

    boolean IsEnabledMessage(Format format);

    void IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(AudioDeviceInfo audioDeviceInfo);

    void IsEnabledMessageCompanion(PlaybackParameters playbackParameters);

    void IsEnabledMessageCompanion(PlayerId playerId);

    boolean IsEnabledMessageCompanion(ByteBuffer byteBuffer, long j, int i) throws WriteException, InitializationException;

    void Messages_gKt();

    void ToggleMessage() throws WriteException;

    boolean ToggleMessageCompanion();

    void WakelockPlusApi();

    void WakelockPlusApiCodec();

    boolean WakelockPlusApiCompanion();

    void WakelockPlusApiCompanionExternalSyntheticLambda1();

    public static final class AudioTrackConfig {
        public final int ColorUtils;
        public final int ColorUtilsCompanion;
        public final boolean FlutterError;
        public final int IsEnabledMessage;
        public final int IsEnabledMessageCompanion;
        public final boolean WakelockPlusApi;

        public AudioTrackConfig(int i, int i2, int i3, boolean z, boolean z2, int i4) {
            this.ColorUtils = i;
            this.IsEnabledMessageCompanion = i2;
            this.ColorUtilsCompanion = i3;
            this.WakelockPlusApi = z;
            this.FlutterError = z2;
            this.IsEnabledMessage = i4;
        }
    }

    public static final class ConfigurationException extends Exception {
        public final Format ColorUtils;

        public ConfigurationException(Throwable th, Format format) {
            super(th);
            this.ColorUtils = format;
        }

        public ConfigurationException(String str, Format format) {
            super(str);
            this.ColorUtils = format;
        }
    }

    public static final class InitializationException extends Exception {
        public final int ColorUtilsCompanion;
        public final Format FlutterError;
        public final boolean IsEnabledMessageCompanion;

        public InitializationException(int i, int i2, int i3, int i4, Format format, boolean z, Exception exc) {
            StringBuilder sb = new StringBuilder("AudioTrack init failed ");
            sb.append(i);
            sb.append(" Config(");
            sb.append(i2);
            sb.append(", ");
            sb.append(i3);
            sb.append(", ");
            sb.append(i4);
            sb.append(") ");
            sb.append(format);
            sb.append(z ? " (recoverable)" : "");
            super(sb.toString(), exc);
            this.ColorUtilsCompanion = i;
            this.IsEnabledMessageCompanion = z;
            this.FlutterError = format;
        }
    }

    public static final class WriteException extends Exception {
        public final boolean ColorUtils;
        public final int ColorUtilsCompanion;
        public final Format IsEnabledMessage;

        public WriteException(int i, Format format, boolean z) {
            StringBuilder sb = new StringBuilder("AudioTrack write failed: ");
            sb.append(i);
            super(sb.toString());
            this.ColorUtils = z;
            this.ColorUtilsCompanion = i;
            this.IsEnabledMessage = format;
        }
    }

    public static final class UnexpectedDiscontinuityException extends Exception {
        public final long ColorUtils;
        public final long FlutterError;

        public UnexpectedDiscontinuityException(long j, long j2) {
            StringBuilder sb = new StringBuilder("Unexpected audio track timestamp discontinuity: expected ");
            sb.append(j2);
            sb.append(", got ");
            sb.append(j);
            super(sb.toString());
            this.ColorUtils = j;
            this.FlutterError = j2;
        }
    }
}
