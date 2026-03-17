package br.com.xpinc.mobile.commons.extensions.model;

import android.graphics.Bitmap;
import br.com.xpinc.financecomponenents.success.model.ListViewHelper;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b \u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/commons/extensions/model/BitmapConfig;", "", "Landroid/graphics/Bitmap$CompressFormat;", "compressFormat", "", "compressQuality", "", "fileName", "fileType", "<init>", "(Landroid/graphics/Bitmap$CompressFormat;ILjava/lang/String;Ljava/lang/String;)V", "component1", "()Landroid/graphics/Bitmap$CompressFormat;", "component2", "()I", "component3", "()Ljava/lang/String;", "component4", "copy", "(Landroid/graphics/Bitmap$CompressFormat;ILjava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/extensions/model/BitmapConfig;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/graphics/Bitmap$CompressFormat;", "getCompressFormat", "I", "getCompressQuality", "Ljava/lang/String;", "getFileName", "getFileType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BitmapConfig {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Bitmap.CompressFormat compressFormat;
    private final int compressQuality;
    private final String fileName;
    private final String fileType;

    public BitmapConfig(Bitmap.CompressFormat compressFormat, int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(compressFormat, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.compressFormat = compressFormat;
        this.compressQuality = i;
        this.fileName = str;
        this.fileType = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BitmapConfig(Bitmap.CompressFormat compressFormat, int i, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            compressFormat = Bitmap.CompressFormat.JPEG;
            int i3 = ColorUtilsCompanion + 49;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
        }
        if ((i2 & 2) != 0) {
            int i6 = ColorUtilsCompanion + 69;
            IsEnabledMessage = i6 % 128;
            i = i6 % 2 != 0 ? 21 : 100;
        }
        if ((i2 & 4) != 0) {
            str = String.valueOf(Calendar.getInstance().getTimeInMillis());
            int i7 = 2 % 2;
        }
        if ((i2 & 8) != 0) {
            int i8 = ColorUtilsCompanion + 79;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            str2 = ListViewHelper.IMAGE_TYPE;
        }
        this(compressFormat, i, str, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        Bitmap.CompressFormat compressFormat = this.compressFormat;
        int i2 = this.compressQuality;
        String str = this.fileName;
        String str2 = this.fileType;
        StringBuilder sb = new StringBuilder("BitmapConfig(compressFormat=");
        sb.append(compressFormat);
        sb.append(", compressQuality=");
        sb.append(i2);
        sb.append(", fileName=");
        sb.append(str);
        sb.append(", fileType=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 39;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.compressFormat.hashCode() * 31) + this.compressQuality) * 31) + this.fileName.hashCode()) * 31) + this.fileType.hashCode();
        int i4 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getFileType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 63;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.fileType;
        int i5 = i2 + 53;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getFileName() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 53;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.fileName;
            int i4 = 28 / 0;
        } else {
            str = this.fileName;
        }
        int i5 = i2 + 53;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getCompressQuality() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.compressQuality;
        int i6 = i3 + 83;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final Bitmap.CompressFormat getCompressFormat() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 55;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Bitmap.CompressFormat compressFormat = this.compressFormat;
        int i5 = i2 + 13;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return compressFormat;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 123;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof BitmapConfig)) {
            int i5 = i2 + 69;
            ColorUtilsCompanion = i5 % 128;
            return i5 % 2 == 0;
        }
        BitmapConfig bitmapConfig = (BitmapConfig) other;
        if (this.compressFormat != bitmapConfig.compressFormat) {
            int i6 = i2 + 125;
            ColorUtilsCompanion = i6 % 128;
            return i6 % 2 == 0;
        }
        if (this.compressQuality != bitmapConfig.compressQuality || !Intrinsics.areEqual(this.fileName, bitmapConfig.fileName) || !Intrinsics.areEqual(this.fileType, bitmapConfig.fileType)) {
            return false;
        }
        int i7 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return true;
    }

    public final BitmapConfig copy(Bitmap.CompressFormat compressFormat, int compressQuality, String fileName, String fileType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(compressFormat, "");
        Intrinsics.checkNotNullParameter(fileName, "");
        Intrinsics.checkNotNullParameter(fileType, "");
        BitmapConfig bitmapConfig = new BitmapConfig(compressFormat, compressQuality, fileName, fileType);
        int i2 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return bitmapConfig;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.fileType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 71;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.fileName;
        int i5 = i2 + 125;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 53;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.compressQuality;
        int i5 = i2 + 75;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 11 / 0;
        }
        return i4;
    }

    public final Bitmap.CompressFormat component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Bitmap.CompressFormat compressFormat = this.compressFormat;
        int i5 = i3 + 1;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return compressFormat;
    }

    public static /* synthetic */ BitmapConfig copy$default(BitmapConfig bitmapConfig, Bitmap.CompressFormat compressFormat, int i, String str, String str2, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessage + 9;
        int i5 = i4 % 128;
        ColorUtilsCompanion = i5;
        if (i4 % 2 != 0 && (i2 & 1) != 0) {
            compressFormat = bitmapConfig.compressFormat;
        }
        if ((i2 & 2) != 0) {
            i = bitmapConfig.compressQuality;
            int i6 = i5 + 47;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i2 & 4) != 0) {
            str = bitmapConfig.fileName;
        }
        if ((i2 & 8) != 0) {
            int i8 = IsEnabledMessage + 103;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            str2 = bitmapConfig.fileType;
        }
        return bitmapConfig.copy(compressFormat, i, str, str2);
    }

    public BitmapConfig() {
        this(null, 0, null, null, 15, null);
    }
}
