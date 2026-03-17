package androidx.media3.exoplayer.util;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.source.MediaLoadData;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.dynatrace.android.agent.Global;
import com.google.common.collect.ImmutableList;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import com.tencent.turingface.sdk.mfa_pri.ITuringIoTFeatureMap;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class EventLogger implements AnalyticsListener {
    private static final NumberFormat IsEnabledMessageCompanion;
    private final long ColorUtils;
    private final Timeline.Window ColorUtilsCompanion;
    private final String FlutterError;
    private final Timeline.Period IsEnabledMessage;

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtils(AnalyticsListener.EventTime eventTime, int i, long j) {
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void WakelockPlusApiCodec() {
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void WakelockPlusApiCompanioncodec2() {
    }

    static {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        IsEnabledMessageCompanion = numberFormat;
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setGroupingUsed(false);
    }

    public EventLogger() {
        this("EventLogger");
    }

    private EventLogger(String str) {
        this.FlutterError = str;
        this.ColorUtilsCompanion = new Timeline.Window();
        this.IsEnabledMessage = new Timeline.Period();
        this.ColorUtils = SystemClock.elapsedRealtime();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime, boolean z) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "loading", Boolean.toString(z), null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime, boolean z, int i) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(z);
        sb.append(", ");
        if (i == 1) {
            str = "USER_REQUEST";
        } else if (i == 2) {
            str = "AUDIO_FOCUS_LOSS";
        } else if (i == 3) {
            str = "AUDIO_BECOMING_NOISY";
        } else if (i != 4) {
            str = i != 5 ? Global.QUESTION : "END_OF_MEDIA_ITEM";
        } else {
            str = "REMOTE";
        }
        sb.append(str);
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "playWhenReady", sb.toString(), null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void FlutterError(AnalyticsListener.EventTime eventTime, boolean z) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "isPlaying", Boolean.toString(z), null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime, boolean z) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "shuffleModeEnabled", Boolean.toString(z), null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        String str;
        StringBuilder sb = new StringBuilder("reason=");
        switch (i) {
            case 0:
                str = "AUTO_TRANSITION";
                break;
            case 1:
                str = "SEEK";
                break;
            case 2:
                str = "SEEK_ADJUSTMENT";
                break;
            case 3:
                str = "SKIP";
                break;
            case 4:
                str = "REMOVE";
                break;
            case 5:
                str = "INTERNAL";
                break;
            case 6:
                str = "SILENCE_SKIP";
                break;
            default:
                str = Global.QUESTION;
                break;
        }
        sb.append(str);
        sb.append(", PositionInfo:old [mediaItem=");
        sb.append(positionInfo.ToggleMessage);
        sb.append(", period=");
        sb.append(positionInfo.WakelockPlusApi);
        sb.append(", pos=");
        sb.append(positionInfo.WakelockPlusApiCompanionExternalSyntheticLambda0);
        if (positionInfo.IsEnabledMessageCompanion != -1) {
            sb.append(", contentPos=");
            sb.append(positionInfo.WakelockPlusApiCompanion);
            sb.append(", adGroup=");
            sb.append(positionInfo.IsEnabledMessageCompanion);
            sb.append(", ad=");
            sb.append(positionInfo.ToggleMessageCompanion);
        }
        sb.append("], PositionInfo:new [mediaItem=");
        sb.append(positionInfo2.ToggleMessage);
        sb.append(", period=");
        sb.append(positionInfo2.WakelockPlusApi);
        sb.append(", pos=");
        sb.append(positionInfo2.WakelockPlusApiCompanionExternalSyntheticLambda0);
        if (positionInfo2.IsEnabledMessageCompanion != -1) {
            sb.append(", contentPos=");
            sb.append(positionInfo2.WakelockPlusApiCompanion);
            sb.append(", adGroup=");
            sb.append(positionInfo2.IsEnabledMessageCompanion);
            sb.append(", ad=");
            sb.append(positionInfo2.ToggleMessageCompanion);
        }
        sb.append("]");
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "positionDiscontinuity", sb.toString(), null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtils(AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "playbackParameters", playbackParameters.toString(), null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void WakelockPlusApi(AnalyticsListener.EventTime eventTime, int i) {
        String str;
        int iFlutterError = eventTime.Messages_gKt.FlutterError();
        int iIsEnabledMessage = eventTime.Messages_gKt.IsEnabledMessage();
        StringBuilder sb = new StringBuilder("timeline [");
        sb.append(WakelockPlusApi(eventTime));
        sb.append(", periodCount=");
        sb.append(iFlutterError);
        sb.append(", windowCount=");
        sb.append(iIsEnabledMessage);
        sb.append(", reason=");
        if (i != 0) {
            str = i != 1 ? Global.QUESTION : "SOURCE_UPDATE";
        } else {
            str = "PLAYLIST_CHANGED";
        }
        sb.append(str);
        Log.IsEnabledMessage(this.FlutterError, sb.toString());
        for (int i2 = 0; i2 < Math.min(iFlutterError, 3); i2++) {
            eventTime.Messages_gKt.IsEnabledMessage(i2, this.IsEnabledMessage, false);
            StringBuilder sb2 = new StringBuilder("  period [");
            sb2.append(FlutterError(Util.ColorUtils(this.IsEnabledMessage.FlutterError)));
            sb2.append("]");
            Log.IsEnabledMessage(this.FlutterError, sb2.toString());
        }
        if (iFlutterError > 3) {
            Log.IsEnabledMessage(this.FlutterError, "  ...");
        }
        for (int i3 = 0; i3 < Math.min(iIsEnabledMessage, 3); i3++) {
            eventTime.Messages_gKt.IsEnabledMessageCompanion(i3, this.ColorUtilsCompanion, 0L);
            StringBuilder sb3 = new StringBuilder("  window [");
            sb3.append(FlutterError(Util.ColorUtils(this.ColorUtilsCompanion.ColorUtils)));
            sb3.append(", seekable=");
            sb3.append(this.ColorUtilsCompanion.WakelockPlusApiCompanion);
            sb3.append(", dynamic=");
            sb3.append(this.ColorUtilsCompanion.WakelockPlusApi);
            sb3.append("]");
            Log.IsEnabledMessage(this.FlutterError, sb3.toString());
        }
        if (iIsEnabledMessage > 3) {
            Log.IsEnabledMessage(this.FlutterError, "  ...");
        }
        Log.IsEnabledMessage(this.FlutterError, "]");
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime, int i) {
        String str;
        StringBuilder sb = new StringBuilder("mediaItem [");
        sb.append(WakelockPlusApi(eventTime));
        sb.append(", reason=");
        if (i == 0) {
            str = "REPEAT";
        } else if (i == 1) {
            str = "AUTO";
        } else if (i != 2) {
            str = i != 3 ? Global.QUESTION : "PLAYLIST_CHANGED";
        } else {
            str = "SEEK";
        }
        sb.append(str);
        sb.append("]");
        Log.IsEnabledMessage(this.FlutterError, sb.toString());
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtils(AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
        Log.FlutterError(this.FlutterError, IsEnabledMessageCompanion(eventTime, "playerFailed", null, playbackException));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtils(AnalyticsListener.EventTime eventTime, Tracks tracks) {
        Metadata metadata;
        StringBuilder sb = new StringBuilder("tracks [");
        sb.append(WakelockPlusApi(eventTime));
        Log.IsEnabledMessage(this.FlutterError, sb.toString());
        ImmutableList<Tracks.Group> immutableList = tracks.ColorUtilsCompanion;
        for (int i = 0; i < immutableList.size(); i++) {
            Tracks.Group group = immutableList.get(i);
            Log.IsEnabledMessage(this.FlutterError, "  group [");
            for (int i2 = 0; i2 < group.Messages_gKt; i2++) {
                String str = group.WakelockPlusApi[i2] ? "[X]" : "[ ]";
                String strIsEnabledMessageCompanion = Util.IsEnabledMessageCompanion(group.ToggleMessage[i2]);
                StringBuilder sb2 = new StringBuilder("    ");
                sb2.append(str);
                sb2.append(" Track:");
                sb2.append(i2);
                sb2.append(", ");
                sb2.append(Format.ColorUtilsCompanion(group.WakelockPlusApiCompanion.IsEnabledMessageCompanion[i2]));
                sb2.append(", supported=");
                sb2.append(strIsEnabledMessageCompanion);
                Log.IsEnabledMessage(this.FlutterError, sb2.toString());
            }
            Log.IsEnabledMessage(this.FlutterError, "  ]");
        }
        boolean z = false;
        for (int i3 = 0; !z && i3 < immutableList.size(); i3++) {
            Tracks.Group group2 = immutableList.get(i3);
            for (int i4 = 0; !z && i4 < group2.Messages_gKt; i4++) {
                if (group2.WakelockPlusApi[i4] && (metadata = group2.WakelockPlusApiCompanion.IsEnabledMessageCompanion[i4].INotificationSideChannelStubProxy) != null && metadata.entries.length > 0) {
                    Log.IsEnabledMessage(this.FlutterError, "  Metadata [");
                    IsEnabledMessageCompanion(metadata, "    ");
                    Log.IsEnabledMessage(this.FlutterError, "  ]");
                    z = true;
                }
            }
        }
        Log.IsEnabledMessage(this.FlutterError, "]");
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime, Metadata metadata) {
        StringBuilder sb = new StringBuilder("metadata [");
        sb.append(WakelockPlusApi(eventTime));
        Log.IsEnabledMessage(this.FlutterError, sb.toString());
        IsEnabledMessageCompanion(metadata, "  ");
        Log.IsEnabledMessage(this.FlutterError, "]");
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "audioEnabled", null, null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime, String str) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "audioDecoderInitialized", str, null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void FlutterError(AnalyticsListener.EventTime eventTime, Format format) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "audioInputFormat", Format.ColorUtilsCompanion(format), null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtils(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(", ");
        sb.append(j);
        sb.append(", ");
        sb.append(j2);
        Log.FlutterError(this.FlutterError, IsEnabledMessageCompanion(eventTime, "audioTrackUnderrun", sb.toString(), null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime, String str) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "audioDecoderReleased", str, null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void IsEnabledMessage(AnalyticsListener.EventTime eventTime) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "audioDisabled", null, null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void IsEnabledMessage(AnalyticsListener.EventTime eventTime, int i) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "audioSessionId", Integer.toString(i), null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtils(AnalyticsListener.EventTime eventTime, AudioAttributes audioAttributes) {
        StringBuilder sb = new StringBuilder();
        sb.append(audioAttributes.ColorUtils);
        sb.append(",");
        sb.append(audioAttributes.ColorUtilsCompanion);
        sb.append(",");
        sb.append(audioAttributes.ToggleMessage);
        sb.append(",");
        sb.append(audioAttributes.IsEnabledMessage);
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "audioAttributes", sb.toString(), null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void IsEnabledMessage(AnalyticsListener.EventTime eventTime, boolean z) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "skipSilenceEnabled", Boolean.toString(z), null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void FlutterError(AnalyticsListener.EventTime eventTime, float f) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "volume", Float.toString(f), null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void FlutterError(AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "audioTrackInit", IsEnabledMessage(audioTrackConfig), null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtils(AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "audioTrackReleased", IsEnabledMessage(audioTrackConfig), null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ToggleMessage(AnalyticsListener.EventTime eventTime) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "videoEnabled", null, null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void FlutterError(AnalyticsListener.EventTime eventTime, String str) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "videoDecoderInitialized", str, null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime, Format format) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "videoInputFormat", Format.ColorUtilsCompanion(format), null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime, int i) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "droppedFrames", Integer.toString(i), null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtils(AnalyticsListener.EventTime eventTime, String str) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "videoDecoderReleased", str, null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "videoDisabled", null, null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime, Object obj) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "renderedFirstFrame", String.valueOf(obj), null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtils(AnalyticsListener.EventTime eventTime, VideoSize videoSize) {
        StringBuilder sb = new StringBuilder();
        sb.append(videoSize.IsEnabledMessage);
        sb.append(", ");
        sb.append(videoSize.ColorUtils);
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "videoSize", sb.toString(), null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData, IOException iOException) {
        IsEnabledMessage(eventTime, "loadError", iOException);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void FlutterError(AnalyticsListener.EventTime eventTime, int i, int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "surfaceSize", sb.toString(), null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void FlutterError(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "upstreamDiscarded", Format.ColorUtilsCompanion(mediaLoadData.ColorUtilsCompanion), null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "downstreamFormat", Format.ColorUtilsCompanion(mediaLoadData.ColorUtilsCompanion), null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void FlutterError(AnalyticsListener.EventTime eventTime, int i) {
        StringBuilder sb = new StringBuilder("state=");
        sb.append(i);
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "drmSessionAcquired", sb.toString(), null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void FlutterError(AnalyticsListener.EventTime eventTime, Exception exc) {
        IsEnabledMessage(eventTime, "drmSessionManagerError", exc);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void FlutterError(AnalyticsListener.EventTime eventTime) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "drmKeysRestored", null, null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtils(AnalyticsListener.EventTime eventTime) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "drmKeysRemoved", null, null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "drmKeysLoaded", null, null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void WakelockPlusApiCompanion(AnalyticsListener.EventTime eventTime) {
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "drmSessionReleased", null, null));
    }

    private void IsEnabledMessage(AnalyticsListener.EventTime eventTime, String str, Exception exc) {
        Log.FlutterError(this.FlutterError, IsEnabledMessageCompanion(eventTime, "internalError", str, exc));
    }

    private void IsEnabledMessageCompanion(Metadata metadata, String str) {
        for (int i = 0; i < metadata.entries.length; i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(metadata.entries[i]);
            Log.IsEnabledMessage(this.FlutterError, sb.toString());
        }
    }

    private String IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime, String str, String str2, Throwable th) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" [");
        sb.append(WakelockPlusApi(eventTime));
        String string = sb.toString();
        if (th instanceof PlaybackException) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(", errorCode=");
            int i = ((PlaybackException) th).IsEnabledMessageCompanion;
            if (i == -100) {
                str3 = "ERROR_CODE_DISCONNECTED";
            } else if (i == -6) {
                str3 = "ERROR_CODE_NOT_SUPPORTED";
            } else if (i == -4) {
                str3 = "ERROR_CODE_PERMISSION_DENIED";
            } else if (i == -3) {
                str3 = "ERROR_CODE_BAD_VALUE";
            } else if (i == -2) {
                str3 = "ERROR_CODE_INVALID_STATE";
            } else if (i == 7000) {
                str3 = "ERROR_CODE_VIDEO_FRAME_PROCESSOR_INIT_FAILED";
            } else if (i != 7001) {
                switch (i) {
                    case PaymentManager.ERROR_SESSION_TIMED_OUT /* -110 */:
                        str3 = "ERROR_CODE_CONTENT_ALREADY_PLAYING";
                        break;
                    case PaymentManager.ERROR_SESSION_LOCKED /* -109 */:
                        str3 = "ERROR_CODE_END_OF_PLAYLIST";
                        break;
                    case PaymentManager.ERROR_NOT_READY_PAYMENT /* -108 */:
                        str3 = "ERROR_CODE_SETUP_REQUIRED";
                        break;
                    case -107:
                        str3 = "ERROR_CODE_SKIP_LIMIT_REACHED";
                        break;
                    case -106:
                        str3 = "ERROR_CODE_NOT_AVAILABLE_IN_REGION";
                        break;
                    case SpaySdk.ERROR_DUPLICATED_SDK_API_CALLED /* -105 */:
                        str3 = "ERROR_CODE_PARENTAL_CONTROL_RESTRICTED";
                        break;
                    case SpaySdk.ERROR_REGISTRATION_FAIL /* -104 */:
                        str3 = "ERROR_CODE_CONCURRENT_STREAM_LIMIT";
                        break;
                    case SpaySdk.ERROR_INITIATION_FAIL /* -103 */:
                        str3 = "ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED";
                        break;
                    case -102:
                        str3 = "ERROR_CODE_AUTHENTICATION_EXPIRED";
                        break;
                    default:
                        switch (i) {
                            case 1000:
                                str3 = "ERROR_CODE_UNSPECIFIED";
                                break;
                            case 1001:
                                str3 = "ERROR_CODE_REMOTE_ERROR";
                                break;
                            case 1002:
                                str3 = "ERROR_CODE_BEHIND_LIVE_WINDOW";
                                break;
                            case 1003:
                                str3 = "ERROR_CODE_TIMEOUT";
                                break;
                            case 1004:
                                str3 = "ERROR_CODE_FAILED_RUNTIME_CHECK";
                                break;
                            default:
                                switch (i) {
                                    case 2000:
                                        str3 = "ERROR_CODE_IO_UNSPECIFIED";
                                        break;
                                    case com.appsamurai.storyly.exoplayer2.common.PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED /* 2001 */:
                                        str3 = "ERROR_CODE_IO_NETWORK_CONNECTION_FAILED";
                                        break;
                                    case com.appsamurai.storyly.exoplayer2.common.PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT /* 2002 */:
                                        str3 = "ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT";
                                        break;
                                    case com.appsamurai.storyly.exoplayer2.common.PlaybackException.ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE /* 2003 */:
                                        str3 = "ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE";
                                        break;
                                    case com.appsamurai.storyly.exoplayer2.common.PlaybackException.ERROR_CODE_IO_BAD_HTTP_STATUS /* 2004 */:
                                        str3 = "ERROR_CODE_IO_BAD_HTTP_STATUS";
                                        break;
                                    case com.appsamurai.storyly.exoplayer2.common.PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND /* 2005 */:
                                        str3 = "ERROR_CODE_IO_FILE_NOT_FOUND";
                                        break;
                                    case com.appsamurai.storyly.exoplayer2.common.PlaybackException.ERROR_CODE_IO_NO_PERMISSION /* 2006 */:
                                        str3 = "ERROR_CODE_IO_NO_PERMISSION";
                                        break;
                                    case com.appsamurai.storyly.exoplayer2.common.PlaybackException.ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED /* 2007 */:
                                        str3 = "ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED";
                                        break;
                                    case 2008:
                                        str3 = "ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE";
                                        break;
                                    default:
                                        switch (i) {
                                            case 3001:
                                                str3 = "ERROR_CODE_PARSING_CONTAINER_MALFORMED";
                                                break;
                                            case 3002:
                                                str3 = "ERROR_CODE_PARSING_MANIFEST_MALFORMED";
                                                break;
                                            case 3003:
                                                str3 = "ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED";
                                                break;
                                            case 3004:
                                                str3 = "ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED";
                                                break;
                                            default:
                                                switch (i) {
                                                    case 4001:
                                                        str3 = "ERROR_CODE_DECODER_INIT_FAILED";
                                                        break;
                                                    case 4002:
                                                        str3 = "ERROR_CODE_DECODER_QUERY_FAILED";
                                                        break;
                                                    case 4003:
                                                        str3 = "ERROR_CODE_DECODING_FAILED";
                                                        break;
                                                    case 4004:
                                                        str3 = "ERROR_CODE_DECODING_FORMAT_EXCEEDS_CAPABILITIES";
                                                        break;
                                                    case 4005:
                                                        str3 = "ERROR_CODE_DECODING_FORMAT_UNSUPPORTED";
                                                        break;
                                                    case ITuringIoTFeatureMap.CIOT_CHANNEL /* 4006 */:
                                                        str3 = "ERROR_CODE_DECODING_RESOURCES_RECLAIMED";
                                                        break;
                                                    default:
                                                        switch (i) {
                                                            case com.appsamurai.storyly.exoplayer2.common.PlaybackException.ERROR_CODE_AUDIO_TRACK_INIT_FAILED /* 5001 */:
                                                                str3 = "ERROR_CODE_AUDIO_TRACK_INIT_FAILED";
                                                                break;
                                                            case com.appsamurai.storyly.exoplayer2.common.PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED /* 5002 */:
                                                                str3 = "ERROR_CODE_AUDIO_TRACK_WRITE_FAILED";
                                                                break;
                                                            case 5003:
                                                                str3 = "ERROR_CODE_AUDIO_TRACK_OFFLOAD_WRITE_FAILED";
                                                                break;
                                                            case 5004:
                                                                str3 = "ERROR_CODE_AUDIO_TRACK_OFFLOAD_INIT_FAILED";
                                                                break;
                                                            default:
                                                                switch (i) {
                                                                    case com.appsamurai.storyly.exoplayer2.common.PlaybackException.ERROR_CODE_DRM_UNSPECIFIED /* 6000 */:
                                                                        str3 = "ERROR_CODE_DRM_UNSPECIFIED";
                                                                        break;
                                                                    case com.appsamurai.storyly.exoplayer2.common.PlaybackException.ERROR_CODE_DRM_SCHEME_UNSUPPORTED /* 6001 */:
                                                                        str3 = "ERROR_CODE_DRM_SCHEME_UNSUPPORTED";
                                                                        break;
                                                                    case com.appsamurai.storyly.exoplayer2.common.PlaybackException.ERROR_CODE_DRM_PROVISIONING_FAILED /* 6002 */:
                                                                        str3 = "ERROR_CODE_DRM_PROVISIONING_FAILED";
                                                                        break;
                                                                    case com.appsamurai.storyly.exoplayer2.common.PlaybackException.ERROR_CODE_DRM_CONTENT_ERROR /* 6003 */:
                                                                        str3 = "ERROR_CODE_DRM_CONTENT_ERROR";
                                                                        break;
                                                                    case com.appsamurai.storyly.exoplayer2.common.PlaybackException.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED /* 6004 */:
                                                                        str3 = "ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED";
                                                                        break;
                                                                    case com.appsamurai.storyly.exoplayer2.common.PlaybackException.ERROR_CODE_DRM_DISALLOWED_OPERATION /* 6005 */:
                                                                        str3 = "ERROR_CODE_DRM_DISALLOWED_OPERATION";
                                                                        break;
                                                                    case com.appsamurai.storyly.exoplayer2.common.PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR /* 6006 */:
                                                                        str3 = "ERROR_CODE_DRM_SYSTEM_ERROR";
                                                                        break;
                                                                    case com.appsamurai.storyly.exoplayer2.common.PlaybackException.ERROR_CODE_DRM_DEVICE_REVOKED /* 6007 */:
                                                                        str3 = "ERROR_CODE_DRM_DEVICE_REVOKED";
                                                                        break;
                                                                    case com.appsamurai.storyly.exoplayer2.common.PlaybackException.ERROR_CODE_DRM_LICENSE_EXPIRED /* 6008 */:
                                                                        str3 = "ERROR_CODE_DRM_LICENSE_EXPIRED";
                                                                        break;
                                                                    default:
                                                                        str3 = i < 1000000 ? "invalid error code" : "custom error code";
                                                                        break;
                                                                }
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                str3 = "ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED";
            }
            sb2.append(str3);
            string = sb2.toString();
        }
        if (str2 != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string);
            sb3.append(", ");
            sb3.append(str2);
            string = sb3.toString();
        }
        String strColorUtils = Log.ColorUtils(th);
        if (!TextUtils.isEmpty(strColorUtils)) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(string);
            sb4.append("\n  ");
            sb4.append(strColorUtils.replace(Global.NEWLINE, "\n  "));
            sb4.append('\n');
            string = sb4.toString();
        }
        StringBuilder sb5 = new StringBuilder();
        sb5.append(string);
        sb5.append("]");
        return sb5.toString();
    }

    private String WakelockPlusApi(AnalyticsListener.EventTime eventTime) {
        StringBuilder sb = new StringBuilder("window=");
        sb.append(eventTime.ToggleMessage);
        String string = sb.toString();
        if (eventTime.WakelockPlusApiCompanion != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(", period=");
            sb2.append(eventTime.Messages_gKt.ColorUtils(eventTime.WakelockPlusApiCompanion.IsEnabledMessage));
            string = sb2.toString();
            if (eventTime.WakelockPlusApiCompanion.IsEnabledMessageCompanion != -1) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(string);
                sb3.append(", adGroup=");
                sb3.append(eventTime.WakelockPlusApiCompanion.IsEnabledMessageCompanion);
                String string2 = sb3.toString();
                StringBuilder sb4 = new StringBuilder();
                sb4.append(string2);
                sb4.append(", ad=");
                sb4.append(eventTime.WakelockPlusApiCompanion.FlutterError);
                string = sb4.toString();
            }
        }
        StringBuilder sb5 = new StringBuilder("eventTime=");
        sb5.append(FlutterError(eventTime.ToggleMessageCompanion - this.ColorUtils));
        sb5.append(", mediaPos=");
        sb5.append(FlutterError(eventTime.IsEnabledMessageCompanion));
        sb5.append(", ");
        sb5.append(string);
        return sb5.toString();
    }

    private static String FlutterError(long j) {
        return j == C.TIME_UNSET ? Global.QUESTION : IsEnabledMessageCompanion.format(j / 1000.0f);
    }

    private static String IsEnabledMessage(AudioSink.AudioTrackConfig audioTrackConfig) {
        StringBuilder sb = new StringBuilder();
        sb.append(audioTrackConfig.ColorUtils);
        sb.append(",");
        sb.append(audioTrackConfig.ColorUtilsCompanion);
        sb.append(",");
        sb.append(audioTrackConfig.IsEnabledMessageCompanion);
        sb.append(",");
        sb.append(audioTrackConfig.WakelockPlusApi);
        sb.append(",");
        sb.append(audioTrackConfig.FlutterError);
        sb.append(",");
        sb.append(audioTrackConfig.IsEnabledMessage);
        return sb.toString();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtils(AnalyticsListener.EventTime eventTime, int i) {
        String str;
        if (i == 1) {
            str = "IDLE";
        } else if (i == 2) {
            str = "BUFFERING";
        } else if (i != 3) {
            str = i != 4 ? Global.QUESTION : "ENDED";
        } else {
            str = "READY";
        }
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "state", str, null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void Messages_gKt(AnalyticsListener.EventTime eventTime, int i) {
        String str;
        if (i != 0) {
            str = i != 1 ? Global.QUESTION : "TRANSIENT_AUDIO_FOCUS_LOSS";
        } else {
            str = "NONE";
        }
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "playbackSuppressionReason", str, null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ToggleMessage(AnalyticsListener.EventTime eventTime, int i) {
        String str;
        if (i == 0) {
            str = "OFF";
        } else if (i != 1) {
            str = i != 2 ? Global.QUESTION : "ALL";
        } else {
            str = "ONE";
        }
        Log.IsEnabledMessage(this.FlutterError, IsEnabledMessageCompanion(eventTime, "repeatMode", str, null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IEngagementSignalsCallback() {
        AnalyticsListener.CC.MediaBrowserCompatItemCallback();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ICustomTabsServiceStubProxy() {
        AnalyticsListener.CC.MediaBrowserCompatCustomActionCallback();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IEngagementSignalsCallbackDefault() {
        AnalyticsListener.CC.MediaBrowserCompat();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ICustomTabsServiceStub() {
        AnalyticsListener.CC.MediaBrowserCompatCallbackHandler();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ICustomTabsService() {
        AnalyticsListener.CC.write();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ICustomTabsCallbackStubProxy() {
        AnalyticsListener.CC.INotificationSideChannel_Parcel();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ICustomTabsServiceDefault() {
        AnalyticsListener.CC.INotificationSideChannelStubProxy();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ICustomTabsCallback_Parcel() {
        AnalyticsListener.CC.INotificationSideChannelStub();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ICustomTabsCallbackStub() {
        AnalyticsListener.CC.INotificationSideChannel();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ICustomTabsCallbackDefault() {
        AnalyticsListener.CC.ITrustedWebActivityServiceStub();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void _BOUNDARY() {
        AnalyticsListener.CC.ITrustedWebActivityService_Parcel();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ICustomTabsCallback() {
        AnalyticsListener.CC.ITrustedWebActivityService();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void _CREATION() {
        AnalyticsListener.CC.ITrustedWebActivityCallback_Parcel();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void CoroutineDebuggingKt() {
        AnalyticsListener.CC.IPostMessageServiceStub();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ArtificialStackFrames() {
        AnalyticsListener.CC.IPostMessageService();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        AnalyticsListener.CC.IEngagementSignalsCallbackStub();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void FlutterError(Player player, AnalyticsListener.Events events) {
        AnalyticsListener.CC.IEngagementSignalsCallbackDefault();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ToggleMessage() {
        AnalyticsListener.CC.ICustomTabsCallbackStub();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void Messages_gKt() {
        AnalyticsListener.CC.CoroutineDebuggingKt();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ToggleMessageCompanion() {
        AnalyticsListener.CC._BOUNDARY();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void WakelockPlusApi() {
        AnalyticsListener.CC._CREATION();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void WakelockPlusApiCompanion() {
        AnalyticsListener.CC.ICustomTabsCallbackDefault();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IsEnabledMessage() {
        AnalyticsListener.CC.ArtificialStackFrames();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void FlutterError() {
        AnalyticsListener.CC.WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtilsCompanion() {
        AnalyticsListener.CC.WakelockPlusApi();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtils() {
        AnalyticsListener.CC.FlutterError();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IsEnabledMessageCompanion() {
        AnalyticsListener.CC.IsEnabledMessage();
    }
}
