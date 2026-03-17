package br.com.xpinc.mobile.commons.navigation.pdfviewer;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\n8\u0007¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0011\u0010\fR\u001a\u0010\u0015\u001a\u00020\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0010\u0010\u0014"}, d2 = {"Lbr/com/xpinc/mobile/commons/navigation/pdfviewer/PdfViewerNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtils", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/navigation/pdfviewer/PdfViewerNavDirection$Version;", "Lbr/com/xpinc/mobile/commons/navigation/pdfviewer/PdfViewerNavDirection$Version;", "()Lbr/com/xpinc/mobile/commons/navigation/pdfviewer/PdfViewerNavDirection$Version;", "FlutterError", "Version"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PdfViewerNavDirection implements NavDirection {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Version FlutterError;
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/mobile/commons/navigation/pdfviewer/PdfViewerNavDirection$Version;", "", "<init>", "(Ljava/lang/String;I)V", "FlutterError", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Version {
        private static final /* synthetic */ EnumEntries ColorUtils;
        private static final /* synthetic */ Version[] ColorUtilsCompanion;
        private static int IsEnabledMessage = 0;
        private static int ToggleMessage = 1;
        private static int ToggleMessageCompanion = 1;
        private static int WakelockPlusApiCompanion;
        public static final Version FlutterError = new Version("V1", 0);
        public static final Version IsEnabledMessageCompanion = new Version("V2", 1);

        private Version(String str, int i) {
        }

        static {
            Version[] versionArrFlutterError = FlutterError();
            ColorUtilsCompanion = versionArrFlutterError;
            ColorUtils = EnumEntriesKt.enumEntries(versionArrFlutterError);
            int i = ToggleMessageCompanion + 35;
            WakelockPlusApiCompanion = i % 128;
            int i2 = i % 2;
        }

        public static Version valueOf(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 13;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            Version version = (Version) Enum.valueOf(Version.class, str);
            int i4 = ToggleMessage + 69;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return version;
            }
            throw null;
        }

        public static Version[] values() {
            int i = 2 % 2;
            int i2 = ToggleMessage + 67;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Version[] versionArr = (Version[]) ColorUtilsCompanion.clone();
            int i3 = IsEnabledMessage + 93;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            return versionArr;
        }

        private static final /* synthetic */ Version[] FlutterError() {
            int i = 2 % 2;
            int i2 = ToggleMessage;
            int i3 = i2 + 67;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            Version[] versionArr = {FlutterError, IsEnabledMessageCompanion};
            int i5 = i2 + 109;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return versionArr;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessageCompanion;
        String str2 = this.ColorUtilsCompanion;
        Version version = this.FlutterError;
        StringBuilder sb = new StringBuilder("PdfViewerNavDirection(IsEnabledMessageCompanion=");
        sb.append(str);
        sb.append(", ColorUtilsCompanion=");
        sb.append(str2);
        sb.append(", FlutterError=");
        sb.append(version);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 47;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int iHashCode = this.IsEnabledMessageCompanion.hashCode();
        String str = this.ColorUtilsCompanion;
        if (str == null) {
            i = 0;
        } else {
            int iHashCode2 = str.hashCode();
            int i5 = IsEnabledMessageCompanion + 67;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            i = iHashCode2;
        }
        return (((iHashCode * 31) + i) * 31) + this.FlutterError.hashCode();
    }

    public final Version IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 65;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Version version = this.FlutterError;
        int i5 = i2 + 79;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return version;
    }

    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 105;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.IsEnabledMessageCompanion;
        int i5 = i2 + 49;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.ColorUtilsCompanion;
        int i5 = i3 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = FlutterError + 53;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return true;
            }
            throw null;
        }
        if (!(p0 instanceof PdfViewerNavDirection)) {
            int i3 = IsEnabledMessageCompanion + 85;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        PdfViewerNavDirection pdfViewerNavDirection = (PdfViewerNavDirection) p0;
        if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, pdfViewerNavDirection.IsEnabledMessageCompanion)) {
            int i5 = IsEnabledMessageCompanion + 87;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.ColorUtilsCompanion, pdfViewerNavDirection.ColorUtilsCompanion)) {
            return false;
        }
        if (this.FlutterError == pdfViewerNavDirection.FlutterError) {
            return true;
        }
        int i7 = FlutterError + 53;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
