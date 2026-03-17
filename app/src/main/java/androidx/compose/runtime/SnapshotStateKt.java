package androidx.compose.runtime;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"androidx/compose/runtime/SnapshotStateKt__DerivedStateKt", "androidx/compose/runtime/SnapshotStateKt__ProduceStateKt", "androidx/compose/runtime/SnapshotStateKt__SnapshotFlowKt", "androidx/compose/runtime/SnapshotStateKt__SnapshotMutationPolicyKt", "androidx/compose/runtime/SnapshotStateKt__SnapshotStateKt"}, k = 4, mv = {1, 8, 0}, xi = 48)
public final class SnapshotStateKt {
    public static final <T> SnapshotMutationPolicy<T> ColorUtils() {
        return SnapshotStateKt__SnapshotMutationPolicyKt.ColorUtils();
    }

    public static final MutableVector<DerivedStateObserver> ColorUtilsCompanion() {
        return SnapshotStateKt__DerivedStateKt.ColorUtilsCompanion();
    }

    public static final <T> Flow<T> ColorUtilsCompanion(Function0<? extends T> function0) {
        return SnapshotStateKt__SnapshotFlowKt.ColorUtilsCompanion(function0);
    }

    public static final <T> State<T> FlutterError(T t, Function2<? super ProduceStateScope<T>, ? super Continuation<? super Unit>, ? extends Object> function2, Composer composer, int i) {
        return SnapshotStateKt__ProduceStateKt.FlutterError(t, function2, composer, i);
    }

    public static final <T> SnapshotStateList<T> FlutterError() {
        return SnapshotStateKt__SnapshotStateKt.FlutterError();
    }

    public static final <K, V> SnapshotStateMap<K, V> IsEnabledMessage() {
        return SnapshotStateKt__SnapshotStateKt.IsEnabledMessage();
    }

    public static final <T> MutableState<T> IsEnabledMessageCompanion(T t, SnapshotMutationPolicy<T> snapshotMutationPolicy) {
        return SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion(t, snapshotMutationPolicy);
    }

    public static final <T> SnapshotMutationPolicy<T> IsEnabledMessageCompanion() {
        return SnapshotStateKt__SnapshotMutationPolicyKt.IsEnabledMessageCompanion();
    }

    public static final <T> State<T> IsEnabledMessageCompanion(SnapshotMutationPolicy<T> snapshotMutationPolicy, Function0<? extends T> function0) {
        return SnapshotStateKt__DerivedStateKt.IsEnabledMessageCompanion(snapshotMutationPolicy, function0);
    }

    public static final <T> State<T> IsEnabledMessageCompanion(T t, Composer composer, int i) {
        return SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion(t, composer, i);
    }

    public static final <T> State<T> IsEnabledMessageCompanion(Function0<? extends T> function0) {
        return SnapshotStateKt__DerivedStateKt.IsEnabledMessageCompanion(function0);
    }

    public static final <T> SnapshotStateList<T> IsEnabledMessageCompanion(T... tArr) {
        return SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion(tArr);
    }

    public static final <T> SnapshotMutationPolicy<T> WakelockPlusApiCompanion() {
        return SnapshotStateKt__SnapshotMutationPolicyKt.WakelockPlusApiCompanion();
    }
}
