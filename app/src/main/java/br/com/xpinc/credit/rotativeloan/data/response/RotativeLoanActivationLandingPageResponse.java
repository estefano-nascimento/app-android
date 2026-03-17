package br.com.xpinc.credit.rotativeloan.data.response;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001:\u0006345678Ba\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\u0010\b\u0001\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0010\u0010\u0016\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0012Jj\u0010\u001d\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\n\u001a\u00020\t2\u0010\b\u0003\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b*\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b+\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010\u0017R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b/\u0010\u0019R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00100\u001a\u0004\b1\u0010\u001bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010'\u001a\u0004\b2\u0010\u0012"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse;", "", "", "title", "helpCenter", "subtitle", "description", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$BenefitsResponse;", "benefits", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$FeeSavingResponse;", "feeSaving", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$MenuResponse;", "menu", "buttonTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$BenefitsResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$FeeSavingResponse;Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$BenefitsResponse;", "component6", "()Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$FeeSavingResponse;", "component7", "()Ljava/util/List;", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$BenefitsResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$FeeSavingResponse;Ljava/util/List;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getHelpCenter", "getSubtitle", "getDescription", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$BenefitsResponse;", "getBenefits", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$FeeSavingResponse;", "getFeeSaving", "Ljava/util/List;", "getMenu", "getButtonTitle", "BenefitsResponse", "ItemResponse", "FeeSavingResponse", "ProductResponse", "MenuResponse", "ActionResponse"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanActivationLandingPageResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final BenefitsResponse benefits;
    private final String buttonTitle;
    private final String description;
    private final FeeSavingResponse feeSaving;
    private final String helpCenter;
    private final List<MenuResponse> menu;
    private final String subtitle;
    private final String title;

    public RotativeLoanActivationLandingPageResponse(@Json(name = "title") String str, @Json(name = "helpCenter") String str2, @Json(name = "subtitle") String str3, @Json(name = "description") String str4, @Json(name = "benefits") BenefitsResponse benefitsResponse, @Json(name = "feeSaving") FeeSavingResponse feeSavingResponse, @Json(name = "menu") List<MenuResponse> list, @Json(name = "buttonTitle") String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(benefitsResponse, "");
        Intrinsics.checkNotNullParameter(feeSavingResponse, "");
        this.title = str;
        this.helpCenter = str2;
        this.subtitle = str3;
        this.description = str4;
        this.benefits = benefitsResponse;
        this.feeSaving = feeSavingResponse;
        this.menu = list;
        this.buttonTitle = str5;
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$BenefitsResponse;", "", "", "title", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$ItemResponse;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$BenefitsResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class BenefitsResponse {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        private final List<ItemResponse> items;
        private final String title;

        public BenefitsResponse(@Json(name = "title") String str, @Json(name = FirebaseAnalytics.Param.ITEMS) List<ItemResponse> list) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(list, "");
            this.title = str;
            this.items = list;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            List<ItemResponse> list = this.items;
            StringBuilder sb = new StringBuilder("BenefitsResponse(title=");
            sb.append(str);
            sb.append(", items=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 111;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 77;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.title.hashCode() * 31) + this.items.hashCode();
            int i4 = IsEnabledMessageCompanion + 105;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 103;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.title;
            int i4 = i3 + 11;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 24 / 0;
            }
            return str;
        }

        public final List<ItemResponse> getItems() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 51;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            List<ItemResponse> list = this.items;
            int i4 = i2 + 75;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return list;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessageCompanion + 9;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof BenefitsResponse)) {
                int i4 = IsEnabledMessage + 41;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            BenefitsResponse benefitsResponse = (BenefitsResponse) other;
            if (!Intrinsics.areEqual(this.title, benefitsResponse.title)) {
                int i6 = IsEnabledMessage + 67;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.items, benefitsResponse.items)) {
                return false;
            }
            int i8 = IsEnabledMessageCompanion + 49;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            return true;
        }

        public final BenefitsResponse copy(@Json(name = "title") String title, @Json(name = FirebaseAnalytics.Param.ITEMS) List<ItemResponse> items) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(items, "");
            BenefitsResponse benefitsResponse = new BenefitsResponse(title, items);
            int i2 = IsEnabledMessage + 91;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return benefitsResponse;
        }

        public final List<ItemResponse> component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 67;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            List<ItemResponse> list = this.items;
            int i5 = i2 + 1;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return list;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 81;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 97;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BenefitsResponse copy$default(BenefitsResponse benefitsResponse, String str, List list, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                str = benefitsResponse.title;
            }
            if ((i & 2) != 0) {
                int i3 = IsEnabledMessageCompanion + 37;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                list = benefitsResponse.items;
            }
            BenefitsResponse benefitsResponseCopy = benefitsResponse.copy(str, list);
            int i5 = IsEnabledMessageCompanion + 89;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 95 / 0;
            }
            return benefitsResponseCopy;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$ItemResponse;", "", "", "icon", "title", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$ItemResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIcon", "getTitle", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ItemResponse {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        private final String description;
        private final String icon;
        private final String title;

        public ItemResponse(@Json(name = "icon") String str, @Json(name = "title") String str2, @Json(name = "description") String str3) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            this.icon = str;
            this.title = str2;
            this.description = str3;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.icon;
            String str2 = this.title;
            String str3 = this.description;
            StringBuilder sb = new StringBuilder("ItemResponse(icon=");
            sb.append(str);
            sb.append(", title=");
            sb.append(str2);
            sb.append(", description=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 23;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 43;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode();
            int i4 = IsEnabledMessage + 125;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 55;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 73;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getIcon() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 69;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return this.icon;
            }
            throw null;
        }

        public final String getDescription() {
            int i = 2 % 2;
            int i2 = FlutterError + 43;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            String str = this.description;
            if (i3 != 0) {
                int i4 = 43 / 0;
            }
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = FlutterError + 111;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            if (this == other) {
                int i5 = i3 + 93;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (!(other instanceof ItemResponse)) {
                return false;
            }
            ItemResponse itemResponse = (ItemResponse) other;
            if (!Intrinsics.areEqual(this.icon, itemResponse.icon) || !Intrinsics.areEqual(this.title, itemResponse.title)) {
                return false;
            }
            if (Intrinsics.areEqual(this.description, itemResponse.description)) {
                return true;
            }
            int i7 = FlutterError + 49;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }

        public final ItemResponse copy(@Json(name = "icon") String icon, @Json(name = "title") String title, @Json(name = "description") String description) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(icon, "");
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(description, "");
            ItemResponse itemResponse = new ItemResponse(icon, title, description);
            int i2 = FlutterError + 7;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return itemResponse;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 17;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.description;
            int i5 = i2 + 117;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = FlutterError + 19;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.title;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 11;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.icon;
            int i5 = i2 + 35;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 91 / 0;
            }
            return str;
        }

        public static /* synthetic */ ItemResponse copy$default(ItemResponse itemResponse, String str, String str2, String str3, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                str = itemResponse.icon;
            }
            if ((i & 2) != 0) {
                int i3 = IsEnabledMessage + 81;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                str2 = itemResponse.title;
            }
            if ((i & 4) != 0) {
                int i5 = IsEnabledMessage + 33;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    String str4 = itemResponse.description;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                str3 = itemResponse.description;
            }
            return itemResponse.copy(str, str2, str3);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001f\u0010\u000e"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$FeeSavingResponse;", "", "", "title", "subtitle", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$ProductResponse;", "withProduct", "withoutProduct", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$ProductResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$ProductResponse;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$ProductResponse;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$ProductResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$ProductResponse;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$FeeSavingResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getSubtitle", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$ProductResponse;", "getWithProduct", "getWithoutProduct"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FeeSavingResponse {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final String subtitle;
        private final String title;
        private final ProductResponse withProduct;
        private final ProductResponse withoutProduct;

        public FeeSavingResponse(@Json(name = "title") String str, @Json(name = "subtitle") String str2, @Json(name = "withProduct") ProductResponse productResponse, @Json(name = "withoutProduct") ProductResponse productResponse2) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(productResponse, "");
            Intrinsics.checkNotNullParameter(productResponse2, "");
            this.title = str;
            this.subtitle = str2;
            this.withProduct = productResponse;
            this.withoutProduct = productResponse2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            String str2 = this.subtitle;
            ProductResponse productResponse = this.withProduct;
            ProductResponse productResponse2 = this.withoutProduct;
            StringBuilder sb = new StringBuilder("FeeSavingResponse(title=");
            sb.append(str);
            sb.append(", subtitle=");
            sb.append(str2);
            sb.append(", withProduct=");
            sb.append(productResponse);
            sb.append(", withoutProduct=");
            sb.append(productResponse2);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 117;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 101;
            FlutterError = i2 % 128;
            int iHashCode = i2 % 2 != 0 ? (((((this.title.hashCode() - 82) * this.subtitle.hashCode()) % 125) * this.withProduct.hashCode()) + 20) % this.withoutProduct.hashCode() : (((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.withProduct.hashCode()) * 31) + this.withoutProduct.hashCode();
            int i3 = FlutterError + 49;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final ProductResponse getWithoutProduct() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 81;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            ProductResponse productResponse = this.withoutProduct;
            int i5 = i3 + 21;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return productResponse;
        }

        public final ProductResponse getWithProduct() {
            int i = 2 % 2;
            int i2 = FlutterError + 91;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            ProductResponse productResponse = this.withProduct;
            int i5 = i3 + 65;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return productResponse;
            }
            throw null;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = FlutterError + 63;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 105;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getSubtitle() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 99;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.subtitle;
            int i5 = i2 + 79;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 23 / 0;
            }
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = FlutterError;
                int i3 = i2 + 111;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                int i5 = i2 + 13;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 64 / 0;
                }
                return true;
            }
            if (!(other instanceof FeeSavingResponse)) {
                int i7 = FlutterError;
                int i8 = i7 + 63;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                int i10 = i7 + 39;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
                return false;
            }
            FeeSavingResponse feeSavingResponse = (FeeSavingResponse) other;
            if (!Intrinsics.areEqual(this.title, feeSavingResponse.title)) {
                return false;
            }
            if (Intrinsics.areEqual(this.subtitle, feeSavingResponse.subtitle)) {
                return Intrinsics.areEqual(this.withProduct, feeSavingResponse.withProduct) && Intrinsics.areEqual(this.withoutProduct, feeSavingResponse.withoutProduct);
            }
            int i12 = IsEnabledMessageCompanion + 121;
            FlutterError = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }

        public final FeeSavingResponse copy(@Json(name = "title") String title, @Json(name = "subtitle") String subtitle, @Json(name = "withProduct") ProductResponse withProduct, @Json(name = "withoutProduct") ProductResponse withoutProduct) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(subtitle, "");
            Intrinsics.checkNotNullParameter(withProduct, "");
            Intrinsics.checkNotNullParameter(withoutProduct, "");
            FeeSavingResponse feeSavingResponse = new FeeSavingResponse(title, subtitle, withProduct, withoutProduct);
            int i2 = IsEnabledMessageCompanion + 61;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return feeSavingResponse;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final ProductResponse component4() {
            int i = 2 % 2;
            int i2 = FlutterError + 47;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            ProductResponse productResponse = this.withoutProduct;
            int i5 = i3 + 43;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return productResponse;
        }

        public final ProductResponse component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 27;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            ProductResponse productResponse = this.withProduct;
            int i5 = i2 + 69;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return productResponse;
            }
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = FlutterError + 63;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.subtitle;
            int i5 = i3 + 11;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 30 / 0;
            }
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 99;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.title;
            int i5 = i2 + 63;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ FeeSavingResponse copy$default(FeeSavingResponse feeSavingResponse, String str, String str2, ProductResponse productResponse, ProductResponse productResponse2, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 79;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
                str = feeSavingResponse.title;
            }
            if ((i & 2) != 0) {
                int i5 = i3 + 5;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                str2 = feeSavingResponse.subtitle;
            }
            if ((i & 4) != 0) {
                productResponse = feeSavingResponse.withProduct;
                int i7 = i3 + 61;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
            }
            if ((i & 8) != 0) {
                productResponse2 = feeSavingResponse.withoutProduct;
            }
            FeeSavingResponse feeSavingResponseCopy = feeSavingResponse.copy(str, str2, productResponse, productResponse2);
            int i9 = IsEnabledMessageCompanion + 85;
            FlutterError = i9 % 128;
            if (i9 % 2 == 0) {
                return feeSavingResponseCopy;
            }
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$ProductResponse;", "", "", "title", "subtitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$ProductResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getSubtitle"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ProductResponse {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private final String subtitle;
        private final String title;

        public ProductResponse(@Json(name = "title") String str, @Json(name = "subtitle") String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.title = str;
            this.subtitle = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            String str2 = this.subtitle;
            StringBuilder sb = new StringBuilder("ProductResponse(title=");
            sb.append(str);
            sb.append(", subtitle=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 5;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 25;
            ColorUtilsCompanion = i2 % 128;
            int iHashCode = i2 % 2 == 0 ? (this.title.hashCode() - 77) / this.subtitle.hashCode() : (this.title.hashCode() * 31) + this.subtitle.hashCode();
            int i3 = IsEnabledMessage + 57;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 29;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.title;
            int i5 = i2 + 3;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getSubtitle() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 83;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.subtitle;
            int i5 = i2 + 99;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 72 / 0;
            }
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 55;
            ColorUtilsCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                throw null;
            }
            if (this == other) {
                int i4 = i2 + 15;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return true;
            }
            if (!(other instanceof ProductResponse)) {
                int i6 = i2 + 9;
                ColorUtilsCompanion = i6 % 128;
                return i6 % 2 == 0;
            }
            ProductResponse productResponse = (ProductResponse) other;
            if (Intrinsics.areEqual(this.title, productResponse.title)) {
                return Intrinsics.areEqual(this.subtitle, productResponse.subtitle);
            }
            int i7 = IsEnabledMessage + 39;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }

        public final ProductResponse copy(@Json(name = "title") String title, @Json(name = "subtitle") String subtitle) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(subtitle, "");
            ProductResponse productResponse = new ProductResponse(title, subtitle);
            int i2 = ColorUtilsCompanion + 61;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return productResponse;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 83;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.subtitle;
            int i5 = i2 + 71;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 121;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            String str = this.title;
            if (i3 != 0) {
                int i4 = 95 / 0;
            }
            return str;
        }

        public static /* synthetic */ ProductResponse copy$default(ProductResponse productResponse, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            Object obj2 = null;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessage + 53;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    String str3 = productResponse.title;
                    throw null;
                }
                str = productResponse.title;
            }
            if ((i & 2) != 0) {
                int i4 = IsEnabledMessage + 15;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                str2 = productResponse.subtitle;
            }
            ProductResponse productResponseCopy = productResponse.copy(str, str2);
            int i6 = IsEnabledMessage + 123;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return productResponseCopy;
            }
            obj2.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001f\u0010\r"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$MenuResponse;", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$ActionResponse;", "action", "", "icon", "description", "analyticsItemId", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$ActionResponse;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$ActionResponse;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$ActionResponse;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$MenuResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$ActionResponse;", "getAction", "Ljava/lang/String;", "getIcon", "getDescription", "getAnalyticsItemId"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class MenuResponse {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        private final ActionResponse action;
        private final String analyticsItemId;
        private final String description;
        private final String icon;

        public MenuResponse(@Json(name = "action") ActionResponse actionResponse, @Json(name = "icon") String str, @Json(name = "description") String str2, @Json(name = "analyticsItemId") String str3) {
            Intrinsics.checkNotNullParameter(actionResponse, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            this.action = actionResponse;
            this.icon = str;
            this.description = str2;
            this.analyticsItemId = str3;
        }

        public final String toString() {
            int i = 2 % 2;
            ActionResponse actionResponse = this.action;
            String str = this.icon;
            String str2 = this.description;
            String str3 = this.analyticsItemId;
            StringBuilder sb = new StringBuilder("MenuResponse(action=");
            sb.append(actionResponse);
            sb.append(", icon=");
            sb.append(str);
            sb.append(", description=");
            sb.append(str2);
            sb.append(", analyticsItemId=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 57;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 99;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((((this.action.hashCode() * 31) + this.icon.hashCode()) * 31) + this.description.hashCode()) * 31) + this.analyticsItemId.hashCode();
            int i4 = IsEnabledMessageCompanion + 15;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 16 / 0;
            }
            return iHashCode;
        }

        public final String getIcon() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 67;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.icon;
            int i5 = i3 + 53;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getDescription() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 29;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.description;
            int i5 = i3 + 93;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getAnalyticsItemId() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 33;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.analyticsItemId;
            int i5 = i2 + 5;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final ActionResponse getAction() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 5;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            ActionResponse actionResponse = this.action;
            int i4 = i3 + 45;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return actionResponse;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessageCompanion + 9;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof MenuResponse)) {
                return false;
            }
            MenuResponse menuResponse = (MenuResponse) other;
            if (!Intrinsics.areEqual(this.action, menuResponse.action)) {
                int i4 = IsEnabledMessage + 37;
                IsEnabledMessageCompanion = i4 % 128;
                return i4 % 2 != 0;
            }
            if (Intrinsics.areEqual(this.icon, menuResponse.icon)) {
                return Intrinsics.areEqual(this.description, menuResponse.description) && Intrinsics.areEqual(this.analyticsItemId, menuResponse.analyticsItemId);
            }
            int i5 = IsEnabledMessage + 87;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 93 / 0;
            }
            return false;
        }

        public final MenuResponse copy(@Json(name = "action") ActionResponse action, @Json(name = "icon") String icon, @Json(name = "description") String description, @Json(name = "analyticsItemId") String analyticsItemId) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(action, "");
            Intrinsics.checkNotNullParameter(icon, "");
            Intrinsics.checkNotNullParameter(description, "");
            Intrinsics.checkNotNullParameter(analyticsItemId, "");
            MenuResponse menuResponse = new MenuResponse(action, icon, description, analyticsItemId);
            int i2 = IsEnabledMessage + 47;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return menuResponse;
        }

        public final String component4() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 43;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.analyticsItemId;
            if (i3 != 0) {
                int i4 = 84 / 0;
            }
            return str;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 17;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.description;
            int i5 = i3 + 93;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 63;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.icon;
            int i5 = i2 + 105;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final ActionResponse component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 95;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            ActionResponse actionResponse = this.action;
            int i5 = i2 + 7;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return actionResponse;
        }

        public static /* synthetic */ MenuResponse copy$default(MenuResponse menuResponse, ActionResponse actionResponse, String str, String str2, String str3, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                actionResponse = menuResponse.action;
            }
            if ((i & 2) != 0) {
                int i3 = IsEnabledMessageCompanion + 75;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    str = menuResponse.icon;
                    int i4 = 86 / 0;
                } else {
                    str = menuResponse.icon;
                }
            }
            if ((i & 4) != 0) {
                str2 = menuResponse.description;
                int i5 = IsEnabledMessage + 93;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
            if ((i & 8) != 0) {
                str3 = menuResponse.analyticsItemId;
            }
            MenuResponse menuResponseCopy = menuResponse.copy(actionResponse, str, str2, str3);
            int i7 = IsEnabledMessage + 95;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                return menuResponseCopy;
            }
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$ActionResponse;", "", "", "type", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse$ActionResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getType", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ActionResponse {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final String type;
        private final String value;

        public ActionResponse(@Json(name = "type") String str, @Json(name = "value") String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.type = str;
            this.value = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.type;
            String str2 = this.value;
            StringBuilder sb = new StringBuilder("ActionResponse(type=");
            sb.append(str);
            sb.append(", value=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 101;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i;
            String str;
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 81;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int iHashCode = this.type.hashCode();
            if (i4 != 0) {
                i = iHashCode + 30;
                str = this.value;
            } else {
                i = iHashCode * 31;
                str = this.value;
            }
            return i + str.hashCode();
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 107;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.value;
            int i5 = i2 + 113;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getType() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 81;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.type;
            int i5 = i2 + 3;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionResponse)) {
                int i2 = IsEnabledMessageCompanion + 123;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            ActionResponse actionResponse = (ActionResponse) other;
            if (!Intrinsics.areEqual(this.type, actionResponse.type)) {
                int i4 = IsEnabledMessageCompanion + 9;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.value, actionResponse.value)) {
                return true;
            }
            int i6 = IsEnabledMessageCompanion + 43;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        public final ActionResponse copy(@Json(name = "type") String type, @Json(name = "value") String value) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(type, "");
            Intrinsics.checkNotNullParameter(value, "");
            ActionResponse actionResponse = new ActionResponse(type, value);
            int i2 = IsEnabledMessageCompanion + 89;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return actionResponse;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 29;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.value;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            String str;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 125;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 != 0) {
                str = this.type;
                int i4 = 25 / 0;
            } else {
                str = this.type;
            }
            int i5 = i3 + 119;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ ActionResponse copy$default(ActionResponse actionResponse, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 13;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                str = actionResponse.type;
            }
            if ((i & 2) != 0) {
                int i6 = i3 + 49;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                str2 = actionResponse.value;
                int i8 = i3 + 13;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
            }
            return actionResponse.copy(str, str2);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.helpCenter;
        String str3 = this.subtitle;
        String str4 = this.description;
        BenefitsResponse benefitsResponse = this.benefits;
        FeeSavingResponse feeSavingResponse = this.feeSaving;
        List<MenuResponse> list = this.menu;
        String str5 = this.buttonTitle;
        StringBuilder sb = new StringBuilder("RotativeLoanActivationLandingPageResponse(title=");
        sb.append(str);
        sb.append(", helpCenter=");
        sb.append(str2);
        sb.append(", subtitle=");
        sb.append(str3);
        sb.append(", description=");
        sb.append(str4);
        sb.append(", benefits=");
        sb.append(benefitsResponse);
        sb.append(", feeSaving=");
        sb.append(feeSavingResponse);
        sb.append(", menu=");
        sb.append(list);
        sb.append(", buttonTitle=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 90 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.title.hashCode();
        int iHashCode2 = this.helpCenter.hashCode();
        int iHashCode3 = this.subtitle.hashCode();
        int iHashCode4 = this.description.hashCode();
        int iHashCode5 = this.benefits.hashCode();
        int iHashCode6 = this.feeSaving.hashCode();
        List<MenuResponse> list = this.menu;
        int iHashCode7 = 0;
        int iHashCode8 = list == null ? 0 : list.hashCode();
        String str = this.buttonTitle;
        if (str != null) {
            iHashCode7 = str.hashCode();
            int i4 = IsEnabledMessageCompanion + 117;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = (((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode8) * 31) + iHashCode7;
        int i7 = FlutterError + 19;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return i6;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 31;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.subtitle;
        int i5 = i2 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<MenuResponse> getMenu() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 19;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<MenuResponse> list = this.menu;
        int i5 = i2 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getHelpCenter() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.helpCenter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final FeeSavingResponse getFeeSaving() {
        FeeSavingResponse feeSavingResponse;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 67;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            feeSavingResponse = this.feeSaving;
            int i4 = 18 / 0;
        } else {
            feeSavingResponse = this.feeSaving;
        }
        int i5 = i2 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return feeSavingResponse;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.description;
        int i4 = i3 + 45;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getButtonTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.buttonTitle;
        int i5 = i3 + 37;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final BenefitsResponse getBenefits() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BenefitsResponse benefitsResponse = this.benefits;
        if (i3 == 0) {
            int i4 = 13 / 0;
        }
        return benefitsResponse;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 27;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(!(other instanceof RotativeLoanActivationLandingPageResponse))) {
            RotativeLoanActivationLandingPageResponse rotativeLoanActivationLandingPageResponse = (RotativeLoanActivationLandingPageResponse) other;
            return Intrinsics.areEqual(this.title, rotativeLoanActivationLandingPageResponse.title) && Intrinsics.areEqual(this.helpCenter, rotativeLoanActivationLandingPageResponse.helpCenter) && !(Intrinsics.areEqual(this.subtitle, rotativeLoanActivationLandingPageResponse.subtitle) ^ true) && Intrinsics.areEqual(this.description, rotativeLoanActivationLandingPageResponse.description) && Intrinsics.areEqual(this.benefits, rotativeLoanActivationLandingPageResponse.benefits) && Intrinsics.areEqual(this.feeSaving, rotativeLoanActivationLandingPageResponse.feeSaving) && Intrinsics.areEqual(this.menu, rotativeLoanActivationLandingPageResponse.menu) && Intrinsics.areEqual(this.buttonTitle, rotativeLoanActivationLandingPageResponse.buttonTitle);
        }
        int i4 = i2 + 75;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final RotativeLoanActivationLandingPageResponse copy(@Json(name = "title") String title, @Json(name = "helpCenter") String helpCenter, @Json(name = "subtitle") String subtitle, @Json(name = "description") String description, @Json(name = "benefits") BenefitsResponse benefits, @Json(name = "feeSaving") FeeSavingResponse feeSaving, @Json(name = "menu") List<MenuResponse> menu, @Json(name = "buttonTitle") String buttonTitle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(helpCenter, "");
        Intrinsics.checkNotNullParameter(subtitle, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(benefits, "");
        Intrinsics.checkNotNullParameter(feeSaving, "");
        RotativeLoanActivationLandingPageResponse rotativeLoanActivationLandingPageResponse = new RotativeLoanActivationLandingPageResponse(title, helpCenter, subtitle, description, benefits, feeSaving, menu, buttonTitle);
        int i2 = IsEnabledMessageCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanActivationLandingPageResponse;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.buttonTitle;
        int i5 = i3 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 66 / 0;
        }
        return str;
    }

    public final List<MenuResponse> component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.menu;
        }
        throw null;
    }

    public final FeeSavingResponse component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        FeeSavingResponse feeSavingResponse = this.feeSaving;
        int i4 = i2 + 125;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 40 / 0;
        }
        return feeSavingResponse;
    }

    public final BenefitsResponse component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        BenefitsResponse benefitsResponse = this.benefits;
        int i5 = i3 + 55;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return benefitsResponse;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 1;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.subtitle;
        if (i3 != 0) {
            int i4 = 81 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 125;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.helpCenter;
        int i4 = i2 + 63;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RotativeLoanActivationLandingPageResponse copy$default(RotativeLoanActivationLandingPageResponse rotativeLoanActivationLandingPageResponse, String str, String str2, String str3, String str4, BenefitsResponse benefitsResponse, FeeSavingResponse feeSavingResponse, List list, String str5, int i, Object obj) {
        String str6;
        String str7;
        FeeSavingResponse feeSavingResponse2;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 45;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                String str8 = rotativeLoanActivationLandingPageResponse.title;
                throw null;
            }
            str6 = rotativeLoanActivationLandingPageResponse.title;
        } else {
            str6 = str;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 17;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            str7 = rotativeLoanActivationLandingPageResponse.helpCenter;
        } else {
            str7 = str2;
        }
        String str9 = (i & 4) != 0 ? rotativeLoanActivationLandingPageResponse.subtitle : str3;
        String str10 = (i & 8) != 0 ? rotativeLoanActivationLandingPageResponse.description : str4;
        BenefitsResponse benefitsResponse2 = (i & 16) != 0 ? rotativeLoanActivationLandingPageResponse.benefits : benefitsResponse;
        if ((i & 32) != 0) {
            int i6 = FlutterError + 99;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            feeSavingResponse2 = rotativeLoanActivationLandingPageResponse.feeSaving;
            if (i7 == 0) {
                int i8 = 36 / 0;
            }
        } else {
            feeSavingResponse2 = feeSavingResponse;
        }
        return rotativeLoanActivationLandingPageResponse.copy(str6, str7, str9, str10, benefitsResponse2, feeSavingResponse2, (i & 64) != 0 ? rotativeLoanActivationLandingPageResponse.menu : list, (i & 128) != 0 ? rotativeLoanActivationLandingPageResponse.buttonTitle : str5);
    }
}
