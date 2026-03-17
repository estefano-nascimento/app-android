package androidx.compose.material3;

import androidx.compose.material3.MenuPosition;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\b\u0080\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012$\b\u0002\u0010\f\u001a\u001e\u0012\t\u0012\u00070\t¢\u0006\u0002\b\n\u0012\t\u0012\u00070\t¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\r\u0010\u000eJ2\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0003\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001eR\u0014\u0010!\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0014\u0010\u0012\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b\"\u0010#R\u0011\u0010 \u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u001f\u0010$R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'R-\u0010,\u001a\u001e\u0012\t\u0012\u00070\t¢\u0006\u0002\b\n\u0012\t\u0012\u00070\t¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\u000b0\b8\u0006¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010)\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010'R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010'R\u0014\u0010.\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u001eR\u0014\u0010/\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u001eR\u0011\u00102\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b0\u00101\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/DropdownMenuPositionProvider;", "Landroidx/compose/ui/window/PopupPositionProvider;", "Landroidx/compose/ui/unit/DpOffset;", "p0", "Landroidx/compose/ui/unit/Density;", "p1", "", "p2", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/IntRect;", "Lkotlin/ParameterName;", "", "p3", "<init>", "(JLandroidx/compose/ui/unit/Density;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/IntOffset;", "ColorUtils", "(Landroidx/compose/ui/unit/IntRect;JLandroidx/compose/ui/unit/LayoutDirection;J)J", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/material3/MenuPosition$Vertical;", "Landroidx/compose/material3/MenuPosition$Vertical;", "FlutterError", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "IsEnabledMessage", "J", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/material3/MenuPosition$Horizontal;", "WakelockPlusApi", "Landroidx/compose/material3/MenuPosition$Horizontal;", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "ToggleMessage", "Lkotlin/jvm/functions/Function2;", "Messages_gKt", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCodec", "I", "ArtificialStackFrames"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class DropdownMenuPositionProvider implements PopupPositionProvider {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MenuPosition.Vertical FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MenuPosition.Vertical ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Density IsEnabledMessageCompanion;
    private final long IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MenuPosition.Vertical ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final MenuPosition.Horizontal ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Function2<IntRect, IntRect, Unit> Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final MenuPosition.Horizontal ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MenuPosition.Horizontal WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final int ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final MenuPosition.Horizontal WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final MenuPosition.Vertical WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final MenuPosition.Vertical WakelockPlusApiCompanioncodec2;

    /* JADX WARN: Multi-variable type inference failed */
    private DropdownMenuPositionProvider(long j, Density density, int i, Function2<? super IntRect, ? super IntRect, Unit> function2) {
        this.IsEnabledMessage = j;
        this.IsEnabledMessageCompanion = density;
        this.ArtificialStackFrames = i;
        this.Messages_gKt = function2;
        int iColorUtils = density.ColorUtils(DpOffset.FlutterError(j));
        MenuPosition menuPosition = MenuPosition.INSTANCE;
        this.WakelockPlusApi = MenuPosition.ColorUtils(iColorUtils);
        MenuPosition menuPosition2 = MenuPosition.INSTANCE;
        this.WakelockPlusApiCompanion = MenuPosition.FlutterError(iColorUtils);
        MenuPosition menuPosition3 = MenuPosition.INSTANCE;
        this.ToggleMessage = MenuPosition.ColorUtils();
        MenuPosition menuPosition4 = MenuPosition.INSTANCE;
        this.ToggleMessageCompanion = MenuPosition.IsEnabledMessageCompanion();
        int iColorUtils2 = density.ColorUtils(DpOffset.ColorUtils(j));
        MenuPosition menuPosition5 = MenuPosition.INSTANCE;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = MenuPosition.Messages_gKt(iColorUtils2);
        MenuPosition menuPosition6 = MenuPosition.INSTANCE;
        this.FlutterError = MenuPosition.IsEnabledMessageCompanion(iColorUtils2);
        MenuPosition menuPosition7 = MenuPosition.INSTANCE;
        this.ColorUtils = MenuPosition.ColorUtilsCompanion(iColorUtils2);
        MenuPosition menuPosition8 = MenuPosition.INSTANCE;
        this.WakelockPlusApiCompanioncodec2 = MenuPosition.ToggleMessage(i);
        MenuPosition menuPosition9 = MenuPosition.INSTANCE;
        this.ColorUtilsCompanion = MenuPosition.IsEnabledMessage(i);
    }

    public /* synthetic */ DropdownMenuPositionProvider(long j, Density density, int i, AnonymousClass2 anonymousClass2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, density, (i2 & 4) != 0 ? density.ColorUtils(MenuKt.ColorUtils()) : i, (i2 & 8) != 0 ? new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.DropdownMenuPositionProvider.2
            public final void ColorUtilsCompanion(IntRect intRect, IntRect intRect2) {
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(IntRect intRect, IntRect intRect2) {
                ColorUtilsCompanion(intRect, intRect2);
                return Unit.INSTANCE;
            }
        } : anonymousClass2, null);
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    public final long ColorUtils(IntRect p0, long p1, LayoutDirection p2, long p3) {
        Object obj;
        Object obj2;
        MenuPosition.Horizontal[] horizontalArr = new MenuPosition.Horizontal[3];
        int i = 0;
        horizontalArr[0] = this.WakelockPlusApi;
        horizontalArr[1] = this.WakelockPlusApiCompanion;
        horizontalArr[2] = IntOffset.ColorUtilsCompanion(IntOffsetKt.ColorUtilsCompanion(p0.ColorUtilsCompanion + ((p0.IsEnabledMessage - p0.ColorUtilsCompanion) / 2), p0.ColorUtils + ((p0.IsEnabledMessageCompanion - p0.ColorUtils) / 2))) < IntSize.ColorUtilsCompanion(p1) / 2 ? this.ToggleMessage : this.ToggleMessageCompanion;
        List listListOf = CollectionsKt.listOf((Object[]) horizontalArr);
        ArrayList arrayList = new ArrayList(listListOf.size());
        int size = listListOf.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(Integer.valueOf(((MenuPosition.Horizontal) listListOf.get(i2)).IsEnabledMessage(p0, p1, IntSize.ColorUtilsCompanion(p3), p2)));
        }
        ArrayList arrayList2 = arrayList;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (true) {
            obj = null;
            if (i3 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = arrayList2.get(i3);
            int iIntValue = ((Number) obj2).intValue();
            if (iIntValue >= 0 && iIntValue + IntSize.ColorUtilsCompanion(p3) <= IntSize.ColorUtilsCompanion(p1)) {
                break;
            }
            i3++;
        }
        Integer num = (Integer) obj2;
        int iIntValue2 = num != null ? num.intValue() : ((Number) CollectionsKt.last((List) arrayList2)).intValue();
        MenuPosition.Vertical[] verticalArr = new MenuPosition.Vertical[4];
        verticalArr[0] = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        verticalArr[1] = this.FlutterError;
        verticalArr[2] = this.ColorUtils;
        verticalArr[3] = IntOffset.ToggleMessageCompanion(IntOffsetKt.ColorUtilsCompanion(p0.ColorUtilsCompanion + ((p0.IsEnabledMessage - p0.ColorUtilsCompanion) / 2), p0.ColorUtils + ((p0.IsEnabledMessageCompanion - p0.ColorUtils) / 2))) < IntSize.IsEnabledMessageCompanion(p1) / 2 ? this.WakelockPlusApiCompanioncodec2 : this.ColorUtilsCompanion;
        List listListOf2 = CollectionsKt.listOf((Object[]) verticalArr);
        ArrayList arrayList3 = new ArrayList(listListOf2.size());
        int size3 = listListOf2.size();
        for (int i4 = 0; i4 < size3; i4++) {
            arrayList3.add(Integer.valueOf(((MenuPosition.Vertical) listListOf2.get(i4)).FlutterError(p0, p1, IntSize.IsEnabledMessageCompanion(p3))));
        }
        ArrayList arrayList4 = arrayList3;
        int size4 = arrayList4.size();
        while (true) {
            if (i >= size4) {
                break;
            }
            Object obj3 = arrayList4.get(i);
            int iIntValue3 = ((Number) obj3).intValue();
            if (iIntValue3 >= this.ArtificialStackFrames && iIntValue3 + IntSize.IsEnabledMessageCompanion(p3) <= IntSize.IsEnabledMessageCompanion(p1) - this.ArtificialStackFrames) {
                obj = obj3;
                break;
            }
            i++;
        }
        Integer num2 = (Integer) obj;
        long jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(iIntValue2, num2 != null ? num2.intValue() : ((Number) CollectionsKt.last((List) arrayList4)).intValue());
        this.Messages_gKt.invoke(p0, IntRectKt.IsEnabledMessageCompanion(jColorUtilsCompanion, p3));
        return jColorUtilsCompanion;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DropdownMenuPositionProvider(IsEnabledMessage=");
        sb.append((Object) DpOffset.WakelockPlusApiCompanion(this.IsEnabledMessage));
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", ArtificialStackFrames=");
        sb.append(this.ArtificialStackFrames);
        sb.append(", Messages_gKt=");
        sb.append(this.Messages_gKt);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((((DpOffset.IsEnabledMessageCompanion(this.IsEnabledMessage) * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + this.ArtificialStackFrames) * 31) + this.Messages_gKt.hashCode();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof DropdownMenuPositionProvider)) {
            return false;
        }
        DropdownMenuPositionProvider dropdownMenuPositionProvider = (DropdownMenuPositionProvider) p0;
        return DpOffset.IsEnabledMessageCompanion(this.IsEnabledMessage, dropdownMenuPositionProvider.IsEnabledMessage) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, dropdownMenuPositionProvider.IsEnabledMessageCompanion) && this.ArtificialStackFrames == dropdownMenuPositionProvider.ArtificialStackFrames && Intrinsics.areEqual(this.Messages_gKt, dropdownMenuPositionProvider.Messages_gKt);
    }

    public /* synthetic */ DropdownMenuPositionProvider(long j, Density density, int i, Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, density, i, function2);
    }
}
