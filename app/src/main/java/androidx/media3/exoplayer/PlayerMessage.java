package androidx.media3.exoplayer;

import android.os.Looper;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes6.dex */
public final class PlayerMessage {
    int ArtificialStackFrames;
    Looper ColorUtils;
    boolean ColorUtilsCompanion;
    boolean FlutterError;
    boolean IsEnabledMessage;
    final Target ToggleMessage;
    int ToggleMessageCompanion;
    final Timeline WakelockPlusApi;
    private final Sender WakelockPlusApiCodec;
    Object WakelockPlusApiCompanion;
    private final Clock WakelockPlusApiCompanionExternalSyntheticLambda0;
    private boolean WakelockPlusApiCompanioncodec2;
    long Messages_gKt = C.TIME_UNSET;
    boolean IsEnabledMessageCompanion = true;

    public interface Sender {
        void FlutterError(PlayerMessage playerMessage);
    }

    public interface Target {
        void FlutterError(int i, Object obj) throws ExoPlaybackException;
    }

    public PlayerMessage(Sender sender, Target target, Timeline timeline, int i, Clock clock, Looper looper) {
        this.WakelockPlusApiCodec = sender;
        this.ToggleMessage = target;
        this.WakelockPlusApi = timeline;
        this.ColorUtils = looper;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = clock;
        this.ToggleMessageCompanion = i;
    }

    public final PlayerMessage IsEnabledMessage() {
        Assertions.FlutterError(!this.ColorUtilsCompanion);
        if (this.Messages_gKt == C.TIME_UNSET) {
            Assertions.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
        }
        this.ColorUtilsCompanion = true;
        this.WakelockPlusApiCodec.FlutterError(this);
        return this;
    }

    public final boolean ColorUtilsCompanion() {
        boolean z;
        synchronized (this) {
            z = this.WakelockPlusApiCompanioncodec2;
        }
        return z;
    }

    public final boolean ColorUtils(long j) throws InterruptedException, TimeoutException {
        boolean z;
        boolean z2;
        synchronized (this) {
            Assertions.FlutterError(this.ColorUtilsCompanion);
            Assertions.FlutterError(this.ColorUtils.getThread() != Thread.currentThread());
            long jFlutterError = this.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
            long jFlutterError2 = j;
            while (true) {
                z = this.IsEnabledMessage;
                if (z || jFlutterError2 <= 0) {
                    break;
                }
                wait(jFlutterError2);
                jFlutterError2 = (jFlutterError + j) - this.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
            }
            if (!z) {
                throw new TimeoutException("Message delivery timed out.");
            }
            z2 = this.FlutterError;
        }
        return z2;
    }
}
