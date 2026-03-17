package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class SilenceSkippingAudioProcessor extends androidx.media3.common.audio.BaseAudioProcessor {
    private final long ArtificialStackFrames;
    boolean FlutterError;
    long IsEnabledMessage;
    private int Messages_gKt;
    private byte[] ToggleMessage;
    private byte[] ToggleMessageCompanion;
    private int WakelockPlusApi;
    private final float WakelockPlusApiCodec;
    private final long WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private int WakelockPlusApiCompanioncodec2;
    private final short _BOUNDARY;
    private int _CREATION;

    public SilenceSkippingAudioProcessor() {
        this((byte) 0);
    }

    private SilenceSkippingAudioProcessor(byte b) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
        this.WakelockPlusApiCompanioncodec2 = 0;
        this.Messages_gKt = 0;
        Assertions.ColorUtilsCompanion(true);
        this.ArtificialStackFrames = 100000L;
        this.WakelockPlusApiCodec = 0.2f;
        this.WakelockPlusApiCompanion = 2000000L;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 10;
        this._BOUNDARY = com.appsamurai.storyly.exoplayer2.core.audio.SilenceSkippingAudioProcessor.DEFAULT_SILENCE_THRESHOLD_LEVEL;
        this.ToggleMessageCompanion = Util.ColorUtilsCompanion;
        this.ToggleMessage = Util.ColorUtilsCompanion;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final AudioProcessor.AudioFormat FlutterError(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (audioFormat.FlutterError == 2) {
            return audioFormat.ColorUtils == -1 ? AudioProcessor.AudioFormat.IsEnabledMessage : audioFormat;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor, androidx.media3.common.audio.AudioProcessor
    public final boolean ColorUtils() {
        return super.ColorUtils() && this.FlutterError;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void IsEnabledMessage(ByteBuffer byteBuffer) {
        int iLimit;
        int iPosition;
        while (byteBuffer.hasRemaining() && !ToggleMessage()) {
            int i = this._CREATION;
            if (i == 0) {
                int iLimit2 = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit2, byteBuffer.position() + this.ToggleMessageCompanion.length));
                int iLimit3 = byteBuffer.limit() - 1;
                while (true) {
                    if (iLimit3 >= byteBuffer.position()) {
                        if (FlutterError(byteBuffer.get(iLimit3), byteBuffer.get(iLimit3 - 1))) {
                            int i2 = this.WakelockPlusApi;
                            iPosition = ((iLimit3 / i2) * i2) + i2;
                            break;
                        }
                        iLimit3 -= 2;
                    } else {
                        iPosition = byteBuffer.position();
                        break;
                    }
                }
                if (iPosition == byteBuffer.position()) {
                    this._CREATION = 1;
                } else {
                    byteBuffer.limit(Math.min(iPosition, byteBuffer.capacity()));
                    ColorUtilsCompanion(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(iLimit2);
            } else {
                if (i != 1) {
                    throw new IllegalStateException();
                }
                Assertions.FlutterError(this.WakelockPlusApiCompanioncodec2 < this.ToggleMessageCompanion.length);
                int iLimit4 = byteBuffer.limit();
                int iPosition2 = byteBuffer.position() + 1;
                while (true) {
                    if (iPosition2 < byteBuffer.limit()) {
                        if (FlutterError(byteBuffer.get(iPosition2), byteBuffer.get(iPosition2 - 1))) {
                            int i3 = this.WakelockPlusApi;
                            iLimit = i3 * (iPosition2 / i3);
                            break;
                        }
                        iPosition2 += 2;
                    } else {
                        iLimit = byteBuffer.limit();
                        break;
                    }
                }
                int iPosition3 = iLimit - byteBuffer.position();
                int length = this.WakelockPlusApiCompanioncodec2;
                int i4 = this.Messages_gKt;
                byte[] bArr = this.ToggleMessageCompanion;
                int length2 = length + i4;
                if (length2 < bArr.length) {
                    length = bArr.length;
                } else {
                    length2 = i4 - (bArr.length - length);
                }
                int i5 = length - length2;
                boolean z = iLimit < iLimit4;
                int iMin = Math.min(iPosition3, i5);
                byteBuffer.limit(byteBuffer.position() + iMin);
                byteBuffer.get(this.ToggleMessageCompanion, length2, iMin);
                int i6 = this.Messages_gKt + iMin;
                this.Messages_gKt = i6;
                Assertions.FlutterError(i6 <= this.ToggleMessageCompanion.length);
                boolean z2 = z && iPosition3 < i5;
                FlutterError(z2);
                if (z2) {
                    this._CREATION = 0;
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
                }
                byteBuffer.limit(iLimit4);
            }
        }
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final void ToggleMessageCompanion() {
        if (this.Messages_gKt > 0) {
            FlutterError(true);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
        }
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final void Messages_gKt() {
        if (ColorUtils()) {
            this.WakelockPlusApi = this.ColorUtilsCompanion.IsEnabledMessageCompanion * 2;
            int i = ((int) ((this.ArtificialStackFrames * ((long) this.ColorUtilsCompanion.ColorUtils)) / 1000000)) / 2;
            int i2 = this.WakelockPlusApi;
            int i3 = (i / i2) * i2 * 2;
            if (this.ToggleMessageCompanion.length != i3) {
                this.ToggleMessageCompanion = new byte[i3];
                this.ToggleMessage = new byte[i3];
            }
        }
        this._CREATION = 0;
        this.IsEnabledMessage = 0L;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
        this.WakelockPlusApiCompanioncodec2 = 0;
        this.Messages_gKt = 0;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final void WakelockPlusApiCompanion() {
        this.FlutterError = false;
        this.ToggleMessageCompanion = Util.ColorUtilsCompanion;
        this.ToggleMessage = Util.ColorUtilsCompanion;
    }

    private void FlutterError(boolean z) {
        int length;
        int iIsEnabledMessage;
        int i = this.Messages_gKt;
        byte[] bArr = this.ToggleMessageCompanion;
        if (i == bArr.length || z) {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 == 0) {
                if (z) {
                    FlutterError(i, 3);
                    length = i;
                } else {
                    Assertions.FlutterError(i >= bArr.length / 2);
                    length = this.ToggleMessageCompanion.length / 2;
                    FlutterError(length, 0);
                }
                iIsEnabledMessage = length;
            } else if (z) {
                int length2 = i - (bArr.length / 2);
                int length3 = bArr.length / 2;
                int iIsEnabledMessage2 = IsEnabledMessage(length2) + (this.ToggleMessageCompanion.length / 2);
                FlutterError(iIsEnabledMessage2, 2);
                length = length2 + length3;
                iIsEnabledMessage = iIsEnabledMessage2;
            } else {
                length = i - (bArr.length / 2);
                iIsEnabledMessage = IsEnabledMessage(length);
                FlutterError(iIsEnabledMessage, 1);
            }
            boolean z2 = length % this.WakelockPlusApi == 0;
            StringBuilder sb = new StringBuilder("bytesConsumed is not aligned to frame size: %s");
            sb.append(length);
            Assertions.ColorUtilsCompanion(z2, sb.toString());
            Assertions.FlutterError(i >= iIsEnabledMessage);
            this.Messages_gKt -= length;
            int i2 = this.WakelockPlusApiCompanioncodec2 + length;
            this.WakelockPlusApiCompanioncodec2 = i2;
            this.WakelockPlusApiCompanioncodec2 = i2 % this.ToggleMessageCompanion.length;
            int i3 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            int i4 = this.WakelockPlusApi;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 + (iIsEnabledMessage / i4);
            this.IsEnabledMessage += (long) ((length - iIsEnabledMessage) / i4);
        }
    }

    private void ColorUtilsCompanion(byte[] bArr, int i, int i2) {
        int i3;
        boolean z = i % this.WakelockPlusApi == 0;
        StringBuilder sb = new StringBuilder("byteOutput size is not aligned to frame size ");
        sb.append(i);
        Assertions.FlutterError(z, sb.toString());
        if (i2 != 3) {
            for (int i4 = 0; i4 < i; i4 += 2) {
                int i5 = i4 + 1;
                int i6 = (bArr[i5] << 8) | (bArr[i4] & 255);
                if (i2 == 0) {
                    i3 = (((this.WakelockPlusApiCompanionExternalSyntheticLambda1 - 100) * ((i4 * 1000) / (i - 1))) / 1000) + 100;
                } else if (i2 == 2) {
                    int i7 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    i3 = i7 + ((((100 - i7) * (i4 * 1000)) / (i - 1)) / 1000);
                } else {
                    i3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                }
                int i8 = (i6 * i3) / 100;
                if (i8 >= 32767) {
                    bArr[i4] = -1;
                    bArr[i5] = 127;
                } else if (i8 <= -32768) {
                    bArr[i4] = 0;
                    bArr[i5] = -128;
                } else {
                    bArr[i4] = (byte) (i8 & 255);
                    bArr[i5] = (byte) (i8 >> 8);
                }
            }
        }
        ColorUtilsCompanion(i).put(bArr, 0, i).flip();
    }

    private void FlutterError(int i, int i2) {
        if (i == 0) {
            return;
        }
        Assertions.ColorUtilsCompanion(this.Messages_gKt >= i);
        if (i2 == 2) {
            int i3 = this.WakelockPlusApiCompanioncodec2;
            int i4 = this.Messages_gKt;
            byte[] bArr = this.ToggleMessageCompanion;
            int i5 = i3 + i4;
            if (i5 <= bArr.length) {
                System.arraycopy(bArr, i5 - i, this.ToggleMessage, 0, i);
            } else {
                int length = i4 - (bArr.length - i3);
                if (length >= i) {
                    System.arraycopy(bArr, length - i, this.ToggleMessage, 0, i);
                } else {
                    int i6 = i - length;
                    System.arraycopy(bArr, bArr.length - i6, this.ToggleMessage, 0, i6);
                    System.arraycopy(this.ToggleMessageCompanion, 0, this.ToggleMessage, i6, length);
                }
            }
        } else {
            int i7 = this.WakelockPlusApiCompanioncodec2;
            byte[] bArr2 = this.ToggleMessageCompanion;
            if (i7 + i <= bArr2.length) {
                System.arraycopy(bArr2, i7, this.ToggleMessage, 0, i);
            } else {
                int length2 = bArr2.length - i7;
                System.arraycopy(bArr2, i7, this.ToggleMessage, 0, length2);
                System.arraycopy(this.ToggleMessageCompanion, 0, this.ToggleMessage, length2, i - length2);
            }
        }
        boolean z = i % this.WakelockPlusApi == 0;
        StringBuilder sb = new StringBuilder("sizeToOutput is not aligned to frame size: ");
        sb.append(i);
        Assertions.FlutterError(z, sb.toString());
        Assertions.FlutterError(this.WakelockPlusApiCompanioncodec2 < this.ToggleMessageCompanion.length);
        ColorUtilsCompanion(this.ToggleMessage, i, i2);
    }

    private boolean FlutterError(byte b, byte b2) {
        return Math.abs((b << 8) | (b2 & 255)) > this._BOUNDARY;
    }

    private int IsEnabledMessage(int i) {
        int length = ((((int) ((this.WakelockPlusApiCompanion * ((long) this.ColorUtilsCompanion.ColorUtils)) / 1000000)) - this.WakelockPlusApiCompanionExternalSyntheticLambda0) * this.WakelockPlusApi) - (this.ToggleMessageCompanion.length / 2);
        Assertions.FlutterError(length >= 0);
        int iMin = (int) Math.min((i * this.WakelockPlusApiCodec) + 0.5f, length);
        int i2 = this.WakelockPlusApi;
        return (iMin / i2) * i2;
    }
}
