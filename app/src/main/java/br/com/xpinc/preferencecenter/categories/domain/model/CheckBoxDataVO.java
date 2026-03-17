package br.com.xpinc.preferencecenter.categories.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0003\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u000b"}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/domain/model/CheckBoxDataVO;", "", "", "isChecked", "", "icon", "<init>", "(ZI)V", "component1", "()Z", "component2", "()I", "copy", "(ZI)Lbr/com/xpinc/preferencecenter/categories/domain/model/CheckBoxDataVO;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Z", "I", "getIcon"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CheckBoxDataVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final int icon;
    private final boolean isChecked;

    public CheckBoxDataVO(boolean z, int i) {
        this.isChecked = z;
        this.icon = i;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.isChecked;
        int i2 = this.icon;
        StringBuilder sb = new StringBuilder("CheckBoxDataVO(isChecked=");
        sb.append(z);
        sb.append(", icon=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 67;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final boolean isChecked() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isChecked;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        ColorUtils = i2 % 128;
        int iM = (i2 % 2 != 0 ? UByte$$ExternalSyntheticBackport0.m(this.isChecked) << 38 : UByte$$ExternalSyntheticBackport0.m(this.isChecked) * 31) + this.icon;
        int i3 = ColorUtils + 33;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 50 / 0;
        }
        return iM;
    }

    public final int getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.icon;
        int i5 = i3 + 15;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 105;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckBoxDataVO)) {
            int i6 = i2 + 111;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        CheckBoxDataVO checkBoxDataVO = (CheckBoxDataVO) other;
        if (this.isChecked != checkBoxDataVO.isChecked) {
            return false;
        }
        if (this.icon == checkBoxDataVO.icon) {
            return true;
        }
        int i8 = i4 + 37;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final CheckBoxDataVO copy(boolean isChecked, int icon) {
        int i = 2 % 2;
        CheckBoxDataVO checkBoxDataVO = new CheckBoxDataVO(isChecked, icon);
        int i2 = ColorUtils + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return checkBoxDataVO;
        }
        throw null;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.icon;
        if (i3 == 0) {
            int i5 = 5 / 0;
        }
        return i4;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 99;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isChecked;
        int i5 = i2 + 103;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 79 / 0;
        }
        return z;
    }

    public static /* synthetic */ CheckBoxDataVO copy$default(CheckBoxDataVO checkBoxDataVO, boolean z, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            z = checkBoxDataVO.isChecked;
            int i4 = ColorUtils + 65;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        if ((i2 & 2) != 0) {
            i = checkBoxDataVO.icon;
            int i6 = ColorUtilsCompanion + 39;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 4 % 3;
            }
        }
        return checkBoxDataVO.copy(z, i);
    }
}
