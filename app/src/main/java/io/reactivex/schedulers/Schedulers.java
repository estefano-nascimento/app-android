package io.reactivex.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.internal.schedulers.ComputationScheduler;
import io.reactivex.internal.schedulers.IoScheduler;
import io.reactivex.internal.schedulers.NewThreadScheduler;
import io.reactivex.internal.schedulers.SingleScheduler;
import io.reactivex.internal.schedulers.TrampolineScheduler;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class Schedulers {
    static final Scheduler IsEnabledMessage = RxJavaPlugins.IsEnabledMessageCompanion(new SingleTask());
    static final Scheduler ColorUtils = RxJavaPlugins.ColorUtils(new ComputationTask());
    static final Scheduler ColorUtilsCompanion = RxJavaPlugins.FlutterError(new IOTask());
    static final Scheduler FlutterError = TrampolineScheduler.IsEnabledMessage();
    static final Scheduler IsEnabledMessageCompanion = RxJavaPlugins.ColorUtilsCompanion(new NewThreadTask());

    /* JADX INFO: loaded from: classes5.dex */
    static final class SingleHolder {
        static final Scheduler ColorUtils = new SingleScheduler();

        SingleHolder() {
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class ComputationHolder {
        static final Scheduler IsEnabledMessage = new ComputationScheduler();

        ComputationHolder() {
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class IoHolder {
        static final Scheduler FlutterError = new IoScheduler();

        IoHolder() {
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class NewThreadHolder {
        static final Scheduler IsEnabledMessage = new NewThreadScheduler();

        NewThreadHolder() {
        }
    }

    private Schedulers() {
        throw new IllegalStateException("No instances!");
    }

    public static Scheduler IsEnabledMessageCompanion() {
        return RxJavaPlugins.ColorUtilsCompanion(ColorUtils);
    }

    public static Scheduler ColorUtilsCompanion() {
        return RxJavaPlugins.IsEnabledMessageCompanion(ColorUtilsCompanion);
    }

    public static Scheduler ColorUtils() {
        return RxJavaPlugins.FlutterError(IsEnabledMessage);
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class IOTask implements Callable<Scheduler> {
        IOTask() {
        }

        @Override // java.util.concurrent.Callable
        public final /* bridge */ /* synthetic */ Scheduler call() throws Exception {
            return IoHolder.FlutterError;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class NewThreadTask implements Callable<Scheduler> {
        NewThreadTask() {
        }

        @Override // java.util.concurrent.Callable
        public final /* bridge */ /* synthetic */ Scheduler call() throws Exception {
            return NewThreadHolder.IsEnabledMessage;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class SingleTask implements Callable<Scheduler> {
        SingleTask() {
        }

        @Override // java.util.concurrent.Callable
        public final /* bridge */ /* synthetic */ Scheduler call() throws Exception {
            return SingleHolder.ColorUtils;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class ComputationTask implements Callable<Scheduler> {
        ComputationTask() {
        }

        @Override // java.util.concurrent.Callable
        public final /* bridge */ /* synthetic */ Scheduler call() throws Exception {
            return ComputationHolder.IsEnabledMessage;
        }
    }

    public static Scheduler FlutterError() {
        return FlutterError;
    }
}
