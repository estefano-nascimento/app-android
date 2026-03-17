package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.snapshots.Snapshot;
import java.util.Collection;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u0000 -2\u00020\u0001:\u0001-B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0010¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0000H\u0010¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0000H ¢\u0006\u0004\b\u000e\u0010\nJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0000H ¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\bH ¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0011H ¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\bH\u0010¢\u0006\u0004\b\u0015\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0000H\u0010¢\u0006\u0004\b\u000b\u0010\u0016J%\u0010\u000b\u001a\u00020\u00002\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b\u0018\u00010\u0017H&¢\u0006\u0004\b\u000b\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u000e\u001a\u00020\u001b8\u0001@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR*\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0017@QX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u001e\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b\u000f\u0010 R\"\u0010\u000f\u001a\u00020\u00048\u0011@\u0011X\u0091\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b\u000f\u0010$R\u0016\u0010\u0010\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001eR\"\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b\u0018\u00010\u00178!X \u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020\u001b8'X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R$\u0010%\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028Q@QX\u0090\u000e¢\u0006\f\u001a\u0004\b*\u0010\u001a\"\u0004\b\u0012\u0010 R\"\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b\u0018\u00010\u00178!X \u0004¢\u0006\u0006\u001a\u0004\b+\u0010&\u0082\u0001\u0004./01"}, d2 = {"Landroidx/compose/runtime/snapshots/Snapshot;", "", "", "p0", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "p1", "<init>", "(ILandroidx/compose/runtime/snapshots/SnapshotIdSet;)V", "", "ToggleMessage", "()V", "ColorUtilsCompanion", "_CREATION", "()Landroidx/compose/runtime/snapshots/Snapshot;", "IsEnabledMessage", "FlutterError", "ColorUtils", "Landroidx/compose/runtime/snapshots/StateObject;", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/snapshots/StateObject;)V", "_BOUNDARY", "WakelockPlusApiCompanionExternalSyntheticLambda1", "(Landroidx/compose/runtime/snapshots/Snapshot;)V", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/Snapshot;", "ICustomTabsCallbackDefault", "()I", "", "WakelockPlusApiCompanion", "Z", "I", "WakelockPlusApiCompanionExternalSyntheticLambda0", "(I)V", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "CoroutineDebuggingKt", "()Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "(Landroidx/compose/runtime/snapshots/SnapshotIdSet;)V", "WakelockPlusApi", "()Lkotlin/jvm/functions/Function1;", "WakelockPlusApiCompanioncodec2", "()Z", "ToggleMessageCompanion", "ArtificialStackFrames", "WakelockPlusApiCodec", "Messages_gKt", "Companion", "Landroidx/compose/runtime/snapshots/MutableSnapshot;", "Landroidx/compose/runtime/snapshots/NestedReadonlySnapshot;", "Landroidx/compose/runtime/snapshots/ReadonlySnapshot;", "Landroidx/compose/runtime/snapshots/TransparentObserverSnapshot;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class Snapshot {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private SnapshotIdSet FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    boolean IsEnabledMessage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int ColorUtilsCompanion = 8;

    public int ArtificialStackFrames() {
        return 0;
    }

    public abstract void ColorUtils();

    public abstract Snapshot ColorUtilsCompanion(Function1<Object, Unit> p0);

    public abstract void FlutterError();

    public abstract void IsEnabledMessage();

    public abstract void IsEnabledMessageCompanion(StateObject p0);

    public abstract Function1<Object, Unit> WakelockPlusApi();

    public abstract Function1<Object, Unit> WakelockPlusApiCodec();

    public abstract boolean WakelockPlusApiCompanioncodec2();

    private Snapshot(int i, SnapshotIdSet snapshotIdSet) {
        this.FlutterError = snapshotIdSet;
        this.ColorUtilsCompanion = i;
        this.ColorUtils = i != 0 ? SnapshotKt.ColorUtils(i, getFlutterError()) : -1;
    }

    public void IsEnabledMessageCompanion(int i) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot".toString());
    }

    public final Snapshot _CREATION() {
        Snapshot snapshot = (Snapshot) SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError();
        SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage(this);
        return snapshot;
    }

    public static void ColorUtilsCompanion(Snapshot p0) {
        SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage(p0);
    }

    public void ToggleMessage() {
        SnapshotKt.ToggleMessage = SnapshotKt.ToggleMessage.FlutterError(getColorUtilsCompanion());
    }

    public void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = this.ColorUtils;
        if (i >= 0) {
            SnapshotKt.FlutterError(i);
            this.ColorUtils = -1;
        }
    }

    public final void _BOUNDARY() {
        int i = this.ColorUtils;
        if (i >= 0) {
            SnapshotKt.FlutterError(i);
            this.ColorUtils = -1;
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003JM\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r¢\u0006\u0004\b\u0005\u0010\u000fJ-\u0010\u0013\u001a\u00020\u00122\u001e\u0010\u000b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0011\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0010¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\b\u001a\u00020\u00122\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\n¢\u0006\u0004\b\b\u0010\u0015J\r\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0003J9\u0010\b\u001a\u00020\u00162\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n¢\u0006\u0004\b\b\u0010\u0017J#\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u0018R\u0011\u0010\b\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0006"}, d2 = {"Landroidx/compose/runtime/snapshots/Snapshot$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/snapshots/Snapshot;", "FlutterError", "()Landroidx/compose/runtime/snapshots/Snapshot;", "", "ColorUtilsCompanion", "T", "Lkotlin/Function1;", "p0", "p1", "Lkotlin/Function0;", "p2", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lkotlin/Function2;", "", "Landroidx/compose/runtime/snapshots/ObserverHandle;", "ColorUtils", "(Lkotlin/jvm/functions/Function2;)Landroidx/compose/runtime/snapshots/ObserverHandle;", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/ObserverHandle;", "Landroidx/compose/runtime/snapshots/MutableSnapshot;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/MutableSnapshot;", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/Snapshot;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static Snapshot IsEnabledMessageCompanion() {
            return SnapshotKt.WakelockPlusApiCompanioncodec2();
        }

        public static Snapshot FlutterError(Function1<Object, Unit> p0) {
            return SnapshotKt.WakelockPlusApiCompanioncodec2().ColorUtilsCompanion(p0);
        }

        public static MutableSnapshot ColorUtilsCompanion(Function1<Object, Unit> p0, Function1<Object, Unit> p1) {
            MutableSnapshot mutableSnapshotIsEnabledMessageCompanion;
            Snapshot snapshotWakelockPlusApiCompanioncodec2 = SnapshotKt.WakelockPlusApiCompanioncodec2();
            MutableSnapshot mutableSnapshot = snapshotWakelockPlusApiCompanioncodec2 instanceof MutableSnapshot ? (MutableSnapshot) snapshotWakelockPlusApiCompanioncodec2 : null;
            if (mutableSnapshot == null || (mutableSnapshotIsEnabledMessageCompanion = mutableSnapshot.IsEnabledMessageCompanion(p0, p1)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot".toString());
            }
            return mutableSnapshotIsEnabledMessageCompanion;
        }

        public static <T> T FlutterError(Function1<Object, Unit> function1, Function0<? extends T> function0) {
            TransparentObserverMutableSnapshot transparentObserverMutableSnapshot;
            if (function1 == null) {
                return function0.invoke();
            }
            Snapshot snapshot = (Snapshot) SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError();
            if (snapshot == null || (snapshot instanceof MutableSnapshot)) {
                transparentObserverMutableSnapshot = new TransparentObserverMutableSnapshot(snapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshot : null, function1, null, true, false);
            } else {
                if (function1 == null) {
                    return function0.invoke();
                }
                transparentObserverMutableSnapshot = snapshot.ColorUtilsCompanion(function1);
            }
            try {
                Snapshot snapshot_CREATION = transparentObserverMutableSnapshot._CREATION();
                try {
                    return function0.invoke();
                } finally {
                    Snapshot.ColorUtilsCompanion(snapshot_CREATION);
                }
            } finally {
                transparentObserverMutableSnapshot.ColorUtilsCompanion();
            }
        }

        public static Snapshot FlutterError() {
            return SnapshotKt.ColorUtils((Snapshot) SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(), (Function1<Object, Unit>) null, false);
        }

        public static ObserverHandle ColorUtils(final Function2<? super Set<? extends Object>, ? super Snapshot, Unit> p0) {
            SnapshotKt.IsEnabledMessage((Function1<? super SnapshotIdSet, ? extends Object>) SnapshotKt.ColorUtils);
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                SnapshotKt.ColorUtilsCompanion = CollectionsKt.plus((Collection<? extends Function2<? super Set<? extends Object>, ? super Snapshot, Unit>>) SnapshotKt.ColorUtilsCompanion, p0);
                Unit unit = Unit.INSTANCE;
            }
            return new ObserverHandle() { // from class: androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0
                @Override // androidx.compose.runtime.snapshots.ObserverHandle
                public final void IsEnabledMessageCompanion() {
                    Snapshot.Companion.IsEnabledMessage(p0);
                }
            };
        }

        public static void ColorUtilsCompanion() {
            SnapshotKt.WakelockPlusApiCompanioncodec2().ColorUtils();
        }

        public static ObserverHandle ColorUtilsCompanion(final Function1<Object, Unit> p0) {
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                SnapshotKt.FlutterError = CollectionsKt.plus((Collection<? extends Function1<Object, Unit>>) SnapshotKt.FlutterError, p0);
                Unit unit = Unit.INSTANCE;
            }
            SnapshotKt.IsEnabledMessage(SnapshotKt$advanceGlobalSnapshot$3.ColorUtils);
            return new ObserverHandle() { // from class: androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda1
                @Override // androidx.compose.runtime.snapshots.ObserverHandle
                public final void IsEnabledMessageCompanion() {
                    Snapshot.Companion.ColorUtils(p0);
                }
            };
        }

        public static void ColorUtils() {
            boolean z;
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                IdentityArraySet<StateObject> identityArraySetWakelockPlusApiCompanion = ((GlobalSnapshot) SnapshotKt.IsEnabledMessageCompanion.get()).WakelockPlusApiCompanion();
                z = false;
                if (identityArraySetWakelockPlusApiCompanion != null) {
                    if (identityArraySetWakelockPlusApiCompanion.getColorUtils() > 0) {
                        z = true;
                    }
                }
            }
            if (z) {
                SnapshotKt.IsEnabledMessage(SnapshotKt$advanceGlobalSnapshot$3.ColorUtils);
            }
        }

        public static /* synthetic */ void IsEnabledMessage(Function2 function2) {
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                SnapshotKt.ColorUtilsCompanion = CollectionsKt.minus(SnapshotKt.ColorUtilsCompanion, function2);
                Unit unit = Unit.INSTANCE;
            }
        }

        public static /* synthetic */ void ColorUtils(Function1 function1) {
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                SnapshotKt.FlutterError = CollectionsKt.minus(SnapshotKt.FlutterError, function1);
                Unit unit = Unit.INSTANCE;
            }
            SnapshotKt.IsEnabledMessage(SnapshotKt$advanceGlobalSnapshot$3.ColorUtils);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public void ColorUtilsCompanion() {
        this.IsEnabledMessage = true;
        synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
            int i = this.ColorUtils;
            if (i >= 0) {
                SnapshotKt.FlutterError(i);
                this.ColorUtils = -1;
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final int ICustomTabsCallbackDefault() {
        int i = this.ColorUtils;
        this.ColorUtils = -1;
        return i;
    }

    public void FlutterError(SnapshotIdSet snapshotIdSet) {
        this.FlutterError = snapshotIdSet;
    }

    public void FlutterError(int i) {
        this.ColorUtilsCompanion = i;
    }

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from getter */
    public SnapshotIdSet getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from getter */
    public int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public /* synthetic */ Snapshot(int i, SnapshotIdSet snapshotIdSet, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, snapshotIdSet);
    }
}
