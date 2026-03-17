package io.flutter.plugins.videoplayer;

import android.content.Context;
import android.net.Uri;
import androidx.media3.common.MediaItem;
import androidx.media3.datasource.DefaultDataSource;
import androidx.media3.datasource.DefaultHttpDataSource;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.exoplayer.source.MediaSource;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import io.flutter.plugins.videoplayer.VideoAsset;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
final class HttpVideoAsset extends VideoAsset {
    private static final String DEFAULT_USER_AGENT = "ExoPlayer";
    private static final String HEADER_USER_AGENT = "User-Agent";
    private final Map<String, String> httpHeaders;
    private final VideoAsset.StreamingFormat streamingFormat;

    HttpVideoAsset(String str, VideoAsset.StreamingFormat streamingFormat, Map<String, String> map) {
        super(str);
        this.streamingFormat = streamingFormat;
        this.httpHeaders = map;
    }

    @Override // io.flutter.plugins.videoplayer.VideoAsset
    final MediaItem getMediaItem() {
        MediaItem.Builder builder = new MediaItem.Builder();
        String str = this.assetUrl;
        String str2 = null;
        builder.ToggleMessageCompanion = str == null ? null : Uri.parse(str);
        int i = AnonymousClass1.$SwitchMap$io$flutter$plugins$videoplayer$VideoAsset$StreamingFormat[this.streamingFormat.ordinal()];
        if (i == 1) {
            str2 = MimeTypes.APPLICATION_SS;
        } else if (i == 2) {
            str2 = MimeTypes.APPLICATION_MPD;
        } else if (i == 3) {
            str2 = MimeTypes.APPLICATION_M3U8;
        }
        if (str2 != null) {
            builder.ColorUtils = str2;
        }
        return builder.ColorUtils();
    }

    /* JADX INFO: renamed from: io.flutter.plugins.videoplayer.HttpVideoAsset$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$videoplayer$VideoAsset$StreamingFormat;

        static {
            int[] iArr = new int[VideoAsset.StreamingFormat.values().length];
            $SwitchMap$io$flutter$plugins$videoplayer$VideoAsset$StreamingFormat = iArr;
            try {
                iArr[VideoAsset.StreamingFormat.SMOOTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$flutter$plugins$videoplayer$VideoAsset$StreamingFormat[VideoAsset.StreamingFormat.DYNAMIC_ADAPTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$flutter$plugins$videoplayer$VideoAsset$StreamingFormat[VideoAsset.StreamingFormat.HTTP_LIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // io.flutter.plugins.videoplayer.VideoAsset
    final MediaSource.Factory getMediaSourceFactory(Context context) {
        return getMediaSourceFactory(context, new DefaultHttpDataSource.Factory());
    }

    final MediaSource.Factory getMediaSourceFactory(Context context, DefaultHttpDataSource.Factory factory) {
        unstableUpdateDataSourceFactory(factory, this.httpHeaders, (this.httpHeaders.isEmpty() || !this.httpHeaders.containsKey("User-Agent")) ? "ExoPlayer" : this.httpHeaders.get("User-Agent"));
        DefaultDataSource.Factory factory2 = new DefaultDataSource.Factory(context, factory);
        DefaultMediaSourceFactory defaultMediaSourceFactory = new DefaultMediaSourceFactory(context);
        defaultMediaSourceFactory.IsEnabledMessage = factory2;
        DefaultMediaSourceFactory.DelegateFactoryLoader delegateFactoryLoader = defaultMediaSourceFactory.ColorUtils;
        if (factory2 != delegateFactoryLoader.ColorUtilsCompanion) {
            delegateFactoryLoader.ColorUtilsCompanion = factory2;
            delegateFactoryLoader.Messages_gKt.clear();
            delegateFactoryLoader.ToggleMessageCompanion.clear();
        }
        return defaultMediaSourceFactory;
    }

    private static void unstableUpdateDataSourceFactory(DefaultHttpDataSource.Factory factory, Map<String, String> map, String str) {
        factory.ColorUtils = str;
        factory.FlutterError = true;
        if (map.isEmpty()) {
            return;
        }
        factory.ColorUtilsCompanion(map);
    }
}
