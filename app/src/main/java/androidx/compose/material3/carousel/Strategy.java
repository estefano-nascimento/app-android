package androidx.compose.material3.carousel;

import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002"}, d2 = {"Landroidx/compose/material3/carousel/Strategy;", "", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Strategy {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int IsEnabledMessageCompanion = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/material3/carousel/Strategy$Companion;", "", "<init>", "()V", "ShiftPointRange"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static final /* synthetic */ List IsEnabledMessage(List list, int i, int i2) {
            Keyline keyline = (Keyline) list.get(i);
            list.remove(i);
            list.add(i2, keyline);
            return list;
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0082\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0011\u0010\u0012\u001a\u00020\u000f8\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0011\u0010\f\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\r"}, d2 = {"Landroidx/compose/material3/carousel/Strategy$Companion$ShiftPointRange;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "I", "IsEnabledMessage", "", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
        static final /* data */ class ShiftPointRange {

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            private final float ColorUtils;

            /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
            private final int IsEnabledMessage;

            /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
            private final int FlutterError;

            public final String toString() {
                StringBuilder sb = new StringBuilder("ShiftPointRange(IsEnabledMessage=");
                sb.append(this.IsEnabledMessage);
                sb.append(", FlutterError=");
                sb.append(this.FlutterError);
                sb.append(", ColorUtils=");
                sb.append(this.ColorUtils);
                sb.append(')');
                return sb.toString();
            }

            public final int hashCode() {
                return (((this.IsEnabledMessage * 31) + this.FlutterError) * 31) + Float.floatToIntBits(this.ColorUtils);
            }

            public final boolean equals(Object p0) {
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof ShiftPointRange)) {
                    return false;
                }
                ShiftPointRange shiftPointRange = (ShiftPointRange) p0;
                return this.IsEnabledMessage == shiftPointRange.IsEnabledMessage && this.FlutterError == shiftPointRange.FlutterError && Float.compare(this.ColorUtils, shiftPointRange.ColorUtils) == 0;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
