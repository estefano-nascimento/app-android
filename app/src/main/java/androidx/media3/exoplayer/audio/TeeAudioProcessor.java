package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.appsamurai.storyly.exoplayer2.extractor.audio.WavUtil;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class TeeAudioProcessor extends androidx.media3.common.audio.BaseAudioProcessor {
    private final AudioBufferSink IsEnabledMessage;

    public interface AudioBufferSink {
        void ColorUtilsCompanion(int i, int i2, int i3);

        void FlutterError(ByteBuffer byteBuffer);
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final AudioProcessor.AudioFormat FlutterError(AudioProcessor.AudioFormat audioFormat) {
        return audioFormat;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void IsEnabledMessage(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        if (iRemaining == 0) {
            return;
        }
        this.IsEnabledMessage.FlutterError(Util.IsEnabledMessageCompanion(byteBuffer));
        ColorUtilsCompanion(iRemaining).put(byteBuffer).flip();
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final void Messages_gKt() {
        WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final void ToggleMessageCompanion() {
        WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final void WakelockPlusApiCompanion() {
        WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    private void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        if (ColorUtils()) {
            this.IsEnabledMessage.ColorUtilsCompanion(this.ColorUtilsCompanion.ColorUtils, this.ColorUtilsCompanion.IsEnabledMessageCompanion, this.ColorUtilsCompanion.FlutterError);
        }
    }

    public static final class WavFileAudioBufferSink implements AudioBufferSink {
        private int ColorUtils;
        private int ColorUtilsCompanion;
        private int FlutterError;
        private int IsEnabledMessage;
        private final String IsEnabledMessageCompanion;
        private RandomAccessFile Messages_gKt;
        private final byte[] ToggleMessage;
        private final ByteBuffer ToggleMessageCompanion;
        private int WakelockPlusApiCompanion;

        @Override // androidx.media3.exoplayer.audio.TeeAudioProcessor.AudioBufferSink
        public final void ColorUtilsCompanion(int i, int i2, int i3) {
            try {
                RandomAccessFile randomAccessFile = this.Messages_gKt;
                if (randomAccessFile != null) {
                    try {
                        this.ToggleMessageCompanion.clear();
                        this.ToggleMessageCompanion.putInt(this.FlutterError - 8);
                        randomAccessFile.seek(4L);
                        randomAccessFile.write(this.ToggleMessage, 0, 4);
                        this.ToggleMessageCompanion.clear();
                        this.ToggleMessageCompanion.putInt(this.FlutterError - 44);
                        randomAccessFile.seek(40L);
                        randomAccessFile.write(this.ToggleMessage, 0, 4);
                    } catch (IOException e) {
                        Log.IsEnabledMessage("WaveFileAudioBufferSink", "Error updating file size", e);
                    }
                    try {
                        randomAccessFile.close();
                        this.Messages_gKt = null;
                    } catch (Throwable th) {
                        this.Messages_gKt = null;
                        throw th;
                    }
                }
            } catch (IOException e2) {
                Log.ColorUtilsCompanion("WaveFileAudioBufferSink", "Error resetting", e2);
            }
            this.WakelockPlusApiCompanion = i;
            this.IsEnabledMessage = i2;
            this.ColorUtils = i3;
        }

        @Override // androidx.media3.exoplayer.audio.TeeAudioProcessor.AudioBufferSink
        public final void FlutterError(ByteBuffer byteBuffer) {
            try {
                if (this.Messages_gKt == null) {
                    int i = this.ColorUtilsCompanion;
                    this.ColorUtilsCompanion = i + 1;
                    RandomAccessFile randomAccessFile = new RandomAccessFile(Util.IsEnabledMessage("%s-%04d.wav", this.IsEnabledMessageCompanion, Integer.valueOf(i)), "rw");
                    randomAccessFile.writeInt(WavUtil.RIFF_FOURCC);
                    randomAccessFile.writeInt(-1);
                    randomAccessFile.writeInt(WavUtil.WAVE_FOURCC);
                    randomAccessFile.writeInt(WavUtil.FMT_FOURCC);
                    this.ToggleMessageCompanion.clear();
                    this.ToggleMessageCompanion.putInt(16);
                    this.ToggleMessageCompanion.putShort((short) androidx.media3.extractor.WavUtil.FlutterError(this.ColorUtils));
                    this.ToggleMessageCompanion.putShort((short) this.IsEnabledMessage);
                    this.ToggleMessageCompanion.putInt(this.WakelockPlusApiCompanion);
                    int iIsEnabledMessage = Util.IsEnabledMessage(this.ColorUtils, this.IsEnabledMessage);
                    this.ToggleMessageCompanion.putInt(this.WakelockPlusApiCompanion * iIsEnabledMessage);
                    this.ToggleMessageCompanion.putShort((short) iIsEnabledMessage);
                    this.ToggleMessageCompanion.putShort((short) ((iIsEnabledMessage * 8) / this.IsEnabledMessage));
                    randomAccessFile.write(this.ToggleMessage, 0, this.ToggleMessageCompanion.position());
                    randomAccessFile.writeInt(1684108385);
                    randomAccessFile.writeInt(-1);
                    this.Messages_gKt = randomAccessFile;
                    this.FlutterError = 44;
                }
                RandomAccessFile randomAccessFile2 = (RandomAccessFile) Assertions.FlutterError(this.Messages_gKt);
                while (byteBuffer.hasRemaining()) {
                    int iMin = Math.min(byteBuffer.remaining(), this.ToggleMessage.length);
                    byteBuffer.get(this.ToggleMessage, 0, iMin);
                    randomAccessFile2.write(this.ToggleMessage, 0, iMin);
                    this.FlutterError += iMin;
                }
            } catch (IOException e) {
                Log.ColorUtilsCompanion("WaveFileAudioBufferSink", "Error writing data", e);
            }
        }
    }
}
