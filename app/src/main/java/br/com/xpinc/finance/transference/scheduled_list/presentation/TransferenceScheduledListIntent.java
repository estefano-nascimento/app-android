package br.com.xpinc.finance.transference.scheduled_list.presentation;

import br.com.xpinc.finance.transference.scheduled_list.domain.model.Withdrawal;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListIntent;", "", "<init>", "()V", "CancelClicked", "RequestWithdrawalCancellation", "RetryClicked", "Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListIntent$CancelClicked;", "Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListIntent$RequestWithdrawalCancellation;", "Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListIntent$RetryClicked;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class TransferenceScheduledListIntent {

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListIntent$CancelClicked;", "Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListIntent;", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/Withdrawal;", "p0", "<init>", "(Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/Withdrawal;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/Withdrawal;", "ColorUtilsCompanion", "()Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/Withdrawal;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class CancelClicked extends TransferenceScheduledListIntent {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final Withdrawal ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CancelClicked(Withdrawal withdrawal) {
            super(null);
            Intrinsics.checkNotNullParameter(withdrawal, "");
            this.ColorUtilsCompanion = withdrawal;
        }

        public final String toString() {
            int i = 2 % 2;
            Withdrawal withdrawal = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("CancelClicked(ColorUtilsCompanion=");
            sb.append(withdrawal);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 69;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 90 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 39;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            int i4 = ColorUtilsCompanion + 29;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Withdrawal ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 41;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Withdrawal withdrawal = this.ColorUtilsCompanion;
            int i4 = i3 + 61;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 42 / 0;
            }
            return withdrawal;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtilsCompanion + 29;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof CancelClicked)) {
                int i4 = IsEnabledMessageCompanion + 119;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.ColorUtilsCompanion, ((CancelClicked) p0).ColorUtilsCompanion)) {
                return false;
            }
            int i6 = ColorUtilsCompanion + 79;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private TransferenceScheduledListIntent() {
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0016\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListIntent$RequestWithdrawalCancellation;", "Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListIntent;", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/Withdrawal;", "p0", "", "", "p1", "<init>", "(Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/Withdrawal;Ljava/util/List;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/Withdrawal;", "FlutterError", "()Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/Withdrawal;", "ColorUtilsCompanion", "Ljava/util/List;", "IsEnabledMessageCompanion", "()Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class RequestWithdrawalCancellation extends TransferenceScheduledListIntent {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final List<String> IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final Withdrawal ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequestWithdrawalCancellation(Withdrawal withdrawal, List<String> list) {
            super(null);
            Intrinsics.checkNotNullParameter(withdrawal, "");
            Intrinsics.checkNotNullParameter(list, "");
            this.ColorUtilsCompanion = withdrawal;
            this.IsEnabledMessageCompanion = list;
        }

        public final String toString() {
            int i = 2 % 2;
            Withdrawal withdrawal = this.ColorUtilsCompanion;
            List<String> list = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("RequestWithdrawalCancellation(ColorUtilsCompanion=");
            sb.append(withdrawal);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 85;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 101;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            return (i3 != 0 ? iHashCode - 72 : iHashCode * 31) + this.IsEnabledMessageCompanion.hashCode();
        }

        public final Withdrawal FlutterError() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 21;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            Withdrawal withdrawal = this.ColorUtilsCompanion;
            int i5 = i2 + 49;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return withdrawal;
        }

        public final List<String> IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 39;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            List<String> list = this.IsEnabledMessageCompanion;
            if (i3 == 0) {
                int i4 = 64 / 0;
            }
            return list;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof RequestWithdrawalCancellation)) {
                return false;
            }
            RequestWithdrawalCancellation requestWithdrawalCancellation = (RequestWithdrawalCancellation) p0;
            if (!Intrinsics.areEqual(this.ColorUtilsCompanion, requestWithdrawalCancellation.ColorUtilsCompanion)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, requestWithdrawalCancellation.IsEnabledMessageCompanion)) {
                int i2 = ColorUtils + 15;
                FlutterError = i2 % 128;
                return i2 % 2 == 0;
            }
            int i3 = ColorUtils + 71;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                return true;
            }
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListIntent$RetryClicked;", "Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RetryClicked extends TransferenceScheduledListIntent {
        public static final RetryClicked INSTANCE = new RetryClicked();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private RetryClicked() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 47;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ TransferenceScheduledListIntent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
