package androidx.media3.exoplayer.analytics;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.C;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.FlagSet;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.NetworkTypeObserver;
import androidx.media3.common.util.Util;
import androidx.media3.common.util.Util$$ExternalSyntheticApiModelOutline5;
import androidx.media3.datasource.FileDataSource;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.datasource.UdpDataSource;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.analytics.PlaybackSessionManager;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.UnsupportedDrmException;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSource;
import com.dynatrace.android.agent.Global;
import com.google.common.collect.UnmodifiableIterator;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes6.dex */
public final class MediaMetricsListener implements AnalyticsListener, PlaybackSessionManager.Listener {
    private int ArtificialStackFrames;
    private String ColorUtilsCompanion;
    private PlaybackMetrics.Builder CoroutineDebuggingKt;
    private PlaybackException ICustomTabsCallback;
    private boolean ICustomTabsCallbackDefault;
    private final PlaybackSessionManager ICustomTabsCallbackStubProxy;
    private int ICustomTabsCallback_Parcel;
    private PendingFormatUpdate ICustomTabsService;
    private boolean ICustomTabsServiceDefault;
    public final PlaybackSession IsEnabledMessage;
    private int IsEnabledMessageCompanion;
    private Format Messages_gKt;
    private final Context ToggleMessage;
    private Format WakelockPlusApi;
    private boolean WakelockPlusApiCodec;
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private Format WakelockPlusApiCompanionExternalSyntheticLambda1;
    private int WakelockPlusApiCompanioncodec2;
    private PendingFormatUpdate _BOUNDARY;
    private PendingFormatUpdate _CREATION;
    private final Timeline.Window IEngagementSignalsCallback = new Timeline.Window();
    private final Timeline.Period ICustomTabsCallbackStub = new Timeline.Period();
    private final HashMap<String, Long> ColorUtils = new HashMap<>();
    private final HashMap<String, Long> FlutterError = new HashMap<>();
    private final long ICustomTabsServiceStub = SystemClock.elapsedRealtime();
    private int ToggleMessageCompanion = 0;
    private int WakelockPlusApiCompanion = 0;

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager.Listener
    public final void IsEnabledMessageCompanion(String str) {
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager.Listener
    public final void WakelockPlusApiCompanion(AnalyticsListener.EventTime eventTime, String str) {
    }

    public static MediaMetricsListener ColorUtils(Context context) {
        MediaMetricsManager mediaMetricsManagerLu_ = Util$$ExternalSyntheticApiModelOutline5.lu_(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerLu_ == null) {
            return null;
        }
        return new MediaMetricsListener(context, mediaMetricsManagerLu_.createPlaybackSession());
    }

    private MediaMetricsListener(Context context, PlaybackSession playbackSession) {
        this.ToggleMessage = context.getApplicationContext();
        this.IsEnabledMessage = playbackSession;
        DefaultPlaybackSessionManager defaultPlaybackSessionManager = new DefaultPlaybackSessionManager();
        this.ICustomTabsCallbackStubProxy = defaultPlaybackSessionManager;
        defaultPlaybackSessionManager.ColorUtilsCompanion(this);
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager.Listener
    public final void IsEnabledMessage(AnalyticsListener.EventTime eventTime, String str) {
        if (eventTime.WakelockPlusApiCompanion == null || eventTime.WakelockPlusApiCompanion.IsEnabledMessageCompanion == -1) {
            ICustomTabsService_Parcel();
            this.ColorUtilsCompanion = str;
            this.CoroutineDebuggingKt = Util$$ExternalSyntheticApiModelOutline5.lE_().setPlayerName("AndroidXMedia3").setPlayerVersion("1.4.1");
            IsEnabledMessage(eventTime.Messages_gKt, eventTime.WakelockPlusApiCompanion);
        }
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager.Listener
    public final void IsEnabledMessage(AnalyticsListener.EventTime eventTime, String str, boolean z) {
        if ((eventTime.WakelockPlusApiCompanion == null || eventTime.WakelockPlusApiCompanion.IsEnabledMessageCompanion == -1) && str.equals(this.ColorUtilsCompanion)) {
            ICustomTabsService_Parcel();
        }
        this.FlutterError.remove(str);
        this.ColorUtils.remove(str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        this.ArtificialStackFrames += decoderCounters.IsEnabledMessageCompanion;
        this.ICustomTabsCallback_Parcel += decoderCounters.ToggleMessage;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtils(AnalyticsListener.EventTime eventTime, int i, long j) {
        if (eventTime.WakelockPlusApiCompanion != null) {
            String strColorUtilsCompanion = this.ICustomTabsCallbackStubProxy.ColorUtilsCompanion(eventTime.Messages_gKt, (MediaSource.MediaPeriodId) Assertions.FlutterError(eventTime.WakelockPlusApiCompanion));
            Long l = this.ColorUtils.get(strColorUtilsCompanion);
            Long l2 = this.FlutterError.get(strColorUtilsCompanion);
            this.ColorUtils.put(strColorUtilsCompanion, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            this.FlutterError.put(strColorUtilsCompanion, Long.valueOf((l2 != null ? l2.longValue() : 0L) + ((long) i)));
        }
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        if (eventTime.WakelockPlusApiCompanion == null) {
            return;
        }
        PendingFormatUpdate pendingFormatUpdate = new PendingFormatUpdate((Format) Assertions.FlutterError(mediaLoadData.ColorUtilsCompanion), mediaLoadData.ToggleMessageCompanion, this.ICustomTabsCallbackStubProxy.ColorUtilsCompanion(eventTime.Messages_gKt, (MediaSource.MediaPeriodId) Assertions.FlutterError(eventTime.WakelockPlusApiCompanion)));
        int i = mediaLoadData.WakelockPlusApi;
        if (i != 0) {
            if (i == 1) {
                this._BOUNDARY = pendingFormatUpdate;
                return;
            } else if (i != 2) {
                if (i == 3) {
                    this._CREATION = pendingFormatUpdate;
                    return;
                }
                return;
            }
        }
        this.ICustomTabsService = pendingFormatUpdate;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtils(AnalyticsListener.EventTime eventTime, VideoSize videoSize) {
        PendingFormatUpdate pendingFormatUpdate = this.ICustomTabsService;
        if (pendingFormatUpdate == null || pendingFormatUpdate.ColorUtilsCompanion.INotificationSideChannel != -1) {
            return;
        }
        Format.Builder builder = new Format.Builder(pendingFormatUpdate.ColorUtilsCompanion, (byte) 0);
        builder.IPostMessageServiceStub = videoSize.IsEnabledMessage;
        builder.WakelockPlusApiCompanionExternalSyntheticLambda1 = videoSize.ColorUtils;
        this.ICustomTabsService = new PendingFormatUpdate(new Format(builder, (byte) 0), pendingFormatUpdate.FlutterError, pendingFormatUpdate.IsEnabledMessageCompanion);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData, IOException iOException) {
        this.WakelockPlusApiCompanioncodec2 = mediaLoadData.IsEnabledMessageCompanion;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void FlutterError(Player player, AnalyticsListener.Events events) {
        int i;
        int i2;
        PendingFormatUpdate pendingFormatUpdate;
        int i3;
        int i4;
        Format format;
        int i5;
        boolean z;
        ErrorInfo errorInfo;
        ErrorInfo errorInfo2;
        ErrorInfo errorInfo3;
        ErrorInfo errorInfo4;
        ErrorInfo errorInfo5;
        ErrorInfo errorInfo6;
        DrmInitData drmInitData;
        int i6;
        if (events.ColorUtilsCompanion.IsEnabledMessage.size() == 0) {
            return;
        }
        for (int i7 = 0; i7 < events.ColorUtilsCompanion.IsEnabledMessage.size(); i7++) {
            FlagSet flagSet = events.ColorUtilsCompanion;
            Assertions.ColorUtilsCompanion(i7, flagSet.IsEnabledMessage.size());
            int iKeyAt = flagSet.IsEnabledMessage.keyAt(i7);
            AnalyticsListener.EventTime eventTime = (AnalyticsListener.EventTime) Assertions.FlutterError(events.ColorUtils.get(iKeyAt));
            if (iKeyAt == 0) {
                this.ICustomTabsCallbackStubProxy.ColorUtils(eventTime);
            } else if (iKeyAt == 11) {
                this.ICustomTabsCallbackStubProxy.IsEnabledMessage(eventTime, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            } else {
                this.ICustomTabsCallbackStubProxy.IsEnabledMessage(eventTime);
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (events.ColorUtilsCompanion.IsEnabledMessage.get(0)) {
            AnalyticsListener.EventTime eventTime2 = (AnalyticsListener.EventTime) Assertions.FlutterError(events.ColorUtils.get(0));
            if (this.CoroutineDebuggingKt != null) {
                IsEnabledMessage(eventTime2.Messages_gKt, eventTime2.WakelockPlusApiCompanion);
            }
        }
        if (events.ColorUtilsCompanion.IsEnabledMessage.get(2) && this.CoroutineDebuggingKt != null) {
            UnmodifiableIterator<Tracks.Group> it = player.ICustomTabsCallback().ColorUtilsCompanion.iterator();
            loop1: while (true) {
                if (!it.hasNext()) {
                    drmInitData = null;
                    break;
                }
                Tracks.Group next = it.next();
                for (int i8 = 0; i8 < next.Messages_gKt; i8++) {
                    if (next.WakelockPlusApi[i8] && (drmInitData = next.WakelockPlusApiCompanion.IsEnabledMessageCompanion[i8].ITrustedWebActivityService) != null) {
                        break loop1;
                    }
                }
            }
            if (drmInitData != null) {
                PlaybackMetrics.Builder builderLI_ = Util$$ExternalSyntheticApiModelOutline5.lI_(Util.ColorUtilsCompanion(this.CoroutineDebuggingKt));
                int i9 = 0;
                while (true) {
                    if (i9 >= drmInitData.schemeDataCount) {
                        i6 = 1;
                        break;
                    }
                    UUID uuid = drmInitData.schemeDatas[i9].uuid;
                    if (uuid.equals(C.FlutterError)) {
                        i6 = 3;
                        break;
                    } else if (uuid.equals(C.IsEnabledMessageCompanion)) {
                        i6 = 2;
                        break;
                    } else {
                        if (uuid.equals(C.ColorUtilsCompanion)) {
                            i6 = 6;
                            break;
                        }
                        i9++;
                    }
                }
                builderLI_.setDrmType(i6);
            }
        }
        if (events.ColorUtilsCompanion.IsEnabledMessage.get(1011)) {
            this.IsEnabledMessageCompanion++;
        }
        PlaybackException playbackException = this.ICustomTabsCallback;
        if (playbackException != null) {
            Context context = this.ToggleMessage;
            boolean z2 = this.WakelockPlusApiCompanioncodec2 == 4;
            if (playbackException.IsEnabledMessageCompanion == 1001) {
                errorInfo6 = new ErrorInfo(20, 0);
            } else {
                if (playbackException instanceof ExoPlaybackException) {
                    ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
                    z = exoPlaybackException.ToggleMessage == 1;
                    i5 = exoPlaybackException.WakelockPlusApi;
                } else {
                    i5 = 0;
                    z = false;
                }
                Throwable th = (Throwable) Assertions.FlutterError(playbackException.getCause());
                if (th instanceof IOException) {
                    if (th instanceof HttpDataSource.InvalidResponseCodeException) {
                        errorInfo3 = new ErrorInfo(5, ((HttpDataSource.InvalidResponseCodeException) th).WakelockPlusApiCompanion);
                    } else {
                        if ((th instanceof HttpDataSource.InvalidContentTypeException) || (th instanceof ParserException)) {
                            i2 = 6;
                            errorInfo3 = new ErrorInfo(z2 ? 10 : 11, 0);
                        } else {
                            boolean z3 = th instanceof HttpDataSource.HttpDataSourceException;
                            if (z3 || (th instanceof UdpDataSource.UdpDataSourceException)) {
                                if (NetworkTypeObserver.IsEnabledMessageCompanion(context).ColorUtils() == 1) {
                                    errorInfo6 = new ErrorInfo(3, 0);
                                } else {
                                    Throwable cause = th.getCause();
                                    if (cause instanceof UnknownHostException) {
                                        i2 = 6;
                                        errorInfo3 = new ErrorInfo(6, 0);
                                    } else {
                                        i2 = 6;
                                        if (cause instanceof SocketTimeoutException) {
                                            errorInfo5 = new ErrorInfo(7, 0);
                                        } else if (z3 && ((HttpDataSource.HttpDataSourceException) th).ColorUtilsCompanion == 1) {
                                            errorInfo5 = new ErrorInfo(4, 0);
                                        } else {
                                            i = 13;
                                            errorInfo3 = new ErrorInfo(8, 0);
                                            this.IsEnabledMessage.reportPlaybackErrorEvent(Util$$ExternalSyntheticApiModelOutline5.lz_().setTimeSinceCreatedMillis(jElapsedRealtime - this.ICustomTabsServiceStub).setErrorCode(errorInfo3.FlutterError).setSubErrorCode(errorInfo3.ColorUtils).setException(playbackException).build());
                                            this.ICustomTabsServiceDefault = true;
                                            this.ICustomTabsCallback = null;
                                        }
                                        errorInfo3 = errorInfo5;
                                    }
                                }
                            } else if (playbackException.IsEnabledMessageCompanion == 1002) {
                                errorInfo6 = new ErrorInfo(21, 0);
                            } else if (th instanceof DrmSession.DrmSessionException) {
                                Throwable th2 = (Throwable) Assertions.FlutterError(th.getCause());
                                if (Util.ToggleMessage >= 21 && (th2 instanceof MediaDrm.MediaDrmStateException)) {
                                    int iFlutterError = Util.FlutterError(((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo());
                                    errorInfo3 = new ErrorInfo(IsEnabledMessageCompanion(iFlutterError), iFlutterError);
                                } else if (Util.ToggleMessage >= 23 && (th2 instanceof MediaDrmResetException)) {
                                    errorInfo6 = new ErrorInfo(27, 0);
                                } else if (th2 instanceof NotProvisionedException) {
                                    errorInfo6 = new ErrorInfo(24, 0);
                                } else if (th2 instanceof DeniedByServerException) {
                                    errorInfo6 = new ErrorInfo(29, 0);
                                } else if (th2 instanceof UnsupportedDrmException) {
                                    errorInfo6 = new ErrorInfo(23, 0);
                                } else if (th2 instanceof DefaultDrmSessionManager.MissingSchemeDataException) {
                                    errorInfo6 = new ErrorInfo(28, 0);
                                } else {
                                    errorInfo6 = new ErrorInfo(30, 0);
                                }
                            } else if ((th instanceof FileDataSource.FileDataSourceException) && (th.getCause() instanceof FileNotFoundException)) {
                                Throwable cause2 = ((Throwable) Assertions.FlutterError(th.getCause())).getCause();
                                if (Util.ToggleMessage >= 21 && (cause2 instanceof ErrnoException) && ((ErrnoException) cause2).errno == OsConstants.EACCES) {
                                    errorInfo6 = new ErrorInfo(32, 0);
                                } else {
                                    errorInfo6 = new ErrorInfo(31, 0);
                                }
                            } else {
                                errorInfo6 = new ErrorInfo(9, 0);
                            }
                        }
                        i = 13;
                        this.IsEnabledMessage.reportPlaybackErrorEvent(Util$$ExternalSyntheticApiModelOutline5.lz_().setTimeSinceCreatedMillis(jElapsedRealtime - this.ICustomTabsServiceStub).setErrorCode(errorInfo3.FlutterError).setSubErrorCode(errorInfo3.ColorUtils).setException(playbackException).build());
                        this.ICustomTabsServiceDefault = true;
                        this.ICustomTabsCallback = null;
                    }
                    i = 13;
                    i2 = 6;
                    this.IsEnabledMessage.reportPlaybackErrorEvent(Util$$ExternalSyntheticApiModelOutline5.lz_().setTimeSinceCreatedMillis(jElapsedRealtime - this.ICustomTabsServiceStub).setErrorCode(errorInfo3.FlutterError).setSubErrorCode(errorInfo3.ColorUtils).setException(playbackException).build());
                    this.ICustomTabsServiceDefault = true;
                    this.ICustomTabsCallback = null;
                } else {
                    i2 = 6;
                    if (z && (i5 == 0 || i5 == 1)) {
                        errorInfo3 = new ErrorInfo(35, 0);
                    } else {
                        if (z && i5 == 3) {
                            errorInfo4 = new ErrorInfo(15, 0);
                        } else if (z && i5 == 2) {
                            errorInfo4 = new ErrorInfo(23, 0);
                        } else {
                            if (th instanceof MediaCodecRenderer.DecoderInitializationException) {
                                i = 13;
                                errorInfo3 = new ErrorInfo(13, Util.FlutterError(((MediaCodecRenderer.DecoderInitializationException) th).FlutterError));
                            } else {
                                i = 13;
                                if (th instanceof MediaCodecDecoderException) {
                                    errorInfo2 = new ErrorInfo(14, ((MediaCodecDecoderException) th).IsEnabledMessage);
                                } else {
                                    if (th instanceof OutOfMemoryError) {
                                        errorInfo = new ErrorInfo(14, 0);
                                    } else if (th instanceof AudioSink.InitializationException) {
                                        errorInfo3 = new ErrorInfo(17, ((AudioSink.InitializationException) th).ColorUtilsCompanion);
                                    } else if (th instanceof AudioSink.WriteException) {
                                        errorInfo3 = new ErrorInfo(18, ((AudioSink.WriteException) th).ColorUtilsCompanion);
                                    } else if (th instanceof MediaCodec.CryptoException) {
                                        int errorCode = ((MediaCodec.CryptoException) th).getErrorCode();
                                        errorInfo2 = new ErrorInfo(IsEnabledMessageCompanion(errorCode), errorCode);
                                    } else {
                                        errorInfo = new ErrorInfo(22, 0);
                                    }
                                    errorInfo3 = errorInfo;
                                }
                                errorInfo3 = errorInfo2;
                            }
                            this.IsEnabledMessage.reportPlaybackErrorEvent(Util$$ExternalSyntheticApiModelOutline5.lz_().setTimeSinceCreatedMillis(jElapsedRealtime - this.ICustomTabsServiceStub).setErrorCode(errorInfo3.FlutterError).setSubErrorCode(errorInfo3.ColorUtils).setException(playbackException).build());
                            this.ICustomTabsServiceDefault = true;
                            this.ICustomTabsCallback = null;
                        }
                        errorInfo3 = errorInfo4;
                    }
                    i = 13;
                    this.IsEnabledMessage.reportPlaybackErrorEvent(Util$$ExternalSyntheticApiModelOutline5.lz_().setTimeSinceCreatedMillis(jElapsedRealtime - this.ICustomTabsServiceStub).setErrorCode(errorInfo3.FlutterError).setSubErrorCode(errorInfo3.ColorUtils).setException(playbackException).build());
                    this.ICustomTabsServiceDefault = true;
                    this.ICustomTabsCallback = null;
                }
            }
            errorInfo3 = errorInfo6;
            i = 13;
            i2 = 6;
            this.IsEnabledMessage.reportPlaybackErrorEvent(Util$$ExternalSyntheticApiModelOutline5.lz_().setTimeSinceCreatedMillis(jElapsedRealtime - this.ICustomTabsServiceStub).setErrorCode(errorInfo3.FlutterError).setSubErrorCode(errorInfo3.ColorUtils).setException(playbackException).build());
            this.ICustomTabsServiceDefault = true;
            this.ICustomTabsCallback = null;
        } else {
            i = 13;
            i2 = 6;
        }
        if (events.ColorUtilsCompanion.IsEnabledMessage.get(2)) {
            Tracks tracksICustomTabsCallback = player.ICustomTabsCallback();
            boolean zIsEnabledMessageCompanion = tracksICustomTabsCallback.IsEnabledMessageCompanion(2);
            boolean zIsEnabledMessageCompanion2 = tracksICustomTabsCallback.IsEnabledMessageCompanion(1);
            boolean zIsEnabledMessageCompanion3 = tracksICustomTabsCallback.IsEnabledMessageCompanion(3);
            if (zIsEnabledMessageCompanion || zIsEnabledMessageCompanion2 || zIsEnabledMessageCompanion3) {
                if (zIsEnabledMessageCompanion) {
                    format = null;
                } else {
                    format = null;
                    IsEnabledMessage(jElapsedRealtime, (Format) null, 0);
                }
                if (!zIsEnabledMessageCompanion2) {
                    ColorUtils(jElapsedRealtime, format, 0);
                }
                if (!zIsEnabledMessageCompanion3) {
                    IsEnabledMessageCompanion(jElapsedRealtime, format, 0);
                }
            }
        }
        if (IsEnabledMessageCompanion(this.ICustomTabsService) && this.ICustomTabsService.ColorUtilsCompanion.INotificationSideChannel != -1) {
            IsEnabledMessage(jElapsedRealtime, this.ICustomTabsService.ColorUtilsCompanion, this.ICustomTabsService.FlutterError);
            this.ICustomTabsService = null;
        }
        if (IsEnabledMessageCompanion(this._BOUNDARY)) {
            ColorUtils(jElapsedRealtime, this._BOUNDARY.ColorUtilsCompanion, this._BOUNDARY.FlutterError);
            pendingFormatUpdate = null;
            this._BOUNDARY = null;
        } else {
            pendingFormatUpdate = null;
        }
        if (IsEnabledMessageCompanion(this._CREATION)) {
            IsEnabledMessageCompanion(jElapsedRealtime, this._CREATION.ColorUtilsCompanion, this._CREATION.FlutterError);
            this._CREATION = pendingFormatUpdate;
        }
        switch (NetworkTypeObserver.IsEnabledMessageCompanion(this.ToggleMessage).ColorUtils()) {
            case 0:
                i3 = 0;
                break;
            case 1:
                i3 = 9;
                break;
            case 2:
                i3 = 2;
                break;
            case 3:
                i3 = 4;
                break;
            case 4:
                i3 = 5;
                break;
            case 5:
                i3 = i2;
                break;
            case 6:
            case 8:
            default:
                i3 = 1;
                break;
            case 7:
                i3 = 3;
                break;
            case 9:
                i3 = 8;
                break;
            case 10:
                i3 = 7;
                break;
        }
        if (i3 != this.WakelockPlusApiCompanion) {
            this.WakelockPlusApiCompanion = i3;
            this.IsEnabledMessage.reportNetworkEvent(Util$$ExternalSyntheticApiModelOutline5.lv_().setNetworkType(i3).setTimeSinceCreatedMillis(jElapsedRealtime - this.ICustomTabsServiceStub).build());
        }
        if (player.ICustomTabsCallback_Parcel() != 2) {
            this.ICustomTabsCallbackDefault = false;
        }
        if (player.ICustomTabsCallbackStubProxy() == null) {
            this.WakelockPlusApiCodec = false;
            i4 = 10;
        } else {
            i4 = 10;
            if (events.ColorUtilsCompanion.IsEnabledMessage.get(10)) {
                this.WakelockPlusApiCodec = true;
            }
        }
        int iICustomTabsCallback_Parcel = player.ICustomTabsCallback_Parcel();
        if (this.ICustomTabsCallbackDefault) {
            i4 = 5;
        } else if (this.WakelockPlusApiCodec) {
            i4 = i;
        } else if (iICustomTabsCallback_Parcel == 4) {
            i4 = 11;
        } else if (iICustomTabsCallback_Parcel == 2) {
            int i10 = this.ToggleMessageCompanion;
            if (i10 == 0 || i10 == 2 || i10 == 12) {
                i4 = 2;
            } else if (!player.ICustomTabsService()) {
                i4 = 7;
            } else if (player.ICustomTabsServiceDefault() == 0) {
                i4 = i2;
            }
        } else {
            i4 = 3;
            if (iICustomTabsCallback_Parcel != 3) {
                i4 = (iICustomTabsCallback_Parcel != 1 || this.ToggleMessageCompanion == 0) ? this.ToggleMessageCompanion : 12;
            } else if (!player.ICustomTabsService()) {
                i4 = 4;
            } else if (player.ICustomTabsServiceDefault() != 0) {
                i4 = 9;
            }
        }
        if (this.ToggleMessageCompanion != i4) {
            this.ToggleMessageCompanion = i4;
            this.ICustomTabsServiceDefault = true;
            this.IsEnabledMessage.reportPlaybackStateEvent(Util$$ExternalSyntheticApiModelOutline5.lL_().setState(this.ToggleMessageCompanion).setTimeSinceCreatedMillis(jElapsedRealtime - this.ICustomTabsServiceStub).build());
        }
        if (events.ColorUtilsCompanion.IsEnabledMessage.get(com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener.EVENT_PLAYER_RELEASED)) {
            this.ICustomTabsCallbackStubProxy.ColorUtilsCompanion((AnalyticsListener.EventTime) Assertions.FlutterError(events.ColorUtils.get(com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener.EVENT_PLAYER_RELEASED)));
        }
    }

    @EnsuresNonNullIf
    private boolean IsEnabledMessageCompanion(PendingFormatUpdate pendingFormatUpdate) {
        return pendingFormatUpdate != null && pendingFormatUpdate.IsEnabledMessageCompanion.equals(this.ICustomTabsCallbackStubProxy.ColorUtils());
    }

    private void IsEnabledMessage(long j, Format format, int i) {
        if (Util.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1, format)) {
            return;
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 == null && i == 0) {
            i = 1;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = format;
        IsEnabledMessageCompanion(1, j, format, i);
    }

    private void ColorUtils(long j, Format format, int i) {
        if (Util.IsEnabledMessageCompanion(this.WakelockPlusApi, format)) {
            return;
        }
        if (this.WakelockPlusApi == null && i == 0) {
            i = 1;
        }
        this.WakelockPlusApi = format;
        IsEnabledMessageCompanion(0, j, format, i);
    }

    private void IsEnabledMessageCompanion(long j, Format format, int i) {
        if (Util.IsEnabledMessageCompanion(this.Messages_gKt, format)) {
            return;
        }
        if (this.Messages_gKt == null && i == 0) {
            i = 1;
        }
        this.Messages_gKt = format;
        IsEnabledMessageCompanion(2, j, format, i);
    }

    private void IsEnabledMessageCompanion(int i, long j, Format format, int i2) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = Util$$ExternalSyntheticApiModelOutline5.lP_(i).setTimeSinceCreatedMillis(j - this.ICustomTabsServiceStub);
        if (format != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(i2 != 1 ? i2 != 2 ? i2 != 3 ? 1 : 4 : 3 : 2);
            if (format.IPostMessageService_Parcel != null) {
                timeSinceCreatedMillis.setContainerMimeType(format.IPostMessageService_Parcel);
            }
            if (format.MediaBrowserCompatApi21Impl != null) {
                timeSinceCreatedMillis.setSampleMimeType(format.MediaBrowserCompatApi21Impl);
            }
            if (format.IPostMessageServiceStub != null) {
                timeSinceCreatedMillis.setCodecName(format.IPostMessageServiceStub);
            }
            if (format.IEngagementSignalsCallbackStubProxy != -1) {
                timeSinceCreatedMillis.setBitrate(format.IEngagementSignalsCallbackStubProxy);
            }
            if (format.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal != -1) {
                timeSinceCreatedMillis.setWidth(format.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
            }
            if (format.INotificationSideChannel != -1) {
                timeSinceCreatedMillis.setHeight(format.INotificationSideChannel);
            }
            if (format.IPostMessageService != -1) {
                timeSinceCreatedMillis.setChannelCount(format.IPostMessageService);
            }
            if (format.AudioAttributesImplBaseParcelizer != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(format.AudioAttributesImplBaseParcelizer);
            }
            if (format.INotificationSideChannel_Parcel != null) {
                Pair<String, String> pairColorUtilsCompanion = ColorUtilsCompanion(format.INotificationSideChannel_Parcel);
                timeSinceCreatedMillis.setLanguage((String) pairColorUtilsCompanion.first);
                if (pairColorUtilsCompanion.second != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) pairColorUtilsCompanion.second);
                }
            }
            if (format.ITrustedWebActivityServiceDefault != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(format.ITrustedWebActivityServiceDefault);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.ICustomTabsServiceDefault = true;
        this.IsEnabledMessage.reportTrackChangeEvent(timeSinceCreatedMillis.build());
    }

    @RequiresNonNull
    private void IsEnabledMessage(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId) {
        int iColorUtils;
        PlaybackMetrics.Builder builder = this.CoroutineDebuggingKt;
        if (mediaPeriodId == null || (iColorUtils = timeline.ColorUtils(mediaPeriodId.IsEnabledMessage)) == -1) {
            return;
        }
        int i = 0;
        timeline.IsEnabledMessage(iColorUtils, this.ICustomTabsCallbackStub, false);
        timeline.IsEnabledMessageCompanion(this.ICustomTabsCallbackStub.Messages_gKt, this.IEngagementSignalsCallback, 0L);
        MediaItem mediaItem = this.IEngagementSignalsCallback.ArtificialStackFrames;
        if (mediaItem.IsEnabledMessage != null) {
            int iIsEnabledMessageCompanion = Util.IsEnabledMessageCompanion(mediaItem.IsEnabledMessage.ToggleMessage, mediaItem.IsEnabledMessage.FlutterError);
            i = iIsEnabledMessageCompanion != 0 ? iIsEnabledMessageCompanion != 1 ? iIsEnabledMessageCompanion != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (this.IEngagementSignalsCallback.ColorUtils != com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET && !this.IEngagementSignalsCallback.Messages_gKt && !this.IEngagementSignalsCallback.WakelockPlusApi && this.IEngagementSignalsCallback.ToggleMessage == null) {
            builder.setMediaDurationMillis(Util.ColorUtils(this.IEngagementSignalsCallback.ColorUtils));
        }
        builder.setPlaybackType(this.IEngagementSignalsCallback.ToggleMessage == null ? 1 : 2);
        this.ICustomTabsServiceDefault = true;
    }

    private void ICustomTabsService_Parcel() {
        PlaybackMetrics.Builder builder = this.CoroutineDebuggingKt;
        if (builder != null && this.ICustomTabsServiceDefault) {
            builder.setAudioUnderrunCount(this.IsEnabledMessageCompanion);
            this.CoroutineDebuggingKt.setVideoFramesDropped(this.ArtificialStackFrames);
            this.CoroutineDebuggingKt.setVideoFramesPlayed(this.ICustomTabsCallback_Parcel);
            Long l = this.FlutterError.get(this.ColorUtilsCompanion);
            this.CoroutineDebuggingKt.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = this.ColorUtils.get(this.ColorUtilsCompanion);
            this.CoroutineDebuggingKt.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.CoroutineDebuggingKt.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            this.IsEnabledMessage.reportPlaybackMetrics(this.CoroutineDebuggingKt.build());
        }
        this.CoroutineDebuggingKt = null;
        this.ColorUtilsCompanion = null;
        this.IsEnabledMessageCompanion = 0;
        this.ArtificialStackFrames = 0;
        this.ICustomTabsCallback_Parcel = 0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
        this.WakelockPlusApi = null;
        this.Messages_gKt = null;
        this.ICustomTabsServiceDefault = false;
    }

    private static Pair<String, String> ColorUtilsCompanion(String str) {
        String[] strArrColorUtilsCompanion = Util.ColorUtilsCompanion(str, Global.HYPHEN);
        return Pair.create(strArrColorUtilsCompanion[0], strArrColorUtilsCompanion.length >= 2 ? strArrColorUtilsCompanion[1] : null);
    }

    private static int IsEnabledMessageCompanion(int i) {
        switch (Util.ColorUtils(i)) {
            case com.appsamurai.storyly.exoplayer2.common.PlaybackException.ERROR_CODE_DRM_PROVISIONING_FAILED /* 6002 */:
                return 24;
            case com.appsamurai.storyly.exoplayer2.common.PlaybackException.ERROR_CODE_DRM_CONTENT_ERROR /* 6003 */:
                return 28;
            case com.appsamurai.storyly.exoplayer2.common.PlaybackException.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED /* 6004 */:
                return 25;
            case com.appsamurai.storyly.exoplayer2.common.PlaybackException.ERROR_CODE_DRM_DISALLOWED_OPERATION /* 6005 */:
                return 26;
            default:
                return 27;
        }
    }

    static final class ErrorInfo {
        public final int ColorUtils;
        public final int FlutterError;

        public ErrorInfo(int i, int i2) {
            this.FlutterError = i;
            this.ColorUtils = i2;
        }
    }

    static final class PendingFormatUpdate {
        public final Format ColorUtilsCompanion;
        public final int FlutterError;
        public final String IsEnabledMessageCompanion;

        public PendingFormatUpdate(Format format, int i, String str) {
            this.ColorUtilsCompanion = format;
            this.FlutterError = i;
            this.IsEnabledMessageCompanion = str;
        }
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void FlutterError(AnalyticsListener.EventTime eventTime, float f) {
        AnalyticsListener.CC.MediaBrowserCompatCustomActionResultReceiver();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IEngagementSignalsCallback() {
        AnalyticsListener.CC.MediaBrowserCompatItemCallback();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime, Format format) {
        AnalyticsListener.CC.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ICustomTabsServiceStubProxy() {
        AnalyticsListener.CC.MediaBrowserCompatCustomActionCallback();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ToggleMessage(AnalyticsListener.EventTime eventTime) {
        AnalyticsListener.CC.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtils(AnalyticsListener.EventTime eventTime, String str) {
        AnalyticsListener.CC.MediaBrowserCompatConnectionCallback();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void FlutterError(AnalyticsListener.EventTime eventTime, String str) {
        AnalyticsListener.CC.MediaBrowserCompatApi21Impl();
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
    public final /* synthetic */ void FlutterError(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        AnalyticsListener.CC.AudioAttributesImplApi21Parcelizer();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtils(AnalyticsListener.EventTime eventTime, Tracks tracks) {
        AnalyticsListener.CC.IconCompatParcelizer();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ICustomTabsService() {
        AnalyticsListener.CC.write();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void WakelockPlusApi(AnalyticsListener.EventTime eventTime, int i) {
        AnalyticsListener.CC.AudioAttributesCompatParcelizer();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void FlutterError(AnalyticsListener.EventTime eventTime, int i, int i2) {
        AnalyticsListener.CC.AudioAttributesImplApi26Parcelizer();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IsEnabledMessage(AnalyticsListener.EventTime eventTime, boolean z) {
        AnalyticsListener.CC.read();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime, boolean z) {
        AnalyticsListener.CC.RemoteActionCompatParcelizer();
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
    public final /* synthetic */ void ToggleMessage(AnalyticsListener.EventTime eventTime, int i) {
        AnalyticsListener.CC.INotificationSideChannelDefault();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime, Object obj) {
        AnalyticsListener.CC.ITrustedWebActivityServiceStubProxy();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        if (i == 1) {
            this.ICustomTabsCallbackDefault = true;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i;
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
    public final void ColorUtils(AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
        this.ICustomTabsCallback = playbackException;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void Messages_gKt(AnalyticsListener.EventTime eventTime, int i) {
        AnalyticsListener.CC.ITrustedWebActivityServiceDefault();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtils(AnalyticsListener.EventTime eventTime, int i) {
        AnalyticsListener.CC.ITrustedWebActivityCallbackStub();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtils(AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
        AnalyticsListener.CC.ITrustedWebActivityCallback();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime, boolean z, int i) {
        AnalyticsListener.CC.IPostMessageServiceStubProxy();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime, Metadata metadata) {
        AnalyticsListener.CC.IPostMessageService_Parcel();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void CoroutineDebuggingKt() {
        AnalyticsListener.CC.IPostMessageServiceStub();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime, int i) {
        AnalyticsListener.CC.ITrustedWebActivityCallbackDefault();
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
    public final /* synthetic */ void WakelockPlusApiCompanioncodec2() {
        AnalyticsListener.CC.IPostMessageServiceDefault();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void WakelockPlusApiCodec() {
        AnalyticsListener.CC.IEngagementSignalsCallbackStubProxy();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        AnalyticsListener.CC.IEngagementSignalsCallback_Parcel();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void FlutterError(AnalyticsListener.EventTime eventTime, boolean z) {
        AnalyticsListener.CC.IEngagementSignalsCallback();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime, boolean z) {
        AnalyticsListener.CC.ICustomTabsServiceStubProxy();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime, int i) {
        AnalyticsListener.CC.ICustomTabsServiceStub();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void WakelockPlusApiCompanion(AnalyticsListener.EventTime eventTime) {
        AnalyticsListener.CC.ICustomTabsService_Parcel();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void FlutterError(AnalyticsListener.EventTime eventTime, Exception exc) {
        AnalyticsListener.CC.ICustomTabsCallback_Parcel();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void FlutterError(AnalyticsListener.EventTime eventTime, int i) {
        AnalyticsListener.CC.ICustomTabsCallbackStubProxy();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ToggleMessage() {
        AnalyticsListener.CC.ICustomTabsCallbackStub();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void FlutterError(AnalyticsListener.EventTime eventTime) {
        AnalyticsListener.CC.ICustomTabsService();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtils(AnalyticsListener.EventTime eventTime) {
        AnalyticsListener.CC.ICustomTabsServiceDefault();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime) {
        AnalyticsListener.CC.ICustomTabsCallback();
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
    public final /* synthetic */ void ColorUtils(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
        AnalyticsListener.CC.WakelockPlusApiCompanioncodec2();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtils(AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig) {
        AnalyticsListener.CC.WakelockPlusApiCodec();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void FlutterError(AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig) {
        AnalyticsListener.CC.WakelockPlusApiCompanionExternalSyntheticLambda0();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void FlutterError() {
        AnalyticsListener.CC.WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IsEnabledMessage(AnalyticsListener.EventTime eventTime, int i) {
        AnalyticsListener.CC.WakelockPlusApiCompanion();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtilsCompanion() {
        AnalyticsListener.CC.WakelockPlusApi();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void FlutterError(AnalyticsListener.EventTime eventTime, Format format) {
        AnalyticsListener.CC.ToggleMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime) {
        AnalyticsListener.CC.Messages_gKt();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IsEnabledMessage(AnalyticsListener.EventTime eventTime) {
        AnalyticsListener.CC.ToggleMessage();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime, String str) {
        AnalyticsListener.CC.ColorUtils();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime, String str) {
        AnalyticsListener.CC.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtils() {
        AnalyticsListener.CC.FlutterError();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IsEnabledMessageCompanion() {
        AnalyticsListener.CC.IsEnabledMessage();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtils(AnalyticsListener.EventTime eventTime, AudioAttributes audioAttributes) {
        AnalyticsListener.CC.ColorUtilsCompanion();
    }
}
