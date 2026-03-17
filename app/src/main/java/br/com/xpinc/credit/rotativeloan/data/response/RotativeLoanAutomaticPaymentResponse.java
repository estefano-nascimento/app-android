package br.com.xpinc.credit.rotativeloan.data.response;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001:\u0003&'(B9\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JB\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse;", "", "", "navigationTitle", "title", "subtitle", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse$ToggleResponse;", "toggle", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse$InfoResponse;", "info", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse$ToggleResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse$InfoResponse;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse$ToggleResponse;", "component5", "()Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse$InfoResponse;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse$ToggleResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse$InfoResponse;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getNavigationTitle", "getTitle", "getSubtitle", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse$ToggleResponse;", "getToggle", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse$InfoResponse;", "getInfo", "ToggleResponse", "InfoResponse", "ItemResponse"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanAutomaticPaymentResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final InfoResponse info;
    private final String navigationTitle;
    private final String subtitle;
    private final String title;
    private final ToggleResponse toggle;

    public RotativeLoanAutomaticPaymentResponse(@Json(name = "navigationTitle") String str, @Json(name = "title") String str2, @Json(name = "subtitle") String str3, @Json(name = "toggle") ToggleResponse toggleResponse, @Json(name = "info") InfoResponse infoResponse) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(toggleResponse, "");
        Intrinsics.checkNotNullParameter(infoResponse, "");
        this.navigationTitle = str;
        this.title = str2;
        this.subtitle = str3;
        this.toggle = toggleResponse;
        this.info = infoResponse;
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u0006\u0010\r"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse$ToggleResponse;", "", "", "title", "subtitle", "", "isEnabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse$ToggleResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getSubtitle", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ToggleResponse {
        private static int ColorUtils = 1;
        private static int FlutterError;
        private final boolean isEnabled;
        private final String subtitle;
        private final String title;

        public ToggleResponse(@Json(name = "title") String str, @Json(name = "subtitle") String str2, @Json(name = "isEnabled") boolean z) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.title = str;
            this.subtitle = str2;
            this.isEnabled = z;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            String str2 = this.subtitle;
            boolean z = this.isEnabled;
            StringBuilder sb = new StringBuilder("ToggleResponse(title=");
            sb.append(str);
            sb.append(", subtitle=");
            sb.append(str2);
            sb.append(", isEnabled=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 13;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final boolean isEnabled() {
            int i = 2 % 2;
            int i2 = ColorUtils + 17;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return this.isEnabled;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 119;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.title.hashCode();
            return i3 == 0 ? (((iHashCode % 33) % this.subtitle.hashCode()) * 78) / UByte$$ExternalSyntheticBackport0.m(this.isEnabled) : (((iHashCode * 31) + this.subtitle.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isEnabled);
        }

        public final String getTitle() {
            String str;
            int i = 2 % 2;
            int i2 = ColorUtils + 103;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 != 0) {
                str = this.title;
                int i4 = 28 / 0;
            } else {
                str = this.title;
            }
            int i5 = i3 + 51;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final String getSubtitle() {
            int i = 2 % 2;
            int i2 = ColorUtils + 85;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.subtitle;
            int i5 = i3 + 89;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this != other) {
                if (!(other instanceof ToggleResponse)) {
                    return false;
                }
                ToggleResponse toggleResponse = (ToggleResponse) other;
                if (Intrinsics.areEqual(this.title, toggleResponse.title)) {
                    return Intrinsics.areEqual(this.subtitle, toggleResponse.subtitle) && this.isEnabled == toggleResponse.isEnabled;
                }
                int i2 = ColorUtils + 3;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            int i4 = FlutterError + 111;
            int i5 = i4 % 128;
            ColorUtils = i5;
            boolean z = i4 % 2 != 0;
            int i6 = i5 + 25;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                return z;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final ToggleResponse copy(@Json(name = "title") String title, @Json(name = "subtitle") String subtitle, @Json(name = "isEnabled") boolean isEnabled) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(subtitle, "");
            ToggleResponse toggleResponse = new ToggleResponse(title, subtitle, isEnabled);
            int i2 = FlutterError + 103;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return toggleResponse;
        }

        public final boolean component3() {
            int i = 2 % 2;
            int i2 = FlutterError + 89;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            boolean z = this.isEnabled;
            if (i3 == 0) {
                int i4 = 35 / 0;
            }
            return z;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = FlutterError + 85;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.subtitle;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 51;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 35;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ ToggleResponse copy$default(ToggleResponse toggleResponse, String str, String str2, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 81;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 47;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                str = toggleResponse.title;
            }
            if ((i & 2) != 0) {
                str2 = toggleResponse.subtitle;
            }
            if ((i & 4) != 0) {
                z = toggleResponse.isEnabled;
            }
            return toggleResponse.copy(str, str2, z);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse$InfoResponse;", "", "", "title", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse$ItemResponse;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse$InfoResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class InfoResponse {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;
        private final List<ItemResponse> items;
        private final String title;

        public InfoResponse(@Json(name = "title") String str, @Json(name = FirebaseAnalytics.Param.ITEMS) List<ItemResponse> list) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(list, "");
            this.title = str;
            this.items = list;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            List<ItemResponse> list = this.items;
            StringBuilder sb = new StringBuilder("InfoResponse(title=");
            sb.append(str);
            sb.append(", items=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 109;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 57;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.title.hashCode() * 31) + this.items.hashCode();
            int i4 = IsEnabledMessageCompanion + 67;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = ColorUtils + 113;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.title;
            if (i3 != 0) {
                int i4 = 73 / 0;
            }
            return str;
        }

        public final List<ItemResponse> getItems() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 95;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            List<ItemResponse> list = this.items;
            int i5 = i2 + 75;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return list;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 105;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            if (this == other) {
                int i5 = i2 + 85;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (other instanceof InfoResponse) {
                InfoResponse infoResponse = (InfoResponse) other;
                return !(Intrinsics.areEqual(this.title, infoResponse.title) ^ true) && Intrinsics.areEqual(this.items, infoResponse.items);
            }
            int i7 = i2 + 3;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }

        public final InfoResponse copy(@Json(name = "title") String title, @Json(name = FirebaseAnalytics.Param.ITEMS) List<ItemResponse> items) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(items, "");
            InfoResponse infoResponse = new InfoResponse(title, items);
            int i2 = IsEnabledMessageCompanion + 45;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 60 / 0;
            }
            return infoResponse;
        }

        public final List<ItemResponse> component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 61;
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
            int i2 = IsEnabledMessageCompanion + 67;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 51;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InfoResponse copy$default(InfoResponse infoResponse, String str, List list, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = ColorUtils + 49;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    String str2 = infoResponse.title;
                    throw null;
                }
                str = infoResponse.title;
            }
            if ((i & 2) != 0) {
                int i4 = ColorUtils + 71;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    List<ItemResponse> list2 = infoResponse.items;
                    throw null;
                }
                list = infoResponse.items;
            }
            InfoResponse infoResponseCopy = infoResponse.copy(str, list);
            int i5 = IsEnabledMessageCompanion + 73;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return infoResponseCopy;
            }
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse$ItemResponse;", "", "", "icon", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse$ItemResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIcon", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ItemResponse {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        private final String description;
        private final String icon;

        public ItemResponse(@Json(name = "icon") String str, @Json(name = "description") String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.icon = str;
            this.description = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.icon;
            String str2 = this.description;
            StringBuilder sb = new StringBuilder("ItemResponse(icon=");
            sb.append(str);
            sb.append(", description=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 31;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 70 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 99;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.icon.hashCode() * 31) + this.description.hashCode();
            int i4 = IsEnabledMessageCompanion + 57;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getIcon() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 13;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.icon;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getDescription() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 113;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.description;
            int i5 = i3 + 33;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessage + 29;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof ItemResponse)) {
                int i4 = IsEnabledMessageCompanion + 15;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            ItemResponse itemResponse = (ItemResponse) other;
            if (Intrinsics.areEqual(this.icon, itemResponse.icon)) {
                return Intrinsics.areEqual(this.description, itemResponse.description);
            }
            int i6 = IsEnabledMessage + 93;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        public final ItemResponse copy(@Json(name = "icon") String icon, @Json(name = "description") String description) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(icon, "");
            Intrinsics.checkNotNullParameter(description, "");
            ItemResponse itemResponse = new ItemResponse(icon, description);
            int i2 = IsEnabledMessageCompanion + 53;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return itemResponse;
        }

        public final String component2() {
            String str;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 91;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                str = this.description;
                int i4 = 91 / 0;
            } else {
                str = this.description;
            }
            int i5 = i3 + 125;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 59;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.icon;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ ItemResponse copy$default(ItemResponse itemResponse, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 111;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0 && (i & 1) != 0) {
                int i5 = i3 + 71;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                str = itemResponse.icon;
            }
            if ((i & 2) != 0) {
                int i7 = IsEnabledMessage + 79;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    String str3 = itemResponse.description;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                str2 = itemResponse.description;
            }
            return itemResponse.copy(str, str2);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.navigationTitle;
        String str2 = this.title;
        String str3 = this.subtitle;
        ToggleResponse toggleResponse = this.toggle;
        InfoResponse infoResponse = this.info;
        StringBuilder sb = new StringBuilder("RotativeLoanAutomaticPaymentResponse(navigationTitle=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", subtitle=");
        sb.append(str3);
        sb.append(", toggle=");
        sb.append(toggleResponse);
        sb.append(", info=");
        sb.append(infoResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.navigationTitle.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.toggle.hashCode()) * 31) + this.info.hashCode();
        int i4 = IsEnabledMessageCompanion + 107;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 36 / 0;
        }
        return iHashCode;
    }

    public final ToggleResponse getToggle() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        ToggleResponse toggleResponse = this.toggle;
        int i4 = i3 + 63;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return toggleResponse;
        }
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 111;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 50 / 0;
        }
        return str;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.subtitle;
        int i5 = i3 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getNavigationTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.navigationTitle;
        int i5 = i3 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 23 / 0;
        }
        return str;
    }

    public final InfoResponse getInfo() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 61;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        InfoResponse infoResponse = this.info;
        int i5 = i2 + 21;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return infoResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof RotativeLoanAutomaticPaymentResponse)) {
            return false;
        }
        RotativeLoanAutomaticPaymentResponse rotativeLoanAutomaticPaymentResponse = (RotativeLoanAutomaticPaymentResponse) other;
        if (!Intrinsics.areEqual(this.navigationTitle, rotativeLoanAutomaticPaymentResponse.navigationTitle) || !Intrinsics.areEqual(this.title, rotativeLoanAutomaticPaymentResponse.title) || (!Intrinsics.areEqual(this.subtitle, rotativeLoanAutomaticPaymentResponse.subtitle)) || !Intrinsics.areEqual(this.toggle, rotativeLoanAutomaticPaymentResponse.toggle)) {
            return false;
        }
        if (Intrinsics.areEqual(this.info, rotativeLoanAutomaticPaymentResponse.info)) {
            return true;
        }
        int i3 = FlutterError + 47;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    public final RotativeLoanAutomaticPaymentResponse copy(@Json(name = "navigationTitle") String navigationTitle, @Json(name = "title") String title, @Json(name = "subtitle") String subtitle, @Json(name = "toggle") ToggleResponse toggle, @Json(name = "info") InfoResponse info) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(navigationTitle, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(subtitle, "");
        Intrinsics.checkNotNullParameter(toggle, "");
        Intrinsics.checkNotNullParameter(info, "");
        RotativeLoanAutomaticPaymentResponse rotativeLoanAutomaticPaymentResponse = new RotativeLoanAutomaticPaymentResponse(navigationTitle, title, subtitle, toggle, info);
        int i2 = IsEnabledMessageCompanion + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return rotativeLoanAutomaticPaymentResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final InfoResponse component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        InfoResponse infoResponse = this.info;
        int i4 = i2 + 77;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return infoResponse;
    }

    public final ToggleResponse component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        ToggleResponse toggleResponse = this.toggle;
        int i5 = i3 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return toggleResponse;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.subtitle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 31;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 1;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 44 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 21;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.navigationTitle;
        int i4 = i2 + 45;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ RotativeLoanAutomaticPaymentResponse copy$default(RotativeLoanAutomaticPaymentResponse rotativeLoanAutomaticPaymentResponse, String str, String str2, String str3, ToggleResponse toggleResponse, InfoResponse infoResponse, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = rotativeLoanAutomaticPaymentResponse.navigationTitle;
        }
        String str4 = str;
        if ((i & 2) != 0) {
            str2 = rotativeLoanAutomaticPaymentResponse.title;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = rotativeLoanAutomaticPaymentResponse.subtitle;
            int i3 = IsEnabledMessageCompanion + 15;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            int i5 = FlutterError + 55;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                ToggleResponse toggleResponse2 = rotativeLoanAutomaticPaymentResponse.toggle;
                throw null;
            }
            toggleResponse = rotativeLoanAutomaticPaymentResponse.toggle;
        }
        ToggleResponse toggleResponse3 = toggleResponse;
        if ((i & 16) != 0) {
            int i6 = IsEnabledMessageCompanion + 15;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            infoResponse = rotativeLoanAutomaticPaymentResponse.info;
        }
        return rotativeLoanAutomaticPaymentResponse.copy(str4, str5, str6, toggleResponse3, infoResponse);
    }
}
