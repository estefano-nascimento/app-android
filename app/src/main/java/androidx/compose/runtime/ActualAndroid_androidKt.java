package androidx.compose.runtime;

import android.os.Looper;
import androidx.compose.runtime.snapshots.SnapshotMutableState;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0007\u0010\u000b\u001a1\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\u0004\b\u0000\u0010\f2\u0006\u0010\u0001\u001a\u00028\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0007\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0007\u0010\u0015\"\u0015\u0010\u0017\u001a\u00020\u00168FX\u0086\u0084\u0002¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\"\u001a\u0010\u0007\u001a\u00020\t8\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u0017\u0010\u001a*\f\b\u0000\u0010\u001c\"\u00020\u001b2\u00020\u001b"}, d2 = {"", "p0", "Landroidx/compose/runtime/MutableFloatState;", "IsEnabledMessage", "(F)Landroidx/compose/runtime/MutableFloatState;", "", "Landroidx/compose/runtime/MutableIntState;", "IsEnabledMessageCompanion", "(I)Landroidx/compose/runtime/MutableIntState;", "", "Landroidx/compose/runtime/MutableLongState;", "(J)Landroidx/compose/runtime/MutableLongState;", "T", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "p1", "Landroidx/compose/runtime/snapshots/SnapshotMutableState;", "ColorUtilsCompanion", "(Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;)Landroidx/compose/runtime/snapshots/SnapshotMutableState;", "", "", "", "()V", "Landroidx/compose/runtime/MonotonicFrameClock;", "ColorUtils", "Lkotlin/Lazy;", "J", "()J", "Landroidx/annotation/CheckResult;", "CheckResult"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ActualAndroid_androidKt {
    private static final Lazy ColorUtils = LazyKt.lazy(new Function0<MonotonicFrameClock>() { // from class: androidx.compose.runtime.ActualAndroid_androidKt$DefaultMonotonicFrameClock$2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final MonotonicFrameClock invoke() {
            return Looper.getMainLooper() != null ? DefaultChoreographerFrameClock.INSTANCE : SdkStubsFallbackFrameClock.INSTANCE;
        }
    });
    private static final long IsEnabledMessage;

    public static final void IsEnabledMessageCompanion() {
    }

    static {
        long id;
        try {
            id = Looper.getMainLooper().getThread().getId();
        } catch (Exception unused) {
            id = -1;
        }
        IsEnabledMessage = id;
    }

    public static final <T> SnapshotMutableState<T> ColorUtilsCompanion(T t, SnapshotMutationPolicy<T> snapshotMutationPolicy) {
        return new ParcelableSnapshotMutableState(t, snapshotMutationPolicy);
    }

    public static final MutableIntState IsEnabledMessageCompanion(int i) {
        return new ParcelableSnapshotMutableIntState(i);
    }

    public static final MutableLongState IsEnabledMessageCompanion(long j) {
        return new ParcelableSnapshotMutableLongState(j);
    }

    public static final MutableFloatState IsEnabledMessage(float f) {
        return new ParcelableSnapshotMutableFloatState(f);
    }

    public static final long ColorUtils() {
        return IsEnabledMessage;
    }
}
