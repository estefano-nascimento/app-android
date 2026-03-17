package androidx.compose.material;

import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0080\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ2\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0003\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001c\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u001fR#\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\u0006\n\u0004\b \u0010!\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/material/DropdownMenuPositionProvider;", "Landroidx/compose/ui/window/PopupPositionProvider;", "Landroidx/compose/ui/unit/DpOffset;", "p0", "Landroidx/compose/ui/unit/Density;", "p1", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/IntRect;", "", "p2", "<init>", "(JLandroidx/compose/ui/unit/Density;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/ui/unit/LayoutDirection;", "p3", "Landroidx/compose/ui/unit/IntOffset;", "ColorUtils", "(Landroidx/compose/ui/unit/IntRect;JLandroidx/compose/ui/unit/LayoutDirection;J)J", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "J", "ColorUtilsCompanion", "Landroidx/compose/ui/unit/Density;", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function2;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class DropdownMenuPositionProvider implements PopupPositionProvider {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Density IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final long ColorUtilsCompanion;
    private final Function2<IntRect, IntRect, Unit> IsEnabledMessageCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    private DropdownMenuPositionProvider(long j, Density density, Function2<? super IntRect, ? super IntRect, Unit> function2) {
        this.ColorUtilsCompanion = j;
        this.IsEnabledMessage = density;
        this.IsEnabledMessageCompanion = function2;
    }

    /* JADX INFO: renamed from: androidx.compose.material.DropdownMenuPositionProvider$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/unit/IntRect;", "p0", "p1", "", "ColorUtils", "(Landroidx/compose/ui/unit/IntRect;Landroidx/compose/ui/unit/IntRect;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function2<IntRect, IntRect, Unit> {
        public static final AnonymousClass1 ColorUtilsCompanion = new AnonymousClass1();

        public final void ColorUtils(IntRect intRect, IntRect intRect2) {
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Unit invoke(IntRect intRect, IntRect intRect2) {
            ColorUtils(intRect, intRect2);
            return Unit.INSTANCE;
        }

        AnonymousClass1() {
            super(2);
        }
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    public final long ColorUtils(IntRect p0, long p1, LayoutDirection p2, long p3) {
        Sequence sequenceSequenceOf;
        Object obj;
        Object next;
        int iColorUtils = this.IsEnabledMessage.ColorUtils(MenuKt.FlutterError());
        int iColorUtils2 = this.IsEnabledMessage.ColorUtils(DpOffset.FlutterError(this.ColorUtilsCompanion)) * (p2 == LayoutDirection.Ltr ? 1 : -1);
        int iColorUtils3 = this.IsEnabledMessage.ColorUtils(DpOffset.ColorUtils(this.ColorUtilsCompanion));
        int colorUtilsCompanion = p0.getColorUtilsCompanion() + iColorUtils2;
        int isEnabledMessage = (p0.getIsEnabledMessage() - IntSize.ColorUtilsCompanion(p3)) + iColorUtils2;
        int iColorUtilsCompanion = IntSize.ColorUtilsCompanion(p1) - IntSize.ColorUtilsCompanion(p3);
        if (p2 == LayoutDirection.Ltr) {
            Integer[] numArr = new Integer[3];
            numArr[0] = Integer.valueOf(colorUtilsCompanion);
            numArr[1] = Integer.valueOf(isEnabledMessage);
            if (p0.getColorUtilsCompanion() < 0) {
                iColorUtilsCompanion = 0;
            }
            numArr[2] = Integer.valueOf(iColorUtilsCompanion);
            sequenceSequenceOf = SequencesKt.sequenceOf(numArr);
        } else {
            Integer[] numArr2 = new Integer[3];
            numArr2[0] = Integer.valueOf(isEnabledMessage);
            numArr2[1] = Integer.valueOf(colorUtilsCompanion);
            if (p0.getIsEnabledMessage() <= IntSize.ColorUtilsCompanion(p1)) {
                iColorUtilsCompanion = 0;
            }
            numArr2[2] = Integer.valueOf(iColorUtilsCompanion);
            sequenceSequenceOf = SequencesKt.sequenceOf(numArr2);
        }
        Iterator it = sequenceSequenceOf.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            int iIntValue = ((Number) next).intValue();
            if (iIntValue >= 0 && iIntValue + IntSize.ColorUtilsCompanion(p3) <= IntSize.ColorUtilsCompanion(p1)) {
                break;
            }
        }
        Integer num = (Integer) next;
        if (num != null) {
            isEnabledMessage = num.intValue();
        }
        int iMax = Math.max(p0.getIsEnabledMessageCompanion() + iColorUtils3, iColorUtils);
        int colorUtils = (p0.getColorUtils() - IntSize.IsEnabledMessageCompanion(p3)) + iColorUtils3;
        Iterator it2 = SequencesKt.sequenceOf(Integer.valueOf(iMax), Integer.valueOf(colorUtils), Integer.valueOf((p0.getColorUtils() - (IntSize.IsEnabledMessageCompanion(p3) / 2)) + iColorUtils3), Integer.valueOf((IntSize.IsEnabledMessageCompanion(p1) - IntSize.IsEnabledMessageCompanion(p3)) - iColorUtils)).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            int iIntValue2 = ((Number) next2).intValue();
            if (iIntValue2 >= iColorUtils && iIntValue2 + IntSize.IsEnabledMessageCompanion(p3) <= IntSize.IsEnabledMessageCompanion(p1) - iColorUtils) {
                obj = next2;
                break;
            }
        }
        Integer num2 = (Integer) obj;
        if (num2 != null) {
            colorUtils = num2.intValue();
        }
        this.IsEnabledMessageCompanion.invoke(p0, new IntRect(isEnabledMessage, colorUtils, IntSize.ColorUtilsCompanion(p3) + isEnabledMessage, IntSize.IsEnabledMessageCompanion(p3) + colorUtils));
        return IntOffsetKt.ColorUtilsCompanion(isEnabledMessage, colorUtils);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DropdownMenuPositionProvider(ColorUtilsCompanion=");
        sb.append((Object) DpOffset.WakelockPlusApiCompanion(this.ColorUtilsCompanion));
        sb.append(", IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((DpOffset.IsEnabledMessageCompanion(this.ColorUtilsCompanion) * 31) + this.IsEnabledMessage.hashCode()) * 31) + this.IsEnabledMessageCompanion.hashCode();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof DropdownMenuPositionProvider)) {
            return false;
        }
        DropdownMenuPositionProvider dropdownMenuPositionProvider = (DropdownMenuPositionProvider) p0;
        return DpOffset.IsEnabledMessageCompanion(this.ColorUtilsCompanion, dropdownMenuPositionProvider.ColorUtilsCompanion) && Intrinsics.areEqual(this.IsEnabledMessage, dropdownMenuPositionProvider.IsEnabledMessage) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, dropdownMenuPositionProvider.IsEnabledMessageCompanion);
    }

    public /* synthetic */ DropdownMenuPositionProvider(long j, Density density, Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, density, function2);
    }
}
