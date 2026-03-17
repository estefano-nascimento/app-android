package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.snapshots.SnapshotApplyResult;
import androidx.compose.runtime.snapshots.SnapshotIdSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0016\u0018\u0000 92\u00020\u0001:\u00019BE\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0010¢\u0006\u0004\b\u0012\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u000eJ5\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u0006\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0013\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u0017\u0010\u000eJ\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u0018\u0010\u000eJ\u000f\u0010\u0019\u001a\u00020\bH\u0010¢\u0006\u0004\b\u0019\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u001aH\u0010¢\u0006\u0004\b\u0010\u0010\u001bJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0013\u0010\u001cJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0013\u0010\u001dJ\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0017\u0010\u001cJ\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u001eH\u0000¢\u0006\u0004\b\u0017\u0010\u001fJ\u000f\u0010 \u001a\u00020\bH\u0010¢\u0006\u0004\b \u0010\u000eJ;\u0010\u0010\u001a\u00020\u00002\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010!J%\u0010\u0013\u001a\u00020\u00012\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\"R\u0016\u0010\u0019\u001a\u00020#8\u0001@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b\u0019\u0010$R\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010%8\u0000@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b\u0018\u0010&R:\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'2\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010'8\u0011@WX\u0090\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b\u0019\u0010,R\u0016\u0010\u0013\u001a\u00020\u00048\u0001@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\u0010\u0010-R\u001c\u0010\u0017\u001a\u00020\u001e8\u0001@\u0000X\u0081\f¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100R(\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0011X\u0091\u0004¢\u0006\f\n\u0004\b\u0012\u00101\u001a\u0004\b(\u00102R\u0014\u0010*\u001a\u00020#8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0016\u0010.\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b3\u00105R\"\u0010\u0012\u001a\u00020\u00028\u0011@\u0011X\u0091\u000e¢\u0006\u0012\n\u0004\b6\u00105\u001a\u0004\b7\u00108\"\u0004\b\u0010\u0010\u001cR(\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0011X\u0091\u0004¢\u0006\f\n\u0004\b7\u00101\u001a\u0004\b6\u00102"}, d2 = {"Landroidx/compose/runtime/snapshots/MutableSnapshot;", "Landroidx/compose/runtime/snapshots/Snapshot;", "", "p0", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "p1", "Lkotlin/Function1;", "", "", "p2", "p3", "<init>", "(ILandroidx/compose/runtime/snapshots/SnapshotIdSet;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Messages_gKt", "()V", "Landroidx/compose/runtime/snapshots/SnapshotApplyResult;", "IsEnabledMessageCompanion", "()Landroidx/compose/runtime/snapshots/SnapshotApplyResult;", "ToggleMessage", "ColorUtilsCompanion", "", "Landroidx/compose/runtime/snapshots/StateRecord;", "(ILjava/util/Map;Landroidx/compose/runtime/snapshots/SnapshotIdSet;)Landroidx/compose/runtime/snapshots/SnapshotApplyResult;", "IsEnabledMessage", "FlutterError", "ColorUtils", "Landroidx/compose/runtime/snapshots/StateObject;", "(Landroidx/compose/runtime/snapshots/StateObject;)V", "(I)V", "(Landroidx/compose/runtime/snapshots/SnapshotIdSet;)V", "", "([I)V", "WakelockPlusApiCompanionExternalSyntheticLambda1", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/MutableSnapshot;", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/Snapshot;", "", "Z", "", "Ljava/util/List;", "Landroidx/compose/runtime/collection/IdentityArraySet;", "WakelockPlusApi", "Landroidx/compose/runtime/collection/IdentityArraySet;", "WakelockPlusApiCompanion", "()Landroidx/compose/runtime/collection/IdentityArraySet;", "(Landroidx/compose/runtime/collection/IdentityArraySet;)V", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "ToggleMessageCompanion", "[I", "()[I", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "WakelockPlusApiCompanioncodec2", "()Z", "I", "WakelockPlusApiCodec", "ArtificialStackFrames", "()I", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class MutableSnapshot extends Snapshot {
    private static final Companion Companion = new Companion(null);
    public static final int IsEnabledMessage = 8;
    private static final int[] Messages_gKt = new int[0];

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Function1<Object, Unit> Messages_gKt;
    boolean ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public List<? extends StateObject> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    SnapshotIdSet ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Function1<Object, Unit> WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private int[] IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private IdentityArraySet<StateObject> FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private int ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private int ToggleMessageCompanion;

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public boolean WakelockPlusApiCompanioncodec2() {
        return false;
    }

    public MutableSnapshot(int i, SnapshotIdSet snapshotIdSet, Function1<Object, Unit> function1, Function1<Object, Unit> function12) {
        super(i, snapshotIdSet, null);
        this.WakelockPlusApi = function1;
        this.Messages_gKt = function12;
        SnapshotIdSet.Companion companion = SnapshotIdSet.INSTANCE;
        this.ColorUtilsCompanion = SnapshotIdSet.Companion.ColorUtils();
        this.IsEnabledMessage = Messages_gKt;
        this.ToggleMessageCompanion = 1;
    }

    public MutableSnapshot IsEnabledMessageCompanion(Function1<Object, Unit> p0, Function1<Object, Unit> p1) {
        NestedMutableSnapshot nestedMutableSnapshot;
        if (!this.IsEnabledMessage) {
            if (!this.ColorUtils || ((Snapshot) this).ColorUtils >= 0) {
                int colorUtilsCompanion = getColorUtilsCompanion();
                synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                    this.ColorUtilsCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(colorUtilsCompanion);
                    Unit unit = Unit.INSTANCE;
                }
                synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                    int i = SnapshotKt.ToggleMessageCompanion;
                    SnapshotKt.ToggleMessageCompanion = i + 1;
                    SnapshotKt.ToggleMessage = SnapshotKt.ToggleMessage.IsEnabledMessageCompanion(i);
                    SnapshotIdSet flutterError = getFlutterError();
                    FlutterError(flutterError.IsEnabledMessageCompanion(i));
                    nestedMutableSnapshot = new NestedMutableSnapshot(i, SnapshotKt.IsEnabledMessageCompanion(flutterError, getColorUtilsCompanion() + 1, i), SnapshotKt.FlutterError((Function1<Object, Unit>) p0, (Function1<Object, Unit>) WakelockPlusApi(), true), SnapshotKt.FlutterError(p1, WakelockPlusApiCodec()), this);
                }
                if (!this.ColorUtils && !this.IsEnabledMessage) {
                    int colorUtilsCompanion2 = getColorUtilsCompanion();
                    synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                        int i2 = SnapshotKt.ToggleMessageCompanion;
                        SnapshotKt.ToggleMessageCompanion = i2 + 1;
                        FlutterError(i2);
                        SnapshotKt.ToggleMessage = SnapshotKt.ToggleMessage.IsEnabledMessageCompanion(getColorUtilsCompanion());
                        Unit unit2 = Unit.INSTANCE;
                    }
                    FlutterError(SnapshotKt.IsEnabledMessageCompanion(getFlutterError(), colorUtilsCompanion2 + 1, getColorUtilsCompanion()));
                }
                return nestedMutableSnapshot;
            }
            throw new IllegalStateException("Unsupported operation on a disposed or applied snapshot".toString());
        }
        throw new IllegalArgumentException("Cannot use a disposed snapshot".toString());
    }

    public SnapshotApplyResult IsEnabledMessageCompanion() {
        IdentityArraySet<StateObject> identityArraySetWakelockPlusApiCompanion;
        IdentityArraySet<StateObject> identityArraySetWakelockPlusApiCompanion2 = WakelockPlusApiCompanion();
        Map<StateRecord, ? extends StateRecord> mapIsEnabledMessage = identityArraySetWakelockPlusApiCompanion2 != null ? SnapshotKt.IsEnabledMessage((MutableSnapshot) SnapshotKt.IsEnabledMessageCompanion.get(), this, SnapshotKt.ToggleMessage.FlutterError(((GlobalSnapshot) SnapshotKt.IsEnabledMessageCompanion.get()).getColorUtilsCompanion())) : null;
        List listEmptyList = CollectionsKt.emptyList();
        synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
            SnapshotKt.IsEnabledMessage(this);
            if (identityArraySetWakelockPlusApiCompanion2 == null || identityArraySetWakelockPlusApiCompanion2.getColorUtils() == 0) {
                SnapshotKt.ToggleMessage = SnapshotKt.ToggleMessage.FlutterError(getColorUtilsCompanion()).IsEnabledMessage(this.ColorUtilsCompanion);
                GlobalSnapshot globalSnapshot = (GlobalSnapshot) SnapshotKt.IsEnabledMessageCompanion.get();
                SnapshotKt.IsEnabledMessageCompanion(globalSnapshot, SnapshotKt.ColorUtils);
                identityArraySetWakelockPlusApiCompanion = globalSnapshot.WakelockPlusApiCompanion();
                IdentityArraySet<StateObject> identityArraySet = identityArraySetWakelockPlusApiCompanion;
                if (identityArraySet == null || identityArraySet.isEmpty()) {
                    identityArraySetWakelockPlusApiCompanion = null;
                } else {
                    listEmptyList = SnapshotKt.ColorUtilsCompanion;
                }
            } else {
                GlobalSnapshot globalSnapshot2 = (GlobalSnapshot) SnapshotKt.IsEnabledMessageCompanion.get();
                SnapshotApplyResult snapshotApplyResultColorUtilsCompanion = ColorUtilsCompanion(SnapshotKt.ToggleMessageCompanion, mapIsEnabledMessage, SnapshotKt.ToggleMessage.FlutterError(globalSnapshot2.getColorUtilsCompanion()));
                if (!Intrinsics.areEqual(snapshotApplyResultColorUtilsCompanion, SnapshotApplyResult.Success.INSTANCE)) {
                    return snapshotApplyResultColorUtilsCompanion;
                }
                SnapshotKt.ToggleMessage = SnapshotKt.ToggleMessage.FlutterError(getColorUtilsCompanion()).IsEnabledMessage(this.ColorUtilsCompanion);
                SnapshotKt.IsEnabledMessageCompanion(globalSnapshot2, SnapshotKt.ColorUtils);
                identityArraySetWakelockPlusApiCompanion = globalSnapshot2.WakelockPlusApiCompanion();
                ColorUtils(null);
                globalSnapshot2.ColorUtils(null);
                listEmptyList = SnapshotKt.ColorUtilsCompanion;
            }
            Unit unit = Unit.INSTANCE;
            this.ColorUtils = true;
            IdentityArraySet<StateObject> identityArraySet2 = identityArraySetWakelockPlusApiCompanion;
            if (identityArraySet2 != null && !identityArraySet2.isEmpty()) {
                Intrinsics.checkNotNull(identityArraySetWakelockPlusApiCompanion);
                int size = listEmptyList.size();
                for (int i = 0; i < size; i++) {
                    ((Function2) listEmptyList.get(i)).invoke(identityArraySetWakelockPlusApiCompanion, this);
                }
            }
            IdentityArraySet<StateObject> identityArraySet3 = identityArraySetWakelockPlusApiCompanion2;
            if (identityArraySet3 != null && !identityArraySet3.isEmpty()) {
                int size2 = listEmptyList.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((Function2) listEmptyList.get(i2)).invoke(identityArraySetWakelockPlusApiCompanion2, this);
                }
            }
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                int length = this.IsEnabledMessage.length;
                for (int i3 = 0; i3 < length; i3++) {
                    SnapshotKt.FlutterError(this.IsEnabledMessage[i3]);
                }
                super.WakelockPlusApiCompanionExternalSyntheticLambda1();
                SnapshotKt.ArtificialStackFrames();
                if (identityArraySetWakelockPlusApiCompanion != null) {
                    Object[] objArr = identityArraySetWakelockPlusApiCompanion.ColorUtilsCompanion;
                    int colorUtils = identityArraySetWakelockPlusApiCompanion.getColorUtils();
                    for (int i4 = 0; i4 < colorUtils; i4++) {
                        Object obj = objArr[i4];
                        Intrinsics.checkNotNull(obj, "");
                        SnapshotKt.IsEnabledMessageCompanion((StateObject) obj);
                    }
                }
                if (identityArraySetWakelockPlusApiCompanion2 != null) {
                    Object[] objArr2 = identityArraySetWakelockPlusApiCompanion2.ColorUtilsCompanion;
                    int colorUtils2 = identityArraySetWakelockPlusApiCompanion2.getColorUtils();
                    for (int i5 = 0; i5 < colorUtils2; i5++) {
                        Object obj2 = objArr2[i5];
                        Intrinsics.checkNotNull(obj2, "");
                        SnapshotKt.IsEnabledMessageCompanion((StateObject) obj2);
                    }
                }
                List<? extends StateObject> list = this.IsEnabledMessageCompanion;
                if (list != null) {
                    int size3 = list.size();
                    for (int i6 = 0; i6 < size3; i6++) {
                        SnapshotKt.IsEnabledMessageCompanion(list.get(i6));
                    }
                }
                this.IsEnabledMessageCompanion = null;
                Unit unit2 = Unit.INSTANCE;
            }
            return SnapshotApplyResult.Success.INSTANCE;
        }
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public Snapshot ColorUtilsCompanion(Function1<Object, Unit> p0) {
        NestedReadonlySnapshot nestedReadonlySnapshot;
        if (!this.IsEnabledMessage) {
            if (!this.ColorUtils || ((Snapshot) this).ColorUtils >= 0) {
                int colorUtilsCompanion = getColorUtilsCompanion();
                int colorUtilsCompanion2 = getColorUtilsCompanion();
                synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                    this.ColorUtilsCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(colorUtilsCompanion2);
                    Unit unit = Unit.INSTANCE;
                }
                synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                    int i = SnapshotKt.ToggleMessageCompanion;
                    SnapshotKt.ToggleMessageCompanion = i + 1;
                    SnapshotKt.ToggleMessage = SnapshotKt.ToggleMessage.IsEnabledMessageCompanion(i);
                    nestedReadonlySnapshot = new NestedReadonlySnapshot(i, SnapshotKt.IsEnabledMessageCompanion(getFlutterError(), colorUtilsCompanion + 1, i), p0, this);
                }
                if (!this.ColorUtils && !this.IsEnabledMessage) {
                    int colorUtilsCompanion3 = getColorUtilsCompanion();
                    synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                        int i2 = SnapshotKt.ToggleMessageCompanion;
                        SnapshotKt.ToggleMessageCompanion = i2 + 1;
                        FlutterError(i2);
                        SnapshotKt.ToggleMessage = SnapshotKt.ToggleMessage.IsEnabledMessageCompanion(getColorUtilsCompanion());
                        Unit unit2 = Unit.INSTANCE;
                    }
                    FlutterError(SnapshotKt.IsEnabledMessageCompanion(getFlutterError(), colorUtilsCompanion3 + 1, getColorUtilsCompanion()));
                }
                return nestedReadonlySnapshot;
            }
            throw new IllegalStateException("Unsupported operation on a disposed or applied snapshot".toString());
        }
        throw new IllegalArgumentException("Cannot use a disposed snapshot".toString());
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final void ToggleMessage() {
        SnapshotKt.ToggleMessage = SnapshotKt.ToggleMessage.FlutterError(getColorUtilsCompanion()).IsEnabledMessage(this.ColorUtilsCompanion);
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int length = this.IsEnabledMessage.length;
        for (int i = 0; i < length; i++) {
            SnapshotKt.FlutterError(this.IsEnabledMessage[i]);
        }
        super.WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    public final SnapshotApplyResult ColorUtilsCompanion(int p0, Map<StateRecord, ? extends StateRecord> p1, SnapshotIdSet p2) {
        SnapshotIdSet snapshotIdSet;
        StateRecord stateRecordIsEnabledMessage;
        StateRecord stateRecordIsEnabledMessageCompanion;
        SnapshotIdSet snapshotIdSetToggleMessage = getFlutterError().IsEnabledMessageCompanion(getColorUtilsCompanion()).ToggleMessage(this.ColorUtilsCompanion);
        IdentityArraySet<StateObject> identityArraySetWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        Intrinsics.checkNotNull(identityArraySetWakelockPlusApiCompanion);
        Object[] objArr = identityArraySetWakelockPlusApiCompanion.ColorUtilsCompanion;
        int colorUtils = identityArraySetWakelockPlusApiCompanion.getColorUtils();
        ArrayList arrayList = null;
        ArrayList arrayListPlus = null;
        int i = 0;
        while (i < colorUtils) {
            Object obj = objArr[i];
            Intrinsics.checkNotNull(obj, "");
            StateObject stateObject = (StateObject) obj;
            StateRecord isEnabledMessage = stateObject.getIsEnabledMessage();
            StateRecord stateRecordIsEnabledMessage2 = SnapshotKt.IsEnabledMessage(isEnabledMessage, p0, p2);
            if (stateRecordIsEnabledMessage2 == null || (stateRecordIsEnabledMessage = SnapshotKt.IsEnabledMessage(isEnabledMessage, getColorUtilsCompanion(), snapshotIdSetToggleMessage)) == null || Intrinsics.areEqual(stateRecordIsEnabledMessage2, stateRecordIsEnabledMessage)) {
                snapshotIdSet = snapshotIdSetToggleMessage;
            } else {
                snapshotIdSet = snapshotIdSetToggleMessage;
                StateRecord stateRecordIsEnabledMessage3 = SnapshotKt.IsEnabledMessage(isEnabledMessage, getColorUtilsCompanion(), getFlutterError());
                if (stateRecordIsEnabledMessage3 == null) {
                    SnapshotKt.ToggleMessageCompanion();
                    throw new KotlinNothingValueException();
                }
                if (p1 == null || (stateRecordIsEnabledMessageCompanion = p1.get(stateRecordIsEnabledMessage2)) == null) {
                    stateRecordIsEnabledMessageCompanion = stateObject.IsEnabledMessageCompanion(stateRecordIsEnabledMessage, stateRecordIsEnabledMessage2, stateRecordIsEnabledMessage3);
                }
                if (stateRecordIsEnabledMessageCompanion == null) {
                    return new SnapshotApplyResult.Failure(this);
                }
                if (!Intrinsics.areEqual(stateRecordIsEnabledMessageCompanion, stateRecordIsEnabledMessage3)) {
                    if (Intrinsics.areEqual(stateRecordIsEnabledMessageCompanion, stateRecordIsEnabledMessage2)) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(TuplesKt.to(stateObject, stateRecordIsEnabledMessage2.ColorUtilsCompanion()));
                        if (arrayListPlus == null) {
                            arrayListPlus = new ArrayList();
                        }
                        arrayListPlus.add(stateObject);
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(!Intrinsics.areEqual(stateRecordIsEnabledMessageCompanion, stateRecordIsEnabledMessage) ? TuplesKt.to(stateObject, stateRecordIsEnabledMessageCompanion) : TuplesKt.to(stateObject, stateRecordIsEnabledMessage.ColorUtilsCompanion()));
                    }
                }
            }
            i++;
            snapshotIdSetToggleMessage = snapshotIdSet;
        }
        if (arrayList != null) {
            Messages_gKt();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                Pair pair = (Pair) arrayList.get(i2);
                StateObject stateObject2 = (StateObject) pair.component1();
                StateRecord stateRecord = (StateRecord) pair.component2();
                stateRecord.ColorUtils = getColorUtilsCompanion();
                synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                    stateRecord.FlutterError = stateObject2.getIsEnabledMessage();
                    stateObject2.FlutterError(stateRecord);
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
        if (arrayListPlus != null) {
            int size2 = arrayListPlus.size();
            for (int i3 = 0; i3 < size2; i3++) {
                identityArraySetWakelockPlusApiCompanion.remove(arrayListPlus.get(i3));
            }
            List<? extends StateObject> list = this.IsEnabledMessageCompanion;
            if (list != null) {
                arrayListPlus = CollectionsKt.plus((Collection) list, (Iterable) arrayListPlus);
            }
            this.IsEnabledMessageCompanion = arrayListPlus;
        }
        return SnapshotApplyResult.Success.INSTANCE;
    }

    public final void IsEnabledMessage(int p0) {
        if (p0 >= 0) {
            this.IsEnabledMessage = ArraysKt.plus(this.IsEnabledMessage, p0);
        }
    }

    public final void IsEnabledMessage(int[] p0) {
        if (p0.length == 0) {
            return;
        }
        int[] iArr = this.IsEnabledMessage;
        if (iArr.length != 0) {
            p0 = ArraysKt.plus(iArr, p0);
        }
        this.IsEnabledMessage = p0;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void IsEnabledMessageCompanion(StateObject p0) {
        IdentityArraySet<StateObject> identityArraySetWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        if (identityArraySetWakelockPlusApiCompanion == null) {
            identityArraySetWakelockPlusApiCompanion = new IdentityArraySet<>();
            ColorUtils(identityArraySetWakelockPlusApiCompanion);
        }
        identityArraySetWakelockPlusApiCompanion.add(p0);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/runtime/snapshots/MutableSnapshot$Companion;", "", "<init>", "()V", "", "Messages_gKt", "[I", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void Messages_gKt() {
        int colorUtilsCompanion = getColorUtilsCompanion();
        synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
            this.ColorUtilsCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(colorUtilsCompanion);
            Unit unit = Unit.INSTANCE;
        }
        Unit unit2 = Unit.INSTANCE;
        if (this.ColorUtils || this.IsEnabledMessage) {
            return;
        }
        int colorUtilsCompanion2 = getColorUtilsCompanion();
        synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
            int i = SnapshotKt.ToggleMessageCompanion;
            SnapshotKt.ToggleMessageCompanion = i + 1;
            FlutterError(i);
            SnapshotKt.ToggleMessage = SnapshotKt.ToggleMessage.IsEnabledMessageCompanion(getColorUtilsCompanion());
            Unit unit3 = Unit.INSTANCE;
        }
        FlutterError(SnapshotKt.IsEnabledMessageCompanion(getFlutterError(), colorUtilsCompanion2 + 1, getColorUtilsCompanion()));
    }

    public final void ColorUtilsCompanion(int p0) {
        synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
            this.ColorUtilsCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void ColorUtilsCompanion(SnapshotIdSet p0) {
        synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
            this.ColorUtilsCompanion = this.ColorUtilsCompanion.ToggleMessage(p0);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void ColorUtilsCompanion() {
        if (this.IsEnabledMessage) {
            return;
        }
        super.ColorUtilsCompanion();
        FlutterError();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void FlutterError() {
        int i = this.ToggleMessageCompanion;
        if (i <= 0) {
            throw new IllegalArgumentException("no pending nested snapshots".toString());
        }
        int i2 = i - 1;
        this.ToggleMessageCompanion = i2;
        if (i2 != 0 || this.ColorUtils) {
            return;
        }
        IdentityArraySet<StateObject> identityArraySetWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        if (identityArraySetWakelockPlusApiCompanion != null) {
            if (!this.ColorUtils) {
                ColorUtils(null);
                int colorUtilsCompanion = getColorUtilsCompanion();
                Object[] objArr = identityArraySetWakelockPlusApiCompanion.ColorUtilsCompanion;
                int colorUtils = identityArraySetWakelockPlusApiCompanion.getColorUtils();
                for (int i3 = 0; i3 < colorUtils; i3++) {
                    Object obj = objArr[i3];
                    Intrinsics.checkNotNull(obj, "");
                    for (StateRecord isEnabledMessage = ((StateObject) obj).getIsEnabledMessage(); isEnabledMessage != null; isEnabledMessage = isEnabledMessage.FlutterError) {
                        if (isEnabledMessage.ColorUtils == colorUtilsCompanion || CollectionsKt.contains(this.ColorUtilsCompanion, Integer.valueOf(isEnabledMessage.ColorUtils))) {
                            isEnabledMessage.ColorUtils = 0;
                        }
                    }
                }
            } else {
                throw new IllegalStateException("Unsupported operation on a snapshot that has been applied".toString());
            }
        }
        synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
            ToggleMessage();
            WakelockPlusApiCompanionExternalSyntheticLambda1();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void ColorUtils() {
        if (this.ColorUtils || this.IsEnabledMessage) {
            return;
        }
        Messages_gKt();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void IsEnabledMessageCompanion(int i) {
        this.ToggleMessage = i;
    }

    public void ColorUtils(IdentityArraySet<StateObject> identityArraySet) {
        this.FlutterError = identityArraySet;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void IsEnabledMessage() {
        this.ToggleMessageCompanion++;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public Function1<Object, Unit> WakelockPlusApiCodec() {
        return this.Messages_gKt;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from getter */
    public int getToggleMessage() {
        return this.ToggleMessage;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public Function1<Object, Unit> WakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final int[] getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    public IdentityArraySet<StateObject> WakelockPlusApiCompanion() {
        return this.FlutterError;
    }
}
