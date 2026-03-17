package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
final class TrimmingAudioProcessor extends androidx.media3.common.audio.BaseAudioProcessor {
    int FlutterError;
    int IsEnabledMessage;
    private int Messages_gKt;
    long ToggleMessage;
    private int ToggleMessageCompanion;
    private boolean WakelockPlusApi;
    private byte[] WakelockPlusApiCompanion = Util.ColorUtilsCompanion;

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final AudioProcessor.AudioFormat FlutterError(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (audioFormat.FlutterError != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        this.WakelockPlusApi = true;
        return (this.IsEnabledMessage == 0 && this.FlutterError == 0) ? AudioProcessor.AudioFormat.IsEnabledMessage : audioFormat;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void IsEnabledMessage(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        if (i == 0) {
            return;
        }
        int iMin = Math.min(i, this.Messages_gKt);
        this.ToggleMessage += (long) (iMin / this.ColorUtilsCompanion.ColorUtilsCompanion);
        this.Messages_gKt -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.Messages_gKt > 0) {
            return;
        }
        int i2 = i - iMin;
        int length = (this.ToggleMessageCompanion + i2) - this.WakelockPlusApiCompanion.length;
        ByteBuffer byteBufferColorUtilsCompanion = ColorUtilsCompanion(length);
        int iIsEnabledMessage = Util.IsEnabledMessage(length, 0, this.ToggleMessageCompanion);
        byteBufferColorUtilsCompanion.put(this.WakelockPlusApiCompanion, 0, iIsEnabledMessage);
        int iIsEnabledMessage2 = Util.IsEnabledMessage(length - iIsEnabledMessage, 0, i2);
        byteBuffer.limit(byteBuffer.position() + iIsEnabledMessage2);
        byteBufferColorUtilsCompanion.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i3 = i2 - iIsEnabledMessage2;
        int i4 = this.ToggleMessageCompanion - iIsEnabledMessage;
        this.ToggleMessageCompanion = i4;
        byte[] bArr = this.WakelockPlusApiCompanion;
        System.arraycopy(bArr, iIsEnabledMessage, bArr, 0, i4);
        byteBuffer.get(this.WakelockPlusApiCompanion, this.ToggleMessageCompanion, i3);
        this.ToggleMessageCompanion += i3;
        byteBufferColorUtilsCompanion.flip();
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor, androidx.media3.common.audio.AudioProcessor
    public final ByteBuffer IsEnabledMessage() {
        int i;
        if (super.FlutterError() && (i = this.ToggleMessageCompanion) > 0) {
            ColorUtilsCompanion(i).put(this.WakelockPlusApiCompanion, 0, this.ToggleMessageCompanion).flip();
            this.ToggleMessageCompanion = 0;
        }
        return super.IsEnabledMessage();
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor, androidx.media3.common.audio.AudioProcessor
    public final boolean FlutterError() {
        return super.FlutterError() && this.ToggleMessageCompanion == 0;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final void ToggleMessageCompanion() {
        if (this.WakelockPlusApi) {
            int i = this.ToggleMessageCompanion;
            if (i > 0) {
                this.ToggleMessage += (long) (i / this.ColorUtilsCompanion.ColorUtilsCompanion);
            }
            this.ToggleMessageCompanion = 0;
        }
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final void Messages_gKt() {
        if (this.WakelockPlusApi) {
            this.WakelockPlusApi = false;
            this.WakelockPlusApiCompanion = new byte[this.FlutterError * this.ColorUtilsCompanion.ColorUtilsCompanion];
            this.Messages_gKt = this.IsEnabledMessage * this.ColorUtilsCompanion.ColorUtilsCompanion;
        }
        this.ToggleMessageCompanion = 0;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final void WakelockPlusApiCompanion() {
        this.WakelockPlusApiCompanion = Util.ColorUtilsCompanion;
    }
}
