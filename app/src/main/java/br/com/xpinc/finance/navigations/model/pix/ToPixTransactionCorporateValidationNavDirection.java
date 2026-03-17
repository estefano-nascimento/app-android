package br.com.xpinc.finance.navigations.model.pix;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/ToPixTransactionCorporateValidationNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "<init>", "()V", "HasCancelOption", "Informative", "Lbr/com/xpinc/finance/navigations/model/pix/ToPixTransactionCorporateValidationNavDirection$HasCancelOption;", "Lbr/com/xpinc/finance/navigations/model/pix/ToPixTransactionCorporateValidationNavDirection$Informative;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ToPixTransactionCorporateValidationNavDirection implements NavDirection {
    private ToPixTransactionCorporateValidationNavDirection() {
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/ToPixTransactionCorporateValidationNavDirection$HasCancelOption;", "Lbr/com/xpinc/finance/navigations/model/pix/ToPixTransactionCorporateValidationNavDirection;", "", "correlationId", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/model/pix/ToPixTransactionCorporateValidationNavDirection$HasCancelOption;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getCorrelationId"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class HasCancelOption extends ToPixTransactionCorporateValidationNavDirection {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private final String correlationId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HasCancelOption(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.correlationId = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.correlationId;
            StringBuilder sb = new StringBuilder("HasCancelOption(correlationId=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 99;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 117;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                this.correlationId.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iHashCode = this.correlationId.hashCode();
            int i3 = FlutterError + 31;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final String getCorrelationId() {
            int i = 2 % 2;
            int i2 = FlutterError + 85;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.correlationId;
            int i5 = i3 + 45;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 55 / 0;
            }
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 21;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            if (this == other) {
                int i4 = i2 + 29;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return true;
            }
            if (!(other instanceof HasCancelOption)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.correlationId, ((HasCancelOption) other).correlationId)) {
                int i6 = FlutterError + 85;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            int i8 = ColorUtilsCompanion + 9;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                return true;
            }
            throw null;
        }

        public final HasCancelOption copy(String correlationId) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(correlationId, "");
            HasCancelOption hasCancelOption = new HasCancelOption(correlationId);
            int i2 = ColorUtilsCompanion + 19;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return hasCancelOption;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 61;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.correlationId;
            int i5 = i2 + 75;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ HasCancelOption copy$default(HasCancelOption hasCancelOption, String str, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 63;
            int i4 = i3 % 128;
            FlutterError = i4;
            if (i3 % 2 != 0 && (i & 1) != 0) {
                str = hasCancelOption.correlationId;
                int i5 = i4 + 125;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
            return hasCancelOption.copy(str);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/ToPixTransactionCorporateValidationNavDirection$Informative;", "Lbr/com/xpinc/finance/navigations/model/pix/ToPixTransactionCorporateValidationNavDirection;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Informative extends ToPixTransactionCorporateValidationNavDirection {
        private static int FlutterError = 0;
        public static final Informative INSTANCE = new Informative();
        private static int IsEnabledMessageCompanion = 1;

        private Informative() {
            super(null);
        }

        static {
            int i = FlutterError + 95;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public /* synthetic */ ToPixTransactionCorporateValidationNavDirection(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
