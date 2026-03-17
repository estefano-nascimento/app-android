package androidx.media3.common.audio;

import androidx.media3.common.Format;
import androidx.media3.common.util.Util;
import com.google.common.base.Objects;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes6.dex */
public interface AudioProcessor {
    public static final ByteBuffer IsEnabledMessageCompanion = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    AudioFormat ColorUtils(AudioFormat audioFormat) throws UnhandledAudioFormatException;

    boolean ColorUtils();

    void ColorUtilsCompanion();

    boolean FlutterError();

    ByteBuffer IsEnabledMessage();

    void IsEnabledMessage(ByteBuffer byteBuffer);

    void IsEnabledMessageCompanion();

    void WakelockPlusApi();

    public static final class AudioFormat {
        public static final AudioFormat IsEnabledMessage = new AudioFormat(-1, -1, -1);
        public final int ColorUtils;
        public final int ColorUtilsCompanion;
        public final int FlutterError;
        public final int IsEnabledMessageCompanion;

        public AudioFormat(Format format) {
            this(format.AudioAttributesImplBaseParcelizer, format.IPostMessageService, format.read);
        }

        public AudioFormat(int i, int i2, int i3) {
            this.ColorUtils = i;
            this.IsEnabledMessageCompanion = i2;
            this.FlutterError = i3;
            this.ColorUtilsCompanion = Util.WakelockPlusApiCompanioncodec2(i3) ? Util.IsEnabledMessage(i3, i2) : -1;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AudioFormat[sampleRate=");
            sb.append(this.ColorUtils);
            sb.append(", channelCount=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", encoding=");
            sb.append(this.FlutterError);
            sb.append(']');
            return sb.toString();
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AudioFormat)) {
                return false;
            }
            AudioFormat audioFormat = (AudioFormat) obj;
            return this.ColorUtils == audioFormat.ColorUtils && this.IsEnabledMessageCompanion == audioFormat.IsEnabledMessageCompanion && this.FlutterError == audioFormat.FlutterError;
        }

        public final int hashCode() {
            return Objects.hashCode(Integer.valueOf(this.ColorUtils), Integer.valueOf(this.IsEnabledMessageCompanion), Integer.valueOf(this.FlutterError));
        }
    }

    public static final class UnhandledAudioFormatException extends Exception {
        public final AudioFormat IsEnabledMessage;

        public UnhandledAudioFormatException(AudioFormat audioFormat) {
            this("Unhandled input format:", audioFormat);
        }

        public UnhandledAudioFormatException(String str, AudioFormat audioFormat) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" ");
            sb.append(audioFormat);
            super(sb.toString());
            this.IsEnabledMessage = audioFormat;
        }
    }
}
