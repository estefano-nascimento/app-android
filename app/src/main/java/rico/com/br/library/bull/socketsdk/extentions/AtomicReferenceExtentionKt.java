package rico.com.br.library.bull.socketsdk.extentions;

import android.os.Build;
import java.util.List;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.UnaryOperator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a.\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0086\u0004¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/ConcurrentSkipListSet;", "", "", "p0", "", "ColorUtilsCompanion", "(Ljava/util/concurrent/atomic/AtomicReference;Ljava/util/List;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AtomicReferenceExtentionKt {
    public static final void ColorUtilsCompanion(AtomicReference<ConcurrentSkipListSet<String>> atomicReference, final List<String> list) {
        Intrinsics.checkNotNullParameter(atomicReference, "");
        Intrinsics.checkNotNullParameter(list, "");
        if (Build.VERSION.SDK_INT < 24) {
            synchronized (atomicReference) {
                ConcurrentSkipListSet<String> concurrentSkipListSet = atomicReference.get();
                Intrinsics.checkNotNullExpressionValue(concurrentSkipListSet, "");
                atomicReference.set(new ConcurrentSkipListSet<>(CollectionsKt.union(concurrentSkipListSet, list)));
                Unit unit = Unit.INSTANCE;
            }
            return;
        }
        atomicReference.getAndUpdate(new UnaryOperator() { // from class: rico.com.br.library.bull.socketsdk.extentions.AtomicReferenceExtentionKt$$ExternalSyntheticLambda1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return AtomicReferenceExtentionKt.IsEnabledMessage(list, (ConcurrentSkipListSet) obj);
            }
        });
    }

    public static /* synthetic */ ConcurrentSkipListSet IsEnabledMessage(List list, ConcurrentSkipListSet concurrentSkipListSet) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNull(concurrentSkipListSet);
        return new ConcurrentSkipListSet(CollectionsKt.union(concurrentSkipListSet, list));
    }
}
