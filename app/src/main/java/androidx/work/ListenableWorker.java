package androidx.work;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ListenableWorker {
    private Context mAppContext;
    private boolean mRunInForeground;
    private volatile boolean mStopped;
    private boolean mUsed;
    private WorkerParameters mWorkerParams;

    public void onStopped() {
    }

    public abstract ListenableFuture<Result> startWork();

    public ListenableWorker(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.mAppContext = context;
        this.mWorkerParams = workerParameters;
    }

    public final List<Uri> getTriggeredContentUris() {
        return this.mWorkerParams.Messages_gKt.IsEnabledMessage;
    }

    public final List<String> getTriggeredContentAuthorities() {
        return this.mWorkerParams.Messages_gKt.ColorUtilsCompanion;
    }

    public final Network getNetwork() {
        return this.mWorkerParams.Messages_gKt.ColorUtils;
    }

    public ListenableFuture<ForegroundInfo> getForegroundInfoAsync() {
        SettableFuture settableFutureColorUtilsCompanion = SettableFuture.ColorUtilsCompanion();
        settableFutureColorUtilsCompanion.IsEnabledMessage((Throwable) new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return settableFutureColorUtilsCompanion;
    }

    public final void stop() {
        this.mStopped = true;
        onStopped();
    }

    public static abstract class Result {
        public static Result FlutterError() {
            return new Success();
        }

        public static Result IsEnabledMessageCompanion(Data data) {
            return new Success(data);
        }

        public static Result IsEnabledMessageCompanion() {
            return new Retry();
        }

        public static Result ColorUtilsCompanion() {
            return new Failure();
        }

        Result() {
        }

        public static final class Success extends Result {
            public final Data ColorUtils;

            public Success() {
                this(Data.ColorUtilsCompanion);
            }

            public Success(Data data) {
                this.ColorUtils = data;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || getClass() != obj.getClass()) {
                    return false;
                }
                return this.ColorUtils.equals(((Success) obj).ColorUtils);
            }

            public final int hashCode() {
                return this.ColorUtils.hashCode() - 1876823561;
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Success {mOutputData=");
                sb.append(this.ColorUtils);
                sb.append('}');
                return sb.toString();
            }
        }

        public static final class Failure extends Result {
            public final Data ColorUtils;

            public Failure() {
                this(Data.ColorUtilsCompanion);
            }

            private Failure(Data data) {
                this.ColorUtils = data;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || getClass() != obj.getClass()) {
                    return false;
                }
                return this.ColorUtils.equals(((Failure) obj).ColorUtils);
            }

            public final int hashCode() {
                return this.ColorUtils.hashCode() + 846803280;
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Failure {mOutputData=");
                sb.append(this.ColorUtils);
                sb.append('}');
                return sb.toString();
            }
        }

        public static final class Retry extends Result {
            public final int hashCode() {
                return 25945934;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && getClass() == obj.getClass();
            }

            public final String toString() {
                return "Retry";
            }
        }
    }

    public Executor getBackgroundExecutor() {
        return this.mWorkerParams.FlutterError;
    }

    public final UUID getId() {
        return this.mWorkerParams.IsEnabledMessage;
    }

    public final Data getInputData() {
        return this.mWorkerParams.IsEnabledMessageCompanion;
    }

    public final int getRunAttemptCount() {
        return this.mWorkerParams.WakelockPlusApiCompanion;
    }

    public final Set<String> getTags() {
        return this.mWorkerParams.ToggleMessage;
    }

    public TaskExecutor getTaskExecutor() {
        return this.mWorkerParams.WakelockPlusApi;
    }

    public WorkerFactory getWorkerFactory() {
        return this.mWorkerParams.ToggleMessageCompanion;
    }

    public final ListenableFuture<Void> setForegroundAsync(ForegroundInfo foregroundInfo) {
        this.mRunInForeground = true;
        return this.mWorkerParams.ColorUtilsCompanion.FlutterError(getApplicationContext(), getId(), foregroundInfo);
    }

    public ListenableFuture<Void> setProgressAsync(Data data) {
        ProgressUpdater progressUpdater = this.mWorkerParams.ColorUtils;
        getApplicationContext();
        return progressUpdater.ColorUtils(getId(), data);
    }

    public final void setUsed() {
        this.mUsed = true;
    }

    public void setRunInForeground(boolean z) {
        this.mRunInForeground = z;
    }

    public final boolean isUsed() {
        return this.mUsed;
    }

    public final boolean isStopped() {
        return this.mStopped;
    }

    public boolean isRunInForeground() {
        return this.mRunInForeground;
    }

    public final Context getApplicationContext() {
        return this.mAppContext;
    }
}
