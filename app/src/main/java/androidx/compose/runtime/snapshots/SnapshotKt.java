package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.AtomicInt;
import androidx.compose.runtime.SnapshotThreadLocal;
import androidx.compose.runtime.WeakReference;
import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotIdSet;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.firebase.messaging.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\n\u001a\b\u0010)\u001a\u00020\bH\u0002\u001a6\u0010)\u001a\u0002H*\"\u0004\b\u0000\u0010*2!\u0010+\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u0002H*0\u000fH\u0002¢\u0006\u0002\u0010,\u001a\b\u0010-\u001a\u00020\bH\u0002\u001a4\u0010.\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\b\b\u0002\u00101\u001a\u000202H\u0002\u001a\u001f\u00103\u001a\u0002H*\"\b\b\u0000\u0010**\u0002042\u0006\u00105\u001a\u0002H*H\u0001¢\u0006\u0002\u00106\u001a'\u00103\u001a\u0002H*\"\b\b\u0000\u0010**\u0002042\u0006\u00105\u001a\u0002H*2\u0006\u00107\u001a\u00020\u0007H\u0001¢\u0006\u0002\u00108\u001a\b\u00109\u001a\u00020\u0007H\u0000\u001aL\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0014\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0014\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\b\b\u0002\u0010<\u001a\u000202H\u0002\u001aB\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0014\u0010>\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0014\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fH\u0002\u001a\u0018\u0010?\u001a\u00020\b2\u0006\u00107\u001a\u00020\u00072\u0006\u0010@\u001a\u00020\u0016H\u0001\u001a.\u0010A\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000204\u0018\u00010B2\u0006\u00109\u001a\u00020C2\u0006\u0010D\u001a\u00020C2\u0006\u0010E\u001a\u00020\u0010H\u0002\u001a\u0010\u0010F\u001a\u0002022\u0006\u0010@\u001a\u00020\u0016H\u0002\u001a\u0010\u0010G\u001a\u00020\b2\u0006\u0010@\u001a\u00020\u0016H\u0002\u001a\b\u0010H\u001a\u00020IH\u0002\u001a1\u0010J\u001a\u0004\u0018\u0001H*\"\b\b\u0000\u0010**\u0002042\u0006\u00105\u001a\u0002H*2\u0006\u0010K\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0002\u0010L\u001a\u0010\u0010M\u001a\u00020\b2\u0006\u0010N\u001a\u00020\u0001H\u0000\u001a\b\u0010O\u001a\u00020IH\u0002\u001a\"\u0010P\u001a\u0002H*\"\u0004\b\u0000\u0010*2\f\u0010+\u001a\b\u0012\u0004\u0012\u0002H*0QH\u0081\b¢\u0006\u0002\u0010R\u001a>\u0010S\u001a\u0002H*\"\u0004\b\u0000\u0010*2\u0006\u0010T\u001a\u00020\u00072!\u0010+\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u0002H*0\u000fH\u0002¢\u0006\u0002\u0010U\u001a:\u0010V\u001a\u0002H*\"\b\b\u0000\u0010**\u00020\u00072!\u0010+\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u0002H*0\u000fH\u0002¢\u0006\u0002\u0010W\u001a\u0018\u0010X\u001a\u00020\u00012\u0006\u0010K\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0010H\u0000\u001a\u0012\u0010Y\u001a\u0004\u0018\u0001042\u0006\u0010@\u001a\u00020\u0016H\u0002\u001a \u0010Z\u001a\u0002022\u0006\u0010[\u001a\u0002042\u0006\u00107\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0010H\u0002\u001a \u0010Z\u001a\u0002022\u0006\u00109\u001a\u00020\u00012\u0006\u0010\\\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0010H\u0002\u001a\u0010\u0010]\u001a\u00020\b2\u0006\u00107\u001a\u00020\u0007H\u0002\u001a\u001c\u0010^\u001a\u00020\u0010*\u00020\u00102\u0006\u0010_\u001a\u00020\u00012\u0006\u0010`\u001a\u00020\u0001H\u0000\u001a!\u0010a\u001a\u000204*\u0002042\u0012\u0010b\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u0002020\u000fH\u0082\b\u001a#\u0010c\u001a\u0002H*\"\b\b\u0000\u0010**\u000204*\u0002H*2\u0006\u0010@\u001a\u00020\u0016H\u0000¢\u0006\u0002\u0010d\u001a+\u0010e\u001a\u0002H*\"\b\b\u0000\u0010**\u000204*\u0002H*2\u0006\u0010@\u001a\u00020\u00162\u0006\u00107\u001a\u00020\u0007H\u0000¢\u0006\u0002\u0010f\u001a+\u0010g\u001a\u0002H*\"\b\b\u0000\u0010**\u000204*\u0002H*2\u0006\u0010@\u001a\u00020\u00162\u0006\u00107\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010f\u001aK\u0010h\u001a\u0002Hi\"\b\b\u0000\u0010**\u000204\"\u0004\b\u0001\u0010i*\u0002H*2\u0006\u0010@\u001a\u00020\u00162\u0006\u0010j\u001a\u0002H*2\u0017\u0010+\u001a\u0013\u0012\u0004\u0012\u0002H*\u0012\u0004\u0012\u0002Hi0\u000f¢\u0006\u0002\bkH\u0080\b¢\u0006\u0002\u0010l\u001a3\u0010m\u001a\u0002H*\"\b\b\u0000\u0010**\u000204*\u0002H*2\u0006\u0010@\u001a\u00020\u00162\u0006\u00107\u001a\u00020\u00072\u0006\u0010j\u001a\u0002H*H\u0000¢\u0006\u0002\u0010n\u001a!\u0010J\u001a\u0002H*\"\b\b\u0000\u0010**\u000204*\u0002H*2\u0006\u0010@\u001a\u00020\u0016¢\u0006\u0002\u0010d\u001a)\u0010J\u001a\u0002H*\"\b\b\u0000\u0010**\u000204*\u0002H*2\u0006\u0010@\u001a\u00020\u00162\u0006\u00107\u001a\u00020\u0007¢\u0006\u0002\u0010f\u001aE\u0010o\u001a\u0002Hi\"\b\b\u0000\u0010**\u000204\"\u0004\b\u0001\u0010i*\u0002H*2!\u0010+\u001a\u001d\u0012\u0013\u0012\u0011H*¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(5\u0012\u0004\u0012\u0002Hi0\u000fH\u0086\b¢\u0006\u0002\u0010p\u001aC\u0010q\u001a\u0002Hi\"\b\b\u0000\u0010**\u000204\"\u0004\b\u0001\u0010i*\u0002H*2\u0006\u0010@\u001a\u00020\u00162\u0017\u0010+\u001a\u0013\u0012\u0004\u0012\u0002H*\u0012\u0004\u0012\u0002Hi0\u000f¢\u0006\u0002\bkH\u0086\b¢\u0006\u0002\u0010r\u001aK\u0010q\u001a\u0002Hi\"\b\b\u0000\u0010**\u000204\"\u0004\b\u0001\u0010i*\u0002H*2\u0006\u0010@\u001a\u00020\u00162\u0006\u00107\u001a\u00020\u00072\u0017\u0010+\u001a\u0013\u0012\u0004\u0012\u0002H*\u0012\u0004\u0012\u0002Hi0\u000f¢\u0006\u0002\bkH\u0086\b¢\u0006\u0002\u0010s\u001a+\u0010t\u001a\u0002H*\"\b\b\u0000\u0010**\u000204*\u0002H*2\u0006\u0010@\u001a\u00020\u00162\u0006\u00107\u001a\u00020\u0007H\u0001¢\u0006\u0002\u0010f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\",\u0010\u0002\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00040\u0003X\u0082\u000e¢\u0006\u0002\n\u0000\".\u0010\t\u001a\"\u0012\f\u0012\n \f*\u0004\u0018\u00010\u000b0\u000b0\nj\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u000b0\u000b`\rX\u0082\u0004¢\u0006\u0002\n\u0000\")\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\b0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000\" \u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000f0\u0003X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001c\u0010\u0018\u001a\u00020\u00068\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u000e\u0010\u001d\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u000e\u0010\u001e\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000\"\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000\"\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001c\u0010#\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010&\"\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070(X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006u"}, d2 = {"INVALID_SNAPSHOT", "", "applyObservers", "", "Lkotlin/Function2;", "", "", "Landroidx/compose/runtime/snapshots/Snapshot;", "", "currentGlobalSnapshot", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/runtime/snapshots/GlobalSnapshot;", "kotlin.jvm.PlatformType", "Landroidx/compose/runtime/AtomicReference;", "emptyLambda", "Lkotlin/Function1;", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "Lkotlin/ParameterName;", "name", "invalid", "extraStateObjects", "Landroidx/compose/runtime/snapshots/SnapshotWeakSet;", "Landroidx/compose/runtime/snapshots/StateObject;", "globalWriteObservers", "lock", "getLock$annotations", "()V", "getLock", "()Ljava/lang/Object;", "nextSnapshotId", "openSnapshots", "pendingApplyObserverCount", "Landroidx/compose/runtime/AtomicInt;", "pinningTable", "Landroidx/compose/runtime/snapshots/SnapshotDoubleIndexHeap;", "snapshotInitializer", "getSnapshotInitializer$annotations", "getSnapshotInitializer", "()Landroidx/compose/runtime/snapshots/Snapshot;", "threadSnapshot", "Landroidx/compose/runtime/SnapshotThreadLocal;", "advanceGlobalSnapshot", "T", "block", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "checkAndOverwriteUnusedRecordsLocked", "createTransparentSnapshotWithNoParentReadObserver", "previousSnapshot", "readObserver", "ownsPreviousSnapshot", "", "current", "Landroidx/compose/runtime/snapshots/StateRecord;", "r", "(Landroidx/compose/runtime/snapshots/StateRecord;)Landroidx/compose/runtime/snapshots/StateRecord;", "snapshot", "(Landroidx/compose/runtime/snapshots/StateRecord;Landroidx/compose/runtime/snapshots/Snapshot;)Landroidx/compose/runtime/snapshots/StateRecord;", "currentSnapshot", "mergedReadObserver", "parentObserver", "mergeReadObserver", "mergedWriteObserver", "writeObserver", "notifyWrite", "state", "optimisticMerges", "", "Landroidx/compose/runtime/snapshots/MutableSnapshot;", "applyingSnapshot", "invalidSnapshots", "overwriteUnusedRecordsLocked", "processForUnusedRecordsLocked", "readError", "", "readable", "id", "(Landroidx/compose/runtime/snapshots/StateRecord;ILandroidx/compose/runtime/snapshots/SnapshotIdSet;)Landroidx/compose/runtime/snapshots/StateRecord;", "releasePinningLocked", "handle", "reportReadonlySnapshotWrite", "sync", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "takeNewGlobalSnapshot", "previousGlobalSnapshot", "(Landroidx/compose/runtime/snapshots/Snapshot;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "takeNewSnapshot", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/Snapshot;", "trackPinning", "usedLocked", "valid", "data", "candidateSnapshot", "validateOpen", "addRange", Constants.MessagePayloadKeys.FROM, "until", "findYoungestOr", "predicate", "newOverwritableRecordLocked", "(Landroidx/compose/runtime/snapshots/StateRecord;Landroidx/compose/runtime/snapshots/StateObject;)Landroidx/compose/runtime/snapshots/StateRecord;", "newWritableRecord", "(Landroidx/compose/runtime/snapshots/StateRecord;Landroidx/compose/runtime/snapshots/StateObject;Landroidx/compose/runtime/snapshots/Snapshot;)Landroidx/compose/runtime/snapshots/StateRecord;", "newWritableRecordLocked", "overwritable", CoreConstants.Wrapper.Type.REACT_NATIVE, "candidate", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/runtime/snapshots/StateRecord;Landroidx/compose/runtime/snapshots/StateObject;Landroidx/compose/runtime/snapshots/StateRecord;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "overwritableRecord", "(Landroidx/compose/runtime/snapshots/StateRecord;Landroidx/compose/runtime/snapshots/StateObject;Landroidx/compose/runtime/snapshots/Snapshot;Landroidx/compose/runtime/snapshots/StateRecord;)Landroidx/compose/runtime/snapshots/StateRecord;", "withCurrent", "(Landroidx/compose/runtime/snapshots/StateRecord;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "writable", "(Landroidx/compose/runtime/snapshots/StateRecord;Landroidx/compose/runtime/snapshots/StateObject;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "(Landroidx/compose/runtime/snapshots/StateRecord;Landroidx/compose/runtime/snapshots/StateObject;Landroidx/compose/runtime/snapshots/Snapshot;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "writableRecord", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SnapshotKt {
    private static final Snapshot ArtificialStackFrames;
    private static List<? extends Function2<? super Set<? extends Object>, ? super Snapshot, Unit>> ColorUtilsCompanion;
    private static List<? extends Function1<Object, Unit>> FlutterError;
    private static final SnapshotWeakSet<StateObject> IsEnabledMessage;
    private static final AtomicReference<GlobalSnapshot> IsEnabledMessageCompanion;
    private static AtomicInt Messages_gKt;
    private static SnapshotIdSet ToggleMessage;
    private static int ToggleMessageCompanion;
    private static final SnapshotDoubleIndexHeap WakelockPlusApiCompanion;
    private static final Function1<SnapshotIdSet, Unit> ColorUtils = new Function1<SnapshotIdSet, Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotKt$emptyLambda$1
        public final void IsEnabledMessage(SnapshotIdSet snapshotIdSet) {
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(SnapshotIdSet snapshotIdSet) {
            IsEnabledMessage(snapshotIdSet);
            return Unit.INSTANCE;
        }
    };
    private static final SnapshotThreadLocal<Snapshot> WakelockPlusApiCompanionExternalSyntheticLambda1 = new SnapshotThreadLocal<>();
    private static final Object WakelockPlusApi = new Object();

    public static final /* synthetic */ void IsEnabledMessage(Snapshot snapshot) {
        int i;
        if (ToggleMessage.ColorUtils(snapshot.getColorUtilsCompanion())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: id=");
        sb.append(snapshot.getColorUtilsCompanion());
        sb.append(", disposed=");
        sb.append(snapshot.IsEnabledMessage);
        sb.append(", applied=");
        MutableSnapshot mutableSnapshot = snapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshot : null;
        sb.append(mutableSnapshot != null ? Boolean.valueOf(mutableSnapshot.ColorUtils) : "read-only");
        sb.append(", lowestPin=");
        synchronized (WakelockPlusApi) {
            SnapshotDoubleIndexHeap snapshotDoubleIndexHeap = WakelockPlusApiCompanion;
            i = snapshotDoubleIndexHeap.IsEnabledMessage > 0 ? snapshotDoubleIndexHeap.ColorUtilsCompanion[0] : -1;
        }
        sb.append(i);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final int ColorUtils(int i, SnapshotIdSet snapshotIdSet) {
        int i2;
        int iIsEnabledMessage;
        int i3;
        int[] iArr = snapshotIdSet.IsEnabledMessage;
        int i4 = 0;
        if (iArr != null) {
            i = iArr[0];
        } else {
            long j = snapshotIdSet.IsEnabledMessageCompanion;
            if (j != 0) {
                i2 = snapshotIdSet.FlutterError;
                iIsEnabledMessage = SnapshotIdSetKt.IsEnabledMessage(j);
            } else {
                long j2 = snapshotIdSet.ColorUtilsCompanion;
                if (j2 != 0) {
                    i2 = snapshotIdSet.FlutterError + 64;
                    iIsEnabledMessage = SnapshotIdSetKt.IsEnabledMessage(j2);
                }
            }
            i = i2 + iIsEnabledMessage;
        }
        synchronized (WakelockPlusApi) {
            SnapshotDoubleIndexHeap snapshotDoubleIndexHeap = WakelockPlusApiCompanion;
            int i5 = snapshotDoubleIndexHeap.IsEnabledMessage + 1;
            int[] iArr2 = snapshotDoubleIndexHeap.ColorUtilsCompanion;
            int length = iArr2.length;
            if (i5 > length) {
                int i6 = length * 2;
                int[] iArr3 = new int[i6];
                int[] iArr4 = new int[i6];
                ArraysKt.copyInto$default(iArr2, iArr3, 0, 0, 0, 14, (Object) null);
                ArraysKt.copyInto$default(snapshotDoubleIndexHeap.IsEnabledMessageCompanion, iArr4, 0, 0, 0, 14, (Object) null);
                snapshotDoubleIndexHeap.ColorUtilsCompanion = iArr3;
                snapshotDoubleIndexHeap.IsEnabledMessageCompanion = iArr4;
            }
            int i7 = snapshotDoubleIndexHeap.IsEnabledMessage;
            snapshotDoubleIndexHeap.IsEnabledMessage = i7 + 1;
            int length2 = snapshotDoubleIndexHeap.ColorUtils.length;
            if (snapshotDoubleIndexHeap.FlutterError >= length2) {
                int i8 = length2 * 2;
                int[] iArr5 = new int[i8];
                while (i4 < i8) {
                    int i9 = i4 + 1;
                    iArr5[i4] = i9;
                    i4 = i9;
                }
                ArraysKt.copyInto$default(snapshotDoubleIndexHeap.ColorUtils, iArr5, 0, 0, 0, 14, (Object) null);
                snapshotDoubleIndexHeap.ColorUtils = iArr5;
            }
            i3 = snapshotDoubleIndexHeap.FlutterError;
            snapshotDoubleIndexHeap.FlutterError = snapshotDoubleIndexHeap.ColorUtils[i3];
            snapshotDoubleIndexHeap.ColorUtilsCompanion[i7] = i;
            snapshotDoubleIndexHeap.IsEnabledMessageCompanion[i7] = i3;
            snapshotDoubleIndexHeap.ColorUtils[i3] = i7;
            snapshotDoubleIndexHeap.ColorUtilsCompanion(i7);
        }
        return i3;
    }

    public static final void FlutterError(int i) {
        int i2;
        SnapshotDoubleIndexHeap snapshotDoubleIndexHeap = WakelockPlusApiCompanion;
        int i3 = snapshotDoubleIndexHeap.ColorUtils[i];
        snapshotDoubleIndexHeap.IsEnabledMessageCompanion(i3, snapshotDoubleIndexHeap.IsEnabledMessage - 1);
        snapshotDoubleIndexHeap.IsEnabledMessage--;
        snapshotDoubleIndexHeap.ColorUtilsCompanion(i3);
        int[] iArr = snapshotDoubleIndexHeap.ColorUtilsCompanion;
        int i4 = snapshotDoubleIndexHeap.IsEnabledMessage;
        while (i3 < (i4 >> 1)) {
            int i5 = (i3 + 1) << 1;
            int i6 = i5 - 1;
            if (i5 < snapshotDoubleIndexHeap.IsEnabledMessage && (i2 = iArr[i5]) < iArr[i6]) {
                if (i2 >= iArr[i3]) {
                    break;
                }
                snapshotDoubleIndexHeap.IsEnabledMessageCompanion(i5, i3);
                i3 = i5;
            } else {
                if (iArr[i6] >= iArr[i3]) {
                    break;
                }
                snapshotDoubleIndexHeap.IsEnabledMessageCompanion(i6, i3);
                i3 = i6;
            }
        }
        snapshotDoubleIndexHeap.ColorUtils[i] = snapshotDoubleIndexHeap.FlutterError;
        snapshotDoubleIndexHeap.FlutterError = i;
    }

    public static final Snapshot WakelockPlusApiCompanioncodec2() {
        Snapshot snapshotFlutterError = WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError();
        return snapshotFlutterError == null ? IsEnabledMessageCompanion.get() : snapshotFlutterError;
    }

    static {
        SnapshotIdSet.Companion companion = SnapshotIdSet.INSTANCE;
        ToggleMessage = SnapshotIdSet.Companion.ColorUtils();
        ToggleMessageCompanion = 1;
        WakelockPlusApiCompanion = new SnapshotDoubleIndexHeap();
        IsEnabledMessage = new SnapshotWeakSet<>();
        ColorUtilsCompanion = CollectionsKt.emptyList();
        FlutterError = CollectionsKt.emptyList();
        int i = ToggleMessageCompanion;
        ToggleMessageCompanion = i + 1;
        SnapshotIdSet.Companion companion2 = SnapshotIdSet.INSTANCE;
        GlobalSnapshot globalSnapshot = new GlobalSnapshot(i, SnapshotIdSet.Companion.ColorUtils());
        ToggleMessage = ToggleMessage.IsEnabledMessageCompanion(globalSnapshot.getColorUtilsCompanion());
        AtomicReference<GlobalSnapshot> atomicReference = new AtomicReference<>(globalSnapshot);
        IsEnabledMessageCompanion = atomicReference;
        ArtificialStackFrames = atomicReference.get();
        Messages_gKt = new AtomicInt();
    }

    public static final Snapshot ColorUtils(Snapshot snapshot, Function1<Object, Unit> function1, boolean z) {
        boolean z2 = snapshot instanceof MutableSnapshot;
        if (z2 || snapshot == null) {
            return new TransparentObserverMutableSnapshot(z2 ? (MutableSnapshot) snapshot : null, function1, null, false, z);
        }
        return new TransparentObserverSnapshot(snapshot, function1, z);
    }

    public static final Function1<Object, Unit> FlutterError(final Function1<Object, Unit> function1, final Function1<Object, Unit> function12, boolean z) {
        if (!z) {
            function12 = null;
        }
        if (function1 == null || function12 == null || Intrinsics.areEqual(function1, function12)) {
            return function1 == null ? function12 : function1;
        }
        return new Function1<Object, Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotKt$mergedReadObserver$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Object obj) {
                FlutterError(obj);
                return Unit.INSTANCE;
            }

            public final void FlutterError(Object obj) {
                function1.invoke(obj);
                function12.invoke(obj);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        };
    }

    public static final <T> T IsEnabledMessageCompanion(Snapshot snapshot, Function1<? super SnapshotIdSet, ? extends T> function1) {
        T tInvoke = function1.invoke(ToggleMessage.FlutterError(snapshot.getColorUtilsCompanion()));
        synchronized (WakelockPlusApi) {
            int i = ToggleMessageCompanion;
            ToggleMessageCompanion = i + 1;
            ToggleMessage = ToggleMessage.FlutterError(snapshot.getColorUtilsCompanion());
            IsEnabledMessageCompanion.set(new GlobalSnapshot(i, ToggleMessage));
            snapshot.ColorUtilsCompanion();
            ToggleMessage = ToggleMessage.IsEnabledMessageCompanion(i);
            Unit unit = Unit.INSTANCE;
        }
        return tInvoke;
    }

    public static final <T> T IsEnabledMessage(Function1<? super SnapshotIdSet, ? extends T> function1) {
        GlobalSnapshot globalSnapshot;
        IdentityArraySet<StateObject> identityArraySetWakelockPlusApiCompanion;
        T t;
        Snapshot snapshot = ArtificialStackFrames;
        Intrinsics.checkNotNull(snapshot, "");
        synchronized (WakelockPlusApi) {
            globalSnapshot = IsEnabledMessageCompanion.get();
            identityArraySetWakelockPlusApiCompanion = globalSnapshot.WakelockPlusApiCompanion();
            if (identityArraySetWakelockPlusApiCompanion != null) {
                Messages_gKt.addAndGet(1);
            }
            t = (T) IsEnabledMessageCompanion(globalSnapshot, function1);
        }
        if (identityArraySetWakelockPlusApiCompanion != null) {
            try {
                List<? extends Function2<? super Set<? extends Object>, ? super Snapshot, Unit>> list = ColorUtilsCompanion;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    list.get(i).invoke(identityArraySetWakelockPlusApiCompanion, globalSnapshot);
                }
            } finally {
                Messages_gKt.addAndGet(-1);
            }
        }
        synchronized (WakelockPlusApi) {
            ArtificialStackFrames();
            if (identityArraySetWakelockPlusApiCompanion != null) {
                Object[] objArr = identityArraySetWakelockPlusApiCompanion.ColorUtilsCompanion;
                int colorUtils = identityArraySetWakelockPlusApiCompanion.getColorUtils();
                for (int i2 = 0; i2 < colorUtils; i2++) {
                    Object obj = objArr[i2];
                    Intrinsics.checkNotNull(obj, "");
                    StateObject stateObject = (StateObject) obj;
                    if (FlutterError(stateObject)) {
                        IsEnabledMessage.ColorUtilsCompanion(stateObject);
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        return t;
    }

    public static final <T extends StateRecord> T ColorUtilsCompanion(T t, StateObject stateObject) {
        T t2;
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot snapshotIsEnabledMessageCompanion = Snapshot.Companion.IsEnabledMessageCompanion();
        Function1<Object, Unit> function1WakelockPlusApi = snapshotIsEnabledMessageCompanion.WakelockPlusApi();
        if (function1WakelockPlusApi != null) {
            function1WakelockPlusApi.invoke(stateObject);
        }
        T t3 = (T) IsEnabledMessage(t, snapshotIsEnabledMessageCompanion.getColorUtilsCompanion(), snapshotIsEnabledMessageCompanion.getFlutterError());
        if (t3 != null) {
            return t3;
        }
        synchronized (WakelockPlusApi) {
            Snapshot.Companion companion2 = Snapshot.INSTANCE;
            Snapshot snapshotIsEnabledMessageCompanion2 = Snapshot.Companion.IsEnabledMessageCompanion();
            StateRecord colorUtilsCompanion = stateObject.getIsEnabledMessage();
            Intrinsics.checkNotNull(colorUtilsCompanion, "");
            t2 = (T) IsEnabledMessage(colorUtilsCompanion, snapshotIsEnabledMessageCompanion2.getColorUtilsCompanion(), snapshotIsEnabledMessageCompanion2.getFlutterError());
            if (t2 == null) {
                throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied".toString());
            }
        }
        return t2;
    }

    private static final boolean FlutterError(StateObject stateObject) {
        StateRecord stateRecord;
        SnapshotDoubleIndexHeap snapshotDoubleIndexHeap = WakelockPlusApiCompanion;
        int i = ToggleMessageCompanion;
        if (snapshotDoubleIndexHeap.IsEnabledMessage > 0) {
            i = snapshotDoubleIndexHeap.ColorUtilsCompanion[0];
        }
        StateRecord stateRecord2 = null;
        StateRecord colorUtilsCompanion = null;
        int i2 = 0;
        for (StateRecord colorUtilsCompanion2 = stateObject.getIsEnabledMessage(); colorUtilsCompanion2 != null; colorUtilsCompanion2 = colorUtilsCompanion2.FlutterError) {
            int i3 = colorUtilsCompanion2.ColorUtils;
            if (i3 != 0) {
                if (i3 >= i) {
                    i2++;
                } else if (stateRecord2 == null) {
                    i2++;
                    stateRecord2 = colorUtilsCompanion2;
                } else {
                    if (colorUtilsCompanion2.ColorUtils < stateRecord2.ColorUtils) {
                        stateRecord = colorUtilsCompanion2;
                    } else {
                        stateRecord = stateRecord2;
                        stateRecord2 = colorUtilsCompanion2;
                    }
                    if (colorUtilsCompanion == null) {
                        colorUtilsCompanion = stateObject.getIsEnabledMessage();
                        StateRecord stateRecord3 = colorUtilsCompanion;
                        while (true) {
                            if (colorUtilsCompanion == null) {
                                colorUtilsCompanion = stateRecord3;
                                break;
                            }
                            if (colorUtilsCompanion.ColorUtils >= i) {
                                break;
                            }
                            if (stateRecord3.ColorUtils < colorUtilsCompanion.ColorUtils) {
                                stateRecord3 = colorUtilsCompanion;
                            }
                            colorUtilsCompanion = colorUtilsCompanion.FlutterError;
                        }
                    }
                    stateRecord.ColorUtils = 0;
                    stateRecord.FlutterError(colorUtilsCompanion);
                }
            }
        }
        return i2 > 1;
    }

    public static final <T extends StateRecord> T ColorUtils(T t, StateObject stateObject, Snapshot snapshot) {
        if (snapshot.WakelockPlusApiCompanioncodec2()) {
            snapshot.IsEnabledMessageCompanion(stateObject);
        }
        T t2 = (T) IsEnabledMessage(t, snapshot.getColorUtilsCompanion(), snapshot.getFlutterError());
        if (t2 != null) {
            if (t2.ColorUtils == snapshot.getColorUtilsCompanion()) {
                return t2;
            }
            T t3 = (T) FlutterError(t2, stateObject, snapshot);
            snapshot.IsEnabledMessageCompanion(stateObject);
            return t3;
        }
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied".toString());
    }

    public static final <T extends StateRecord> T IsEnabledMessage(T t, StateObject stateObject, Snapshot snapshot, T t2) {
        T t3;
        if (snapshot.WakelockPlusApiCompanioncodec2()) {
            snapshot.IsEnabledMessageCompanion(stateObject);
        }
        int colorUtilsCompanion = snapshot.getColorUtilsCompanion();
        if (t2.ColorUtils == colorUtilsCompanion) {
            return t2;
        }
        synchronized (WakelockPlusApi) {
            t3 = (T) ColorUtils(t, stateObject);
        }
        t3.ColorUtils = colorUtilsCompanion;
        snapshot.IsEnabledMessageCompanion(stateObject);
        return t3;
    }

    public static final void ColorUtilsCompanion(Snapshot snapshot, StateObject stateObject) {
        snapshot.IsEnabledMessageCompanion(snapshot.ArtificialStackFrames() + 1);
        Function1<Object, Unit> function1WakelockPlusApiCodec = snapshot.WakelockPlusApiCodec();
        if (function1WakelockPlusApiCodec != null) {
            function1WakelockPlusApiCodec.invoke(stateObject);
        }
    }

    public static final <T extends StateRecord> T ColorUtilsCompanion(T t, Snapshot snapshot) {
        T t2 = (T) IsEnabledMessage(t, snapshot.getColorUtilsCompanion(), snapshot.getFlutterError());
        if (t2 != null) {
            return t2;
        }
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied".toString());
    }

    public static final <T extends StateRecord> T FlutterError(T t) {
        T t2;
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot snapshotIsEnabledMessageCompanion = Snapshot.Companion.IsEnabledMessageCompanion();
        T t3 = (T) IsEnabledMessage(t, snapshotIsEnabledMessageCompanion.getColorUtilsCompanion(), snapshotIsEnabledMessageCompanion.getFlutterError());
        if (t3 != null) {
            return t3;
        }
        synchronized (WakelockPlusApi) {
            Snapshot.Companion companion2 = Snapshot.INSTANCE;
            Snapshot snapshotIsEnabledMessageCompanion2 = Snapshot.Companion.IsEnabledMessageCompanion();
            t2 = (T) IsEnabledMessage(t, snapshotIsEnabledMessageCompanion2.getColorUtilsCompanion(), snapshotIsEnabledMessageCompanion2.getFlutterError());
        }
        if (t2 != null) {
            return t2;
        }
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied".toString());
    }

    public static final SnapshotIdSet IsEnabledMessageCompanion(SnapshotIdSet snapshotIdSet, int i, int i2) {
        while (i < i2) {
            snapshotIdSet = snapshotIdSet.IsEnabledMessageCompanion(i);
            i++;
        }
        return snapshotIdSet;
    }

    public static final /* synthetic */ Function1 FlutterError(final Function1 function1, final Function1 function12) {
        if (function1 == null || function12 == null || Intrinsics.areEqual(function1, function12)) {
            return function1 == null ? function12 : function1;
        }
        return new Function1<Object, Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotKt$mergedWriteObserver$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Object obj) {
                IsEnabledMessageCompanion(obj);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(Object obj) {
                function1.invoke(obj);
                function12.invoke(obj);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        };
    }

    public static final /* synthetic */ Map IsEnabledMessage(MutableSnapshot mutableSnapshot, MutableSnapshot mutableSnapshot2, SnapshotIdSet snapshotIdSet) {
        StateRecord stateRecordIsEnabledMessage;
        IdentityArraySet<StateObject> identityArraySetWakelockPlusApiCompanion = mutableSnapshot2.WakelockPlusApiCompanion();
        int colorUtilsCompanion = mutableSnapshot.getColorUtilsCompanion();
        if (identityArraySetWakelockPlusApiCompanion == null) {
            return null;
        }
        SnapshotIdSet snapshotIdSetToggleMessage = mutableSnapshot2.getFlutterError().IsEnabledMessageCompanion(mutableSnapshot2.getColorUtilsCompanion()).ToggleMessage(mutableSnapshot2.IsEnabledMessageCompanion);
        Object[] objArr = identityArraySetWakelockPlusApiCompanion.ColorUtilsCompanion;
        int colorUtils = identityArraySetWakelockPlusApiCompanion.getColorUtils();
        HashMap map = null;
        for (int i = 0; i < colorUtils; i++) {
            Object obj = objArr[i];
            Intrinsics.checkNotNull(obj, "");
            StateObject stateObject = (StateObject) obj;
            StateRecord colorUtilsCompanion2 = stateObject.getIsEnabledMessage();
            StateRecord stateRecordIsEnabledMessage2 = IsEnabledMessage(colorUtilsCompanion2, colorUtilsCompanion, snapshotIdSet);
            if (stateRecordIsEnabledMessage2 != null && (stateRecordIsEnabledMessage = IsEnabledMessage(colorUtilsCompanion2, colorUtilsCompanion, snapshotIdSetToggleMessage)) != null && !Intrinsics.areEqual(stateRecordIsEnabledMessage2, stateRecordIsEnabledMessage)) {
                StateRecord stateRecordIsEnabledMessage3 = IsEnabledMessage(colorUtilsCompanion2, mutableSnapshot2.getColorUtilsCompanion(), mutableSnapshot2.getFlutterError());
                if (stateRecordIsEnabledMessage3 != null) {
                    StateRecord stateRecordIsEnabledMessageCompanion = stateObject.IsEnabledMessageCompanion(stateRecordIsEnabledMessage, stateRecordIsEnabledMessage2, stateRecordIsEnabledMessage3);
                    if (stateRecordIsEnabledMessageCompanion == null) {
                        return null;
                    }
                    HashMap map2 = map;
                    if (map2 == null) {
                        map = new HashMap();
                        map2 = map;
                    }
                    map2.put(stateRecordIsEnabledMessage2, stateRecordIsEnabledMessageCompanion);
                } else {
                    throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied".toString());
                }
            }
        }
        return map;
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(StateObject stateObject) {
        if (FlutterError(stateObject)) {
            IsEnabledMessage.ColorUtilsCompanion(stateObject);
        }
    }

    public static final /* synthetic */ Void ToggleMessageCompanion() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied".toString());
    }

    public static final /* synthetic */ Void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot".toString());
    }

    public static final /* synthetic */ Snapshot FlutterError(final Function1 function1) {
        return (Snapshot) IsEnabledMessage(new Function1<SnapshotIdSet, T>() { // from class: androidx.compose.runtime.snapshots.SnapshotKt$takeNewSnapshot$1
            /* JADX WARN: Incorrect return type in method signature: (Landroidx/compose/runtime/snapshots/SnapshotIdSet;)TT; */
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final Snapshot invoke(SnapshotIdSet snapshotIdSet) {
                Snapshot snapshot = (Snapshot) function1.invoke(snapshotIdSet);
                synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                    SnapshotKt.ToggleMessage = SnapshotKt.ToggleMessage.IsEnabledMessageCompanion(snapshot.getColorUtilsCompanion());
                    Unit unit = Unit.INSTANCE;
                }
                return snapshot;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        });
    }

    public static final void ArtificialStackFrames() {
        SnapshotWeakSet<StateObject> snapshotWeakSet = IsEnabledMessage;
        int i = snapshotWeakSet.FlutterError;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            WeakReference<StateObject> weakReference = snapshotWeakSet.IsEnabledMessage[i2];
            if ((weakReference != null ? weakReference.get() : null) != null && !(!FlutterError(r5))) {
                if (i3 != i2) {
                    snapshotWeakSet.IsEnabledMessage[i3] = weakReference;
                    int[] iArr = snapshotWeakSet.ColorUtilsCompanion;
                    iArr[i3] = iArr[i2];
                }
                i3++;
            }
            i2++;
        }
        for (int i4 = i3; i4 < i; i4++) {
            snapshotWeakSet.IsEnabledMessage[i4] = null;
            snapshotWeakSet.ColorUtilsCompanion[i4] = 0;
        }
        if (i3 != i) {
            snapshotWeakSet.FlutterError = i3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x001f, code lost:
    
        r3 = (T) r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static <T extends androidx.compose.runtime.snapshots.StateRecord> T ColorUtils(T r7, androidx.compose.runtime.snapshots.StateObject r8) {
        /*
            androidx.compose.runtime.snapshots.StateRecord r0 = r8.getIsEnabledMessage()
            androidx.compose.runtime.snapshots.SnapshotDoubleIndexHeap r1 = androidx.compose.runtime.snapshots.SnapshotKt.WakelockPlusApiCompanion
            int r2 = androidx.compose.runtime.snapshots.SnapshotKt.ToggleMessageCompanion
            int r3 = r1.IsEnabledMessage
            if (r3 <= 0) goto L11
            int[] r1 = r1.ColorUtilsCompanion
            r2 = 0
            r2 = r1[r2]
        L11:
            androidx.compose.runtime.snapshots.SnapshotIdSet$Companion r1 = androidx.compose.runtime.snapshots.SnapshotIdSet.INSTANCE
            androidx.compose.runtime.snapshots.SnapshotIdSet r1 = androidx.compose.runtime.snapshots.SnapshotIdSet.Companion.ColorUtils()
            r3 = 0
            r4 = r3
        L19:
            if (r0 == 0) goto L3e
            int r5 = r0.ColorUtils
            if (r5 != 0) goto L21
        L1f:
            r3 = r0
            goto L3e
        L21:
            int r5 = r2 + (-1)
            int r6 = r0.ColorUtils
            if (r6 == 0) goto L3b
            if (r6 > r5) goto L3b
            boolean r5 = r1.ColorUtils(r6)
            if (r5 != 0) goto L3b
            if (r4 != 0) goto L33
            r4 = r0
            goto L3b
        L33:
            int r1 = r0.ColorUtils
            int r2 = r4.ColorUtils
            if (r1 < r2) goto L1f
            r3 = r4
            goto L3e
        L3b:
            androidx.compose.runtime.snapshots.StateRecord r0 = r0.FlutterError
            goto L19
        L3e:
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == 0) goto L46
            r3.ColorUtils = r0
            goto L5d
        L46:
            androidx.compose.runtime.snapshots.StateRecord r3 = r7.ColorUtilsCompanion()
            r3.ColorUtils = r0
            androidx.compose.runtime.snapshots.StateRecord r7 = r8.getIsEnabledMessage()
            r3.FlutterError = r7
            java.lang.String r7 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r7)
            r8.FlutterError(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r7)
        L5d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotKt.ColorUtils(androidx.compose.runtime.snapshots.StateRecord, androidx.compose.runtime.snapshots.StateObject):androidx.compose.runtime.snapshots.StateRecord");
    }

    public static final <T extends StateRecord> T FlutterError(T t, StateObject stateObject, Snapshot snapshot) {
        T t2;
        synchronized (WakelockPlusApi) {
            t2 = (T) ColorUtils(t, stateObject);
            t2.FlutterError(t);
            t2.ColorUtils = snapshot.getColorUtilsCompanion();
        }
        return t2;
    }

    public static final <T extends StateRecord> T IsEnabledMessage(T t, int i, SnapshotIdSet snapshotIdSet) {
        T t2 = null;
        while (t != null) {
            int i2 = t.ColorUtils;
            if (i2 != 0 && i2 <= i && !snapshotIdSet.ColorUtils(i2) && (t2 == null || t2.ColorUtils < t.ColorUtils)) {
                t2 = t;
            }
            t = (T) t.FlutterError;
        }
        if (t2 != null) {
            return t2;
        }
        return null;
    }

    public static final Snapshot WakelockPlusApiCodec() {
        return ArtificialStackFrames;
    }

    public static final Object WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return WakelockPlusApi;
    }
}
