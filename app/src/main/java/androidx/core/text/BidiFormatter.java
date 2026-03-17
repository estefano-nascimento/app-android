package androidx.core.text;

import android.text.SpannableStringBuilder;
import com.google.common.base.Ascii;
import java.util.Locale;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes2.dex */
public final class BidiFormatter {
    private static final String ColorUtils;
    static final TextDirectionHeuristicCompat ColorUtilsCompanion;
    static final BidiFormatter FlutterError;
    static final BidiFormatter IsEnabledMessage;
    private static final String ToggleMessageCompanion;
    public final TextDirectionHeuristicCompat IsEnabledMessageCompanion;
    private final boolean ToggleMessage;
    private final int WakelockPlusApi;

    static {
        TextDirectionHeuristicCompat textDirectionHeuristicCompat = TextDirectionHeuristicsCompat.ColorUtils;
        ColorUtilsCompanion = textDirectionHeuristicCompat;
        ColorUtils = Character.toString((char) 8206);
        ToggleMessageCompanion = Character.toString((char) 8207);
        IsEnabledMessage = new BidiFormatter(false, 2, textDirectionHeuristicCompat);
        FlutterError = new BidiFormatter(true, 2, textDirectionHeuristicCompat);
    }

    public static final class Builder {
        boolean ColorUtils = BidiFormatter.FlutterError(Locale.getDefault());
        TextDirectionHeuristicCompat FlutterError = BidiFormatter.ColorUtilsCompanion;
        int ColorUtilsCompanion = 2;

        static BidiFormatter FlutterError(boolean z) {
            return z ? BidiFormatter.FlutterError : BidiFormatter.IsEnabledMessage;
        }
    }

    public static BidiFormatter IsEnabledMessageCompanion() {
        Builder builder = new Builder();
        if (builder.ColorUtilsCompanion == 2 && builder.FlutterError == ColorUtilsCompanion) {
            return Builder.FlutterError(builder.ColorUtils);
        }
        return new BidiFormatter(builder.ColorUtils, builder.ColorUtilsCompanion, builder.FlutterError);
    }

    private BidiFormatter(boolean z, int i, TextDirectionHeuristicCompat textDirectionHeuristicCompat) {
        this.ToggleMessage = z;
        this.WakelockPlusApi = i;
        this.IsEnabledMessageCompanion = textDirectionHeuristicCompat;
    }

    private String ColorUtils(CharSequence charSequence, TextDirectionHeuristicCompat textDirectionHeuristicCompat) {
        boolean zIsEnabledMessageCompanion = textDirectionHeuristicCompat.IsEnabledMessageCompanion(charSequence, 0, charSequence.length());
        return (this.ToggleMessage || !(zIsEnabledMessageCompanion || FlutterError(charSequence) == 1)) ? this.ToggleMessage ? (!zIsEnabledMessageCompanion || FlutterError(charSequence) == -1) ? ToggleMessageCompanion : "" : "" : ColorUtils;
    }

    private String IsEnabledMessageCompanion(CharSequence charSequence, TextDirectionHeuristicCompat textDirectionHeuristicCompat) {
        boolean zIsEnabledMessageCompanion = textDirectionHeuristicCompat.IsEnabledMessageCompanion(charSequence, 0, charSequence.length());
        return (this.ToggleMessage || !(zIsEnabledMessageCompanion || IsEnabledMessage(charSequence) == 1)) ? this.ToggleMessage ? (!zIsEnabledMessageCompanion || IsEnabledMessage(charSequence) == -1) ? ToggleMessageCompanion : "" : "" : ColorUtils;
    }

