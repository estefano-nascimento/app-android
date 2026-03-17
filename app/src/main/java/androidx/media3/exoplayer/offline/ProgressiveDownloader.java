package androidx.media3.exoplayer.offline;

import androidx.media3.common.MediaItem;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.RunnableFutureTask;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.cache.CacheDataSource;
import androidx.media3.datasource.cache.CacheWriter;
import androidx.media3.exoplayer.offline.Downloader;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public final class ProgressiveDownloader implements Downloader {
    private final DataSpec ColorUtils;
    private volatile RunnableFutureTask<Void, IOException> ColorUtilsCompanion;
    private final Executor FlutterError;
    private final CacheWriter IsEnabledMessage;
    private final CacheDataSource IsEnabledMessageCompanion;
    private volatile boolean ToggleMessage;
    private Downloader.ProgressListener ToggleMessageCompanion;
    private final PriorityTaskManager WakelockPlusApi;

    public ProgressiveDownloader(MediaItem mediaItem, CacheDataSource.Factory factory, Executor executor) {
        this.FlutterError = (Executor) Assertions.FlutterError(executor);
        Assertions.FlutterError(mediaItem.IsEnabledMessage);
        DataSpec.Builder builder = new DataSpec.Builder();
        builder.ToggleMessage = mediaItem.IsEnabledMessage.ToggleMessage;
        builder.ColorUtils = mediaItem.IsEnabledMessage.IsEnabledMessageCompanion;
        builder.FlutterError = 4;
        DataSpec dataSpecColorUtils = builder.ColorUtils();
        this.ColorUtils = dataSpecColorUtils;
        CacheDataSource cacheDataSourceColorUtilsCompanion = factory.ColorUtilsCompanion();
        this.IsEnabledMessageCompanion = cacheDataSourceColorUtilsCompanion;
        this.IsEnabledMessage = new CacheWriter(cacheDataSourceColorUtilsCompanion, dataSpecColorUtils, null, new CacheWriter.ProgressListener() { // from class: androidx.media3.exoplayer.offline.ProgressiveDownloader$$ExternalSyntheticLambda0
            @Override // androidx.media3.datasource.cache.CacheWriter.ProgressListener
            public final void FlutterError(long j, long j2, long j3) {
                ProgressiveDownloader.IsEnabledMessage(this.FlutterError, j, j2);
            }
        });
        this.WakelockPlusApi = factory.IsEnabledMessage;
    }

    @Override // androidx.media3.exoplayer.offline.Downloader
    public final void ColorUtilsCompanion(Downloader.ProgressListener progressListener) throws InterruptedException, IOException {
        this.ToggleMessageCompanion = progressListener;
        PriorityTaskManager priorityTaskManager = this.WakelockPlusApi;
        if (priorityTaskManager != null) {
            priorityTaskManager.FlutterError(-4000);
        }
        boolean z = false;
        while (!z) {
            try {
                if (this.ToggleMessage) {
                    break;
                }
                this.ColorUtilsCompanion = new RunnableFutureTask<Void, IOException>() { // from class: androidx.media3.exoplayer.offline.ProgressiveDownloader.1
                    @Override // androidx.media3.common.util.RunnableFutureTask
                    public final /* synthetic */ Void IsEnabledMessageCompanion() throws Exception {
                        ProgressiveDownloader.this.IsEnabledMessage.IsEnabledMessageCompanion();
                        return null;
                    }

                    @Override // androidx.media3.common.util.RunnableFutureTask
                    public final void IsEnabledMessage() {
                        ProgressiveDownloader.this.IsEnabledMessage.ColorUtils = true;
                    }
                };
                PriorityTaskManager priorityTaskManager2 = this.WakelockPlusApi;
                if (priorityTaskManager2 != null) {
                    priorityTaskManager2.IsEnabledMessage();
                }
                this.FlutterError.execute(this.ColorUtilsCompanion);
                try {
                    this.ColorUtilsCompanion.get();
                    z = true;
                } catch (ExecutionException e) {
                    Throwable th = (Throwable) Assertions.FlutterError(e.getCause());
                    if (th instanceof PriorityTaskManager.PriorityTooLowException) {
                        continue;
                    } else {
                        if (th instanceof IOException) {
                            throw ((IOException) th);
                        }
                        Util.FlutterError(th);
                    }
                }
            } finally {
                ((RunnableFutureTask) Assertions.FlutterError(this.ColorUtilsCompanion)).FlutterError.FlutterError();
                PriorityTaskManager priorityTaskManager3 = this.WakelockPlusApi;
                if (priorityTaskManager3 != null) {
                    priorityTaskManager3.IsEnabledMessageCompanion(-4000);
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.offline.Downloader
    public final void IsEnabledMessage() {
        this.ToggleMessage = true;
        RunnableFutureTask<Void, IOException> runnableFutureTask = this.ColorUtilsCompanion;
        if (runnableFutureTask != null) {
            runnableFutureTask.cancel(true);
        }
    }

    public static /* synthetic */ void IsEnabledMessage(ProgressiveDownloader progressiveDownloader, long j, long j2) {
        Downloader.ProgressListener progressListener = progressiveDownloader.ToggleMessageCompanion;
        if (progressListener != null) {
            progressListener.IsEnabledMessageCompanion(j, j2, (j == -1 || j == 0) ? -1.0f : (j2 * 100.0f) / j);
        }
    }

    @Override // androidx.media3.exoplayer.offline.Downloader
    public final void ColorUtilsCompanion() {
        this.IsEnabledMessageCompanion.ColorUtils.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion.ColorUtilsCompanion.ColorUtilsCompanion(this.ColorUtils));
    }
}
