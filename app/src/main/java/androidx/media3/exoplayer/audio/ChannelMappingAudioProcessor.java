package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Assertions;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
final class ChannelMappingAudioProcessor extends androidx.media3.common.audio.BaseAudioProcessor {
    int[] FlutterError;
    private int[] IsEnabledMessage;

    ChannelMappingAudioProcessor() {
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final AudioProcessor.AudioFormat FlutterError(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        int[] iArr = this.FlutterError;
        if (iArr == null) {
            return AudioProcessor.AudioFormat.IsEnabledMessage;
        }
        if (audioFormat.FlutterError != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        boolean z = audioFormat.IsEnabledMessageCompanion != iArr.length;
        int i = 0;
        while (i < iArr.length) {
            int i2 = iArr[i];
            if (i2 >= audioFormat.IsEnabledMessageCompanion) {
                throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
            }
            z |= i2 != i;
            i++;
        }
        if (z) {
            return new AudioProcessor.AudioFormat(audioFormat.ColorUtils, iArr.length, 2);
        }
        return AudioProcessor.AudioFormat.IsEnabledMessage;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void IsEnabledMessage(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) Assertions.FlutterError(this.IsEnabledMessage);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferColorUtilsCompanion = ColorUtilsCompanion(((iLimit - iPosition) / this.ColorUtilsCompanion.ColorUtilsCompanion) * this.ColorUtils.ColorUtilsCompanion);
        while (iPosition < iLimit) {
            for (int i : iArr) {
                byteBufferColorUtilsCompanion.putShort(byteBuffer.getShort((i * 2) + iPosition));
            }
            iPosition += this.ColorUtilsCompanion.ColorUtilsCompanion;
        }
        byteBuffer.position(iLimit);
        byteBufferColorUtilsCompanion.flip();
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final void WakelockPlusApiCompanion() {
        this.IsEnabledMessage = null;
        this.FlutterError = null;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final void Messages_gKt() {
        this.IsEnabledMessage = this.FlutterError;
    }
}
