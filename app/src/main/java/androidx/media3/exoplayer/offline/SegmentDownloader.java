package androidx.media3.exoplayer.offline;

import android.net.Uri;
import androidx.media3.common.MediaItem;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.RunnableFutureTask;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.CacheDataSource;
import androidx.media3.datasource.cache.CacheKeyFactory;
import androidx.media3.datasource.cache.CacheWriter;
import androidx.media3.datasource.cache.ContentMetadata;
import androidx.media3.exoplayer.offline.Downloader;
import androidx.media3.exoplayer.offline.FilterableManifest;
import androidx.media3.exoplayer.upstream.ParsingLoadable;
import com.appsamurai.storyly.exoplayer2.core.audio.SilenceSkippingAudioProcessor;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public abstract class SegmentDownloader<M extends FilterableManifest<M>> implements Downloader {
    private final CacheKeyFactory ColorUtils;
    private final CacheDataSource.Factory ColorUtilsCompanion;
    private final ArrayList<RunnableFutureTask<?, ?>> FlutterError;
    private final Cache IsEnabledMessage;
    private final Executor IsEnabledMessageCompanion;
    private final DataSpec Messages_gKt;
    private final PriorityTaskManager ToggleMessage;
    private final long ToggleMessageCompanion;
    private final ParsingLoadable.Parser<M> WakelockPlusApi;
    private volatile boolean WakelockPlusApiCompanion;
    private final ArrayList<StreamKey> WakelockPlusApiCompanionExternalSyntheticLambda1;

    protected abstract List<Segment> ColorUtilsCompanion(DataSource dataSource, M m, boolean z) throws InterruptedException, IOException;

    public static class Segment implements Comparable<Segment> {
        public final long ColorUtilsCompanion;
        public final DataSpec IsEnabledMessageCompanion;

        @Override // java.lang.Comparable
        public /* synthetic */ int compareTo(Segment segment) {
            return Util.ColorUtils(this.ColorUtilsCompanion, segment.ColorUtilsCompanion);
        }

        public Segment(long j, DataSpec dataSpec) {
            this.ColorUtilsCompanion = j;
            this.IsEnabledMessageCompanion = dataSpec;
        }
    }

    public SegmentDownloader(MediaItem mediaItem, ParsingLoadable.Parser<M> parser, CacheDataSource.Factory factory, Executor executor, long j) {
        Assertions.FlutterError(mediaItem.IsEnabledMessage);
        Uri uri = mediaItem.IsEnabledMessage.ToggleMessage;
        DataSpec.Builder builder = new DataSpec.Builder();
        builder.ToggleMessage = uri;
        builder.FlutterError = 1;
        this.Messages_gKt = builder.ColorUtils();
        this.WakelockPlusApi = parser;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new ArrayList<>(mediaItem.IsEnabledMessage.ToggleMessageCompanion);
        this.ColorUtilsCompanion = factory;
        this.IsEnabledMessageCompanion = executor;
        this.IsEnabledMessage = (Cache) Assertions.FlutterError(factory.ColorUtils);
        this.ColorUtils = factory.IsEnabledMessageCompanion;
        this.ToggleMessage = factory.IsEnabledMessage;
        this.FlutterError = new ArrayList<>();
        this.ToggleMessageCompanion = Util.ColorUtilsCompanion(SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US);
    }

    @Override // androidx.media3.exoplayer.offline.Downloader
    public final void ColorUtilsCompanion(Downloader.ProgressListener progressListener) throws InterruptedException, IOException {
        CacheDataSource cacheDataSourceColorUtilsCompanion;
        byte[] bArr;
        CacheKeyFactory cacheKeyFactory;
        long j;
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayDeque arrayDeque2 = new ArrayDeque();
        PriorityTaskManager priorityTaskManager = this.ToggleMessage;
        if (priorityTaskManager != null) {
            priorityTaskManager.FlutterError(-4000);
        }
        try {
            CacheDataSource cacheDataSourceColorUtilsCompanion2 = this.ColorUtilsCompanion.ColorUtilsCompanion();
            FilterableManifest filterableManifest = (FilterableManifest) IsEnabledMessage(new AnonymousClass1(cacheDataSourceColorUtilsCompanion2, this.Messages_gKt), false);
            if (!this.WakelockPlusApiCompanionExternalSyntheticLambda1.isEmpty()) {
                filterableManifest = (FilterableManifest) filterableManifest.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            }
            List<Segment> listColorUtilsCompanion = ColorUtilsCompanion(cacheDataSourceColorUtilsCompanion2, filterableManifest, false);
            Collections.sort(listColorUtilsCompanion);
            CacheKeyFactory cacheKeyFactory2 = this.ColorUtils;
            long j2 = this.ToggleMessageCompanion;
            HashMap map = new HashMap();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i >= listColorUtilsCompanion.size()) {
                    break;
                }
                Segment segment = listColorUtilsCompanion.get(i);
                String strColorUtilsCompanion = cacheKeyFactory2.ColorUtilsCompanion(segment.IsEnabledMessageCompanion);
                Integer num = (Integer) map.get(strColorUtilsCompanion);
                Segment segment2 = num == null ? null : listColorUtilsCompanion.get(num.intValue());
                if (segment2 != null) {
                    cacheKeyFactory = cacheKeyFactory2;
                    if (segment.ColorUtilsCompanion <= segment2.ColorUtilsCompanion + j2) {
                        DataSpec dataSpec = segment2.IsEnabledMessageCompanion;
                        DataSpec dataSpec2 = segment.IsEnabledMessageCompanion;
                        if (dataSpec.WakelockPlusApi.equals(dataSpec2.WakelockPlusApi) && dataSpec.ToggleMessageCompanion != -1) {
                            j = j2;
                            if (dataSpec.ToggleMessage + dataSpec.ToggleMessageCompanion == dataSpec2.ToggleMessage && Util.IsEnabledMessageCompanion(dataSpec.Messages_gKt, dataSpec2.Messages_gKt) && dataSpec.IsEnabledMessage == dataSpec2.IsEnabledMessage && dataSpec.IsEnabledMessageCompanion == dataSpec2.IsEnabledMessageCompanion && dataSpec.WakelockPlusApiCompanion.equals(dataSpec2.WakelockPlusApiCompanion)) {
                                listColorUtilsCompanion.set(((Integer) Assertions.FlutterError(num)).intValue(), new Segment(segment2.ColorUtilsCompanion, segment2.IsEnabledMessageCompanion.IsEnabledMessage(0L, segment.IsEnabledMessageCompanion.ToggleMessageCompanion != -1 ? segment2.IsEnabledMessageCompanion.ToggleMessageCompanion + segment.IsEnabledMessageCompanion.ToggleMessageCompanion : -1L)));
                            }
                        }
                        map.put(strColorUtilsCompanion, Integer.valueOf(i2));
                        listColorUtilsCompanion.set(i2, segment);
                        i2++;
                    }
                    i++;
                    cacheKeyFactory2 = cacheKeyFactory;
                    j2 = j;
                } else {
                    cacheKeyFactory = cacheKeyFactory2;
                }
                j = j2;
                map.put(strColorUtilsCompanion, Integer.valueOf(i2));
                listColorUtilsCompanion.set(i2, segment);
                i2++;
                i++;
                cacheKeyFactory2 = cacheKeyFactory;
                j2 = j;
            }
            Util.IsEnabledMessageCompanion(listColorUtilsCompanion, i2, listColorUtilsCompanion.size());
            int size = listColorUtilsCompanion.size();
            long j3 = 0;
            long j4 = 0;
            int i3 = 0;
            for (int size2 = listColorUtilsCompanion.size() - 1; size2 >= 0; size2--) {
                DataSpec dataSpec3 = listColorUtilsCompanion.get(size2).IsEnabledMessageCompanion;
                String strColorUtilsCompanion2 = this.ColorUtils.ColorUtilsCompanion(dataSpec3);
                long j5 = dataSpec3.ToggleMessageCompanion;
                if (j5 == -1) {
                    long jIsEnabledMessageCompanion = ContentMetadata.CC.IsEnabledMessageCompanion(this.IsEnabledMessage.IsEnabledMessage(strColorUtilsCompanion2));
                    if (jIsEnabledMessageCompanion != -1) {
                        j5 = jIsEnabledMessageCompanion - dataSpec3.ToggleMessage;
                    }
                }
                long j6 = j5;
                long jColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(strColorUtilsCompanion2, dataSpec3.ToggleMessage, j6);
                j4 += jColorUtilsCompanion;
                if (j6 != -1) {
                    if (j6 == jColorUtilsCompanion) {
                        i3++;
                        listColorUtilsCompanion.remove(size2);
                    }
                    if (j3 != -1) {
                        j3 += j6;
                    }
                } else {
                    j3 = -1;
                }
            }
            ProgressNotifier progressNotifier = new ProgressNotifier(progressListener, j3, size, j4, i3);
            arrayDeque.addAll(listColorUtilsCompanion);
            while (!this.WakelockPlusApiCompanion && !arrayDeque.isEmpty()) {
                PriorityTaskManager priorityTaskManager2 = this.ToggleMessage;
                if (priorityTaskManager2 != null) {
                    priorityTaskManager2.IsEnabledMessage();
                }
                if (arrayDeque2.isEmpty()) {
                    cacheDataSourceColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion();
                    bArr = new byte[131072];
                } else {
                    SegmentDownloadRunnable segmentDownloadRunnable = (SegmentDownloadRunnable) arrayDeque2.removeFirst();
                    cacheDataSourceColorUtilsCompanion = segmentDownloadRunnable.IsEnabledMessage;
                    bArr = segmentDownloadRunnable.ColorUtilsCompanion;
                }
                SegmentDownloadRunnable segmentDownloadRunnable2 = new SegmentDownloadRunnable((Segment) arrayDeque.removeFirst(), cacheDataSourceColorUtilsCompanion, progressNotifier, bArr);
                ColorUtilsCompanion(segmentDownloadRunnable2);
                this.IsEnabledMessageCompanion.execute(segmentDownloadRunnable2);
                for (int size3 = this.FlutterError.size() - 1; size3 >= 0; size3--) {
                    SegmentDownloadRunnable segmentDownloadRunnable3 = (SegmentDownloadRunnable) this.FlutterError.get(size3);
                    if (arrayDeque.isEmpty() || segmentDownloadRunnable3.isDone()) {
                        try {
                            segmentDownloadRunnable3.get();
                            synchronized (this.FlutterError) {
                                this.FlutterError.remove(size3);
                            }
                            arrayDeque2.addLast(segmentDownloadRunnable3);
                        } catch (ExecutionException e) {
                            Throwable th = (Throwable) Assertions.FlutterError(e.getCause());
                            if (th instanceof PriorityTaskManager.PriorityTooLowException) {
                                arrayDeque.addFirst(segmentDownloadRunnable3.ColorUtils);
                                synchronized (this.FlutterError) {
                                    this.FlutterError.remove(size3);
                                    arrayDeque2.addLast(segmentDownloadRunnable3);
                                }
                            } else {
                                if (th instanceof IOException) {
                                    throw ((IOException) th);
                                }
                                Util.FlutterError(th);
                            }
                        }
                    }
                }
                segmentDownloadRunnable2.IsEnabledMessageCompanion.FlutterError();
            }
            for (int i4 = 0; i4 < this.FlutterError.size(); i4++) {
                this.FlutterError.get(i4).cancel(true);
            }
            for (int size4 = this.FlutterError.size() - 1; size4 >= 0; size4--) {
                this.FlutterError.get(size4).FlutterError.FlutterError();
                synchronized (this.FlutterError) {
                    this.FlutterError.remove(size4);
                }
            }
            PriorityTaskManager priorityTaskManager3 = this.ToggleMessage;
            if (priorityTaskManager3 != null) {
                priorityTaskManager3.IsEnabledMessageCompanion(-4000);
            }
        } catch (Throwable th2) {
            for (int i5 = 0; i5 < this.FlutterError.size(); i5++) {
                this.FlutterError.get(i5).cancel(true);
            }
            for (int size5 = this.FlutterError.size() - 1; size5 >= 0; size5--) {
                this.FlutterError.get(size5).FlutterError.FlutterError();
                synchronized (this.FlutterError) {
                    this.FlutterError.remove(size5);
                }
            }
            PriorityTaskManager priorityTaskManager4 = this.ToggleMessage;
            if (priorityTaskManager4 != null) {
                priorityTaskManager4.IsEnabledMessageCompanion(-4000);
            }
            throw th2;
        }
    }

    @Override // androidx.media3.exoplayer.offline.Downloader
    public final void IsEnabledMessage() {
        synchronized (this.FlutterError) {
            this.WakelockPlusApiCompanion = true;
            for (int i = 0; i < this.FlutterError.size(); i++) {
                this.FlutterError.get(i).cancel(true);
            }
        }
    }

    @Override // androidx.media3.exoplayer.offline.Downloader
    public final void ColorUtilsCompanion() {
        CacheDataSource.Factory factory = this.ColorUtilsCompanion;
        CacheDataSource cacheDataSourceFlutterError = factory.FlutterError(null, factory.ColorUtilsCompanion | 1, -4000);
        try {
            try {
                List<Segment> listColorUtilsCompanion = ColorUtilsCompanion(cacheDataSourceFlutterError, (FilterableManifest) IsEnabledMessage(new AnonymousClass1(cacheDataSourceFlutterError, this.Messages_gKt), true), true);
                for (int i = 0; i < listColorUtilsCompanion.size(); i++) {
                    this.IsEnabledMessage.IsEnabledMessageCompanion(this.ColorUtils.ColorUtilsCompanion(listColorUtilsCompanion.get(i).IsEnabledMessageCompanion));
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (Exception unused2) {
            }
        } finally {
            this.IsEnabledMessage.IsEnabledMessageCompanion(this.ColorUtils.ColorUtilsCompanion(this.Messages_gKt));
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.offline.SegmentDownloader$1, reason: invalid class name */
    class AnonymousClass1 extends RunnableFutureTask<M, IOException> {
        final /* synthetic */ DataSpec ColorUtils;
        final /* synthetic */ DataSource ColorUtilsCompanion;

        AnonymousClass1(DataSource dataSource, DataSpec dataSpec) {
            this.ColorUtilsCompanion = dataSource;
            this.ColorUtils = dataSpec;
        }

        @Override // androidx.media3.common.util.RunnableFutureTask
        public final /* synthetic */ Object IsEnabledMessageCompanion() throws Exception {
            return (FilterableManifest) ParsingLoadable.ColorUtilsCompanion(this.ColorUtilsCompanion, SegmentDownloader.this.WakelockPlusApi, this.ColorUtils);
        }
    }

    protected final M FlutterError(DataSource dataSource, DataSpec dataSpec, boolean z) throws InterruptedException, IOException {
        return (M) IsEnabledMessage(new AnonymousClass1(dataSource, dataSpec), z);
    }

    protected final <T> T IsEnabledMessage(RunnableFutureTask<T, ?> runnableFutureTask, boolean z) throws Throwable {
        if (z) {
            runnableFutureTask.run();
            try {
                return runnableFutureTask.get();
            } catch (ExecutionException e) {
                Throwable th = (Throwable) Assertions.FlutterError(e.getCause());
                if (th instanceof IOException) {
                    throw ((IOException) th);
                }
                Util.FlutterError(e);
            }
        }
        while (!this.WakelockPlusApiCompanion) {
            PriorityTaskManager priorityTaskManager = this.ToggleMessage;
            if (priorityTaskManager != null) {
                priorityTaskManager.IsEnabledMessage();
            }
            ColorUtilsCompanion(runnableFutureTask);
            this.IsEnabledMessageCompanion.execute(runnableFutureTask);
            try {
                try {
                    T t = runnableFutureTask.get();
                    runnableFutureTask.FlutterError.FlutterError();
                    synchronized (this.FlutterError) {
                        this.FlutterError.remove(runnableFutureTask);
                    }
                    return t;
                } catch (Throwable th2) {
                    runnableFutureTask.FlutterError.FlutterError();
                    synchronized (this.FlutterError) {
                        this.FlutterError.remove(runnableFutureTask);
                        throw th2;
                    }
                }
            } catch (ExecutionException e2) {
                Throwable th3 = (Throwable) Assertions.FlutterError(e2.getCause());
                if (!(th3 instanceof PriorityTaskManager.PriorityTooLowException)) {
                    if (th3 instanceof IOException) {
                        throw ((IOException) th3);
                    }
                    Util.FlutterError(e2);
                }
                runnableFutureTask.FlutterError.FlutterError();
                synchronized (this.FlutterError) {
                    this.FlutterError.remove(runnableFutureTask);
                }
            }
        }
        throw new InterruptedException();
    }

    public static DataSpec IsEnabledMessage(Uri uri) {
        DataSpec.Builder builder = new DataSpec.Builder();
        builder.ToggleMessage = uri;
        builder.FlutterError = 1;
        return builder.ColorUtils();
    }

    private <T> void ColorUtilsCompanion(RunnableFutureTask<T, ?> runnableFutureTask) throws InterruptedException {
        synchronized (this.FlutterError) {
            if (this.WakelockPlusApiCompanion) {
                throw new InterruptedException();
            }
            this.FlutterError.add(runnableFutureTask);
        }
    }

    static final class SegmentDownloadRunnable extends RunnableFutureTask<Void, IOException> {
        public final Segment ColorUtils;
        public final byte[] ColorUtilsCompanion;
        public final CacheDataSource IsEnabledMessage;
        private final ProgressNotifier ToggleMessage;
        private final CacheWriter ToggleMessageCompanion;

        @Override // androidx.media3.common.util.RunnableFutureTask
        public final /* synthetic */ Void IsEnabledMessageCompanion() throws Exception {
            this.ToggleMessageCompanion.IsEnabledMessageCompanion();
            ProgressNotifier progressNotifier = this.ToggleMessage;
            if (progressNotifier == null) {
                return null;
            }
            progressNotifier.ColorUtils++;
            progressNotifier.IsEnabledMessageCompanion.IsEnabledMessageCompanion(progressNotifier.ColorUtilsCompanion, progressNotifier.IsEnabledMessage, progressNotifier.IsEnabledMessage());
            return null;
        }

        public SegmentDownloadRunnable(Segment segment, CacheDataSource cacheDataSource, ProgressNotifier progressNotifier, byte[] bArr) {
            this.ColorUtils = segment;
            this.IsEnabledMessage = cacheDataSource;
            this.ToggleMessage = progressNotifier;
            this.ColorUtilsCompanion = bArr;
            this.ToggleMessageCompanion = new CacheWriter(cacheDataSource, segment.IsEnabledMessageCompanion, bArr, progressNotifier);
        }

        @Override // androidx.media3.common.util.RunnableFutureTask
        public final void IsEnabledMessage() {
            this.ToggleMessageCompanion.ColorUtils = true;
        }
    }

    static final class ProgressNotifier implements CacheWriter.ProgressListener {
        int ColorUtils;
        final long ColorUtilsCompanion;
        private final int FlutterError;
        long IsEnabledMessage;
        final Downloader.ProgressListener IsEnabledMessageCompanion;

        public ProgressNotifier(Downloader.ProgressListener progressListener, long j, int i, long j2, int i2) {
            this.IsEnabledMessageCompanion = progressListener;
            this.ColorUtilsCompanion = j;
            this.FlutterError = i;
            this.IsEnabledMessage = j2;
            this.ColorUtils = i2;
        }

        @Override // androidx.media3.datasource.cache.CacheWriter.ProgressListener
        public final void FlutterError(long j, long j2, long j3) {
            long j4 = this.IsEnabledMessage + j3;
            this.IsEnabledMessage = j4;
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this.ColorUtilsCompanion, j4, IsEnabledMessage());
        }

        final float IsEnabledMessage() {
            long j = this.ColorUtilsCompanion;
            if (j != -1 && j != 0) {
                return (this.IsEnabledMessage * 100.0f) / j;
            }
            int i = this.FlutterError;
            if (i != 0) {
                return (this.ColorUtils * 100.0f) / i;
            }
            return -1.0f;
        }
    }
}
