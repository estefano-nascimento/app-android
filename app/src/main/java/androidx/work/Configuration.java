package androidx.work;

import androidx.work.impl.DefaultRunnableScheduler;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class Configuration {
    public final Executor ColorUtils;
    public final int ColorUtilsCompanion;
    public final String FlutterError;
    public final InputMergerFactory IsEnabledMessage;
    public final InitializationExceptionHandler IsEnabledMessageCompanion;
    public final int Messages_gKt;
    public final Executor ToggleMessage;
    public final int ToggleMessageCompanion;
    public final RunnableScheduler WakelockPlusApi;
    public final int WakelockPlusApiCompanion;
    private final boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final WorkerFactory WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: loaded from: classes6.dex */
    public static final class Builder {
        WorkerFactory ArtificialStackFrames;
        Executor ColorUtils;
        InitializationExceptionHandler ColorUtilsCompanion;
        InputMergerFactory IsEnabledMessage;
        String IsEnabledMessageCompanion;
        RunnableScheduler Messages_gKt;
        Executor ToggleMessage;
        int FlutterError = 4;
        int ToggleMessageCompanion = 0;
        int WakelockPlusApi = Integer.MAX_VALUE;
        int WakelockPlusApiCompanion = 20;
    }

    public interface Provider {
        Configuration ColorUtilsCompanion();
    }

    Configuration(Builder builder) {
        final boolean z = false;
        final boolean z2 = true;
        if (builder.ColorUtils == null) {
            this.ColorUtils = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new ThreadFactory() { // from class: androidx.work.Configuration.1
                private final AtomicInteger FlutterError = new AtomicInteger(0);

                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    String str = z ? "WM.task-" : "androidx.work-";
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append(this.FlutterError.incrementAndGet());
                    return new Thread(runnable, sb.toString());
                }
            });
        } else {
            this.ColorUtils = builder.ColorUtils;
        }
        if (builder.ToggleMessage == null) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
            this.ToggleMessage = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new ThreadFactory() { // from class: androidx.work.Configuration.1
                private final AtomicInteger FlutterError = new AtomicInteger(0);

                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    String str = z2 ? "WM.task-" : "androidx.work-";
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append(this.FlutterError.incrementAndGet());
                    return new Thread(runnable, sb.toString());
                }
            });
        } else {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
            this.ToggleMessage = builder.ToggleMessage;
        }
        if (builder.ArtificialStackFrames == null) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = WorkerFactory.ColorUtilsCompanion();
        } else {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = builder.ArtificialStackFrames;
        }
        if (builder.IsEnabledMessage == null) {
            this.IsEnabledMessage = InputMergerFactory.ColorUtilsCompanion();
        } else {
            this.IsEnabledMessage = builder.IsEnabledMessage;
        }
        if (builder.Messages_gKt == null) {
            this.WakelockPlusApi = new DefaultRunnableScheduler();
        } else {
            this.WakelockPlusApi = builder.Messages_gKt;
        }
        this.ColorUtilsCompanion = builder.FlutterError;
        this.WakelockPlusApiCompanion = builder.ToggleMessageCompanion;
        this.Messages_gKt = builder.WakelockPlusApi;
        this.ToggleMessageCompanion = builder.WakelockPlusApiCompanion;
        this.IsEnabledMessageCompanion = builder.ColorUtilsCompanion;
        this.FlutterError = builder.IsEnabledMessageCompanion;
    }
}
