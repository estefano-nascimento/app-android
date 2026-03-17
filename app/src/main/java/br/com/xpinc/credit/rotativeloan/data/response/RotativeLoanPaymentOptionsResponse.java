package br.com.xpinc.credit.rotativeloan.data.response;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0080\b\u0018\u00002\u00020\u0001:\u0004 !\"#B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse;", "", "", "navigationTitle", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$ResumeResponse;", "resume", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$PaymentOptionResponse;", "paymentOption", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$ResumeResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$PaymentOptionResponse;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$ResumeResponse;", "component3", "()Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$PaymentOptionResponse;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$ResumeResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$PaymentOptionResponse;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getNavigationTitle", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$ResumeResponse;", "getResume", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$PaymentOptionResponse;", "getPaymentOption", "ResumeResponse", "DetailResponse", "PaymentOptionResponse", "PaymentOptionItemResponse"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanPaymentOptionsResponse {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String navigationTitle;
    private final PaymentOptionResponse paymentOption;
    private final ResumeResponse resume;

    public RotativeLoanPaymentOptionsResponse(@Json(name = "navigationTitle") String str, @Json(name = "resume") ResumeResponse resumeResponse, @Json(name = "paymentOption") PaymentOptionResponse paymentOptionResponse) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(resumeResponse, "");
        Intrinsics.checkNotNullParameter(paymentOptionResponse, "");
        this.navigationTitle = str;
        this.resume = resumeResponse;
        this.paymentOption = paymentOptionResponse;
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$ResumeResponse;", "", "", "title", "value", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$DetailResponse;", "detail", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$DetailResponse;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$DetailResponse;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$DetailResponse;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$ResumeResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getValue", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$DetailResponse;", "getDetail"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ResumeResponse {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private final DetailResponse detail;
        private final String title;
        private final String value;

        public ResumeResponse(@Json(name = "title") String str, @Json(name = "value") String str2, @Json(name = "detail") DetailResponse detailResponse) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(detailResponse, "");
            this.title = str;
            this.value = str2;
            this.detail = detailResponse;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            String str2 = this.value;
            DetailResponse detailResponse = this.detail;
            StringBuilder sb = new StringBuilder("ResumeResponse(title=");
            sb.append(str);
            sb.append(", value=");
            sb.append(str2);
            sb.append(", detail=");
            sb.append(detailResponse);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 111;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 15;
            ColorUtilsCompanion = i2 % 128;
            int iHashCode = i2 % 2 == 0 ? (((this.title.hashCode() << 84) >> this.value.hashCode()) / 35) >> this.detail.hashCode() : (((this.title.hashCode() * 31) + this.value.hashCode()) * 31) + this.detail.hashCode();
            int i3 = FlutterError + 75;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 19 / 0;
            }
            return iHashCode;
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = FlutterError + 69;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.value;
            }
            throw null;
        }

        public final String getTitle() {
            String str;
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 21;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                str = this.title;
                int i4 = 54 / 0;
            } else {
                str = this.title;
            }
            int i5 = i2 + 47;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final DetailResponse getDetail() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 75;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            DetailResponse detailResponse = this.detail;
            int i5 = i2 + 55;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 76 / 0;
            }
            return detailResponse;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResumeResponse)) {
                int i2 = ColorUtilsCompanion + 109;
                FlutterError = i2 % 128;
                return i2 % 2 != 0;
            }
            ResumeResponse resumeResponse = (ResumeResponse) other;
            if (!Intrinsics.areEqual(this.title, resumeResponse.title)) {
                int i3 = FlutterError + 3;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.value, resumeResponse.value)) {
                return Intrinsics.areEqual(this.detail, resumeResponse.detail);
            }
            int i5 = FlutterError + 125;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }

        public final ResumeResponse copy(@Json(name = "title") String title, @Json(name = "value") String value, @Json(name = "detail") DetailResponse detail) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(value, "");
            Intrinsics.checkNotNullParameter(detail, "");
            ResumeResponse resumeResponse = new ResumeResponse(title, value, detail);
            int i2 = ColorUtilsCompanion + 25;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return resumeResponse;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final DetailResponse component3() {
            int i = 2 % 2;
            int i2 = FlutterError + 125;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            DetailResponse detailResponse = this.detail;
            int i4 = i3 + 79;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 44 / 0;
            }
            return detailResponse;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 35;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String str = this.value;
            if (i3 != 0) {
                int i4 = 58 / 0;
            }
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 7;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.title;
            int i5 = i2 + 5;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ ResumeResponse copy$default(ResumeResponse resumeResponse, String str, String str2, DetailResponse detailResponse, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 101;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0 && (i & 1) != 0) {
                str = resumeResponse.title;
            }
            if ((i & 2) != 0) {
                str2 = resumeResponse.value;
            }
            if ((i & 4) != 0) {
                int i5 = i3 + 93;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                detailResponse = resumeResponse.detail;
            }
            return resumeResponse.copy(str, str2, detailResponse);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$DetailResponse;", "", "", "label", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$DetailResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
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
            int i2 = IsEnabledMessage + 61;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 43;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.label.hashCode() * 31) + this.value.hashCode();
            int i4 = IsEnabledMessage + 91;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 82 / 0;
            }
            return iHashCode;
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 21;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.value;
            int i5 = i2 + 93;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 83;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.label;
            int i5 = i2 + 43;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessage + 63;
                IsEnabledMessageCompanion = i2 % 128;
                return i2 % 2 != 0;
            }
            if (!(other instanceof DetailResponse)) {
                return false;
            }
            DetailResponse detailResponse = (DetailResponse) other;
            if (Intrinsics.areEqual(this.label, detailResponse.label)) {
                return Intrinsics.areEqual(this.value, detailResponse.value);
            }
            int i3 = IsEnabledMessageCompanion + 39;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }

        public final DetailResponse copy(@Json(name = "label") String label, @Json(name = "value") String value) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(label, "");
            Intrinsics.checkNotNullParameter(value, "");
            DetailResponse detailResponse = new DetailResponse(label, value);
            int i2 = IsEnabledMessageCompanion + 37;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return detailResponse;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 7;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.value;
            int i5 = i3 + 63;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 63;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.label;
            int i5 = i3 + 13;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ DetailResponse copy$default(DetailResponse detailResponse, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 121;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            if (i3 % 2 != 0 && (i & 1) != 0) {
                int i5 = i4 + 51;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                str = detailResponse.label;
            }
            if ((i & 2) != 0) {
                int i7 = i4 + 49;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                str2 = detailResponse.value;
            }
            return detailResponse.copy(str, str2);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$PaymentOptionResponse;", "", "", "title", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$PaymentOptionItemResponse;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$PaymentOptionResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class PaymentOptionResponse {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        private final List<PaymentOptionItemResponse> items;
        private final String title;

        public PaymentOptionResponse(@Json(name = "title") String str, @Json(name = FirebaseAnalytics.Param.ITEMS) List<PaymentOptionItemResponse> list) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(list, "");
            this.title = str;
            this.items = list;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            List<PaymentOptionItemResponse> list = this.items;
            StringBuilder sb = new StringBuilder("PaymentOptionResponse(title=");
            sb.append(str);
            sb.append(", items=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 81;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 39;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.title.hashCode() * 31) + this.items.hashCode();
            int i4 = IsEnabledMessage + 5;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 45;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.title;
            int i5 = i2 + 105;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final List<PaymentOptionItemResponse> getItems() {
            int i = 2 % 2;
            int i2 = FlutterError + 85;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            List<PaymentOptionItemResponse> list = this.items;
            int i4 = i3 + 29;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return list;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessage + 27;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof PaymentOptionResponse)) {
                return false;
            }
            PaymentOptionResponse paymentOptionResponse = (PaymentOptionResponse) other;
            if (!Intrinsics.areEqual(this.title, paymentOptionResponse.title)) {
                int i4 = FlutterError + 11;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.items, paymentOptionResponse.items)) {
                return true;
            }
            int i6 = IsEnabledMessage + 15;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        public final PaymentOptionResponse copy(@Json(name = "title") String title, @Json(name = FirebaseAnalytics.Param.ITEMS) List<PaymentOptionItemResponse> items) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(items, "");
            PaymentOptionResponse paymentOptionResponse = new PaymentOptionResponse(title, items);
            int i2 = IsEnabledMessage + 59;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return paymentOptionResponse;
            }
            throw null;
        }

        public final List<PaymentOptionItemResponse> component2() {
            int i = 2 % 2;
            int i2 = FlutterError + 47;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            List<PaymentOptionItemResponse> list = this.items;
            int i5 = i3 + 81;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return list;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 87;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.title;
            int i5 = i2 + 67;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PaymentOptionResponse copy$default(PaymentOptionResponse paymentOptionResponse, String str, List list, int i, Object obj) {
            List<PaymentOptionItemResponse> list2;
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                str = paymentOptionResponse.title;
            }
            if ((i & 2) != 0) {
                int i3 = IsEnabledMessage;
                int i4 = i3 + 1;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    list2 = paymentOptionResponse.items;
                    int i5 = 77 / 0;
                } else {
                    list2 = paymentOptionResponse.items;
                }
                int i6 = i3 + 11;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                list = list2;
            }
            PaymentOptionResponse paymentOptionResponseCopy = paymentOptionResponse.copy(str, list);
            int i8 = IsEnabledMessage + 47;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                return paymentOptionResponseCopy;
            }
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJB\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$PaymentOptionItemResponse;", "", "", "title", "description", "action", "icon", "analyticsItemId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse$PaymentOptionItemResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getAction", "getIcon", "getAnalyticsItemId"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class PaymentOptionItemResponse {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final String action;
        private final String analyticsItemId;
        private final String description;
        private final String icon;
        private final String title;

        public PaymentOptionItemResponse(@Json(name = "title") String str, @Json(name = "description") String str2, @Json(name = "action") String str3, @Json(name = "icon") String str4, @Json(name = "analyticsItemId") String str5) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            Intrinsics.checkNotNullParameter(str4, "");
            Intrinsics.checkNotNullParameter(str5, "");
            this.title = str;
            this.description = str2;
            this.action = str3;
            this.icon = str4;
            this.analyticsItemId = str5;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            String str2 = this.description;
            String str3 = this.action;
            String str4 = this.icon;
            String str5 = this.analyticsItemId;
            StringBuilder sb = new StringBuilder("PaymentOptionItemResponse(title=");
            sb.append(str);
            sb.append(", description=");
            sb.append(str2);
            sb.append(", action=");
            sb.append(str3);
            sb.append(", icon=");
            sb.append(str4);
            sb.append(", analyticsItemId=");
            sb.append(str5);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 17;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 33;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.action.hashCode()) * 31) + this.icon.hashCode()) * 31) + this.analyticsItemId.hashCode();
            int i4 = FlutterError + 33;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 98 / 0;
            }
            return iHashCode;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = FlutterError + 25;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.title;
            }
            throw null;
        }

        public final String getIcon() {
            int i = 2 % 2;
            int i2 = FlutterError + 101;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.icon;
            int i5 = i3 + 109;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final String getDescription() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 23;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.description;
            int i5 = i2 + 111;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getAnalyticsItemId() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 17;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.analyticsItemId;
            int i4 = i2 + 29;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 84 / 0;
            }
            return str;
        }

        public final String getAction() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 105;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.action;
            int i5 = i2 + 119;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentOptionItemResponse)) {
                int i2 = IsEnabledMessageCompanion + 23;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            PaymentOptionItemResponse paymentOptionItemResponse = (PaymentOptionItemResponse) other;
            if (!Intrinsics.areEqual(this.title, paymentOptionItemResponse.title)) {
                int i4 = IsEnabledMessageCompanion + 61;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.description, paymentOptionItemResponse.description)) {
                return Intrinsics.areEqual(this.action, paymentOptionItemResponse.action) && Intrinsics.areEqual(this.icon, paymentOptionItemResponse.icon) && Intrinsics.areEqual(this.analyticsItemId, paymentOptionItemResponse.analyticsItemId);
            }
            int i6 = FlutterError + 79;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        public final PaymentOptionItemResponse copy(@Json(name = "title") String title, @Json(name = "description") String description, @Json(name = "action") String action, @Json(name = "icon") String icon, @Json(name = "analyticsItemId") String analyticsItemId) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(description, "");
            Intrinsics.checkNotNullParameter(action, "");
            Intrinsics.checkNotNullParameter(icon, "");
            Intrinsics.checkNotNullParameter(analyticsItemId, "");
            PaymentOptionItemResponse paymentOptionItemResponse = new PaymentOptionItemResponse(title, description, action, icon, analyticsItemId);
            int i2 = IsEnabledMessageCompanion + 19;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return paymentOptionItemResponse;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component5() {
            String str;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 65;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                str = this.analyticsItemId;
                int i4 = 69 / 0;
            } else {
                str = this.analyticsItemId;
            }
            int i5 = i2 + 31;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component4() {
            int i = 2 % 2;
            int i2 = FlutterError + 29;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.icon;
            }
            throw null;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = FlutterError + 109;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.action;
            int i5 = i3 + 27;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 69 / 0;
            }
            return str;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = FlutterError + 123;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.description;
            int i5 = i3 + 101;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 69;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String str = this.title;
            if (i3 != 0) {
                int i4 = 53 / 0;
            }
            return str;
        }

        public static /* synthetic */ PaymentOptionItemResponse copy$default(PaymentOptionItemResponse paymentOptionItemResponse, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                str = paymentOptionItemResponse.title;
            }
            String str6 = str;
            if ((i & 2) != 0) {
                str2 = paymentOptionItemResponse.description;
            }
            String str7 = str2;
            if ((i & 4) != 0) {
                int i3 = FlutterError + 37;
                int i4 = i3 % 128;
                IsEnabledMessageCompanion = i4;
                int i5 = i3 % 2;
                str3 = paymentOptionItemResponse.action;
                int i6 = i4 + 111;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
            }
            String str8 = str3;
            if ((i & 8) != 0) {
                int i8 = FlutterError + 19;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                str4 = paymentOptionItemResponse.icon;
            }
            String str9 = str4;
            if ((i & 16) != 0) {
                int i10 = IsEnabledMessageCompanion + 45;
                FlutterError = i10 % 128;
                if (i10 % 2 != 0) {
                    String str10 = paymentOptionItemResponse.analyticsItemId;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                str5 = paymentOptionItemResponse.analyticsItemId;
            }
            return paymentOptionItemResponse.copy(str6, str7, str8, str9, str5);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.navigationTitle;
        ResumeResponse resumeResponse = this.resume;
        PaymentOptionResponse paymentOptionResponse = this.paymentOption;
        StringBuilder sb = new StringBuilder("RotativeLoanPaymentOptionsResponse(navigationTitle=");
        sb.append(str);
        sb.append(", resume=");
        sb.append(resumeResponse);
        sb.append(", paymentOption=");
        sb.append(paymentOptionResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.navigationTitle.hashCode() * 31) + this.resume.hashCode()) * 31) + this.paymentOption.hashCode();
        int i4 = ColorUtils + 109;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 21 / 0;
        }
        return iHashCode;
    }

    public final ResumeResponse getResume() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.resume;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PaymentOptionResponse getPaymentOption() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.paymentOption;
        }
        throw null;
    }

    public final String getNavigationTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.navigationTitle;
        int i4 = i3 + 41;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof RotativeLoanPaymentOptionsResponse)) {
            return false;
        }
        RotativeLoanPaymentOptionsResponse rotativeLoanPaymentOptionsResponse = (RotativeLoanPaymentOptionsResponse) other;
        if (!Intrinsics.areEqual(this.navigationTitle, rotativeLoanPaymentOptionsResponse.navigationTitle)) {
            int i3 = ColorUtils + 87;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.resume, rotativeLoanPaymentOptionsResponse.resume)) {
            int i5 = ColorUtils + 35;
            IsEnabledMessage = i5 % 128;
            return i5 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.paymentOption, rotativeLoanPaymentOptionsResponse.paymentOption)) {
            return true;
        }
        int i6 = IsEnabledMessage + 45;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final RotativeLoanPaymentOptionsResponse copy(@Json(name = "navigationTitle") String navigationTitle, @Json(name = "resume") ResumeResponse resume, @Json(name = "paymentOption") PaymentOptionResponse paymentOption) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(navigationTitle, "");
        Intrinsics.checkNotNullParameter(resume, "");
        Intrinsics.checkNotNullParameter(paymentOption, "");
        RotativeLoanPaymentOptionsResponse rotativeLoanPaymentOptionsResponse = new RotativeLoanPaymentOptionsResponse(navigationTitle, resume, paymentOption);
        int i2 = IsEnabledMessage + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanPaymentOptionsResponse;
        }
        throw null;
    }

    public final PaymentOptionResponse component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PaymentOptionResponse paymentOptionResponse = this.paymentOption;
        if (i3 != 0) {
            int i4 = 81 / 0;
        }
        return paymentOptionResponse;
    }

    public final ResumeResponse component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ResumeResponse resumeResponse = this.resume;
        int i5 = i2 + 103;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return resumeResponse;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.navigationTitle;
        int i5 = i3 + 11;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ RotativeLoanPaymentOptionsResponse copy$default(RotativeLoanPaymentOptionsResponse rotativeLoanPaymentOptionsResponse, String str, ResumeResponse resumeResponse, PaymentOptionResponse paymentOptionResponse, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 59;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0 && (i & 1) != 0) {
            str = rotativeLoanPaymentOptionsResponse.navigationTitle;
        }
        if ((i & 2) != 0) {
            resumeResponse = rotativeLoanPaymentOptionsResponse.resume;
            int i5 = i3 + 95;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 4) != 0) {
            paymentOptionResponse = rotativeLoanPaymentOptionsResponse.paymentOption;
        }
        RotativeLoanPaymentOptionsResponse rotativeLoanPaymentOptionsResponseCopy = rotativeLoanPaymentOptionsResponse.copy(str, resumeResponse, paymentOptionResponse);
        int i7 = IsEnabledMessage + 91;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return rotativeLoanPaymentOptionsResponseCopy;
    }
}
