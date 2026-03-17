package androidx.compose.runtime.snapshots;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J)\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0006\u001a\u00020\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/snapshots/StateObject;", "", "Landroidx/compose/runtime/snapshots/StateRecord;", "p0", "p1", "p2", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/snapshots/StateRecord;Landroidx/compose/runtime/snapshots/StateRecord;Landroidx/compose/runtime/snapshots/StateRecord;)Landroidx/compose/runtime/snapshots/StateRecord;", "", "FlutterError", "(Landroidx/compose/runtime/snapshots/StateRecord;)V", "()Landroidx/compose/runtime/snapshots/StateRecord;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface StateObject {

    /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.StateObject$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static StateRecord ColorUtils() {
            return null;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    StateRecord FlutterError();

    void FlutterError(StateRecord p0);

    StateRecord IsEnabledMessageCompanion(StateRecord p0, StateRecord p1, StateRecord p2);
}
