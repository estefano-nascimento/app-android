package androidx.compose.runtime;

import androidx.compose.runtime.tooling.CompositionData;
import androidx.compose.runtime.tooling.CompositionGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\r2&\u0010\u0011\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\u0010H\u0000¢\u0006\u0004\b\u000b\u0010\u0013J\u007f\u0010\t\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00062\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00172\u0006\u0010\u001a\u001a\u00020\u00062\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\b0\u001bj\b\u0012\u0004\u0012\u00020\b`\u001c2&\u0010\u001e\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\u0010H\u0000¢\u0006\u0004\b\t\u0010\u001fJ\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030 H\u0096\u0002¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\r¢\u0006\u0004\b#\u0010$J\r\u0010\u000b\u001a\u00020\u0014¢\u0006\u0004\b\u000b\u0010%J\u0015\u0010'\u001a\u00020&2\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b'\u0010(Jw\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00062\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u00062\u0016\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\b0\u001bj\b\u0012\u0004\u0012\u00020\b`\u001c2&\u0010\u001d\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\u0010H\u0000¢\u0006\u0004\b\u000b\u0010)R&\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\b0\u001bj\b\u0012\u0004\u0012\u00020\b`\u001c8\u0001@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b\t\u0010*R\u001e\u0010+\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00158\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010-R\u0016\u0010#\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010-R.\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00172\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00178\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b#\u0010/R\u001e\u00100\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b'\u0010-R6\u00103\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\u00108\u0001@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00104\u001a\u00020\u00068\u0001@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b0\u0010-R\u001e\u00101\u001a\u00020&2\u0006\u0010\u0007\u001a\u00020&8\u0001@BX\u0080\u000e¢\u0006\u0006\n\u0004\b3\u00105"}, d2 = {"Landroidx/compose/runtime/SlotTable;", "Landroidx/compose/runtime/tooling/CompositionData;", "", "Landroidx/compose/runtime/tooling/CompositionGroup;", "<init>", "()V", "", "p0", "Landroidx/compose/runtime/Anchor;", "IsEnabledMessageCompanion", "(I)Landroidx/compose/runtime/Anchor;", "ColorUtils", "(Landroidx/compose/runtime/Anchor;)I", "Landroidx/compose/runtime/SlotReader;", "Ljava/util/HashMap;", "Landroidx/compose/runtime/GroupSourceInformation;", "Lkotlin/collections/IsEnabledMessage;", "p1", "", "(Landroidx/compose/runtime/SlotReader;Ljava/util/HashMap;)V", "Landroidx/compose/runtime/SlotWriter;", "", "p2", "", "", "p3", "p4", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "p5", "p6", "(Landroidx/compose/runtime/SlotWriter;[II[Ljava/lang/Object;ILjava/util/ArrayList;Ljava/util/HashMap;)V", "", "iterator", "()Ljava/util/Iterator;", "FlutterError", "()Landroidx/compose/runtime/SlotReader;", "()Landroidx/compose/runtime/SlotWriter;", "", "ColorUtilsCompanion", "(Landroidx/compose/runtime/Anchor;)Z", "([II[Ljava/lang/Object;ILjava/util/ArrayList;Ljava/util/HashMap;)V", "Ljava/util/ArrayList;", "IsEnabledMessage", "[I", "I", "ToggleMessageCompanion", "[Ljava/lang/Object;", "WakelockPlusApiCompanion", "WakelockPlusApi", "Ljava/util/HashMap;", "Messages_gKt", "ToggleMessage", "Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SlotTable implements CompositionData, Iterable<CompositionGroup>, KMappedMarker {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    boolean WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private int FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    HashMap<Anchor, GroupSourceInformation> Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    int ToggleMessage;
    int[] IsEnabledMessage = new int[0];

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    Object[] ColorUtils = new Object[0];

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    ArrayList<Anchor> ColorUtilsCompanion = new ArrayList<>();

    public final SlotReader FlutterError() {
        if (this.WakelockPlusApi) {
            throw new IllegalStateException("Cannot read while a writer is pending".toString());
        }
        this.FlutterError++;
        return new SlotReader(this);
    }

    public final SlotWriter ColorUtils() {
        if (!(!this.WakelockPlusApi)) {
            ComposerKt.IsEnabledMessage("Cannot start a writer when another writer is pending".toString());
            throw new KotlinNothingValueException();
        }
        if (this.FlutterError <= 0) {
            this.WakelockPlusApi = true;
            this.ToggleMessage++;
            return new SlotWriter(this);
        }
        ComposerKt.IsEnabledMessage("Cannot start a writer when a reader is pending".toString());
        throw new KotlinNothingValueException();
    }

    public final void ColorUtils(SlotReader p0, HashMap<Anchor, GroupSourceInformation> p1) {
        int i;
        if (p0.getWakelockPlusApiCodec() != this || (i = this.FlutterError) <= 0) {
            ComposerKt.IsEnabledMessage("Unexpected reader close()".toString());
            throw new KotlinNothingValueException();
        }
        this.FlutterError = i - 1;
        if (p1 != null) {
            synchronized (this) {
                HashMap<Anchor, GroupSourceInformation> map = this.Messages_gKt;
                if (map != null) {
                    map.putAll(p1);
                } else {
                    this.Messages_gKt = p1;
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void IsEnabledMessageCompanion(SlotWriter p0, int[] p1, int p2, Object[] p3, int p4, ArrayList<Anchor> p5, HashMap<Anchor, GroupSourceInformation> p6) {
        if (p0.getICustomTabsCallback_Parcel() != this || !this.WakelockPlusApi) {
            throw new IllegalArgumentException("Unexpected writer close()".toString());
        }
        this.WakelockPlusApi = false;
        ColorUtils(p1, p2, p3, p4, p5, p6);
    }

    @Override // java.lang.Iterable
    public final Iterator<CompositionGroup> iterator() {
        return new GroupIterator(this, 0, this.IsEnabledMessageCompanion);
    }

    public final Anchor IsEnabledMessageCompanion(int p0) {
        int i;
        if (!(!this.WakelockPlusApi)) {
            ComposerKt.IsEnabledMessage("use active SlotWriter to create an anchor location instead".toString());
            throw new KotlinNothingValueException();
        }
        if (p0 >= 0 && p0 < (i = this.IsEnabledMessageCompanion)) {
            ArrayList<Anchor> arrayList = this.ColorUtilsCompanion;
            int iColorUtilsCompanion = SlotTableKt.ColorUtilsCompanion((ArrayList<Anchor>) arrayList, p0, i);
            if (iColorUtilsCompanion < 0) {
                Anchor anchor = new Anchor(p0);
                arrayList.add(-(iColorUtilsCompanion + 1), anchor);
                return anchor;
            }
            return arrayList.get(iColorUtilsCompanion);
        }
        throw new IllegalArgumentException("Parameter index is out of range".toString());
    }

    public final int ColorUtils(Anchor p0) {
        if (!(!this.WakelockPlusApi)) {
            ComposerKt.IsEnabledMessage("Use active SlotWriter to determine anchor location instead".toString());
            throw new KotlinNothingValueException();
        }
        if (p0.ColorUtilsCompanion == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Anchor refers to a group that was removed".toString());
        }
        return p0.ColorUtilsCompanion;
    }

    public final boolean ColorUtilsCompanion(Anchor p0) {
        if (p0.ColorUtilsCompanion != Integer.MIN_VALUE) {
            int iColorUtilsCompanion = SlotTableKt.ColorUtilsCompanion((ArrayList<Anchor>) this.ColorUtilsCompanion, p0.ColorUtilsCompanion, this.IsEnabledMessageCompanion);
            if (iColorUtilsCompanion >= 0 && Intrinsics.areEqual(this.ColorUtilsCompanion.get(iColorUtilsCompanion), p0)) {
                return true;
            }
        }
        return false;
    }

    public final void ColorUtils(int[] p0, int p1, Object[] p2, int p3, ArrayList<Anchor> p4, HashMap<Anchor, GroupSourceInformation> p5) {
        this.IsEnabledMessage = p0;
        this.IsEnabledMessageCompanion = p1;
        this.ColorUtils = p2;
        this.WakelockPlusApiCompanion = p3;
        this.ColorUtilsCompanion = p4;
        this.Messages_gKt = p5;
    }
}
