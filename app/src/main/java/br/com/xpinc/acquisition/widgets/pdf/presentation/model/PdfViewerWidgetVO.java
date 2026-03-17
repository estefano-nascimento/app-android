package br.com.xpinc.acquisition.widgets.pdf.presentation.model;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u000e"}, d2 = {"Lbr/com/xpinc/acquisition/widgets/pdf/presentation/model/PdfViewerWidgetVO;", "", "", "pdfData", "<init>", "([B)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "component1", "()[B", "copy", "([B)Lbr/com/xpinc/acquisition/widgets/pdf/presentation/model/PdfViewerWidgetVO;", "", "toString", "()Ljava/lang/String;", "[B", "getPdfData"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PdfViewerWidgetVO {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final byte[] pdfData;

    public PdfViewerWidgetVO(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "");
        this.pdfData = bArr;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        int i3 = i2 % 128;
        FlutterError = i3;
        Class<?> cls = null;
        if (i2 % 2 != 0) {
            cls.hashCode();
            throw null;
        }
        if (this == other) {
            int i4 = i3 + 117;
            ColorUtilsCompanion = i4 % 128;
            return i4 % 2 != 0;
        }
        Class<?> cls2 = getClass();
        if (other != null) {
            int i5 = FlutterError + 43;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                cls = other.getClass();
                int i6 = 13 / 0;
            } else {
                cls = other.getClass();
            }
            int i7 = ColorUtilsCompanion + 51;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        }
        if (Intrinsics.areEqual(cls2, cls)) {
            Intrinsics.checkNotNull(other, "");
            return Arrays.equals(this.pdfData, ((PdfViewerWidgetVO) other).pdfData);
        }
        int i9 = ColorUtilsCompanion + 39;
        int i10 = i9 % 128;
        FlutterError = i10;
        boolean z = !(i9 % 2 == 0);
        int i11 = i10 + 89;
        ColorUtilsCompanion = i11 % 128;
        int i12 = i11 % 2;
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return Arrays.hashCode(this.pdfData);
        }
        Arrays.hashCode(this.pdfData);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String string = Arrays.toString(this.pdfData);
        StringBuilder sb = new StringBuilder("PdfViewerWidgetVO(pdfData=");
        sb.append(string);
        sb.append(")");
        String string2 = sb.toString();
        int i2 = FlutterError + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 56 / 0;
        }
        return string2;
    }

    public final byte[] getPdfData() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        byte[] bArr = this.pdfData;
        int i5 = i2 + 103;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bArr;
    }

    public final PdfViewerWidgetVO copy(byte[] pdfData) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pdfData, "");
        PdfViewerWidgetVO pdfViewerWidgetVO = new PdfViewerWidgetVO(pdfData);
        int i2 = FlutterError + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pdfViewerWidgetVO;
    }

    public final byte[] component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 55;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        byte[] bArr = this.pdfData;
        int i5 = i2 + 29;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bArr;
    }

    public static /* synthetic */ PdfViewerWidgetVO copy$default(PdfViewerWidgetVO pdfViewerWidgetVO, byte[] bArr, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 87;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if ((i & 1) != 0) {
            bArr = pdfViewerWidgetVO.pdfData;
        }
        PdfViewerWidgetVO pdfViewerWidgetVOCopy = pdfViewerWidgetVO.copy(bArr);
        int i5 = ColorUtilsCompanion + 99;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return pdfViewerWidgetVOCopy;
    }
}
