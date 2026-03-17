package br.com.xpinc.acquisition.widgets.pdf.data.exception;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/acquisition/widgets/pdf/data/exception/PdfViewerException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "p0", "<init>", "(I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "I", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PdfViewerException extends Exception {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    public PdfViewerException(int i) {
        this.IsEnabledMessage = i;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        int i = 2 % 2;
        int i2 = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("PdfViewerException(IsEnabledMessage=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 85 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.IsEnabledMessage;
        int i5 = i3 + 113;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 12 / 0;
        }
        return i4;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 49;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof PdfViewerException)) {
            int i6 = i4 + 109;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (this.IsEnabledMessage == ((PdfViewerException) p0).IsEnabledMessage) {
            return true;
        }
        int i8 = i2 + 103;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }
}
