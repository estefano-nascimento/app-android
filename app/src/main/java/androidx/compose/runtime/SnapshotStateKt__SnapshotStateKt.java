package androidx.compose.runtime;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a-\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\"\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\t¢\u0006\u0004\b\u000b\u0010\f\u001a1\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r¢\u0006\u0004\b\u0006\u0010\u0010\u001a!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0012"}, d2 = {"T", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "FlutterError", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "", "p0", "IsEnabledMessageCompanion", "([Ljava/lang/Object;)Landroidx/compose/runtime/snapshots/SnapshotStateList;", "K", "V", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "IsEnabledMessage", "()Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "p1", "Landroidx/compose/runtime/MutableState;", "(Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;)Landroidx/compose/runtime/MutableState;", "Landroidx/compose/runtime/State;", "(Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;"}, k = 5, mv = {1, 8, 0}, xi = 48, xs = "androidx/compose/runtime/SnapshotStateKt")
public final /* synthetic */ class SnapshotStateKt__SnapshotStateKt {
    public static /* synthetic */ MutableState IsEnabledMessageCompanion$default(Object obj, SnapshotMutationPolicy snapshotMutationPolicy, int i, Object obj2) {
        if ((i & 2) != 0) {
            snapshotMutationPolicy = SnapshotStateKt.WakelockPlusApiCompanion();
        }
        return SnapshotStateKt.IsEnabledMessageCompanion(obj, (SnapshotMutationPolicy<Object>) snapshotMutationPolicy);
    }

    public static final <T> MutableState<T> IsEnabledMessageCompanion(T t, SnapshotMutationPolicy<T> snapshotMutationPolicy) {
        return ActualAndroid_androidKt.ColorUtilsCompanion(t, snapshotMutationPolicy);
    }

    public static final <T> SnapshotStateList<T> FlutterError() {
        return new SnapshotStateList<>();
    }

    public static final <T> SnapshotStateList<T> IsEnabledMessageCompanion(T... tArr) {
        SnapshotStateList<T> snapshotStateList = new SnapshotStateList<>();
        snapshotStateList.addAll(ArraysKt.toList(tArr));
        return snapshotStateList;
    }

    public static final <K, V> SnapshotStateMap<K, V> IsEnabledMessage() {
        return new SnapshotStateMap<>();
    }

    public static final <T> State<T> IsEnabledMessageCompanion(T t, Composer composer, int i) {
        composer.IsEnabledMessage(-1058319986);
        composer.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = IsEnabledMessageCompanion$default(t, null, 2, null);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        MutableState mutableState = (MutableState) objICustomTabsCallback_Parcel;
        mutableState.IsEnabledMessage(t);
        composer.Messages_gKt();
        return mutableState;
    }
}
