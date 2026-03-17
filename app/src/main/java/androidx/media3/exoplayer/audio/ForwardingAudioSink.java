package androidx.media3.exoplayer.audio;

import android.media.AudioDeviceInfo;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.AuxEffectInfo;
import androidx.media3.common.Format;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.Clock;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.audio.AudioSink;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public class ForwardingAudioSink implements AudioSink {
    private final AudioSink ColorUtilsCompanion;

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void IsEnabledMessage(AudioSink.Listener listener) {
        this.ColorUtilsCompanion.IsEnabledMessage(listener);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void IsEnabledMessageCompanion(PlayerId playerId) {
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(playerId);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void ColorUtilsCompanion(Clock clock) {
        this.ColorUtilsCompanion.ColorUtilsCompanion(clock);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final boolean IsEnabledMessage(Format format) {
        return this.ColorUtilsCompanion.IsEnabledMessage(format);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final int ColorUtilsCompanion(Format format) {
        return this.ColorUtilsCompanion.ColorUtilsCompanion(format);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final AudioOffloadSupport FlutterError(Format format) {
        return this.ColorUtilsCompanion.FlutterError(format);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final long FlutterError(boolean z) {
        return this.ColorUtilsCompanion.FlutterError(z);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void ColorUtils(Format format, int i, int[] iArr) throws AudioSink.ConfigurationException {
        this.ColorUtilsCompanion.ColorUtils(format, i, iArr);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void WakelockPlusApi() {
        this.ColorUtilsCompanion.WakelockPlusApi();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void FlutterError() {
        this.ColorUtilsCompanion.FlutterError();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final boolean IsEnabledMessageCompanion(ByteBuffer byteBuffer, long j, int i) throws AudioSink.WriteException, AudioSink.InitializationException {
        return this.ColorUtilsCompanion.IsEnabledMessageCompanion(byteBuffer, j, i);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void ToggleMessage() throws AudioSink.WriteException {
        this.ColorUtilsCompanion.ToggleMessage();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final boolean ToggleMessageCompanion() {
        return this.ColorUtilsCompanion.ToggleMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final boolean WakelockPlusApiCompanion() {
        return this.ColorUtilsCompanion.WakelockPlusApiCompanion();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void IsEnabledMessageCompanion(PlaybackParameters playbackParameters) {
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(playbackParameters);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final PlaybackParameters ColorUtilsCompanion() {
        return this.ColorUtilsCompanion.ColorUtilsCompanion();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void IsEnabledMessage(boolean z) {
        this.ColorUtilsCompanion.IsEnabledMessage(z);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void IsEnabledMessage(AudioAttributes audioAttributes) {
        this.ColorUtilsCompanion.IsEnabledMessage(audioAttributes);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void ColorUtilsCompanion(int i) {
        this.ColorUtilsCompanion.ColorUtilsCompanion(i);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void ColorUtilsCompanion(AuxEffectInfo auxEffectInfo) {
        this.ColorUtilsCompanion.ColorUtilsCompanion(auxEffectInfo);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void IsEnabledMessageCompanion(AudioDeviceInfo audioDeviceInfo) {
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(audioDeviceInfo);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void FlutterError(long j) {
        this.ColorUtilsCompanion.FlutterError(j);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void ColorUtils() {
        this.ColorUtilsCompanion.ColorUtils();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void IsEnabledMessage() {
        this.ColorUtilsCompanion.IsEnabledMessage();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void FlutterError(int i) {
        this.ColorUtilsCompanion.FlutterError(i);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void IsEnabledMessage(int i, int i2) {
        this.ColorUtilsCompanion.IsEnabledMessage(i, i2);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void IsEnabledMessage(float f) {
        this.ColorUtilsCompanion.IsEnabledMessage(f);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void Messages_gKt() {
        this.ColorUtilsCompanion.Messages_gKt();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void IsEnabledMessageCompanion() {
        this.ColorUtilsCompanion.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void WakelockPlusApiCodec() {
        this.ColorUtilsCompanion.WakelockPlusApiCodec();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1();
    }
}
