package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
final class ToFloatPcmAudioProcessor extends androidx.media3.common.audio.BaseAudioProcessor {
    private static final int FlutterError = Float.floatToIntBits(Float.NaN);

    ToFloatPcmAudioProcessor() {
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final AudioProcessor.AudioFormat FlutterError(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        int i = audioFormat.FlutterError;
        if (!Util.ArtificialStackFrames(i)) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        if (i != 4) {
            return new AudioProcessor.AudioFormat(audioFormat.ColorUtils, audioFormat.IsEnabledMessageCompanion, 4);
        }
        return AudioProcessor.AudioFormat.IsEnabledMessage;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void IsEnabledMessage(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferColorUtilsCompanion;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        int i2 = this.ColorUtilsCompanion.FlutterError;
        if (i2 == 21) {
            byteBufferColorUtilsCompanion = ColorUtilsCompanion((i / 3) * 4);
            while (iPosition < iLimit) {
                int iFloatToIntBits = Float.floatToIntBits((float) (((double) (((byteBuffer.get(iPosition) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 24))) * 4.656612875245797E-10d));
                if (iFloatToIntBits == FlutterError) {
                    iFloatToIntBits = Float.floatToIntBits(0.0f);
                }
                byteBufferColorUtilsCompanion.putInt(iFloatToIntBits);
                iPosition += 3;
            }
        } else if (i2 == 22) {
            byteBufferColorUtilsCompanion = ColorUtilsCompanion(i);
            while (iPosition < iLimit) {
                int iFloatToIntBits2 = Float.floatToIntBits((float) (((double) ((byteBuffer.get(iPosition) & 255) | ((byteBuffer.get(iPosition + 1) & 255) << 8) | ((byteBuffer.get(iPosition + 2) & 255) << 16) | ((byteBuffer.get(iPosition + 3) & 255) << 24))) * 4.656612875245797E-10d));
                if (iFloatToIntBits2 == FlutterError) {
                    iFloatToIntBits2 = Float.floatToIntBits(0.0f);
                }
                byteBufferColorUtilsCompanion.putInt(iFloatToIntBits2);
                iPosition += 4;
            }
        } else if (i2 == 1342177280) {
            byteBufferColorUtilsCompanion = ColorUtilsCompanion((i / 3) * 4);
            while (iPosition < iLimit) {
                int iFloatToIntBits3 = Float.floatToIntBits((float) (((double) (((byteBuffer.get(iPosition + 2) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 24))) * 4.656612875245797E-10d));
                if (iFloatToIntBits3 == FlutterError) {
                    iFloatToIntBits3 = Float.floatToIntBits(0.0f);
                }
                byteBufferColorUtilsCompanion.putInt(iFloatToIntBits3);
                iPosition += 3;
            }
        } else if (i2 == 1610612736) {
            byteBufferColorUtilsCompanion = ColorUtilsCompanion(i);
            while (iPosition < iLimit) {
                int iFloatToIntBits4 = Float.floatToIntBits((float) (((double) ((byteBuffer.get(iPosition + 3) & 255) | ((byteBuffer.get(iPosition + 2) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 24))) * 4.656612875245797E-10d));
                if (iFloatToIntBits4 == FlutterError) {
                    iFloatToIntBits4 = Float.floatToIntBits(0.0f);
                }
                byteBufferColorUtilsCompanion.putInt(iFloatToIntBits4);
                iPosition += 4;
            }
        } else {
            throw new IllegalStateException();
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferColorUtilsCompanion.flip();
    }
}
