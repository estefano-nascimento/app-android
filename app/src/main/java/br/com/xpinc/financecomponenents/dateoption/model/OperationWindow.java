package br.com.xpinc.financecomponenents.dateoption.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\t\nB\u0013\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0002\u000b\f"}, d2 = {"Lbr/com/xpinc/financecomponenents/dateoption/model/OperationWindow;", "", "", "closestDate", "<init>", "(Ljava/lang/String;)V", "Ljava/lang/String;", "getClosestDate", "()Ljava/lang/String;", "Inside", "Outside", "Lbr/com/xpinc/financecomponenents/dateoption/model/OperationWindow$Inside;", "Lbr/com/xpinc/financecomponenents/dateoption/model/OperationWindow$Outside;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class OperationWindow {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String closestDate;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/dateoption/model/OperationWindow$Inside;", "Lbr/com/xpinc/financecomponenents/dateoption/model/OperationWindow;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Inside extends OperationWindow {
        public static final Inside INSTANCE = new Inside();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Inside() {
            super(null, 0 == true ? 1 : 0);
        }

        static {
            int i = IsEnabledMessageCompanion + 109;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    private OperationWindow(String str) {
        this.closestDate = str;
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/financecomponenents/dateoption/model/OperationWindow$Outside;", "Lbr/com/xpinc/financecomponenents/dateoption/model/OperationWindow;", "", "closestDate", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/financecomponenents/dateoption/model/OperationWindow$Outside;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getClosestDate"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Outside extends OperationWindow {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private final String closestDate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Outside(String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(str, "");
            this.closestDate = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.closestDate;
            StringBuilder sb = new StringBuilder("Outside(closestDate=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 17;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 75;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.closestDate.hashCode();
            int i4 = FlutterError + 93;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 62 / 0;
            }
            return iHashCode;
        }

        @Override // br.com.xpinc.financecomponenents.dateoption.model.OperationWindow
        public final String getClosestDate() {
            int i = 2 % 2;
            int i2 = FlutterError + 105;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.closestDate;
            int i5 = i3 + 99;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = FlutterError + 69;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            if (this == other) {
                int i4 = i3 + 5;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 95 / 0;
                }
                return true;
            }
            if (!(other instanceof Outside)) {
                return false;
            }
            if (Intrinsics.areEqual(this.closestDate, ((Outside) other).closestDate)) {
                return true;
            }
            int i6 = FlutterError + 41;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        public final Outside copy(String closestDate) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(closestDate, "");
            Outside outside = new Outside(closestDate);
            int i2 = ColorUtilsCompanion + 97;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return outside;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 59;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.closestDate;
            int i5 = i3 + 15;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 54 / 0;
            }
            return str;
        }

        public static /* synthetic */ Outside copy$default(Outside outside, String str, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 97;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i & 1;
            if (i4 % 2 != 0 ? i5 != 0 : i5 != 0) {
                str = outside.closestDate;
                int i6 = i3 + 81;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
            return outside.copy(str);
        }
    }

    public String getClosestDate() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.closestDate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public /* synthetic */ OperationWindow(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }
}
