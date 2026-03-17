package br.com.xp.productoperations.acquisition.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u000bJ\u001a\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000bJ\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\rJ\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010\u000f"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/model/ModalityValidation;", "Landroid/os/Parcelable;", "", "id", "", "title", "", "selected", "<init>", "(ILjava/lang/String;Z)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()Z", "copy", "(ILjava/lang/String;Z)Lbr/com/xp/productoperations/acquisition/domain/model/ModalityValidation;", "describeContents", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getId", "Ljava/lang/String;", "getTitle", "Z", "getSelected"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ModalityValidation implements Parcelable {
    public static final Parcelable.Creator<ModalityValidation> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private final int id;
    private final boolean selected;
    private final String title;

    public ModalityValidation(int i, String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        this.id = i;
        this.title = str;
        this.selected = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeInt(this.id);
        dest.writeString(this.title);
        dest.writeInt(this.selected ? 1 : 0);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.id;
        String str = this.title;
        boolean z = this.selected;
        StringBuilder sb = new StringBuilder("ModalityValidation(id=");
        sb.append(i2);
        sb.append(", title=");
        sb.append(str);
        sb.append(", selected=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 75;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.id * 31) + this.title.hashCode()) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.selected);
        int i4 = ColorUtils + 13;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 19 / 0;
        }
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 91;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean getSelected() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        boolean z = this.selected;
        int i4 = i2 + 115;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 60 / 0;
        }
        return z;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.id;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 95;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i2 + 51;
            IsEnabledMessage = i6 % 128;
            return i6 % 2 != 0;
        }
        if (!(other instanceof ModalityValidation)) {
            return false;
        }
        ModalityValidation modalityValidation = (ModalityValidation) other;
        if (this.id == modalityValidation.id) {
            return Intrinsics.areEqual(this.title, modalityValidation.title) && this.selected == modalityValidation.selected;
        }
        int i7 = i4 + 89;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        int i9 = i4 + 37;
        ColorUtils = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 55;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 7;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ModalityValidation> {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ModalityValidation[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 67;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return IsEnabledMessage(i);
            }
            IsEnabledMessage(i);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static ModalityValidation[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 111;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            ModalityValidation[] modalityValidationArr = new ModalityValidation[i];
            int i6 = i3 + 37;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                return modalityValidationArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ModalityValidation createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 93;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return ColorUtilsCompanion(parcel);
            }
            ColorUtilsCompanion(parcel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0034 A[PHI: r1 r2
          0x0034: PHI (r1v5 int) = (r1v4 int), (r1v10 int) binds: [B:8:0x0032, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
          0x0034: PHI (r2v3 java.lang.String) = (r2v2 java.lang.String), (r2v6 java.lang.String) binds: [B:8:0x0032, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static br.com.xp.productoperations.acquisition.domain.model.ModalityValidation ColorUtilsCompanion(android.os.Parcel r5) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xp.productoperations.acquisition.domain.model.ModalityValidation.Creator.IsEnabledMessageCompanion
                int r1 = r1 + 95
                int r2 = r1 % 128
                br.com.xp.productoperations.acquisition.domain.model.ModalityValidation.Creator.FlutterError = r2
                int r1 = r1 % r0
                java.lang.String r2 = ""
                r3 = 0
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
                if (r1 == 0) goto L26
                int r1 = r5.readInt()
                java.lang.String r2 = r5.readString()
                int r5 = r5.readInt()
                r4 = 70
                int r4 = r4 / r3
                if (r5 == 0) goto L41
                goto L34
            L26:
                int r1 = r5.readInt()
                java.lang.String r2 = r5.readString()
                int r5 = r5.readInt()
                if (r5 == 0) goto L41
            L34:
                int r5 = br.com.xp.productoperations.acquisition.domain.model.ModalityValidation.Creator.FlutterError
                int r5 = r5 + 39
                int r4 = r5 % 128
                br.com.xp.productoperations.acquisition.domain.model.ModalityValidation.Creator.IsEnabledMessageCompanion = r4
                int r5 = r5 % r0
                if (r5 != 0) goto L40
                goto L41
            L40:
                r3 = 1
            L41:
                br.com.xp.productoperations.acquisition.domain.model.ModalityValidation r5 = new br.com.xp.productoperations.acquisition.domain.model.ModalityValidation
                r5.<init>(r1, r2, r3)
                int r1 = br.com.xp.productoperations.acquisition.domain.model.ModalityValidation.Creator.IsEnabledMessageCompanion
                int r1 = r1 + 3
                int r2 = r1 % 128
                br.com.xp.productoperations.acquisition.domain.model.ModalityValidation.Creator.FlutterError = r2
                int r1 = r1 % r0
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.domain.model.ModalityValidation.Creator.ColorUtilsCompanion(android.os.Parcel):br.com.xp.productoperations.acquisition.domain.model.ModalityValidation");
        }
    }

    public final ModalityValidation copy(int id, String title, boolean selected) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        ModalityValidation modalityValidation = new ModalityValidation(id, title, selected);
        int i2 = IsEnabledMessage + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return modalityValidation;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.selected;
        int i5 = i3 + 59;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 77;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 115;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.id;
        int i5 = i3 + 51;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ModalityValidation copy$default(ModalityValidation modalityValidation, int i, String str, boolean z, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            i = modalityValidation.id;
        }
        Object obj2 = null;
        if ((i2 & 2) != 0) {
            int i4 = ColorUtils + 83;
            int i5 = i4 % 128;
            IsEnabledMessage = i5;
            if (i4 % 2 == 0) {
                String str2 = modalityValidation.title;
                throw null;
            }
            str = modalityValidation.title;
            int i6 = i5 + 55;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i2 & 4) != 0) {
            int i8 = ColorUtils + 51;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                boolean z2 = modalityValidation.selected;
                obj2.hashCode();
                throw null;
            }
            z = modalityValidation.selected;
        }
        ModalityValidation modalityValidationCopy = modalityValidation.copy(i, str, z);
        int i9 = ColorUtils + 67;
        IsEnabledMessage = i9 % 128;
        int i10 = i9 % 2;
        return modalityValidationCopy;
    }

    static {
        int i = FlutterError + 107;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
