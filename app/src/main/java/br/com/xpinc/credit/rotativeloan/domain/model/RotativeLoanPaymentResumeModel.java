package br.com.xpinc.credit.rotativeloan.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.ErrorBundle;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001:\u0002!\"B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ>\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\fR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b \u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentResumeModel;", "", "", "navigationTitle", "title", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentResumeModel$Detail;", ErrorBundle.DETAIL_ENTRY, "buttonTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentResumeModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getNavigationTitle", "getTitle", "Ljava/util/List;", "getDetails", "getButtonTitle", "Detail", "DataList"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanPaymentResumeModel {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String buttonTitle;
    private final List<Detail> details;
    private final String navigationTitle;
    private final String title;

    public RotativeLoanPaymentResumeModel(String str, String str2, List<Detail> list, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.navigationTitle = str;
        this.title = str2;
        this.details = list;
        this.buttonTitle = str3;
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentResumeModel$Detail;", "", "", "title", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentResumeModel$DataList;", "dataList", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentResumeModel$Detail;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getDataList"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Detail {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private final List<DataList> dataList;
        private final String title;

        public Detail(String str, List<DataList> list) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(list, "");
            this.title = str;
            this.dataList = list;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            List<DataList> list = this.dataList;
            StringBuilder sb = new StringBuilder("Detail(title=");
            sb.append(str);
            sb.append(", dataList=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 31;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 1;
            FlutterError = i2 % 128;
            int iHashCode = i2 % 2 != 0 ? (this.title.hashCode() >>> 68) % this.dataList.hashCode() : (this.title.hashCode() * 31) + this.dataList.hashCode();
            int i3 = FlutterError + 63;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = FlutterError + 5;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 113;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final List<DataList> getDataList() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 29;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            List<DataList> list = this.dataList;
            int i4 = i3 + 3;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return list;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Detail)) {
                return false;
            }
            Detail detail = (Detail) other;
            if (!Intrinsics.areEqual(this.title, detail.title)) {
                int i2 = FlutterError;
                int i3 = i2 + 25;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                int i5 = i2 + 125;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 65 / 0;
                }
                return false;
            }
            if (Intrinsics.areEqual(this.dataList, detail.dataList)) {
                return true;
            }
            int i7 = IsEnabledMessage;
            int i8 = i7 + 67;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            int i10 = i7 + 63;
            FlutterError = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 7 / 0;
            }
            return false;
        }

        public final Detail copy(String title, List<DataList> dataList) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(dataList, "");
            Detail detail = new Detail(title, dataList);
            int i2 = IsEnabledMessage + 7;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return detail;
        }

        public final List<DataList> component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 41;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            List<DataList> list = this.dataList;
            int i5 = i3 + 21;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return list;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 77;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 91;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Detail copy$default(Detail detail, String str, List list, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 103;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 113;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    str = detail.title;
                    int i7 = 30 / 0;
                } else {
                    str = detail.title;
                }
                int i8 = i4 + 71;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
            }
            if ((i & 2) != 0) {
                list = detail.dataList;
            }
            return detail.copy(str, list);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ:\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentResumeModel$DataList;", "", "", "label", "value", "explain", "", "hasDivisor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentResumeModel$DataList;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getValue", "getExplain", "Z", "getHasDivisor"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class DataList {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;
        private final String explain;
        private final boolean hasDivisor;
        private final String label;
        private final String value;

        public DataList(String str, String str2, String str3, boolean z) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.label = str;
            this.value = str2;
            this.explain = str3;
            this.hasDivisor = z;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.label;
            String str2 = this.value;
            String str3 = this.explain;
            boolean z = this.hasDivisor;
            StringBuilder sb = new StringBuilder("DataList(label=");
            sb.append(str);
            sb.append(", value=");
            sb.append(str2);
            sb.append(", explain=");
            sb.append(str3);
            sb.append(", hasDivisor=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 33;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int iHashCode2 = this.label.hashCode();
            int iHashCode3 = this.value.hashCode();
            String str = this.explain;
            if (str == null) {
                int i2 = ColorUtils + 15;
                int i3 = i2 % 128;
                IsEnabledMessageCompanion = i3;
                int i4 = i2 % 2;
                int i5 = i3 + 45;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
            }
            return (((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode) * 31) + UByte$$ExternalSyntheticBackport0.m(this.hasDivisor);
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 15;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.value;
            int i5 = i3 + 95;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = ColorUtils + 85;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.label;
            if (i3 != 0) {
                int i4 = 30 / 0;
            }
            return str;
        }

        public final boolean getHasDivisor() {
            int i = 2 % 2;
            int i2 = ColorUtils + 67;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.hasDivisor;
            }
            throw null;
        }

        public final String getExplain() {
            int i = 2 % 2;
            int i2 = ColorUtils + 73;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.explain;
            int i5 = i3 + 21;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 46 / 0;
            }
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessageCompanion + 103;
                ColorUtils = i2 % 128;
                return i2 % 2 != 0;
            }
            if (!(other instanceof DataList)) {
                return false;
            }
            DataList dataList = (DataList) other;
            if (!Intrinsics.areEqual(this.label, dataList.label)) {
                int i3 = IsEnabledMessageCompanion + 9;
                ColorUtils = i3 % 128;
                return i3 % 2 == 0;
            }
            if (!Intrinsics.areEqual(this.value, dataList.value)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.explain, dataList.explain)) {
                int i4 = IsEnabledMessageCompanion + 115;
                int i5 = i4 % 128;
                ColorUtils = i5;
                int i6 = i4 % 2;
                int i7 = i5 + 99;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
            if (this.hasDivisor != dataList.hasDivisor) {
                int i9 = ColorUtils + 107;
                IsEnabledMessageCompanion = i9 % 128;
                return i9 % 2 != 0;
            }
            int i10 = ColorUtils + 109;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 83 / 0;
            }
            return true;
        }

        public final DataList copy(String label, String value, String explain, boolean hasDivisor) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(label, "");
            Intrinsics.checkNotNullParameter(value, "");
            DataList dataList = new DataList(label, value, explain, hasDivisor);
            int i2 = ColorUtils + 25;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 55 / 0;
            }
            return dataList;
        }

        public final boolean component4() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 97;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.hasDivisor;
            int i5 = i2 + 71;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 38 / 0;
            }
            return z;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 107;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.explain;
            int i5 = i3 + 59;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 99;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            String str = this.value;
            int i5 = i2 + 63;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 97;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            String str = this.label;
            int i5 = i2 + 71;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ DataList copy$default(DataList dataList, String str, String str2, String str3, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 47;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                str = dataList.label;
                int i6 = i4 + 3;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }
            if ((i & 2) != 0) {
                int i8 = ColorUtils + 5;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                str2 = dataList.value;
            }
            if ((i & 4) != 0) {
                str3 = dataList.explain;
            }
            if ((i & 8) != 0) {
                z = dataList.hasDivisor;
            }
            return dataList.copy(str, str2, str3, z);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.navigationTitle;
        String str2 = this.title;
        List<Detail> list = this.details;
        String str3 = this.buttonTitle;
        StringBuilder sb = new StringBuilder("RotativeLoanPaymentResumeModel(navigationTitle=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", details=");
        sb.append(list);
        sb.append(", buttonTitle=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        return (i2 % 2 != 0 ? ((((r0 >> 38) >> this.title.hashCode()) - 64) + this.details.hashCode()) - 117 : ((((this.navigationTitle.hashCode() * 31) + this.title.hashCode()) * 31) + this.details.hashCode()) * 31) + this.buttonTitle.hashCode();
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 123;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 13;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getNavigationTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.navigationTitle;
        if (i3 == 0) {
            int i4 = 69 / 0;
        }
        return str;
    }

    public final List<Detail> getDetails() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<Detail> list = this.details;
        int i5 = i3 + 109;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getButtonTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.buttonTitle;
        if (i3 != 0) {
            int i4 = 79 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            int i4 = i3 + 101;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(other instanceof RotativeLoanPaymentResumeModel)) {
            return false;
        }
        RotativeLoanPaymentResumeModel rotativeLoanPaymentResumeModel = (RotativeLoanPaymentResumeModel) other;
        if (!Intrinsics.areEqual(this.navigationTitle, rotativeLoanPaymentResumeModel.navigationTitle)) {
            int i6 = FlutterError + 29;
            ColorUtils = i6 % 128;
            return i6 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.title, rotativeLoanPaymentResumeModel.title)) {
            if (!(!Intrinsics.areEqual(this.details, rotativeLoanPaymentResumeModel.details))) {
                if (Intrinsics.areEqual(this.buttonTitle, rotativeLoanPaymentResumeModel.buttonTitle)) {
                    return true;
                }
                int i7 = ColorUtils;
                int i8 = i7 + 105;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                int i10 = i7 + 89;
                FlutterError = i10 % 128;
                if (i10 % 2 == 0) {
                    return false;
                }
                obj.hashCode();
                throw null;
            }
            int i11 = FlutterError + 15;
            ColorUtils = i11 % 128;
            if (i11 % 2 == 0) {
                int i12 = 38 / 0;
            }
        }
        return false;
    }

    public final RotativeLoanPaymentResumeModel copy(String navigationTitle, String title, List<Detail> details, String buttonTitle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(navigationTitle, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(details, "");
        Intrinsics.checkNotNullParameter(buttonTitle, "");
        RotativeLoanPaymentResumeModel rotativeLoanPaymentResumeModel = new RotativeLoanPaymentResumeModel(navigationTitle, title, details, buttonTitle);
        int i2 = FlutterError + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanPaymentResumeModel;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.buttonTitle;
        int i5 = i3 + 17;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<Detail> component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.details;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.navigationTitle;
        if (i3 == 0) {
            int i4 = 57 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RotativeLoanPaymentResumeModel copy$default(RotativeLoanPaymentResumeModel rotativeLoanPaymentResumeModel, String str, String str2, List list, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 77;
        int i4 = i3 % 128;
        ColorUtils = i4;
        Object obj2 = null;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            int i5 = i4 + 119;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                String str4 = rotativeLoanPaymentResumeModel.navigationTitle;
                obj2.hashCode();
                throw null;
            }
            str = rotativeLoanPaymentResumeModel.navigationTitle;
        }
        if ((i & 2) != 0) {
            str2 = rotativeLoanPaymentResumeModel.title;
        }
        if ((i & 4) != 0) {
            list = rotativeLoanPaymentResumeModel.details;
            int i6 = i4 + 117;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 8) != 0) {
            int i8 = i4 + 93;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                String str5 = rotativeLoanPaymentResumeModel.buttonTitle;
                obj2.hashCode();
                throw null;
            }
            str3 = rotativeLoanPaymentResumeModel.buttonTitle;
        }
        return rotativeLoanPaymentResumeModel.copy(str, str2, list, str3);
    }
}
