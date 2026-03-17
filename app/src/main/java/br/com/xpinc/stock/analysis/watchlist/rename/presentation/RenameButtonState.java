package br.com.xpinc.stock.analysis.watchlist.rename.presentation;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/rename/presentation/RenameButtonState;", "", "<init>", "()V", "Loading", "Lbr/com/xpinc/stock/analysis/watchlist/rename/presentation/RenameButtonState$Loading;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RenameButtonState {

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/rename/presentation/RenameButtonState$Loading;", "Lbr/com/xpinc/stock/analysis/watchlist/rename/presentation/RenameButtonState;", "", "p0", "<init>", "(Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Z", "IsEnabledMessageCompanion", "()Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Loading extends RenameButtonState {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private final boolean ColorUtils;

        public Loading(boolean z) {
            super(null);
            this.ColorUtils = z;
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.ColorUtils;
            StringBuilder sb = new StringBuilder("Loading(ColorUtils=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 59;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final boolean IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 25;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            boolean z = this.ColorUtils;
            int i5 = i3 + 79;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 9;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            boolean z = this.ColorUtils;
            if (i3 != 0) {
                return UByte$$ExternalSyntheticBackport0.m(z);
            }
            UByte$$ExternalSyntheticBackport0.m(z);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 97;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Loading)) {
                int i5 = i3 + 5;
                FlutterError = i5 % 128;
                return i5 % 2 != 0;
            }
            if (this.ColorUtils == ((Loading) p0).ColorUtils) {
                return true;
            }
            int i6 = i3 + 115;
            FlutterError = i6 % 128;
            return i6 % 2 != 0;
        }
    }

    private RenameButtonState() {
    }

    public /* synthetic */ RenameButtonState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
