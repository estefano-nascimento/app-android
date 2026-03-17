package br.com.xpinc.credit.rotativeloan.data.response;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0080\b\u0018\u00002\u00020\u0001:\u0003\u001a\u001b\u001cB'\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0001\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ0\u0010\u000b\u001a\u00020\u00002\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0003\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse;", "", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse$ContractResponse;", "openContracts", "closedContracts", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getOpenContracts", "getClosedContracts", "ContractResponse", "ButtonResponse", "ItemResponse"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanContractsHomeResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final List<ContractResponse> closedContracts;
    private final List<ContractResponse> openContracts;

    public RotativeLoanContractsHomeResponse(@Json(name = "openContracts") List<ContractResponse> list, @Json(name = "closedContracts") List<ContractResponse> list2) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.openContracts = list;
        this.closedContracts = list2;
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014JJ\u0010\u0015\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u000e\b\u0003\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b$\u0010\u0011R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010\u0014"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse$ContractResponse;", "", "", "title", "subtitle", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse$ButtonResponse;", "primaryButton", "secondaryButton", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse$ItemResponse;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse$ButtonResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse$ButtonResponse;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse$ButtonResponse;", "component4", "component5", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse$ButtonResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse$ButtonResponse;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse$ContractResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getSubtitle", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse$ButtonResponse;", "getPrimaryButton", "getSecondaryButton", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ContractResponse {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final List<ItemResponse> items;
        private final ButtonResponse primaryButton;
        private final ButtonResponse secondaryButton;
        private final String subtitle;
        private final String title;

        public ContractResponse(@Json(name = "title") String str, @Json(name = "subtitle") String str2, @Json(name = "primaryButton") ButtonResponse buttonResponse, @Json(name = "secondaryButton") ButtonResponse buttonResponse2, @Json(name = FirebaseAnalytics.Param.ITEMS) List<ItemResponse> list) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(buttonResponse, "");
            Intrinsics.checkNotNullParameter(list, "");
            this.title = str;
            this.subtitle = str2;
            this.primaryButton = buttonResponse;
            this.secondaryButton = buttonResponse2;
            this.items = list;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            String str2 = this.subtitle;
            ButtonResponse buttonResponse = this.primaryButton;
            ButtonResponse buttonResponse2 = this.secondaryButton;
            List<ItemResponse> list = this.items;
            StringBuilder sb = new StringBuilder("ContractResponse(title=");
            sb.append(str);
            sb.append(", subtitle=");
            sb.append(str2);
            sb.append(", primaryButton=");
            sb.append(buttonResponse);
            sb.append(", secondaryButton=");
            sb.append(buttonResponse2);
            sb.append(", items=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 41;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 70 / 0;
            }
            return string;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0041 A[PHI: r1 r3 r4 r5
          0x0041: PHI (r1v16 int) = (r1v5 int), (r1v18 int) binds: [B:8:0x003d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
          0x0041: PHI (r3v9 int) = (r3v1 int), (r3v11 int) binds: [B:8:0x003d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
          0x0041: PHI (r4v5 int) = (r4v1 int), (r4v7 int) binds: [B:8:0x003d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
          0x0041: PHI (r5v3 br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanContractsHomeResponse$ButtonResponse) = 
          (r5v0 br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanContractsHomeResponse$ButtonResponse)
          (r5v5 br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanContractsHomeResponse$ButtonResponse)
         binds: [B:8:0x003d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x003f A[PHI: r1 r3 r4
          0x003f: PHI (r1v6 int) = (r1v5 int), (r1v18 int) binds: [B:8:0x003d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
          0x003f: PHI (r3v2 int) = (r3v1 int), (r3v11 int) binds: [B:8:0x003d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
          0x003f: PHI (r4v2 int) = (r4v1 int), (r4v7 int) binds: [B:8:0x003d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final int hashCode() {
            /*
                r7 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanContractsHomeResponse.ContractResponse.IsEnabledMessageCompanion
                int r1 = r1 + 63
                int r2 = r1 % 128
                br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanContractsHomeResponse.ContractResponse.IsEnabledMessage = r2
                int r1 = r1 % r0
                r2 = 0
                if (r1 == 0) goto L29
                java.lang.String r1 = r7.title
                int r1 = r1.hashCode()
                java.lang.String r3 = r7.subtitle
                int r3 = r3.hashCode()
                br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanContractsHomeResponse$ButtonResponse r4 = r7.primaryButton
                int r4 = r4.hashCode()
                br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanContractsHomeResponse$ButtonResponse r5 = r7.secondaryButton
                r6 = 89
                int r6 = r6 / r2
                if (r5 != 0) goto L41
                goto L3f
            L29:
                java.lang.String r1 = r7.title
                int r1 = r1.hashCode()
                java.lang.String r3 = r7.subtitle
                int r3 = r3.hashCode()
                br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanContractsHomeResponse$ButtonResponse r4 = r7.primaryButton
                int r4 = r4.hashCode()
                br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanContractsHomeResponse$ButtonResponse r5 = r7.secondaryButton
                if (r5 != 0) goto L41
            L3f:
                r5 = r2
                goto L45
            L41:
                int r5 = r5.hashCode()
            L45:
                int r1 = r1 * 31
                int r1 = r1 + r3
                int r1 = r1 * 31
                int r1 = r1 + r4
                int r1 = r1 * 31
                int r1 = r1 + r5
                int r1 = r1 * 31
                java.util.List<br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanContractsHomeResponse$ItemResponse> r3 = r7.items
                int r3 = r3.hashCode()
                int r1 = r1 + r3
                int r3 = br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanContractsHomeResponse.ContractResponse.IsEnabledMessage
                int r3 = r3 + 109
                int r4 = r3 % 128
                br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanContractsHomeResponse.ContractResponse.IsEnabledMessageCompanion = r4
                int r3 = r3 % r0
                if (r3 != 0) goto L65
                r0 = 53
                int r0 = r0 / r2
            L65:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanContractsHomeResponse.ContractResponse.hashCode():int");
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 93;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 19;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final String getSubtitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 103;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.subtitle;
            int i5 = i3 + 31;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final ButtonResponse getSecondaryButton() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 83;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.secondaryButton;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final ButtonResponse getPrimaryButton() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 121;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            ButtonResponse buttonResponse = this.primaryButton;
            int i5 = i2 + 75;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return buttonResponse;
            }
            throw null;
        }

        public final List<ItemResponse> getItems() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 55;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.items;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessageCompanion + 47;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    return true;
                }
                throw null;
            }
            if (!(other instanceof ContractResponse)) {
                return false;
            }
            ContractResponse contractResponse = (ContractResponse) other;
            if (!Intrinsics.areEqual(this.title, contractResponse.title) || !Intrinsics.areEqual(this.subtitle, contractResponse.subtitle)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.primaryButton, contractResponse.primaryButton)) {
                int i3 = IsEnabledMessageCompanion + 101;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.secondaryButton, contractResponse.secondaryButton)) {
                return Intrinsics.areEqual(this.items, contractResponse.items);
            }
            int i5 = IsEnabledMessageCompanion + 99;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }

        public final ContractResponse copy(@Json(name = "title") String title, @Json(name = "subtitle") String subtitle, @Json(name = "primaryButton") ButtonResponse primaryButton, @Json(name = "secondaryButton") ButtonResponse secondaryButton, @Json(name = FirebaseAnalytics.Param.ITEMS) List<ItemResponse> items) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(subtitle, "");
            Intrinsics.checkNotNullParameter(primaryButton, "");
            Intrinsics.checkNotNullParameter(items, "");
            ContractResponse contractResponse = new ContractResponse(title, subtitle, primaryButton, secondaryButton, items);
            int i2 = IsEnabledMessage + 99;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return contractResponse;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final List<ItemResponse> component5() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 111;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            List<ItemResponse> list = this.items;
            int i5 = i3 + 7;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return list;
        }

        public final ButtonResponse component4() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 27;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.secondaryButton;
            }
            throw null;
        }

        public final ButtonResponse component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 11;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            ButtonResponse buttonResponse = this.primaryButton;
            int i5 = i3 + 31;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return buttonResponse;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 43;
            IsEnabledMessageCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            String str = this.subtitle;
            int i4 = i2 + 23;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 73;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.title;
            if (i3 == 0) {
                int i4 = 51 / 0;
            }
            return str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ContractResponse copy$default(ContractResponse contractResponse, String str, String str2, ButtonResponse buttonResponse, ButtonResponse buttonResponse2, List list, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                str = contractResponse.title;
                int i3 = IsEnabledMessageCompanion + 103;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
            }
            String str3 = str;
            if ((i & 2) != 0) {
                str2 = contractResponse.subtitle;
            }
            String str4 = str2;
            if ((i & 4) != 0) {
                buttonResponse = contractResponse.primaryButton;
            }
            ButtonResponse buttonResponse3 = buttonResponse;
            if ((i & 8) != 0) {
                buttonResponse2 = contractResponse.secondaryButton;
            }
            ButtonResponse buttonResponse4 = buttonResponse2;
            if ((i & 16) != 0) {
                int i5 = IsEnabledMessageCompanion + 55;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    List<ItemResponse> list2 = contractResponse.items;
                    throw null;
                }
                list = contractResponse.items;
            }
            return contractResponse.copy(str3, str4, buttonResponse3, buttonResponse4, list);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse$ButtonResponse;", "", "", "title", "action", "analyticsItemId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse$ButtonResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getAction", "getAnalyticsItemId"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ButtonResponse {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        private final String action;
        private final String analyticsItemId;
        private final String title;

        public ButtonResponse(@Json(name = "title") String str, @Json(name = "action") String str2, @Json(name = "analyticsItemId") String str3) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            this.title = str;
            this.action = str2;
            this.analyticsItemId = str3;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            String str2 = this.action;
            String str3 = this.analyticsItemId;
            StringBuilder sb = new StringBuilder("ButtonResponse(title=");
            sb.append(str);
            sb.append(", action=");
            sb.append(str2);
            sb.append(", analyticsItemId=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 53;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 19;
            FlutterError = i2 % 128;
            int iHashCode = i2 % 2 == 0 ? (((this.title.hashCode() << 97) << this.action.hashCode()) << 87) % this.analyticsItemId.hashCode() : (((this.title.hashCode() * 31) + this.action.hashCode()) * 31) + this.analyticsItemId.hashCode();
            int i3 = ColorUtils + 65;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = ColorUtils + 119;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.title;
            int i4 = i3 + 89;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 68 / 0;
            }
            return str;
        }

        public final String getAnalyticsItemId() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 37;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.analyticsItemId;
            int i4 = i2 + 33;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String getAction() {
            int i = 2 % 2;
            int i2 = ColorUtils + 23;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return this.action;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = FlutterError + 89;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof ButtonResponse)) {
                int i4 = FlutterError + 85;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return false;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            ButtonResponse buttonResponse = (ButtonResponse) other;
            if (!Intrinsics.areEqual(this.title, buttonResponse.title)) {
                return false;
            }
            if (Intrinsics.areEqual(this.action, buttonResponse.action)) {
                return Intrinsics.areEqual(this.analyticsItemId, buttonResponse.analyticsItemId);
            }
            int i5 = ColorUtils + 43;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }

        public final ButtonResponse copy(@Json(name = "title") String title, @Json(name = "action") String action, @Json(name = "analyticsItemId") String analyticsItemId) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(action, "");
            Intrinsics.checkNotNullParameter(analyticsItemId, "");
            ButtonResponse buttonResponse = new ButtonResponse(title, action, analyticsItemId);
            int i2 = FlutterError + 69;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return buttonResponse;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = FlutterError + 1;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return this.analyticsItemId;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtils + 125;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return this.action;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 13;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            String str = this.title;
            int i5 = i2 + 87;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ ButtonResponse copy$default(ButtonResponse buttonResponse, String str, String str2, String str3, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 81;
            int i4 = i3 % 128;
            FlutterError = i4;
            if (i3 % 2 != 0 && (i & 1) != 0) {
                int i5 = i4 + 115;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                str = buttonResponse.title;
            }
            if ((i & 2) != 0) {
                str2 = buttonResponse.action;
            }
            if ((i & 4) != 0) {
                str3 = buttonResponse.analyticsItemId;
            }
            return buttonResponse.copy(str, str2, str3);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse$ItemResponse;", "", "", "label", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse$ItemResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ItemResponse {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        private final String label;
        private final String value;

        public ItemResponse(@Json(name = "label") String str, @Json(name = "value") String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.label = str;
            this.value = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.label;
            String str2 = this.value;
            StringBuilder sb = new StringBuilder("ItemResponse(label=");
            sb.append(str);
            sb.append(", value=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 9;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 5;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.label.hashCode() * 31) + this.value.hashCode();
            int i4 = FlutterError + 81;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            throw null;
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 47;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            String str = this.value;
            int i5 = i2 + 51;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = FlutterError + 33;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.label;
            int i5 = i3 + 125;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = FlutterError + 85;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItemResponse)) {
                return false;
            }
            ItemResponse itemResponse = (ItemResponse) other;
            if (!Intrinsics.areEqual(this.label, itemResponse.label)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.value, itemResponse.value)) {
                int i4 = ColorUtils + 121;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            int i6 = FlutterError + 121;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 10 / 0;
            }
            return true;
        }

        public final ItemResponse copy(@Json(name = "label") String label, @Json(name = "value") String value) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(label, "");
            Intrinsics.checkNotNullParameter(value, "");
            ItemResponse itemResponse = new ItemResponse(label, value);
            int i2 = FlutterError + 45;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return itemResponse;
        }

        public final String component2() {
            String str;
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 43;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                str = this.value;
                int i4 = 15 / 0;
            } else {
                str = this.value;
            }
            int i5 = i2 + 33;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 91;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.label;
            int i5 = i3 + 117;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ ItemResponse copy$default(ItemResponse itemResponse, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = FlutterError + 97;
                int i4 = i3 % 128;
                ColorUtils = i4;
                int i5 = i3 % 2;
                str = itemResponse.label;
                int i6 = i4 + 33;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
            }
            if ((i & 2) != 0) {
                str2 = itemResponse.value;
            }
            return itemResponse.copy(str, str2);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        List<ContractResponse> list = this.openContracts;
        List<ContractResponse> list2 = this.closedContracts;
        StringBuilder sb = new StringBuilder("RotativeLoanContractsHomeResponse(openContracts=");
        sb.append(list);
        sb.append(", closedContracts=");
        sb.append(list2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.openContracts.hashCode() * 31) + this.closedContracts.hashCode();
        int i4 = FlutterError + 85;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<ContractResponse> getOpenContracts() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        List<ContractResponse> list = this.openContracts;
        if (i3 == 0) {
            int i4 = 91 / 0;
        }
        return list;
    }

    public final List<ContractResponse> getClosedContracts() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 21;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<ContractResponse> list = this.closedContracts;
        int i4 = i2 + 11;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof RotativeLoanContractsHomeResponse)) {
            int i2 = ColorUtils + 47;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        RotativeLoanContractsHomeResponse rotativeLoanContractsHomeResponse = (RotativeLoanContractsHomeResponse) other;
        if (!Intrinsics.areEqual(this.openContracts, rotativeLoanContractsHomeResponse.openContracts)) {
            return false;
        }
        if (Intrinsics.areEqual(this.closedContracts, rotativeLoanContractsHomeResponse.closedContracts)) {
            return true;
        }
        int i4 = FlutterError + 63;
        ColorUtils = i4 % 128;
        return i4 % 2 != 0;
    }

    public final RotativeLoanContractsHomeResponse copy(@Json(name = "openContracts") List<ContractResponse> openContracts, @Json(name = "closedContracts") List<ContractResponse> closedContracts) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(openContracts, "");
        Intrinsics.checkNotNullParameter(closedContracts, "");
        RotativeLoanContractsHomeResponse rotativeLoanContractsHomeResponse = new RotativeLoanContractsHomeResponse(openContracts, closedContracts);
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanContractsHomeResponse;
        }
        throw null;
    }

    public final List<ContractResponse> component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        List<ContractResponse> list = this.closedContracts;
        if (i3 == 0) {
            int i4 = 74 / 0;
        }
        return list;
    }

    public final List<ContractResponse> component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<ContractResponse> list = this.openContracts;
        int i4 = i3 + 3;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RotativeLoanContractsHomeResponse copy$default(RotativeLoanContractsHomeResponse rotativeLoanContractsHomeResponse, List list, List list2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 73;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 111;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                List<ContractResponse> list3 = rotativeLoanContractsHomeResponse.openContracts;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            list = rotativeLoanContractsHomeResponse.openContracts;
        }
        if ((i & 2) != 0) {
            list2 = rotativeLoanContractsHomeResponse.closedContracts;
        }
        return rotativeLoanContractsHomeResponse.copy(list, list2);
    }
}
