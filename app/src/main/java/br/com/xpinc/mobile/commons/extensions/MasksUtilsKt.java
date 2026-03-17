package br.com.xpinc.mobile.commons.extensions;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/widget/EditText;", "", "p0", "Landroid/text/TextWatcher;", "IsEnabledMessageCompanion", "(Landroid/widget/EditText;Ljava/lang/String;)Landroid/text/TextWatcher;", "ColorUtils", "(Ljava/lang/String;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class MasksUtilsKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public static final TextWatcher IsEnabledMessageCompanion(final EditText editText, final String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(editText, "");
        Intrinsics.checkNotNullParameter(str, "");
        TextWatcher textWatcher = new TextWatcher() { // from class: br.com.xpinc.mobile.commons.extensions.MasksUtilsKt$mask$1
            private static int ColorUtils = 0;
            private static int WakelockPlusApiCompanion = 1;

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            public String IsEnabledMessageCompanion = "";

            /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
            public boolean FlutterError;

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 57;
                WakelockPlusApiCompanion = i3 % 128;
                String string = "";
                if (i3 % 2 == 0) {
                    Intrinsics.checkNotNullParameter(p0, "");
                    p0.toString().length();
                    str.length();
                    throw null;
                }
                Intrinsics.checkNotNullParameter(p0, "");
                if (p0.toString().length() == str.length()) {
                    return;
                }
                String strColorUtils = MasksUtilsKt.ColorUtils(p0.toString());
                if (p3 == 0) {
                    this.FlutterError = true;
                }
                int i4 = 0;
                if (this.FlutterError) {
                    this.IsEnabledMessageCompanion = strColorUtils;
                    this.FlutterError = false;
                    return;
                }
                char[] charArray = str.toCharArray();
                Intrinsics.checkNotNullExpressionValue(charArray, "");
                int length = charArray.length;
                int i5 = 0;
                while (i4 < length) {
                    char c = charArray[i4];
                    if (c == '#' || strColorUtils.length() <= this.IsEnabledMessageCompanion.length()) {
                        try {
                            char cCharAt = strColorUtils.charAt(i5);
                            StringBuilder sb = new StringBuilder();
                            sb.append(string);
                            sb.append(cCharAt);
                            string = sb.toString();
                            i5++;
                        } catch (Exception unused) {
                        }
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(string);
                        sb2.append(c);
                        string = sb2.toString();
                    }
                    i4++;
                    int i6 = ColorUtils + 93;
                    WakelockPlusApiCompanion = i6 % 128;
                    int i7 = i6 % 2;
                }
                this.FlutterError = true;
                editText.setText(string);
                editText.setSelection(string.length());
                int i8 = WakelockPlusApiCompanion + 109;
                ColorUtils = i8 % 128;
                if (i8 % 2 != 0) {
                    throw null;
                }
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                int i3 = WakelockPlusApiCompanion + 13;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                int i5 = ColorUtils + 51;
                WakelockPlusApiCompanion = i5 % 128;
                int i6 = i5 % 2;
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable p0) {
                int i2 = 2 % 2;
                int i3 = WakelockPlusApiCompanion + 41;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                if (i4 != 0) {
                    throw null;
                }
            }
        };
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return textWatcher;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final String ColorUtils(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        String strReplace = new Regex("[./() \\-+]").replace(str, "");
        int i2 = ColorUtils + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return strReplace;
        }
        throw null;
    }
}
