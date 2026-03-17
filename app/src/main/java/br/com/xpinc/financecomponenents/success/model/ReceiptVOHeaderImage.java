package br.com.xpinc.financecomponenents.success.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0012\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ(\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u000b"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOHeaderImage;", "Landroid/os/Parcelable;", "", "drawableRes", "tintColorRes", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOHeaderImage$Builder;", "builder", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOHeaderImage$Builder;)V", "component1", "()Ljava/lang/Integer;", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOHeaderImage;", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/Integer;", "getDrawableRes", "getTintColorRes", "Builder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ReceiptVOHeaderImage implements Parcelable {
    public static final Parcelable.Creator<ReceiptVOHeaderImage> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Integer drawableRes;
    private final Integer tintColorRes;

    public ReceiptVOHeaderImage(Integer num, Integer num2) {
        this.drawableRes = num;
        this.tintColorRes = num2;
    }

    private ReceiptVOHeaderImage(Builder builder) {
        this(builder.getDrawableRes(), builder.getTintColorRes());
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\r"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOHeaderImage$Builder;", "", "<init>", "()V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOHeaderImage;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOHeaderImage;", "", "drawableRes", "Ljava/lang/Integer;", "getDrawableRes", "()Ljava/lang/Integer;", "setDrawableRes", "(Ljava/lang/Integer;)V", "tintColorRes", "getTintColorRes", "setTintColorRes"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;
        private Integer drawableRes;
        private Integer tintColorRes;

        public final ReceiptVOHeaderImage build() {
            int i = 2 % 2;
            ReceiptVOHeaderImage receiptVOHeaderImage = new ReceiptVOHeaderImage(this, (DefaultConstructorMarker) null);
            int i2 = IsEnabledMessageCompanion + 113;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return receiptVOHeaderImage;
        }

        public final void setTintColorRes(Integer num) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 29;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            this.tintColorRes = num;
            int i5 = i2 + 121;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 7 / 0;
            }
        }

        public final void setDrawableRes(Integer num) {
            int i = 2 % 2;
            int i2 = FlutterError + 51;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            this.drawableRes = num;
            int i5 = i3 + 25;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 89 / 0;
            }
        }

        public final Integer getTintColorRes() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 121;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            Integer num = this.tintColorRes;
            int i4 = i2 + 39;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return num;
        }

        public final Integer getDrawableRes() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 31;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            Integer num = this.drawableRes;
            int i5 = i2 + 55;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return num;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        Integer num = this.drawableRes;
        if (num == null) {
            dest.writeInt(0);
            int i4 = IsEnabledMessageCompanion + 57;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.tintColorRes;
        if (num2 != null) {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        } else {
            int i6 = IsEnabledMessageCompanion + 83;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            dest.writeInt(0);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        Integer num = this.drawableRes;
        Integer num2 = this.tintColorRes;
        StringBuilder sb = new StringBuilder("ReceiptVOHeaderImage(drawableRes=");
        sb.append(num);
        sb.append(", tintColorRes=");
        sb.append(num2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 51 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer num = this.drawableRes;
        int iHashCode = num == null ? 0 : num.hashCode();
        Integer num2 = this.tintColorRes;
        int iHashCode2 = (iHashCode * 31) + (num2 != null ? num2.hashCode() : 0);
        int i4 = FlutterError + 17;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer getTintColorRes() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.tintColorRes;
        int i5 = i3 + 41;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Integer getDrawableRes() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.drawableRes;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if ((!(r6 instanceof br.com.xpinc.financecomponenents.success.model.ReceiptVOHeaderImage)) == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r6 = r2 + 31;
        br.com.xpinc.financecomponenents.success.model.ReceiptVOHeaderImage.IsEnabledMessageCompanion = r6 % 128;
        r6 = r6 % 2;
        r2 = r2 + 109;
        br.com.xpinc.financecomponenents.success.model.ReceiptVOHeaderImage.IsEnabledMessageCompanion = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        r6 = (br.com.xpinc.financecomponenents.success.model.ReceiptVOHeaderImage) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.drawableRes, r6.drawableRes)) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        r6 = br.com.xpinc.financecomponenents.success.model.ReceiptVOHeaderImage.FlutterError + 121;
        br.com.xpinc.financecomponenents.success.model.ReceiptVOHeaderImage.IsEnabledMessageCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.tintColorRes, r6.tintColorRes) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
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
            int r1 = br.com.xpinc.financecomponenents.success.model.ReceiptVOHeaderImage.IsEnabledMessageCompanion
            int r1 = r1 + 123
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.success.model.ReceiptVOHeaderImage.FlutterError = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L16
            r1 = 64
            int r1 = r1 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.financecomponenents.success.model.ReceiptVOHeaderImage
            r1 = r1 ^ r3
            if (r1 == 0) goto L2d
            int r6 = r2 + 31
            int r1 = r6 % 128
            br.com.xpinc.financecomponenents.success.model.ReceiptVOHeaderImage.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            int r2 = r2 + 109
            int r6 = r2 % 128
            br.com.xpinc.financecomponenents.success.model.ReceiptVOHeaderImage.IsEnabledMessageCompanion = r6
            int r2 = r2 % r0
            return r4
        L2d:
            br.com.xpinc.financecomponenents.success.model.ReceiptVOHeaderImage r6 = (br.com.xpinc.financecomponenents.success.model.ReceiptVOHeaderImage) r6
            java.lang.Integer r1 = r5.drawableRes
            java.lang.Integer r2 = r6.drawableRes
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r1 = r1 ^ r3
            if (r1 == 0) goto L44
            int r6 = br.com.xpinc.financecomponenents.success.model.ReceiptVOHeaderImage.FlutterError
            int r6 = r6 + 121
            int r1 = r6 % 128
            br.com.xpinc.financecomponenents.success.model.ReceiptVOHeaderImage.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            return r4
        L44:
            java.lang.Integer r0 = r5.tintColorRes
            java.lang.Integer r6 = r6.tintColorRes
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto L4f
            return r4
        L4f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.success.model.ReceiptVOHeaderImage.equals(java.lang.Object):boolean");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ReceiptVOHeaderImage> {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ReceiptVOHeaderImage[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 9;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            ReceiptVOHeaderImage[] receiptVOHeaderImageArrIsEnabledMessage = IsEnabledMessage(i);
            if (i4 != 0) {
                int i5 = 74 / 0;
            }
            return receiptVOHeaderImageArrIsEnabledMessage;
        }

        private static ReceiptVOHeaderImage[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 41;
            FlutterError = i4 % 128;
            Object obj = null;
            ReceiptVOHeaderImage[] receiptVOHeaderImageArr = new ReceiptVOHeaderImage[i];
            if (i4 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i5 = i3 + 19;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return receiptVOHeaderImageArr;
            }
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ReceiptVOHeaderImage createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 85;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            ReceiptVOHeaderImage receiptVOHeaderImageIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            int i4 = IsEnabledMessageCompanion + 55;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return receiptVOHeaderImageIsEnabledMessageCompanion;
        }

        private static ReceiptVOHeaderImage IsEnabledMessageCompanion(Parcel parcel) {
            Integer numValueOf;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 47;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            if (parcel.readInt() == 0) {
                int i4 = FlutterError + 43;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 37 / 0;
                }
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new ReceiptVOHeaderImage(numValueOf, parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }
    }

    public final ReceiptVOHeaderImage copy(Integer drawableRes, Integer tintColorRes) {
        int i = 2 % 2;
        ReceiptVOHeaderImage receiptVOHeaderImage = new ReceiptVOHeaderImage(drawableRes, tintColorRes);
        int i2 = FlutterError + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return receiptVOHeaderImage;
    }

    public final Integer component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 25;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.tintColorRes;
        int i5 = i2 + 83;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        throw null;
    }

    public final Integer component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.drawableRes;
        int i5 = i3 + 91;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public static /* synthetic */ ReceiptVOHeaderImage copy$default(ReceiptVOHeaderImage receiptVOHeaderImage, Integer num, Integer num2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 47;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            int i5 = i3 + 59;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                Integer num3 = receiptVOHeaderImage.drawableRes;
                throw null;
            }
            num = receiptVOHeaderImage.drawableRes;
        }
        if ((i & 2) != 0) {
            num2 = receiptVOHeaderImage.tintColorRes;
            int i6 = FlutterError + 9;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return receiptVOHeaderImage.copy(num, num2);
    }

    public /* synthetic */ ReceiptVOHeaderImage(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    static {
        int i = ColorUtilsCompanion + 79;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            int i2 = 28 / 0;
        }
    }
}
