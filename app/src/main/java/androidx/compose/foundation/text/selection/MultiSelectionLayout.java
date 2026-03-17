package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.selection.Selection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0002\u0018\u00002\u00020\u0001BK\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\u00022\u0006\u0010\u0005\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0011\u001a\u00020\u00142\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00140\u0013H\u0016¢\u0006\u0004\b\u0011\u0010\u0015J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ?\u0010\u0017\u001a\u00020\u0014*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\u001e2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u001fR\u0014\u0010\u0019\u001a\u00020 8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010!\u001a\u00020\u00078WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010#R\u0014\u0010$\u001a\u00020\u00078WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010#R\u001a\u0010\u0011\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b!\u0010%\u001a\u0004\b\u0017\u0010&R\u0014\u0010\u0017\u001a\u00020\u00078WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010#R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010'R\u001a\u0010,\u001a\u00020\u000b8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0011\u0010)\u001a\u0004\b*\u0010+R\u001c\u00100\u001a\u0004\u0018\u00010\r8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0019\u0010-\u001a\u0004\b.\u0010/R \u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b$\u00101R\u0014\u0010.\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010&R\u0014\u00102\u001a\u00020\u00078WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010#R\u001a\u00103\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b.\u0010%\u001a\u0004\b0\u0010&"}, d2 = {"Landroidx/compose/foundation/text/selection/MultiSelectionLayout;", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "", "", "", "p0", "", "Landroidx/compose/foundation/text/selection/SelectableInfo;", "p1", "p2", "p3", "", "p4", "Landroidx/compose/foundation/text/selection/Selection;", "p5", "<init>", "(Ljava/util/Map;Ljava/util/List;IIZLandroidx/compose/foundation/text/selection/Selection;)V", "ColorUtilsCompanion", "(Landroidx/compose/foundation/text/selection/Selection;)Ljava/util/Map;", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;)V", "(J)I", "IsEnabledMessage", "(Landroidx/compose/foundation/text/selection/SelectionLayout;)Z", "IsEnabledMessageCompanion", "(IZ)I", "", "toString", "()Ljava/lang/String;", "", "(Ljava/util/Map;Landroidx/compose/foundation/text/selection/Selection;Landroidx/compose/foundation/text/selection/SelectableInfo;II)V", "Landroidx/compose/foundation/text/selection/CrossStatus;", "ColorUtils", "()Landroidx/compose/foundation/text/selection/CrossStatus;", "()Landroidx/compose/foundation/text/selection/SelectableInfo;", "FlutterError", "I", "()I", "Ljava/util/List;", "WakelockPlusApi", "Z", "WakelockPlusApiCompanion", "()Z", "ToggleMessageCompanion", "Landroidx/compose/foundation/text/selection/Selection;", "Messages_gKt", "()Landroidx/compose/foundation/text/selection/Selection;", "ToggleMessage", "Ljava/util/Map;", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanionExternalSyntheticLambda0"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class MultiSelectionLayout implements SelectionLayout {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Map<Long, Integer> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final List<SelectableInfo> WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Selection ToggleMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final int WakelockPlusApiCompanionExternalSyntheticLambda0;

    public MultiSelectionLayout(Map<Long, Integer> map, List<SelectableInfo> list, int i, int i2, boolean z, Selection selection) {
        this.WakelockPlusApiCompanion = map;
        this.WakelockPlusApi = list;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i;
        this.ColorUtilsCompanion = i2;
        this.ToggleMessageCompanion = z;
        this.ToggleMessage = selection;
        if (list.size() > 1) {
            return;
        }
        StringBuilder sb = new StringBuilder("MultiSelectionLayout requires an infoList size greater than 1, was ");
        sb.append(list.size());
        sb.append('.');
        throw new IllegalStateException(sb.toString().toString());
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final int ToggleMessageCompanion() {
        return this.WakelockPlusApi.size();
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final CrossStatus ColorUtils() {
        return getArtificialStackFrames() < getFlutterError() ? CrossStatus.NOT_CROSSED : getArtificialStackFrames() > getFlutterError() ? CrossStatus.CROSSED : this.WakelockPlusApi.get(getArtificialStackFrames() / 2).ColorUtilsCompanion();
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final SelectableInfo WakelockPlusApi() {
        return this.WakelockPlusApi.get(IsEnabledMessageCompanion(getArtificialStackFrames(), true));
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final SelectableInfo IsEnabledMessageCompanion() {
        return this.WakelockPlusApi.get(IsEnabledMessageCompanion(getFlutterError(), false));
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    public final SelectableInfo getMessages_gKt() {
        if (getWakelockPlusApiCompanion()) {
            return this.WakelockPlusApi.get(IsEnabledMessageCompanion(getArtificialStackFrames(), true));
        }
        return this.WakelockPlusApi.get(IsEnabledMessageCompanion(getFlutterError(), false));
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final SelectableInfo FlutterError() {
        if (ColorUtils() == CrossStatus.CROSSED) {
            return this.WakelockPlusApi.get(IsEnabledMessageCompanion(getFlutterError(), false));
        }
        return this.WakelockPlusApi.get(IsEnabledMessageCompanion(getArtificialStackFrames(), true));
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final boolean IsEnabledMessage(SelectionLayout p0) {
        if (getToggleMessageCompanion() != null && p0 != null && (p0 instanceof MultiSelectionLayout)) {
            MultiSelectionLayout multiSelectionLayout = (MultiSelectionLayout) p0;
            if (getWakelockPlusApiCompanion() == multiSelectionLayout.getWakelockPlusApiCompanion() && getArtificialStackFrames() == multiSelectionLayout.getArtificialStackFrames() && getFlutterError() == multiSelectionLayout.getFlutterError() && this.WakelockPlusApi.size() == multiSelectionLayout.WakelockPlusApi.size()) {
                int size = this.WakelockPlusApi.size();
                for (int i = 0; i < size; i++) {
                    if (!this.WakelockPlusApi.get(i).FlutterError(multiSelectionLayout.WakelockPlusApi.get(i))) {
                    }
                }
                return false;
            }
        }
        return true;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final Map<Long, Selection> ColorUtilsCompanion(final Selection p0) {
        SelectableInfo selectableInfo;
        SelectableInfo selectableInfo2;
        SelectableInfo selectableInfo3;
        if (p0.getFlutterError().getIsEnabledMessage() == p0.getColorUtilsCompanion().getIsEnabledMessage()) {
            if ((!p0.getIsEnabledMessageCompanion() || p0.getFlutterError().getColorUtilsCompanion() < p0.getColorUtilsCompanion().getColorUtilsCompanion()) && (p0.getIsEnabledMessageCompanion() || p0.getFlutterError().getColorUtilsCompanion() > p0.getColorUtilsCompanion().getColorUtilsCompanion())) {
                StringBuilder sb = new StringBuilder("unexpectedly miss-crossed selection: ");
                sb.append(p0);
                throw new IllegalStateException(sb.toString().toString());
            }
            return MapsKt.mapOf(TuplesKt.to(Long.valueOf(p0.getFlutterError().getIsEnabledMessage()), p0));
        }
        final Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        Selection.AnchorInfo colorUtilsCompanion = p0.getIsEnabledMessageCompanion() ? p0.getColorUtilsCompanion() : p0.getFlutterError();
        if (ColorUtils() == CrossStatus.CROSSED) {
            selectableInfo = this.WakelockPlusApi.get(IsEnabledMessageCompanion(getFlutterError(), false));
        } else {
            selectableInfo = this.WakelockPlusApi.get(IsEnabledMessageCompanion(getArtificialStackFrames(), true));
        }
        int colorUtilsCompanion2 = colorUtilsCompanion.getColorUtilsCompanion();
        if (ColorUtils() == CrossStatus.CROSSED) {
            selectableInfo2 = this.WakelockPlusApi.get(IsEnabledMessageCompanion(getFlutterError(), false));
        } else {
            selectableInfo2 = this.WakelockPlusApi.get(IsEnabledMessageCompanion(getArtificialStackFrames(), true));
        }
        IsEnabledMessage(mapCreateMapBuilder, p0, selectableInfo, colorUtilsCompanion2, selectableInfo2.ToggleMessageCompanion.getIsEnabledMessageCompanion().getWakelockPlusApiCodec().getColorUtils().length());
        ColorUtilsCompanion(new Function1<SelectableInfo, Unit>() { // from class: androidx.compose.foundation.text.selection.MultiSelectionLayout$createSubSelections$2$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(SelectableInfo selectableInfo4) {
                ColorUtils(selectableInfo4);
                return Unit.INSTANCE;
            }

            public final void ColorUtils(SelectableInfo selectableInfo4) {
                MultiSelectionLayout.IsEnabledMessage(mapCreateMapBuilder, p0, selectableInfo4, 0, selectableInfo4.ToggleMessageCompanion.getIsEnabledMessageCompanion().getWakelockPlusApiCodec().getColorUtils().length());
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        Selection.AnchorInfo flutterError = p0.getIsEnabledMessageCompanion() ? p0.getFlutterError() : p0.getColorUtilsCompanion();
        if (ColorUtils() == CrossStatus.CROSSED) {
            selectableInfo3 = this.WakelockPlusApi.get(IsEnabledMessageCompanion(getArtificialStackFrames(), true));
        } else {
            selectableInfo3 = this.WakelockPlusApi.get(IsEnabledMessageCompanion(getFlutterError(), false));
        }
        IsEnabledMessage(mapCreateMapBuilder, p0, selectableInfo3, 0, flutterError.getColorUtilsCompanion());
        return MapsKt.build(mapCreateMapBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void IsEnabledMessage(Map<Long, Selection> map, Selection selection, SelectableInfo selectableInfo, int i, int i2) {
        Selection selectionIsEnabledMessageCompanion;
        if (selection.getIsEnabledMessageCompanion()) {
            selectionIsEnabledMessageCompanion = selectableInfo.IsEnabledMessageCompanion(i2, i);
        } else {
            selectionIsEnabledMessageCompanion = selectableInfo.IsEnabledMessageCompanion(i, i2);
        }
        if (i > i2) {
            StringBuilder sb = new StringBuilder("minOffset should be less than or equal to maxOffset: ");
            sb.append(selectionIsEnabledMessageCompanion);
            throw new IllegalStateException(sb.toString().toString());
        }
        map.put(Long.valueOf(selectableInfo.getIsEnabledMessage()), selectionIsEnabledMessageCompanion);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MultiSelectionLayout(isStartHandle=");
        sb.append(getWakelockPlusApiCompanion());
        sb.append(", startPosition=");
        boolean z = true;
        sb.append((getArtificialStackFrames() + 1) / 2.0f);
        sb.append(", endPosition=");
        sb.append((getFlutterError() + 1) / 2.0f);
        sb.append(", crossed=");
        sb.append(ColorUtils());
        sb.append(", infos=");
        StringBuilder sb2 = new StringBuilder("[\n\t");
        List<SelectableInfo> list = this.WakelockPlusApi;
        int size = list.size();
        int i = 0;
        while (i < size) {
            SelectableInfo selectableInfo = list.get(i);
            if (z) {
                z = false;
            } else {
                sb2.append(",\n\t");
            }
            StringBuilder sb3 = new StringBuilder();
            i++;
            sb3.append(i);
            sb3.append(" -> ");
            sb3.append(selectableInfo);
            sb2.append(sb3.toString());
        }
        sb2.append("\n]");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        sb.append(string);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int IsEnabledMessageCompanion(int r5, boolean r6) {
        /*
            r4 = this;
            androidx.compose.foundation.text.selection.CrossStatus r0 = r4.ColorUtils()
            int[] r1 = androidx.compose.foundation.text.selection.MultiSelectionLayout.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 2
            r2 = 1
            if (r0 == r2) goto L1f
            if (r0 == r1) goto L20
            r3 = 3
            if (r0 != r3) goto L19
            if (r6 == 0) goto L1f
            r6 = 0
            goto L20
        L19:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L1f:
            r6 = r2
        L20:
            r6 = r6 ^ r2
            int r5 = r5 - r6
            int r5 = r5 / r1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.MultiSelectionLayout.IsEnabledMessageCompanion(int, boolean):int");
    }

    private final int ColorUtilsCompanion(long p0) {
        Integer num = this.WakelockPlusApiCompanion.get(Long.valueOf(p0));
        if (num != null) {
            return num.intValue();
        }
        StringBuilder sb = new StringBuilder("Invalid selectableId: ");
        sb.append(p0);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final void ColorUtilsCompanion(Function1<? super SelectableInfo, Unit> p0) {
        SelectableInfo selectableInfo;
        SelectableInfo selectableInfo2;
        if (ColorUtils() == CrossStatus.CROSSED) {
            selectableInfo = this.WakelockPlusApi.get(IsEnabledMessageCompanion(getFlutterError(), false));
        } else {
            selectableInfo = this.WakelockPlusApi.get(IsEnabledMessageCompanion(getArtificialStackFrames(), true));
        }
        int iColorUtilsCompanion = ColorUtilsCompanion(selectableInfo.getIsEnabledMessage());
        if (ColorUtils() == CrossStatus.CROSSED) {
            selectableInfo2 = this.WakelockPlusApi.get(IsEnabledMessageCompanion(getArtificialStackFrames(), true));
        } else {
            selectableInfo2 = this.WakelockPlusApi.get(IsEnabledMessageCompanion(getFlutterError(), false));
        }
        int iColorUtilsCompanion2 = ColorUtilsCompanion(selectableInfo2.getIsEnabledMessage());
        int i = iColorUtilsCompanion + 1;
        if (i >= iColorUtilsCompanion2) {
            return;
        }
        while (i < iColorUtilsCompanion2) {
            p0.invoke(this.WakelockPlusApi.get(i));
            i++;
        }
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final boolean getWakelockPlusApiCompanion() {
        return this.ToggleMessageCompanion;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final int getArtificialStackFrames() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CrossStatus.values().length];
            try {
                iArr[CrossStatus.COLLAPSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CrossStatus.NOT_CROSSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CrossStatus.CROSSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final Selection getToggleMessageCompanion() {
        return this.ToggleMessage;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getFlutterError() {
        return this.ColorUtilsCompanion;
    }
}
