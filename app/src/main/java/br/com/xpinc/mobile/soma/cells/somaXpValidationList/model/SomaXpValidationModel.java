package br.com.xpinc.mobile.soma.cells.somaXpValidationList.model;

import br.com.xpinc.mobile.soma.cells.somaXpValidationList.SomaXpValidationItemType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000bR\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/somaXpValidationList/model/SomaXpValidationModel;", "", "Lbr/com/xpinc/mobile/soma/cells/somaXpValidationList/SomaXpValidationItemType;", "itemType", "", "message", "<init>", "(Lbr/com/xpinc/mobile/soma/cells/somaXpValidationList/SomaXpValidationItemType;Ljava/lang/String;)V", "component1", "()Lbr/com/xpinc/mobile/soma/cells/somaXpValidationList/SomaXpValidationItemType;", "component2", "()Ljava/lang/String;", "copy", "(Lbr/com/xpinc/mobile/soma/cells/somaXpValidationList/SomaXpValidationItemType;Ljava/lang/String;)Lbr/com/xpinc/mobile/soma/cells/somaXpValidationList/model/SomaXpValidationModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/mobile/soma/cells/somaXpValidationList/SomaXpValidationItemType;", "getItemType", "setItemType", "(Lbr/com/xpinc/mobile/soma/cells/somaXpValidationList/SomaXpValidationItemType;)V", "Ljava/lang/String;", "getMessage", "setMessage", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaXpValidationModel {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private SomaXpValidationItemType itemType;
    private String message;

    public SomaXpValidationModel(SomaXpValidationItemType somaXpValidationItemType, String str) {
        Intrinsics.checkNotNullParameter(somaXpValidationItemType, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.itemType = somaXpValidationItemType;
        this.message = str;
    }

    public final String toString() {
        int i = 2 % 2;
        SomaXpValidationItemType somaXpValidationItemType = this.itemType;
        String str = this.message;
        StringBuilder sb = new StringBuilder("SomaXpValidationModel(itemType=");
        sb.append(somaXpValidationItemType);
        sb.append(", message=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final void setMessage(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(str, "");
        this.message = str;
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setItemType(SomaXpValidationItemType somaXpValidationItemType) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpValidationItemType, "");
        this.itemType = somaXpValidationItemType;
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final int hashCode() {
        int i;
        String str;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 117;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int iHashCode = this.itemType.hashCode();
        if (i4 != 0) {
            i = iHashCode / 125;
            str = this.message;
        } else {
            i = iHashCode * 31;
            str = this.message;
        }
        return i + str.hashCode();
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.message;
        }
        throw null;
    }

    public final SomaXpValidationItemType getItemType() {
        SomaXpValidationItemType somaXpValidationItemType;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            somaXpValidationItemType = this.itemType;
            int i4 = 7 / 0;
        } else {
            somaXpValidationItemType = this.itemType;
        }
        int i5 = i3 + 39;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 0 / 0;
        }
        return somaXpValidationItemType;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 81;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 23;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof SomaXpValidationModel)) {
            int i7 = ColorUtilsCompanion + 23;
            IsEnabledMessage = i7 % 128;
            return i7 % 2 == 0;
        }
        SomaXpValidationModel somaXpValidationModel = (SomaXpValidationModel) other;
        if (this.itemType == somaXpValidationModel.itemType) {
            return Intrinsics.areEqual(this.message, somaXpValidationModel.message);
        }
        int i8 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final SomaXpValidationModel copy(SomaXpValidationItemType itemType, String message) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(itemType, "");
        Intrinsics.checkNotNullParameter(message, "");
        SomaXpValidationModel somaXpValidationModel = new SomaXpValidationModel(itemType, message);
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 30 / 0;
        }
        return somaXpValidationModel;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 29;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.message;
        int i5 = i2 + 71;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final SomaXpValidationItemType component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        SomaXpValidationItemType somaXpValidationItemType = this.itemType;
        int i5 = i3 + 59;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return somaXpValidationItemType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SomaXpValidationModel copy$default(SomaXpValidationModel somaXpValidationModel, SomaXpValidationItemType somaXpValidationItemType, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 43;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                SomaXpValidationItemType somaXpValidationItemType2 = somaXpValidationModel.itemType;
                throw null;
            }
            somaXpValidationItemType = somaXpValidationModel.itemType;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessage + 7;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                String str2 = somaXpValidationModel.message;
                throw null;
            }
            str = somaXpValidationModel.message;
        }
        return somaXpValidationModel.copy(somaXpValidationItemType, str);
    }
}
