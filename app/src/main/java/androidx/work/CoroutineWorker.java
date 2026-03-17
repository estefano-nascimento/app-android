package androidx.work;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.impl.utils.futures.SettableFuture;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\bH¦@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\u0006\n\u0004\b\t\u0010\fR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u000e8\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u000f\u001a\u00020\u00138\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\r\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/work/CoroutineWorker;", "Landroidx/work/ListenableWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/ListenableWorker$Result;", "ColorUtilsCompanion", "()Ljava/lang/Object;", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lkotlinx/coroutines/CoroutineDispatcher;", "ColorUtils", "Landroidx/work/impl/utils/futures/SettableFuture;", "FlutterError", "Landroidx/work/impl/utils/futures/SettableFuture;", "IsEnabledMessageCompanion", "()Landroidx/work/impl/utils/futures/SettableFuture;", "Lkotlinx/coroutines/CompletableJob;", "Lkotlinx/coroutines/CompletableJob;", "()Lkotlinx/coroutines/CompletableJob;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class CoroutineWorker extends ListenableWorker {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CompletableJob FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CoroutineDispatcher ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SettableFuture<ListenableWorker.Result> ColorUtilsCompanion;

    public abstract Object ColorUtilsCompanion();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(workerParameters, "");
        this.FlutterError = JobKt__JobKt.IsEnabledMessage$default(null, 1, null);
        SettableFuture<ListenableWorker.Result> settableFutureColorUtilsCompanion = SettableFuture.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(settableFutureColorUtilsCompanion, "");
        this.ColorUtilsCompanion = settableFutureColorUtilsCompanion;
        settableFutureColorUtilsCompanion.addListener(new Runnable() { // from class: androidx.work.CoroutineWorker.1
            @Override // java.lang.Runnable
            public final void run() {
                if (CoroutineWorker.this.IsEnabledMessageCompanion().isCancelled()) {
                    CoroutineWorker.this.getFlutterError().cancel((CancellationException) null);
                }
            }
        }, getTaskExecutor().ColorUtilsCompanion());
        this.ColorUtils = Dispatchers.ColorUtilsCompanion();
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final CompletableJob getFlutterError() {
        return this.FlutterError;
    }

    public final SettableFuture<ListenableWorker.Result> IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion;
    }
}
