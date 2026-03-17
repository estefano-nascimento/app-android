package br.com.xpinc.credit.rotativeloan.data.response;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB+\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ4\u0010\u000f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u000bR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u000e"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsDetailsResponse;", "", "", "title", "subtitle", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsDetailsResponse$SectionResponse;", "sections", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsDetailsResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getSubtitle", "Ljava/util/List;", "getSections", "SectionResponse", "ItemResponse"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanContractsDetailsResponse {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final List<SectionResponse> sections;
    private final String subtitle;
    private final String title;

    public RotativeLoanContractsDetailsResponse(@Json(name = "title") String str, @Json(name = "subtitle") String str2, @Json(name = "sections") List<SectionResponse> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.subtitle = str2;
        this.sections = list;
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsDetailsResponse$SectionResponse;", "", "", "title", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsDetailsResponse$ItemResponse;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsDetailsResponse$SectionResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SectionResponse {
        private static int ColorUtils = 1;
        private static int FlutterError;
        private final List<ItemResponse> items;
        private final String title;

        public SectionResponse(@Json(name = "title") String str, @Json(name = FirebaseAnalytics.Param.ITEMS) List<ItemResponse> list) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(list, "");
            this.title = str;
            this.items = list;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            List<ItemResponse> list = this.items;
            StringBuilder sb = new StringBuilder("SectionResponse(title=");
            sb.append(str);
            sb.append(", items=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 3;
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
            int i2 = FlutterError + 99;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.title.hashCode() * 31) + this.items.hashCode();
            int i4 = ColorUtils + 119;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = ColorUtils + 77;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String str = this.title;
            if (i3 != 0) {
                int i4 = 57 / 0;
            }
            return str;
        }

        public final List<ItemResponse> getItems() {
            List<ItemResponse> list;
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 53;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                list = this.items;
                int i4 = 80 / 0;
            } else {
                list = this.items;
            }
            int i5 = i2 + 35;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return list;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = FlutterError + 43;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (other instanceof SectionResponse) {
                SectionResponse sectionResponse = (SectionResponse) other;
                return Intrinsics.areEqual(this.title, sectionResponse.title) && Intrinsics.areEqual(this.items, sectionResponse.items);
            }
            int i4 = ColorUtils + 63;
            int i5 = i4 % 128;
            FlutterError = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 91;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final SectionResponse copy(@Json(name = "title") String title, @Json(name = FirebaseAnalytics.Param.ITEMS) List<ItemResponse> items) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(items, "");
            SectionResponse sectionResponse = new SectionResponse(title, items);
            int i2 = ColorUtils + 119;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return sectionResponse;
        }

        public final List<ItemResponse> component2() {
            int i = 2 % 2;
            int i2 = ColorUtils + 3;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            List<ItemResponse> list = this.items;
            int i5 = i3 + 29;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 50 / 0;
            }
            return list;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 31;
            ColorUtils = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            String str = this.title;
            int i4 = i2 + 93;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SectionResponse copy$default(SectionResponse sectionResponse, String str, List list, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 15;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                str = sectionResponse.title;
            }
            if ((i & 2) != 0) {
                list = sectionResponse.items;
                int i6 = i3 + 19;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }
            return sectionResponse.copy(str, list);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsDetailsResponse$ItemResponse;", "", "", "label", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsDetailsResponse$ItemResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ItemResponse {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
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
            int i2 = IsEnabledMessage + 19;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 77;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.label.hashCode();
            return i3 == 0 ? (iHashCode - 28) / this.value.hashCode() : (iHashCode * 31) + this.value.hashCode();
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 85;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.value;
            }
            throw null;
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 97;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.label;
            if (i3 != 0) {
                int i4 = 4 / 0;
            }
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItemResponse)) {
                int i2 = IsEnabledMessage + 5;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return false;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            ItemResponse itemResponse = (ItemResponse) other;
            if (!Intrinsics.areEqual(this.label, itemResponse.label)) {
                int i3 = IsEnabledMessage + 31;
                IsEnabledMessageCompanion = i3 % 128;
                return i3 % 2 != 0;
            }
            if (Intrinsics.areEqual(this.value, itemResponse.value)) {
                int i4 = IsEnabledMessage + 7;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return true;
            }
            int i6 = IsEnabledMessage + 19;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        public final ItemResponse copy(@Json(name = "label") String label, @Json(name = "value") String value) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(label, "");
            Intrinsics.checkNotNullParameter(value, "");
            ItemResponse itemResponse = new ItemResponse(label, value);
            int i2 = IsEnabledMessageCompanion + 99;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return itemResponse;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 53;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.value;
            int i5 = i2 + 55;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 87;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.label;
            int i5 = i3 + 3;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ ItemResponse copy$default(ItemResponse itemResponse, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessageCompanion + 117;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                str = itemResponse.label;
            }
            if ((i & 2) != 0) {
                int i5 = IsEnabledMessage + 45;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                str2 = itemResponse.value;
            }
            return itemResponse.copy(str, str2);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.subtitle;
        List<SectionResponse> list = this.sections;
        StringBuilder sb = new StringBuilder("RotativeLoanContractsDetailsResponse(title=");
        sb.append(str);
        sb.append(", subtitle=");
        sb.append(str2);
        sb.append(", sections=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessage = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (((this.title.hashCode() + 81) - this.subtitle.hashCode()) - 49) >>> this.sections.hashCode() : (((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.sections.hashCode();
        int i3 = IsEnabledMessage + 23;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        throw null;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.subtitle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<SectionResponse> getSections() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.sections;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 119;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof RotativeLoanContractsDetailsResponse)) {
            return false;
        }
        RotativeLoanContractsDetailsResponse rotativeLoanContractsDetailsResponse = (RotativeLoanContractsDetailsResponse) other;
        if (!Intrinsics.areEqual(this.title, rotativeLoanContractsDetailsResponse.title)) {
            int i7 = ColorUtils + 107;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.subtitle, rotativeLoanContractsDetailsResponse.subtitle)) {
            int i9 = IsEnabledMessage + 9;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.sections, rotativeLoanContractsDetailsResponse.sections)) {
            return false;
        }
        int i11 = ColorUtils + 63;
        IsEnabledMessage = i11 % 128;
        int i12 = i11 % 2;
        return true;
    }

    public final RotativeLoanContractsDetailsResponse copy(@Json(name = "title") String title, @Json(name = "subtitle") String subtitle, @Json(name = "sections") List<SectionResponse> sections) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(subtitle, "");
        Intrinsics.checkNotNullParameter(sections, "");
        RotativeLoanContractsDetailsResponse rotativeLoanContractsDetailsResponse = new RotativeLoanContractsDetailsResponse(title, subtitle, sections);
        int i2 = IsEnabledMessage + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanContractsDetailsResponse;
        }
        throw null;
    }

    public final List<SectionResponse> component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<SectionResponse> list = this.sections;
        int i5 = i2 + 63;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.subtitle;
        int i5 = i3 + 63;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.title;
            int i4 = 37 / 0;
        } else {
            str = this.title;
        }
        int i5 = i3 + 95;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RotativeLoanContractsDetailsResponse copy$default(RotativeLoanContractsDetailsResponse rotativeLoanContractsDetailsResponse, String str, String str2, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = rotativeLoanContractsDetailsResponse.title;
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessage + 23;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            str2 = rotativeLoanContractsDetailsResponse.subtitle;
        }
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessage + 95;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                list = rotativeLoanContractsDetailsResponse.sections;
                int i6 = 85 / 0;
            } else {
                list = rotativeLoanContractsDetailsResponse.sections;
            }
        }
        return rotativeLoanContractsDetailsResponse.copy(str, str2, list);
    }
}
