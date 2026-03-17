package br.com.xpinc.credit.rotativeloan.data.response;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.ErrorBundle;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001:\u0002!\"B5\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ>\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0003\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\fR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b \u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentResumeResponse;", "", "", "navigationTitle", "title", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentResumeResponse$DetailResponse;", ErrorBundle.DETAIL_ENTRY, "buttonTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentResumeResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getNavigationTitle", "getTitle", "Ljava/util/List;", "getDetails", "getButtonTitle", "DetailResponse", "DataListResponse"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanPaymentResumeResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String buttonTitle;
    private final List<DetailResponse> details;
    private final String navigationTitle;
    private final String title;

    public RotativeLoanPaymentResumeResponse(@Json(name = "navigationTitle") String str, @Json(name = "title") String str2, @Json(name = ErrorBundle.DETAIL_ENTRY) List<DetailResponse> list, @Json(name = "buttonTitle") String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.navigationTitle = str;
        this.title = str2;
        this.details = list;
        this.buttonTitle = str3;
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentResumeResponse$DetailResponse;", "", "", "title", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentResumeResponse$DataListResponse;", "dataList", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentResumeResponse$DetailResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getDataList"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class DetailResponse {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private final List<DataListResponse> dataList;
        private final String title;

        public DetailResponse(@Json(name = "title") String str, @Json(name = "dataList") List<DataListResponse> list) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(list, "");
            this.title = str;
            this.dataList = list;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            List<DataListResponse> list = this.dataList;
            StringBuilder sb = new StringBuilder("DetailResponse(title=");
            sb.append(str);
            sb.append(", dataList=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 65;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 75 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 113;
            IsEnabledMessage = i2 % 128;
            int iHashCode = i2 % 2 == 0 ? (this.title.hashCode() - 88) << this.dataList.hashCode() : (this.title.hashCode() * 31) + this.dataList.hashCode();
            int i3 = IsEnabledMessage + 5;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getTitle() {
            String str;
            int i = 2 % 2;
            int i2 = FlutterError + 85;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                str = this.title;
                int i4 = 6 / 0;
            } else {
                str = this.title;
            }
            int i5 = i3 + 15;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final List<DataListResponse> getDataList() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 109;
            int i3 = i2 % 128;
            FlutterError = i3;
            Object obj = null;
            if (i2 % 2 != 0) {
                throw null;
            }
            List<DataListResponse> list = this.dataList;
            int i4 = i3 + 63;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return list;
            }
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 111;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            if (this == other) {
                int i6 = i4 + 99;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return true;
            }
            if (!(other instanceof DetailResponse)) {
                int i8 = i2 + 95;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 != 0) {
                    return false;
                }
                throw null;
            }
            DetailResponse detailResponse = (DetailResponse) other;
            if (!Intrinsics.areEqual(this.title, detailResponse.title)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.dataList, detailResponse.dataList)) {
                int i9 = FlutterError + 59;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                return false;
            }
            int i11 = IsEnabledMessage + 67;
            FlutterError = i11 % 128;
            if (i11 % 2 == 0) {
                return true;
            }
            throw null;
        }

        public final DetailResponse copy(@Json(name = "title") String title, @Json(name = "dataList") List<DataListResponse> dataList) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(dataList, "");
            DetailResponse detailResponse = new DetailResponse(title, dataList);
            int i2 = IsEnabledMessage + 15;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return detailResponse;
        }

        public final List<DataListResponse> component2() {
            List<DataListResponse> list;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 121;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 != 0) {
                list = this.dataList;
                int i4 = 14 / 0;
            } else {
                list = this.dataList;
            }
            int i5 = i3 + 119;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return list;
            }
            throw null;
        }

        public final String component1() {
            String str;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 59;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 != 0) {
                str = this.title;
                int i4 = 74 / 0;
            } else {
                str = this.title;
            }
            int i5 = i3 + 77;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DetailResponse copy$default(DetailResponse detailResponse, String str, List list, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 81;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 49;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                str = detailResponse.title;
            }
            if ((i & 2) != 0) {
                int i8 = IsEnabledMessage + 13;
                FlutterError = i8 % 128;
                if (i8 % 2 != 0) {
                    List<DataListResponse> list2 = detailResponse.dataList;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                list = detailResponse.dataList;
            }
            DetailResponse detailResponseCopy = detailResponse.copy(str, list);
            int i9 = FlutterError + 27;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 == 0) {
                int i10 = 30 / 0;
            }
            return detailResponseCopy;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ0\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentResumeResponse$DataListResponse;", "", "", "label", "value", "explain", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentResumeResponse$DataListResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getValue", "getExplain"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class DataListResponse {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private final String explain;
        private final String label;
        private final String value;

        public DataListResponse(@Json(name = "label") String str, @Json(name = "value") String str2, @Json(name = "explain") String str3) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.label = str;
            this.value = str2;
            this.explain = str3;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.label;
            String str2 = this.value;
            String str3 = this.explain;
            StringBuilder sb = new StringBuilder("DataListResponse(label=");
            sb.append(str);
            sb.append(", value=");
            sb.append(str2);
            sb.append(", explain=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 89;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 62 / 0;
            }
            return string;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x003d A[PHI: r1 r3 r4
          0x003d: PHI (r1v12 int) = (r1v5 int), (r1v14 int) binds: [B:8:0x0031, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]
          0x003d: PHI (r3v5 int) = (r3v1 int), (r3v7 int) binds: [B:8:0x0031, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]
          0x003d: PHI (r4v5 java.lang.String) = (r4v0 java.lang.String), (r4v8 java.lang.String) binds: [B:8:0x0031, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0033 A[PHI: r1 r3
          0x0033: PHI (r1v6 int) = (r1v5 int), (r1v14 int) binds: [B:8:0x0031, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]
          0x0033: PHI (r3v2 int) = (r3v1 int), (r3v7 int) binds: [B:8:0x0031, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final int hashCode() {
            /*
                r6 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanPaymentResumeResponse.DataListResponse.ColorUtilsCompanion
                int r1 = r1 + 23
                int r2 = r1 % 128
                br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanPaymentResumeResponse.DataListResponse.ColorUtils = r2
                int r1 = r1 % r0
                r2 = 0
                if (r1 == 0) goto L23
                java.lang.String r1 = r6.label
                int r1 = r1.hashCode()
                java.lang.String r3 = r6.value
                int r3 = r3.hashCode()
                java.lang.String r4 = r6.explain
                r5 = 89
                int r5 = r5 / r2
                if (r4 != 0) goto L3d
                goto L33
            L23:
                java.lang.String r1 = r6.label
                int r1 = r1.hashCode()
                java.lang.String r3 = r6.value
                int r3 = r3.hashCode()
                java.lang.String r4 = r6.explain
                if (r4 != 0) goto L3d
            L33:
                int r4 = br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanPaymentResumeResponse.DataListResponse.ColorUtils
                int r4 = r4 + 65
                int r5 = r4 % 128
                br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanPaymentResumeResponse.DataListResponse.ColorUtilsCompanion = r5
            L3b:
                int r4 = r4 % r0
                goto L4a
            L3d:
                int r2 = r4.hashCode()
                int r4 = br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanPaymentResumeResponse.DataListResponse.ColorUtilsCompanion
                int r4 = r4 + 99
                int r5 = r4 % 128
                br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanPaymentResumeResponse.DataListResponse.ColorUtils = r5
                goto L3b
            L4a:
                int r1 = r1 * 31
                int r1 = r1 + r3
                int r1 = r1 * 31
                int r1 = r1 + r2
                int r2 = br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanPaymentResumeResponse.DataListResponse.ColorUtils
                int r2 = r2 + 37
                int r3 = r2 % 128
                br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanPaymentResumeResponse.DataListResponse.ColorUtilsCompanion = r3
                int r2 = r2 % r0
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanPaymentResumeResponse.DataListResponse.hashCode():int");
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = ColorUtils + 25;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.value;
            }
            throw null;
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 59;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.label;
            int i5 = i2 + 29;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getExplain() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 85;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.explain;
            int i5 = i2 + 53;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 73;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof DataListResponse)) {
                int i5 = i2 + 117;
                ColorUtilsCompanion = i5 % 128;
                return i5 % 2 == 0;
            }
            DataListResponse dataListResponse = (DataListResponse) other;
            if (Intrinsics.areEqual(this.label, dataListResponse.label)) {
                if (Intrinsics.areEqual(this.value, dataListResponse.value)) {
                    return Intrinsics.areEqual(this.explain, dataListResponse.explain);
                }
                int i6 = ColorUtils + 17;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
            return false;
        }

        public final DataListResponse copy(@Json(name = "label") String label, @Json(name = "value") String value, @Json(name = "explain") String explain) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(label, "");
            Intrinsics.checkNotNullParameter(value, "");
            DataListResponse dataListResponse = new DataListResponse(label, value, explain);
            int i2 = ColorUtilsCompanion + 47;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return dataListResponse;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = ColorUtils + 91;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.explain;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 103;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.value;
            int i5 = i3 + 11;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 125;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.label;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ DataListResponse copy$default(DataListResponse dataListResponse, String str, String str2, String str3, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 43;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            if (i3 % 2 != 0 && (i & 1) != 0) {
                str = dataListResponse.label;
            }
            if ((i & 2) != 0) {
                str2 = dataListResponse.value;
                int i5 = i4 + 7;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
            if ((i & 4) != 0) {
                str3 = dataListResponse.explain;
            }
            return dataListResponse.copy(str, str2, str3);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.navigationTitle;
        String str2 = this.title;
        List<DetailResponse> list = this.details;
        String str3 = this.buttonTitle;
        StringBuilder sb = new StringBuilder("RotativeLoanPaymentResumeResponse(navigationTitle=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", details=");
        sb.append(list);
        sb.append(", buttonTitle=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.navigationTitle.hashCode() * 31) + this.title.hashCode()) * 31) + this.details.hashCode()) * 31) + this.buttonTitle.hashCode();
        int i4 = IsEnabledMessage + 41;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getNavigationTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.navigationTitle;
        int i5 = i2 + 63;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 41 / 0;
        }
        return str;
    }

    public final List<DetailResponse> getDetails() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 35;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<DetailResponse> list = this.details;
        int i5 = i2 + 91;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getButtonTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.buttonTitle;
        if (i3 != 0) {
            int i4 = 54 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 69;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 61;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof RotativeLoanPaymentResumeResponse)) {
            int i6 = IsEnabledMessage + 33;
            FlutterError = i6 % 128;
            return i6 % 2 != 0;
        }
        RotativeLoanPaymentResumeResponse rotativeLoanPaymentResumeResponse = (RotativeLoanPaymentResumeResponse) other;
        if ((!Intrinsics.areEqual(this.navigationTitle, rotativeLoanPaymentResumeResponse.navigationTitle)) || !Intrinsics.areEqual(this.title, rotativeLoanPaymentResumeResponse.title) || !Intrinsics.areEqual(this.details, rotativeLoanPaymentResumeResponse.details)) {
            return false;
        }
        if (Intrinsics.areEqual(this.buttonTitle, rotativeLoanPaymentResumeResponse.buttonTitle)) {
            return true;
        }
        int i7 = FlutterError + 85;
        IsEnabledMessage = i7 % 128;
        return i7 % 2 == 0;
    }

    public final RotativeLoanPaymentResumeResponse copy(@Json(name = "navigationTitle") String navigationTitle, @Json(name = "title") String title, @Json(name = ErrorBundle.DETAIL_ENTRY) List<DetailResponse> details, @Json(name = "buttonTitle") String buttonTitle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(navigationTitle, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(details, "");
        Intrinsics.checkNotNullParameter(buttonTitle, "");
        RotativeLoanPaymentResumeResponse rotativeLoanPaymentResumeResponse = new RotativeLoanPaymentResumeResponse(navigationTitle, title, details, buttonTitle);
        int i2 = FlutterError + 119;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanPaymentResumeResponse;
        }
        throw null;
    }

    public final String component4() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.buttonTitle;
            int i4 = 76 / 0;
        } else {
            str = this.buttonTitle;
        }
        int i5 = i3 + 87;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 46 / 0;
        }
        return str;
    }

    public final List<DetailResponse> component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<DetailResponse> list = this.details;
        int i5 = i3 + 71;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 65;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 88 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.navigationTitle;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RotativeLoanPaymentResumeResponse copy$default(RotativeLoanPaymentResumeResponse rotativeLoanPaymentResumeResponse, String str, String str2, List list, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 113;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            int i5 = i3 + 81;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str = rotativeLoanPaymentResumeResponse.navigationTitle;
        }
        if ((i & 2) != 0) {
            int i7 = i3 + 67;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            str2 = rotativeLoanPaymentResumeResponse.title;
        }
        if ((i & 4) != 0) {
            list = rotativeLoanPaymentResumeResponse.details;
        }
        if ((i & 8) != 0) {
            str3 = rotativeLoanPaymentResumeResponse.buttonTitle;
            int i9 = i3 + 33;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
        }
        return rotativeLoanPaymentResumeResponse.copy(str, str2, list, str3);
    }
}
