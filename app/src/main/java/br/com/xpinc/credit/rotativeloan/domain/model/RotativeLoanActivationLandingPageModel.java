package br.com.xpinc.credit.rotativeloan.domain.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001:\u0006345678BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0010\u0010\u0016\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0012Jj\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b*\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b+\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010\u0017R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b/\u0010\u0019R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00100\u001a\u0004\b1\u0010\u001bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010'\u001a\u0004\b2\u0010\u0012"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel;", "", "", "title", "helpCenter", "subtitle", "description", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Benefits;", "benefits", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$FeeSaving;", "feeSaving", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Menu;", "menu", "buttonTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Benefits;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$FeeSaving;Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Benefits;", "component6", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$FeeSaving;", "component7", "()Ljava/util/List;", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Benefits;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$FeeSaving;Ljava/util/List;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getHelpCenter", "getSubtitle", "getDescription", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Benefits;", "getBenefits", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$FeeSaving;", "getFeeSaving", "Ljava/util/List;", "getMenu", "getButtonTitle", "Benefits", "Item", "FeeSaving", "Product", "Menu", "Action"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanActivationLandingPageModel {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Benefits benefits;
    private final String buttonTitle;
    private final String description;
    private final FeeSaving feeSaving;
    private final String helpCenter;
    private final List<Menu> menu;
    private final String subtitle;
    private final String title;

    public RotativeLoanActivationLandingPageModel(String str, String str2, String str3, String str4, Benefits benefits, FeeSaving feeSaving, List<Menu> list, String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(benefits, "");
        Intrinsics.checkNotNullParameter(feeSaving, "");
        this.title = str;
        this.helpCenter = str2;
        this.subtitle = str3;
        this.description = str4;
        this.benefits = benefits;
        this.feeSaving = feeSaving;
        this.menu = list;
        this.buttonTitle = str5;
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Benefits;", "", "", "title", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Item;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Benefits;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Benefits {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private final List<Item> items;
        private final String title;

        public Benefits(String str, List<Item> list) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(list, "");
            this.title = str;
            this.items = list;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            List<Item> list = this.items;
            StringBuilder sb = new StringBuilder("Benefits(title=");
            sb.append(str);
            sb.append(", items=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 101;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 125;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.title.hashCode() * 31) + this.items.hashCode();
            int i4 = IsEnabledMessage + 121;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 79;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.title;
            int i5 = i2 + 81;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final List<Item> getItems() {
            int i = 2 % 2;
            int i2 = FlutterError + 67;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            List<Item> list = this.items;
            int i4 = i3 + 17;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 50 / 0;
            }
            return list;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 47;
            int i3 = i2 % 128;
            FlutterError = i3;
            Object obj = null;
            if (i2 % 2 != 0) {
                throw null;
            }
            if (this == other) {
                int i4 = i3 + 59;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return true;
            }
            if (!(other instanceof Benefits)) {
                int i6 = i3 + 59;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            Benefits benefits = (Benefits) other;
            if (!Intrinsics.areEqual(this.title, benefits.title) || !Intrinsics.areEqual(this.items, benefits.items)) {
                return false;
            }
            int i8 = FlutterError + 9;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 != 0) {
                return true;
            }
            obj.hashCode();
            throw null;
        }

        public final Benefits copy(String title, List<Item> items) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(items, "");
            Benefits benefits = new Benefits(title, items);
            int i2 = IsEnabledMessage + 31;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return benefits;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final List<Item> component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 79;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            List<Item> list = this.items;
            int i5 = i3 + 87;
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
            int i2 = FlutterError;
            int i3 = i2 + 69;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.title;
            int i5 = i2 + 39;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Benefits copy$default(Benefits benefits, String str, List list, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 109;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                str = benefits.title;
                int i6 = i4 + 81;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
            }
            if ((i & 2) != 0) {
                int i8 = IsEnabledMessage + 67;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                list = benefits.items;
            }
            Benefits benefitsCopy = benefits.copy(str, list);
            int i10 = IsEnabledMessage + 99;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            return benefitsCopy;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Item;", "", "", "icon", "title", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Item;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIcon", "getTitle", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Item {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;
        private final String description;
        private final String icon;
        private final String title;

        public Item(String str, String str2, String str3) {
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
            StringBuilder sb = new StringBuilder("Item(icon=");
            sb.append(str);
            sb.append(", title=");
            sb.append(str2);
            sb.append(", description=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 77;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 95;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode();
            int i4 = ColorUtils + 33;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 45 / 0;
            }
            return iHashCode;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = ColorUtils + 49;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 69;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final String getIcon() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 75;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.icon;
            int i5 = i2 + 117;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getDescription() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 43;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            String str = this.description;
            int i5 = i2 + 79;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtils + 113;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            if (Intrinsics.areEqual(this.icon, item.icon)) {
                return Intrinsics.areEqual(this.title, item.title) && Intrinsics.areEqual(this.description, item.description);
            }
            int i4 = IsEnabledMessage + 123;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final Item copy(String icon, String title, String description) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(icon, "");
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(description, "");
            Item item = new Item(icon, title, description);
            int i2 = ColorUtils + 37;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return item;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 7;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.description;
            int i5 = i3 + 101;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 95;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            String str = this.title;
            int i4 = i3 + 51;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 5 / 0;
            }
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 15;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.icon;
            int i5 = i3 + 107;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ Item copy$default(Item item, String str, String str2, String str3, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessage + 103;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                str = item.icon;
            }
            if ((i & 2) != 0) {
                int i5 = IsEnabledMessage + 69;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                str2 = item.title;
            }
            if ((i & 4) != 0) {
                int i7 = IsEnabledMessage + 57;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                str3 = item.description;
            }
            return item.copy(str, str2, str3);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001f\u0010\u000e"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$FeeSaving;", "", "", "title", "subtitle", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Product;", "withProduct", "withoutProduct", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Product;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Product;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Product;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Product;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Product;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$FeeSaving;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getSubtitle", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Product;", "getWithProduct", "getWithoutProduct"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FeeSaving {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private final String subtitle;
        private final String title;
        private final Product withProduct;
        private final Product withoutProduct;

        public FeeSaving(String str, String str2, Product product, Product product2) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(product, "");
            Intrinsics.checkNotNullParameter(product2, "");
            this.title = str;
            this.subtitle = str2;
            this.withProduct = product;
            this.withoutProduct = product2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            String str2 = this.subtitle;
            Product product = this.withProduct;
            Product product2 = this.withoutProduct;
            StringBuilder sb = new StringBuilder("FeeSaving(title=");
            sb.append(str);
            sb.append(", subtitle=");
            sb.append(str2);
            sb.append(", withProduct=");
            sb.append(product);
            sb.append(", withoutProduct=");
            sb.append(product2);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 55;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 59;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 != 0 ? (((((r0 >> 16) - this.subtitle.hashCode()) / 7) / this.withProduct.hashCode()) - 56) >> this.withoutProduct.hashCode() : (((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.withProduct.hashCode()) * 31) + this.withoutProduct.hashCode();
        }

        public final Product getWithoutProduct() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 5;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            Product product = this.withoutProduct;
            int i5 = i3 + 91;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return product;
        }

        public final Product getWithProduct() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 69;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.withProduct;
            }
            throw null;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 17;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.title;
            if (i3 == 0) {
                int i4 = 17 / 0;
            }
            return str;
        }

        public final String getSubtitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 59;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.subtitle;
            int i5 = i2 + 13;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 23 / 0;
            }
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtilsCompanion + 45;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof FeeSaving)) {
                return false;
            }
            FeeSaving feeSaving = (FeeSaving) other;
            if (!Intrinsics.areEqual(this.title, feeSaving.title)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.subtitle, feeSaving.subtitle)) {
                int i4 = IsEnabledMessage + 39;
                ColorUtilsCompanion = i4 % 128;
                return !(i4 % 2 != 0);
            }
            if (Intrinsics.areEqual(this.withProduct, feeSaving.withProduct)) {
                if (Intrinsics.areEqual(this.withoutProduct, feeSaving.withoutProduct)) {
                    return true;
                }
                int i5 = IsEnabledMessage + 89;
                ColorUtilsCompanion = i5 % 128;
                return i5 % 2 == 0;
            }
            int i6 = IsEnabledMessage + 65;
            int i7 = i6 % 128;
            ColorUtilsCompanion = i7;
            int i8 = i6 % 2;
            int i9 = i7 + 19;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 53 / 0;
            }
            return false;
        }

        public final FeeSaving copy(String title, String subtitle, Product withProduct, Product withoutProduct) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(subtitle, "");
            Intrinsics.checkNotNullParameter(withProduct, "");
            Intrinsics.checkNotNullParameter(withoutProduct, "");
            FeeSaving feeSaving = new FeeSaving(title, subtitle, withProduct, withoutProduct);
            int i2 = IsEnabledMessage + 47;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return feeSaving;
            }
            throw null;
        }

        public final Product component4() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 85;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.withoutProduct;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Product component3() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 91;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.withProduct;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 55;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.subtitle;
            int i5 = i2 + 39;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 17;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.title;
            }
            throw null;
        }

        public static /* synthetic */ FeeSaving copy$default(FeeSaving feeSaving, String str, String str2, Product product, Product product2, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                str = feeSaving.title;
            }
            if ((i & 2) != 0) {
                int i3 = IsEnabledMessage + 125;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    String str3 = feeSaving.subtitle;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                str2 = feeSaving.subtitle;
            }
            if ((i & 4) != 0) {
                product = feeSaving.withProduct;
                int i4 = IsEnabledMessage + 63;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
            if ((i & 8) != 0) {
                int i6 = IsEnabledMessage + 21;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    product2 = feeSaving.withoutProduct;
                    int i7 = 46 / 0;
                } else {
                    product2 = feeSaving.withoutProduct;
                }
            }
            return feeSaving.copy(str, str2, product, product2);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Product;", "", "", "title", "subtitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Product;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getSubtitle"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Product {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private final String subtitle;
        private final String title;

        public Product(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.title = str;
            this.subtitle = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            String str2 = this.subtitle;
            StringBuilder sb = new StringBuilder("Product(title=");
            sb.append(str);
            sb.append(", subtitle=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 29;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 24 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 121;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.title.hashCode();
            return i3 == 0 ? (iHashCode + PaymentManager.ERROR_ADDRESS_UPDATED_TIME_OUT) >> this.subtitle.hashCode() : (iHashCode * 31) + this.subtitle.hashCode();
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 45;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 29;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final String getSubtitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 7;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.subtitle;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Product)) {
                int i2 = IsEnabledMessage + 109;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            Product product = (Product) other;
            if (!Intrinsics.areEqual(this.title, product.title)) {
                return false;
            }
            if (Intrinsics.areEqual(this.subtitle, product.subtitle)) {
                return true;
            }
            int i4 = ColorUtilsCompanion + 99;
            int i5 = i4 % 128;
            IsEnabledMessage = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 85;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }

        public final Product copy(String title, String subtitle) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(subtitle, "");
            Product product = new Product(title, subtitle);
            int i2 = IsEnabledMessage + 35;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return product;
        }

        public final String component2() {
            String str;
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 23;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                str = this.subtitle;
                int i4 = 12 / 0;
            } else {
                str = this.subtitle;
            }
            int i5 = i2 + 95;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 85;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.title;
            int i5 = i2 + 113;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ Product copy$default(Product product, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                str = product.title;
                int i3 = ColorUtilsCompanion + 51;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
            }
            if ((i & 2) != 0) {
                str2 = product.subtitle;
            }
            Product productCopy = product.copy(str, str2);
            int i5 = ColorUtilsCompanion + 113;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return productCopy;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001f\u0010\r"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Menu;", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Action;", "action", "", "icon", "description", "analyticsItemId", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Action;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Action;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Action;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Menu;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Action;", "getAction", "Ljava/lang/String;", "getIcon", "getDescription", "getAnalyticsItemId"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Menu {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final Action action;
        private final String analyticsItemId;
        private final String description;
        private final String icon;

        public Menu(Action action, String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(action, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            this.action = action;
            this.icon = str;
            this.description = str2;
            this.analyticsItemId = str3;
        }

        public final String toString() {
            int i = 2 % 2;
            Action action = this.action;
            String str = this.icon;
            String str2 = this.description;
            String str3 = this.analyticsItemId;
            StringBuilder sb = new StringBuilder("Menu(action=");
            sb.append(action);
            sb.append(", icon=");
            sb.append(str);
            sb.append(", description=");
            sb.append(str2);
            sb.append(", analyticsItemId=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 11;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 79;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.action.hashCode();
            return i3 == 0 ? (((((iHashCode + 80) >> this.icon.hashCode()) * 91) + this.description.hashCode()) >>> 5) << this.analyticsItemId.hashCode() : (((((iHashCode * 31) + this.icon.hashCode()) * 31) + this.description.hashCode()) * 31) + this.analyticsItemId.hashCode();
        }

        public final String getIcon() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 75;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.icon;
            int i5 = i2 + 49;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 47 / 0;
            }
            return str;
        }

        public final String getDescription() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 123;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.description;
            if (i3 == 0) {
                int i4 = 37 / 0;
            }
            return str;
        }

        public final String getAnalyticsItemId() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 25;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.analyticsItemId;
            }
            throw null;
        }

        public final Action getAction() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 27;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            Action action = this.action;
            int i5 = i3 + 103;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return action;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 97;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            if (this == other) {
                int i6 = i2 + 19;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 18 / 0;
                }
                return true;
            }
            if (!(other instanceof Menu)) {
                int i8 = i4 + 33;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                return false;
            }
            Menu menu = (Menu) other;
            if (Intrinsics.areEqual(this.action, menu.action)) {
                return Intrinsics.areEqual(this.icon, menu.icon) && !(Intrinsics.areEqual(this.description, menu.description) ^ true) && Intrinsics.areEqual(this.analyticsItemId, menu.analyticsItemId);
            }
            int i10 = ColorUtilsCompanion + 51;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }

        public final Menu copy(Action action, String icon, String description, String analyticsItemId) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(action, "");
            Intrinsics.checkNotNullParameter(icon, "");
            Intrinsics.checkNotNullParameter(description, "");
            Intrinsics.checkNotNullParameter(analyticsItemId, "");
            Menu menu = new Menu(action, icon, description, analyticsItemId);
            int i2 = IsEnabledMessageCompanion + 93;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 98 / 0;
            }
            return menu;
        }

        public final String component4() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 117;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.analyticsItemId;
            int i5 = i2 + 101;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 63;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.description;
            int i5 = i2 + 17;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 67;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.icon;
            int i5 = i3 + 15;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final Action component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 93;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            Action action = this.action;
            int i5 = i3 + 95;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return action;
        }

        public static /* synthetic */ Menu copy$default(Menu menu, Action action, String str, String str2, String str3, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                action = menu.action;
            }
            if ((i & 2) != 0) {
                str = menu.icon;
                int i3 = IsEnabledMessageCompanion + 107;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
            }
            if ((i & 4) != 0) {
                str2 = menu.description;
            }
            if ((i & 8) != 0) {
                int i5 = IsEnabledMessageCompanion + 81;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    String str4 = menu.analyticsItemId;
                    throw null;
                }
                str3 = menu.analyticsItemId;
            }
            return menu.copy(action, str, str2, str3);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Action;", "", "", "type", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Action;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getType", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Action {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final String type;
        private final String value;

        public Action(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.type = str;
            this.value = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.type;
            String str2 = this.value;
            StringBuilder sb = new StringBuilder("Action(type=");
            sb.append(str);
            sb.append(", value=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 119;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 93;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.type.hashCode() * 31) + this.value.hashCode();
            int i4 = IsEnabledMessageCompanion + 57;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            throw null;
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 71;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.value;
            int i5 = i2 + 11;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getType() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 77;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.type;
            int i5 = i2 + 117;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
        
            if ((!(r6 instanceof br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationLandingPageModel.Action)) == false) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
        
            r6 = (br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationLandingPageModel.Action) r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.type, r6.type) != false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
        
            r6 = br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationLandingPageModel.Action.ColorUtilsCompanion + 71;
            br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationLandingPageModel.Action.IsEnabledMessageCompanion = r6 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
        
            if ((r6 % 2) != 0) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003d, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.value, r6.value) != false) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x004a, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            r1 = r1 + 75;
            br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationLandingPageModel.Action.ColorUtilsCompanion = r1 % 128;
            r1 = r1 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
        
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
                int r1 = br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationLandingPageModel.Action.IsEnabledMessageCompanion
                int r2 = r1 + 25
                int r3 = r2 % 128
                br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationLandingPageModel.Action.ColorUtilsCompanion = r3
                int r2 = r2 % r0
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L16
                r2 = 88
                int r2 = r2 / r4
                if (r5 != r6) goto L20
                goto L18
            L16:
                if (r5 != r6) goto L20
            L18:
                int r1 = r1 + 75
                int r6 = r1 % 128
                br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationLandingPageModel.Action.ColorUtilsCompanion = r6
                int r1 = r1 % r0
                return r3
            L20:
                boolean r1 = r6 instanceof br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationLandingPageModel.Action
                r1 = r1 ^ r3
                if (r1 == 0) goto L26
                return r4
            L26:
                br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationLandingPageModel$Action r6 = (br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationLandingPageModel.Action) r6
                java.lang.String r1 = r5.type
                java.lang.String r2 = r6.type
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
                if (r1 != 0) goto L3f
                int r6 = br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationLandingPageModel.Action.ColorUtilsCompanion
                int r6 = r6 + 71
                int r1 = r6 % 128
                br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationLandingPageModel.Action.IsEnabledMessageCompanion = r1
                int r6 = r6 % r0
                if (r6 != 0) goto L3e
                return r3
            L3e:
                return r4
            L3f:
                java.lang.String r0 = r5.value
                java.lang.String r6 = r6.value
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
                if (r6 != 0) goto L4a
                return r4
            L4a:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationLandingPageModel.Action.equals(java.lang.Object):boolean");
        }

        public final Action copy(String type, String value) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(type, "");
            Intrinsics.checkNotNullParameter(value, "");
            Action action = new Action(type, value);
            int i2 = ColorUtilsCompanion + 105;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 16 / 0;
            }
            return action;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 49;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            String str = this.value;
            int i4 = i2 + 111;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String component1() {
            String str;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 35;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                str = this.type;
                int i4 = 36 / 0;
            } else {
                str = this.type;
            }
            int i5 = i2 + 87;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ Action copy$default(Action action, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = ColorUtilsCompanion + 29;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                str = action.type;
            }
            if ((i & 2) != 0) {
                int i5 = IsEnabledMessageCompanion + 35;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                str2 = action.value;
            }
            return action.copy(str, str2);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.helpCenter;
        String str3 = this.subtitle;
        String str4 = this.description;
        Benefits benefits = this.benefits;
        FeeSaving feeSaving = this.feeSaving;
        List<Menu> list = this.menu;
        String str5 = this.buttonTitle;
        StringBuilder sb = new StringBuilder("RotativeLoanActivationLandingPageModel(title=");
        sb.append(str);
        sb.append(", helpCenter=");
        sb.append(str2);
        sb.append(", subtitle=");
        sb.append(str3);
        sb.append(", description=");
        sb.append(str4);
        sb.append(", benefits=");
        sb.append(benefits);
        sb.append(", feeSaving=");
        sb.append(feeSaving);
        sb.append(", menu=");
        sb.append(list);
        sb.append(", buttonTitle=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.title.hashCode();
        int iHashCode2 = this.helpCenter.hashCode();
        int iHashCode3 = this.subtitle.hashCode();
        int iHashCode4 = this.description.hashCode();
        int iHashCode5 = this.benefits.hashCode();
        int iHashCode6 = this.feeSaving.hashCode();
        List<Menu> list = this.menu;
        int iHashCode7 = 0;
        int iHashCode8 = list == null ? 0 : list.hashCode();
        String str = this.buttonTitle;
        if (str != null) {
            int i4 = ColorUtils + 51;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode7 = str.hashCode();
            int i6 = ColorUtils + 21;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return (((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode8) * 31) + iHashCode7;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 107;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 49;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 61 / 0;
        }
        return str;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.subtitle;
        int i5 = i3 + 31;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<Menu> getMenu() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<Menu> list = this.menu;
        int i4 = i3 + 103;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final String getHelpCenter() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.helpCenter;
        int i5 = i3 + 83;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final FeeSaving getFeeSaving() {
        FeeSaving feeSaving;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            feeSaving = this.feeSaving;
            int i4 = 61 / 0;
        } else {
            feeSaving = this.feeSaving;
        }
        int i5 = i2 + 91;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return feeSaving;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        throw null;
    }

    public final String getButtonTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.buttonTitle;
        int i5 = i3 + 109;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 43 / 0;
        }
        return str;
    }

    public final Benefits getBenefits() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Benefits benefits = this.benefits;
        int i5 = i3 + 79;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 77 / 0;
        }
        return benefits;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof RotativeLoanActivationLandingPageModel)) {
            return false;
        }
        RotativeLoanActivationLandingPageModel rotativeLoanActivationLandingPageModel = (RotativeLoanActivationLandingPageModel) other;
        if (!Intrinsics.areEqual(this.title, rotativeLoanActivationLandingPageModel.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.helpCenter, rotativeLoanActivationLandingPageModel.helpCenter)) {
            int i4 = ColorUtils + 17;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.subtitle, rotativeLoanActivationLandingPageModel.subtitle)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.description, rotativeLoanActivationLandingPageModel.description)) {
            int i6 = ColorUtils + 85;
            ColorUtilsCompanion = i6 % 128;
            return i6 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.benefits, rotativeLoanActivationLandingPageModel.benefits)) {
            return false;
        }
        if (Intrinsics.areEqual(this.feeSaving, rotativeLoanActivationLandingPageModel.feeSaving)) {
            return Intrinsics.areEqual(this.menu, rotativeLoanActivationLandingPageModel.menu) && Intrinsics.areEqual(this.buttonTitle, rotativeLoanActivationLandingPageModel.buttonTitle);
        }
        int i7 = ColorUtilsCompanion;
        int i8 = i7 + 51;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
        int i10 = i7 + 5;
        ColorUtils = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final RotativeLoanActivationLandingPageModel copy(String title, String helpCenter, String subtitle, String description, Benefits benefits, FeeSaving feeSaving, List<Menu> menu, String buttonTitle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(helpCenter, "");
        Intrinsics.checkNotNullParameter(subtitle, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(benefits, "");
        Intrinsics.checkNotNullParameter(feeSaving, "");
        RotativeLoanActivationLandingPageModel rotativeLoanActivationLandingPageModel = new RotativeLoanActivationLandingPageModel(title, helpCenter, subtitle, description, benefits, feeSaving, menu, buttonTitle);
        int i2 = ColorUtils + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return rotativeLoanActivationLandingPageModel;
        }
        throw null;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.buttonTitle;
        int i5 = i2 + 65;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<Menu> component7() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<Menu> list = this.menu;
        int i5 = i2 + 49;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final FeeSaving component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        FeeSaving feeSaving = this.feeSaving;
        int i5 = i3 + 125;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return feeSaving;
    }

    public final Benefits component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Benefits benefits = this.benefits;
        int i5 = i2 + 45;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return benefits;
        }
        throw null;
    }

    public final String component4() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 33;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.description;
            int i4 = 42 / 0;
        } else {
            str = this.description;
        }
        int i5 = i2 + 125;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 25 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 41;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.subtitle;
        int i4 = i2 + 95;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 97;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.helpCenter;
        int i5 = i2 + 111;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RotativeLoanActivationLandingPageModel copy$default(RotativeLoanActivationLandingPageModel rotativeLoanActivationLandingPageModel, String str, String str2, String str3, String str4, Benefits benefits, FeeSaving feeSaving, List list, String str5, int i, Object obj) {
        String str6;
        String str7;
        List list2;
        int i2 = 2 % 2;
        String str8 = (i & 1) != 0 ? rotativeLoanActivationLandingPageModel.title : str;
        Object obj2 = null;
        if ((i & 2) != 0) {
            int i3 = ColorUtils + 59;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                String str9 = rotativeLoanActivationLandingPageModel.helpCenter;
                obj2.hashCode();
                throw null;
            }
            str6 = rotativeLoanActivationLandingPageModel.helpCenter;
        } else {
            str6 = str2;
        }
        String str10 = (i & 4) != 0 ? rotativeLoanActivationLandingPageModel.subtitle : str3;
        if ((i & 8) != 0) {
            int i4 = ColorUtils + 87;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                String str11 = rotativeLoanActivationLandingPageModel.description;
                throw null;
            }
            str7 = rotativeLoanActivationLandingPageModel.description;
        } else {
            str7 = str4;
        }
        Benefits benefits2 = (i & 16) != 0 ? rotativeLoanActivationLandingPageModel.benefits : benefits;
        FeeSaving feeSaving2 = (i & 32) != 0 ? rotativeLoanActivationLandingPageModel.feeSaving : feeSaving;
        if ((i & 64) != 0) {
            list2 = rotativeLoanActivationLandingPageModel.menu;
            int i5 = ColorUtils + 37;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        } else {
            list2 = list;
        }
        return rotativeLoanActivationLandingPageModel.copy(str8, str6, str10, str7, benefits2, feeSaving2, list2, (i & 128) != 0 ? rotativeLoanActivationLandingPageModel.buttonTitle : str5);
    }
}
