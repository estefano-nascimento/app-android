package br.com.xpinc.credit.rotativeloan.domain.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u0004 !\"#B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel;", "", "", "navigationTitle", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$Resume;", "resume", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$PaymentOption;", "paymentOption", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$Resume;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$PaymentOption;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$Resume;", "component3", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$PaymentOption;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$Resume;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$PaymentOption;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getNavigationTitle", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$Resume;", "getResume", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$PaymentOption;", "getPaymentOption", "Resume", "Detail", "PaymentOption", "PaymentOptionItem"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanPaymentOptionsModel {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String navigationTitle;
    private final PaymentOption paymentOption;
    private final Resume resume;

    public RotativeLoanPaymentOptionsModel(String str, Resume resume, PaymentOption paymentOption) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(resume, "");
        Intrinsics.checkNotNullParameter(paymentOption, "");
        this.navigationTitle = str;
        this.resume = resume;
        this.paymentOption = paymentOption;
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$Resume;", "", "", "title", "value", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$Detail;", "detail", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$Detail;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$Detail;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$Detail;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$Resume;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getValue", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$Detail;", "getDetail"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Resume {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;
        private final Detail detail;
        private final String title;
        private final String value;

        public Resume(String str, String str2, Detail detail) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(detail, "");
            this.title = str;
            this.value = str2;
            this.detail = detail;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            String str2 = this.value;
            Detail detail = this.detail;
            StringBuilder sb = new StringBuilder("Resume(title=");
            sb.append(str);
            sb.append(", value=");
            sb.append(str2);
            sb.append(", detail=");
            sb.append(detail);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 65;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 39;
            ColorUtilsCompanion = i2 % 128;
            int iHashCode = i2 % 2 == 0 ? (((this.title.hashCode() << 7) - this.value.hashCode()) >> 47) - this.detail.hashCode() : (((this.title.hashCode() * 31) + this.value.hashCode()) * 31) + this.detail.hashCode();
            int i3 = ColorUtilsCompanion + 17;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final String getValue() {
            String str;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 13;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 == 0) {
                str = this.value;
                int i4 = 33 / 0;
            } else {
                str = this.value;
            }
            int i5 = i3 + 99;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 93;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            String str = this.title;
            int i4 = i3 + 23;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final Detail getDetail() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 63;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Detail detail = this.detail;
            int i4 = i3 + 3;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 89 / 0;
            }
            return detail;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessageCompanion + 105;
                ColorUtilsCompanion = i2 % 128;
                return i2 % 2 != 0;
            }
            if (!(other instanceof Resume)) {
                return false;
            }
            Resume resume = (Resume) other;
            if (!Intrinsics.areEqual(this.title, resume.title)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.value, resume.value)) {
                int i3 = ColorUtilsCompanion + 97;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.detail, resume.detail)) {
                return true;
            }
            int i5 = IsEnabledMessageCompanion + 11;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }

        public final Resume copy(String title, String value, Detail detail) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(value, "");
            Intrinsics.checkNotNullParameter(detail, "");
            Resume resume = new Resume(title, value, detail);
            int i2 = IsEnabledMessageCompanion + 57;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 55 / 0;
            }
            return resume;
        }

        public final Detail component3() {
            Detail detail;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 115;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                detail = this.detail;
                int i4 = 20 / 0;
            } else {
                detail = this.detail;
            }
            int i5 = i2 + 103;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return detail;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 25;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.value;
            int i5 = i3 + 61;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 3;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 81;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ Resume copy$default(Resume resume, String str, String str2, Detail detail, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 119;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                str = resume.title;
            }
            if ((i & 2) != 0) {
                str2 = resume.value;
                int i6 = i4 + 119;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
            if ((i & 4) != 0) {
                detail = resume.detail;
                int i8 = i4 + 39;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
            }
            return resume.copy(str, str2, detail);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$Detail;", "", "", "label", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$Detail;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Detail {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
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
            int i2 = ColorUtilsCompanion + 1;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 121;
            ColorUtilsCompanion = i2 % 128;
            int iHashCode = i2 % 2 != 0 ? (this.label.hashCode() << 76) * this.value.hashCode() : (this.label.hashCode() * 31) + this.value.hashCode();
            int i3 = FlutterError + 27;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = FlutterError + 59;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.value;
            int i5 = i3 + 69;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getLabel() {
            String str;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 5;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                str = this.label;
                int i4 = 96 / 0;
            } else {
                str = this.label;
            }
            int i5 = i2 + 69;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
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
            if (!(other instanceof Detail)) {
                int i2 = ColorUtilsCompanion + 105;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            Detail detail = (Detail) other;
            if (Intrinsics.areEqual(this.label, detail.label)) {
                return Intrinsics.areEqual(this.value, detail.value);
            }
            int i4 = FlutterError + 9;
            int i5 = i4 % 128;
            ColorUtilsCompanion = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 117;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }

        public final Detail copy(String label, String value) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(label, "");
            Intrinsics.checkNotNullParameter(value, "");
            Detail detail = new Detail(label, value);
            int i2 = ColorUtilsCompanion + 39;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return detail;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 33;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.value;
            int i5 = i3 + 25;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            String str;
            int i = 2 % 2;
            int i2 = FlutterError + 121;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 != 0) {
                str = this.label;
                int i4 = 24 / 0;
            } else {
                str = this.label;
            }
            int i5 = i3 + 15;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ Detail copy$default(Detail detail, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 95;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
                int i5 = i3 + 47;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                str = detail.label;
            }
            if ((i & 2) != 0) {
                int i7 = ColorUtilsCompanion + 49;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                str2 = detail.value;
            }
            return detail.copy(str, str2);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$PaymentOption;", "", "", "title", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$PaymentOptionItem;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$PaymentOption;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class PaymentOption {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;
        private final List<PaymentOptionItem> items;
        private final String title;

        public PaymentOption(String str, List<PaymentOptionItem> list) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(list, "");
            this.title = str;
            this.items = list;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            List<PaymentOptionItem> list = this.items;
            StringBuilder sb = new StringBuilder("PaymentOption(title=");
            sb.append(str);
            sb.append(", items=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 17;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 45;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.title.hashCode() * 31) + this.items.hashCode();
            int i4 = ColorUtils + 49;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getTitle() {
            String str;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 49;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 == 0) {
                str = this.title;
                int i4 = 41 / 0;
            } else {
                str = this.title;
            }
            int i5 = i3 + 81;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final List<PaymentOptionItem> getItems() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 67;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            List<PaymentOptionItem> list = this.items;
            int i4 = i2 + 3;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return list;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessageCompanion + 13;
                ColorUtils = i2 % 128;
                return i2 % 2 != 0;
            }
            if (other instanceof PaymentOption) {
                PaymentOption paymentOption = (PaymentOption) other;
                if (Intrinsics.areEqual(this.title, paymentOption.title)) {
                    return Intrinsics.areEqual(this.items, paymentOption.items);
                }
                int i3 = IsEnabledMessageCompanion + 91;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            int i5 = ColorUtils + 19;
            int i6 = i5 % 128;
            IsEnabledMessageCompanion = i6;
            int i7 = i5 % 2;
            int i8 = i6 + 105;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 19 / 0;
            }
            return false;
        }

        public final PaymentOption copy(String title, List<PaymentOptionItem> items) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(items, "");
            PaymentOption paymentOption = new PaymentOption(title, items);
            int i2 = IsEnabledMessageCompanion + 37;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return paymentOption;
        }

        public final List<PaymentOptionItem> component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 107;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.items;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 17;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            String str = this.title;
            if (i3 == 0) {
                int i4 = 75 / 0;
            }
            return str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PaymentOption copy$default(PaymentOption paymentOption, String str, List list, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 55;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 1;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    String str2 = paymentOption.title;
                    throw null;
                }
                str = paymentOption.title;
            }
            if ((i & 2) != 0) {
                list = paymentOption.items;
            }
            return paymentOption.copy(str, list);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJB\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$PaymentOptionItem;", "", "", "title", "description", "action", "icon", "analyticsItemId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$PaymentOptionItem;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getAction", "getIcon", "getAnalyticsItemId"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class PaymentOptionItem {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final String action;
        private final String analyticsItemId;
        private final String description;
        private final String icon;
        private final String title;

        public PaymentOptionItem(String str, String str2, String str3, String str4, String str5) {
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
            StringBuilder sb = new StringBuilder("PaymentOptionItem(title=");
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
            int i2 = FlutterError + 5;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 47;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.action.hashCode()) * 31) + this.icon.hashCode()) * 31) + this.analyticsItemId.hashCode();
            int i4 = FlutterError + 99;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 55;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            String str = this.title;
            int i4 = i3 + 117;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String getIcon() {
            int i = 2 % 2;
            int i2 = FlutterError + 13;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.icon;
            int i5 = i3 + 97;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getDescription() {
            int i = 2 % 2;
            int i2 = FlutterError + 107;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.description;
            if (i3 == 0) {
                int i4 = 43 / 0;
            }
            return str;
        }

        public final String getAnalyticsItemId() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 53;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.analyticsItemId;
            int i5 = i2 + 43;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getAction() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 51;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.action;
            int i5 = i2 + 81;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentOptionItem)) {
                return false;
            }
            PaymentOptionItem paymentOptionItem = (PaymentOptionItem) other;
            if (!Intrinsics.areEqual(this.title, paymentOptionItem.title)) {
                int i2 = IsEnabledMessageCompanion + 47;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.description, paymentOptionItem.description)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.action, paymentOptionItem.action)) {
                int i4 = FlutterError + 13;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.icon, paymentOptionItem.icon)) {
                int i6 = IsEnabledMessageCompanion + 91;
                FlutterError = i6 % 128;
                return i6 % 2 != 0;
            }
            if (Intrinsics.areEqual(this.analyticsItemId, paymentOptionItem.analyticsItemId)) {
                return true;
            }
            int i7 = FlutterError + 5;
            IsEnabledMessageCompanion = i7 % 128;
            return i7 % 2 == 0;
        }

        public final PaymentOptionItem copy(String title, String description, String action, String icon, String analyticsItemId) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(description, "");
            Intrinsics.checkNotNullParameter(action, "");
            Intrinsics.checkNotNullParameter(icon, "");
            Intrinsics.checkNotNullParameter(analyticsItemId, "");
            PaymentOptionItem paymentOptionItem = new PaymentOptionItem(title, description, action, icon, analyticsItemId);
            int i2 = IsEnabledMessageCompanion + 1;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return paymentOptionItem;
        }

        public final String component5() {
            int i = 2 % 2;
            int i2 = FlutterError + 107;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.analyticsItemId;
            if (i3 == 0) {
                int i4 = 4 / 0;
            }
            return str;
        }

        public final String component4() {
            int i = 2 % 2;
            int i2 = FlutterError + 75;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.icon;
            }
            throw null;
        }

        public final String component3() {
            String str;
            int i = 2 % 2;
            int i2 = FlutterError + 53;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 == 0) {
                str = this.action;
                int i4 = 64 / 0;
            } else {
                str = this.action;
            }
            int i5 = i3 + 101;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 31;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return this.description;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 115;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String str = this.title;
            if (i3 != 0) {
                int i4 = 57 / 0;
            }
            return str;
        }

        public static /* synthetic */ PaymentOptionItem copy$default(PaymentOptionItem paymentOptionItem, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                str = paymentOptionItem.title;
            }
            String str6 = str;
            if ((i & 2) != 0) {
                int i3 = IsEnabledMessageCompanion + 67;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                str2 = paymentOptionItem.description;
            }
            String str7 = str2;
            if ((i & 4) != 0) {
                str3 = paymentOptionItem.action;
                int i5 = IsEnabledMessageCompanion + 105;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
            String str8 = str3;
            if ((i & 8) != 0) {
                str4 = paymentOptionItem.icon;
            }
            String str9 = str4;
            if ((i & 16) != 0) {
                int i7 = FlutterError + 121;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                str5 = paymentOptionItem.analyticsItemId;
            }
            PaymentOptionItem paymentOptionItemCopy = paymentOptionItem.copy(str6, str7, str8, str9, str5);
            int i9 = IsEnabledMessageCompanion + 55;
            FlutterError = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 42 / 0;
            }
            return paymentOptionItemCopy;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.navigationTitle;
        Resume resume = this.resume;
        PaymentOption paymentOption = this.paymentOption;
        StringBuilder sb = new StringBuilder("RotativeLoanPaymentOptionsModel(navigationTitle=");
        sb.append(str);
        sb.append(", resume=");
        sb.append(resume);
        sb.append(", paymentOption=");
        sb.append(paymentOption);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 94 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        FlutterError = i2 % 128;
        int iHashCode = (i2 % 2 == 0 ? ((this.navigationTitle.hashCode() + 95) % this.resume.hashCode()) >> 17 : ((this.navigationTitle.hashCode() * 31) + this.resume.hashCode()) * 31) + this.paymentOption.hashCode();
        int i3 = ColorUtils + 25;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final Resume getResume() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 105;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Resume resume = this.resume;
        int i5 = i2 + 115;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return resume;
        }
        throw null;
    }

    public final PaymentOption getPaymentOption() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.paymentOption;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getNavigationTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.navigationTitle;
        int i5 = i3 + 27;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r6 = (br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.navigationTitle, r6.navigationTitle)) == true) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.resume, r6.resume) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.paymentOption, r6.paymentOption) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
    
        r6 = br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel.ColorUtils;
        r1 = r6 + 93;
        br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel.FlutterError = r1 % 128;
        r1 = r1 % 2;
        r6 = r6 + 59;
        br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel.FlutterError = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0052, code lost:
    
        r6 = br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel.ColorUtils + 27;
        br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel.FlutterError = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
    
        if ((r6 % 2) != 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel.FlutterError
            int r1 = r1 + 61
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L16
            r1 = 28
            int r1 = r1 / r3
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r2
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel
            if (r1 != 0) goto L1e
            return r3
        L1e:
            br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel r6 = (br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel) r6
            java.lang.String r1 = r5.navigationTitle
            java.lang.String r4 = r6.navigationTitle
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            r1 = r1 ^ r2
            if (r1 == r2) goto L52
            br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel$Resume r1 = r5.resume
            br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel$Resume r4 = r6.resume
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L36
            return r3
        L36:
            br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel$PaymentOption r1 = r5.paymentOption
            br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel$PaymentOption r6 = r6.paymentOption
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L51
            int r6 = br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel.ColorUtils
            int r1 = r6 + 93
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel.FlutterError = r2
            int r1 = r1 % r0
            int r6 = r6 + 59
            int r1 = r6 % 128
            br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel.FlutterError = r1
            int r6 = r6 % r0
            return r3
        L51:
            return r2
        L52:
            int r6 = br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel.ColorUtils
            int r6 = r6 + 27
            int r1 = r6 % 128
            br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel.FlutterError = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L5e
            goto L5f
        L5e:
            r2 = r3
        L5f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel.equals(java.lang.Object):boolean");
    }

    public final RotativeLoanPaymentOptionsModel copy(String navigationTitle, Resume resume, PaymentOption paymentOption) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(navigationTitle, "");
        Intrinsics.checkNotNullParameter(resume, "");
        Intrinsics.checkNotNullParameter(paymentOption, "");
        RotativeLoanPaymentOptionsModel rotativeLoanPaymentOptionsModel = new RotativeLoanPaymentOptionsModel(navigationTitle, resume, paymentOption);
        int i2 = FlutterError + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanPaymentOptionsModel;
    }

    public final PaymentOption component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        PaymentOption paymentOption = this.paymentOption;
        int i5 = i3 + 75;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 44 / 0;
        }
        return paymentOption;
    }

    public final Resume component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Resume resume = this.resume;
        int i5 = i3 + 93;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return resume;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 65;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.navigationTitle;
        int i4 = i2 + 25;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ RotativeLoanPaymentOptionsModel copy$default(RotativeLoanPaymentOptionsModel rotativeLoanPaymentOptionsModel, String str, Resume resume, PaymentOption paymentOption, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = rotativeLoanPaymentOptionsModel.navigationTitle;
            int i3 = ColorUtils + 5;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError + 107;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            resume = rotativeLoanPaymentOptionsModel.resume;
        }
        if ((i & 4) != 0) {
            int i7 = FlutterError + 119;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0) {
                PaymentOption paymentOption2 = rotativeLoanPaymentOptionsModel.paymentOption;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            paymentOption = rotativeLoanPaymentOptionsModel.paymentOption;
        }
        return rotativeLoanPaymentOptionsModel.copy(str, resume, paymentOption);
    }
}
