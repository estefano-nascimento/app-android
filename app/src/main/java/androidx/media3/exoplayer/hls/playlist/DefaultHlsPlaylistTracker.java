package androidx.media3.exoplayer.hls.playlist;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.exoplayer.hls.HlsDataSourceFactory;
import androidx.media3.exoplayer.hls.playlist.DefaultHlsPlaylistTracker;
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.ParsingLoadable;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.collect.Iterables;
import com.tencent.could.huiyansdk.overseas.HuiYanOsConfig;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultHlsPlaylistTracker implements HlsPlaylistTracker, Loader.Callback<ParsingLoadable<HlsPlaylist>> {
    public static final HlsPlaylistTracker.Factory FlutterError = new HlsPlaylistTracker.Factory() { // from class: androidx.media3.exoplayer.hls.playlist.DefaultHlsPlaylistTracker$$ExternalSyntheticLambda0
        @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker.Factory
        public final HlsPlaylistTracker FlutterError(HlsDataSourceFactory hlsDataSourceFactory, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistParserFactory hlsPlaylistParserFactory) {
            return new DefaultHlsPlaylistTracker(hlsDataSourceFactory, loadErrorHandlingPolicy, hlsPlaylistParserFactory);
        }
    };
    private final HlsPlaylistParserFactory ArtificialStackFrames;
    private MediaSourceEventListener.EventDispatcher ColorUtils;
    private Loader ColorUtilsCompanion;
    private final HlsDataSourceFactory IsEnabledMessage;
    private long IsEnabledMessageCompanion;
    private HlsMultivariantPlaylist Messages_gKt;
    private final LoadErrorHandlingPolicy ToggleMessage;
    private final CopyOnWriteArrayList<HlsPlaylistTracker.PlaylistEventListener> ToggleMessageCompanion;
    private boolean WakelockPlusApi;
    private Handler WakelockPlusApiCodec;
    private final HashMap<Uri, MediaPlaylistBundle> WakelockPlusApiCompanion;
    private Uri WakelockPlusApiCompanionExternalSyntheticLambda0;
    private HlsMediaPlaylist WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final double WakelockPlusApiCompanioncodec2;
    private HlsPlaylistTracker.PrimaryPlaylistListener _CREATION;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    public final /* synthetic */ void ColorUtils(Loader.Loadable loadable, long j, long j2) {
        HlsMultivariantPlaylist hlsMultivariantPlaylistFlutterError;
        ParsingLoadable parsingLoadable = (ParsingLoadable) loadable;
        HlsPlaylist hlsPlaylist = (HlsPlaylist) parsingLoadable.FlutterError;
        boolean z = hlsPlaylist instanceof HlsMediaPlaylist;
        if (z) {
            hlsMultivariantPlaylistFlutterError = HlsMultivariantPlaylist.FlutterError(hlsPlaylist.ICustomTabsCallback);
        } else {
            hlsMultivariantPlaylistFlutterError = (HlsMultivariantPlaylist) hlsPlaylist;
        }
        this.Messages_gKt = hlsMultivariantPlaylistFlutterError;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = hlsMultivariantPlaylistFlutterError.Messages_gKt.get(0).IsEnabledMessageCompanion;
        this.ToggleMessageCompanion.add(new FirstPrimaryMediaPlaylistListener(this, 0 == true ? 1 : 0));
        List<Uri> list = hlsMultivariantPlaylistFlutterError.ColorUtilsCompanion;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Uri uri = list.get(i);
            this.WakelockPlusApiCompanion.put(uri, new MediaPlaylistBundle(uri));
        }
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.ColorUtils, parsingLoadable.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessage, j, j2, parsingLoadable.IsEnabledMessage.ColorUtilsCompanion);
        MediaPlaylistBundle mediaPlaylistBundle = this.WakelockPlusApiCompanion.get(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        if (z) {
            mediaPlaylistBundle.ColorUtils((HlsMediaPlaylist) hlsPlaylist, loadEventInfo);
        } else {
            mediaPlaylistBundle.ColorUtilsCompanion(mediaPlaylistBundle.WakelockPlusApi);
        }
        LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.ToggleMessage;
        long j3 = parsingLoadable.ColorUtils;
        loadErrorHandlingPolicy.ColorUtils();
        this.ColorUtils.ColorUtilsCompanion(loadEventInfo, 4, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    public final /* synthetic */ void IsEnabledMessage(Loader.Loadable loadable, long j, long j2, boolean z) {
        ParsingLoadable parsingLoadable = (ParsingLoadable) loadable;
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.ColorUtils, parsingLoadable.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessage, j, j2, parsingLoadable.IsEnabledMessage.ColorUtilsCompanion);
        LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.ToggleMessage;
        long j3 = parsingLoadable.ColorUtils;
        loadErrorHandlingPolicy.ColorUtils();
        this.ColorUtils.ColorUtils(loadEventInfo, 4, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    public final /* synthetic */ Loader.LoadErrorAction IsEnabledMessageCompanion(Loader.Loadable loadable, long j, long j2, IOException iOException, int i) {
        ParsingLoadable parsingLoadable = (ParsingLoadable) loadable;
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.ColorUtils, parsingLoadable.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessage, j, j2, parsingLoadable.IsEnabledMessage.ColorUtilsCompanion);
        long jFlutterError = this.ToggleMessage.FlutterError(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(parsingLoadable.ColorUtilsCompanion), iOException, i));
        boolean z = jFlutterError == C.TIME_UNSET;
        this.ColorUtils.IsEnabledMessage(loadEventInfo, parsingLoadable.ColorUtilsCompanion, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, iOException, z);
        if (z) {
            LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.ToggleMessage;
            long j3 = parsingLoadable.ColorUtils;
            loadErrorHandlingPolicy.ColorUtils();
        }
        if (z) {
            return Loader.FlutterError;
        }
        return Loader.FlutterError(false, jFlutterError);
    }

    static /* synthetic */ void ColorUtilsCompanion(DefaultHlsPlaylistTracker defaultHlsPlaylistTracker, Uri uri, HlsMediaPlaylist hlsMediaPlaylist) {
        if (uri.equals(defaultHlsPlaylistTracker.WakelockPlusApiCompanionExternalSyntheticLambda0)) {
            if (defaultHlsPlaylistTracker.WakelockPlusApiCompanionExternalSyntheticLambda1 == null) {
                defaultHlsPlaylistTracker.WakelockPlusApi = !hlsMediaPlaylist.FlutterError;
                defaultHlsPlaylistTracker.IsEnabledMessageCompanion = hlsMediaPlaylist._CREATION;
            }
            defaultHlsPlaylistTracker.WakelockPlusApiCompanionExternalSyntheticLambda1 = hlsMediaPlaylist;
            defaultHlsPlaylistTracker._CREATION.IsEnabledMessageCompanion(hlsMediaPlaylist);
        }
        Iterator<HlsPlaylistTracker.PlaylistEventListener> it = defaultHlsPlaylistTracker.ToggleMessageCompanion.iterator();
        while (it.hasNext()) {
            it.next().WakelockPlusApi();
        }
    }

    static /* synthetic */ boolean ColorUtilsCompanion(DefaultHlsPlaylistTracker defaultHlsPlaylistTracker, Uri uri, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo, boolean z) {
        Iterator<HlsPlaylistTracker.PlaylistEventListener> it = defaultHlsPlaylistTracker.ToggleMessageCompanion.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            z2 |= !it.next().ColorUtils(uri, loadErrorInfo, z);
        }
        return z2;
    }

    static /* synthetic */ boolean ToggleMessage(DefaultHlsPlaylistTracker defaultHlsPlaylistTracker) {
        List<HlsMultivariantPlaylist.Variant> list = defaultHlsPlaylistTracker.Messages_gKt.Messages_gKt;
        int size = list.size();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < size; i++) {
            MediaPlaylistBundle mediaPlaylistBundle = (MediaPlaylistBundle) Assertions.FlutterError(defaultHlsPlaylistTracker.WakelockPlusApiCompanion.get(list.get(i).IsEnabledMessageCompanion));
            if (jElapsedRealtime > mediaPlaylistBundle.ToggleMessageCompanion) {
                Uri uri = mediaPlaylistBundle.WakelockPlusApi;
                defaultHlsPlaylistTracker.WakelockPlusApiCompanionExternalSyntheticLambda0 = uri;
                mediaPlaylistBundle.ColorUtilsCompanion(defaultHlsPlaylistTracker.FlutterError(uri));
                return true;
            }
        }
        return false;
    }

    public DefaultHlsPlaylistTracker(HlsDataSourceFactory hlsDataSourceFactory, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistParserFactory hlsPlaylistParserFactory) {
        this(hlsDataSourceFactory, loadErrorHandlingPolicy, hlsPlaylistParserFactory, (byte) 0);
    }

    private DefaultHlsPlaylistTracker(HlsDataSourceFactory hlsDataSourceFactory, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistParserFactory hlsPlaylistParserFactory, byte b) {
        this.IsEnabledMessage = hlsDataSourceFactory;
        this.ArtificialStackFrames = hlsPlaylistParserFactory;
        this.ToggleMessage = loadErrorHandlingPolicy;
        this.WakelockPlusApiCompanioncodec2 = 3.5d;
        this.ToggleMessageCompanion = new CopyOnWriteArrayList<>();
        this.WakelockPlusApiCompanion = new HashMap<>();
        this.IsEnabledMessageCompanion = C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final void IsEnabledMessage(Uri uri, MediaSourceEventListener.EventDispatcher eventDispatcher, HlsPlaylistTracker.PrimaryPlaylistListener primaryPlaylistListener) {
        this.WakelockPlusApiCodec = Util.IsEnabledMessageCompanion();
        this.ColorUtils = eventDispatcher;
        this._CREATION = primaryPlaylistListener;
        ParsingLoadable parsingLoadable = new ParsingLoadable(this.IsEnabledMessage.IsEnabledMessageCompanion(), uri, 4, this.ArtificialStackFrames.ColorUtilsCompanion());
        Assertions.FlutterError(this.ColorUtilsCompanion == null);
        Loader loader = new Loader("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        this.ColorUtilsCompanion = loader;
        eventDispatcher.IsEnabledMessageCompanion(new LoadEventInfo(parsingLoadable.ColorUtils, parsingLoadable.IsEnabledMessageCompanion, loader.IsEnabledMessage(parsingLoadable, this, this.ToggleMessage.ColorUtilsCompanion(parsingLoadable.ColorUtilsCompanion))), parsingLoadable.ColorUtilsCompanion, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final void FlutterError(HlsPlaylistTracker.PlaylistEventListener playlistEventListener) {
        Assertions.FlutterError(playlistEventListener);
        this.ToggleMessageCompanion.add(playlistEventListener);
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final void ColorUtilsCompanion(HlsPlaylistTracker.PlaylistEventListener playlistEventListener) {
        this.ToggleMessageCompanion.remove(playlistEventListener);
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final HlsMediaPlaylist ColorUtilsCompanion(Uri uri, boolean z) {
        HlsMediaPlaylist hlsMediaPlaylist = this.WakelockPlusApiCompanion.get(uri).Messages_gKt;
        if (hlsMediaPlaylist != null && z) {
            if (!uri.equals(this.WakelockPlusApiCompanionExternalSyntheticLambda0)) {
                List<HlsMultivariantPlaylist.Variant> list = this.Messages_gKt.Messages_gKt;
                int i = 0;
                while (true) {
                    if (i >= list.size()) {
                        break;
                    }
                    if (uri.equals(list.get(i).IsEnabledMessageCompanion)) {
                        HlsMediaPlaylist hlsMediaPlaylist2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                        if (hlsMediaPlaylist2 == null || !hlsMediaPlaylist2.FlutterError) {
                            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = uri;
                            MediaPlaylistBundle mediaPlaylistBundle = this.WakelockPlusApiCompanion.get(uri);
                            HlsMediaPlaylist hlsMediaPlaylist3 = mediaPlaylistBundle.Messages_gKt;
                            if (hlsMediaPlaylist3 == null || !hlsMediaPlaylist3.FlutterError) {
                                mediaPlaylistBundle.ColorUtilsCompanion(FlutterError(uri));
                            } else {
                                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = hlsMediaPlaylist3;
                                this._CREATION.IsEnabledMessageCompanion(hlsMediaPlaylist3);
                            }
                        }
                    } else {
                        i++;
                    }
                }
            }
            MediaPlaylistBundle mediaPlaylistBundle2 = this.WakelockPlusApiCompanion.get(uri);
            HlsMediaPlaylist hlsMediaPlaylist4 = mediaPlaylistBundle2.Messages_gKt;
            if (!mediaPlaylistBundle2.IsEnabledMessageCompanion) {
                mediaPlaylistBundle2.IsEnabledMessageCompanion = true;
                if (hlsMediaPlaylist4 != null && !hlsMediaPlaylist4.FlutterError) {
                    mediaPlaylistBundle2.ColorUtilsCompanion(mediaPlaylistBundle2.IsEnabledMessage());
                }
            }
        }
        return hlsMediaPlaylist;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final boolean IsEnabledMessageCompanion(Uri uri) {
        MediaPlaylistBundle mediaPlaylistBundle = this.WakelockPlusApiCompanion.get(uri);
        if (mediaPlaylistBundle.Messages_gKt == null) {
            return false;
        }
        return mediaPlaylistBundle.Messages_gKt.FlutterError || mediaPlaylistBundle.Messages_gKt.WakelockPlusApiCompanion == 2 || mediaPlaylistBundle.Messages_gKt.WakelockPlusApiCompanion == 1 || mediaPlaylistBundle.ColorUtils + Math.max(HuiYanOsConfig.LONG_CHECK_OVERSEAS_DEFAULT_TIME_OUT, Util.ColorUtils(mediaPlaylistBundle.Messages_gKt.ColorUtilsCompanion)) > SystemClock.elapsedRealtime();
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final void IsEnabledMessage(Uri uri) throws IOException {
        MediaPlaylistBundle mediaPlaylistBundle = this.WakelockPlusApiCompanion.get(uri);
        mediaPlaylistBundle.FlutterError.FlutterError(Integer.MIN_VALUE);
        IOException iOException = mediaPlaylistBundle.IsEnabledMessage;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final void ColorUtils(Uri uri) {
        MediaPlaylistBundle mediaPlaylistBundle = this.WakelockPlusApiCompanion.get(uri);
        mediaPlaylistBundle.ColorUtilsCompanion(mediaPlaylistBundle.IsEnabledMessage());
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final boolean FlutterError(Uri uri, long j) {
        if (this.WakelockPlusApiCompanion.get(uri) != null) {
            return !MediaPlaylistBundle.ColorUtils(r2, j);
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final void ColorUtilsCompanion(Uri uri) {
        MediaPlaylistBundle mediaPlaylistBundle = this.WakelockPlusApiCompanion.get(uri);
        if (mediaPlaylistBundle != null) {
            mediaPlaylistBundle.IsEnabledMessageCompanion = false;
        }
    }

    private Uri FlutterError(Uri uri) {
        HlsMediaPlaylist.RenditionReport renditionReport;
        HlsMediaPlaylist hlsMediaPlaylist = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (hlsMediaPlaylist == null || !hlsMediaPlaylist.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage || (renditionReport = this.WakelockPlusApiCompanionExternalSyntheticLambda1.WakelockPlusApiCompanioncodec2.get(uri)) == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(renditionReport.ColorUtils));
        if (renditionReport.IsEnabledMessage != -1) {
            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(renditionReport.IsEnabledMessage));
        }
        return builderBuildUpon.build();
    }

    private static HlsMediaPlaylist.Segment IsEnabledMessage(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        int i = (int) (hlsMediaPlaylist2.Messages_gKt - hlsMediaPlaylist.Messages_gKt);
        List<HlsMediaPlaylist.Segment> list = hlsMediaPlaylist.ArtificialStackFrames;
        if (i < list.size()) {
            return list.get(i);
        }
        return null;
    }

    final class MediaPlaylistBundle implements Loader.Callback<ParsingLoadable<HlsPlaylist>> {
        long ColorUtils;
        boolean ColorUtilsCompanion;
        final Loader FlutterError = new Loader("DefaultHlsPlaylistTracker:MediaPlaylist");
        IOException IsEnabledMessage;
        boolean IsEnabledMessageCompanion;
        HlsMediaPlaylist Messages_gKt;
        private long ToggleMessageCompanion;
        final Uri WakelockPlusApi;
        private long WakelockPlusApiCompanion;
        private final DataSource WakelockPlusApiCompanionExternalSyntheticLambda1;
        private long WakelockPlusApiCompanioncodec2;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        public final /* synthetic */ void ColorUtils(Loader.Loadable loadable, long j, long j2) {
            ParsingLoadable parsingLoadable = (ParsingLoadable) loadable;
            HlsPlaylist hlsPlaylist = (HlsPlaylist) parsingLoadable.FlutterError;
            LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.ColorUtils, parsingLoadable.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessage, j, j2, parsingLoadable.IsEnabledMessage.ColorUtilsCompanion);
            if (hlsPlaylist instanceof HlsMediaPlaylist) {
                ColorUtils((HlsMediaPlaylist) hlsPlaylist, loadEventInfo);
                DefaultHlsPlaylistTracker.this.ColorUtils.ColorUtilsCompanion(loadEventInfo, 4, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
            } else {
                this.IsEnabledMessage = ParserException.FlutterError("Loaded playlist has unexpected type.", null);
                DefaultHlsPlaylistTracker.this.ColorUtils.IsEnabledMessage(loadEventInfo, 4, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, this.IsEnabledMessage, true);
            }
            LoadErrorHandlingPolicy loadErrorHandlingPolicy = DefaultHlsPlaylistTracker.this.ToggleMessage;
            long j3 = parsingLoadable.ColorUtils;
            loadErrorHandlingPolicy.ColorUtils();
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        public final /* synthetic */ void IsEnabledMessage(Loader.Loadable loadable, long j, long j2, boolean z) {
            ParsingLoadable parsingLoadable = (ParsingLoadable) loadable;
            LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.ColorUtils, parsingLoadable.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessage, j, j2, parsingLoadable.IsEnabledMessage.ColorUtilsCompanion);
            LoadErrorHandlingPolicy loadErrorHandlingPolicy = DefaultHlsPlaylistTracker.this.ToggleMessage;
            long j3 = parsingLoadable.ColorUtils;
            loadErrorHandlingPolicy.ColorUtils();
            DefaultHlsPlaylistTracker.this.ColorUtils.ColorUtils(loadEventInfo, 4, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        public final /* synthetic */ Loader.LoadErrorAction IsEnabledMessageCompanion(Loader.Loadable loadable, long j, long j2, IOException iOException, int i) {
            Loader.LoadErrorAction loadErrorActionFlutterError;
            ParsingLoadable parsingLoadable = (ParsingLoadable) loadable;
            LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.ColorUtils, parsingLoadable.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessage, j, j2, parsingLoadable.IsEnabledMessage.ColorUtilsCompanion);
            boolean z = iOException instanceof HlsPlaylistParser.DeltaUpdateException;
            if ((parsingLoadable.IsEnabledMessage.IsEnabledMessageCompanion.getQueryParameter("_HLS_msn") != null) || z) {
                int i2 = iOException instanceof HttpDataSource.InvalidResponseCodeException ? ((HttpDataSource.InvalidResponseCodeException) iOException).WakelockPlusApiCompanion : Integer.MAX_VALUE;
                if (z || i2 == 400 || i2 == 503) {
                    this.WakelockPlusApiCompanion = SystemClock.elapsedRealtime();
                    ColorUtilsCompanion(this.WakelockPlusApi);
                    ((MediaSourceEventListener.EventDispatcher) Util.ColorUtilsCompanion(DefaultHlsPlaylistTracker.this.ColorUtils)).IsEnabledMessage(loadEventInfo, parsingLoadable.ColorUtilsCompanion, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, iOException, true);
                    return Loader.ColorUtilsCompanion;
                }
            }
            LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo = new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(parsingLoadable.ColorUtilsCompanion), iOException, i);
            if (DefaultHlsPlaylistTracker.ColorUtilsCompanion(DefaultHlsPlaylistTracker.this, this.WakelockPlusApi, loadErrorInfo, false)) {
                long jFlutterError = DefaultHlsPlaylistTracker.this.ToggleMessage.FlutterError(loadErrorInfo);
                if (jFlutterError != C.TIME_UNSET) {
                    loadErrorActionFlutterError = Loader.FlutterError(false, jFlutterError);
                } else {
                    loadErrorActionFlutterError = Loader.FlutterError;
                }
            } else {
                loadErrorActionFlutterError = Loader.ColorUtilsCompanion;
            }
            Loader.LoadErrorAction loadErrorAction = loadErrorActionFlutterError;
            int i3 = loadErrorAction.IsEnabledMessageCompanion;
            boolean z2 = true ^ (i3 == 0 || i3 == 1);
            DefaultHlsPlaylistTracker.this.ColorUtils.IsEnabledMessage(loadEventInfo, parsingLoadable.ColorUtilsCompanion, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, iOException, z2);
            if (z2) {
                LoadErrorHandlingPolicy loadErrorHandlingPolicy = DefaultHlsPlaylistTracker.this.ToggleMessage;
                long j3 = parsingLoadable.ColorUtils;
                loadErrorHandlingPolicy.ColorUtils();
            }
            return loadErrorAction;
        }

        public MediaPlaylistBundle(Uri uri) {
            this.WakelockPlusApi = uri;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = DefaultHlsPlaylistTracker.this.IsEnabledMessage.IsEnabledMessageCompanion();
        }

        final void FlutterError(Uri uri) {
            ParsingLoadable parsingLoadable = new ParsingLoadable(this.WakelockPlusApiCompanionExternalSyntheticLambda1, uri, 4, DefaultHlsPlaylistTracker.this.ArtificialStackFrames.IsEnabledMessage(DefaultHlsPlaylistTracker.this.Messages_gKt, this.Messages_gKt));
            DefaultHlsPlaylistTracker.this.ColorUtils.IsEnabledMessageCompanion(new LoadEventInfo(parsingLoadable.ColorUtils, parsingLoadable.IsEnabledMessageCompanion, this.FlutterError.IsEnabledMessage(parsingLoadable, this, DefaultHlsPlaylistTracker.this.ToggleMessage.ColorUtilsCompanion(parsingLoadable.ColorUtilsCompanion))), parsingLoadable.ColorUtilsCompanion, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ColorUtils(HlsMediaPlaylist hlsMediaPlaylist, LoadEventInfo loadEventInfo) {
            boolean z;
            long j;
            HlsMediaPlaylist hlsMediaPlaylist2 = this.Messages_gKt;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.ColorUtils = jElapsedRealtime;
            HlsMediaPlaylist hlsMediaPlaylistFlutterError = DefaultHlsPlaylistTracker.FlutterError(DefaultHlsPlaylistTracker.this, hlsMediaPlaylist2, hlsMediaPlaylist);
            this.Messages_gKt = hlsMediaPlaylistFlutterError;
            IOException playlistStuckException = null;
            if (hlsMediaPlaylistFlutterError != hlsMediaPlaylist2) {
                this.IsEnabledMessage = null;
                this.WakelockPlusApiCompanioncodec2 = jElapsedRealtime;
                DefaultHlsPlaylistTracker.ColorUtilsCompanion(DefaultHlsPlaylistTracker.this, this.WakelockPlusApi, hlsMediaPlaylistFlutterError);
            } else if (!hlsMediaPlaylistFlutterError.FlutterError) {
                if (hlsMediaPlaylist.Messages_gKt + ((long) hlsMediaPlaylist.ArtificialStackFrames.size()) < this.Messages_gKt.Messages_gKt) {
                    playlistStuckException = new HlsPlaylistTracker.PlaylistResetException(this.WakelockPlusApi);
                    z = true;
                } else {
                    z = false;
                    if (jElapsedRealtime - this.WakelockPlusApiCompanioncodec2 > Util.ColorUtils(this.Messages_gKt.CoroutineDebuggingKt) * DefaultHlsPlaylistTracker.this.WakelockPlusApiCompanioncodec2) {
                        playlistStuckException = new HlsPlaylistTracker.PlaylistStuckException(this.WakelockPlusApi);
                    }
                }
                if (playlistStuckException != null) {
                    this.IsEnabledMessage = playlistStuckException;
                    DefaultHlsPlaylistTracker.ColorUtilsCompanion(DefaultHlsPlaylistTracker.this, this.WakelockPlusApi, new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(4), playlistStuckException, 1), z);
                }
            }
            if (this.Messages_gKt.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage) {
                j = 0;
            } else {
                HlsMediaPlaylist hlsMediaPlaylist3 = this.Messages_gKt;
                if (hlsMediaPlaylist3 != hlsMediaPlaylist2) {
                    j = hlsMediaPlaylist3.CoroutineDebuggingKt;
                } else {
                    j = hlsMediaPlaylist3.CoroutineDebuggingKt / 2;
                }
            }
            this.WakelockPlusApiCompanion = (jElapsedRealtime + Util.ColorUtils(j)) - loadEventInfo.IsEnabledMessageCompanion;
            if (this.Messages_gKt.FlutterError) {
                return;
            }
            if (this.WakelockPlusApi.equals(DefaultHlsPlaylistTracker.this.WakelockPlusApiCompanionExternalSyntheticLambda0) || this.IsEnabledMessageCompanion) {
                ColorUtilsCompanion(IsEnabledMessage());
            }
        }

        final Uri IsEnabledMessage() {
            HlsMediaPlaylist hlsMediaPlaylist = this.Messages_gKt;
            if (hlsMediaPlaylist == null || (hlsMediaPlaylist.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils == C.TIME_UNSET && !this.Messages_gKt.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage)) {
                return this.WakelockPlusApi;
            }
            Uri.Builder builderBuildUpon = this.WakelockPlusApi.buildUpon();
            if (this.Messages_gKt.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage) {
                builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(this.Messages_gKt.Messages_gKt + ((long) this.Messages_gKt.ArtificialStackFrames.size())));
                if (this.Messages_gKt.ToggleMessage != C.TIME_UNSET) {
                    List<HlsMediaPlaylist.Part> list = this.Messages_gKt._BOUNDARY;
                    int size = list.size();
                    if (!list.isEmpty() && ((HlsMediaPlaylist.Part) Iterables.getLast(list)).IsEnabledMessageCompanion) {
                        size--;
                    }
                    builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                }
            }
            if (this.Messages_gKt.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils != C.TIME_UNSET) {
                builderBuildUpon.appendQueryParameter("_HLS_skip", this.Messages_gKt.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError ? "v2" : "YES");
            }
            return builderBuildUpon.build();
        }

        static /* synthetic */ boolean ColorUtils(MediaPlaylistBundle mediaPlaylistBundle, long j) {
            mediaPlaylistBundle.ToggleMessageCompanion = SystemClock.elapsedRealtime() + j;
            return mediaPlaylistBundle.WakelockPlusApi.equals(DefaultHlsPlaylistTracker.this.WakelockPlusApiCompanionExternalSyntheticLambda0) && !DefaultHlsPlaylistTracker.ToggleMessage(DefaultHlsPlaylistTracker.this);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final void ColorUtilsCompanion(final Uri uri) {
            this.ToggleMessageCompanion = 0L;
            if (!this.ColorUtilsCompanion && this.FlutterError.IsEnabledMessage == null && this.FlutterError.Messages_gKt == null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jElapsedRealtime < this.WakelockPlusApiCompanion) {
                    this.ColorUtilsCompanion = true;
                    DefaultHlsPlaylistTracker.this.WakelockPlusApiCodec.postDelayed(new Runnable() { // from class: androidx.media3.exoplayer.hls.playlist.DefaultHlsPlaylistTracker$MediaPlaylistBundle$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            DefaultHlsPlaylistTracker.MediaPlaylistBundle mediaPlaylistBundle = this.ColorUtils;
                            Uri uri2 = uri;
                            mediaPlaylistBundle.ColorUtilsCompanion = false;
                            mediaPlaylistBundle.FlutterError(uri2);
                        }
                    }, this.WakelockPlusApiCompanion - jElapsedRealtime);
                } else {
                    FlutterError(uri);
                }
            }
        }
    }

    class FirstPrimaryMediaPlaylistListener implements HlsPlaylistTracker.PlaylistEventListener {
        private FirstPrimaryMediaPlaylistListener() {
        }

        /* synthetic */ FirstPrimaryMediaPlaylistListener(DefaultHlsPlaylistTracker defaultHlsPlaylistTracker, byte b) {
            this();
        }

        @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker.PlaylistEventListener
        public final void WakelockPlusApi() {
            DefaultHlsPlaylistTracker.this.ToggleMessageCompanion.remove(this);
        }

        @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker.PlaylistEventListener
        public final boolean ColorUtils(Uri uri, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo, boolean z) {
            MediaPlaylistBundle mediaPlaylistBundle;
            if (DefaultHlsPlaylistTracker.this.WakelockPlusApiCompanionExternalSyntheticLambda1 == null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                List<HlsMultivariantPlaylist.Variant> list = ((HlsMultivariantPlaylist) Util.ColorUtilsCompanion(DefaultHlsPlaylistTracker.this.Messages_gKt)).Messages_gKt;
                int i = 0;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    MediaPlaylistBundle mediaPlaylistBundle2 = (MediaPlaylistBundle) DefaultHlsPlaylistTracker.this.WakelockPlusApiCompanion.get(list.get(i2).IsEnabledMessageCompanion);
                    if (mediaPlaylistBundle2 != null && jElapsedRealtime < mediaPlaylistBundle2.ToggleMessageCompanion) {
                        i++;
                    }
                }
                LoadErrorHandlingPolicy.FallbackSelection fallbackSelectionFlutterError = DefaultHlsPlaylistTracker.this.ToggleMessage.FlutterError(new LoadErrorHandlingPolicy.FallbackOptions(1, 0, DefaultHlsPlaylistTracker.this.Messages_gKt.Messages_gKt.size(), i), loadErrorInfo);
                if (fallbackSelectionFlutterError != null && fallbackSelectionFlutterError.ColorUtils == 2 && (mediaPlaylistBundle = (MediaPlaylistBundle) DefaultHlsPlaylistTracker.this.WakelockPlusApiCompanion.get(uri)) != null) {
                    MediaPlaylistBundle.ColorUtils(mediaPlaylistBundle, fallbackSelectionFlutterError.IsEnabledMessage);
                }
            }
            return false;
        }
    }

    static /* synthetic */ HlsMediaPlaylist FlutterError(DefaultHlsPlaylistTracker defaultHlsPlaylistTracker, HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        long j;
        long j2;
        long j3;
        int i;
        HlsMediaPlaylist.Segment segmentIsEnabledMessage;
        int size;
        int size2;
        int size3;
        if (hlsMediaPlaylist != null) {
            long j4 = hlsMediaPlaylist2.Messages_gKt;
            long j5 = hlsMediaPlaylist.Messages_gKt;
            if (j4 <= j5 && (j4 < j5 || ((size = hlsMediaPlaylist2.ArtificialStackFrames.size() - hlsMediaPlaylist.ArtificialStackFrames.size()) == 0 ? !((size2 = hlsMediaPlaylist2._BOUNDARY.size()) > (size3 = hlsMediaPlaylist._BOUNDARY.size()) || (size2 == size3 && hlsMediaPlaylist2.FlutterError && !hlsMediaPlaylist.FlutterError)) : size <= 0))) {
                return (!hlsMediaPlaylist2.FlutterError || hlsMediaPlaylist.FlutterError) ? hlsMediaPlaylist : new HlsMediaPlaylist(hlsMediaPlaylist.WakelockPlusApiCompanion, hlsMediaPlaylist.ICustomTabsCallback, hlsMediaPlaylist.ICustomTabsCallback_Parcel, hlsMediaPlaylist.WakelockPlusApiCodec, hlsMediaPlaylist.WakelockPlusApi, hlsMediaPlaylist._CREATION, hlsMediaPlaylist.IsEnabledMessageCompanion, hlsMediaPlaylist.IsEnabledMessage, hlsMediaPlaylist.Messages_gKt, hlsMediaPlaylist.ICustomTabsCallbackDefault, hlsMediaPlaylist.CoroutineDebuggingKt, hlsMediaPlaylist.ToggleMessage, hlsMediaPlaylist.ICustomTabsCallbackStubProxy, true, hlsMediaPlaylist.ToggleMessageCompanion, hlsMediaPlaylist.WakelockPlusApiCompanionExternalSyntheticLambda0, hlsMediaPlaylist.ArtificialStackFrames, hlsMediaPlaylist._BOUNDARY, hlsMediaPlaylist.WakelockPlusApiCompanionExternalSyntheticLambda1, hlsMediaPlaylist.WakelockPlusApiCompanioncodec2);
            }
        }
        if (hlsMediaPlaylist2.ToggleMessageCompanion) {
            j = hlsMediaPlaylist2._CREATION;
        } else {
            HlsMediaPlaylist hlsMediaPlaylist3 = defaultHlsPlaylistTracker.WakelockPlusApiCompanionExternalSyntheticLambda1;
            j = hlsMediaPlaylist3 != null ? hlsMediaPlaylist3._CREATION : 0L;
            if (hlsMediaPlaylist != null) {
                int size4 = hlsMediaPlaylist.ArtificialStackFrames.size();
                HlsMediaPlaylist.Segment segmentIsEnabledMessage2 = IsEnabledMessage(hlsMediaPlaylist, hlsMediaPlaylist2);
                if (segmentIsEnabledMessage2 != null) {
                    j2 = hlsMediaPlaylist._CREATION;
                    j3 = segmentIsEnabledMessage2.WakelockPlusApiCompanionExternalSyntheticLambda1;
                } else if (size4 == hlsMediaPlaylist2.Messages_gKt - hlsMediaPlaylist.Messages_gKt) {
                    j2 = hlsMediaPlaylist._CREATION;
                    j3 = hlsMediaPlaylist.ColorUtilsCompanion;
                }
                j = j2 + j3;
            }
        }
        long j6 = j;
        if (hlsMediaPlaylist2.IsEnabledMessageCompanion) {
            i = hlsMediaPlaylist2.IsEnabledMessage;
        } else {
            HlsMediaPlaylist hlsMediaPlaylist4 = defaultHlsPlaylistTracker.WakelockPlusApiCompanionExternalSyntheticLambda1;
            i = hlsMediaPlaylist4 != null ? hlsMediaPlaylist4.IsEnabledMessage : 0;
            if (hlsMediaPlaylist != null && (segmentIsEnabledMessage = IsEnabledMessage(hlsMediaPlaylist, hlsMediaPlaylist2)) != null) {
                i = (hlsMediaPlaylist.IsEnabledMessage + segmentIsEnabledMessage.ArtificialStackFrames) - hlsMediaPlaylist2.ArtificialStackFrames.get(0).ArtificialStackFrames;
            }
        }
        return new HlsMediaPlaylist(hlsMediaPlaylist2.WakelockPlusApiCompanion, hlsMediaPlaylist2.ICustomTabsCallback, hlsMediaPlaylist2.ICustomTabsCallback_Parcel, hlsMediaPlaylist2.WakelockPlusApiCodec, hlsMediaPlaylist2.WakelockPlusApi, j6, true, i, hlsMediaPlaylist2.Messages_gKt, hlsMediaPlaylist2.ICustomTabsCallbackDefault, hlsMediaPlaylist2.CoroutineDebuggingKt, hlsMediaPlaylist2.ToggleMessage, hlsMediaPlaylist2.ICustomTabsCallbackStubProxy, hlsMediaPlaylist2.FlutterError, hlsMediaPlaylist2.ToggleMessageCompanion, hlsMediaPlaylist2.WakelockPlusApiCompanionExternalSyntheticLambda0, hlsMediaPlaylist2.ArtificialStackFrames, hlsMediaPlaylist2._BOUNDARY, hlsMediaPlaylist2.WakelockPlusApiCompanionExternalSyntheticLambda1, hlsMediaPlaylist2.WakelockPlusApiCompanioncodec2);
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final void IsEnabledMessageCompanion() throws IOException {
        Loader loader = this.ColorUtilsCompanion;
        if (loader != null) {
            loader.FlutterError(Integer.MIN_VALUE);
        }
        Uri uri = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (uri != null) {
            IsEnabledMessage(uri);
        }
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final void IsEnabledMessage() {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
        this.Messages_gKt = null;
        this.IsEnabledMessageCompanion = C.TIME_UNSET;
        this.ColorUtilsCompanion.ColorUtils(null);
        this.ColorUtilsCompanion = null;
        Iterator<MediaPlaylistBundle> it = this.WakelockPlusApiCompanion.values().iterator();
        while (it.hasNext()) {
            it.next().FlutterError.ColorUtils(null);
        }
        this.WakelockPlusApiCodec.removeCallbacksAndMessages(null);
        this.WakelockPlusApiCodec = null;
        this.WakelockPlusApiCompanion.clear();
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final boolean FlutterError() {
        return this.WakelockPlusApi;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final HlsMultivariantPlaylist ColorUtils() {
        return this.Messages_gKt;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final long ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
