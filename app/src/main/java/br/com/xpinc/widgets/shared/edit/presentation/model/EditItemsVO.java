package br.com.xpinc.widgets.shared.edit.presentation.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/widgets/shared/edit/presentation/model/EditItemsVO;", "", "", "Lbr/com/xpinc/widgets/shared/edit/presentation/model/EditItemVO;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/widgets/shared/edit/presentation/model/EditItemsVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class EditItemsVO {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final List<EditItemVO> items;

    public EditItemsVO(@JsonProperty(FirebaseAnalytics.Param.ITEMS) List<EditItemVO> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.items = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ EditItemsVO(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 105;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            list = CollectionsKt.emptyList();
            int i4 = IsEnabledMessageCompanion + 1;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 2;
            }
        }
        this(list);
    }

    public final String toString() {
        int i = 2 % 2;
        List<EditItemVO> list = this.items;
        StringBuilder sb = new StringBuilder("EditItemsVO(items=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 32 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.items.hashCode();
        if (i3 != 0) {
            int i4 = 6 / 0;
        }
        return iHashCode;
    }

    public final List<EditItemVO> getItems() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<EditItemVO> list = this.items;
        int i5 = i3 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 42 / 0;
        }
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 33;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 90 / 0;
            }
            return true;
        }
        if (!(other instanceof EditItemsVO)) {
            return false;
        }
        if (Intrinsics.areEqual(this.items, ((EditItemsVO) other).items)) {
            int i4 = IsEnabledMessage + 15;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        int i6 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final EditItemsVO copy(@JsonProperty(FirebaseAnalytics.Param.ITEMS) List<EditItemVO> items) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(items, "");
        EditItemsVO editItemsVO = new EditItemsVO(items);
        int i2 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 42 / 0;
        }
        return editItemsVO;
    }

    public final List<EditItemVO> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        List<EditItemVO> list = this.items;
        int i4 = i3 + 105;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EditItemsVO copy$default(EditItemsVO editItemsVO, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 9;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            list = editItemsVO.items;
            int i6 = i4 + 117;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return editItemsVO.copy(list);
    }

    public EditItemsVO() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
