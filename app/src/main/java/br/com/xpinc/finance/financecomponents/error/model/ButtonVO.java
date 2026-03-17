package br.com.xpinc.finance.financecomponents.error.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/error/model/ButtonVO;", "Landroid/os/Parcelable;", "Lbr/com/xpinc/finance/financecomponents/error/model/TextVO;", "textVO", "Lbr/com/xpinc/finance/financecomponents/error/model/ButtonType;", "type", "<init>", "(Lbr/com/xpinc/finance/financecomponents/error/model/TextVO;Lbr/com/xpinc/finance/financecomponents/error/model/ButtonType;)V", "component1", "()Lbr/com/xpinc/finance/financecomponents/error/model/TextVO;", "component2", "()Lbr/com/xpinc/finance/financecomponents/error/model/ButtonType;", "copy", "(Lbr/com/xpinc/finance/financecomponents/error/model/TextVO;Lbr/com/xpinc/finance/financecomponents/error/model/ButtonType;)Lbr/com/xpinc/finance/financecomponents/error/model/ButtonVO;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lbr/com/xpinc/finance/financecomponents/error/model/TextVO;", "getTextVO", "Lbr/com/xpinc/finance/financecomponents/error/model/ButtonType;", "getType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ButtonVO implements Parcelable {
    public static final Parcelable.Creator<ButtonVO> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final TextVO textVO;
    private final ButtonType type;

    public ButtonVO(TextVO textVO, ButtonType buttonType) {
        Intrinsics.checkNotNullParameter(textVO, "");
        Intrinsics.checkNotNullParameter(buttonType, "");
        this.textVO = textVO;
        this.type = buttonType;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            dest.writeParcelable(this.textVO, flags);
            dest.writeString(this.type.name());
            throw null;
        }
        dest.writeParcelable(this.textVO, flags);
        dest.writeString(this.type.name());
        int i4 = ColorUtils + 111;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 73 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        TextVO textVO = this.textVO;
        ButtonType buttonType = this.type;
        StringBuilder sb = new StringBuilder("ButtonVO(textVO=");
        sb.append(textVO);
        sb.append(", type=");
        sb.append(buttonType);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.textVO.hashCode();
        return i3 == 0 ? (iHashCode - 4) >>> this.type.hashCode() : (iHashCode * 31) + this.type.hashCode();
    }

    public final ButtonType getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 89;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ButtonType buttonType = this.type;
        int i5 = i2 + 73;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return buttonType;
    }

    public final TextVO getTextVO() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 89;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        TextVO textVO = this.textVO;
        int i5 = i2 + 3;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return textVO;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.finance.financecomponents.error.model.ButtonVO) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r2 = r2 + 69;
        br.com.xpinc.finance.financecomponents.error.model.ButtonVO.IsEnabledMessage = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xpinc.finance.financecomponents.error.model.ButtonVO) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.textVO, r6.textVO) == true) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        r6 = br.com.xpinc.finance.financecomponents.error.model.ButtonVO.ColorUtils + 101;
        br.com.xpinc.finance.financecomponents.error.model.ButtonVO.IsEnabledMessage = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if ((r6 % 2) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        r6 = null;
        r6.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        if (r5.type == r6.type) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        r6 = br.com.xpinc.finance.financecomponents.error.model.ButtonVO.ColorUtils + 67;
        br.com.xpinc.finance.financecomponents.error.model.ButtonVO.IsEnabledMessage = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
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
            int r1 = br.com.xpinc.finance.financecomponents.error.model.ButtonVO.IsEnabledMessage
            int r1 = r1 + 43
            int r2 = r1 % 128
            br.com.xpinc.finance.financecomponents.error.model.ButtonVO.ColorUtils = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L16
            r1 = 15
            int r1 = r1 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.finance.financecomponents.error.model.ButtonVO
            if (r1 != 0) goto L25
            int r2 = r2 + 69
            int r6 = r2 % 128
            br.com.xpinc.finance.financecomponents.error.model.ButtonVO.IsEnabledMessage = r6
            int r2 = r2 % r0
            return r4
        L25:
            br.com.xpinc.finance.financecomponents.error.model.ButtonVO r6 = (br.com.xpinc.finance.financecomponents.error.model.ButtonVO) r6
            br.com.xpinc.finance.financecomponents.error.model.TextVO r1 = r5.textVO
            br.com.xpinc.finance.financecomponents.error.model.TextVO r2 = r6.textVO
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == r3) goto L42
            int r6 = br.com.xpinc.finance.financecomponents.error.model.ButtonVO.ColorUtils
            int r6 = r6 + 101
            int r1 = r6 % 128
            br.com.xpinc.finance.financecomponents.error.model.ButtonVO.IsEnabledMessage = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L3d
            return r4
        L3d:
            r6 = 0
            r6.hashCode()
            throw r6
        L42:
            br.com.xpinc.finance.financecomponents.error.model.ButtonType r1 = r5.type
            br.com.xpinc.finance.financecomponents.error.model.ButtonType r6 = r6.type
            if (r1 == r6) goto L52
            int r6 = br.com.xpinc.finance.financecomponents.error.model.ButtonVO.ColorUtils
            int r6 = r6 + 67
            int r1 = r6 % 128
            br.com.xpinc.finance.financecomponents.error.model.ButtonVO.IsEnabledMessage = r1
            int r6 = r6 % r0
            return r4
        L52:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.error.model.ButtonVO.equals(java.lang.Object):boolean");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ButtonVO> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ButtonVO[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 43;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            ButtonVO[] buttonVOArrFlutterError = FlutterError(i);
            if (i4 != 0) {
                int i5 = 67 / 0;
            }
            int i6 = ColorUtils + 59;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 92 / 0;
            }
            return buttonVOArrFlutterError;
        }

        private static ButtonVO[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 115;
            ColorUtils = i3 % 128;
            ButtonVO[] buttonVOArr = new ButtonVO[i];
            if (i3 % 2 == 0) {
                int i4 = 67 / 0;
            }
            return buttonVOArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ButtonVO createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 3;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            ButtonVO buttonVOColorUtils = ColorUtils(parcel);
            int i4 = IsEnabledMessageCompanion + 89;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return buttonVOColorUtils;
        }

        private static ButtonVO ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            ButtonVO buttonVO = new ButtonVO((TextVO) parcel.readParcelable(ButtonVO.class.getClassLoader()), ButtonType.valueOf(parcel.readString()));
            int i2 = ColorUtils + 3;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return buttonVO;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 121;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 61;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final ButtonVO copy(TextVO textVO, ButtonType type) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(textVO, "");
        Intrinsics.checkNotNullParameter(type, "");
        ButtonVO buttonVO = new ButtonVO(textVO, type);
        int i2 = ColorUtils + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return buttonVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ButtonType component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        ButtonType buttonType = this.type;
        int i5 = i3 + 103;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return buttonType;
    }

    public final TextVO component1() {
        TextVO textVO;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            textVO = this.textVO;
            int i4 = 91 / 0;
        } else {
            textVO = this.textVO;
        }
        int i5 = i2 + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return textVO;
    }

    public static /* synthetic */ ButtonVO copy$default(ButtonVO buttonVO, TextVO textVO, ButtonType buttonType, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 9;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 123;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            textVO = buttonVO.textVO;
        }
        if ((i & 2) != 0) {
            buttonType = buttonVO.type;
            int i8 = ColorUtils + 11;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
        }
        return buttonVO.copy(textVO, buttonType);
    }

    static {
        int i = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
