package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0001\nJ\u0012\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\bJ\u0012\u0010\t\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0004ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/layout/PaddingValues;", "", "Landroidx/compose/ui/unit/Dp;", "IsEnabledMessageCompanion", "()F", "Landroidx/compose/ui/unit/LayoutDirection;", "p0", "ColorUtilsCompanion", "(Landroidx/compose/ui/unit/LayoutDirection;)F", "ColorUtils", "Absolute"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface PaddingValues {
    /* JADX INFO: renamed from: ColorUtils */
    float getColorUtilsCompanion();

    float ColorUtilsCompanion(LayoutDirection p0);

    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    float getIsEnabledMessage();

    float IsEnabledMessageCompanion(LayoutDirection p0);

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\bJ\u0012\u0010\t\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0004J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0001¢\u0006\u0006\n\u0004\b\t\u0010\u0015R\u0017\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/layout/PaddingValues$Absolute;", "Landroidx/compose/foundation/layout/PaddingValues;", "Landroidx/compose/ui/unit/Dp;", "IsEnabledMessageCompanion", "()F", "Landroidx/compose/ui/unit/LayoutDirection;", "p0", "ColorUtilsCompanion", "(Landroidx/compose/ui/unit/LayoutDirection;)F", "ColorUtils", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Absolute implements PaddingValues {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final float IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final float ColorUtilsCompanion;
        private final float IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final float FlutterError;

        public final boolean equals(Object p0) {
            if (!(p0 instanceof Absolute)) {
                return false;
            }
            Absolute absolute = (Absolute) p0;
            return Dp.ColorUtils(this.IsEnabledMessageCompanion, absolute.IsEnabledMessageCompanion) && Dp.ColorUtils(this.ColorUtilsCompanion, absolute.ColorUtilsCompanion) && Dp.ColorUtils(this.FlutterError, absolute.FlutterError) && Dp.ColorUtils(this.IsEnabledMessage, absolute.IsEnabledMessage);
        }

        public final int hashCode() {
            int iIsEnabledMessage = Dp.IsEnabledMessage(this.IsEnabledMessageCompanion);
            int iIsEnabledMessage2 = Dp.IsEnabledMessage(this.ColorUtilsCompanion);
            return (((((iIsEnabledMessage * 31) + iIsEnabledMessage2) * 31) + Dp.IsEnabledMessage(this.FlutterError)) * 31) + Dp.IsEnabledMessage(this.IsEnabledMessage);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PaddingValues.Absolute(left=");
            sb.append((Object) Dp.ColorUtilsCompanion(this.IsEnabledMessageCompanion));
            sb.append(", top=");
            sb.append((Object) Dp.ColorUtilsCompanion(this.ColorUtilsCompanion));
            sb.append(", right=");
            sb.append((Object) Dp.ColorUtilsCompanion(this.FlutterError));
            sb.append(", bottom=");
            sb.append((Object) Dp.ColorUtilsCompanion(this.IsEnabledMessage));
            sb.append(')');
            return sb.toString();
        }

        @Override // androidx.compose.foundation.layout.PaddingValues
        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final float getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        @Override // androidx.compose.foundation.layout.PaddingValues
        public final float IsEnabledMessageCompanion(LayoutDirection p0) {
            return this.FlutterError;
        }

        @Override // androidx.compose.foundation.layout.PaddingValues
        public final float ColorUtilsCompanion(LayoutDirection p0) {
            return this.IsEnabledMessageCompanion;
        }

        @Override // androidx.compose.foundation.layout.PaddingValues
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final float getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }
    }
}
