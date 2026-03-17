package androidx.recyclerview.widget;

import android.os.Handler;
import androidx.recyclerview.widget.ThreadUtil;
import androidx.recyclerview.widget.TileList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
class MessageThreadUtil<T> implements ThreadUtil<T> {
    MessageThreadUtil() {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.MessageThreadUtil$1, reason: invalid class name */
    class AnonymousClass1 implements ThreadUtil.MainThreadCallback<T> {
        private Runnable ColorUtilsCompanion;
        final /* synthetic */ ThreadUtil.MainThreadCallback FlutterError;
        final MessageQueue IsEnabledMessage;
        private final Handler IsEnabledMessageCompanion;

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        public final void FlutterError(int i, int i2) {
            this.IsEnabledMessage.FlutterError(SyncQueueItem.IsEnabledMessageCompanion(1, i, i2));
            this.IsEnabledMessageCompanion.post(this.ColorUtilsCompanion);
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        public final void ColorUtils(int i, TileList.Tile<T> tile) {
            this.IsEnabledMessage.FlutterError(SyncQueueItem.ColorUtilsCompanion(2, i, tile));
            this.IsEnabledMessageCompanion.post(this.ColorUtilsCompanion);
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        public final void IsEnabledMessage(int i, int i2) {
            this.IsEnabledMessage.FlutterError(SyncQueueItem.IsEnabledMessageCompanion(3, i, i2));
            this.IsEnabledMessageCompanion.post(this.ColorUtilsCompanion);
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.MessageThreadUtil$1$1, reason: invalid class name and collision with other inner class name */
        class RunnableC00891 implements Runnable {
            final /* synthetic */ AnonymousClass1 ColorUtils;

            @Override // java.lang.Runnable
            public void run() {
                SyncQueueItem syncQueueItemIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessage.IsEnabledMessageCompanion();
                while (syncQueueItemIsEnabledMessageCompanion != null) {
                    int i = syncQueueItemIsEnabledMessageCompanion.ToggleMessageCompanion;
                    if (i == 1) {
                        this.ColorUtils.FlutterError.FlutterError(syncQueueItemIsEnabledMessageCompanion.ColorUtilsCompanion, syncQueueItemIsEnabledMessageCompanion.IsEnabledMessageCompanion);
                    } else if (i == 2) {
                        this.ColorUtils.FlutterError.ColorUtils(syncQueueItemIsEnabledMessageCompanion.ColorUtilsCompanion, (TileList.Tile) syncQueueItemIsEnabledMessageCompanion.ToggleMessage);
                    } else if (i == 3) {
                        this.ColorUtils.FlutterError.IsEnabledMessage(syncQueueItemIsEnabledMessageCompanion.ColorUtilsCompanion, syncQueueItemIsEnabledMessageCompanion.IsEnabledMessageCompanion);
                    } else {
                        int i2 = syncQueueItemIsEnabledMessageCompanion.ToggleMessageCompanion;
                    }
                    syncQueueItemIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessage.IsEnabledMessageCompanion();
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.MessageThreadUtil$2, reason: invalid class name */
    class AnonymousClass2 implements ThreadUtil.BackgroundCallback<T> {
        final MessageQueue ColorUtils;
        private Runnable ColorUtilsCompanion;
        private final Executor FlutterError;
        final /* synthetic */ ThreadUtil.BackgroundCallback IsEnabledMessage;
        AtomicBoolean IsEnabledMessageCompanion;

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        public final void FlutterError(int i) {
            ColorUtils(SyncQueueItem.ColorUtilsCompanion(1, i, null));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        public final void IsEnabledMessage(int i, int i2, int i3, int i4, int i5) {
            ColorUtils(SyncQueueItem.ColorUtilsCompanion(2, i, i2, i3, i4, i5, null));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        public final void ColorUtils(int i, int i2) {
            IsEnabledMessageCompanion(SyncQueueItem.IsEnabledMessageCompanion(3, i, i2));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        public final void ColorUtilsCompanion(TileList.Tile<T> tile) {
            IsEnabledMessageCompanion(SyncQueueItem.ColorUtilsCompanion(4, 0, tile));
        }

        private void IsEnabledMessageCompanion(SyncQueueItem syncQueueItem) {
            this.ColorUtils.FlutterError(syncQueueItem);
            if (this.IsEnabledMessageCompanion.compareAndSet(false, true)) {
                this.FlutterError.execute(this.ColorUtilsCompanion);
            }
        }

        private void ColorUtils(SyncQueueItem syncQueueItem) {
            MessageQueue messageQueue = this.ColorUtils;
            synchronized (messageQueue) {
                syncQueueItem.WakelockPlusApi = messageQueue.ColorUtils;
                messageQueue.ColorUtils = syncQueueItem;
            }
            if (this.IsEnabledMessageCompanion.compareAndSet(false, true)) {
                this.FlutterError.execute(this.ColorUtilsCompanion);
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.MessageThreadUtil$2$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ AnonymousClass2 IsEnabledMessageCompanion;

            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    SyncQueueItem syncQueueItemIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.ColorUtils.IsEnabledMessageCompanion();
                    if (syncQueueItemIsEnabledMessageCompanion != null) {
                        int i = syncQueueItemIsEnabledMessageCompanion.ToggleMessageCompanion;
                        if (i == 1) {
                            this.IsEnabledMessageCompanion.ColorUtils.IsEnabledMessage(1);
                            this.IsEnabledMessageCompanion.IsEnabledMessage.FlutterError(syncQueueItemIsEnabledMessageCompanion.ColorUtilsCompanion);
                        } else if (i == 2) {
                            this.IsEnabledMessageCompanion.ColorUtils.IsEnabledMessage(2);
                            this.IsEnabledMessageCompanion.ColorUtils.IsEnabledMessage(3);
                            this.IsEnabledMessageCompanion.IsEnabledMessage.IsEnabledMessage(syncQueueItemIsEnabledMessageCompanion.ColorUtilsCompanion, syncQueueItemIsEnabledMessageCompanion.IsEnabledMessageCompanion, syncQueueItemIsEnabledMessageCompanion.IsEnabledMessage, syncQueueItemIsEnabledMessageCompanion.FlutterError, syncQueueItemIsEnabledMessageCompanion.ColorUtils);
                        } else if (i == 3) {
                            this.IsEnabledMessageCompanion.IsEnabledMessage.ColorUtils(syncQueueItemIsEnabledMessageCompanion.ColorUtilsCompanion, syncQueueItemIsEnabledMessageCompanion.IsEnabledMessageCompanion);
                        } else if (i == 4) {
                            this.IsEnabledMessageCompanion.IsEnabledMessage.ColorUtilsCompanion((TileList.Tile) syncQueueItemIsEnabledMessageCompanion.ToggleMessage);
                        } else {
                            int i2 = syncQueueItemIsEnabledMessageCompanion.ToggleMessageCompanion;
                        }
                    } else {
                        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.set(false);
                        return;
                    }
                }
            }
        }
    }

    static class SyncQueueItem {
        private static SyncQueueItem Messages_gKt;
        private static final Object WakelockPlusApiCompanion = new Object();
        public int ColorUtils;
        public int ColorUtilsCompanion;
        public int FlutterError;
        public int IsEnabledMessage;
        public int IsEnabledMessageCompanion;
        public Object ToggleMessage;
        public int ToggleMessageCompanion;
        SyncQueueItem WakelockPlusApi;

        SyncQueueItem() {
        }

        final void IsEnabledMessage() {
            this.WakelockPlusApi = null;
            this.ColorUtils = 0;
            this.FlutterError = 0;
            this.IsEnabledMessage = 0;
            this.IsEnabledMessageCompanion = 0;
            this.ColorUtilsCompanion = 0;
            this.ToggleMessageCompanion = 0;
            this.ToggleMessage = null;
            synchronized (WakelockPlusApiCompanion) {
                SyncQueueItem syncQueueItem = Messages_gKt;
                if (syncQueueItem != null) {
                    this.WakelockPlusApi = syncQueueItem;
                }
                Messages_gKt = this;
            }
        }

        static SyncQueueItem ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
            SyncQueueItem syncQueueItem;
            synchronized (WakelockPlusApiCompanion) {
                syncQueueItem = Messages_gKt;
                if (syncQueueItem == null) {
                    syncQueueItem = new SyncQueueItem();
                } else {
                    Messages_gKt = syncQueueItem.WakelockPlusApi;
                    syncQueueItem.WakelockPlusApi = null;
                }
                syncQueueItem.ToggleMessageCompanion = i;
                syncQueueItem.ColorUtilsCompanion = i2;
                syncQueueItem.IsEnabledMessageCompanion = i3;
                syncQueueItem.IsEnabledMessage = i4;
                syncQueueItem.FlutterError = i5;
                syncQueueItem.ColorUtils = i6;
                syncQueueItem.ToggleMessage = obj;
            }
            return syncQueueItem;
        }

        static SyncQueueItem IsEnabledMessageCompanion(int i, int i2, int i3) {
            return ColorUtilsCompanion(i, i2, i3, 0, 0, 0, null);
        }

        static SyncQueueItem ColorUtilsCompanion(int i, int i2, Object obj) {
            return ColorUtilsCompanion(i, i2, 0, 0, 0, 0, obj);
        }
    }

    static class MessageQueue {
        SyncQueueItem ColorUtils;

        MessageQueue() {
        }

        final SyncQueueItem IsEnabledMessageCompanion() {
            synchronized (this) {
                SyncQueueItem syncQueueItem = this.ColorUtils;
                if (syncQueueItem == null) {
                    return null;
                }
                this.ColorUtils = syncQueueItem.WakelockPlusApi;
                return syncQueueItem;
            }
        }

        final void FlutterError(SyncQueueItem syncQueueItem) {
            synchronized (this) {
                SyncQueueItem syncQueueItem2 = this.ColorUtils;
                if (syncQueueItem2 == null) {
                    this.ColorUtils = syncQueueItem;
                    return;
                }
                while (syncQueueItem2.WakelockPlusApi != null) {
                    syncQueueItem2 = syncQueueItem2.WakelockPlusApi;
                }
                syncQueueItem2.WakelockPlusApi = syncQueueItem;
            }
        }

        final void IsEnabledMessage(int i) {
            synchronized (this) {
                while (true) {
                    SyncQueueItem syncQueueItem = this.ColorUtils;
                    if (syncQueueItem == null || syncQueueItem.ToggleMessageCompanion != i) {
                        break;
                    }
                    SyncQueueItem syncQueueItem2 = this.ColorUtils;
                    this.ColorUtils = syncQueueItem2.WakelockPlusApi;
                    syncQueueItem2.IsEnabledMessage();
                }
                SyncQueueItem syncQueueItem3 = this.ColorUtils;
                if (syncQueueItem3 != null) {
                    SyncQueueItem syncQueueItem4 = syncQueueItem3.WakelockPlusApi;
                    while (syncQueueItem4 != null) {
                        SyncQueueItem syncQueueItem5 = syncQueueItem4.WakelockPlusApi;
                        if (syncQueueItem4.ToggleMessageCompanion == i) {
                            syncQueueItem3.WakelockPlusApi = syncQueueItem5;
                            syncQueueItem4.IsEnabledMessage();
                        } else {
                            syncQueueItem3 = syncQueueItem4;
                        }
                        syncQueueItem4 = syncQueueItem5;
                    }
                }
            }
        }
    }
}
