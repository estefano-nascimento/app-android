package br.com.xpinc.preferencecenter.channels.data.model;

import br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterModal;
import br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterSelectAll;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018JN\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010\u0016R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b,\u0010\u0018"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannels;", "", "", "screenTitle", "Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterSelectAll;", "selectAll", "", "exhibitionType", "Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterModal;", "modal", "", "Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterItems;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/lang/String;Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterSelectAll;Ljava/lang/Long;Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterModal;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterSelectAll;", "component3", "()Ljava/lang/Long;", "component4", "()Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterModal;", "component5", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterSelectAll;Ljava/lang/Long;Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterModal;Ljava/util/List;)Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannels;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getScreenTitle", "Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterSelectAll;", "getSelectAll", "Ljava/lang/Long;", "getExhibitionType", "Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterModal;", "getModal", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PreferenceCenterChannels {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Long exhibitionType;
    private final List<PreferenceCenterItems> items;
    private final PreferenceCenterModal modal;
    private final String screenTitle;
    private final PreferenceCenterSelectAll selectAll;

    public PreferenceCenterChannels(String str, PreferenceCenterSelectAll preferenceCenterSelectAll, Long l, PreferenceCenterModal preferenceCenterModal, List<PreferenceCenterItems> list) {
        Intrinsics.checkNotNullParameter(preferenceCenterSelectAll, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.screenTitle = str;
        this.selectAll = preferenceCenterSelectAll;
        this.exhibitionType = l;
        this.modal = preferenceCenterModal;
        this.items = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PreferenceCenterChannels(String str, PreferenceCenterSelectAll preferenceCenterSelectAll, Long l, PreferenceCenterModal preferenceCenterModal, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str2;
        Long l2;
        PreferenceCenterModal preferenceCenterModal2;
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion + 25;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            str2 = null;
        } else {
            str2 = str;
        }
        if ((i & 4) != 0) {
            int i4 = ColorUtilsCompanion + 67;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            int i5 = 2 % 2;
            l2 = null;
        } else {
            l2 = l;
        }
        if ((i & 8) != 0) {
            int i6 = ColorUtilsCompanion;
            int i7 = i6 + 45;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            int i9 = i6 + 87;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 2 % 2;
            }
            preferenceCenterModal2 = null;
        } else {
            preferenceCenterModal2 = preferenceCenterModal;
        }
        this(str2, preferenceCenterSelectAll, l2, preferenceCenterModal2, list);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.screenTitle;
        PreferenceCenterSelectAll preferenceCenterSelectAll = this.selectAll;
        Long l = this.exhibitionType;
        PreferenceCenterModal preferenceCenterModal = this.modal;
        List<PreferenceCenterItems> list = this.items;
        StringBuilder sb = new StringBuilder("PreferenceCenterChannels(screenTitle=");
        sb.append(str);
        sb.append(", selectAll=");
        sb.append(preferenceCenterSelectAll);
        sb.append(", exhibitionType=");
        sb.append(l);
        sb.append(", modal=");
        sb.append(preferenceCenterModal);
        sb.append(", items=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        String str = this.screenTitle;
        int iHashCode = 0;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        int iHashCode3 = this.selectAll.hashCode();
        Long l = this.exhibitionType;
        int iHashCode4 = l == null ? 0 : l.hashCode();
        PreferenceCenterModal preferenceCenterModal = this.modal;
        if (preferenceCenterModal != null) {
            int i2 = IsEnabledMessage + 13;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = preferenceCenterModal.hashCode();
            int i4 = ColorUtilsCompanion + 35;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 4 / 5;
            }
        }
        return (((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode) * 31) + this.items.hashCode();
    }

    public final PreferenceCenterSelectAll getSelectAll() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.selectAll;
        }
        throw null;
    }

    public final String getScreenTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.screenTitle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PreferenceCenterModal getModal() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        PreferenceCenterModal preferenceCenterModal = this.modal;
        int i4 = i3 + 19;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return preferenceCenterModal;
    }

    public final List<PreferenceCenterItems> getItems() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 103;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<PreferenceCenterItems> list = this.items;
        int i5 = i2 + 73;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final Long getExhibitionType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Long l = this.exhibitionType;
        int i5 = i3 + 27;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return l;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreferenceCenterChannels)) {
            int i2 = ColorUtilsCompanion + 21;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 == 0;
        }
        PreferenceCenterChannels preferenceCenterChannels = (PreferenceCenterChannels) other;
        if (!Intrinsics.areEqual(this.screenTitle, preferenceCenterChannels.screenTitle)) {
            return false;
        }
        if (Intrinsics.areEqual(this.selectAll, preferenceCenterChannels.selectAll)) {
            return Intrinsics.areEqual(this.exhibitionType, preferenceCenterChannels.exhibitionType) && Intrinsics.areEqual(this.modal, preferenceCenterChannels.modal) && !(Intrinsics.areEqual(this.items, preferenceCenterChannels.items) ^ true);
        }
        int i3 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    public final PreferenceCenterChannels copy(String screenTitle, PreferenceCenterSelectAll selectAll, Long exhibitionType, PreferenceCenterModal modal, List<PreferenceCenterItems> items) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(selectAll, "");
        Intrinsics.checkNotNullParameter(items, "");
        PreferenceCenterChannels preferenceCenterChannels = new PreferenceCenterChannels(screenTitle, selectAll, exhibitionType, modal, items);
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return preferenceCenterChannels;
        }
        throw null;
    }

    public final List<PreferenceCenterItems> component5() {
        List<PreferenceCenterItems> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            list = this.items;
            int i4 = 19 / 0;
        } else {
            list = this.items;
        }
        int i5 = i3 + 29;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final PreferenceCenterModal component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 19;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        PreferenceCenterModal preferenceCenterModal = this.modal;
        int i5 = i2 + 57;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return preferenceCenterModal;
    }

    public final Long component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 21;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Long l = this.exhibitionType;
        int i5 = i2 + 25;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return l;
        }
        throw null;
    }

    public final PreferenceCenterSelectAll component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        PreferenceCenterSelectAll preferenceCenterSelectAll = this.selectAll;
        int i5 = i3 + 125;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return preferenceCenterSelectAll;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 39;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.screenTitle;
        int i5 = i2 + 3;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 16 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PreferenceCenterChannels copy$default(PreferenceCenterChannels preferenceCenterChannels, String str, PreferenceCenterSelectAll preferenceCenterSelectAll, Long l, PreferenceCenterModal preferenceCenterModal, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 79;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = preferenceCenterChannels.screenTitle;
        }
        String str2 = str;
        if ((i & 2) != 0) {
            preferenceCenterSelectAll = preferenceCenterChannels.selectAll;
        }
        PreferenceCenterSelectAll preferenceCenterSelectAll2 = preferenceCenterSelectAll;
        if ((i & 4) != 0) {
            int i5 = ColorUtilsCompanion + 45;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                Long l2 = preferenceCenterChannels.exhibitionType;
                throw null;
            }
            l = preferenceCenterChannels.exhibitionType;
        }
        Long l3 = l;
        if ((i & 8) != 0) {
            preferenceCenterModal = preferenceCenterChannels.modal;
        }
        PreferenceCenterModal preferenceCenterModal2 = preferenceCenterModal;
        if ((i & 16) != 0) {
            int i6 = IsEnabledMessage + 79;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            list = preferenceCenterChannels.items;
            if (i7 != 0) {
                int i8 = 56 / 0;
            }
        }
        return preferenceCenterChannels.copy(str2, preferenceCenterSelectAll2, l3, preferenceCenterModal2, list);
    }
}
