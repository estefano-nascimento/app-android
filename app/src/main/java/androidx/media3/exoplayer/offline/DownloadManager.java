package androidx.media3.exoplayer.offline;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.offline.Downloader;
import androidx.media3.exoplayer.scheduler.Requirements;
import androidx.media3.exoplayer.scheduler.RequirementsWatcher;
import com.appsamurai.storyly.exoplayer2.core.DefaultLoadControl;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes6.dex */
public final class DownloadManager {
    public static final Requirements ColorUtils = new Requirements(1);
    boolean ColorUtilsCompanion;
    RequirementsWatcher FlutterError;
    int IsEnabledMessage;
    List<Download> IsEnabledMessageCompanion;
    private final InternalHandler Messages_gKt;
    boolean ToggleMessage;
    private boolean ToggleMessageCompanion;
    private int WakelockPlusApi;
    private final CopyOnWriteArraySet<Listener> WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;

    public interface Listener {
        void ColorUtils();

        void ColorUtilsCompanion();

        void FlutterError();

        void IsEnabledMessage(Download download);

        void IsEnabledMessage(DownloadManager downloadManager);

        void IsEnabledMessageCompanion(DownloadManager downloadManager, boolean z);
    }

    private boolean IsEnabledMessageCompanion() {
        boolean z;
        if (this.ColorUtilsCompanion || this.IsEnabledMessage == 0) {
            z = false;
        } else {
            for (int i = 0; i < this.IsEnabledMessageCompanion.size(); i++) {
                if (this.IsEnabledMessageCompanion.get(i).ToggleMessageCompanion == 0) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        boolean z2 = this.ToggleMessage != z;
        this.ToggleMessage = z;
        return z2;
    }

    private void ColorUtils() {
        Iterator<Listener> it = this.WakelockPlusApiCompanion.iterator();
        while (it.hasNext()) {
            it.next().IsEnabledMessageCompanion(this, this.ToggleMessage);
        }
    }

    static Download IsEnabledMessage(Download download, DownloadRequest downloadRequest, int i, long j) {
        int i2;
        int i3;
        int i4 = download.ToggleMessageCompanion;
        long j2 = (i4 == 5 || (i3 = download.ToggleMessageCompanion) == 3 || i3 == 4) ? j : download.IsEnabledMessage;
        if (i4 == 5 || i4 == 7) {
            i2 = 7;
        } else {
            i2 = i != 0 ? 1 : 0;
        }
        return new Download(download.FlutterError.FlutterError(downloadRequest), i2, j2, j, i);
    }

    static final class InternalHandler extends Handler {
        private int ArtificialStackFrames;
        private final HashMap<String, Task> ColorUtils;
        public boolean ColorUtilsCompanion;
        private int FlutterError;
        private final WritableDownloadIndex IsEnabledMessage;
        private final DownloaderFactory IsEnabledMessageCompanion;
        private int Messages_gKt;
        private boolean ToggleMessage;
        private final Handler ToggleMessageCompanion;
        private final ArrayList<Download> WakelockPlusApi;
        private boolean WakelockPlusApiCompanion;
        private int WakelockPlusApiCompanionExternalSyntheticLambda0;
        private final HandlerThread WakelockPlusApiCompanioncodec2;

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            DownloadCursor downloadCursorIsEnabledMessageCompanion = null;
            switch (message.what) {
                case 1:
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0 = message.arg1;
                    try {
                        try {
                            this.IsEnabledMessage.IsEnabledMessage();
                            downloadCursorIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(0, 1, 2, 5, 7);
                            while (downloadCursorIsEnabledMessageCompanion.ColorUtilsCompanion()) {
                                this.WakelockPlusApi.add(downloadCursorIsEnabledMessageCompanion.FlutterError());
                                break;
                            }
                        } catch (IOException e) {
                            Log.ColorUtilsCompanion("DownloadManager", "Failed to load index.", e);
                            this.WakelockPlusApi.clear();
                        }
                        Util.FlutterError(downloadCursorIsEnabledMessageCompanion);
                        this.ToggleMessageCompanion.obtainMessage(1, new ArrayList(this.WakelockPlusApi)).sendToTarget();
                        FlutterError();
                        this.ToggleMessageCompanion.obtainMessage(2, i, this.ColorUtils.size()).sendToTarget();
                        return;
                    } catch (Throwable th) {
                        Util.FlutterError(downloadCursorIsEnabledMessageCompanion);
                        throw th;
                    }
                case 2:
                    this.ToggleMessage = message.arg1 != 0;
                    FlutterError();
                    this.ToggleMessageCompanion.obtainMessage(2, i, this.ColorUtils.size()).sendToTarget();
                    return;
                case 3:
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0 = message.arg1;
                    FlutterError();
                    this.ToggleMessageCompanion.obtainMessage(2, i, this.ColorUtils.size()).sendToTarget();
                    return;
                case 4:
                    String str = (String) message.obj;
                    int i = message.arg1;
                    if (str == null) {
                        for (int i2 = 0; i2 < this.WakelockPlusApi.size(); i2++) {
                            IsEnabledMessage(this.WakelockPlusApi.get(i2), i);
                        }
                        try {
                            this.IsEnabledMessage.ColorUtilsCompanion(i);
                        } catch (IOException e2) {
                            Log.ColorUtilsCompanion("DownloadManager", "Failed to set manual stop reason", e2);
                        }
                        break;
                    } else {
                        Download downloadColorUtilsCompanion = ColorUtilsCompanion(str, false);
                        if (downloadColorUtilsCompanion != null) {
                            IsEnabledMessage(downloadColorUtilsCompanion, i);
                        } else {
                            try {
                                this.IsEnabledMessage.IsEnabledMessage(str, i);
                            } catch (IOException e3) {
                                StringBuilder sb = new StringBuilder("Failed to set manual stop reason: ");
                                sb.append(str);
                                Log.ColorUtilsCompanion("DownloadManager", sb.toString(), e3);
                            }
                        }
                        break;
                    }
                    FlutterError();
                    this.ToggleMessageCompanion.obtainMessage(2, i, this.ColorUtils.size()).sendToTarget();
                    return;
                case 5:
                    this.Messages_gKt = message.arg1;
                    FlutterError();
                    this.ToggleMessageCompanion.obtainMessage(2, i, this.ColorUtils.size()).sendToTarget();
                    return;
                case 6:
                    this.ArtificialStackFrames = message.arg1;
                    this.ToggleMessageCompanion.obtainMessage(2, i, this.ColorUtils.size()).sendToTarget();
                    return;
                case 7:
                    DownloadRequest downloadRequest = (DownloadRequest) message.obj;
                    int i3 = message.arg1;
                    Download downloadColorUtilsCompanion2 = ColorUtilsCompanion(downloadRequest.id, true);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (downloadColorUtilsCompanion2 != null) {
                        IsEnabledMessageCompanion(DownloadManager.IsEnabledMessage(downloadColorUtilsCompanion2, downloadRequest, i3, jCurrentTimeMillis));
                    } else {
                        IsEnabledMessageCompanion(new Download(downloadRequest, i3 == 0 ? 0 : 1, jCurrentTimeMillis, jCurrentTimeMillis, i3));
                    }
                    FlutterError();
                    this.ToggleMessageCompanion.obtainMessage(2, i, this.ColorUtils.size()).sendToTarget();
                    return;
                case 8:
                    String str2 = (String) message.obj;
                    Download downloadColorUtilsCompanion3 = ColorUtilsCompanion(str2, true);
                    if (downloadColorUtilsCompanion3 == null) {
                        StringBuilder sb2 = new StringBuilder("Failed to remove nonexistent download: ");
                        sb2.append(str2);
                        Log.FlutterError("DownloadManager", sb2.toString());
                    } else {
                        IsEnabledMessage(downloadColorUtilsCompanion3, 5, 0);
                        FlutterError();
                    }
                    this.ToggleMessageCompanion.obtainMessage(2, i, this.ColorUtils.size()).sendToTarget();
                    return;
                case 9:
                    ArrayList arrayList = new ArrayList();
                    try {
                        DownloadCursor downloadCursorIsEnabledMessageCompanion2 = this.IsEnabledMessage.IsEnabledMessageCompanion(3, 4);
                        while (downloadCursorIsEnabledMessageCompanion2.ColorUtilsCompanion()) {
                            try {
                                arrayList.add(downloadCursorIsEnabledMessageCompanion2.FlutterError());
                            } finally {
                            }
                        }
                        downloadCursorIsEnabledMessageCompanion2.close();
                    } catch (IOException unused) {
                        Log.FlutterError("DownloadManager", "Failed to load downloads.");
                    }
                    for (int i4 = 0; i4 < this.WakelockPlusApi.size(); i4++) {
                        ArrayList<Download> arrayList2 = this.WakelockPlusApi;
                        arrayList2.set(i4, IsEnabledMessageCompanion(arrayList2.get(i4), 5, 0));
                    }
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        this.WakelockPlusApi.add(IsEnabledMessageCompanion((Download) arrayList.get(i5), 5, 0));
                    }
                    Collections.sort(this.WakelockPlusApi, new DownloadManager$InternalHandler$$ExternalSyntheticLambda0());
                    try {
                        this.IsEnabledMessage.ColorUtils();
                        break;
                    } catch (IOException e4) {
                        Log.ColorUtilsCompanion("DownloadManager", "Failed to update index.", e4);
                    }
                    ArrayList arrayList3 = new ArrayList(this.WakelockPlusApi);
                    for (int i6 = 0; i6 < this.WakelockPlusApi.size(); i6++) {
                        this.ToggleMessageCompanion.obtainMessage(3, new DownloadUpdate(this.WakelockPlusApi.get(i6), false, arrayList3, null)).sendToTarget();
                    }
                    FlutterError();
                    this.ToggleMessageCompanion.obtainMessage(2, i, this.ColorUtils.size()).sendToTarget();
                    return;
                case 10:
                    Task task = (Task) message.obj;
                    String str3 = task.ToggleMessageCompanion.id;
                    this.ColorUtils.remove(str3);
                    boolean z = task.WakelockPlusApiCompanion;
                    if (z) {
                        this.WakelockPlusApiCompanion = false;
                    } else {
                        int i7 = this.FlutterError - 1;
                        this.FlutterError = i7;
                        if (i7 == 0) {
                            removeMessages(12);
                        }
                    }
                    if (!task.Messages_gKt) {
                        Exception exc = task.IsEnabledMessageCompanion;
                        if (exc != null) {
                            StringBuilder sb3 = new StringBuilder("Task failed: ");
                            sb3.append(task.ToggleMessageCompanion);
                            sb3.append(", ");
                            sb3.append(z);
                            Log.ColorUtilsCompanion("DownloadManager", sb3.toString(), exc);
                        }
                        Download download = (Download) Assertions.FlutterError(ColorUtilsCompanion(str3, false));
                        int i8 = download.ToggleMessageCompanion;
                        if (i8 == 2) {
                            Assertions.FlutterError(!z);
                            Download download2 = new Download(download.FlutterError, exc == null ? 3 : 4, download.IsEnabledMessage, System.currentTimeMillis(), download.IsEnabledMessageCompanion, download.WakelockPlusApiCompanion, exc == null ? 0 : 1, download.ColorUtils);
                            this.WakelockPlusApi.remove(FlutterError(download2.FlutterError.id));
                            try {
                                this.IsEnabledMessage.IsEnabledMessageCompanion(download2);
                            } catch (IOException e5) {
                                Log.ColorUtilsCompanion("DownloadManager", "Failed to update index.", e5);
                            }
                            this.ToggleMessageCompanion.obtainMessage(3, new DownloadUpdate(download2, false, new ArrayList(this.WakelockPlusApi), exc)).sendToTarget();
                        } else if (i8 == 5 || i8 == 7) {
                            Assertions.FlutterError(z);
                            if (download.ToggleMessageCompanion == 7) {
                                IsEnabledMessage(download, download.WakelockPlusApiCompanion == 0 ? 0 : 1, download.WakelockPlusApiCompanion);
                                FlutterError();
                            } else {
                                this.WakelockPlusApi.remove(FlutterError(download.FlutterError.id));
                                try {
                                    this.IsEnabledMessage.FlutterError(download.FlutterError.id);
                                } catch (IOException unused2) {
                                    Log.FlutterError("DownloadManager", "Failed to remove from database");
                                }
                                this.ToggleMessageCompanion.obtainMessage(3, new DownloadUpdate(download, true, new ArrayList(this.WakelockPlusApi), null)).sendToTarget();
                            }
                        } else {
                            throw new IllegalStateException();
                        }
                        FlutterError();
                        break;
                    } else {
                        FlutterError();
                    }
                    i = 0;
                    this.ToggleMessageCompanion.obtainMessage(2, i, this.ColorUtils.size()).sendToTarget();
                    return;
                case 11:
                    Task task2 = (Task) message.obj;
                    long jIsEnabledMessageCompanion = Util.IsEnabledMessageCompanion(message.arg1, message.arg2);
                    Download download3 = (Download) Assertions.FlutterError(ColorUtilsCompanion(task2.ToggleMessageCompanion.id, false));
                    if (jIsEnabledMessageCompanion == download3.IsEnabledMessageCompanion || jIsEnabledMessageCompanion == -1) {
                        return;
                    }
                    IsEnabledMessageCompanion(new Download(download3.FlutterError, download3.ToggleMessageCompanion, download3.IsEnabledMessage, System.currentTimeMillis(), jIsEnabledMessageCompanion, download3.WakelockPlusApiCompanion, download3.ColorUtilsCompanion, download3.ColorUtils));
                    return;
                case 12:
                    for (int i9 = 0; i9 < this.WakelockPlusApi.size(); i9++) {
                        Download download4 = this.WakelockPlusApi.get(i9);
                        if (download4.ToggleMessageCompanion == 2) {
                            try {
                                this.IsEnabledMessage.IsEnabledMessageCompanion(download4);
                            } catch (IOException e6) {
                                Log.ColorUtilsCompanion("DownloadManager", "Failed to update index.", e6);
                            }
                        }
                    }
                    sendEmptyMessageDelayed(12, 5000L);
                    return;
                case 13:
                    Iterator<Task> it = this.ColorUtils.values().iterator();
                    while (it.hasNext()) {
                        it.next().ColorUtils(true);
                    }
                    try {
                        this.IsEnabledMessage.IsEnabledMessage();
                        break;
                    } catch (IOException e7) {
                        Log.ColorUtilsCompanion("DownloadManager", "Failed to update index.", e7);
                    }
                    this.WakelockPlusApi.clear();
                    this.WakelockPlusApiCompanioncodec2.quit();
                    synchronized (this) {
                        this.ColorUtilsCompanion = true;
                        notifyAll();
                    }
                    return;
                default:
                    throw new IllegalStateException();
            }
        }

        private void IsEnabledMessage(Download download, int i) {
            if (i == 0) {
                if (download.ToggleMessageCompanion == 1) {
                    IsEnabledMessage(download, 0, 0);
                }
            } else if (i != download.WakelockPlusApiCompanion) {
                int i2 = download.ToggleMessageCompanion;
                if (i2 == 0 || i2 == 2) {
                    i2 = 1;
                }
                IsEnabledMessageCompanion(new Download(download.FlutterError, i2, download.IsEnabledMessage, System.currentTimeMillis(), download.IsEnabledMessageCompanion, i, 0, download.ColorUtils));
            }
        }

        private void FlutterError() {
            int i = 0;
            for (int i2 = 0; i2 < this.WakelockPlusApi.size(); i2++) {
                Download download = this.WakelockPlusApi.get(i2);
                Task task = this.ColorUtils.get(download.FlutterError.id);
                int i3 = download.ToggleMessageCompanion;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            Assertions.FlutterError(task);
                            Assertions.FlutterError(!task.WakelockPlusApiCompanion);
                            if (this.ToggleMessage || this.WakelockPlusApiCompanionExternalSyntheticLambda0 != 0 || i >= this.Messages_gKt) {
                                IsEnabledMessage(download, 0, 0);
                                task.ColorUtils(false);
                            }
                        } else {
                            if (i3 != 5 && i3 != 7) {
                                throw new IllegalStateException();
                            }
                            if (task != null) {
                                if (!task.WakelockPlusApiCompanion) {
                                    task.ColorUtils(false);
                                }
                            } else if (!this.WakelockPlusApiCompanion) {
                                Task task2 = new Task(download.FlutterError, this.IsEnabledMessageCompanion.IsEnabledMessage(download.FlutterError), download.ColorUtils, true, this.ArtificialStackFrames, this, (byte) 0);
                                this.ColorUtils.put(download.FlutterError.id, task2);
                                this.WakelockPlusApiCompanion = true;
                                task2.start();
                            }
                        }
                    } else if (task != null) {
                        Assertions.FlutterError(!task.WakelockPlusApiCompanion);
                        task.ColorUtils(false);
                    }
                } else if (task != null) {
                    Assertions.FlutterError(!task.WakelockPlusApiCompanion);
                    task.ColorUtils(false);
                } else if (this.ToggleMessage || this.WakelockPlusApiCompanionExternalSyntheticLambda0 != 0 || this.FlutterError >= this.Messages_gKt) {
                    task = null;
                } else {
                    Download downloadIsEnabledMessage = IsEnabledMessage(download, 2, 0);
                    task = new Task(downloadIsEnabledMessage.FlutterError, this.IsEnabledMessageCompanion.IsEnabledMessage(downloadIsEnabledMessage.FlutterError), downloadIsEnabledMessage.ColorUtils, false, this.ArtificialStackFrames, this, (byte) 0);
                    this.ColorUtils.put(downloadIsEnabledMessage.FlutterError.id, task);
                    int i4 = this.FlutterError;
                    this.FlutterError = i4 + 1;
                    if (i4 == 0) {
                        sendEmptyMessageDelayed(12, 5000L);
                    }
                    task.start();
                }
                if (task != null && !task.WakelockPlusApiCompanion) {
                    i++;
                }
            }
        }

        private Download IsEnabledMessage(Download download, int i, int i2) {
            Assertions.FlutterError((i == 3 || i == 4) ? false : true);
            return IsEnabledMessageCompanion(IsEnabledMessageCompanion(download, i, i2));
        }

        private Download IsEnabledMessageCompanion(Download download) {
            Assertions.FlutterError((download.ToggleMessageCompanion == 3 || download.ToggleMessageCompanion == 4) ? false : true);
            int iFlutterError = FlutterError(download.FlutterError.id);
            if (iFlutterError == -1) {
                this.WakelockPlusApi.add(download);
                Collections.sort(this.WakelockPlusApi, new DownloadManager$InternalHandler$$ExternalSyntheticLambda0());
            } else {
                boolean z = download.IsEnabledMessage != this.WakelockPlusApi.get(iFlutterError).IsEnabledMessage;
                this.WakelockPlusApi.set(iFlutterError, download);
                if (z) {
                    Collections.sort(this.WakelockPlusApi, new DownloadManager$InternalHandler$$ExternalSyntheticLambda0());
                }
            }
            try {
                this.IsEnabledMessage.IsEnabledMessageCompanion(download);
            } catch (IOException e) {
                Log.ColorUtilsCompanion("DownloadManager", "Failed to update index.", e);
            }
            this.ToggleMessageCompanion.obtainMessage(3, new DownloadUpdate(download, false, new ArrayList(this.WakelockPlusApi), null)).sendToTarget();
            return download;
        }

        private Download ColorUtilsCompanion(String str, boolean z) {
            int iFlutterError = FlutterError(str);
            if (iFlutterError != -1) {
                return this.WakelockPlusApi.get(iFlutterError);
            }
            if (!z) {
                return null;
            }
            try {
                return this.IsEnabledMessage.ColorUtils(str);
            } catch (IOException e) {
                StringBuilder sb = new StringBuilder("Failed to load download: ");
                sb.append(str);
                Log.ColorUtilsCompanion("DownloadManager", sb.toString(), e);
                return null;
            }
        }

        private int FlutterError(String str) {
            for (int i = 0; i < this.WakelockPlusApi.size(); i++) {
                if (this.WakelockPlusApi.get(i).FlutterError.id.equals(str)) {
                    return i;
                }
            }
            return -1;
        }

        private static Download IsEnabledMessageCompanion(Download download, int i, int i2) {
            return new Download(download.FlutterError, i, download.IsEnabledMessage, System.currentTimeMillis(), download.IsEnabledMessageCompanion, i2, 0, download.ColorUtils);
        }
    }

    static class Task extends Thread implements Downloader.ProgressListener {
        private volatile InternalHandler ColorUtils;
        private final DownloadProgress ColorUtilsCompanion;
        private long FlutterError;
        private final Downloader IsEnabledMessage;
        private Exception IsEnabledMessageCompanion;
        private volatile boolean Messages_gKt;
        private final int ToggleMessage;
        private final DownloadRequest ToggleMessageCompanion;
        private final boolean WakelockPlusApiCompanion;

        /* synthetic */ Task(DownloadRequest downloadRequest, Downloader downloader, DownloadProgress downloadProgress, boolean z, int i, InternalHandler internalHandler, byte b) {
            this(downloadRequest, downloader, downloadProgress, z, i, internalHandler);
        }

        private Task(DownloadRequest downloadRequest, Downloader downloader, DownloadProgress downloadProgress, boolean z, int i, InternalHandler internalHandler) {
            this.ToggleMessageCompanion = downloadRequest;
            this.IsEnabledMessage = downloader;
            this.ColorUtilsCompanion = downloadProgress;
            this.WakelockPlusApiCompanion = z;
            this.ToggleMessage = i;
            this.ColorUtils = internalHandler;
            this.FlutterError = -1L;
        }

        public final void ColorUtils(boolean z) {
            if (z) {
                this.ColorUtils = null;
            }
            if (this.Messages_gKt) {
                return;
            }
            this.Messages_gKt = true;
            this.IsEnabledMessage.IsEnabledMessage();
            interrupt();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                if (this.WakelockPlusApiCompanion) {
                    this.IsEnabledMessage.ColorUtilsCompanion();
                } else {
                    long j = -1;
                    int i = 0;
                    while (!this.Messages_gKt) {
                        try {
                            this.IsEnabledMessage.ColorUtilsCompanion(this);
                            break;
                        } catch (IOException e) {
                            if (!this.Messages_gKt) {
                                long j2 = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
                                if (j2 != j) {
                                    i = 0;
                                    j = j2;
                                }
                                int i2 = i + 1;
                                if (i2 > this.ToggleMessage) {
                                    throw e;
                                }
                                Thread.sleep(Math.min(i * 1000, DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS));
                                i = i2;
                            }
                        }
                    }
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (Exception e2) {
                this.IsEnabledMessageCompanion = e2;
            }
            InternalHandler internalHandler = this.ColorUtils;
            if (internalHandler != null) {
                internalHandler.obtainMessage(10, this).sendToTarget();
            }
        }

        @Override // androidx.media3.exoplayer.offline.Downloader.ProgressListener
        public final void IsEnabledMessageCompanion(long j, long j2, float f) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion = j2;
            this.ColorUtilsCompanion.ColorUtilsCompanion = f;
            if (j != this.FlutterError) {
                this.FlutterError = j;
                InternalHandler internalHandler = this.ColorUtils;
                if (internalHandler != null) {
                    internalHandler.obtainMessage(11, (int) (j >> 32), (int) j, this).sendToTarget();
                }
            }
        }
    }

    static final class DownloadUpdate {
        public final Download ColorUtils;
        public final Exception ColorUtilsCompanion;
        public final List<Download> FlutterError;
        public final boolean IsEnabledMessageCompanion;

        public DownloadUpdate(Download download, boolean z, List<Download> list, Exception exc) {
            this.ColorUtils = download;
            this.IsEnabledMessageCompanion = z;
            this.FlutterError = list;
            this.ColorUtilsCompanion = exc;
        }
    }

    public static /* synthetic */ boolean IsEnabledMessageCompanion(DownloadManager downloadManager, Message message) {
        int i = message.what;
        if (i == 1) {
            List list = (List) message.obj;
            downloadManager.ToggleMessageCompanion = true;
            downloadManager.IsEnabledMessageCompanion = Collections.unmodifiableList(list);
            boolean zIsEnabledMessageCompanion = downloadManager.IsEnabledMessageCompanion();
            Iterator<Listener> it = downloadManager.WakelockPlusApiCompanion.iterator();
            while (it.hasNext()) {
                it.next().IsEnabledMessage(downloadManager);
            }
            if (zIsEnabledMessageCompanion) {
                downloadManager.ColorUtils();
            }
        } else if (i == 2) {
            int i2 = message.arg1;
            int i3 = message.arg2;
            int i4 = downloadManager.WakelockPlusApiCompanionExternalSyntheticLambda1 - i2;
            downloadManager.WakelockPlusApiCompanionExternalSyntheticLambda1 = i4;
            downloadManager.WakelockPlusApi = i3;
            if (i3 == 0 && i4 == 0) {
                Iterator<Listener> it2 = downloadManager.WakelockPlusApiCompanion.iterator();
                while (it2.hasNext()) {
                    it2.next().ColorUtilsCompanion();
                }
            }
        } else if (i == 3) {
            DownloadUpdate downloadUpdate = (DownloadUpdate) message.obj;
            downloadManager.IsEnabledMessageCompanion = Collections.unmodifiableList(downloadUpdate.FlutterError);
            Download download = downloadUpdate.ColorUtils;
            boolean zIsEnabledMessageCompanion2 = downloadManager.IsEnabledMessageCompanion();
            if (downloadUpdate.IsEnabledMessageCompanion) {
                Iterator<Listener> it3 = downloadManager.WakelockPlusApiCompanion.iterator();
                while (it3.hasNext()) {
                    it3.next().ColorUtils();
                }
            } else {
                for (Listener listener : downloadManager.WakelockPlusApiCompanion) {
                    Exception exc = downloadUpdate.ColorUtilsCompanion;
                    listener.IsEnabledMessage(download);
                }
            }
            if (zIsEnabledMessageCompanion2) {
                downloadManager.ColorUtils();
            }
        } else {
            throw new IllegalStateException();
        }
        return true;
    }

    public static /* synthetic */ void ColorUtilsCompanion(DownloadManager downloadManager, RequirementsWatcher requirementsWatcher, int i) {
        Requirements requirements = requirementsWatcher.IsEnabledMessage;
        if (downloadManager.IsEnabledMessage != i) {
            downloadManager.IsEnabledMessage = i;
            downloadManager.WakelockPlusApiCompanionExternalSyntheticLambda1++;
            downloadManager.Messages_gKt.obtainMessage(3, i, 0).sendToTarget();
        }
        boolean zIsEnabledMessageCompanion = downloadManager.IsEnabledMessageCompanion();
        Iterator<Listener> it = downloadManager.WakelockPlusApiCompanion.iterator();
        while (it.hasNext()) {
            it.next().FlutterError();
        }
        if (zIsEnabledMessageCompanion) {
            downloadManager.ColorUtils();
        }
    }
}
