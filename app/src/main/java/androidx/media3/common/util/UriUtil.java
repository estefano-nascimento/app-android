package androidx.media3.common.util;

import android.net.Uri;
import android.text.TextUtils;
import com.fasterxml.jackson.core.JsonPointer;
import com.google.common.base.Ascii;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class UriUtil {
    private UriUtil() {
    }

    public static Uri IsEnabledMessageCompanion(String str, String str2) {
        return Uri.parse(ColorUtils(str, str2));
    }

    public static String ColorUtils(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        int[] iArrIsEnabledMessage = IsEnabledMessage(str2);
        if (iArrIsEnabledMessage[0] != -1) {
            sb.append(str2);
            FlutterError(sb, iArrIsEnabledMessage[1], iArrIsEnabledMessage[2]);
            return sb.toString();
        }
        int[] iArrIsEnabledMessage2 = IsEnabledMessage(str);
        if (iArrIsEnabledMessage[3] == 0) {
            sb.append((CharSequence) str, 0, iArrIsEnabledMessage2[3]);
            sb.append(str2);
            return sb.toString();
        }
        if (iArrIsEnabledMessage[2] == 0) {
            sb.append((CharSequence) str, 0, iArrIsEnabledMessage2[2]);
            sb.append(str2);
            return sb.toString();
        }
        int i = iArrIsEnabledMessage[1];
        if (i != 0) {
            int i2 = iArrIsEnabledMessage2[0] + 1;
            sb.append((CharSequence) str, 0, i2);
            sb.append(str2);
            return FlutterError(sb, iArrIsEnabledMessage[1] + i2, i2 + iArrIsEnabledMessage[2]);
        }
        if (str2.charAt(i) == '/') {
            sb.append((CharSequence) str, 0, iArrIsEnabledMessage2[1]);
            sb.append(str2);
            int i3 = iArrIsEnabledMessage2[1];
            return FlutterError(sb, i3, iArrIsEnabledMessage[2] + i3);
        }
        int i4 = iArrIsEnabledMessage2[0];
        int i5 = iArrIsEnabledMessage2[1];
        if (i4 + 2 < i5 && i5 == iArrIsEnabledMessage2[2]) {
            sb.append((CharSequence) str, 0, i5);
            sb.append(JsonPointer.SEPARATOR);
            sb.append(str2);
            int i6 = iArrIsEnabledMessage2[1];
            return FlutterError(sb, i6, iArrIsEnabledMessage[2] + i6 + 1);
        }
        int iLastIndexOf = str.lastIndexOf(47, iArrIsEnabledMessage2[2] - 1);
        int i7 = iLastIndexOf == -1 ? iArrIsEnabledMessage2[1] : iLastIndexOf + 1;
        sb.append((CharSequence) str, 0, i7);
        sb.append(str2);
        return FlutterError(sb, iArrIsEnabledMessage2[1], i7 + iArrIsEnabledMessage[2]);
    }

    public static boolean IsEnabledMessageCompanion(String str) {
        return (str == null || IsEnabledMessage(str)[0] == -1) ? false : true;
    }

    private static String FlutterError(StringBuilder sb, int i, int i2) {
        int i3;
        int iLastIndexOf;
        if (i >= i2) {
            return sb.toString();
        }
        if (sb.charAt(i) == '/') {
            i++;
        }
        int i4 = i;
        int i5 = i4;
        while (i4 <= i2) {
            if (i4 == i2) {
                i3 = i4;
            } else if (sb.charAt(i4) == '/') {
                i3 = i4 + 1;
            } else {
                i4++;
            }
            int i6 = i5 + 1;
            if (i4 == i6 && sb.charAt(i5) == '.') {
                sb.delete(i5, i3);
                i2 -= i3 - i5;
            } else {
                if (i4 == i5 + 2 && sb.charAt(i5) == '.' && sb.charAt(i6) == '.') {
                    iLastIndexOf = sb.lastIndexOf("/", i5 - 2) + 1;
                    int i7 = iLastIndexOf > i ? iLastIndexOf : i;
                    sb.delete(i7, i3);
                    i2 -= i3 - i7;
                } else {
                    iLastIndexOf = i4 + 1;
                }
                i5 = iLastIndexOf;
            }
            i4 = i5;
        }
        return sb.toString();
    }

    private static int[] IsEnabledMessage(String str) {
        int iIndexOf;
        int[] iArr = new int[4];
        if (TextUtils.isEmpty(str)) {
            iArr[0] = -1;
            return iArr;
        }
        int length = str.length();
        int iIndexOf2 = str.indexOf(35);
        if (iIndexOf2 != -1) {
            length = iIndexOf2;
        }
        int iIndexOf3 = str.indexOf(63);
        if (iIndexOf3 == -1 || iIndexOf3 > length) {
            iIndexOf3 = length;
        }
        int iIndexOf4 = str.indexOf(47);
        if (iIndexOf4 == -1 || iIndexOf4 > iIndexOf3) {
            iIndexOf4 = iIndexOf3;
        }
        int iIndexOf5 = str.indexOf(58);
        if (iIndexOf5 > iIndexOf4) {
            iIndexOf5 = -1;
        }
        int i = iIndexOf5 + 2;
        if (i < iIndexOf3 && str.charAt(iIndexOf5 + 1) == '/' && str.charAt(i) == '/') {
            iIndexOf = str.indexOf(47, iIndexOf5 + 3);
            if (iIndexOf == -1 || iIndexOf > iIndexOf3) {
                iIndexOf = iIndexOf3;
            }
        } else {
            iIndexOf = iIndexOf5 + 1;
        }
        iArr[0] = iIndexOf5;
        iArr[1] = iIndexOf;
        iArr[2] = iIndexOf3;
        iArr[3] = length;
        return iArr;
    }

    public static String FlutterError(Uri uri, Uri uri2) {
        if (uri.isOpaque() || uri2.isOpaque()) {
            return uri2.toString();
        }
        String scheme = uri.getScheme();
        String scheme2 = uri2.getScheme();
        if (scheme != null ? !(scheme2 == null || !Ascii.equalsIgnoreCase(scheme, scheme2)) : scheme2 == null) {
            if (Util.IsEnabledMessageCompanion(uri.getAuthority(), uri2.getAuthority())) {
                List<String> pathSegments = uri.getPathSegments();
                List<String> pathSegments2 = uri2.getPathSegments();
                int iMin = Math.min(pathSegments.size(), pathSegments2.size());
                int i = 0;
                for (int i2 = 0; i2 < iMin && pathSegments.get(i2).equals(pathSegments2.get(i2)); i2++) {
                    i++;
                }
                StringBuilder sb = new StringBuilder();
                for (int i3 = i; i3 < pathSegments.size(); i3++) {
                    sb.append("../");
                }
                while (i < pathSegments2.size()) {
                    sb.append(pathSegments2.get(i));
                    if (i < pathSegments2.size() - 1) {
                        sb.append("/");
                    }
                    i++;
                }
                return sb.toString();
            }
        }
        return uri2.toString();
    }
}
