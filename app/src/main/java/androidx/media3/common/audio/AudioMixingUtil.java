package androidx.media3.common.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class AudioMixingUtil {
    public static ByteBuffer IsEnabledMessageCompanion(ByteBuffer byteBuffer, AudioProcessor.AudioFormat audioFormat, ByteBuffer byteBuffer2, AudioProcessor.AudioFormat audioFormat2, ChannelMixingMatrix channelMixingMatrix, int i) {
        AudioProcessor.AudioFormat audioFormat3;
        boolean z;
        float fColorUtilsCompanion;
        if (audioFormat.FlutterError == 2) {
            audioFormat3 = audioFormat2;
            z = true;
        } else {
            audioFormat3 = audioFormat2;
            z = false;
        }
        boolean z2 = audioFormat3.FlutterError == 2;
        int i2 = channelMixingMatrix.ColorUtils;
        int i3 = channelMixingMatrix.ColorUtilsCompanion;
        float[] fArr = new float[i2];
        float[] fArr2 = new float[i3];
        for (int i4 = 0; i4 < i; i4++) {
            for (int i5 = 0; i5 < i2; i5++) {
                if (z2) {
                    if (z) {
                        fColorUtilsCompanion = byteBuffer.getShort();
                    } else {
                        float f = byteBuffer.getFloat();
                        fColorUtilsCompanion = Util.ColorUtilsCompanion((f >= 0.0f ? 32767 : 32768) * f, -32768.0f, 32767.0f);
                    }
                } else if (z) {
                    short s = byteBuffer.getShort();
                    fColorUtilsCompanion = s / (s >= 0 ? 32767 : 32768);
                } else {
                    fColorUtilsCompanion = byteBuffer.getFloat();
                }
                fArr[i5] = fColorUtilsCompanion;
            }
            for (int i6 = 0; i6 < i3; i6++) {
                for (int i7 = 0; i7 < i2; i7++) {
                    fArr2[i6] = fArr2[i6] + (fArr[i7] * channelMixingMatrix.IsEnabledMessageCompanion[(channelMixingMatrix.ColorUtilsCompanion * i7) + i6]);
                }
                if (z2) {
                    byteBuffer2.putShort((short) Util.ColorUtilsCompanion(fArr2[i6], -32768.0f, 32767.0f));
                } else {
                    byteBuffer2.putFloat(Util.ColorUtilsCompanion(fArr2[i6], -1.0f, 1.0f));
                }
                fArr2[i6] = 0.0f;
            }
        }
        return byteBuffer2;
    }

    private AudioMixingUtil() {
    }
}
