package androidx.media3.exoplayer.dash.manifest;

import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class UrlTemplate {
    private final List<String> ColorUtils;
    private final List<String> ColorUtilsCompanion;
    private final List<Integer> FlutterError;

    public static UrlTemplate IsEnabledMessageCompanion(String str) {
        String strSubstring;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList.add("");
        int length = 0;
        while (length < str.length()) {
            int iIndexOf = str.indexOf("$", length);
            byte b = -1;
            if (iIndexOf == -1) {
                int size = arrayList2.size();
                StringBuilder sb = new StringBuilder();
                sb.append((String) arrayList.get(arrayList2.size()));
                sb.append(str.substring(length));
                arrayList.set(size, sb.toString());
                length = str.length();
            } else if (iIndexOf != length) {
                int size2 = arrayList2.size();
                StringBuilder sb2 = new StringBuilder();
                sb2.append((String) arrayList.get(arrayList2.size()));
                sb2.append(str.substring(length, iIndexOf));
                arrayList.set(size2, sb2.toString());
                length = iIndexOf;
            } else if (str.startsWith("$$", length)) {
                int size3 = arrayList2.size();
                StringBuilder sb3 = new StringBuilder();
                sb3.append((String) arrayList.get(arrayList2.size()));
                sb3.append("$");
                arrayList.set(size3, sb3.toString());
                length += 2;
            } else {
                arrayList3.add("");
                int i = length + 1;
                int iIndexOf2 = str.indexOf("$", i);
                String strSubstring2 = str.substring(i, iIndexOf2);
                if (strSubstring2.equals("RepresentationID")) {
                    arrayList2.add(1);
                } else {
                    int iIndexOf3 = strSubstring2.indexOf("%0");
                    if (iIndexOf3 != -1) {
                        strSubstring = strSubstring2.substring(iIndexOf3);
                        if (!strSubstring.endsWith("d") && !strSubstring.endsWith("x") && !strSubstring.endsWith(CoreConstants.Wrapper.Type.XAMARIN)) {
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(strSubstring);
                            sb4.append("d");
                            strSubstring = sb4.toString();
                        }
                        strSubstring2 = strSubstring2.substring(0, iIndexOf3);
                    } else {
                        strSubstring = "%01d";
                    }
                    strSubstring2.hashCode();
                    int iHashCode = strSubstring2.hashCode();
                    if (iHashCode != -1950496919) {
                        if (iHashCode != 2606829) {
                            if (iHashCode == 38199441 && strSubstring2.equals("Bandwidth")) {
                                b = 2;
                            }
                        } else if (strSubstring2.equals("Time")) {
                            b = 1;
                        }
                    } else if (strSubstring2.equals("Number")) {
                        b = 0;
                    }
                    if (b == 0) {
                        arrayList2.add(2);
                    } else if (b == 1) {
                        arrayList2.add(4);
                    } else if (b == 2) {
                        arrayList2.add(3);
                    } else {
                        StringBuilder sb5 = new StringBuilder("Invalid template: ");
                        sb5.append(str);
                        throw new IllegalArgumentException(sb5.toString());
                    }
                    arrayList3.set(arrayList2.size() - 1, strSubstring);
                }
                arrayList.add("");
                length = iIndexOf2 + 1;
            }
        }
        return new UrlTemplate(arrayList, arrayList2, arrayList3);
    }

    private UrlTemplate(List<String> list, List<Integer> list2, List<String> list3) {
        this.ColorUtils = list;
        this.FlutterError = list2;
        this.ColorUtilsCompanion = list3;
    }

    public final String ColorUtilsCompanion(String str, long j, int i, long j2) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < this.FlutterError.size(); i2++) {
            sb.append(this.ColorUtils.get(i2));
            if (this.FlutterError.get(i2).intValue() == 1) {
                sb.append(str);
            } else if (this.FlutterError.get(i2).intValue() == 2) {
                sb.append(String.format(Locale.US, this.ColorUtilsCompanion.get(i2), Long.valueOf(j)));
            } else if (this.FlutterError.get(i2).intValue() == 3) {
                sb.append(String.format(Locale.US, this.ColorUtilsCompanion.get(i2), Integer.valueOf(i)));
            } else if (this.FlutterError.get(i2).intValue() == 4) {
                sb.append(String.format(Locale.US, this.ColorUtilsCompanion.get(i2), Long.valueOf(j2)));
            }
        }
        sb.append(this.ColorUtils.get(this.FlutterError.size()));
        return sb.toString();
    }
}
