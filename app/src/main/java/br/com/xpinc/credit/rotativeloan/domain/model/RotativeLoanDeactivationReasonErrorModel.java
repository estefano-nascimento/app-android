package br.com.xpinc.credit.rotativeloan.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonErrorModel;", "", "", "title", "image", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonErrorModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getImage", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanDeactivationReasonErrorModel {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String description;
    private final String image;
    private final String title;

    public RotativeLoanDeactivationReasonErrorModel(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.title = str;
        this.image = str2;
        this.description = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.image;
        String str3 = this.description;
        StringBuilder sb = new StringBuilder("RotativeLoanDeactivationReasonErrorModel(title=");
        sb.append(str);
        sb.append(", image=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.title.hashCode() * 31) + this.image.hashCode()) * 31) + this.description.hashCode();
        int i4 = IsEnabledMessageCompanion + 109;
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
        int i2 = IsEnabledMessageCompanion + 107;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 23;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getImage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.image;
        int i5 = i2 + 41;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 37;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.description;
        int i4 = i2 + 21;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof RotativeLoanDeactivationReasonErrorModel)) {
            int i2 = IsEnabledMessageCompanion + 45;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 != 0;
        }
        RotativeLoanDeactivationReasonErrorModel rotativeLoanDeactivationReasonErrorModel = (RotativeLoanDeactivationReasonErrorModel) other;
        if (!Intrinsics.areEqual(this.title, rotativeLoanDeactivationReasonErrorModel.title)) {
            int i3 = IsEnabledMessage + 97;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.image, rotativeLoanDeactivationReasonErrorModel.image)) {
            int i5 = IsEnabledMessage + 111;
            IsEnabledMessageCompanion = i5 % 128;
            return i5 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.description, rotativeLoanDeactivationReasonErrorModel.description)) {
            return false;
        }
        int i6 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 63 / 0;
        }
        return true;
    }

    public final RotativeLoanDeactivationReasonErrorModel copy(String title, String image, String description) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(image, "");
        Intrinsics.checkNotNullParameter(description, "");
        RotativeLoanDeactivationReasonErrorModel rotativeLoanDeactivationReasonErrorModel = new RotativeLoanDeactivationReasonErrorModel(title, image, description);
        int i2 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 29 / 0;
        }
        return rotativeLoanDeactivationReasonErrorModel;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 11;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.description;
            int i4 = 94 / 0;
        } else {
            str = this.description;
        }
        int i5 = i2 + 69;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.image;
        int i5 = i2 + 119;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 != 0) {
            int i4 = 63 / 0;
        }
        return str;
    }

    public static /* synthetic */ RotativeLoanDeactivationReasonErrorModel copy$default(RotativeLoanDeactivationReasonErrorModel rotativeLoanDeactivationReasonErrorModel, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 59;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = rotativeLoanDeactivationReasonErrorModel.title;
        }
        if ((i & 2) != 0) {
            str2 = rotativeLoanDeactivationReasonErrorModel.image;
            int i5 = IsEnabledMessageCompanion + 37;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 4) != 0) {
            str3 = rotativeLoanDeactivationReasonErrorModel.description;
        }
        return rotativeLoanDeactivationReasonErrorModel.copy(str, str2, str3);
    }
}
