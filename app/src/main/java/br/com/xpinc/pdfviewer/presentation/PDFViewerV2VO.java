package br.com.xpinc.pdfviewer.presentation;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\tJ\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000b"}, d2 = {"Lbr/com/xpinc/pdfviewer/presentation/PDFViewerV2VO;", "Landroid/os/Parcelable;", "", "buttonText", "Lbr/com/xpinc/pdfviewer/presentation/PDFViewerFinishFlowType;", "finishFlowType", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/pdfviewer/presentation/PDFViewerFinishFlowType;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/pdfviewer/presentation/PDFViewerFinishFlowType;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/pdfviewer/presentation/PDFViewerFinishFlowType;)Lbr/com/xpinc/pdfviewer/presentation/PDFViewerV2VO;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getButtonText", "Lbr/com/xpinc/pdfviewer/presentation/PDFViewerFinishFlowType;", "getFinishFlowType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PDFViewerV2VO implements Parcelable {
    public static final Parcelable.Creator<PDFViewerV2VO> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessage;
    private final String buttonText;
    private final PDFViewerFinishFlowType finishFlowType;

    public PDFViewerV2VO(String str, PDFViewerFinishFlowType pDFViewerFinishFlowType) {
        this.buttonText = str;
        this.finishFlowType = pDFViewerFinishFlowType;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PDFViewerV2VO(String str, PDFViewerFinishFlowType pDFViewerFinishFlowType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 41;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 3 / 4;
            } else {
                int i4 = 2 % 2;
            }
            str = null;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 113;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
            int i6 = 2 % 2;
            pDFViewerFinishFlowType = null;
        }
        this(str, pDFViewerFinishFlowType);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            dest.writeString(this.buttonText);
            obj.hashCode();
            throw null;
        }
        dest.writeString(this.buttonText);
        PDFViewerFinishFlowType pDFViewerFinishFlowType = this.finishFlowType;
        if (pDFViewerFinishFlowType != null) {
            dest.writeInt(1);
            dest.writeString(pDFViewerFinishFlowType.name());
            int i4 = ColorUtilsCompanion + 91;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        dest.writeInt(0);
        int i6 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.buttonText;
        PDFViewerFinishFlowType pDFViewerFinishFlowType = this.finishFlowType;
        StringBuilder sb = new StringBuilder("PDFViewerV2VO(buttonText=");
        sb.append(str);
        sb.append(", finishFlowType=");
        sb.append(pDFViewerFinishFlowType);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0 ? (str = this.buttonText) != null : (str = this.buttonText) != null) {
            iHashCode = str.hashCode();
            int i3 = IsEnabledMessage + 71;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            iHashCode = 0;
        }
        PDFViewerFinishFlowType pDFViewerFinishFlowType = this.finishFlowType;
        int iHashCode2 = (iHashCode * 31) + (pDFViewerFinishFlowType != null ? pDFViewerFinishFlowType.hashCode() : 0);
        int i5 = ColorUtilsCompanion + 91;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return iHashCode2;
    }

    public final PDFViewerFinishFlowType getFinishFlowType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 79;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        PDFViewerFinishFlowType pDFViewerFinishFlowType = this.finishFlowType;
        int i5 = i2 + 21;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return pDFViewerFinishFlowType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getButtonText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.buttonText;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            int i4 = i3 + 111;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return true;
            }
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof PDFViewerV2VO)) {
            int i5 = i3 + 33;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        PDFViewerV2VO pDFViewerV2VO = (PDFViewerV2VO) other;
        if (!Intrinsics.areEqual(this.buttonText, pDFViewerV2VO.buttonText)) {
            int i7 = ColorUtilsCompanion + 33;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (this.finishFlowType == pDFViewerV2VO.finishFlowType) {
            return true;
        }
        int i9 = ColorUtilsCompanion + 121;
        IsEnabledMessage = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 95;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PDFViewerV2VO> {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PDFViewerV2VO[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 55;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            PDFViewerV2VO[] pDFViewerV2VOArrFlutterError = FlutterError(i);
            int i5 = ColorUtilsCompanion + 87;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return pDFViewerV2VOArrFlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static PDFViewerV2VO[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 67;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            PDFViewerV2VO[] pDFViewerV2VOArr = new PDFViewerV2VO[i];
            int i6 = i3 + 39;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                return pDFViewerV2VOArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PDFViewerV2VO createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 87;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                ColorUtils(parcel);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            PDFViewerV2VO pDFViewerV2VOColorUtils = ColorUtils(parcel);
            int i3 = ColorUtilsCompanion + 103;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return pDFViewerV2VOColorUtils;
        }

        private static PDFViewerV2VO ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 75;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            PDFViewerV2VO pDFViewerV2VO = new PDFViewerV2VO(parcel.readString(), parcel.readInt() == 0 ? null : PDFViewerFinishFlowType.valueOf(parcel.readString()));
            int i4 = ColorUtils + 57;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return pDFViewerV2VO;
        }
    }

    public final PDFViewerV2VO copy(String buttonText, PDFViewerFinishFlowType finishFlowType) {
        int i = 2 % 2;
        PDFViewerV2VO pDFViewerV2VO = new PDFViewerV2VO(buttonText, finishFlowType);
        int i2 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pDFViewerV2VO;
    }

    public final PDFViewerFinishFlowType component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.finishFlowType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.buttonText;
        int i5 = i3 + 125;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ PDFViewerV2VO copy$default(PDFViewerV2VO pDFViewerV2VO, String str, PDFViewerFinishFlowType pDFViewerFinishFlowType, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = pDFViewerV2VO.buttonText;
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessage;
            int i4 = i3 + 95;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            PDFViewerFinishFlowType pDFViewerFinishFlowType2 = pDFViewerV2VO.finishFlowType;
            int i6 = i3 + 35;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            pDFViewerFinishFlowType = pDFViewerFinishFlowType2;
        }
        return pDFViewerV2VO.copy(str, pDFViewerFinishFlowType);
    }

    public PDFViewerV2VO() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    static {
        int i = ColorUtils + 119;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 22 / 0;
        }
    }
}
