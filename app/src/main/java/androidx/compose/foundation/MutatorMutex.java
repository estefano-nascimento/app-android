package androidx.compose.foundation;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\t\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0005`\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b"}, d2 = {"Landroidx/compose/foundation/MutatorMutex;", "", "<init>", "()V", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/foundation/MutatorMutex$Mutator;", "Landroidx/compose/foundation/ColorUtils;", "IsEnabledMessageCompanion", "Ljava/util/concurrent/atomic/AtomicReference;", "ColorUtils", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/sync/Mutex;", "IsEnabledMessage", "Mutator"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MutatorMutex {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final AtomicReference<Mutator> ColorUtils = new AtomicReference<>(null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Mutex IsEnabledMessage = MutexKt.IsEnabledMessageCompanion();

    public static final /* synthetic */ void FlutterError(MutatorMutex mutatorMutex, Mutator mutator) {
        Mutator mutator2;
        do {
            mutator2 = mutatorMutex.ColorUtils.get();
            if (mutator2 != null && mutator.ColorUtils.compareTo(mutator2.ColorUtils) < 0) {
                throw new CancellationException("Current mutation had a higher priority");
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(mutatorMutex.ColorUtils, mutator2, mutator));
        if (mutator2 != null) {
            mutator2.FlutterError.cancel((CancellationException) new MutationInterruptedException());
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0011\u0010\r\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/foundation/MutatorMutex$Mutator;", "", "Landroidx/compose/foundation/MutatePriority;", "p0", "Lkotlinx/coroutines/Job;", "p1", "<init>", "(Landroidx/compose/foundation/MutatePriority;Lkotlinx/coroutines/Job;)V", "IsEnabledMessageCompanion", "Lkotlinx/coroutines/Job;", "FlutterError", "IsEnabledMessage", "Landroidx/compose/foundation/MutatePriority;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class Mutator {

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        final MutatePriority ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        final Job FlutterError;

        public Mutator(MutatePriority mutatePriority, Job job) {
            this.ColorUtils = mutatePriority;
            this.FlutterError = job;
        }
    }
}
