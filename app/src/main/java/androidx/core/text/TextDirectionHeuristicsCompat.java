package androidx.core.text;

import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class TextDirectionHeuristicsCompat {
    public static final TextDirectionHeuristicCompat IsEnabledMessage = new TextDirectionHeuristicInternal(null, false);
    public static final TextDirectionHeuristicCompat WakelockPlusApiCompanion = new TextDirectionHeuristicInternal(null, true);
    public static final TextDirectionHeuristicCompat ColorUtils = new TextDirectionHeuristicInternal(FirstStrong.FlutterError, false);
    public static final TextDirectionHeuristicCompat IsEnabledMessageCompanion = new TextDirectionHeuristicInternal(FirstStrong.FlutterError, true);
    public static final TextDirectionHeuristicCompat ColorUtilsCompanion = new TextDirectionHeuristicInternal(AnyStrong.ColorUtilsCompanion, false);
    public static final TextDirectionHeuristicCompat FlutterError = TextDirectionHeuristicLocale.IsEnabledMessage;

    interface TextDirectionAlgorithm {
        int FlutterError(CharSequence charSequence, int i, int i2);
    }

    static int ColorUtilsCompanion(int i) {
        if (i != 0) {
            return (i == 1 || i == 2) ? 0 : 2;
        }
        return 1;
    }

    static int IsEnabledMessage(int i) {
        if (i != 0) {
            if (i == 1 || i == 2) {
                return 0;
            }
            switch (i) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }

    static abstract class TextDirectionHeuristicImpl implements TextDirectionHeuristicCompat {
        private final TextDirectionAlgorithm ColorUtils;

        protected abstract boolean ColorUtilsCompanion();

        TextDirectionHeuristicImpl(TextDirectionAlgorithm textDirectionAlgorithm) {
            this.ColorUtils = textDirectionAlgorithm;
        }

        @Override // androidx.core.text.TextDirectionHeuristicCompat
        public boolean IsEnabledMessageCompanion(CharSequence charSequence, int i, int i2) {
            if (charSequence == null || i < 0 || i2 < 0 || charSequence.length() - i2 < i) {
                throw new IllegalArgumentException();
            }
            if (this.ColorUtils == null) {
                return ColorUtilsCompanion();
            }
            return FlutterError(charSequence, i, i2);
        }

        private boolean FlutterError(CharSequence charSequence, int i, int i2) {
            int iFlutterError = this.ColorUtils.FlutterError(charSequence, i, i2);
            if (iFlutterError == 0) {
                return true;
            }
            if (iFlutterError != 1) {
                return ColorUtilsCompanion();
            }
            return false;
        }
    }

    static class TextDirectionHeuristicInternal extends TextDirectionHeuristicImpl {
        private final boolean IsEnabledMessage;

        TextDirectionHeuristicInternal(TextDirectionAlgorithm textDirectionAlgorithm, boolean z) {
            super(textDirectionAlgorithm);
            this.IsEnabledMessage = z;
        }

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.TextDirectionHeuristicImpl
        protected boolean ColorUtilsCompanion() {
            return this.IsEnabledMessage;
        }
    }

    static class FirstStrong implements TextDirectionAlgorithm {
        static final FirstStrong FlutterError = new FirstStrong();

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.TextDirectionAlgorithm
        public int FlutterError(CharSequence charSequence, int i, int i2) {
            int iIsEnabledMessage = 2;
            for (int i3 = i; i3 < i2 + i && iIsEnabledMessage == 2; i3++) {
                iIsEnabledMessage = TextDirectionHeuristicsCompat.IsEnabledMessage(Character.getDirectionality(charSequence.charAt(i3)));
            }
            return iIsEnabledMessage;
        }

        private FirstStrong() {
        }
    }

    static class AnyStrong implements TextDirectionAlgorithm {
        static final AnyStrong ColorUtilsCompanion = new AnyStrong(true);
        private final boolean IsEnabledMessageCompanion;

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.TextDirectionAlgorithm
        public int FlutterError(CharSequence charSequence, int i, int i2) {
            int i3 = i;
            boolean z = false;
            while (i3 < i2 + i) {
                int iColorUtilsCompanion = TextDirectionHeuristicsCompat.ColorUtilsCompanion(Character.getDirectionality(charSequence.charAt(i3)));
                if (iColorUtilsCompanion != 0) {
                    if (iColorUtilsCompanion != 1) {
                        continue;
                        i3++;
                        z = z;
                    } else if (!this.IsEnabledMessageCompanion) {
                        return 1;
                    }
                } else if (this.IsEnabledMessageCompanion) {
                    return 0;
                }
                z = true;
                i3++;
                z = z;
            }
            if (z) {
                return this.IsEnabledMessageCompanion ? 1 : 0;
            }
            return 2;
        }

        private AnyStrong(boolean z) {
            this.IsEnabledMessageCompanion = z;
        }
    }

    static class TextDirectionHeuristicLocale extends TextDirectionHeuristicImpl {
        static final TextDirectionHeuristicLocale IsEnabledMessage = new TextDirectionHeuristicLocale();

        TextDirectionHeuristicLocale() {
            super(null);
        }

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.TextDirectionHeuristicImpl
        protected boolean ColorUtilsCompanion() {
            return TextUtilsCompat.ColorUtilsCompanion(Locale.getDefault()) == 1;
        }
    }

    private TextDirectionHeuristicsCompat() {
    }
}
