package br.com.xpinc.financecomponenents.success.base;

import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/base/BaseExpandedReceiptState;", "", "<init>", "()V", "PopulateView", "ShareReceipt", "ShowShareReceiptError", "Lbr/com/xpinc/financecomponenents/success/base/BaseExpandedReceiptState$PopulateView;", "Lbr/com/xpinc/financecomponenents/success/base/BaseExpandedReceiptState$ShareReceipt;", "Lbr/com/xpinc/financecomponenents/success/base/BaseExpandedReceiptState$ShowShareReceiptError;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseExpandedReceiptState {

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/base/BaseExpandedReceiptState$PopulateView;", "Lbr/com/xpinc/financecomponenents/success/base/BaseExpandedReceiptState;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "p0", "<init>", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class PopulateView extends BaseExpandedReceiptState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final ReceiptVO IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PopulateView(ReceiptVO receiptVO) {
            super(null);
            Intrinsics.checkNotNullParameter(receiptVO, "");
            this.IsEnabledMessageCompanion = receiptVO;
        }

        public final String toString() {
            int i = 2 % 2;
            ReceiptVO receiptVO = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("PopulateView(IsEnabledMessageCompanion=");
            sb.append(receiptVO);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 43;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 73;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessageCompanion.hashCode();
            int i4 = ColorUtilsCompanion + 23;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final ReceiptVO IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError + 57;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            ReceiptVO receiptVO = this.IsEnabledMessageCompanion;
            int i4 = i3 + 43;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return receiptVO;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtilsCompanion + 31;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof PopulateView)) {
                int i4 = FlutterError + 67;
                ColorUtilsCompanion = i4 % 128;
                return i4 % 2 != 0;
            }
            if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((PopulateView) p0).IsEnabledMessageCompanion)) {
                return true;
            }
            int i5 = ColorUtilsCompanion + 117;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 41 / 0;
            }
            return false;
        }
    }

    private BaseExpandedReceiptState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/base/BaseExpandedReceiptState$ShareReceipt;", "Lbr/com/xpinc/financecomponenents/success/base/BaseExpandedReceiptState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShareReceipt extends BaseExpandedReceiptState {
        private static int FlutterError = 1;
        public static final ShareReceipt INSTANCE = new ShareReceipt();
        private static int IsEnabledMessage;

        private ShareReceipt() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 59;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/base/BaseExpandedReceiptState$ShowShareReceiptError;", "Lbr/com/xpinc/financecomponenents/success/base/BaseExpandedReceiptState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShowShareReceiptError extends BaseExpandedReceiptState {
        private static int ColorUtils = 1;
        public static final ShowShareReceiptError INSTANCE = new ShowShareReceiptError();
        private static int IsEnabledMessage;

        private ShowShareReceiptError() {
            super(null);
        }

        static {
            int i = ColorUtils + 3;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public /* synthetic */ BaseExpandedReceiptState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
