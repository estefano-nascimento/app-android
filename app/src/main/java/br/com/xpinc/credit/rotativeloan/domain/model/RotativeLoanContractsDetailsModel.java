package br.com.xpinc.credit.rotativeloan.domain.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ4\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u000bR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u000e"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsDetailsModel;", "", "", "title", "subtitle", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsDetailsModel$SectionModel;", "sections", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsDetailsModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getSubtitle", "Ljava/util/List;", "getSections", "SectionModel", "ItemModel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanContractsDetailsModel {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final List<SectionModel> sections;
    private final String subtitle;
    private final String title;

    public RotativeLoanContractsDetailsModel(String str, String str2, List<SectionModel> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.subtitle = str2;
        this.sections = list;
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsDetailsModel$SectionModel;", "", "", "title", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsDetailsModel$ItemModel;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsDetailsModel$SectionModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SectionModel {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final List<ItemModel> items;
        private final String title;

        public SectionModel(String str, List<ItemModel> list) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(list, "");
            this.title = str;
            this.items = list;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            List<ItemModel> list = this.items;
            StringBuilder sb = new StringBuilder("SectionModel(title=");
            sb.append(str);
            sb.append(", items=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 43;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 99;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.title.hashCode() * 31) + this.items.hashCode();
            int i4 = IsEnabledMessageCompanion + 73;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 117;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.title;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final List<ItemModel> getItems() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 75;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            List<ItemModel> list = this.items;
            int i5 = i3 + 105;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return list;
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
            if (!(other instanceof SectionModel)) {
                int i2 = IsEnabledMessageCompanion + 123;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            SectionModel sectionModel = (SectionModel) other;
            if (!Intrinsics.areEqual(this.title, sectionModel.title)) {
                return false;
            }
            if (Intrinsics.areEqual(this.items, sectionModel.items)) {
                return true;
            }
            int i4 = IsEnabledMessage + 125;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final SectionModel copy(String title, List<ItemModel> items) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(items, "");
            SectionModel sectionModel = new SectionModel(title, items);
            int i2 = IsEnabledMessage + 97;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 43 / 0;
            }
            return sectionModel;
        }

        public final List<ItemModel> component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 25;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            List<ItemModel> list = this.items;
            int i5 = i2 + 77;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return list;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 115;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 21;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SectionModel copy$default(SectionModel sectionModel, String str, List list, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                str = sectionModel.title;
            }
            Object obj2 = null;
            if ((i & 2) != 0) {
                int i3 = IsEnabledMessageCompanion + 33;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    List<ItemModel> list2 = sectionModel.items;
                    throw null;
                }
                list = sectionModel.items;
            }
            SectionModel sectionModelCopy = sectionModel.copy(str, list);
            int i4 = IsEnabledMessage + 25;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return sectionModelCopy;
            }
            obj2.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\r"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsDetailsModel$ItemModel;", "", "", "label", "value", "", "hasDivisor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsDetailsModel$ItemModel;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getValue", "Z", "getHasDivisor"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ItemModel {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private final boolean hasDivisor;
        private final String label;
        private final String value;

        public ItemModel(String str, String str2, boolean z) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.label = str;
            this.value = str2;
            this.hasDivisor = z;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.label;
            String str2 = this.value;
            boolean z = this.hasDivisor;
            StringBuilder sb = new StringBuilder("ItemModel(label=");
            sb.append(str);
            sb.append(", value=");
            sb.append(str2);
            sb.append(", hasDivisor=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 1;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 19;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((this.label.hashCode() * 31) + this.value.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.hasDivisor);
            int i4 = ColorUtils + 123;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 107;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.value;
            int i5 = i2 + 123;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 3;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.label;
            int i5 = i3 + 89;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final boolean getHasDivisor() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 97;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.hasDivisor;
            int i5 = i2 + 45;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (other instanceof ItemModel) {
                ItemModel itemModel = (ItemModel) other;
                if (Intrinsics.areEqual(this.label, itemModel.label)) {
                    return Intrinsics.areEqual(this.value, itemModel.value) && this.hasDivisor == itemModel.hasDivisor;
                }
                int i2 = ColorUtilsCompanion + 13;
                ColorUtils = i2 % 128;
                return i2 % 2 != 0;
            }
            int i3 = ColorUtils + 67;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 115;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        public final ItemModel copy(String label, String value, boolean hasDivisor) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(label, "");
            Intrinsics.checkNotNullParameter(value, "");
            ItemModel itemModel = new ItemModel(label, value, hasDivisor);
            int i2 = ColorUtils + 125;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return itemModel;
        }

        public final boolean component3() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 13;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            boolean z = this.hasDivisor;
            int i5 = i3 + 39;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtils + 89;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.value;
            int i5 = i3 + 103;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 21;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.label;
            if (i3 == 0) {
                int i4 = 88 / 0;
            }
            return str;
        }

        public static /* synthetic */ ItemModel copy$default(ItemModel itemModel, String str, String str2, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = ColorUtilsCompanion;
                int i4 = i3 + 51;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    String str3 = itemModel.label;
                    throw null;
                }
                String str4 = itemModel.label;
                int i5 = i3 + 33;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                str = str4;
            }
            if ((i & 2) != 0) {
                str2 = itemModel.value;
            }
            if ((i & 4) != 0) {
                z = itemModel.hasDivisor;
            }
            return itemModel.copy(str, str2, z);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.subtitle;
        List<SectionModel> list = this.sections;
        StringBuilder sb = new StringBuilder("RotativeLoanContractsDetailsModel(title=");
        sb.append(str);
        sb.append(", subtitle=");
        sb.append(str2);
        sb.append(", sections=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.title.hashCode();
        return i3 == 0 ? (((iHashCode * 39) / this.subtitle.hashCode()) >> 9) / this.sections.hashCode() : (((iHashCode * 31) + this.subtitle.hashCode()) * 31) + this.sections.hashCode();
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 83;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.subtitle;
        int i5 = i2 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<SectionModel> getSections() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<SectionModel> list = this.sections;
        int i5 = i3 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof RotativeLoanContractsDetailsModel)) {
            int i2 = ColorUtilsCompanion + 77;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            boolean z = i2 % 2 != 0;
            int i4 = i3 + 57;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 84 / 0;
            }
            return z;
        }
        RotativeLoanContractsDetailsModel rotativeLoanContractsDetailsModel = (RotativeLoanContractsDetailsModel) other;
        Object obj = null;
        if (!Intrinsics.areEqual(this.title, rotativeLoanContractsDetailsModel.title)) {
            int i6 = IsEnabledMessageCompanion + 17;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
        if (!Intrinsics.areEqual(this.subtitle, rotativeLoanContractsDetailsModel.subtitle)) {
            return false;
        }
        if (Intrinsics.areEqual(this.sections, rotativeLoanContractsDetailsModel.sections)) {
            return true;
        }
        int i7 = IsEnabledMessageCompanion + 119;
        int i8 = i7 % 128;
        ColorUtilsCompanion = i8;
        int i9 = i7 % 2;
        int i10 = i8 + 95;
        IsEnabledMessageCompanion = i10 % 128;
        if (i10 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final RotativeLoanContractsDetailsModel copy(String title, String subtitle, List<SectionModel> sections) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(subtitle, "");
        Intrinsics.checkNotNullParameter(sections, "");
        RotativeLoanContractsDetailsModel rotativeLoanContractsDetailsModel = new RotativeLoanContractsDetailsModel(title, subtitle, sections);
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanContractsDetailsModel;
    }

    public final List<SectionModel> component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<SectionModel> list = this.sections;
        int i5 = i3 + 95;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 57;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.subtitle;
        int i4 = i2 + 105;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 87;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 109;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RotativeLoanContractsDetailsModel copy$default(RotativeLoanContractsDetailsModel rotativeLoanContractsDetailsModel, String str, String str2, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 73;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str = rotativeLoanContractsDetailsModel.title;
            int i6 = i4 + 73;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 2) != 0) {
            int i8 = IsEnabledMessageCompanion + 83;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                String str3 = rotativeLoanContractsDetailsModel.subtitle;
                throw null;
            }
            str2 = rotativeLoanContractsDetailsModel.subtitle;
        }
        if ((i & 4) != 0) {
            list = rotativeLoanContractsDetailsModel.sections;
        }
        return rotativeLoanContractsDetailsModel.copy(str, str2, list);
    }
}
