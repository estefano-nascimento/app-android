package androidx.compose.ui.platform;

import android.graphics.Rect;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.text.BreakIterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators;", "", "<init>", "()V", "AbstractTextSegmentIterator", "CharacterTextSegmentIterator", "LineTextSegmentIterator", "PageTextSegmentIterator", "ParagraphTextSegmentIterator", "TextSegmentIterator", "WordTextSegmentIterator"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AccessibilityIterators {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$TextSegmentIterator;", "", "", "p0", "", "IsEnabledMessageCompanion", "(I)[I", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface TextSegmentIterator {
        int[] IsEnabledMessage(int p0);

        int[] IsEnabledMessageCompanion(int p0);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\"\u0010\u0013\u001a\u00020\n8\u0005@\u0005X\u0084.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\f\u0010\u0011\"\u0004\b\u0012\u0010\r"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$AbstractTextSegmentIterator;", "Landroidx/compose/ui/platform/AccessibilityIterators$TextSegmentIterator;", "<init>", "()V", "", "p0", "p1", "", "ColorUtils", "(II)[I", "", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "[I", "IsEnabledMessageCompanion", "Ljava/lang/String;", "()Ljava/lang/String;", "ColorUtilsCompanion", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static abstract class AbstractTextSegmentIterator implements TextSegmentIterator {

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final int[] IsEnabledMessageCompanion = new int[2];

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        protected String FlutterError;

        protected final String IsEnabledMessage() {
            String str = this.FlutterError;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }

        protected final int[] ColorUtils(int p0, int p1) {
            if (p0 < 0 || p1 < 0 || p0 == p1) {
                return null;
            }
            int[] iArr = this.IsEnabledMessageCompanion;
            iArr[0] = p0;
            iArr[1] = p1;
            return iArr;
        }

        public void IsEnabledMessage(String p0) {
            this.FlutterError = p0;
        }

        protected final void ColorUtilsCompanion(String str) {
            this.FlutterError = str;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\tR\u0016\u0010\u0010\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\u000f"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$CharacterTextSegmentIterator;", "Landroidx/compose/ui/platform/AccessibilityIterators$AbstractTextSegmentIterator;", "Ljava/util/Locale;", "p0", "<init>", "(Ljava/util/Locale;)V", "", "", "IsEnabledMessageCompanion", "(I)[I", "", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "Ljava/text/BreakIterator;", "Ljava/text/BreakIterator;", "FlutterError", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static class CharacterTextSegmentIterator extends AbstractTextSegmentIterator {
        private static CharacterTextSegmentIterator FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private BreakIterator FlutterError;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int ColorUtilsCompanion = 8;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$CharacterTextSegmentIterator$Companion;", "", "<init>", "()V", "Ljava/util/Locale;", "p0", "Landroidx/compose/ui/platform/AccessibilityIterators$CharacterTextSegmentIterator;", "IsEnabledMessage", "(Ljava/util/Locale;)Landroidx/compose/ui/platform/AccessibilityIterators$CharacterTextSegmentIterator;", "FlutterError", "Landroidx/compose/ui/platform/AccessibilityIterators$CharacterTextSegmentIterator;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public static CharacterTextSegmentIterator IsEnabledMessage(Locale p0) {
                if (CharacterTextSegmentIterator.FlutterError == null) {
                    CharacterTextSegmentIterator.FlutterError = new CharacterTextSegmentIterator(p0, null);
                }
                CharacterTextSegmentIterator characterTextSegmentIterator = CharacterTextSegmentIterator.FlutterError;
                Intrinsics.checkNotNull(characterTextSegmentIterator, "");
                return characterTextSegmentIterator;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        private CharacterTextSegmentIterator(Locale locale) {
            this.FlutterError = BreakIterator.getCharacterInstance(locale);
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.AbstractTextSegmentIterator
        public final void IsEnabledMessage(String p0) {
            super.IsEnabledMessage(p0);
            BreakIterator breakIterator = this.FlutterError;
            if (breakIterator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                breakIterator = null;
            }
            breakIterator.setText(p0);
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public final int[] IsEnabledMessageCompanion(int p0) {
            int length = IsEnabledMessage().length();
            if (length <= 0 || p0 >= length) {
                return null;
            }
            if (p0 < 0) {
                p0 = 0;
            }
            do {
                BreakIterator breakIterator = this.FlutterError;
                if (breakIterator == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    breakIterator = null;
                }
                if (breakIterator.isBoundary(p0)) {
                    BreakIterator breakIterator2 = this.FlutterError;
                    if (breakIterator2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        breakIterator2 = null;
                    }
                    int iFollowing = breakIterator2.following(p0);
                    if (iFollowing == -1) {
                        return null;
                    }
                    return ColorUtils(p0, iFollowing);
                }
                BreakIterator breakIterator3 = this.FlutterError;
                if (breakIterator3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    breakIterator3 = null;
                }
                p0 = breakIterator3.following(p0);
            } while (p0 != -1);
            return null;
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public final int[] IsEnabledMessage(int p0) {
            int length = IsEnabledMessage().length();
            if (length <= 0 || p0 <= 0) {
                return null;
            }
            if (p0 > length) {
                p0 = length;
            }
            do {
                BreakIterator breakIterator = this.FlutterError;
                if (breakIterator == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    breakIterator = null;
                }
                if (breakIterator.isBoundary(p0)) {
                    BreakIterator breakIterator2 = this.FlutterError;
                    if (breakIterator2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        breakIterator2 = null;
                    }
                    int iPreceding = breakIterator2.preceding(p0);
                    if (iPreceding == -1) {
                        return null;
                    }
                    return ColorUtils(iPreceding, p0);
                }
                BreakIterator breakIterator3 = this.FlutterError;
                if (breakIterator3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    breakIterator3 = null;
                }
                p0 = breakIterator3.preceding(p0);
            } while (p0 != -1);
            return null;
        }

        public /* synthetic */ CharacterTextSegmentIterator(Locale locale, DefaultConstructorMarker defaultConstructorMarker) {
            this(locale);
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0019\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\tR\u0016\u0010\u0011\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\u0013"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$WordTextSegmentIterator;", "Landroidx/compose/ui/platform/AccessibilityIterators$AbstractTextSegmentIterator;", "Ljava/util/Locale;", "p0", "<init>", "(Ljava/util/Locale;)V", "", "", "IsEnabledMessageCompanion", "(I)[I", "", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "", "ColorUtilsCompanion", "(I)Z", "FlutterError", "Ljava/text/BreakIterator;", "Ljava/text/BreakIterator;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class WordTextSegmentIterator extends AbstractTextSegmentIterator {
        private static WordTextSegmentIterator ColorUtilsCompanion;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int FlutterError = 8;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private BreakIterator FlutterError;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$WordTextSegmentIterator$Companion;", "", "<init>", "()V", "Ljava/util/Locale;", "p0", "Landroidx/compose/ui/platform/AccessibilityIterators$WordTextSegmentIterator;", "IsEnabledMessage", "(Ljava/util/Locale;)Landroidx/compose/ui/platform/AccessibilityIterators$WordTextSegmentIterator;", "ColorUtilsCompanion", "Landroidx/compose/ui/platform/AccessibilityIterators$WordTextSegmentIterator;"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public static WordTextSegmentIterator IsEnabledMessage(Locale p0) {
                if (WordTextSegmentIterator.ColorUtilsCompanion == null) {
                    WordTextSegmentIterator.ColorUtilsCompanion = new WordTextSegmentIterator(p0, null);
                }
                WordTextSegmentIterator wordTextSegmentIterator = WordTextSegmentIterator.ColorUtilsCompanion;
                Intrinsics.checkNotNull(wordTextSegmentIterator, "");
                return wordTextSegmentIterator;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        private WordTextSegmentIterator(Locale locale) {
            this.FlutterError = BreakIterator.getWordInstance(locale);
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.AbstractTextSegmentIterator
        public final void IsEnabledMessage(String p0) {
            super.IsEnabledMessage(p0);
            BreakIterator breakIterator = this.FlutterError;
            if (breakIterator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                breakIterator = null;
            }
            breakIterator.setText(p0);
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public final int[] IsEnabledMessageCompanion(int p0) {
            if (IsEnabledMessage().length() <= 0 || p0 >= IsEnabledMessage().length()) {
                return null;
            }
            if (p0 < 0) {
                p0 = 0;
            }
            do {
                if ((p0 >= 0 && p0 < IsEnabledMessage().length() && Character.isLetterOrDigit(IsEnabledMessage().codePointAt(p0))) || FlutterError(p0)) {
                    BreakIterator breakIterator = this.FlutterError;
                    if (breakIterator == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        breakIterator = null;
                    }
                    int iFollowing = breakIterator.following(p0);
                    if (iFollowing == -1 || !ColorUtilsCompanion(iFollowing)) {
                        return null;
                    }
                    return ColorUtils(p0, iFollowing);
                }
                BreakIterator breakIterator2 = this.FlutterError;
                if (breakIterator2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    breakIterator2 = null;
                }
                p0 = breakIterator2.following(p0);
            } while (p0 != -1);
            return null;
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public final int[] IsEnabledMessage(int p0) {
            int i;
            int length = IsEnabledMessage().length();
            if (length <= 0 || p0 <= 0) {
                return null;
            }
            if (p0 > length) {
                p0 = length;
            }
            while (p0 > 0 && ((p0 - 1 < 0 || i >= IsEnabledMessage().length() || !Character.isLetterOrDigit(IsEnabledMessage().codePointAt(i))) && !ColorUtilsCompanion(p0))) {
                BreakIterator breakIterator = this.FlutterError;
                if (breakIterator == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    breakIterator = null;
                }
                p0 = breakIterator.preceding(p0);
                if (p0 == -1) {
                    return null;
                }
            }
            BreakIterator breakIterator2 = this.FlutterError;
            if (breakIterator2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                breakIterator2 = null;
            }
            int iPreceding = breakIterator2.preceding(p0);
            if (iPreceding == -1 || !FlutterError(iPreceding)) {
                return null;
            }
            return ColorUtils(iPreceding, p0);
        }

        private final boolean ColorUtilsCompanion(int p0) {
            int i;
            return p0 > 0 && (i = p0 + (-1)) >= 0 && i < IsEnabledMessage().length() && Character.isLetterOrDigit(IsEnabledMessage().codePointAt(i)) && (p0 == IsEnabledMessage().length() || p0 < 0 || p0 >= IsEnabledMessage().length() || !Character.isLetterOrDigit(IsEnabledMessage().codePointAt(p0)));
        }

        private final boolean FlutterError(int p0) {
            int i;
            return p0 >= 0 && p0 < IsEnabledMessage().length() && Character.isLetterOrDigit(IsEnabledMessage().codePointAt(p0)) && (p0 == 0 || (i = p0 - 1) < 0 || i >= IsEnabledMessage().length() || !Character.isLetterOrDigit(IsEnabledMessage().codePointAt(i)));
        }

        public /* synthetic */ WordTextSegmentIterator(Locale locale, DefaultConstructorMarker defaultConstructorMarker) {
            this(locale);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\b"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$ParagraphTextSegmentIterator;", "Landroidx/compose/ui/platform/AccessibilityIterators$AbstractTextSegmentIterator;", "<init>", "()V", "", "p0", "", "IsEnabledMessageCompanion", "(I)[I", "", "ColorUtilsCompanion", "(I)Z", "ColorUtils", "IsEnabledMessage", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ParagraphTextSegmentIterator extends AbstractTextSegmentIterator {
        private static ParagraphTextSegmentIterator ColorUtilsCompanion;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$ParagraphTextSegmentIterator$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/platform/AccessibilityIterators$ParagraphTextSegmentIterator;", "ColorUtils", "()Landroidx/compose/ui/platform/AccessibilityIterators$ParagraphTextSegmentIterator;", "ColorUtilsCompanion", "Landroidx/compose/ui/platform/AccessibilityIterators$ParagraphTextSegmentIterator;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public static ParagraphTextSegmentIterator ColorUtils() {
                if (ParagraphTextSegmentIterator.ColorUtilsCompanion == null) {
                    ParagraphTextSegmentIterator.ColorUtilsCompanion = new ParagraphTextSegmentIterator(null);
                }
                ParagraphTextSegmentIterator paragraphTextSegmentIterator = ParagraphTextSegmentIterator.ColorUtilsCompanion;
                Intrinsics.checkNotNull(paragraphTextSegmentIterator, "");
                return paragraphTextSegmentIterator;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        private ParagraphTextSegmentIterator() {
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public final int[] IsEnabledMessageCompanion(int p0) {
            int length = IsEnabledMessage().length();
            if (length <= 0 || p0 >= length) {
                return null;
            }
            if (p0 < 0) {
                p0 = 0;
            }
            while (p0 < length && IsEnabledMessage().charAt(p0) == '\n' && !ColorUtils(p0)) {
                p0++;
            }
            if (p0 >= length) {
                return null;
            }
            int i = p0 + 1;
            while (i < length && !ColorUtilsCompanion(i)) {
                i++;
            }
            return ColorUtils(p0, i);
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public final int[] IsEnabledMessage(int p0) {
            int length = IsEnabledMessage().length();
            if (length <= 0 || p0 <= 0) {
                return null;
            }
            if (p0 > length) {
                p0 = length;
            }
            while (p0 > 0 && IsEnabledMessage().charAt(p0 - 1) == '\n' && !ColorUtilsCompanion(p0)) {
                p0--;
            }
            if (p0 <= 0) {
                return null;
            }
            int i = p0 - 1;
            while (i > 0 && !ColorUtils(i)) {
                i--;
            }
            return ColorUtils(i, p0);
        }

        private final boolean ColorUtils(int p0) {
            return IsEnabledMessage().charAt(p0) != '\n' && (p0 == 0 || IsEnabledMessage().charAt(p0 - 1) == '\n');
        }

        private final boolean ColorUtilsCompanion(int p0) {
            return p0 > 0 && IsEnabledMessage().charAt(p0 + (-1)) != '\n' && (p0 == IsEnabledMessage().length() || IsEnabledMessage().charAt(p0) == '\n');
        }

        public /* synthetic */ ParagraphTextSegmentIterator(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000e¢\u0006\u0004\b\u000b\u0010\u0010J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\bR\u0016\u0010\u0014\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$LineTextSegmentIterator;", "Landroidx/compose/ui/platform/AccessibilityIterators$AbstractTextSegmentIterator;", "<init>", "()V", "", "p0", "", "IsEnabledMessageCompanion", "(I)[I", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "p1", "ColorUtils", "(ILandroidx/compose/ui/text/style/ResolvedTextDirection;)I", "", "Landroidx/compose/ui/text/TextLayoutResult;", "", "(Ljava/lang/String;Landroidx/compose/ui/text/TextLayoutResult;)V", "IsEnabledMessage", "ToggleMessage", "Landroidx/compose/ui/text/TextLayoutResult;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class LineTextSegmentIterator extends AbstractTextSegmentIterator {
        private static LineTextSegmentIterator ColorUtilsCompanion;

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        private TextLayoutResult ColorUtilsCompanion;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int ColorUtils = 8;
        private static final ResolvedTextDirection FlutterError = ResolvedTextDirection.Rtl;
        private static final ResolvedTextDirection IsEnabledMessage = ResolvedTextDirection.Ltr;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0005\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$LineTextSegmentIterator$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/platform/AccessibilityIterators$LineTextSegmentIterator;", "ColorUtils", "()Landroidx/compose/ui/platform/AccessibilityIterators$LineTextSegmentIterator;", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "IsEnabledMessage", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "FlutterError", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Landroidx/compose/ui/platform/AccessibilityIterators$LineTextSegmentIterator;"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public static LineTextSegmentIterator ColorUtils() {
                if (LineTextSegmentIterator.ColorUtilsCompanion == null) {
                    LineTextSegmentIterator.ColorUtilsCompanion = new LineTextSegmentIterator(null);
                }
                LineTextSegmentIterator lineTextSegmentIterator = LineTextSegmentIterator.ColorUtilsCompanion;
                Intrinsics.checkNotNull(lineTextSegmentIterator, "");
                return lineTextSegmentIterator;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        private LineTextSegmentIterator() {
        }

        public final void ColorUtils(String p0, TextLayoutResult p1) {
            ColorUtilsCompanion(p0);
            this.ColorUtilsCompanion = p1;
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public final int[] IsEnabledMessageCompanion(int p0) {
            int iWakelockPlusApiCompanion;
            if (IsEnabledMessage().length() <= 0 || p0 >= IsEnabledMessage().length()) {
                return null;
            }
            if (p0 >= 0) {
                TextLayoutResult textLayoutResult = this.ColorUtilsCompanion;
                if (textLayoutResult == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    textLayoutResult = null;
                }
                int iWakelockPlusApiCompanion2 = textLayoutResult.FlutterError.WakelockPlusApiCompanion(p0);
                iWakelockPlusApiCompanion = ColorUtils(iWakelockPlusApiCompanion2, FlutterError) == p0 ? iWakelockPlusApiCompanion2 : iWakelockPlusApiCompanion2 + 1;
            } else {
                TextLayoutResult textLayoutResult2 = this.ColorUtilsCompanion;
                if (textLayoutResult2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    textLayoutResult2 = null;
                }
                iWakelockPlusApiCompanion = textLayoutResult2.FlutterError.WakelockPlusApiCompanion(0);
            }
            TextLayoutResult textLayoutResult3 = this.ColorUtilsCompanion;
            if (textLayoutResult3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                textLayoutResult3 = null;
            }
            if (iWakelockPlusApiCompanion >= textLayoutResult3.FlutterError.getFlutterError()) {
                return null;
            }
            return ColorUtils(ColorUtils(iWakelockPlusApiCompanion, FlutterError), ColorUtils(iWakelockPlusApiCompanion, IsEnabledMessage) + 1);
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public final int[] IsEnabledMessage(int p0) {
            int iWakelockPlusApiCompanion;
            if (IsEnabledMessage().length() <= 0 || p0 <= 0) {
                return null;
            }
            if (p0 <= IsEnabledMessage().length()) {
                TextLayoutResult textLayoutResult = this.ColorUtilsCompanion;
                if (textLayoutResult == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    textLayoutResult = null;
                }
                int iWakelockPlusApiCompanion2 = textLayoutResult.FlutterError.WakelockPlusApiCompanion(p0);
                iWakelockPlusApiCompanion = ColorUtils(iWakelockPlusApiCompanion2, IsEnabledMessage) + 1 == p0 ? iWakelockPlusApiCompanion2 : iWakelockPlusApiCompanion2 - 1;
            } else {
                TextLayoutResult textLayoutResult2 = this.ColorUtilsCompanion;
                if (textLayoutResult2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    textLayoutResult2 = null;
                }
                iWakelockPlusApiCompanion = textLayoutResult2.FlutterError.WakelockPlusApiCompanion(IsEnabledMessage().length());
            }
            if (iWakelockPlusApiCompanion < 0) {
                return null;
            }
            return ColorUtils(ColorUtils(iWakelockPlusApiCompanion, FlutterError), ColorUtils(iWakelockPlusApiCompanion, IsEnabledMessage) + 1);
        }

        private final int ColorUtils(int p0, ResolvedTextDirection p1) {
            TextLayoutResult textLayoutResult = this.ColorUtilsCompanion;
            TextLayoutResult textLayoutResult2 = null;
            if (textLayoutResult == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                textLayoutResult = null;
            }
            int iMessages_gKt = textLayoutResult.FlutterError.Messages_gKt(p0);
            TextLayoutResult textLayoutResult3 = this.ColorUtilsCompanion;
            if (textLayoutResult3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                textLayoutResult3 = null;
            }
            if (p1 != textLayoutResult3.FlutterError.WakelockPlusApiCompanioncodec2(iMessages_gKt)) {
                TextLayoutResult textLayoutResult4 = this.ColorUtilsCompanion;
                if (textLayoutResult4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    textLayoutResult2 = textLayoutResult4;
                }
                return textLayoutResult2.FlutterError.Messages_gKt(p0);
            }
            TextLayoutResult textLayoutResult5 = this.ColorUtilsCompanion;
            if (textLayoutResult5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                textLayoutResult2 = textLayoutResult5;
            }
            return textLayoutResult2.FlutterError.FlutterError(p0, false) - 1;
        }

        public /* synthetic */ LineTextSegmentIterator(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\bR\u0016\u0010\u000b\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0014\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$PageTextSegmentIterator;", "Landroidx/compose/ui/platform/AccessibilityIterators$AbstractTextSegmentIterator;", "<init>", "()V", "", "p0", "", "IsEnabledMessageCompanion", "(I)[I", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "p1", "ColorUtilsCompanion", "(ILandroidx/compose/ui/text/style/ResolvedTextDirection;)I", "", "Landroidx/compose/ui/text/TextLayoutResult;", "Landroidx/compose/ui/semantics/SemanticsNode;", "p2", "", "ColorUtils", "(Ljava/lang/String;Landroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/semantics/SemanticsNode;)V", "IsEnabledMessage", "WakelockPlusApiCompanion", "Landroidx/compose/ui/text/TextLayoutResult;", "ToggleMessage", "Landroidx/compose/ui/semantics/SemanticsNode;", "Landroid/graphics/Rect;", "WakelockPlusApi", "Landroid/graphics/Rect;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class PageTextSegmentIterator extends AbstractTextSegmentIterator {
        private static PageTextSegmentIterator IsEnabledMessage;

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        private SemanticsNode ColorUtils;

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        private Rect IsEnabledMessage;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        private TextLayoutResult ColorUtilsCompanion;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int ColorUtils = 8;
        private static final ResolvedTextDirection ColorUtilsCompanion = ResolvedTextDirection.Rtl;
        private static final ResolvedTextDirection FlutterError = ResolvedTextDirection.Ltr;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\f"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityIterators$PageTextSegmentIterator$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/platform/AccessibilityIterators$PageTextSegmentIterator;", "IsEnabledMessage", "()Landroidx/compose/ui/platform/AccessibilityIterators$PageTextSegmentIterator;", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "FlutterError", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "ColorUtils", "ColorUtilsCompanion", "Landroidx/compose/ui/platform/AccessibilityIterators$PageTextSegmentIterator;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public static PageTextSegmentIterator IsEnabledMessage() {
                if (PageTextSegmentIterator.IsEnabledMessage == null) {
                    PageTextSegmentIterator.IsEnabledMessage = new PageTextSegmentIterator(null);
                }
                PageTextSegmentIterator pageTextSegmentIterator = PageTextSegmentIterator.IsEnabledMessage;
                Intrinsics.checkNotNull(pageTextSegmentIterator, "");
                return pageTextSegmentIterator;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        private PageTextSegmentIterator() {
            this.IsEnabledMessage = new Rect();
        }

        public final void ColorUtils(String p0, TextLayoutResult p1, SemanticsNode p2) {
            ColorUtilsCompanion(p0);
            this.ColorUtilsCompanion = p1;
            this.ColorUtils = p2;
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public final int[] IsEnabledMessageCompanion(int p0) {
            int flutterError;
            TextLayoutResult textLayoutResult = null;
            if (IsEnabledMessage().length() <= 0 || p0 >= IsEnabledMessage().length()) {
                return null;
            }
            try {
                SemanticsNode semanticsNode = this.ColorUtils;
                if (semanticsNode == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    semanticsNode = null;
                }
                androidx.compose.ui.geometry.Rect rectColorUtils = semanticsNode.ColorUtils();
                int iRoundToInt = MathKt.roundToInt(rectColorUtils.IsEnabledMessage - rectColorUtils.FlutterError);
                int iCoerceAtLeast = RangesKt.coerceAtLeast(0, p0);
                TextLayoutResult textLayoutResult2 = this.ColorUtilsCompanion;
                if (textLayoutResult2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    textLayoutResult2 = null;
                }
                int iWakelockPlusApiCompanion = textLayoutResult2.FlutterError.WakelockPlusApiCompanion(iCoerceAtLeast);
                TextLayoutResult textLayoutResult3 = this.ColorUtilsCompanion;
                if (textLayoutResult3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    textLayoutResult3 = null;
                }
                float fWakelockPlusApiCompanionExternalSyntheticLambda0 = textLayoutResult3.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0(iWakelockPlusApiCompanion) + iRoundToInt;
                TextLayoutResult textLayoutResult4 = this.ColorUtilsCompanion;
                if (textLayoutResult4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    textLayoutResult4 = null;
                }
                TextLayoutResult textLayoutResult5 = this.ColorUtilsCompanion;
                if (textLayoutResult5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    textLayoutResult5 = null;
                }
                if (fWakelockPlusApiCompanionExternalSyntheticLambda0 < textLayoutResult4.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0(textLayoutResult5.FlutterError.getFlutterError() - 1)) {
                    TextLayoutResult textLayoutResult6 = this.ColorUtilsCompanion;
                    if (textLayoutResult6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                    } else {
                        textLayoutResult = textLayoutResult6;
                    }
                    flutterError = textLayoutResult.FlutterError.ColorUtils(fWakelockPlusApiCompanionExternalSyntheticLambda0);
                } else {
                    TextLayoutResult textLayoutResult7 = this.ColorUtilsCompanion;
                    if (textLayoutResult7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                    } else {
                        textLayoutResult = textLayoutResult7;
                    }
                    flutterError = textLayoutResult.FlutterError.getFlutterError();
                }
                return ColorUtils(iCoerceAtLeast, ColorUtilsCompanion(flutterError - 1, FlutterError) + 1);
            } catch (IllegalStateException unused) {
                return null;
            }
        }

        @Override // androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator
        public final int[] IsEnabledMessage(int p0) {
            int iColorUtils;
            TextLayoutResult textLayoutResult = null;
            if (IsEnabledMessage().length() <= 0 || p0 <= 0) {
                return null;
            }
            try {
                SemanticsNode semanticsNode = this.ColorUtils;
                if (semanticsNode == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    semanticsNode = null;
                }
                androidx.compose.ui.geometry.Rect rectColorUtils = semanticsNode.ColorUtils();
                int iRoundToInt = MathKt.roundToInt(rectColorUtils.IsEnabledMessage - rectColorUtils.FlutterError);
                int iCoerceAtMost = RangesKt.coerceAtMost(IsEnabledMessage().length(), p0);
                TextLayoutResult textLayoutResult2 = this.ColorUtilsCompanion;
                if (textLayoutResult2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    textLayoutResult2 = null;
                }
                int iWakelockPlusApiCompanion = textLayoutResult2.FlutterError.WakelockPlusApiCompanion(iCoerceAtMost);
                TextLayoutResult textLayoutResult3 = this.ColorUtilsCompanion;
                if (textLayoutResult3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    textLayoutResult3 = null;
                }
                float fWakelockPlusApiCompanionExternalSyntheticLambda0 = textLayoutResult3.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0(iWakelockPlusApiCompanion) - iRoundToInt;
                if (fWakelockPlusApiCompanionExternalSyntheticLambda0 > 0.0f) {
                    TextLayoutResult textLayoutResult4 = this.ColorUtilsCompanion;
                    if (textLayoutResult4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                    } else {
                        textLayoutResult = textLayoutResult4;
                    }
                    iColorUtils = textLayoutResult.FlutterError.ColorUtils(fWakelockPlusApiCompanionExternalSyntheticLambda0);
                } else {
                    iColorUtils = 0;
                }
                if (iCoerceAtMost == IsEnabledMessage().length() && iColorUtils < iWakelockPlusApiCompanion) {
                    iColorUtils++;
                }
                return ColorUtils(ColorUtilsCompanion(iColorUtils, ColorUtilsCompanion), iCoerceAtMost);
            } catch (IllegalStateException unused) {
                return null;
            }
        }

        private final int ColorUtilsCompanion(int p0, ResolvedTextDirection p1) {
            TextLayoutResult textLayoutResult = this.ColorUtilsCompanion;
            TextLayoutResult textLayoutResult2 = null;
            if (textLayoutResult == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                textLayoutResult = null;
            }
            int iMessages_gKt = textLayoutResult.FlutterError.Messages_gKt(p0);
            TextLayoutResult textLayoutResult3 = this.ColorUtilsCompanion;
            if (textLayoutResult3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                textLayoutResult3 = null;
            }
            if (p1 != textLayoutResult3.FlutterError.WakelockPlusApiCompanioncodec2(iMessages_gKt)) {
                TextLayoutResult textLayoutResult4 = this.ColorUtilsCompanion;
                if (textLayoutResult4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    textLayoutResult2 = textLayoutResult4;
                }
                return textLayoutResult2.FlutterError.Messages_gKt(p0);
            }
            TextLayoutResult textLayoutResult5 = this.ColorUtilsCompanion;
            if (textLayoutResult5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                textLayoutResult2 = textLayoutResult5;
            }
            return textLayoutResult2.FlutterError.FlutterError(p0, false) - 1;
        }

        public /* synthetic */ PageTextSegmentIterator(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
