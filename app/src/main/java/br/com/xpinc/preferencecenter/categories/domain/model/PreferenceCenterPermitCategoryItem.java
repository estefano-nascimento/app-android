package br.com.xpinc.preferencecenter.categories.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\tR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0005\u0010\u000b"}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterPermitCategoryItem;", "", "", "id", "", "isEnabled", "<init>", "(Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterPermitCategoryItem;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PreferenceCenterPermitCategoryItem {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String id;
    private final boolean isEnabled;

    public PreferenceCenterPermitCategoryItem(String str, boolean z) {
        this.id = str;
        this.isEnabled = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        boolean z = this.isEnabled;
        StringBuilder sb = new StringBuilder("PreferenceCenterPermitCategoryItem(id=");
        sb.append(str);
        sb.append(", isEnabled=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isEnabled;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.id;
        if (str == null) {
            int i5 = i3 + 79;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return (iHashCode * 31) + UByte$$ExternalSyntheticBackport0.m(this.isEnabled);
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 21;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 95;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreferenceCenterPermitCategoryItem)) {
            return false;
        }
        PreferenceCenterPermitCategoryItem preferenceCenterPermitCategoryItem = (PreferenceCenterPermitCategoryItem) other;
        if (!Intrinsics.areEqual(this.id, preferenceCenterPermitCategoryItem.id)) {
            int i4 = ColorUtilsCompanion + 45;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.isEnabled != preferenceCenterPermitCategoryItem.isEnabled) {
            int i6 = IsEnabledMessage + 41;
            ColorUtilsCompanion = i6 % 128;
            return i6 % 2 == 0;
        }
        int i7 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return true;
    }

    public final PreferenceCenterPermitCategoryItem copy(String id, boolean isEnabled) {
        int i = 2 % 2;
        PreferenceCenterPermitCategoryItem preferenceCenterPermitCategoryItem = new PreferenceCenterPermitCategoryItem(id, isEnabled);
        int i2 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return preferenceCenterPermitCategoryItem;
        }
        throw null;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.isEnabled;
        int i5 = i3 + 3;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.id;
        if (i3 == 0) {
            int i4 = 81 / 0;
        }
        return str;
    }

    public static /* synthetic */ PreferenceCenterPermitCategoryItem copy$default(PreferenceCenterPermitCategoryItem preferenceCenterPermitCategoryItem, String str, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 37;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                String str2 = preferenceCenterPermitCategoryItem.id;
                obj2.hashCode();
                throw null;
            }
            str = preferenceCenterPermitCategoryItem.id;
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtilsCompanion + 67;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                boolean z2 = preferenceCenterPermitCategoryItem.isEnabled;
                throw null;
            }
            z = preferenceCenterPermitCategoryItem.isEnabled;
        }
        PreferenceCenterPermitCategoryItem preferenceCenterPermitCategoryItemCopy = preferenceCenterPermitCategoryItem.copy(str, z);
        int i5 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return preferenceCenterPermitCategoryItemCopy;
    }
}
