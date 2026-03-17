package br.com.xpinc.financecomponenents.success.base;

import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import br.com.xpinc.mobile.soma.sheetaction.ActionViewData;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/base/BaseCollapsedReceiptState;", "", "<init>", "()V", "OpenReceipt", "PopulateView", "ExecuteCallToAction", "Lbr/com/xpinc/financecomponenents/success/base/BaseCollapsedReceiptState$ExecuteCallToAction;", "Lbr/com/xpinc/financecomponenents/success/base/BaseCollapsedReceiptState$OpenReceipt;", "Lbr/com/xpinc/financecomponenents/success/base/BaseCollapsedReceiptState$PopulateView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseCollapsedReceiptState {
    private BaseCollapsedReceiptState() {
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0017"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/base/BaseCollapsedReceiptState$OpenReceipt;", "Lbr/com/xpinc/financecomponenents/success/base/BaseCollapsedReceiptState;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "p0", "", "p1", "<init>", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "IsEnabledMessage", "Z", "()Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OpenReceipt extends BaseCollapsedReceiptState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final ReceiptVO IsEnabledMessageCompanion;
        private final boolean IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenReceipt(ReceiptVO receiptVO, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(receiptVO, "");
            this.IsEnabledMessageCompanion = receiptVO;
            this.IsEnabledMessage = z;
        }

        public final String toString() {
            int i = 2 % 2;
            ReceiptVO receiptVO = this.IsEnabledMessageCompanion;
            boolean z = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("OpenReceipt(IsEnabledMessageCompanion=");
            sb.append(receiptVO);
            sb.append(", IsEnabledMessage=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 105;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 25;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessageCompanion.hashCode();
            return i3 == 0 ? (iHashCode >> 75) << UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage) : (iHashCode * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
        }

        public final boolean ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 109;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.IsEnabledMessage;
            int i5 = i2 + 103;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 70 / 0;
            }
            return z;
        }

        public final ReceiptVO IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError + 95;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            ReceiptVO receiptVO = this.IsEnabledMessageCompanion;
            int i4 = i3 + 29;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return receiptVO;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 125;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            if (this == p0) {
                int i6 = i2 + 89;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return true;
            }
            if (p0 instanceof OpenReceipt) {
                OpenReceipt openReceipt = (OpenReceipt) p0;
                return Intrinsics.areEqual(this.IsEnabledMessageCompanion, openReceipt.IsEnabledMessageCompanion) && this.IsEnabledMessage == openReceipt.IsEnabledMessage;
            }
            int i8 = i4 + 3;
            FlutterError = i8 % 128;
            return i8 % 2 == 0;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0011\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\r"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/base/BaseCollapsedReceiptState$PopulateView;", "Lbr/com/xpinc/financecomponenents/success/base/BaseCollapsedReceiptState;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "p0", "", "p1", "<init>", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "ColorUtils", "I", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class PopulateView extends BaseCollapsedReceiptState {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final int IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final ReceiptVO ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PopulateView(ReceiptVO receiptVO, int i) {
            super(null);
            Intrinsics.checkNotNullParameter(receiptVO, "");
            this.ColorUtils = receiptVO;
            this.IsEnabledMessage = i;
        }

        public final String toString() {
            int i = 2 % 2;
            ReceiptVO receiptVO = this.ColorUtils;
            int i2 = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("PopulateView(ColorUtils=");
            sb.append(receiptVO);
            sb.append(", IsEnabledMessage=");
            sb.append(i2);
            sb.append(")");
            String string = sb.toString();
            int i3 = IsEnabledMessageCompanion + 91;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 39;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.ColorUtils.hashCode() * 31) + this.IsEnabledMessage;
            int i4 = IsEnabledMessageCompanion + 103;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final int FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 53;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            int i4 = this.IsEnabledMessage;
            int i5 = i2 + 49;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        public final ReceiptVO IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 33;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.ColorUtils;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = IsEnabledMessageCompanion + 15;
                ColorUtilsCompanion = i2 % 128;
                return i2 % 2 != 0;
            }
            if (!(p0 instanceof PopulateView)) {
                int i3 = ColorUtilsCompanion + 9;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 37 / 0;
                }
                return false;
            }
            PopulateView populateView = (PopulateView) p0;
            if (!Intrinsics.areEqual(this.ColorUtils, populateView.ColorUtils)) {
                int i5 = IsEnabledMessageCompanion + 9;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            if (this.IsEnabledMessage == populateView.IsEnabledMessage) {
                return true;
            }
            int i7 = IsEnabledMessageCompanion + 77;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/base/BaseCollapsedReceiptState$ExecuteCallToAction;", "T", "Lbr/com/xpinc/financecomponenents/success/base/BaseCollapsedReceiptState;", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;", "p0", "<init>", "(Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;", "FlutterError", "()Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ExecuteCallToAction<T> extends BaseCollapsedReceiptState {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final ActionViewData<T> ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExecuteCallToAction(ActionViewData<T> actionViewData) {
            super(null);
            Intrinsics.checkNotNullParameter(actionViewData, "");
            this.ColorUtils = actionViewData;
        }

        public final String toString() {
            int i = 2 % 2;
            ActionViewData<T> actionViewData = this.ColorUtils;
            StringBuilder sb = new StringBuilder("ExecuteCallToAction(ColorUtils=");
            sb.append(actionViewData);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 95;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 105;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtils.hashCode();
            int i4 = ColorUtilsCompanion + 39;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final ActionViewData<T> FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 119;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            ActionViewData<T> actionViewData = this.ColorUtils;
            int i5 = i3 + 83;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return actionViewData;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 65;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            if (this != p0) {
                return !((p0 instanceof ExecuteCallToAction) ^ true) && Intrinsics.areEqual(this.ColorUtils, ((ExecuteCallToAction) p0).ColorUtils);
            }
            int i5 = i2 + 87;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
    }

    public /* synthetic */ BaseCollapsedReceiptState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
