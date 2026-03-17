package androidx.camera.core.impl.utils;

import androidx.exifinterface.media.ExifInterface;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class Exif {
    public static final String IsEnabledMessageCompanion = "Exif";
    public boolean ColorUtils = false;
    public final ExifInterface FlutterError;
    private static final ThreadLocal<SimpleDateFormat> IsEnabledMessage = new ThreadLocal<SimpleDateFormat>() { // from class: androidx.camera.core.impl.utils.Exif.1
        @Override // java.lang.ThreadLocal
        public /* synthetic */ SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd", Locale.US);
        }
    };
    private static final ThreadLocal<SimpleDateFormat> ToggleMessageCompanion = new ThreadLocal<SimpleDateFormat>() { // from class: androidx.camera.core.impl.utils.Exif.2
        @Override // java.lang.ThreadLocal
        public /* synthetic */ SimpleDateFormat initialValue() {
            return new SimpleDateFormat("HH:mm:ss", Locale.US);
        }
    };
    public static final ThreadLocal<SimpleDateFormat> ColorUtilsCompanion = new ThreadLocal<SimpleDateFormat>() { // from class: androidx.camera.core.impl.utils.Exif.3
        @Override // java.lang.ThreadLocal
        public /* synthetic */ SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
        }
    };

    private Exif(ExifInterface exifInterface) {
        this.FlutterError = exifInterface;
    }

    public static Exif ColorUtils(File file) throws IOException {
        return new Exif(new ExifInterface(file.toString()));
    }

    public static Exif IsEnabledMessage(InputStream inputStream) throws IOException {
        return new Exif(new ExifInterface(inputStream));
    }

    public static String ColorUtils(long j) {
        return ColorUtilsCompanion.get().format(new Date(j));
    }

    public static Date ColorUtilsCompanion(String str) throws ParseException {
        return ColorUtilsCompanion.get().parse(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.Exif.toString():java.lang.String");
    }

    public final int ColorUtilsCompanion() {
        switch (this.FlutterError.IsEnabledMessage("Orientation", 0)) {
            case 3:
            case 4:
                return 180;
            case 5:
                return 270;
            case 6:
            case 7:
                return 90;
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    private long IsEnabledMessageCompanion() {
        long jIsEnabledMessage = IsEnabledMessage(this.FlutterError.FlutterError("DateTimeOriginal"));
        if (jIsEnabledMessage == -1) {
            return -1L;
        }
        String strFlutterError = this.FlutterError.FlutterError("SubSecTimeOriginal");
        if (strFlutterError == null) {
            return jIsEnabledMessage;
        }
        try {
            long j = Long.parseLong(strFlutterError);
            while (j > 1000) {
                j /= 10;
            }
            return jIsEnabledMessage + j;
        } catch (NumberFormatException unused) {
            return jIsEnabledMessage;
        }
    }

    private static long ColorUtilsCompanion(String str, String str2) {
        if (str == null && str2 == null) {
            return -1L;
        }
        if (str2 == null) {
            try {
                return IsEnabledMessage.get().parse(str).getTime();
            } catch (ParseException unused) {
                return -1L;
            }
        }
        if (str == null) {
            try {
                return ToggleMessageCompanion.get().parse(str2).getTime();
            } catch (ParseException unused2) {
                return -1L;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" ");
        sb.append(str2);
        return IsEnabledMessage(sb.toString());
    }

    private static long IsEnabledMessage(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return ColorUtilsCompanion.get().parse(str).getTime();
        } catch (ParseException unused) {
            return -1L;
        }
    }

    static final class Speed {
        private Speed() {
        }

        static Converter FlutterError(double d) {
            return new Converter(d * 0.621371d);
        }

        static Converter IsEnabledMessage(double d) {
            return new Converter(d);
        }

        static Converter ColorUtils(double d) {
            return new Converter(d * 1.15078d);
        }

        static final class Converter {
            final double IsEnabledMessage;

            Converter(double d) {
                this.IsEnabledMessage = d;
            }
        }
    }
}
