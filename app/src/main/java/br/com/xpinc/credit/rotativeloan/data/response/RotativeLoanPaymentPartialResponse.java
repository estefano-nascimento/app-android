package br.com.xpinc.credit.rotativeloan.data.response;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0080\b\u0018\u00002\u00020\u0001:\u0002&'B9\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJB\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\t\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b\"\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010\u0012R\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b%\u0010\r"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse;", "", "", "navigationTitle", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse$BalanceResponse;", "debitBalance", "customerBalance", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse$DetailResponse;", "detail", "buttonTitle", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse$BalanceResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse$BalanceResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse$DetailResponse;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse$BalanceResponse;", "component3", "component4", "()Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse$DetailResponse;", "component5", "copy", "(Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse$BalanceResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse$BalanceResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse$DetailResponse;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getNavigationTitle", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse$BalanceResponse;", "getDebitBalance", "getCustomerBalance", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse$DetailResponse;", "getDetail", "getButtonTitle", "BalanceResponse", "DetailResponse"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanPaymentPartialResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String buttonTitle;
    private final BalanceResponse customerBalance;
    private final BalanceResponse debitBalance;
    private final DetailResponse detail;
    private final String navigationTitle;

    public RotativeLoanPaymentPartialResponse(@Json(name = "navigationTitle") String str, @Json(name = "debitBalance") BalanceResponse balanceResponse, @Json(name = "customerBalance") BalanceResponse balanceResponse2, @Json(name = "detail") DetailResponse detailResponse, @Json(name = "buttonTitle") String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(balanceResponse, "");
        Intrinsics.checkNotNullParameter(balanceResponse2, "");
        Intrinsics.checkNotNullParameter(detailResponse, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.navigationTitle = str;
        this.debitBalance = balanceResponse;
        this.customerBalance = balanceResponse2;
        this.detail = detailResponse;
        this.buttonTitle = str2;
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse$BalanceResponse;", "", "", "value", "", "errorMessage", "<init>", "(DLjava/lang/String;)V", "component1", "()D", "component2", "()Ljava/lang/String;", "copy", "(DLjava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse$BalanceResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "D", "getValue", "Ljava/lang/String;", "getErrorMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class BalanceResponse {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;
        private final String errorMessage;
        private final double value;

        public BalanceResponse(@Json(name = "value") double d, @Json(name = "errorMessage") String str) {
            Intrinsics.checkNotNullParameter(str, "");
            this.value = d;
            this.errorMessage = str;
        }

        public final String toString() {
            int i = 2 % 2;
            double d = this.value;
            String str = this.errorMessage;
            StringBuilder sb = new StringBuilder("BalanceResponse(value=");
            sb.append(d);
            sb.append(", errorMessage=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 69;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 24 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 81;
            IsEnabledMessage = i2 % 128;
            int iM = i2 % 2 != 0 ? (UByte$$ExternalSyntheticBackport0.m(this.value) >> 3) / this.errorMessage.hashCode() : (UByte$$ExternalSyntheticBackport0.m(this.value) * 31) + this.errorMessage.hashCode();
            int i3 = ColorUtils + 17;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                return iM;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final double getValue() {
            int i = 2 % 2;
            int i2 = ColorUtils + 43;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            double d = this.value;
            int i5 = i3 + 9;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return d;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getErrorMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 61;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.errorMessage;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof BalanceResponse)) {
                int i2 = IsEnabledMessage + 73;
                ColorUtils = i2 % 128;
                return i2 % 2 == 0;
            }
            BalanceResponse balanceResponse = (BalanceResponse) other;
            if (Double.compare(this.value, balanceResponse.value) != 0) {
                int i3 = IsEnabledMessage + 25;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.errorMessage, balanceResponse.errorMessage)) {
                return true;
            }
            int i5 = ColorUtils + 91;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }

        public final BalanceResponse copy(@Json(name = "value") double value, @Json(name = "errorMessage") String errorMessage) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(errorMessage, "");
            BalanceResponse balanceResponse = new BalanceResponse(value, errorMessage);
            int i2 = IsEnabledMessage + 15;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return balanceResponse;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 79;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.errorMessage;
            int i5 = i2 + 107;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final double component1() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 39;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            double d = this.value;
            int i5 = i2 + 77;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return d;
        }

        public static /* synthetic */ BalanceResponse copy$default(BalanceResponse balanceResponse, double d, String str, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = ColorUtils;
                int i4 = i3 + 79;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                double d2 = balanceResponse.value;
                if (i5 != 0) {
                    int i6 = 46 / 0;
                }
                int i7 = i3 + 39;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                d = d2;
            }
            if ((i & 2) != 0) {
                str = balanceResponse.errorMessage;
            }
            return balanceResponse.copy(d, str);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse$DetailResponse;", "", "", "label", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse$DetailResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class DetailResponse {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final String label;
        private final String value;

        public DetailResponse(@Json(name = "label") String str, @Json(name = "value") String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.label = str;
            this.value = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.label;
            String str2 = this.value;
            StringBuilder sb = new StringBuilder("DetailResponse(label=");
            sb.append(str);
            sb.append(", value=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 59;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 77;
            IsEnabledMessageCompanion = i2 % 128;
            int iHashCode = i2 % 2 == 0 ? (this.label.hashCode() * 71) / this.value.hashCode() : (this.label.hashCode() * 31) + this.value.hashCode();
            int i3 = IsEnabledMessageCompanion + 107;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 29 / 0;
            }
            return iHashCode;
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 53;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.value;
            int i5 = i3 + 37;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 90 / 0;
            }
            return str;
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 103;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.label;
            int i4 = i3 + 71;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 43;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (this == other) {
                int i5 = i2 + 69;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return true;
                }
                throw null;
            }
            if (!(other instanceof DetailResponse)) {
                return false;
            }
            DetailResponse detailResponse = (DetailResponse) other;
            if (!Intrinsics.areEqual(this.label, detailResponse.label)) {
                return false;
            }
            if (Intrinsics.areEqual(this.value, detailResponse.value)) {
                return true;
            }
            int i6 = IsEnabledMessage + 77;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        public final DetailResponse copy(@Json(name = "label") String label, @Json(name = "value") String value) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(label, "");
            Intrinsics.checkNotNullParameter(value, "");
            DetailResponse detailResponse = new DetailResponse(label, value);
            int i2 = IsEnabledMessage + 75;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 10 / 0;
            }
            return detailResponse;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 3;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            String str = this.value;
            int i4 = i2 + 95;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 37;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            String str = this.label;
            int i4 = i2 + 101;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 64 / 0;
            }
            return str;
        }

        public static /* synthetic */ DetailResponse copy$default(DetailResponse detailResponse, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 103;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0 && (i & 1) != 0) {
                int i5 = i3 + 81;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                str = detailResponse.label;
                if (i6 == 0) {
                    int i7 = 62 / 0;
                }
            }
            if ((i & 2) != 0) {
                str2 = detailResponse.value;
                int i8 = IsEnabledMessageCompanion + 15;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
            }
            return detailResponse.copy(str, str2);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.navigationTitle;
        BalanceResponse balanceResponse = this.debitBalance;
        BalanceResponse balanceResponse2 = this.customerBalance;
        DetailResponse detailResponse = this.detail;
        String str2 = this.buttonTitle;
        StringBuilder sb = new StringBuilder("RotativeLoanPaymentPartialResponse(navigationTitle=");
        sb.append(str);
        sb.append(", debitBalance=");
        sb.append(balanceResponse);
        sb.append(", customerBalance=");
        sb.append(balanceResponse2);
        sb.append(", detail=");
        sb.append(detailResponse);
        sb.append(", buttonTitle=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 57 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.navigationTitle.hashCode() * 31) + this.debitBalance.hashCode()) * 31) + this.customerBalance.hashCode()) * 31) + this.detail.hashCode()) * 31) + this.buttonTitle.hashCode();
        int i4 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getNavigationTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 95;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.navigationTitle;
        int i5 = i2 + 101;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final DetailResponse getDetail() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 11;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        DetailResponse detailResponse = this.detail;
        int i5 = i2 + 123;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return detailResponse;
        }
        throw null;
    }

    public final BalanceResponse getDebitBalance() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        BalanceResponse balanceResponse = this.debitBalance;
        int i4 = i3 + 77;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return balanceResponse;
        }
        throw null;
    }

    public final BalanceResponse getCustomerBalance() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 77;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        BalanceResponse balanceResponse = this.customerBalance;
        int i5 = i2 + 71;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return balanceResponse;
        }
        throw null;
    }

    public final String getButtonTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.buttonTitle;
        int i5 = i2 + 95;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 15;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i2 + 113;
            ColorUtilsCompanion = i6 % 128;
            return i6 % 2 == 0;
        }
        if (!(other instanceof RotativeLoanPaymentPartialResponse)) {
            int i7 = i4 + 89;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        RotativeLoanPaymentPartialResponse rotativeLoanPaymentPartialResponse = (RotativeLoanPaymentPartialResponse) other;
        if (!Intrinsics.areEqual(this.navigationTitle, rotativeLoanPaymentPartialResponse.navigationTitle) || !Intrinsics.areEqual(this.debitBalance, rotativeLoanPaymentPartialResponse.debitBalance) || !Intrinsics.areEqual(this.customerBalance, rotativeLoanPaymentPartialResponse.customerBalance) || !Intrinsics.areEqual(this.detail, rotativeLoanPaymentPartialResponse.detail)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.buttonTitle, rotativeLoanPaymentPartialResponse.buttonTitle))) {
            return true;
        }
        int i9 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i9 % 128;
        return i9 % 2 == 0;
    }

    public final RotativeLoanPaymentPartialResponse copy(@Json(name = "navigationTitle") String navigationTitle, @Json(name = "debitBalance") BalanceResponse debitBalance, @Json(name = "customerBalance") BalanceResponse customerBalance, @Json(name = "detail") DetailResponse detail, @Json(name = "buttonTitle") String buttonTitle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(navigationTitle, "");
        Intrinsics.checkNotNullParameter(debitBalance, "");
        Intrinsics.checkNotNullParameter(customerBalance, "");
        Intrinsics.checkNotNullParameter(detail, "");
        Intrinsics.checkNotNullParameter(buttonTitle, "");
        RotativeLoanPaymentPartialResponse rotativeLoanPaymentPartialResponse = new RotativeLoanPaymentPartialResponse(navigationTitle, debitBalance, customerBalance, detail, buttonTitle);
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 93 / 0;
        }
        return rotativeLoanPaymentPartialResponse;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.buttonTitle;
        int i4 = i3 + 63;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 82 / 0;
        }
        return str;
    }

    public final DetailResponse component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DetailResponse detailResponse = this.detail;
        if (i3 != 0) {
            int i4 = 11 / 0;
        }
        return detailResponse;
    }

    public final BalanceResponse component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.customerBalance;
        }
        throw null;
    }

    public final BalanceResponse component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 79;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        BalanceResponse balanceResponse = this.debitBalance;
        int i5 = i2 + 115;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return balanceResponse;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.navigationTitle;
        int i4 = i3 + 15;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ RotativeLoanPaymentPartialResponse copy$default(RotativeLoanPaymentPartialResponse rotativeLoanPaymentPartialResponse, String str, BalanceResponse balanceResponse, BalanceResponse balanceResponse2, DetailResponse detailResponse, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 117;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = rotativeLoanPaymentPartialResponse.navigationTitle;
            int i5 = i4 + 79;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        String str3 = str;
        if ((i & 2) != 0) {
            balanceResponse = rotativeLoanPaymentPartialResponse.debitBalance;
        }
        BalanceResponse balanceResponse3 = balanceResponse;
        if ((i & 4) != 0) {
            balanceResponse2 = rotativeLoanPaymentPartialResponse.customerBalance;
        }
        BalanceResponse balanceResponse4 = balanceResponse2;
        if ((i & 8) != 0) {
            int i7 = i4 + 121;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            detailResponse = rotativeLoanPaymentPartialResponse.detail;
        }
        DetailResponse detailResponse2 = detailResponse;
        if ((i & 16) != 0) {
            str2 = rotativeLoanPaymentPartialResponse.buttonTitle;
            int i9 = i4 + 67;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
        }
        return rotativeLoanPaymentPartialResponse.copy(str3, balanceResponse3, balanceResponse4, detailResponse2, str2);
    }
}
