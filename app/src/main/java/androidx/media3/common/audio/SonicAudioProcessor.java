package androidx.media3.common.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Assertions;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes6.dex */
public class SonicAudioProcessor implements AudioProcessor {
    private int ArtificialStackFrames;
    public long ColorUtils;
    public long ColorUtilsCompanion;
    private ShortBuffer ICustomTabsCallbackDefault;
    public Sonic Messages_gKt;
    private ByteBuffer ToggleMessage;
    public boolean WakelockPlusApi;
    private ByteBuffer WakelockPlusApiCompanionExternalSyntheticLambda0;
    private boolean WakelockPlusApiCompanioncodec2;
    public float ToggleMessageCompanion = 1.0f;
    public float WakelockPlusApiCompanion = 1.0f;
    private AudioProcessor.AudioFormat WakelockPlusApiCompanionExternalSyntheticLambda1 = AudioProcessor.AudioFormat.IsEnabledMessage;
    private AudioProcessor.AudioFormat WakelockPlusApiCodec = AudioProcessor.AudioFormat.IsEnabledMessage;
    public AudioProcessor.AudioFormat FlutterError = AudioProcessor.AudioFormat.IsEnabledMessage;
    public AudioProcessor.AudioFormat IsEnabledMessage = AudioProcessor.AudioFormat.IsEnabledMessage;

