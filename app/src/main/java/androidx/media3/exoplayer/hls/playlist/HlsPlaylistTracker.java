package androidx.media3.exoplayer.hls.playlist;

import android.net.Uri;
import androidx.media3.exoplayer.hls.HlsDataSourceFactory;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface HlsPlaylistTracker {

    public interface Factory {
        HlsPlaylistTracker FlutterError(HlsDataSourceFactory hlsDataSourceFactory, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistParserFactory hlsPlaylistParserFactory);
    }

    public interface PlaylistEventListener {
        boolean ColorUtils(Uri uri, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo, boolean z);

        void WakelockPlusApi();
    }

    public interface PrimaryPlaylistListener {
        void IsEnabledMessageCompanion(HlsMediaPlaylist hlsMediaPlaylist);
    }

    HlsMultivariantPlaylist ColorUtils();

    void ColorUtils(Uri uri);

    long ColorUtilsCompanion();

    HlsMediaPlaylist ColorUtilsCompanion(Uri uri, boolean z);

    void ColorUtilsCompanion(Uri uri);

    void ColorUtilsCompanion(PlaylistEventListener playlistEventListener);

    void FlutterError(PlaylistEventListener playlistEventListener);

    boolean FlutterError();

    boolean FlutterError(Uri uri, long j);

    void IsEnabledMessage();

    void IsEnabledMessage(Uri uri) throws IOException;

    void IsEnabledMessage(Uri uri, MediaSourceEventListener.EventDispatcher eventDispatcher, PrimaryPlaylistListener primaryPlaylistListener);

    void IsEnabledMessageCompanion() throws IOException;

    boolean IsEnabledMessageCompanion(Uri uri);

    public static final class PlaylistStuckException extends IOException {
        public final Uri IsEnabledMessageCompanion;

        public PlaylistStuckException(Uri uri) {
            this.IsEnabledMessageCompanion = uri;
        }
    }

    public static final class PlaylistResetException extends IOException {
        public final Uri ColorUtils;

        public PlaylistResetException(Uri uri) {
            this.ColorUtils = uri;
        }
    }
}