    public final CharSequence FlutterError(CharSequence charSequence, TextDirectionHeuristicCompat textDirectionHeuristicCompat, boolean z) {
        if (charSequence == null) {
            return null;
        }
        boolean zIsEnabledMessageCompanion = textDirectionHeuristicCompat.IsEnabledMessageCompanion(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if ((this.WakelockPlusApi & 2) != 0) {
            spannableStringBuilder.append((CharSequence) IsEnabledMessageCompanion(charSequence, zIsEnabledMessageCompanion ? TextDirectionHeuristicsCompat.WakelockPlusApiCompanion : TextDirectionHeuristicsCompat.IsEnabledMessage));
        }
        if (zIsEnabledMessageCompanion != this.ToggleMessage) {
            spannableStringBuilder.append(zIsEnabledMessageCompanion ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        spannableStringBuilder.append((CharSequence) ColorUtils(charSequence, zIsEnabledMessageCompanion ? TextDirectionHeuristicsCompat.WakelockPlusApiCompanion : TextDirectionHeuristicsCompat.IsEnabledMessage));
        return spannableStringBuilder;
    }

    static boolean FlutterError(Locale locale) {
        return TextUtilsCompat.ColorUtilsCompanion(locale) == 1;
    }

    private static int FlutterError(CharSequence charSequence) {
        DirectionalityEstimator directionalityEstimator = new DirectionalityEstimator(charSequence);
        directionalityEstimator.ColorUtilsCompanion = directionalityEstimator.ColorUtils;
        int i = 0;
        while (true) {
            int i2 = i;
            while (directionalityEstimator.ColorUtilsCompanion > 0) {
                byte bIsEnabledMessageCompanion = directionalityEstimator.IsEnabledMessageCompanion();
                if (bIsEnabledMessageCompanion == 0) {
                    if (i2 == 0) {
                        return -1;
                    }
                    if (i == 0) {
                        break;
                    }
                } else if (bIsEnabledMessageCompanion == 1 || bIsEnabledMessageCompanion == 2) {
                    if (i2 == 0) {
                        return 1;
                    }
                    if (i == 0) {
                        break;
                    }
                } else if (bIsEnabledMessageCompanion != 9) {
                    switch (bIsEnabledMessageCompanion) {
                        case 14:
                        case 15:
                            if (i == i2) {
                                return -1;
                            }
                            i2--;
                            break;
                        case 16:
                        case 17:
                            if (i == i2) {
                                return 1;
                            }
                            i2--;
                            break;
                        case 18:
                            i2++;
                            break;
                        default:
                            if (i != 0) {
                            }
                            break;
                    }
                } else {
                    continue;
                }
            }
            return 0;
            i = i2;
        }
    }

    private static int IsEnabledMessage(CharSequence charSequence) {
        byte bIsEnabledMessage;
        char cCharAt;
        char cCharAt2;
        DirectionalityEstimator directionalityEstimator = new DirectionalityEstimator(charSequence);
        directionalityEstimator.ColorUtilsCompanion = 0;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (directionalityEstimator.ColorUtilsCompanion < directionalityEstimator.ColorUtils && i == 0) {
            char cCharAt3 = directionalityEstimator.FlutterError.charAt(directionalityEstimator.ColorUtilsCompanion);
            directionalityEstimator.IsEnabledMessageCompanion = cCharAt3;
            if (Character.isHighSurrogate(cCharAt3)) {
                int iCodePointAt = Character.codePointAt(directionalityEstimator.FlutterError, directionalityEstimator.ColorUtilsCompanion);
                directionalityEstimator.ColorUtilsCompanion += Character.charCount(iCodePointAt);
                bIsEnabledMessage = Character.getDirectionality(iCodePointAt);
            } else {
                directionalityEstimator.ColorUtilsCompanion++;
                bIsEnabledMessage = DirectionalityEstimator.IsEnabledMessage(directionalityEstimator.IsEnabledMessageCompanion);
                if (directionalityEstimator.IsEnabledMessage) {
                    char c = directionalityEstimator.IsEnabledMessageCompanion;
                    byte b = Ascii.FF;
                    if (c == '<') {
                        int i4 = directionalityEstimator.ColorUtilsCompanion;
                        while (true) {
                            int i5 = directionalityEstimator.ColorUtilsCompanion;
                            if (i5 < directionalityEstimator.ColorUtils) {
                                CharSequence charSequence2 = directionalityEstimator.FlutterError;
                                directionalityEstimator.ColorUtilsCompanion = i5 + 1;
                                char cCharAt4 = charSequence2.charAt(i5);
                                directionalityEstimator.IsEnabledMessageCompanion = cCharAt4;
                                if (cCharAt4 != '>') {
                                    if (cCharAt4 == '\"' || cCharAt4 == '\'') {
                                        do {
                                            int i6 = directionalityEstimator.ColorUtilsCompanion;
                                            if (i6 < directionalityEstimator.ColorUtils) {
                                                CharSequence charSequence3 = directionalityEstimator.FlutterError;
                                                directionalityEstimator.ColorUtilsCompanion = i6 + 1;
                                                cCharAt2 = charSequence3.charAt(i6);
                                                directionalityEstimator.IsEnabledMessageCompanion = cCharAt2;
                                            }
                                        } while (cCharAt2 != cCharAt4);
                                    }
                                }
                            } else {
                                directionalityEstimator.ColorUtilsCompanion = i4;
                                directionalityEstimator.IsEnabledMessageCompanion = Typography.less;
                                b = Ascii.CR;
                            }
                        }
                    } else if (c == '&') {
                        do {
                            int i7 = directionalityEstimator.ColorUtilsCompanion;
                            if (i7 < directionalityEstimator.ColorUtils) {
                                CharSequence charSequence4 = directionalityEstimator.FlutterError;
                                directionalityEstimator.ColorUtilsCompanion = i7 + 1;
                                cCharAt = charSequence4.charAt(i7);
                                directionalityEstimator.IsEnabledMessageCompanion = cCharAt;
                            }
                        } while (cCharAt != ';');
                    }
                    bIsEnabledMessage = b;
                }
            }
            if (bIsEnabledMessage != 0) {
                if (bIsEnabledMessage == 1 || bIsEnabledMessage == 2) {
                    if (i3 == 0) {
                        return 1;
                    }
                } else if (bIsEnabledMessage != 9) {
                    switch (bIsEnabledMessage) {
                        case 14:
                        case 15:
                            i3++;
                            i2 = -1;
                            continue;
                        case 16:
                        case 17:
                            i3++;
                            i2 = 1;
                            continue;
                        case 18:
                            i3--;
                            i2 = 0;
                            continue;
                    }
                }
            } else if (i3 == 0) {
                return -1;
            }
            i = i3;
        }
        if (i != 0) {
            if (i2 != 0) {
                return i2;
            }
            while (directionalityEstimator.ColorUtilsCompanion > 0) {
                switch (directionalityEstimator.IsEnabledMessageCompanion()) {
                    case 14:
                    case 15:
                        if (i == i3) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i == i3) {
                            return 1;
                        }
                        break;
                    case 18:
                        i3++;
                        continue;
                }
                i3--;
            }
        }
        return 0;
    }

    static class DirectionalityEstimator {
        private static final byte[] WakelockPlusApi = new byte[1792];
        final int ColorUtils;
        int ColorUtilsCompanion;
        final CharSequence FlutterError;
        final boolean IsEnabledMessage = false;
        char IsEnabledMessageCompanion;

        static {
            for (int i = 0; i < 1792; i++) {
                WakelockPlusApi[i] = Character.getDirectionality(i);
            }
        }

        DirectionalityEstimator(CharSequence charSequence) {
            this.FlutterError = charSequence;
            this.ColorUtils = charSequence.length();
        }

        static byte IsEnabledMessage(char c) {
            return c < 1792 ? WakelockPlusApi[c] : Character.getDirectionality(c);
        }

        final byte IsEnabledMessageCompanion() {
            char cCharAt = this.FlutterError.charAt(this.ColorUtilsCompanion - 1);
            this.IsEnabledMessageCompanion = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.FlutterError, this.ColorUtilsCompanion);
                this.ColorUtilsCompanion -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.ColorUtilsCompanion--;
            char c = this.IsEnabledMessageCompanion;
            byte directionality = c < 1792 ? WakelockPlusApi[c] : Character.getDirectionality(c);
            if (!this.IsEnabledMessage) {
                return directionality;
            }
            char c2 = this.IsEnabledMessageCompanion;
            if (c2 == '>') {
                return ColorUtils();
            }
            return c2 == ';' ? ColorUtilsCompanion() : directionality;
        }

        private byte ColorUtils() {
            char cCharAt;
            int i = this.ColorUtilsCompanion;
            while (true) {
                int i2 = this.ColorUtilsCompanion;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.FlutterError;
                int i3 = i2 - 1;
                this.ColorUtilsCompanion = i3;
                char cCharAt2 = charSequence.charAt(i3);
                this.IsEnabledMessageCompanion = cCharAt2;
                if (cCharAt2 != '<') {
                    if (cCharAt2 == '>') {
                        break;
                    }
                    if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                        do {
                            int i4 = this.ColorUtilsCompanion;
                            if (i4 > 0) {
                                CharSequence charSequence2 = this.FlutterError;
                                int i5 = i4 - 1;
                                this.ColorUtilsCompanion = i5;
                                cCharAt = charSequence2.charAt(i5);
                                this.IsEnabledMessageCompanion = cCharAt;
                            }
                        } while (cCharAt != cCharAt2);
                    }
                } else {
                    return Ascii.FF;
                }
            }
            this.ColorUtilsCompanion = i;
            this.IsEnabledMessageCompanion = Typography.greater;
            return Ascii.CR;
        }

        private byte ColorUtilsCompanion() {
            char cCharAt;
            int i = this.ColorUtilsCompanion;
            do {
                int i2 = this.ColorUtilsCompanion;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.FlutterError;
                int i3 = i2 - 1;
                this.ColorUtilsCompanion = i3;
                cCharAt = charSequence.charAt(i3);
                this.IsEnabledMessageCompanion = cCharAt;
                if (cCharAt == '&') {
                    return Ascii.FF;
                }
            } while (cCharAt != ';');
            this.ColorUtilsCompanion = i;
            this.IsEnabledMessageCompanion = ';';
            return Ascii.CR;
        }
    }
}
