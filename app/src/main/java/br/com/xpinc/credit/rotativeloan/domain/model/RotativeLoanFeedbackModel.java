package br.com.xpinc.credit.rotativeloan.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackModel;", "", "", "title", "description", "illustration", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getIllustration"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanFeedbackModel {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String description;
    private final String illustration;
    private final String title;

    public RotativeLoanFeedbackModel(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.title = str;
        this.description = str2;
        this.illustration = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.illustration;
        StringBuilder sb = new StringBuilder("RotativeLoanFeedbackModel(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", illustration=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 40 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.title.hashCode();
        return i3 != 0 ? (((iHashCode / 15) * this.description.hashCode()) >> 68) << this.illustration.hashCode() : (((iHashCode * 31) + this.description.hashCode()) * 31) + this.illustration.hashCode();
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        throw null;
    }

    public final String getIllustration() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.illustration;
        if (i3 == 0) {
            int i4 = 13 / 0;
        }
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.description;
        int i4 = i3 + 15;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof RotativeLoanFeedbackModel)) {
            return false;
        }
        RotativeLoanFeedbackModel rotativeLoanFeedbackModel = (RotativeLoanFeedbackModel) other;
        if (Intrinsics.areEqual(this.title, rotativeLoanFeedbackModel.title)) {
            if (!Intrinsics.areEqual(this.description, rotativeLoanFeedbackModel.description)) {
                return false;
            }
            if (Intrinsics.areEqual(this.illustration, rotativeLoanFeedbackModel.illustration)) {
                return true;
            }
            int i2 = FlutterError + 15;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        int i4 = FlutterError + 111;
        int i5 = i4 % 128;
        IsEnabledMessageCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 85;
        FlutterError = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final RotativeLoanFeedbackModel copy(String title, String description, String illustration) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(illustration, "");
        RotativeLoanFeedbackModel rotativeLoanFeedbackModel = new RotativeLoanFeedbackModel(title, description, illustration);
        int i2 = IsEnabledMessageCompanion + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanFeedbackModel;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 35;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.illustration;
        int i5 = i2 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.description;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 != 0) {
            int i4 = 10 / 0;
        }
        return str;
    }

    public static /* synthetic */ RotativeLoanFeedbackModel copy$default(RotativeLoanFeedbackModel rotativeLoanFeedbackModel, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 71;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            str = rotativeLoanFeedbackModel.title;
            int i5 = i4 + 25;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            str2 = rotativeLoanFeedbackModel.description;
        }
        if ((i & 4) != 0) {
            int i7 = FlutterError + 65;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            str3 = rotativeLoanFeedbackModel.illustration;
        }
        return rotativeLoanFeedbackModel.copy(str, str2, str3);
    }
}
