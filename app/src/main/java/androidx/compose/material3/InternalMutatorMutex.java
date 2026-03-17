package androidx.compose.material3;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import androidx.compose.foundation.MutatePriority;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tR(\u0010\u000f\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nj\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b`\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\b\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0011"}, d2 = {"Landroidx/compose/material3/InternalMutatorMutex;", "", "<init>", "()V", "Lkotlin/Function0;", "", "p0", "", "FlutterError", "(Lkotlin/jvm/functions/Function0;)Z", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/material3/InternalMutatorMutex$Mutator;", "Landroidx/compose/material3/FlutterError;", "IsEnabledMessageCompanion", "Ljava/util/concurrent/atomic/AtomicReference;", "IsEnabledMessage", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/sync/Mutex;", "Mutator"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InternalMutatorMutex {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final AtomicReference<Mutator> IsEnabledMessage = new AtomicReference<>(null);
    private final Mutex FlutterError = MutexKt.IsEnabledMessageCompanion();

    public static final /* synthetic */ void ColorUtils(InternalMutatorMutex internalMutatorMutex, Mutator mutator) {
        Mutator mutator2;
        do {
            mutator2 = internalMutatorMutex.IsEnabledMessage.get();
            if (mutator2 != null && mutator.IsEnabledMessage.compareTo(mutator2.IsEnabledMessage) < 0) {
                throw new CancellationException("Current mutation had a higher priority");
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(internalMutatorMutex.IsEnabledMessage, mutator2, mutator));
        if (mutator2 != null) {
            mutator2.IsEnabledMessageCompanion.cancel((CancellationException) null);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0011\u0010\b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/material3/InternalMutatorMutex$Mutator;", "", "Landroidx/compose/foundation/MutatePriority;", "p0", "Lkotlinx/coroutines/Job;", "p1", "<init>", "(Landroidx/compose/foundation/MutatePriority;Lkotlinx/coroutines/Job;)V", "IsEnabledMessage", "Lkotlinx/coroutines/Job;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Landroidx/compose/foundation/MutatePriority;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class Mutator {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        final MutatePriority IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        final Job IsEnabledMessageCompanion;

        public Mutator(MutatePriority mutatePriority, Job job) {
            this.IsEnabledMessage = mutatePriority;
            this.IsEnabledMessageCompanion = job;
        }
    }

    public final boolean FlutterError(Function0<Unit> p0) {
        boolean zColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(null);
        if (zColorUtilsCompanion) {
            try {
                p0.invoke();
            } finally {
                this.FlutterError.ColorUtils(null);
            }
        }
        return zColorUtilsCompanion;
    }
}
