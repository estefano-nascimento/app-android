package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import io.ktor.http.LinkHeader;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableListIterator;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u000bR\u0016\u0010\u001b\u001a\u00020\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001d\u001a\u00020\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001a"}, d2 = {"Landroidx/compose/runtime/snapshots/StateListIterator;", "T", "", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "p0", "", "p1", "<init>", "(Landroidx/compose/runtime/snapshots/SnapshotStateList;I)V", "", ProductAction.ACTION_ADD, "(Ljava/lang/Object;)V", "", "hasNext", "()Z", "hasPrevious", LinkHeader.Rel.Next, "()Ljava/lang/Object;", "nextIndex", "()I", "previous", "previousIndex", ProductAction.ACTION_REMOVE, "()V", "set", "ColorUtilsCompanion", "I", "IsEnabledMessage", "IsEnabledMessageCompanion", "ColorUtils", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class StateListIterator<T> implements ListIterator<T>, KMutableListIterator {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SnapshotStateList<T> FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int ColorUtils;
    private int IsEnabledMessageCompanion = -1;

    public StateListIterator(SnapshotStateList<T> snapshotStateList, int i) {
        this.FlutterError = snapshotStateList;
        this.IsEnabledMessage = i - 1;
        StateRecord stateRecord = snapshotStateList.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        this.ColorUtils = ((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord)).FlutterError;
    }

    @Override // java.util.ListIterator
    public final T previous() {
        StateRecord stateRecord = this.FlutterError.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        if (((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord)).FlutterError == this.ColorUtils) {
            SnapshotStateListKt.IsEnabledMessage(this.IsEnabledMessage, this.FlutterError.size());
            int i = this.IsEnabledMessage;
            this.IsEnabledMessageCompanion = i;
            this.IsEnabledMessage--;
            return this.FlutterError.get(i);
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.ListIterator
    public final void add(T p0) {
        StateRecord stateRecord = this.FlutterError.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        if (((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord)).FlutterError == this.ColorUtils) {
            this.FlutterError.add(this.IsEnabledMessage + 1, p0);
            this.IsEnabledMessageCompanion = -1;
            this.IsEnabledMessage++;
            StateRecord stateRecord2 = this.FlutterError.IsEnabledMessage;
            Intrinsics.checkNotNull(stateRecord2, "");
            this.ColorUtils = ((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord2)).FlutterError;
            return;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.IsEnabledMessage < this.FlutterError.size() - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final T next() {
        StateRecord stateRecord = this.FlutterError.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        if (((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord)).FlutterError == this.ColorUtils) {
            int i = this.IsEnabledMessage + 1;
            this.IsEnabledMessageCompanion = i;
            SnapshotStateListKt.IsEnabledMessage(i, this.FlutterError.size());
            T t = this.FlutterError.get(i);
            this.IsEnabledMessage = i;
            return t;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        StateRecord stateRecord = this.FlutterError.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        if (((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord)).FlutterError == this.ColorUtils) {
            this.FlutterError.remove(this.IsEnabledMessage);
            this.IsEnabledMessage--;
            this.IsEnabledMessageCompanion = -1;
            StateRecord stateRecord2 = this.FlutterError.IsEnabledMessage;
            Intrinsics.checkNotNull(stateRecord2, "");
            this.ColorUtils = ((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord2)).FlutterError;
            return;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.ListIterator
    public final void set(T p0) {
        StateRecord stateRecord = this.FlutterError.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        if (((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord)).FlutterError == this.ColorUtils) {
            int i = this.IsEnabledMessageCompanion;
            if (i < 0) {
                SnapshotStateListKt.FlutterError();
                throw new KotlinNothingValueException();
            }
            this.FlutterError.set(i, p0);
            StateRecord stateRecord2 = this.FlutterError.IsEnabledMessage;
            Intrinsics.checkNotNull(stateRecord2, "");
            this.ColorUtils = ((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord2)).FlutterError;
            return;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.IsEnabledMessage;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.IsEnabledMessage + 1;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.IsEnabledMessage >= 0;
    }
}
