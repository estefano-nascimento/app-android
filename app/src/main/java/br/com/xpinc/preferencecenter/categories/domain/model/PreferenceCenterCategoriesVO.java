package br.com.xpinc.preferencecenter.categories.domain.model;

import br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterModal;
import br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterSelectAll;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016JP\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b%\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b'\u0010\u0014R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b)\u0010\u0016"}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterCategoriesVO;", "", "", "screenTitle", "description", "Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterSelectAll;", "selectAll", "Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterModal;", "modal", "", "Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterCategory;", "categories", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterSelectAll;Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterModal;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterSelectAll;", "component4", "()Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterModal;", "component5", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterSelectAll;Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterModal;Ljava/util/List;)Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterCategoriesVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getScreenTitle", "getDescription", "Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterSelectAll;", "getSelectAll", "Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterModal;", "getModal", "Ljava/util/List;", "getCategories"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PreferenceCenterCategoriesVO {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final List<PreferenceCenterCategory> categories;
    private final String description;
    private final PreferenceCenterModal modal;
    private final String screenTitle;
    private final PreferenceCenterSelectAll selectAll;

    public PreferenceCenterCategoriesVO(String str, String str2, PreferenceCenterSelectAll preferenceCenterSelectAll, PreferenceCenterModal preferenceCenterModal, List<PreferenceCenterCategory> list) {
        Intrinsics.checkNotNullParameter(str, "");
        this.screenTitle = str;
        this.description = str2;
        this.selectAll = preferenceCenterSelectAll;
        this.modal = preferenceCenterModal;
        this.categories = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PreferenceCenterCategoriesVO(String str, String str2, PreferenceCenterSelectAll preferenceCenterSelectAll, PreferenceCenterModal preferenceCenterModal, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str3;
        PreferenceCenterModal preferenceCenterModal2;
        Object obj = null;
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage + 91;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            str3 = null;
        } else {
            str3 = str2;
        }
        PreferenceCenterSelectAll preferenceCenterSelectAll2 = (i & 4) != 0 ? null : preferenceCenterSelectAll;
        if ((i & 8) != 0) {
            int i4 = ColorUtilsCompanion + 81;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            preferenceCenterModal2 = null;
        } else {
            preferenceCenterModal2 = preferenceCenterModal;
        }
        this(str, str3, preferenceCenterSelectAll2, preferenceCenterModal2, (i & 16) != 0 ? null : list);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.screenTitle;
        String str2 = this.description;
        PreferenceCenterSelectAll preferenceCenterSelectAll = this.selectAll;
        PreferenceCenterModal preferenceCenterModal = this.modal;
        List<PreferenceCenterCategory> list = this.categories;
        StringBuilder sb = new StringBuilder("PreferenceCenterCategoriesVO(screenTitle=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", selectAll=");
        sb.append(preferenceCenterSelectAll);
        sb.append(", modal=");
        sb.append(preferenceCenterModal);
        sb.append(", categories=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iHashCode3 = this.screenTitle.hashCode();
        String str = this.description;
        if (str == null) {
            int i2 = IsEnabledMessage + 77;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        PreferenceCenterSelectAll preferenceCenterSelectAll = this.selectAll;
        int iHashCode4 = preferenceCenterSelectAll == null ? 0 : preferenceCenterSelectAll.hashCode();
        PreferenceCenterModal preferenceCenterModal = this.modal;
        if (preferenceCenterModal == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = preferenceCenterModal.hashCode();
            int i4 = ColorUtilsCompanion + 27;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        List<PreferenceCenterCategory> list = this.categories;
        return (((((((iHashCode3 * 31) + iHashCode) * 31) + iHashCode4) * 31) + iHashCode2) * 31) + (list != null ? list.hashCode() : 0);
    }

    public final PreferenceCenterSelectAll getSelectAll() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        PreferenceCenterSelectAll preferenceCenterSelectAll = this.selectAll;
        int i5 = i3 + 77;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return preferenceCenterSelectAll;
    }

    public final String getScreenTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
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
        int i2 = IsEnabledMessage + 81;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        PreferenceCenterModal preferenceCenterModal = this.modal;
        int i5 = i3 + 37;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return preferenceCenterModal;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 75;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.description;
        int i4 = i2 + 31;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final List<PreferenceCenterCategory> getCategories() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.categories;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreferenceCenterCategoriesVO)) {
            int i2 = IsEnabledMessage + 101;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        PreferenceCenterCategoriesVO preferenceCenterCategoriesVO = (PreferenceCenterCategoriesVO) other;
        if (!Intrinsics.areEqual(this.screenTitle, preferenceCenterCategoriesVO.screenTitle) || !Intrinsics.areEqual(this.description, preferenceCenterCategoriesVO.description)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.selectAll, preferenceCenterCategoriesVO.selectAll)) {
            int i4 = ColorUtilsCompanion + 7;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.modal, preferenceCenterCategoriesVO.modal)) {
            int i6 = ColorUtilsCompanion + 105;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.categories, preferenceCenterCategoriesVO.categories)) {
            return true;
        }
        int i8 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final PreferenceCenterCategoriesVO copy(String screenTitle, String description, PreferenceCenterSelectAll selectAll, PreferenceCenterModal modal, List<PreferenceCenterCategory> categories) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(screenTitle, "");
        PreferenceCenterCategoriesVO preferenceCenterCategoriesVO = new PreferenceCenterCategoriesVO(screenTitle, description, selectAll, modal, categories);
        int i2 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterCategoriesVO;
    }

    public final List<PreferenceCenterCategory> component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.categories;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PreferenceCenterModal component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.modal;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PreferenceCenterSelectAll component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        PreferenceCenterSelectAll preferenceCenterSelectAll = this.selectAll;
        int i5 = i3 + 67;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return preferenceCenterSelectAll;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 17;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 115;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.screenTitle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PreferenceCenterCategoriesVO copy$default(PreferenceCenterCategoriesVO preferenceCenterCategoriesVO, String str, String str2, PreferenceCenterSelectAll preferenceCenterSelectAll, PreferenceCenterModal preferenceCenterModal, List list, int i, Object obj) {
        String str3;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = preferenceCenterCategoriesVO.screenTitle;
        }
        String str4 = str;
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessage + 53;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                str3 = preferenceCenterCategoriesVO.description;
                int i4 = 70 / 0;
            } else {
                str3 = preferenceCenterCategoriesVO.description;
            }
            str2 = str3;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            preferenceCenterSelectAll = preferenceCenterCategoriesVO.selectAll;
        }
        PreferenceCenterSelectAll preferenceCenterSelectAll2 = preferenceCenterSelectAll;
        if ((i & 8) != 0) {
            int i5 = ColorUtilsCompanion;
            int i6 = i5 + 19;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                PreferenceCenterModal preferenceCenterModal2 = preferenceCenterCategoriesVO.modal;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            preferenceCenterModal = preferenceCenterCategoriesVO.modal;
            int i7 = i5 + 31;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
        PreferenceCenterModal preferenceCenterModal3 = preferenceCenterModal;
        if ((i & 16) != 0) {
            int i9 = ColorUtilsCompanion + 71;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            list = preferenceCenterCategoriesVO.categories;
            if (i10 == 0) {
                int i11 = 3 / 0;
            }
        }
        return preferenceCenterCategoriesVO.copy(str4, str5, preferenceCenterSelectAll2, preferenceCenterModal3, list);
    }
}
