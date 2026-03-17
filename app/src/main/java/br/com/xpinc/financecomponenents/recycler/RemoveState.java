package br.com.xpinc.financecomponenents.recycler;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/RemoveState;", "", "<init>", "()V", "HeaderAndItemRemoved", "OnlyItemRemoved", "Lbr/com/xpinc/financecomponenents/recycler/RemoveState$HeaderAndItemRemoved;", "Lbr/com/xpinc/financecomponenents/recycler/RemoveState$OnlyItemRemoved;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RemoveState {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\fR\u0014\u0010\u0013\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/RemoveState$HeaderAndItemRemoved;", "Lbr/com/xpinc/financecomponenents/recycler/RemoveState;", "", "p0", "p1", "<init>", "(I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "I", "IsEnabledMessageCompanion", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class HeaderAndItemRemoved extends RemoveState {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        private final int ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final int FlutterError;

        public HeaderAndItemRemoved(int i) {
            super(null);
            this.ColorUtils = i;
            this.FlutterError = 2;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.ColorUtils;
            int i3 = this.FlutterError;
            StringBuilder sb = new StringBuilder("HeaderAndItemRemoved(ColorUtils=");
            sb.append(i2);
            sb.append(", FlutterError=");
            sb.append(i3);
            sb.append(")");
            String string = sb.toString();
            int i4 = IsEnabledMessage + 11;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 87;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = this.ColorUtils;
            return i3 == 0 ? (i4 + 16) >> this.FlutterError : (i4 * 31) + this.FlutterError;
        }

        public final int IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 41;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.ColorUtils;
            int i6 = i2 + 25;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                return i5;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = FlutterError + 29;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof HeaderAndItemRemoved)) {
                int i4 = FlutterError + 11;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            HeaderAndItemRemoved headerAndItemRemoved = (HeaderAndItemRemoved) p0;
            if (this.ColorUtils == headerAndItemRemoved.ColorUtils) {
                return this.FlutterError == headerAndItemRemoved.FlutterError;
            }
            int i6 = FlutterError + 111;
            IsEnabledMessage = i6 % 128;
            return i6 % 2 != 0;
        }
    }

    private RemoveState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/RemoveState$OnlyItemRemoved;", "Lbr/com/xpinc/financecomponenents/recycler/RemoveState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnlyItemRemoved extends RemoveState {
        private static int ColorUtils = 0;
        public static final OnlyItemRemoved INSTANCE = new OnlyItemRemoved();
        private static int IsEnabledMessage = 1;

        private OnlyItemRemoved() {
            super(null);
        }

        static {
            int i = ColorUtils + 93;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ RemoveState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
