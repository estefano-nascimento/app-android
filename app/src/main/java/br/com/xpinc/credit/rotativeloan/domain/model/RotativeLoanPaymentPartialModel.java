package br.com.xpinc.credit.rotativeloan.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u0002&'B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJB\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b\"\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010\u0012R\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b%\u0010\r"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel;", "", "", "navigationTitle", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel$Balance;", "debitBalance", "customerBalance", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel$Detail;", "detail", "buttonTitle", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel$Balance;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel$Balance;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel$Detail;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel$Balance;", "component3", "component4", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel$Detail;", "component5", "copy", "(Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel$Balance;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel$Balance;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel$Detail;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getNavigationTitle", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel$Balance;", "getDebitBalance", "getCustomerBalance", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel$Detail;", "getDetail", "getButtonTitle", "Balance", "Detail"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanPaymentPartialModel {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String buttonTitle;
    private final Balance customerBalance;
    private final Balance debitBalance;
    private final Detail detail;
    private final String navigationTitle;

    public RotativeLoanPaymentPartialModel(String str, Balance balance, Balance balance2, Detail detail, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(balance, "");
        Intrinsics.checkNotNullParameter(balance2, "");
        Intrinsics.checkNotNullParameter(detail, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.navigationTitle = str;
        this.debitBalance = balance;
        this.customerBalance = balance2;
        this.detail = detail;
        this.buttonTitle = str2;
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel$Balance;", "", "", "value", "", "errorMessage", "<init>", "(DLjava/lang/String;)V", "component1", "()D", "component2", "()Ljava/lang/String;", "copy", "(DLjava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel$Balance;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "D", "getValue", "Ljava/lang/String;", "getErrorMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Balance {
        private static int ColorUtils = 1;
        private static int FlutterError;
        private final String errorMessage;
        private final double value;

        public Balance(double d, String str) {
            Intrinsics.checkNotNullParameter(str, "");
            this.value = d;
            this.errorMessage = str;
        }

        public final String toString() {
            int i = 2 % 2;
            double d = this.value;
            String str = this.errorMessage;
            StringBuilder sb = new StringBuilder("Balance(value=");
            sb.append(d);
            sb.append(", errorMessage=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 81;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 105;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iM = (UByte$$ExternalSyntheticBackport0.m(this.value) * 31) + this.errorMessage.hashCode();
            int i4 = ColorUtils + 77;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iM;
        }

        public final double getValue() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 63;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            double d = this.value;
            int i5 = i2 + 123;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return d;
        }

        public final String getErrorMessage() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 71;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.errorMessage;
            int i5 = i2 + 63;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = FlutterError + 55;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (other instanceof Balance) {
                Balance balance = (Balance) other;
                return Double.compare(this.value, balance.value) == 0 && !(Intrinsics.areEqual(this.errorMessage, balance.errorMessage) ^ true);
            }
            int i4 = ColorUtils + 15;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final Balance copy(double value, String errorMessage) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(errorMessage, "");
            Balance balance = new Balance(value, errorMessage);
            int i2 = ColorUtils + 59;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return balance;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtils + 61;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            String str = this.errorMessage;
            int i4 = i3 + 117;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final double component1() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 87;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            double d = this.value;
            int i4 = i2 + 95;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return d;
        }

        public static /* synthetic */ Balance copy$default(Balance balance, double d, String str, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = FlutterError + 123;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                d = balance.value;
            }
            if ((i & 2) != 0) {
                int i5 = FlutterError + 67;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    String str2 = balance.errorMessage;
                    throw null;
                }
                str = balance.errorMessage;
            }
            return balance.copy(d, str);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel$Detail;", "", "", "label", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel$Detail;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Detail {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;
        private final String label;
        private final String value;

        public Detail(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.label = str;
            this.value = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.label;
            String str2 = this.value;
            StringBuilder sb = new StringBuilder("Detail(label=");
            sb.append(str);
            sb.append(", value=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 101;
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
            int i2 = ColorUtilsCompanion + 31;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.label.hashCode();
            return i3 != 0 ? (iHashCode >> 97) >>> this.value.hashCode() : (iHashCode * 31) + this.value.hashCode();
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 119;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.value;
            int i5 = i3 + 11;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 95;
            ColorUtilsCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            String str = this.label;
            int i4 = i2 + 15;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Detail)) {
                int i2 = IsEnabledMessageCompanion + 101;
                ColorUtilsCompanion = i2 % 128;
                return i2 % 2 == 0;
            }
            Detail detail = (Detail) other;
            if (!Intrinsics.areEqual(this.label, detail.label)) {
                int i3 = ColorUtilsCompanion + 39;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.value, detail.value)) {
                return true;
            }
            int i5 = ColorUtilsCompanion + 125;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 48 / 0;
            }
            return false;
        }

        public final Detail copy(String label, String value) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(label, "");
            Intrinsics.checkNotNullParameter(value, "");
            Detail detail = new Detail(label, value);
            int i2 = IsEnabledMessageCompanion + 119;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return detail;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 43;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.value;
            int i5 = i3 + 47;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 29;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.label;
            int i5 = i2 + 111;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 67 / 0;
            }
            return str;
        }

        public static /* synthetic */ Detail copy$default(Detail detail, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 21;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            if (i3 % 2 == 0 && (i & 1) != 0) {
                int i5 = i4 + 55;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                str = detail.label;
                int i7 = i4 + 59;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
            }
            if ((i & 2) != 0) {
                int i9 = i4 + 119;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                str2 = detail.value;
            }
            return detail.copy(str, str2);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.navigationTitle;
        Balance balance = this.debitBalance;
        Balance balance2 = this.customerBalance;
        Detail detail = this.detail;
        String str2 = this.buttonTitle;
        StringBuilder sb = new StringBuilder("RotativeLoanPaymentPartialModel(navigationTitle=");
        sb.append(str);
        sb.append(", debitBalance=");
        sb.append(balance);
        sb.append(", customerBalance=");
        sb.append(balance2);
        sb.append(", detail=");
        sb.append(detail);
        sb.append(", buttonTitle=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 41 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.navigationTitle.hashCode() * 31) + this.debitBalance.hashCode()) * 31) + this.customerBalance.hashCode()) * 31) + this.detail.hashCode()) * 31) + this.buttonTitle.hashCode();
        int i4 = ColorUtils + 99;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getNavigationTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 95;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.navigationTitle;
        int i5 = i2 + 45;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 67 / 0;
        }
        return str;
    }

    public final Detail getDetail() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Detail detail = this.detail;
        int i5 = i3 + 103;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return detail;
        }
        throw null;
    }

    public final Balance getDebitBalance() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.debitBalance;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Balance getCustomerBalance() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Balance balance = this.customerBalance;
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
        return balance;
    }

    public final String getButtonTitle() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            str = this.buttonTitle;
            int i4 = 18 / 0;
        } else {
            str = this.buttonTitle;
        }
        int i5 = i3 + 95;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 91;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof RotativeLoanPaymentPartialModel)) {
            return false;
        }
        RotativeLoanPaymentPartialModel rotativeLoanPaymentPartialModel = (RotativeLoanPaymentPartialModel) other;
        if (!Intrinsics.areEqual(this.navigationTitle, rotativeLoanPaymentPartialModel.navigationTitle)) {
            int i7 = FlutterError + 33;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.debitBalance, rotativeLoanPaymentPartialModel.debitBalance)) {
            int i9 = FlutterError + 97;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.customerBalance, rotativeLoanPaymentPartialModel.customerBalance) || !Intrinsics.areEqual(this.detail, rotativeLoanPaymentPartialModel.detail)) {
            return false;
        }
        if (Intrinsics.areEqual(this.buttonTitle, rotativeLoanPaymentPartialModel.buttonTitle)) {
            return true;
        }
        int i11 = ColorUtils + 35;
        FlutterError = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    public final RotativeLoanPaymentPartialModel copy(String navigationTitle, Balance debitBalance, Balance customerBalance, Detail detail, String buttonTitle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(navigationTitle, "");
        Intrinsics.checkNotNullParameter(debitBalance, "");
        Intrinsics.checkNotNullParameter(customerBalance, "");
        Intrinsics.checkNotNullParameter(detail, "");
        Intrinsics.checkNotNullParameter(buttonTitle, "");
        RotativeLoanPaymentPartialModel rotativeLoanPaymentPartialModel = new RotativeLoanPaymentPartialModel(navigationTitle, debitBalance, customerBalance, detail, buttonTitle);
        int i2 = ColorUtils + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanPaymentPartialModel;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.buttonTitle;
        }
        throw null;
    }

    public final Detail component4() {
        Detail detail;
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            detail = this.detail;
            int i4 = 8 / 0;
        } else {
            detail = this.detail;
        }
        int i5 = i3 + 21;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return detail;
    }

    public final Balance component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Balance balance = this.customerBalance;
        int i4 = i3 + 47;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return balance;
        }
        throw null;
    }

    public final Balance component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.debitBalance;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 21;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.navigationTitle;
        int i4 = i2 + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ RotativeLoanPaymentPartialModel copy$default(RotativeLoanPaymentPartialModel rotativeLoanPaymentPartialModel, String str, Balance balance, Balance balance2, Detail detail, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 5;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                str = rotativeLoanPaymentPartialModel.navigationTitle;
                int i4 = 15 / 0;
            } else {
                str = rotativeLoanPaymentPartialModel.navigationTitle;
            }
        }
        String str3 = str;
        Object obj2 = null;
        if ((i & 2) != 0) {
            int i5 = FlutterError + 13;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                Balance balance3 = rotativeLoanPaymentPartialModel.debitBalance;
                throw null;
            }
            balance = rotativeLoanPaymentPartialModel.debitBalance;
        }
        Balance balance4 = balance;
        if ((i & 4) != 0) {
            balance2 = rotativeLoanPaymentPartialModel.customerBalance;
        }
        Balance balance5 = balance2;
        if ((i & 8) != 0) {
            int i6 = ColorUtils + 57;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                Detail detail2 = rotativeLoanPaymentPartialModel.detail;
                obj2.hashCode();
                throw null;
            }
            detail = rotativeLoanPaymentPartialModel.detail;
        }
        Detail detail3 = detail;
        if ((i & 16) != 0) {
            int i7 = ColorUtils + 13;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                String str4 = rotativeLoanPaymentPartialModel.buttonTitle;
                obj2.hashCode();
                throw null;
            }
            str2 = rotativeLoanPaymentPartialModel.buttonTitle;
        }
        return rotativeLoanPaymentPartialModel.copy(str3, balance4, balance5, detail3, str2);
    }
}
