package androidx.compose.ui.autofill;

import androidx.compose.ui.geometry.Rect;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0007¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\r\u001a\u0004\u0018\u00010\u000f8\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\r\u0010\u0010R(\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017"}, d2 = {"Landroidx/compose/ui/autofill/AutofillNode;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "Landroidx/compose/ui/autofill/AutofillType;", "IsEnabledMessage", "Ljava/util/List;", "IsEnabledMessageCompanion", "()Ljava/util/List;", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/geometry/Rect;", "Lkotlin/Function1;", "", "", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function1;", "ColorUtils", "()Lkotlin/jvm/functions/Function1;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AutofillNode {
    public static final int FlutterError = 8;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function1<String, Unit> ColorUtils;
    private final List<AutofillType> IsEnabledMessage;
    Rect IsEnabledMessageCompanion;

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof AutofillNode)) {
            return false;
        }
        AutofillNode autofillNode = (AutofillNode) p0;
        return Intrinsics.areEqual(this.IsEnabledMessage, autofillNode.IsEnabledMessage) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, autofillNode.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.ColorUtils, autofillNode.ColorUtils);
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessage.hashCode();
        Rect rect = this.IsEnabledMessageCompanion;
        int iHashCode2 = rect != null ? rect.hashCode() : 0;
        Function1<String, Unit> function1 = this.ColorUtils;
        return (((iHashCode * 31) + iHashCode2) * 31) + (function1 != null ? function1.hashCode() : 0);
    }

    public final Function1<String, Unit> ColorUtils() {
        return this.ColorUtils;
    }

    public final List<AutofillType> IsEnabledMessageCompanion() {
        return this.IsEnabledMessage;
    }
}
