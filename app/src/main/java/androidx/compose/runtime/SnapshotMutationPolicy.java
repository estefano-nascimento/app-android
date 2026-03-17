package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\t\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u0000H&¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/SnapshotMutationPolicy;", "T", "", "p0", "p1", "", "ColorUtilsCompanion", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "p2", "ToggleMessageCompanion", "()Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface SnapshotMutationPolicy<T> {

    /* JADX INFO: renamed from: androidx.compose.runtime.SnapshotMutationPolicy$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static Object IsEnabledMessage() {
            return null;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    boolean ColorUtilsCompanion(T p0, T p1);

    T ToggleMessageCompanion();
}
