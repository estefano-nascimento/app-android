package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.StateObject;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableList;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\f\n\u0002\u0010)\n\u0002\b\u0003\n\u0002\u0010+\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\u00060\u0004j\u0002`\u0005:\u00018B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\n\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000fJ%\u0010\u0011\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0011\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0007J\u0018\u0010\u0015\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u000bJ\u001d\u0010\u0016\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0013J\u0018\u0010\u0017\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\f2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b \u0010\u001aJ\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0016¢\u0006\u0004\b\"\u0010#J\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!2\u0006\u0010\b\u001a\u00020\fH\u0016¢\u0006\u0004\b\"\u0010$J)\u0010&\u001a\u00020\t2\u0018\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\t0%H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b+\u0010\u000bJ\u001d\u0010,\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0016¢\u0006\u0004\b,\u0010\u0013J\u0017\u0010-\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\fH\u0016¢\u0006\u0004\b-\u0010\u0018J\u001d\u0010.\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0016¢\u0006\u0004\b.\u0010\u0013J-\u0010-\u001a\u00020\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010/\u001a\u00020\fH\u0000¢\u0006\u0004\b-\u00100J \u00101\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b1\u00102J%\u00103\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b3\u00104R$\u00107\u001a\u00020(2\u0006\u0010\b\u001a\u00020(8\u0017@RX\u0096\u000e¢\u0006\f\n\u0004\b-\u00105\u001a\u0004\b)\u00106"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateList;", "T", "Landroidx/compose/runtime/snapshots/StateObject;", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/ToggleMessage;", "<init>", "()V", "p0", "", ProductAction.ACTION_ADD, "(Ljava/lang/Object;)Z", "", "p1", "", "(ILjava/lang/Object;)V", "", "addAll", "(ILjava/util/Collection;)Z", "(Ljava/util/Collection;)Z", "clear", "contains", "containsAll", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "lastIndexOf", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "Lkotlin/Function1;", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function1;)Z", "Landroidx/compose/runtime/snapshots/StateRecord;", "FlutterError", "(Landroidx/compose/runtime/snapshots/StateRecord;)V", ProductAction.ACTION_REMOVE, "removeAll", "IsEnabledMessageCompanion", "retainAll", "p2", "(Ljava/util/Collection;II)I", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "subList", "(II)Ljava/util/List;", "Landroidx/compose/runtime/snapshots/StateRecord;", "()Landroidx/compose/runtime/snapshots/StateRecord;", "IsEnabledMessage", "StateListStateRecord"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SnapshotStateList<T> implements StateObject, List<T>, RandomAccess, KMutableList {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    StateRecord IsEnabledMessage = new StateListStateRecord(ExtensionsKt.FlutterError());

    @Override // java.util.List
    public final T remove(int i) {
        return IsEnabledMessageCompanion(i);
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038\u0001@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b\b\u0010\fR\u0016\u0010\u0010\u001a\u00020\u000e8\u0001@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0016\u0010\b\u001a\u00020\u000e8\u0001@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateList$StateListStateRecord;", "T", "Landroidx/compose/runtime/snapshots/StateRecord;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "p0", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;)V", "", "FlutterError", "(Landroidx/compose/runtime/snapshots/StateRecord;)V", "ColorUtilsCompanion", "()Landroidx/compose/runtime/snapshots/StateRecord;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "IsEnabledMessageCompanion", "", "I", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class StateListStateRecord<T> extends StateRecord {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        PersistentList<? extends T> IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        int IsEnabledMessage;

        public StateListStateRecord(PersistentList<? extends T> persistentList) {
            this.IsEnabledMessageCompanion = persistentList;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final void FlutterError(StateRecord p0) {
            synchronized (SnapshotStateListKt.IsEnabledMessageCompanion) {
                Intrinsics.checkNotNull(p0, "");
                this.IsEnabledMessageCompanion = ((StateListStateRecord) p0).IsEnabledMessageCompanion;
                this.IsEnabledMessage = ((StateListStateRecord) p0).IsEnabledMessage;
                this.FlutterError = ((StateListStateRecord) p0).FlutterError;
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final StateRecord ColorUtilsCompanion() {
            return new StateListStateRecord(this.IsEnabledMessageCompanion);
        }
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<T> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator() {
        return new StateListIterator(this, 0);
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator(int p0) {
        return new StateListIterator(this, p0);
    }

    @Override // java.util.List
    public final List<T> subList(int p0, int p1) {
        if (p0 < 0 || p0 > p1 || p1 > size()) {
            throw new IllegalArgumentException("fromIndex or toIndex are out of bounds".toString());
        }
        return new SubList(this, p0, p1);
    }

    @Override // java.util.List
    public final boolean addAll(final int p0, final Collection<? extends T> p1) {
        return ColorUtilsCompanion(new Function1<List<T>, Boolean>() { // from class: androidx.compose.runtime.snapshots.SnapshotStateList.addAll.1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(List<T> list) {
                return Boolean.valueOf(list.addAll(p0, p1));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        });
    }

    private T IsEnabledMessageCompanion(int p0) {
        int i;
        PersistentList<? extends T> persistentList;
        Snapshot snapshotIsEnabledMessageCompanion;
        boolean z;
        T t = get(p0);
        do {
            synchronized (SnapshotStateListKt.IsEnabledMessageCompanion) {
                StateRecord stateRecord = this.IsEnabledMessage;
                Intrinsics.checkNotNull(stateRecord, "");
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.FlutterError((StateListStateRecord) stateRecord);
                i = stateListStateRecord.IsEnabledMessage;
                persistentList = stateListStateRecord.IsEnabledMessageCompanion;
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(persistentList);
            PersistentList<? extends T> persistentListIsEnabledMessage = persistentList.IsEnabledMessage(p0);
            if (Intrinsics.areEqual(persistentListIsEnabledMessage, persistentList)) {
                break;
            }
            StateRecord stateRecord2 = this.IsEnabledMessage;
            Intrinsics.checkNotNull(stateRecord2, "");
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) stateRecord2;
            SnapshotKt.WakelockPlusApiCodec();
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                Snapshot.Companion companion = Snapshot.INSTANCE;
                snapshotIsEnabledMessageCompanion = Snapshot.Companion.IsEnabledMessageCompanion();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.ColorUtils(stateListStateRecord2, this, snapshotIsEnabledMessageCompanion);
                synchronized (SnapshotStateListKt.IsEnabledMessageCompanion) {
                    if (stateListStateRecord3.IsEnabledMessage == i) {
                        stateListStateRecord3.IsEnabledMessageCompanion = persistentListIsEnabledMessage;
                        z = true;
                        stateListStateRecord3.FlutterError++;
                        stateListStateRecord3.IsEnabledMessage++;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.ColorUtilsCompanion(snapshotIsEnabledMessageCompanion, this);
        } while (!z);
        return t;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(final Collection<? extends Object> p0) {
        return ColorUtilsCompanion(new Function1<List<T>, Boolean>() { // from class: androidx.compose.runtime.snapshots.SnapshotStateList.retainAll.1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(List<T> list) {
                return Boolean.valueOf(list.retainAll(p0));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        });
    }

    @Override // java.util.List
    public final T set(int p0, T p1) {
        int i;
        PersistentList<? extends T> persistentList;
        Snapshot snapshotIsEnabledMessageCompanion;
        boolean z;
        T t = get(p0);
        do {
            synchronized (SnapshotStateListKt.IsEnabledMessageCompanion) {
                StateRecord stateRecord = this.IsEnabledMessage;
                Intrinsics.checkNotNull(stateRecord, "");
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.FlutterError((StateListStateRecord) stateRecord);
                i = stateListStateRecord.IsEnabledMessage;
                persistentList = stateListStateRecord.IsEnabledMessageCompanion;
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(persistentList);
            PersistentList<? extends T> persistentListFlutterError = persistentList.FlutterError(p0, p1);
            if (Intrinsics.areEqual(persistentListFlutterError, persistentList)) {
                break;
            }
            StateRecord stateRecord2 = this.IsEnabledMessage;
            Intrinsics.checkNotNull(stateRecord2, "");
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) stateRecord2;
            SnapshotKt.WakelockPlusApiCodec();
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                Snapshot.Companion companion = Snapshot.INSTANCE;
                snapshotIsEnabledMessageCompanion = Snapshot.Companion.IsEnabledMessageCompanion();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.ColorUtils(stateListStateRecord2, this, snapshotIsEnabledMessageCompanion);
                synchronized (SnapshotStateListKt.IsEnabledMessageCompanion) {
                    if (stateListStateRecord3.IsEnabledMessage == i) {
                        stateListStateRecord3.IsEnabledMessageCompanion = persistentListFlutterError;
                        z = true;
                        stateListStateRecord3.IsEnabledMessage++;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.ColorUtilsCompanion(snapshotIsEnabledMessageCompanion, this);
        } while (!z);
        return t;
    }

    public final int IsEnabledMessageCompanion(Collection<? extends T> p0, int p1, int p2) {
        int i;
        PersistentList<? extends T> persistentList;
        Snapshot snapshotIsEnabledMessageCompanion;
        boolean z;
        int size = size();
        do {
            synchronized (SnapshotStateListKt.IsEnabledMessageCompanion) {
                StateRecord stateRecord = this.IsEnabledMessage;
                Intrinsics.checkNotNull(stateRecord, "");
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.FlutterError((StateListStateRecord) stateRecord);
                i = stateListStateRecord.IsEnabledMessage;
                persistentList = stateListStateRecord.IsEnabledMessageCompanion;
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(persistentList);
            PersistentList.Builder<? extends T> builderIsEnabledMessageCompanion = persistentList.IsEnabledMessageCompanion();
            builderIsEnabledMessageCompanion.subList(p1, p2).retainAll(p0);
            Unit unit2 = Unit.INSTANCE;
            PersistentList<? extends T> persistentListIsEnabledMessage = builderIsEnabledMessageCompanion.IsEnabledMessage();
            if (Intrinsics.areEqual(persistentListIsEnabledMessage, persistentList)) {
                break;
            }
            StateRecord stateRecord2 = this.IsEnabledMessage;
            Intrinsics.checkNotNull(stateRecord2, "");
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) stateRecord2;
            SnapshotKt.WakelockPlusApiCodec();
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                Snapshot.Companion companion = Snapshot.INSTANCE;
                snapshotIsEnabledMessageCompanion = Snapshot.Companion.IsEnabledMessageCompanion();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.ColorUtils(stateListStateRecord2, this, snapshotIsEnabledMessageCompanion);
                synchronized (SnapshotStateListKt.IsEnabledMessageCompanion) {
                    if (stateListStateRecord3.IsEnabledMessage == i) {
                        stateListStateRecord3.IsEnabledMessageCompanion = persistentListIsEnabledMessage;
                        z = true;
                        stateListStateRecord3.IsEnabledMessage++;
                        stateListStateRecord3.FlutterError++;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.ColorUtilsCompanion(snapshotIsEnabledMessageCompanion, this);
        } while (!z);
        return size - size();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(T p0) {
        int i;
        PersistentList<? extends T> persistentList;
        boolean z;
        Snapshot snapshotIsEnabledMessageCompanion;
        do {
            synchronized (SnapshotStateListKt.IsEnabledMessageCompanion) {
                StateRecord stateRecord = this.IsEnabledMessage;
                Intrinsics.checkNotNull(stateRecord, "");
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.FlutterError((StateListStateRecord) stateRecord);
                i = stateListStateRecord.IsEnabledMessage;
                persistentList = stateListStateRecord.IsEnabledMessageCompanion;
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(persistentList);
            PersistentList<? extends T> persistentListIsEnabledMessageCompanion = persistentList.IsEnabledMessageCompanion(p0);
            z = false;
            if (Intrinsics.areEqual(persistentListIsEnabledMessageCompanion, persistentList)) {
                return false;
            }
            StateRecord stateRecord2 = this.IsEnabledMessage;
            Intrinsics.checkNotNull(stateRecord2, "");
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) stateRecord2;
            SnapshotKt.WakelockPlusApiCodec();
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                Snapshot.Companion companion = Snapshot.INSTANCE;
                snapshotIsEnabledMessageCompanion = Snapshot.Companion.IsEnabledMessageCompanion();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.ColorUtils(stateListStateRecord2, this, snapshotIsEnabledMessageCompanion);
                synchronized (SnapshotStateListKt.IsEnabledMessageCompanion) {
                    if (stateListStateRecord3.IsEnabledMessage == i) {
                        stateListStateRecord3.IsEnabledMessageCompanion = persistentListIsEnabledMessageCompanion;
                        stateListStateRecord3.FlutterError++;
                        stateListStateRecord3.IsEnabledMessage++;
                        z = true;
                    }
                }
            }
            SnapshotKt.ColorUtilsCompanion(snapshotIsEnabledMessageCompanion, this);
        } while (!z);
        return true;
    }

    @Override // java.util.List
    public final void add(int p0, T p1) {
        int i;
        PersistentList<? extends T> persistentList;
        Snapshot snapshotIsEnabledMessageCompanion;
        boolean z;
        do {
            synchronized (SnapshotStateListKt.IsEnabledMessageCompanion) {
                StateRecord stateRecord = this.IsEnabledMessage;
                Intrinsics.checkNotNull(stateRecord, "");
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.FlutterError((StateListStateRecord) stateRecord);
                i = stateListStateRecord.IsEnabledMessage;
                persistentList = stateListStateRecord.IsEnabledMessageCompanion;
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(persistentList);
            PersistentList<? extends T> persistentListIsEnabledMessage = persistentList.IsEnabledMessage(p0, p1);
            if (Intrinsics.areEqual(persistentListIsEnabledMessage, persistentList)) {
                return;
            }
            StateRecord stateRecord2 = this.IsEnabledMessage;
            Intrinsics.checkNotNull(stateRecord2, "");
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) stateRecord2;
            SnapshotKt.WakelockPlusApiCodec();
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                Snapshot.Companion companion = Snapshot.INSTANCE;
                snapshotIsEnabledMessageCompanion = Snapshot.Companion.IsEnabledMessageCompanion();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.ColorUtils(stateListStateRecord2, this, snapshotIsEnabledMessageCompanion);
                synchronized (SnapshotStateListKt.IsEnabledMessageCompanion) {
                    if (stateListStateRecord3.IsEnabledMessage == i) {
                        stateListStateRecord3.IsEnabledMessageCompanion = persistentListIsEnabledMessage;
                        z = true;
                        stateListStateRecord3.FlutterError++;
                        stateListStateRecord3.IsEnabledMessage++;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.ColorUtilsCompanion(snapshotIsEnabledMessageCompanion, this);
        } while (!z);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends T> p0) {
        int i;
        PersistentList<? extends T> persistentList;
        boolean z;
        Snapshot snapshotIsEnabledMessageCompanion;
        do {
            synchronized (SnapshotStateListKt.IsEnabledMessageCompanion) {
                StateRecord stateRecord = this.IsEnabledMessage;
                Intrinsics.checkNotNull(stateRecord, "");
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.FlutterError((StateListStateRecord) stateRecord);
                i = stateListStateRecord.IsEnabledMessage;
                persistentList = stateListStateRecord.IsEnabledMessageCompanion;
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(persistentList);
            PersistentList<? extends T> persistentListIsEnabledMessageCompanion = persistentList.IsEnabledMessageCompanion((Collection<? extends Object>) p0);
            z = false;
            if (Intrinsics.areEqual(persistentListIsEnabledMessageCompanion, persistentList)) {
                return false;
            }
            StateRecord stateRecord2 = this.IsEnabledMessage;
            Intrinsics.checkNotNull(stateRecord2, "");
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) stateRecord2;
            SnapshotKt.WakelockPlusApiCodec();
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                Snapshot.Companion companion = Snapshot.INSTANCE;
                snapshotIsEnabledMessageCompanion = Snapshot.Companion.IsEnabledMessageCompanion();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.ColorUtils(stateListStateRecord2, this, snapshotIsEnabledMessageCompanion);
                synchronized (SnapshotStateListKt.IsEnabledMessageCompanion) {
                    if (stateListStateRecord3.IsEnabledMessage == i) {
                        stateListStateRecord3.IsEnabledMessageCompanion = persistentListIsEnabledMessageCompanion;
                        stateListStateRecord3.FlutterError++;
                        stateListStateRecord3.IsEnabledMessage++;
                        z = true;
                    }
                }
            }
            SnapshotKt.ColorUtilsCompanion(snapshotIsEnabledMessageCompanion, this);
        } while (!z);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object p0) {
        int i;
        PersistentList<? extends T> persistentList;
        boolean z;
        Snapshot snapshotIsEnabledMessageCompanion;
        do {
            synchronized (SnapshotStateListKt.IsEnabledMessageCompanion) {
                StateRecord stateRecord = this.IsEnabledMessage;
                Intrinsics.checkNotNull(stateRecord, "");
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.FlutterError((StateListStateRecord) stateRecord);
                i = stateListStateRecord.IsEnabledMessage;
                persistentList = stateListStateRecord.IsEnabledMessageCompanion;
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(persistentList);
            PersistentList<? extends T> persistentListIsEnabledMessage = persistentList.IsEnabledMessage(p0);
            z = false;
            if (Intrinsics.areEqual(persistentListIsEnabledMessage, persistentList)) {
                return false;
            }
            StateRecord stateRecord2 = this.IsEnabledMessage;
            Intrinsics.checkNotNull(stateRecord2, "");
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) stateRecord2;
            SnapshotKt.WakelockPlusApiCodec();
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                Snapshot.Companion companion = Snapshot.INSTANCE;
                snapshotIsEnabledMessageCompanion = Snapshot.Companion.IsEnabledMessageCompanion();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.ColorUtils(stateListStateRecord2, this, snapshotIsEnabledMessageCompanion);
                synchronized (SnapshotStateListKt.IsEnabledMessageCompanion) {
                    if (stateListStateRecord3.IsEnabledMessage == i) {
                        stateListStateRecord3.IsEnabledMessageCompanion = persistentListIsEnabledMessage;
                        stateListStateRecord3.FlutterError++;
                        stateListStateRecord3.IsEnabledMessage++;
                        z = true;
                    }
                }
            }
            SnapshotKt.ColorUtilsCompanion(snapshotIsEnabledMessageCompanion, this);
        } while (!z);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> p0) {
        int i;
        PersistentList<? extends T> persistentList;
        boolean z;
        Snapshot snapshotIsEnabledMessageCompanion;
        do {
            synchronized (SnapshotStateListKt.IsEnabledMessageCompanion) {
                StateRecord stateRecord = this.IsEnabledMessage;
                Intrinsics.checkNotNull(stateRecord, "");
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.FlutterError((StateListStateRecord) stateRecord);
                i = stateListStateRecord.IsEnabledMessage;
                persistentList = stateListStateRecord.IsEnabledMessageCompanion;
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(persistentList);
            PersistentList<? extends T> persistentListFlutterError = persistentList.FlutterError(p0);
            z = false;
            if (Intrinsics.areEqual(persistentListFlutterError, persistentList)) {
                return false;
            }
            StateRecord stateRecord2 = this.IsEnabledMessage;
            Intrinsics.checkNotNull(stateRecord2, "");
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) stateRecord2;
            SnapshotKt.WakelockPlusApiCodec();
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                Snapshot.Companion companion = Snapshot.INSTANCE;
                snapshotIsEnabledMessageCompanion = Snapshot.Companion.IsEnabledMessageCompanion();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.ColorUtils(stateListStateRecord2, this, snapshotIsEnabledMessageCompanion);
                synchronized (SnapshotStateListKt.IsEnabledMessageCompanion) {
                    if (stateListStateRecord3.IsEnabledMessage == i) {
                        stateListStateRecord3.IsEnabledMessageCompanion = persistentListFlutterError;
                        stateListStateRecord3.FlutterError++;
                        stateListStateRecord3.IsEnabledMessage++;
                        z = true;
                    }
                }
            }
            SnapshotKt.ColorUtilsCompanion(snapshotIsEnabledMessageCompanion, this);
        } while (!z);
        return true;
    }

    private final boolean ColorUtilsCompanion(Function1<? super List<T>, Boolean> p0) {
        int i;
        PersistentList<? extends T> persistentList;
        Boolean boolInvoke;
        Snapshot snapshotIsEnabledMessageCompanion;
        boolean z;
        do {
            synchronized (SnapshotStateListKt.IsEnabledMessageCompanion) {
                StateRecord stateRecord = this.IsEnabledMessage;
                Intrinsics.checkNotNull(stateRecord, "");
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.FlutterError((StateListStateRecord) stateRecord);
                i = stateListStateRecord.IsEnabledMessage;
                persistentList = stateListStateRecord.IsEnabledMessageCompanion;
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(persistentList);
            PersistentList.Builder<? extends T> builderIsEnabledMessageCompanion = persistentList.IsEnabledMessageCompanion();
            boolInvoke = p0.invoke(builderIsEnabledMessageCompanion);
            PersistentList<? extends T> persistentListIsEnabledMessage = builderIsEnabledMessageCompanion.IsEnabledMessage();
            if (Intrinsics.areEqual(persistentListIsEnabledMessage, persistentList)) {
                break;
            }
            StateRecord stateRecord2 = this.IsEnabledMessage;
            Intrinsics.checkNotNull(stateRecord2, "");
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) stateRecord2;
            SnapshotKt.WakelockPlusApiCodec();
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                Snapshot.Companion companion = Snapshot.INSTANCE;
                snapshotIsEnabledMessageCompanion = Snapshot.Companion.IsEnabledMessageCompanion();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.ColorUtils(stateListStateRecord2, this, snapshotIsEnabledMessageCompanion);
                synchronized (SnapshotStateListKt.IsEnabledMessageCompanion) {
                    if (stateListStateRecord3.IsEnabledMessage == i) {
                        stateListStateRecord3.IsEnabledMessageCompanion = persistentListIsEnabledMessage;
                        z = true;
                        stateListStateRecord3.IsEnabledMessage++;
                        stateListStateRecord3.FlutterError++;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.ColorUtilsCompanion(snapshotIsEnabledMessageCompanion, this);
        } while (!z);
        return boolInvoke.booleanValue();
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        Snapshot snapshotIsEnabledMessageCompanion;
        StateRecord stateRecord = this.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        StateListStateRecord stateListStateRecord = (StateListStateRecord) stateRecord;
        SnapshotKt.WakelockPlusApiCodec();
        synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
            Snapshot.Companion companion = Snapshot.INSTANCE;
            snapshotIsEnabledMessageCompanion = Snapshot.Companion.IsEnabledMessageCompanion();
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) SnapshotKt.ColorUtils(stateListStateRecord, this, snapshotIsEnabledMessageCompanion);
            synchronized (SnapshotStateListKt.IsEnabledMessageCompanion) {
                stateListStateRecord2.IsEnabledMessageCompanion = ExtensionsKt.FlutterError();
                stateListStateRecord2.IsEnabledMessage++;
                stateListStateRecord2.FlutterError++;
            }
        }
        SnapshotKt.ColorUtilsCompanion(snapshotIsEnabledMessageCompanion, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object p0) {
        StateRecord stateRecord = this.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        return ((StateListStateRecord) SnapshotKt.ColorUtilsCompanion((StateListStateRecord) stateRecord, this)).IsEnabledMessageCompanion.contains(p0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> p0) {
        StateRecord stateRecord = this.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        return ((StateListStateRecord) SnapshotKt.ColorUtilsCompanion((StateListStateRecord) stateRecord, this)).IsEnabledMessageCompanion.containsAll(p0);
    }

    @Override // java.util.List
    public final T get(int p0) {
        StateRecord stateRecord = this.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        return (T) ((StateListStateRecord) SnapshotKt.ColorUtilsCompanion((StateListStateRecord) stateRecord, this)).IsEnabledMessageCompanion.get(p0);
    }

    @Override // java.util.List
    public final int indexOf(Object p0) {
        StateRecord stateRecord = this.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        return ((StateListStateRecord) SnapshotKt.ColorUtilsCompanion((StateListStateRecord) stateRecord, this)).IsEnabledMessageCompanion.indexOf(p0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        StateRecord stateRecord = this.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        return ((StateListStateRecord) SnapshotKt.ColorUtilsCompanion((StateListStateRecord) stateRecord, this)).IsEnabledMessageCompanion.isEmpty();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object p0) {
        StateRecord stateRecord = this.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        return ((StateListStateRecord) SnapshotKt.ColorUtilsCompanion((StateListStateRecord) stateRecord, this)).IsEnabledMessageCompanion.lastIndexOf(p0);
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final void FlutterError(StateRecord p0) {
        p0.FlutterError = this.IsEnabledMessage;
        Intrinsics.checkNotNull(p0, "");
        this.IsEnabledMessage = (StateListStateRecord) p0;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        StateRecord stateRecord = this.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        return ((StateListStateRecord) SnapshotKt.ColorUtilsCompanion((StateListStateRecord) stateRecord, this)).IsEnabledMessageCompanion.size();
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.toArray(this, tArr);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final /* synthetic */ StateRecord IsEnabledMessageCompanion(StateRecord stateRecord, StateRecord stateRecord2, StateRecord stateRecord3) {
        return StateObject.CC.ColorUtils();
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final StateRecord getColorUtilsCompanion() {
        return this.IsEnabledMessage;
    }
}
