package com.squareup.picasso;

import com.squareup.picasso.Picasso;
import com.squareup.picasso.Utils;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
class PicassoExecutorService extends ThreadPoolExecutor {
    PicassoExecutorService() {
        super(3, 3, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new Utils.PicassoThreadFactory());
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        PicassoFutureTask picassoFutureTask = new PicassoFutureTask((BitmapHunter) runnable);
        execute(picassoFutureTask);
        return picassoFutureTask;
    }

    static final class PicassoFutureTask extends FutureTask<BitmapHunter> implements Comparable<PicassoFutureTask> {
        private final BitmapHunter ColorUtilsCompanion;

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(PicassoFutureTask picassoFutureTask) {
            PicassoFutureTask picassoFutureTask2 = picassoFutureTask;
            Picasso.Priority priority = this.ColorUtilsCompanion.WakelockPlusApiCodec;
            Picasso.Priority priority2 = picassoFutureTask2.ColorUtilsCompanion.WakelockPlusApiCodec;
            return priority == priority2 ? this.ColorUtilsCompanion.ICustomTabsCallback - picassoFutureTask2.ColorUtilsCompanion.ICustomTabsCallback : priority2.ordinal() - priority.ordinal();
        }

        PicassoFutureTask(BitmapHunter bitmapHunter) {
            super(bitmapHunter, null);
            this.ColorUtilsCompanion = bitmapHunter;
        }
    }
}
