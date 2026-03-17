package androidx.compose.material3;

import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B1\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0017\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0017\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/ButtonElevation;", "", "Landroidx/compose/ui/unit/Dp;", "p0", "p1", "p2", "p3", "p4", "<init>", "(FFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ButtonElevation {
    final float ColorUtils;
    final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final float IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final float FlutterError;
    final float IsEnabledMessageCompanion;

    private ButtonElevation(float f, float f2, float f3, float f4, float f5) {
        this.IsEnabledMessage = f;
        this.FlutterError = f2;
        this.ColorUtilsCompanion = f3;
        this.ColorUtils = f4;
        this.IsEnabledMessageCompanion = f5;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || !(p0 instanceof ButtonElevation)) {
            return false;
        }
        ButtonElevation buttonElevation = (ButtonElevation) p0;
        return Dp.ColorUtils(this.IsEnabledMessage, buttonElevation.IsEnabledMessage) && Dp.ColorUtils(this.FlutterError, buttonElevation.FlutterError) && Dp.ColorUtils(this.ColorUtilsCompanion, buttonElevation.ColorUtilsCompanion) && Dp.ColorUtils(this.ColorUtils, buttonElevation.ColorUtils) && Dp.ColorUtils(this.IsEnabledMessageCompanion, buttonElevation.IsEnabledMessageCompanion);
    }

    public final int hashCode() {
        int iIsEnabledMessage = Dp.IsEnabledMessage(this.IsEnabledMessage);
        int iIsEnabledMessage2 = Dp.IsEnabledMessage(this.FlutterError);
        int iIsEnabledMessage3 = Dp.IsEnabledMessage(this.ColorUtilsCompanion);
        return (((((((iIsEnabledMessage * 31) + iIsEnabledMessage2) * 31) + iIsEnabledMessage3) * 31) + Dp.IsEnabledMessage(this.ColorUtils)) * 31) + Dp.IsEnabledMessage(this.IsEnabledMessageCompanion);
    }

    public /* synthetic */ ButtonElevation(float f, float f2, float f3, float f4, float f5, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, f5);
    }
}
