package androidx.media3.exoplayer.offline;

import android.util.SparseArray;
import androidx.media3.common.MediaItem;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.cache.CacheDataSource;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultDownloaderFactory implements DownloaderFactory {
    private static final SparseArray<Constructor<? extends Downloader>> IsEnabledMessage = IsEnabledMessageCompanion();
    private final CacheDataSource.Factory FlutterError;
    private final Executor IsEnabledMessageCompanion;

    @Override // androidx.media3.exoplayer.offline.DownloaderFactory
    public final Downloader IsEnabledMessage(DownloadRequest downloadRequest) {
        int iIsEnabledMessageCompanion = Util.IsEnabledMessageCompanion(downloadRequest.uri, downloadRequest.mimeType);
        if (iIsEnabledMessageCompanion == 0 || iIsEnabledMessageCompanion == 1 || iIsEnabledMessageCompanion == 2) {
            return IsEnabledMessageCompanion(downloadRequest, iIsEnabledMessageCompanion);
        }
        if (iIsEnabledMessageCompanion == 4) {
            MediaItem.Builder builder = new MediaItem.Builder();
            builder.ToggleMessageCompanion = downloadRequest.uri;
            builder.FlutterError = downloadRequest.customCacheKey;
            return new ProgressiveDownloader(builder.ColorUtils(), this.FlutterError, this.IsEnabledMessageCompanion);
        }
        StringBuilder sb = new StringBuilder("Unsupported type: ");
        sb.append(iIsEnabledMessageCompanion);
        throw new IllegalArgumentException(sb.toString());
    }

    private Downloader IsEnabledMessageCompanion(DownloadRequest downloadRequest, int i) {
        List<StreamKey> listEmptyList;
        Constructor<? extends Downloader> constructor = IsEnabledMessage.get(i);
        if (constructor == null) {
            StringBuilder sb = new StringBuilder("Module missing for content type ");
            sb.append(i);
            throw new IllegalStateException(sb.toString());
        }
        MediaItem.Builder builder = new MediaItem.Builder();
        builder.ToggleMessageCompanion = downloadRequest.uri;
        List<StreamKey> list = downloadRequest.streamKeys;
        if (list != null && !list.isEmpty()) {
            listEmptyList = Collections.unmodifiableList(new ArrayList(list));
        } else {
            listEmptyList = Collections.emptyList();
        }
        builder.ColorUtilsCompanion = listEmptyList;
        builder.FlutterError = downloadRequest.customCacheKey;
        try {
            return constructor.newInstance(builder.ColorUtils(), this.FlutterError, this.IsEnabledMessageCompanion);
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder("Failed to instantiate downloader for content type ");
            sb2.append(i);
            throw new IllegalStateException(sb2.toString(), e);
        }
    }

    private static SparseArray<Constructor<? extends Downloader>> IsEnabledMessageCompanion() {
        SparseArray<Constructor<? extends Downloader>> sparseArray = new SparseArray<>();
        try {
            sparseArray.put(0, FlutterError(Class.forName("androidx.media3.exoplayer.dash.offline.DashDownloader")));
        } catch (ClassNotFoundException unused) {
        }
        try {
            sparseArray.put(2, FlutterError(Class.forName("androidx.media3.exoplayer.hls.offline.HlsDownloader")));
        } catch (ClassNotFoundException unused2) {
        }
        try {
            sparseArray.put(1, FlutterError(Class.forName("androidx.media3.exoplayer.smoothstreaming.offline.SsDownloader")));
        } catch (ClassNotFoundException unused3) {
        }
        return sparseArray;
    }

    private static Constructor<? extends Downloader> FlutterError(Class<?> cls) {
        try {
            return cls.asSubclass(Downloader.class).getConstructor(MediaItem.class, CacheDataSource.Factory.class, Executor.class);
        } catch (NoSuchMethodException e) {
            throw new IllegalStateException("Downloader constructor missing", e);
        }
    }
}
