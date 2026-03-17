package org.apache.commons.codec.language;

import com.adobe.marketing.mobile.internal.CoreConstants;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: loaded from: classes11.dex */
public class DoubleMetaphone implements StringEncoder {
    int IsEnabledMessageCompanion = 4;
    private static final String[] ColorUtils = {"GN", "KN", "PN", "WR", "PS"};
    private static final String[] IsEnabledMessage = {"L", CoreConstants.Wrapper.Type.REACT_NATIVE, CoreConstants.Wrapper.Type.NONE, "M", "B", "H", CoreConstants.Wrapper.Type.FLUTTER, "V", "W", " "};
    private static final String[] FlutterError = {"ES", "EP", "EB", "EL", "EY", "IB", "IL", "IN", "IE", "EI", "ER"};
    private static final String[] ColorUtilsCompanion = {"L", "T", "K", "S", CoreConstants.Wrapper.Type.NONE, "M", "B", "Z"};

    @Override // org.apache.commons.codec.Encoder
    public final Object IsEnabledMessageCompanion(Object obj) throws EncoderException {
        if (!(obj instanceof String)) {
            throw new EncoderException("DoubleMetaphone encode parameter is not of type String");
        }
        return ColorUtilsCompanion((String) obj);
    }

    @Override // org.apache.commons.codec.StringEncoder
    public final String IsEnabledMessage(String str) {
        return ColorUtilsCompanion(str);
    }

    private static boolean FlutterError(char c) {
        return "AEIOUY".indexOf(c) != -1;
    }

    private static char IsEnabledMessage(String str, int i) {
        if (i < 0 || i >= str.length()) {
            return (char) 0;
        }
        return str.charAt(i);
    }

    private static boolean IsEnabledMessage(String str, int i, int i2, String... strArr) {
        int i3;
        if (i < 0 || (i3 = i2 + i) > str.length()) {
            return false;
        }
        String strSubstring = str.substring(i, i3);
        for (String str2 : strArr) {
            if (strSubstring.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public class DoubleMetaphoneResult {
        final int ColorUtils;
        final StringBuilder FlutterError;
        final StringBuilder IsEnabledMessage;

        public DoubleMetaphoneResult(int i) {
            this.IsEnabledMessage = new StringBuilder(DoubleMetaphone.this.IsEnabledMessageCompanion);
            this.FlutterError = new StringBuilder(DoubleMetaphone.this.IsEnabledMessageCompanion);
            this.ColorUtils = i;
        }

        public final void ColorUtilsCompanion(char c) {
            if (this.IsEnabledMessage.length() < this.ColorUtils) {
                this.IsEnabledMessage.append(c);
            }
            if (this.FlutterError.length() < this.ColorUtils) {
                this.FlutterError.append(c);
            }
        }

        public final void FlutterError(char c, char c2) {
            if (this.IsEnabledMessage.length() < this.ColorUtils) {
                this.IsEnabledMessage.append(c);
            }
            if (this.FlutterError.length() < this.ColorUtils) {
                this.FlutterError.append(c2);
            }
        }

        public final void ColorUtils(char c) {
            if (this.IsEnabledMessage.length() < this.ColorUtils) {
                this.IsEnabledMessage.append(c);
            }
        }

        public final void ColorUtilsCompanion(String str) {
            ColorUtils(str);
            IsEnabledMessage(str);
        }

        public final void ColorUtilsCompanion(String str, String str2) {
            ColorUtils(str);
            IsEnabledMessage(str2);
        }

        public final void ColorUtils(String str) {
            int length = this.ColorUtils - this.IsEnabledMessage.length();
            if (str.length() <= length) {
                this.IsEnabledMessage.append(str);
            } else {
                this.IsEnabledMessage.append(str.substring(0, length));
            }
        }

        public final void IsEnabledMessage(String str) {
            int length = this.ColorUtils - this.FlutterError.length();
            if (str.length() <= length) {
                this.FlutterError.append(str);
            } else {
                this.FlutterError.append(str.substring(0, length));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0714  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x07d6  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x07e8  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x07f9  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0820  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x08f1  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0004  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x09d4  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x0a2a  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x0a50  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x0b0d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x0ba6  */
    /* JADX WARN: Removed duplicated region for block: B:648:0x0a36 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:682:0x0b1d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0196 A[PHI: r3
      0x0196: PHI (r3v264 int) = 
      (r3v114 int)
      (r3v130 int)
      (r3v131 int)
      (r3v136 int)
      (r3v136 int)
      (r3v136 int)
      (r3v159 int)
      (r3v179 int)
      (r3v213 int)
      (r3v257 int)
      (r3v257 int)
      (r3v257 int)
      (r3v257 int)
      (r3v268 int)
     binds: [B:352:0x06a3, B:314:0x05e3, B:315:0x05e5, B:292:0x0591, B:294:0x0597, B:296:0x059d, B:274:0x053c, B:230:0x045e, B:197:0x037c, B:139:0x0249, B:140:0x024b, B:132:0x0222, B:133:0x0224, B:97:0x0192] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String ColorUtilsCompanion(java.lang.String r23) {
        /*
            Method dump skipped, instruction units count: 3244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.language.DoubleMetaphone.ColorUtilsCompanion(java.lang.String):java.lang.String");
    }
}
