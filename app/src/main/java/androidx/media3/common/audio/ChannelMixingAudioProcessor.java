package androidx.media3.common.audio;

import android.util.SparseArray;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Assertions;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelMixingAudioProcessor extends BaseAudioProcessor {
    private final SparseArray<ChannelMixingMatrix> FlutterError = new SparseArray<>();

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    protected final AudioProcessor.AudioFormat FlutterError(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (audioFormat.FlutterError != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        ChannelMixingMatrix channelMixingMatrix = this.FlutterError.get(audioFormat.IsEnabledMessageCompanion);
        if (channelMixingMatrix == null) {
            throw new AudioProcessor.UnhandledAudioFormatException("No mixing matrix for input channel count", audioFormat);
        }
        if (channelMixingMatrix.FlutterError) {
            return AudioProcessor.AudioFormat.IsEnabledMessage;
        }
        return new AudioProcessor.AudioFormat(audioFormat.ColorUtils, channelMixingMatrix.ColorUtilsCompanion, 2);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void IsEnabledMessage(ByteBuffer byteBuffer) {
        ChannelMixingMatrix channelMixingMatrix = (ChannelMixingMatrix) Assertions.IsEnabledMessageCompanion(this.FlutterError.get(this.ColorUtilsCompanion.IsEnabledMessageCompanion));
        int iRemaining = byteBuffer.remaining() / this.ColorUtilsCompanion.ColorUtilsCompanion;
        ByteBuffer byteBufferColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils.ColorUtilsCompanion * iRemaining);
        AudioMixingUtil.IsEnabledMessageCompanion(byteBuffer, this.ColorUtilsCompanion, byteBufferColorUtilsCompanion, this.ColorUtils, channelMixingMatrix, iRemaining);
        byteBufferColorUtilsCompanion.flip();
    }
}
