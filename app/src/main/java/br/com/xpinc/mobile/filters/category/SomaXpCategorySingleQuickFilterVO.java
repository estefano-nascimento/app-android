package br.com.xpinc.mobile.filters.category;

import android.os.Parcel;
import android.os.Parcelable;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0014J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000bJ\u001d\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0012¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b$\u0010\u000bR\"\u0010\u0007\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010%\u001a\u0004\b\u0007\u0010\u000f\"\u0004\b&\u0010'"}, d2 = {"Lbr/com/xpinc/mobile/filters/category/SomaXpCategorySingleQuickFilterVO;", "Landroid/os/Parcelable;", "", Constants.KEY, "label", "value", "", "isSelected", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/mobile/filters/category/SomaXpCategorySingleQuickFilterVO;", "", "describeContents", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getKey", "getLabel", "getValue", "Z", "setSelected", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaXpCategorySingleQuickFilterVO implements Parcelable {
    public static final Parcelable.Creator<SomaXpCategorySingleQuickFilterVO> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessage;
    private boolean isSelected;
    private final String key;
    private final String label;
    private final String value;

    public SomaXpCategorySingleQuickFilterVO(String str, String str2, String str3, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.key = str;
        this.label = str2;
        this.value = str3;
        this.isSelected = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpCategorySingleQuickFilterVO(String str, String str2, String str3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 8) != 0) {
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 83;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 79;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 4 % 4;
            } else {
                int i7 = 2 % 2;
            }
            z = false;
        }
        this(str, str2, str3, z);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        String str = this.key;
        if (i3 == 0) {
            dest.writeString(str);
            dest.writeString(this.label);
            dest.writeString(this.value);
            dest.writeInt(this.isSelected ? 1 : 0);
            return;
        }
        dest.writeString(str);
        dest.writeString(this.label);
        dest.writeString(this.value);
        dest.writeInt(this.isSelected ? 1 : 0);
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.key;
        String str2 = this.label;
        String str3 = this.value;
        boolean z = this.isSelected;
        StringBuilder sb = new StringBuilder("SomaXpCategorySingleQuickFilterVO(key=");
        sb.append(str);
        sb.append(", label=");
        sb.append(str2);
        sb.append(", value=");
        sb.append(str3);
        sb.append(", isSelected=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setSelected(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.isSelected = z;
        int i5 = i3 + 121;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isSelected() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isSelected;
        if (i3 != 0) {
            int i4 = 62 / 0;
        }
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.key.hashCode() * 31) + this.label.hashCode()) * 31) + this.value.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isSelected);
        int i4 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 31;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.label;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getKey() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 3;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.key;
        int i5 = i2 + 107;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 81 / 0;
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        if ((r6 instanceof br.com.xpinc.mobile.filters.category.SomaXpCategorySingleQuickFilterVO) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
    
        r6 = (br.com.xpinc.mobile.filters.category.SomaXpCategorySingleQuickFilterVO) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.key, r6.key) == true) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.label, r6.label)) == true) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.value, r6.value) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
    
        if (r5.isSelected == r6.isSelected) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0056, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r6 = r2 + 99;
        br.com.xpinc.mobile.filters.category.SomaXpCategorySingleQuickFilterVO.IsEnabledMessage = r6 % 128;
        r6 = r6 % 2;
        r2 = r2 + 121;
        br.com.xpinc.mobile.filters.category.SomaXpCategorySingleQuickFilterVO.IsEnabledMessage = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.filters.category.SomaXpCategorySingleQuickFilterVO.IsEnabledMessage
            int r1 = r1 + 65
            int r2 = r1 % 128
            br.com.xpinc.mobile.filters.category.SomaXpCategorySingleQuickFilterVO.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L16
            r1 = 44
            int r1 = r1 / r4
            if (r5 != r6) goto L27
            goto L18
        L16:
            if (r5 != r6) goto L27
        L18:
            int r6 = r2 + 99
            int r1 = r6 % 128
            br.com.xpinc.mobile.filters.category.SomaXpCategorySingleQuickFilterVO.IsEnabledMessage = r1
            int r6 = r6 % r0
            int r2 = r2 + 121
            int r6 = r2 % 128
            br.com.xpinc.mobile.filters.category.SomaXpCategorySingleQuickFilterVO.IsEnabledMessage = r6
            int r2 = r2 % r0
            return r3
        L27:
            boolean r0 = r6 instanceof br.com.xpinc.mobile.filters.category.SomaXpCategorySingleQuickFilterVO
            if (r0 == 0) goto L56
            br.com.xpinc.mobile.filters.category.SomaXpCategorySingleQuickFilterVO r6 = (br.com.xpinc.mobile.filters.category.SomaXpCategorySingleQuickFilterVO) r6
            java.lang.String r0 = r5.key
            java.lang.String r1 = r6.key
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == r3) goto L38
            return r4
        L38:
            java.lang.String r0 = r5.label
            java.lang.String r1 = r6.label
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r0 = r0 ^ r3
            if (r0 == r3) goto L56
            java.lang.String r0 = r5.value
            java.lang.String r1 = r6.value
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L4e
            return r4
        L4e:
            boolean r0 = r5.isSelected
            boolean r6 = r6.isSelected
            if (r0 == r6) goto L55
            return r4
        L55:
            return r3
        L56:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.SomaXpCategorySingleQuickFilterVO.equals(java.lang.Object):boolean");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    public final SomaXpCategorySingleQuickFilterVO copy(String key, String label, String value, boolean isSelected) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(key, "");
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(value, "");
        SomaXpCategorySingleQuickFilterVO somaXpCategorySingleQuickFilterVO = new SomaXpCategorySingleQuickFilterVO(key, label, value, isSelected);
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return somaXpCategorySingleQuickFilterVO;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SomaXpCategorySingleQuickFilterVO> {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SomaXpCategorySingleQuickFilterVO[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 35;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            SomaXpCategorySingleQuickFilterVO[] somaXpCategorySingleQuickFilterVOArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = ColorUtilsCompanion + 89;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return somaXpCategorySingleQuickFilterVOArrIsEnabledMessage;
        }

        private static SomaXpCategorySingleQuickFilterVO[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 77;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            SomaXpCategorySingleQuickFilterVO[] somaXpCategorySingleQuickFilterVOArr = new SomaXpCategorySingleQuickFilterVO[i];
            int i6 = i4 + 101;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                return somaXpCategorySingleQuickFilterVOArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SomaXpCategorySingleQuickFilterVO createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 27;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            SomaXpCategorySingleQuickFilterVO somaXpCategorySingleQuickFilterVOColorUtilsCompanion = ColorUtilsCompanion(parcel);
            int i4 = FlutterError + 115;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return somaXpCategorySingleQuickFilterVOColorUtilsCompanion;
            }
            throw null;
        }

        private static SomaXpCategorySingleQuickFilterVO ColorUtilsCompanion(Parcel parcel) {
            boolean z;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                int i2 = FlutterError + 99;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                z = true;
            } else {
                int i4 = FlutterError + 95;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 3 % 5;
                }
                z = false;
            }
            return new SomaXpCategorySingleQuickFilterVO(string, string2, string3, z);
        }
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isSelected;
        if (i3 != 0) {
            int i4 = 70 / 0;
        }
        return z;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.value;
        int i4 = i3 + 85;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 99;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 45;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.key;
        int i5 = i3 + 55;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ SomaXpCategorySingleQuickFilterVO copy$default(SomaXpCategorySingleQuickFilterVO somaXpCategorySingleQuickFilterVO, String str, String str2, String str3, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 71;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = somaXpCategorySingleQuickFilterVO.key;
        }
        if ((i & 2) != 0) {
            str2 = somaXpCategorySingleQuickFilterVO.label;
        }
        if ((i & 4) != 0) {
            str3 = somaXpCategorySingleQuickFilterVO.value;
        }
        if ((i & 8) != 0) {
            int i5 = i3 + 61;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            z = somaXpCategorySingleQuickFilterVO.isSelected;
        }
        SomaXpCategorySingleQuickFilterVO somaXpCategorySingleQuickFilterVOCopy = somaXpCategorySingleQuickFilterVO.copy(str, str2, str3, z);
        int i7 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return somaXpCategorySingleQuickFilterVOCopy;
    }

    static {
        int i = FlutterError + 67;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
