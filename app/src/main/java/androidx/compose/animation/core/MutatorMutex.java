package androidx.compose.animation.core;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\t\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0005`\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/animation/core/MutatorMutex;", "", "<init>", "()V", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/animation/core/MutatorMutex$Mutator;", "Landroidx/compose/animation/core/ColorUtils;", "FlutterError", "Ljava/util/concurrent/atomic/AtomicReference;", "ColorUtilsCompanion", "Lkotlinx/coroutines/sync/Mutex;", "IsEnabledMessageCompanion", "Lkotlinx/coroutines/sync/Mutex;", "ColorUtils", "Mutator"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MutatorMutex {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AtomicReference<Mutator> ColorUtilsCompanion = new AtomicReference<>(null);

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Mutex ColorUtils = MutexKt.IsEnabledMessageCompanion();

    public static final /* synthetic */ void IsEnabledMessage(MutatorMutex mutatorMutex, Mutator mutator) {
        Mutator mutator2;
        do {
            mutator2 = mutatorMutex.ColorUtilsCompanion.get();
            if (mutator2 != null && mutator.FlutterError.compareTo(mutator2.FlutterError) < 0) {
                throw new CancellationException("Current mutation had a higher priority");
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(mutatorMutex.ColorUtilsCompanion, mutator2, mutator));
        if (mutator2 != null) {
            mutator2.IsEnabledMessage.cancel((CancellationException) new MutationInterruptedException());
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0011\u0010\r\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/animation/core/MutatorMutex$Mutator;", "", "Landroidx/compose/animation/core/MutatePriority;", "p0", "Lkotlinx/coroutines/Job;", "p1", "<init>", "(Landroidx/compose/animation/core/MutatePriority;Lkotlinx/coroutines/Job;)V", "ColorUtilsCompanion", "Lkotlinx/coroutines/Job;", "IsEnabledMessage", "IsEnabledMessageCompanion", "Landroidx/compose/animation/core/MutatePriority;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class Mutator {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        final Job IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        final MutatePriority FlutterError;

        public Mutator(MutatePriority mutatePriority, Job job) {
            this.FlutterError = mutatePriority;
            this.IsEnabledMessage = job;
        }
    }
}