    public SonicAudioProcessor() {
        ByteBuffer byteBuffer = IsEnabledMessageCompanion;
        this.ToggleMessage = byteBuffer;
        this.ICustomTabsCallbackDefault = byteBuffer.asShortBuffer();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = IsEnabledMessageCompanion;
        this.ArtificialStackFrames = -1;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final AudioProcessor.AudioFormat ColorUtils(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (audioFormat.FlutterError != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        int i = this.ArtificialStackFrames;
        if (i == -1) {
            i = audioFormat.ColorUtils;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = audioFormat;
        AudioProcessor.AudioFormat audioFormat2 = new AudioProcessor.AudioFormat(i, audioFormat.IsEnabledMessageCompanion, 2);
        this.WakelockPlusApiCodec = audioFormat2;
        this.WakelockPlusApi = true;
        return audioFormat2;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final boolean ColorUtils() {
        return this.WakelockPlusApiCodec.ColorUtils != -1 && (Math.abs(this.ToggleMessageCompanion - 1.0f) >= 1.0E-4f || Math.abs(this.WakelockPlusApiCompanion - 1.0f) >= 1.0E-4f || this.WakelockPlusApiCodec.ColorUtils != this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void IsEnabledMessage(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            Sonic sonic = (Sonic) Assertions.FlutterError(this.Messages_gKt);
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.ColorUtils += (long) iRemaining;
            int iRemaining2 = shortBufferAsShortBuffer.remaining();
            int i = sonic.IsEnabledMessageCompanion;
            int i2 = iRemaining2 / i;
            short[] sArrIsEnabledMessage = sonic.IsEnabledMessage(sonic.IsEnabledMessage, sonic.ColorUtilsCompanion, i2);
            sonic.IsEnabledMessage = sArrIsEnabledMessage;
            shortBufferAsShortBuffer.get(sArrIsEnabledMessage, sonic.ColorUtilsCompanion * sonic.IsEnabledMessageCompanion, ((i * i2) * 2) / 2);
            sonic.ColorUtilsCompanion += i2;
            sonic.IsEnabledMessage();
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void IsEnabledMessageCompanion() {
        int i;
        Sonic sonic = this.Messages_gKt;
        if (sonic != null) {
            int i2 = sonic.ColorUtilsCompanion;
            float f = sonic._BOUNDARY;
            float f2 = sonic.WakelockPlusApiCompanionExternalSyntheticLambda0;
            int i3 = sonic.WakelockPlusApi + ((int) ((((i2 / (f / f2)) + sonic.ArtificialStackFrames) / (sonic.WakelockPlusApiCompanioncodec2 * f2)) + 0.5f));
            sonic.IsEnabledMessage = sonic.IsEnabledMessage(sonic.IsEnabledMessage, i2, (sonic.FlutterError * 2) + i2);
            int i4 = 0;
            while (true) {
                int i5 = sonic.FlutterError;
                int i6 = sonic.IsEnabledMessageCompanion;
                i = i5 * 2;
                if (i4 >= i * i6) {
                    break;
                }
                sonic.IsEnabledMessage[(i6 * i2) + i4] = 0;
                i4++;
            }
            sonic.ColorUtilsCompanion += i;
            sonic.IsEnabledMessage();
            if (sonic.WakelockPlusApi > i3) {
                sonic.WakelockPlusApi = i3;
            }
            sonic.ColorUtilsCompanion = 0;
            sonic.ICustomTabsCallback = 0;
            sonic.ArtificialStackFrames = 0;
        }
        this.WakelockPlusApiCompanioncodec2 = true;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void ColorUtilsCompanion() {
        if (ColorUtils()) {
            AudioProcessor.AudioFormat audioFormat = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            this.FlutterError = audioFormat;
            this.IsEnabledMessage = this.WakelockPlusApiCodec;
            if (this.WakelockPlusApi) {
                this.Messages_gKt = new Sonic(audioFormat.ColorUtils, this.FlutterError.IsEnabledMessageCompanion, this.ToggleMessageCompanion, this.WakelockPlusApiCompanion, this.IsEnabledMessage.ColorUtils);
            } else {
                Sonic sonic = this.Messages_gKt;
                if (sonic != null) {
                    sonic.ColorUtilsCompanion = 0;
                    sonic.WakelockPlusApi = 0;
                    sonic.ArtificialStackFrames = 0;
                    sonic.ToggleMessageCompanion = 0;
                    sonic.Messages_gKt = 0;
                    sonic.ICustomTabsCallback = 0;
                    sonic.WakelockPlusApiCodec = 0;
                    sonic.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
                    sonic.WakelockPlusApiCompanion = 0;
                    sonic.ColorUtils = 0;
                }
            }
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = IsEnabledMessageCompanion;
        this.ColorUtils = 0L;
        this.ColorUtilsCompanion = 0L;
        this.WakelockPlusApiCompanioncodec2 = false;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void WakelockPlusApi() {
        this.ToggleMessageCompanion = 1.0f;
        this.WakelockPlusApiCompanion = 1.0f;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = AudioProcessor.AudioFormat.IsEnabledMessage;
        this.WakelockPlusApiCodec = AudioProcessor.AudioFormat.IsEnabledMessage;
        this.FlutterError = AudioProcessor.AudioFormat.IsEnabledMessage;
        this.IsEnabledMessage = AudioProcessor.AudioFormat.IsEnabledMessage;
        ByteBuffer byteBuffer = IsEnabledMessageCompanion;
        this.ToggleMessage = byteBuffer;
        this.ICustomTabsCallbackDefault = byteBuffer.asShortBuffer();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = IsEnabledMessageCompanion;
        this.ArtificialStackFrames = -1;
        this.WakelockPlusApi = false;
        this.Messages_gKt = null;
        this.ColorUtils = 0L;
        this.ColorUtilsCompanion = 0L;
        this.WakelockPlusApiCompanioncodec2 = false;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final ByteBuffer IsEnabledMessage() {
        int i;
        Sonic sonic = this.Messages_gKt;
        if (sonic != null && (i = sonic.WakelockPlusApi * sonic.IsEnabledMessageCompanion * 2) > 0) {
            if (this.ToggleMessage.capacity() < i) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
                this.ToggleMessage = byteBufferOrder;
                this.ICustomTabsCallbackDefault = byteBufferOrder.asShortBuffer();
            } else {
                this.ToggleMessage.clear();
                this.ICustomTabsCallbackDefault.clear();
            }
            ShortBuffer shortBuffer = this.ICustomTabsCallbackDefault;
            int iMin = Math.min(shortBuffer.remaining() / sonic.IsEnabledMessageCompanion, sonic.WakelockPlusApi);
            shortBuffer.put(sonic.ToggleMessage, 0, sonic.IsEnabledMessageCompanion * iMin);
            int i2 = sonic.WakelockPlusApi - iMin;
            sonic.WakelockPlusApi = i2;
            short[] sArr = sonic.ToggleMessage;
            int i3 = sonic.IsEnabledMessageCompanion;
            System.arraycopy(sArr, iMin * i3, sArr, 0, i2 * i3);
            this.ColorUtilsCompanion += (long) i;
            this.ToggleMessage.limit(i);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = this.ToggleMessage;
        }
        ByteBuffer byteBuffer = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = IsEnabledMessageCompanion;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final boolean FlutterError() {
        Sonic sonic;
        return this.WakelockPlusApiCompanioncodec2 && ((sonic = this.Messages_gKt) == null || (sonic.WakelockPlusApi * sonic.IsEnabledMessageCompanion) * 2 == 0);
    }
}
