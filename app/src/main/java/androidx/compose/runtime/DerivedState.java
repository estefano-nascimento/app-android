package androidx.compose.runtime;

import androidx.collection.ObjectIntMap;
import androidx.compose.runtime.snapshots.StateObject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\nR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00078'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/runtime/DerivedState;", "T", "Landroidx/compose/runtime/State;", "Landroidx/compose/runtime/DerivedState$Record;", "ColorUtilsCompanion", "()Landroidx/compose/runtime/DerivedState$Record;", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "()Landroidx/compose/runtime/SnapshotMutationPolicy;", "ColorUtils", "Record"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface DerivedState<T> extends State<T> {

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002R\u0014\u0010\u0005\u001a\u00028\u00018'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/runtime/DerivedState$Record;", "T", "", "FlutterError", "()Ljava/lang/Object;", "IsEnabledMessageCompanion", "Landroidx/collection/ObjectIntMap;", "Landroidx/compose/runtime/snapshots/StateObject;", "()Landroidx/collection/ObjectIntMap;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Record<T> {
        T FlutterError();

        ObjectIntMap<StateObject> IsEnabledMessageCompanion();
    }

    Record<T> ColorUtilsCompanion();

    SnapshotMutationPolicy<T> IsEnabledMessageCompanion();
}
