package androidx.compose.material3;

import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u00028\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u001d\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013R\u001d\u0010\u0011\u001a\u00020\u00028\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\u0013\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/TabPosition;", "", "Landroidx/compose/ui/unit/Dp;", "p0", "p1", "p2", "<init>", "(FFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "()F", "ColorUtilsCompanion", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TabPosition {
    final float ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final float IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    private TabPosition(float f, float f2, float f3) {
        this.ColorUtils = f;
        this.IsEnabledMessage = f2;
        this.ColorUtilsCompanion = f3;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof TabPosition)) {
            return false;
        }
        TabPosition tabPosition = (TabPosition) p0;
        return Dp.ColorUtils(this.ColorUtils, tabPosition.ColorUtils) && Dp.ColorUtils(this.IsEnabledMessage, tabPosition.IsEnabledMessage) && Dp.ColorUtils(this.ColorUtilsCompanion, tabPosition.ColorUtilsCompanion);
    }

    public final int hashCode() {
        int iIsEnabledMessage = Dp.IsEnabledMessage(this.ColorUtils);
        return (((iIsEnabledMessage * 31) + Dp.IsEnabledMessage(this.IsEnabledMessage)) * 31) + Dp.IsEnabledMessage(this.ColorUtilsCompanion);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TabPosition(left=");
        sb.append((Object) Dp.ColorUtilsCompanion(this.ColorUtils));
        sb.append(", right=");
        sb.append((Object) Dp.ColorUtilsCompanion(Dp.FlutterError(this.ColorUtils + this.IsEnabledMessage)));
        sb.append(", width=");
        sb.append((Object) Dp.ColorUtilsCompanion(this.IsEnabledMessage));
        sb.append(", contentWidth=");
        sb.append((Object) Dp.ColorUtilsCompanion(this.ColorUtilsCompanion));
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final float getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final float getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final float getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public /* synthetic */ TabPosition(float f, float f2, float f3, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3);
    }
}
