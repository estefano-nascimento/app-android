package androidx.loader.content;

import android.os.Handler;
import android.os.SystemClock;
import androidx.core.os.OperationCanceledException;
import androidx.core.util.TimeUtils;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AsyncTaskLoader<D> extends Loader<D> {
    volatile AsyncTaskLoader<D>.LoadTask ColorUtils;
    long ColorUtilsCompanion;
    Handler FlutterError;
    long IsEnabledMessage;
    volatile AsyncTaskLoader<D>.LoadTask IsEnabledMessageCompanion;
    private final Executor Messages_gKt;

    public abstract D FlutterError();

    public void IsEnabledMessageCompanion() {
    }

    public void IsEnabledMessageCompanion(D d) {
    }

    final class LoadTask extends ModernAsyncTask<Void, Void, D> implements Runnable {
        boolean IsEnabledMessageCompanion;
        private final CountDownLatch ToggleMessageCompanion = new CountDownLatch(1);

        LoadTask() {
        }

        @Override // androidx.loader.content.ModernAsyncTask
        protected final /* synthetic */ Object ColorUtils(Void[] voidArr) {
            return ColorUtilsCompanion();
        }

        @Override // androidx.loader.content.ModernAsyncTask
        protected final void ColorUtils(D d) {
            try {
                AsyncTaskLoader asyncTaskLoader = AsyncTaskLoader.this;
                if (asyncTaskLoader.IsEnabledMessageCompanion != this) {
                    asyncTaskLoader.IsEnabledMessageCompanion(this, d);
                } else if (asyncTaskLoader.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                    asyncTaskLoader.IsEnabledMessageCompanion(d);
                } else {
                    asyncTaskLoader.ICustomTabsCallback = false;
                    asyncTaskLoader.ColorUtilsCompanion = SystemClock.uptimeMillis();
                    asyncTaskLoader.IsEnabledMessageCompanion = null;
                    asyncTaskLoader.ColorUtils(d);
                }
            } finally {
                this.ToggleMessageCompanion.countDown();
            }
        }

        @Override // androidx.loader.content.ModernAsyncTask
        protected final void FlutterError(D d) {
            try {
                AsyncTaskLoader.this.IsEnabledMessageCompanion(this, d);
            } finally {
                this.ToggleMessageCompanion.countDown();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.IsEnabledMessageCompanion = false;
            AsyncTaskLoader.this.IsEnabledMessage();
        }

        private D ColorUtilsCompanion() {
            try {
                return (D) AsyncTaskLoader.this.FlutterError();
            } catch (OperationCanceledException e) {
                if (this.ColorUtilsCompanion.get()) {
                    return null;
                }
                throw e;
            }
        }
    }

    @Override // androidx.loader.content.Loader
    protected final void ColorUtils() {
        super.ColorUtils();
        ToggleMessageCompanion();
        this.IsEnabledMessageCompanion = new LoadTask();
        IsEnabledMessage();
    }

    @Override // androidx.loader.content.Loader
    protected final boolean ColorUtilsCompanion() {
        if (this.IsEnabledMessageCompanion == null) {
            return false;
        }
        if (!this.ICustomTabsCallbackStub) {
            this.WakelockPlusApiCodec = true;
        }
        if (this.ColorUtils != null) {
            if (this.IsEnabledMessageCompanion.IsEnabledMessageCompanion) {
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion = false;
                this.FlutterError.removeCallbacks(this.IsEnabledMessageCompanion);
            }
            this.IsEnabledMessageCompanion = null;
            return false;
        }
        if (this.IsEnabledMessageCompanion.IsEnabledMessageCompanion) {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion = false;
            this.FlutterError.removeCallbacks(this.IsEnabledMessageCompanion);
            this.IsEnabledMessageCompanion = null;
            return false;
        }
        AsyncTaskLoader<D>.LoadTask loadTask = this.IsEnabledMessageCompanion;
        loadTask.ColorUtilsCompanion.set(true);
        boolean zCancel = loadTask.FlutterError.cancel(false);
        if (zCancel) {
            this.ColorUtils = this.IsEnabledMessageCompanion;
            IsEnabledMessageCompanion();
        }
        this.IsEnabledMessageCompanion = null;
        return zCancel;
    }

    final void IsEnabledMessage() {
        if (this.ColorUtils != null || this.IsEnabledMessageCompanion == null) {
            return;
        }
        if (this.IsEnabledMessageCompanion.IsEnabledMessageCompanion) {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion = false;
            this.FlutterError.removeCallbacks(this.IsEnabledMessageCompanion);
        }
        if (this.IsEnabledMessage > 0 && SystemClock.uptimeMillis() < this.ColorUtilsCompanion + this.IsEnabledMessage) {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion = true;
            this.FlutterError.postAtTime(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion + this.IsEnabledMessage);
        } else {
            this.IsEnabledMessageCompanion.IsEnabledMessage(this.Messages_gKt);
        }
    }

    final void IsEnabledMessageCompanion(AsyncTaskLoader<D>.LoadTask loadTask, D d) {
        IsEnabledMessageCompanion(d);
        if (this.ColorUtils == loadTask) {
            if (this.ICustomTabsCallback) {
                WakelockPlusApiCompanionExternalSyntheticLambda1();
            }
            this.ColorUtilsCompanion = SystemClock.uptimeMillis();
            this.ColorUtils = null;
            IsEnabledMessage();
        }
    }

    @Override // androidx.loader.content.Loader
    @Deprecated
    public void FlutterError(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.FlutterError(str, fileDescriptor, printWriter, strArr);
        if (this.IsEnabledMessageCompanion != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.IsEnabledMessageCompanion);
            printWriter.print(" waiting=");
            printWriter.println(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion);
        }
        if (this.ColorUtils != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.ColorUtils);
            printWriter.print(" waiting=");
            printWriter.println(this.ColorUtils.IsEnabledMessageCompanion);
        }
        if (this.IsEnabledMessage != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            TimeUtils.FlutterError(this.IsEnabledMessage, printWriter);
            printWriter.print(" mLastLoadCompleteTime=");
            TimeUtils.ColorUtils(this.ColorUtilsCompanion, SystemClock.uptimeMillis(), printWriter);
            printWriter.println();
        }
    }
}
