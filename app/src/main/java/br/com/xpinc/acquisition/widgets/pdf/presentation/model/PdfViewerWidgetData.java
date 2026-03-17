package br.com.xpinc.acquisition.widgets.pdf.presentation.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0012\u0010\fJ\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0007J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/widgets/pdf/presentation/model/PdfViewerWidgetData;", "Landroid/os/Parcelable;", "", "url", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/acquisition/widgets/pdf/presentation/model/PdfViewerWidgetData;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getUrl"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PdfViewerWidgetData implements Parcelable {
    public static final Parcelable.Creator<PdfViewerWidgetData> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String url;

    public PdfViewerWidgetData(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.url = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.url);
        int i4 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.url;
        StringBuilder sb = new StringBuilder("PdfViewerWidgetData(url=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            iHashCode = this.url.hashCode();
            int i3 = 56 / 0;
        } else {
            iHashCode = this.url.hashCode();
        }
        int i4 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getUrl() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.url;
            int i4 = 31 / 0;
        } else {
            str = this.url;
        }
        int i5 = i2 + 9;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PdfViewerWidgetData> {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PdfViewerWidgetData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 17;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            PdfViewerWidgetData[] pdfViewerWidgetDataArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i5 = ColorUtils + 75;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return pdfViewerWidgetDataArrIsEnabledMessageCompanion;
        }

        private static PdfViewerWidgetData[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 81;
            int i4 = i3 % 128;
            ColorUtils = i4;
            PdfViewerWidgetData[] pdfViewerWidgetDataArr = new PdfViewerWidgetData[i];
            if (i3 % 2 == 0) {
                int i5 = 19 / 0;
            }
            int i6 = i4 + 15;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 1 / 0;
            }
            return pdfViewerWidgetDataArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PdfViewerWidgetData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 37;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            PdfViewerWidgetData pdfViewerWidgetDataFlutterError = FlutterError(parcel);
            int i4 = ColorUtils + 113;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return pdfViewerWidgetDataFlutterError;
            }
            throw null;
        }

        private static PdfViewerWidgetData FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            PdfViewerWidgetData pdfViewerWidgetData = new PdfViewerWidgetData(parcel.readString());
            int i2 = ColorUtils + 21;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return pdfViewerWidgetData;
        }
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 71;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (other instanceof PdfViewerWidgetData) {
            return !(Intrinsics.areEqual(this.url, ((PdfViewerWidgetData) other).url) ^ true);
        }
        int i7 = i3 + 65;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 111;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 81 / 0;
        }
        return 0;
    }

    public final PdfViewerWidgetData copy(String url) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(url, "");
        PdfViewerWidgetData pdfViewerWidgetData = new PdfViewerWidgetData(url);
        int i2 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pdfViewerWidgetData;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.url;
        }
        throw null;
    }

    public static /* synthetic */ PdfViewerWidgetData copy$default(PdfViewerWidgetData pdfViewerWidgetData, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 91;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            str = pdfViewerWidgetData.url;
            int i5 = i4 + 55;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        return pdfViewerWidgetData.copy(str);
    }

    static {
        int i = ColorUtils + 39;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
