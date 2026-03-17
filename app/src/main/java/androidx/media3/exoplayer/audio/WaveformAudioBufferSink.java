package androidx.media3.exoplayer.audio;

import android.util.SparseArray;
import androidx.media3.common.audio.AudioMixingUtil;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.ChannelMixingMatrix;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.audio.TeeAudioProcessor;
import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public class WaveformAudioBufferSink implements TeeAudioProcessor.AudioBufferSink {
    private AudioProcessor.AudioFormat ColorUtils;
    private final Listener ColorUtilsCompanion;
    private AudioProcessor.AudioFormat FlutterError;
    private final int IsEnabledMessage;
    private ChannelMixingMatrix IsEnabledMessageCompanion;
    private int ToggleMessage;
    private final SparseArray<WaveformBar> ToggleMessageCompanion;
    private final ByteBuffer WakelockPlusApi;

    public interface Listener {
    }

    public static class WaveformBar {
        float ColorUtils = 1.0f;
        float ColorUtilsCompanion = -1.0f;
        double FlutterError;
        int IsEnabledMessageCompanion;
    }

    @Override // androidx.media3.exoplayer.audio.TeeAudioProcessor.AudioBufferSink
    public final void ColorUtilsCompanion(int i, int i2, int i3) {
        this.ToggleMessage = i / this.IsEnabledMessage;
        this.FlutterError = new AudioProcessor.AudioFormat(i, i2, i3);
        this.ColorUtils = new AudioProcessor.AudioFormat(i, this.ToggleMessageCompanion.size(), 4);
        this.IsEnabledMessageCompanion = ChannelMixingMatrix.FlutterError(i2, this.ToggleMessageCompanion.size());
    }

    @Override // androidx.media3.exoplayer.audio.TeeAudioProcessor.AudioBufferSink
    public final void FlutterError(ByteBuffer byteBuffer) {
        Assertions.IsEnabledMessageCompanion(this.FlutterError);
        Assertions.IsEnabledMessageCompanion(this.ColorUtils);
        Assertions.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
        while (byteBuffer.hasRemaining()) {
            this.WakelockPlusApi.rewind();
            AudioMixingUtil.IsEnabledMessageCompanion(byteBuffer, this.FlutterError, this.WakelockPlusApi, this.ColorUtils, this.IsEnabledMessageCompanion, 1);
            this.WakelockPlusApi.rewind();
            for (int i = 0; i < this.ToggleMessageCompanion.size(); i++) {
                WaveformBar waveformBar = this.ToggleMessageCompanion.get(i);
                float f = this.WakelockPlusApi.getFloat();
                Preconditions.checkArgument(f >= -1.0f && f <= 1.0f);
                waveformBar.ColorUtils = Math.min(waveformBar.ColorUtils, f);
                waveformBar.ColorUtilsCompanion = Math.max(waveformBar.ColorUtilsCompanion, f);
                double d = f;
                waveformBar.FlutterError += d * d;
                waveformBar.IsEnabledMessageCompanion++;
                if (waveformBar.IsEnabledMessageCompanion >= this.ToggleMessage) {
                    this.ToggleMessageCompanion.put(i, new WaveformBar());
                }
            }
        }
    }
}
