package androidx.media3.common.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.LongArray;
import androidx.media3.common.util.LongArrayQueue;
import androidx.media3.common.util.TimestampConsumer;
import androidx.media3.common.util.Util;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.NoSuchElementException;
import java.util.Queue;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes6.dex */
public final class SpeedChangingAudioProcessor extends BaseAudioProcessor {
    private final Queue<TimestampConsumer> ArtificialStackFrames;
    private float FlutterError;
    private final SpeedProvider ICustomTabsCallbackDefault;
    private long IsEnabledMessage;
    private long Messages_gKt;
    private boolean ToggleMessage;
    private long ToggleMessageCompanion;
    private long WakelockPlusApi;
    private LongArray WakelockPlusApiCodec;
    private LongArray WakelockPlusApiCompanion;
    private final SynchronizedSonicAudioProcessor WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final LongArrayQueue WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Object WakelockPlusApiCompanioncodec2;

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final AudioProcessor.AudioFormat FlutterError(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils(audioFormat);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void IsEnabledMessage(ByteBuffer byteBuffer) {
        int iFlutterError;
        long jColorUtils = Util.ColorUtils(this.IsEnabledMessage, 1000000L, ((long) this.ColorUtilsCompanion.ColorUtilsCompanion) * ((long) this.ColorUtilsCompanion.ColorUtils));
        float fIsEnabledMessage = this.ICustomTabsCallbackDefault.IsEnabledMessage();
        synchronized (this.WakelockPlusApiCompanioncodec2) {
            if (fIsEnabledMessage != this.FlutterError) {
                LongArray longArray = this.WakelockPlusApiCodec;
                long jColorUtils2 = longArray.ColorUtils(longArray.ColorUtils - 1);
                LongArray longArray2 = this.WakelockPlusApiCompanion;
                long jColorUtils3 = longArray2.ColorUtils(longArray2.ColorUtils - 1);
                this.WakelockPlusApiCompanion.ColorUtilsCompanion(jColorUtils);
                LongArray longArray3 = this.WakelockPlusApiCodec;
                long jIsEnabledMessageCompanion = jColorUtils - jColorUtils3;
                if (WakelockPlusApiCodec()) {
                    jIsEnabledMessageCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion(jIsEnabledMessageCompanion);
                }
                longArray3.ColorUtilsCompanion(jColorUtils2 + jIsEnabledMessageCompanion);
                this.FlutterError = fIsEnabledMessage;
                if (WakelockPlusApiCodec()) {
                    SynchronizedSonicAudioProcessor synchronizedSonicAudioProcessor = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    synchronized (synchronizedSonicAudioProcessor.IsEnabledMessage) {
                        SonicAudioProcessor sonicAudioProcessor = synchronizedSonicAudioProcessor.FlutterError;
                        if (sonicAudioProcessor.ToggleMessageCompanion != fIsEnabledMessage) {
                            sonicAudioProcessor.ToggleMessageCompanion = fIsEnabledMessage;
                            sonicAudioProcessor.WakelockPlusApi = true;
                        }
                    }
                    SynchronizedSonicAudioProcessor synchronizedSonicAudioProcessor2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    synchronized (synchronizedSonicAudioProcessor2.IsEnabledMessage) {
                        SonicAudioProcessor sonicAudioProcessor2 = synchronizedSonicAudioProcessor2.FlutterError;
                        if (sonicAudioProcessor2.WakelockPlusApiCompanion != fIsEnabledMessage) {
                            sonicAudioProcessor2.WakelockPlusApiCompanion = fIsEnabledMessage;
                            sonicAudioProcessor2.WakelockPlusApi = true;
                        }
                    }
                }
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion();
                this.ToggleMessage = false;
                super.IsEnabledMessage();
            }
        }
        int iLimit = byteBuffer.limit();
        long jColorUtils4 = this.ICustomTabsCallbackDefault.ColorUtils();
        if (jColorUtils4 != C.TIME_UNSET) {
            iFlutterError = (int) Util.FlutterError(jColorUtils4 - jColorUtils, ((long) this.ColorUtilsCompanion.ColorUtils) * ((long) this.ColorUtilsCompanion.ColorUtilsCompanion), 1000000L, RoundingMode.CEILING);
            int i = this.ColorUtilsCompanion.ColorUtilsCompanion - (iFlutterError % this.ColorUtilsCompanion.ColorUtilsCompanion);
            if (i != this.ColorUtilsCompanion.ColorUtilsCompanion) {
                iFlutterError += i;
            }
            byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + iFlutterError));
        } else {
            iFlutterError = -1;
        }
        long jPosition = byteBuffer.position();
        if (WakelockPlusApiCodec()) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(byteBuffer);
            if (iFlutterError != -1 && ((long) byteBuffer.position()) - jPosition == iFlutterError) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion();
                this.ToggleMessage = true;
            }
        } else {
            ByteBuffer byteBufferColorUtilsCompanion = ColorUtilsCompanion(byteBuffer.remaining());
            if (byteBuffer.hasRemaining()) {
                byteBufferColorUtilsCompanion.put(byteBuffer);
            }
            byteBufferColorUtilsCompanion.flip();
        }
        this.IsEnabledMessage += ((long) byteBuffer.position()) - jPosition;
        synchronized (this.WakelockPlusApiCompanioncodec2) {
            if (WakelockPlusApiCodec()) {
                long jColorUtils5 = Util.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda0.Messages_gKt(), 1000000L, ((long) this.ColorUtilsCompanion.ColorUtils) * ((long) this.ColorUtilsCompanion.ColorUtilsCompanion));
                LongArray longArray4 = this.WakelockPlusApiCompanion;
                this.ToggleMessageCompanion = longArray4.ColorUtils(longArray4.ColorUtils - 1) + jColorUtils5;
            } else {
                this.ToggleMessageCompanion = Util.ColorUtils(this.IsEnabledMessage, 1000000L, ((long) this.ColorUtilsCompanion.ColorUtils) * ((long) this.ColorUtilsCompanion.ColorUtilsCompanion));
            }
        }
        byteBuffer.limit(iLimit);
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    protected final void ToggleMessageCompanion() {
        if (this.ToggleMessage) {
            return;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion();
        this.ToggleMessage = true;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor, androidx.media3.common.audio.AudioProcessor
    public final ByteBuffer IsEnabledMessage() {
        long jRound;
        ByteBuffer byteBufferIsEnabledMessage = WakelockPlusApiCodec() ? this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage() : super.IsEnabledMessage();
        synchronized (this.WakelockPlusApiCompanioncodec2) {
            while (!this.ArtificialStackFrames.isEmpty()) {
                LongArrayQueue longArrayQueue = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                if (longArrayQueue.ColorUtilsCompanion == 0) {
                    throw new NoSuchElementException();
                }
                if (longArrayQueue.FlutterError[longArrayQueue.IsEnabledMessage] > this.ToggleMessageCompanion && !FlutterError()) {
                    break;
                }
                this.ArtificialStackFrames.remove();
                long jIsEnabledMessage = this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage();
                int i = this.WakelockPlusApiCompanion.ColorUtils - 1;
                while (i > 0 && this.WakelockPlusApiCompanion.ColorUtils(i) > jIsEnabledMessage) {
                    i--;
                }
                if (i != this.WakelockPlusApiCompanion.ColorUtils - 1) {
                    int i2 = i + 1;
                    jRound = Math.round((jIsEnabledMessage - this.WakelockPlusApi) * ((this.WakelockPlusApiCodec.ColorUtils(i2) - this.WakelockPlusApiCodec.ColorUtils(i)) / (this.WakelockPlusApiCompanion.ColorUtils(i2) - this.WakelockPlusApiCompanion.ColorUtils(i))));
                } else {
                    if (this.WakelockPlusApi < this.WakelockPlusApiCompanion.ColorUtils(i)) {
                        this.WakelockPlusApi = this.WakelockPlusApiCompanion.ColorUtils(i);
                        this.Messages_gKt = this.WakelockPlusApiCodec.ColorUtils(i);
                    }
                    jRound = jIsEnabledMessage - this.WakelockPlusApi;
                    if (WakelockPlusApiCodec()) {
                        jRound = this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion(jRound);
                    }
                }
                this.WakelockPlusApi = jIsEnabledMessage;
                this.Messages_gKt += jRound;
            }
        }
        return byteBufferIsEnabledMessage;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor, androidx.media3.common.audio.AudioProcessor
    public final boolean FlutterError() {
        return super.FlutterError() && this.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    protected final void Messages_gKt() {
        ArtificialStackFrames();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion();
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    protected final void WakelockPlusApiCompanion() {
        ArtificialStackFrames();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApi();
    }

    private boolean WakelockPlusApiCodec() {
        boolean z;
        synchronized (this.WakelockPlusApiCompanioncodec2) {
            z = this.FlutterError != 1.0f;
        }
        return z;
    }

    @EnsuresNonNull
    @RequiresNonNull
    private void ArtificialStackFrames() {
        synchronized (this.WakelockPlusApiCompanioncodec2) {
            this.WakelockPlusApiCompanion = new LongArray();
            this.WakelockPlusApiCodec = new LongArray();
            this.WakelockPlusApiCompanion.ColorUtilsCompanion(0L);
            this.WakelockPlusApiCodec.ColorUtilsCompanion(0L);
            this.ToggleMessageCompanion = 0L;
            this.WakelockPlusApi = 0L;
            this.Messages_gKt = 0L;
            this.FlutterError = 1.0f;
        }
        this.IsEnabledMessage = 0L;
        this.ToggleMessage = false;
    }
}
