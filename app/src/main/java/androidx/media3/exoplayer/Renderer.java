package androidx.media3.exoplayer;

import androidx.media3.common.Format;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Clock;
import androidx.media3.exoplayer.PlayerMessage;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.SampleStream;
import com.google.android.recaptcha.RecaptchaDefinitions;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
public interface Renderer extends PlayerMessage.Target {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.Renderer$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void ColorUtilsCompanion() {
        }

        public static long FlutterError() {
            return RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT;
        }

        public static void IsEnabledMessageCompanion() throws ExoPlaybackException {
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface MessageType {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
    }

    public interface WakeupListener {
        void ColorUtils();

        void IsEnabledMessageCompanion();
    }

    long ArtificialStackFrames();

    long ColorUtils(long j, long j2);

    void ColorUtilsCompanion();

    void ColorUtilsCompanion(long j, long j2) throws ExoPlaybackException;

    void ColorUtilsCompanion(RendererConfiguration rendererConfiguration, Format[] formatArr, SampleStream sampleStream, boolean z, boolean z2, long j, long j2, MediaSource.MediaPeriodId mediaPeriodId) throws ExoPlaybackException;

    void FlutterError();

    void FlutterError(Format[] formatArr, SampleStream sampleStream, long j, long j2, MediaSource.MediaPeriodId mediaPeriodId) throws ExoPlaybackException;

    void ICustomTabsCallback() throws IOException;

    boolean ICustomTabsCallbackDefault();

    void ICustomTabsServiceStub();

    void ICustomTabsServiceStubProxy() throws ExoPlaybackException;

    void ICustomTabsService_Parcel();

    void IEngagementSignalsCallback();

    void IEngagementSignalsCallbackDefault();

    boolean IEngagementSignalsCallback_Parcel();

    String IPostMessageService();

    boolean IPostMessageServiceDefault();

    RendererCapabilities IsEnabledMessage();

    void IsEnabledMessage(float f, float f2) throws ExoPlaybackException;

    void IsEnabledMessage(int i, PlayerId playerId, Clock clock);

    void IsEnabledMessage(Timeline timeline);

    void IsEnabledMessageCompanion(long j) throws ExoPlaybackException;

    MediaClock WakelockPlusApi();

    SampleStream WakelockPlusApiCodec();

    int WakelockPlusApiCompanionExternalSyntheticLambda1();

    int WakelockPlusApiCompanioncodec2();

    boolean _BOUNDARY();
}
