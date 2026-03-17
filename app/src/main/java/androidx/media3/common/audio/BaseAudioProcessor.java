package androidx.media3.common.audio;

import androidx.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseAudioProcessor implements AudioProcessor {
    private boolean FlutterError;
    private ByteBuffer IsEnabledMessage = IsEnabledMessageCompanion;
    private ByteBuffer ToggleMessage = IsEnabledMessageCompanion;
    private AudioProcessor.AudioFormat Messages_gKt = AudioProcessor.AudioFormat.IsEnabledMessage;
    private AudioProcessor.AudioFormat WakelockPlusApiCompanion = AudioProcessor.AudioFormat.IsEnabledMessage;
    protected AudioProcessor.AudioFormat ColorUtilsCompanion = AudioProcessor.AudioFormat.IsEnabledMessage;
    protected AudioProcessor.AudioFormat ColorUtils = AudioProcessor.AudioFormat.IsEnabledMessage;

    protected void Messages_gKt() {
    }

    protected void ToggleMessageCompanion() {
    }

    protected void WakelockPlusApiCompanion() {
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final AudioProcessor.AudioFormat ColorUtils(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        this.Messages_gKt = audioFormat;
        this.WakelockPlusApiCompanion = FlutterError(audioFormat);
        return ColorUtils() ? this.WakelockPlusApiCompanion : AudioProcessor.AudioFormat.IsEnabledMessage;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public boolean ColorUtils() {
        return this.WakelockPlusApiCompanion != AudioProcessor.AudioFormat.IsEnabledMessage;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void IsEnabledMessageCompanion() {
        this.FlutterError = true;
        ToggleMessageCompanion();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public ByteBuffer IsEnabledMessage() {
        ByteBuffer byteBuffer = this.ToggleMessage;
        this.ToggleMessage = IsEnabledMessageCompanion;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public boolean FlutterError() {
        return this.FlutterError && this.ToggleMessage == IsEnabledMessageCompanion;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void ColorUtilsCompanion() {
        this.ToggleMessage = IsEnabledMessageCompanion;
        this.FlutterError = false;
        this.ColorUtilsCompanion = this.Messages_gKt;
        this.ColorUtils = this.WakelockPlusApiCompanion;
        Messages_gKt();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void WakelockPlusApi() {
        ColorUtilsCompanion();
        this.IsEnabledMessage = IsEnabledMessageCompanion;
        this.Messages_gKt = AudioProcessor.AudioFormat.IsEnabledMessage;
        this.WakelockPlusApiCompanion = AudioProcessor.AudioFormat.IsEnabledMessage;
        this.ColorUtilsCompanion = AudioProcessor.AudioFormat.IsEnabledMessage;
        this.ColorUtils = AudioProcessor.AudioFormat.IsEnabledMessage;
        WakelockPlusApiCompanion();
    }

    protected final ByteBuffer ColorUtilsCompanion(int i) {
        if (this.IsEnabledMessage.capacity() < i) {
            this.IsEnabledMessage = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.IsEnabledMessage.clear();
        }
        ByteBuffer byteBuffer = this.IsEnabledMessage;
        this.ToggleMessage = byteBuffer;
        return byteBuffer;
    }

    protected final boolean ToggleMessage() {
        return this.ToggleMessage.hasRemaining();
    }

    protected AudioProcessor.AudioFormat FlutterError(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        return AudioProcessor.AudioFormat.IsEnabledMessage;
    }
}
