package br.com.xpinc.stock.analysis.watchlist.ordination.presentation;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/OrdinationButtonState;", "", "<init>", "()V", "Loading", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/OrdinationButtonState$Loading;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class OrdinationButtonState {

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/OrdinationButtonState$Loading;", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/OrdinationButtonState;", "", "p0", "<init>", "()V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Z", "()Z", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Loading extends OrdinationButtonState {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final boolean ColorUtils;

        public Loading() {
            super(null);
            this.ColorUtils = true;
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.ColorUtils;
            StringBuilder sb = new StringBuilder("Loading(ColorUtils=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 57;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final boolean FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 17;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            boolean z = this.ColorUtils;
            int i4 = i2 + 111;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return z;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 31;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
                throw null;
            }
            int iM = UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
            int i3 = IsEnabledMessage + 105;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return iM;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 11;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            if (i3 % 2 != 0) {
                throw null;
            }
            if (this == p0) {
                int i5 = i2 + 85;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 98 / 0;
                }
                return true;
            }
            if (!(p0 instanceof Loading)) {
                return false;
            }
            if (this.ColorUtils == ((Loading) p0).ColorUtils) {
                return true;
            }
            int i7 = i4 + 31;
            ColorUtilsCompanion = i7 % 128;
            return i7 % 2 == 0;
        }
    }

    private OrdinationButtonState() {
    }

    public /* synthetic */ OrdinationButtonState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
