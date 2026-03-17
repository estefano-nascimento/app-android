package org.apache.commons.codec.language.bm;

import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Pattern;
import org.apache.commons.codec.language.bm.Languages;

/* JADX INFO: loaded from: classes11.dex */
public class Rule {
    final PhonemeExpr ColorUtilsCompanion;
    final String FlutterError;
    private final RPattern IsEnabledMessage;
    private final RPattern Messages_gKt;
    public static final RPattern IsEnabledMessageCompanion = new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.1
        @Override // org.apache.commons.codec.language.bm.Rule.RPattern
        public final boolean ColorUtilsCompanion(CharSequence charSequence) {
            return true;
        }
    };
    private static final Map<NameType, Map<RuleType, Map<String, Map<String, List<Rule>>>>> ColorUtils = new EnumMap(NameType.class);

    public interface PhonemeExpr {
        Iterable<Phoneme> FlutterError();
    }

    public interface RPattern {
        boolean ColorUtilsCompanion(CharSequence charSequence);
    }

    public static final class Phoneme implements PhonemeExpr {
        public static final Comparator<Phoneme> ColorUtilsCompanion = new Comparator<Phoneme>() { // from class: org.apache.commons.codec.language.bm.Rule.Phoneme.1
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Phoneme phoneme, Phoneme phoneme2) {
                Phoneme phoneme3 = phoneme;
                Phoneme phoneme4 = phoneme2;
                for (int i = 0; i < phoneme3.IsEnabledMessageCompanion.length(); i++) {
                    if (i >= phoneme4.IsEnabledMessageCompanion.length()) {
                        return 1;
                    }
                    int iCharAt = phoneme3.IsEnabledMessageCompanion.charAt(i) - phoneme4.IsEnabledMessageCompanion.charAt(i);
                    if (iCharAt != 0) {
                        return iCharAt;
                    }
                }
                return phoneme3.IsEnabledMessageCompanion.length() < phoneme4.IsEnabledMessageCompanion.length() ? -1 : 0;
            }
        };
        final Languages.LanguageSet IsEnabledMessage;
        final StringBuilder IsEnabledMessageCompanion;

        public Phoneme(CharSequence charSequence, Languages.LanguageSet languageSet) {
            this.IsEnabledMessageCompanion = new StringBuilder(charSequence);
            this.IsEnabledMessage = languageSet;
        }

        public Phoneme(Phoneme phoneme, Phoneme phoneme2, Languages.LanguageSet languageSet) {
            this(phoneme.IsEnabledMessageCompanion, languageSet);
            this.IsEnabledMessageCompanion.append((CharSequence) phoneme2.IsEnabledMessageCompanion);
        }

        @Override // org.apache.commons.codec.language.bm.Rule.PhonemeExpr
        public final Iterable<Phoneme> FlutterError() {
            return Collections.singleton(this);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.IsEnabledMessageCompanion.toString());
            sb.append("[");
            sb.append(this.IsEnabledMessage);
            sb.append("]");
            return sb.toString();
        }
    }

    public static final class PhonemeList implements PhonemeExpr {
        private final List<Phoneme> FlutterError;

        public PhonemeList(List<Phoneme> list) {
            this.FlutterError = list;
        }

        @Override // org.apache.commons.codec.language.bm.Rule.PhonemeExpr
        public final /* bridge */ /* synthetic */ Iterable FlutterError() {
            return this.FlutterError;
        }
    }

    static {
        for (NameType nameType : NameType.values()) {
            EnumMap enumMap = new EnumMap(RuleType.class);
            for (RuleType ruleType : RuleType.values()) {
                HashMap map = new HashMap();
                for (String str : Languages.IsEnabledMessageCompanion(nameType).ColorUtils) {
                    try {
                        map.put(str, IsEnabledMessageCompanion(ColorUtilsCompanion(nameType, ruleType, str), String.format("org/apache/commons/codec/language/bm/%s_%s_%s.txt", nameType.IsEnabledMessage, ruleType.IsEnabledMessageCompanion, str)));
                    } catch (IllegalStateException e) {
                        StringBuilder sb = new StringBuilder("Problem processing ");
                        sb.append(String.format("org/apache/commons/codec/language/bm/%s_%s_%s.txt", nameType.IsEnabledMessage, ruleType.IsEnabledMessageCompanion, str));
                        throw new IllegalStateException(sb.toString(), e);
                    }
                }
                if (!ruleType.equals(RuleType.RULES)) {
                    map.put("common", IsEnabledMessageCompanion(ColorUtilsCompanion(nameType, ruleType, "common"), String.format("org/apache/commons/codec/language/bm/%s_%s_%s.txt", nameType.IsEnabledMessage, ruleType.IsEnabledMessageCompanion, "common")));
                }
                enumMap.put(ruleType, Collections.unmodifiableMap(map));
            }
            ColorUtils.put(nameType, Collections.unmodifiableMap(enumMap));
        }
    }

    public static Map<String, List<Rule>> FlutterError(NameType nameType, RuleType ruleType, Languages.LanguageSet languageSet) {
        return ColorUtils(nameType, ruleType, languageSet.IsEnabledMessage() ? languageSet.ColorUtils() : "any");
    }

    public static Map<String, List<Rule>> ColorUtils(NameType nameType, RuleType ruleType, String str) {
        Map<String, List<Rule>> map = ColorUtils.get(nameType).get(ruleType).get(str);
        if (map != null) {
            return map;
        }
        throw new IllegalArgumentException(String.format("No rules found for %s, %s, %s.", nameType.IsEnabledMessage, ruleType.IsEnabledMessageCompanion, str));
    }

    private static Phoneme ColorUtilsCompanion(String str) {
        int iIndexOf = str.indexOf("[");
        if (iIndexOf >= 0) {
            if (!str.endsWith("]")) {
                throw new IllegalArgumentException("Phoneme expression contains a '[' but does not end in ']'");
            }
            return new Phoneme(str.substring(0, iIndexOf), Languages.LanguageSet.IsEnabledMessage(new HashSet(Arrays.asList(str.substring(iIndexOf + 1, str.length() - 1).split("[+]")))));
        }
        return new Phoneme(str, Languages.FlutterError);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.Map<java.lang.String, java.util.List<org.apache.commons.codec.language.bm.Rule>> IsEnabledMessageCompanion(java.util.Scanner r20, java.lang.String r21) {
        /*
            Method dump skipped, instruction units count: 474
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.language.bm.Rule.IsEnabledMessageCompanion(java.util.Scanner, java.lang.String):java.util.Map");
    }

    private static RPattern IsEnabledMessage(String str) {
        boolean zStartsWith = str.startsWith("^");
        boolean zEndsWith = str.endsWith("$");
        int length = str.length();
        if (zEndsWith) {
            length--;
        }
        final String strSubstring = str.substring(zStartsWith ? 1 : 0, length);
        if (strSubstring.contains("[")) {
            boolean zStartsWith2 = strSubstring.startsWith("[");
            boolean zEndsWith2 = strSubstring.endsWith("]");
            if (zStartsWith2 && zEndsWith2) {
                final String strSubstring2 = strSubstring.substring(1, strSubstring.length() - 1);
                if (!strSubstring2.contains("[")) {
                    boolean zStartsWith3 = strSubstring2.startsWith("^");
                    if (zStartsWith3) {
                        strSubstring2 = strSubstring2.substring(1);
                    }
                    final boolean z = !zStartsWith3;
                    if (zStartsWith && zEndsWith) {
                        return new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.7
                            @Override // org.apache.commons.codec.language.bm.Rule.RPattern
                            public final boolean ColorUtilsCompanion(CharSequence charSequence) {
                                return charSequence.length() == 1 && Rule.FlutterError((CharSequence) strSubstring2, charSequence.charAt(0)) == z;
                            }
                        };
                    }
                    if (zStartsWith) {
                        return new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.8
                            @Override // org.apache.commons.codec.language.bm.Rule.RPattern
                            public final boolean ColorUtilsCompanion(CharSequence charSequence) {
                                return charSequence.length() > 0 && Rule.FlutterError((CharSequence) strSubstring2, charSequence.charAt(0)) == z;
                            }
                        };
                    }
                    if (zEndsWith) {
                        return new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.9
                            @Override // org.apache.commons.codec.language.bm.Rule.RPattern
                            public final boolean ColorUtilsCompanion(CharSequence charSequence) {
                                return charSequence.length() > 0 && Rule.FlutterError((CharSequence) strSubstring2, charSequence.charAt(charSequence.length() - 1)) == z;
                            }
                        };
                    }
                }
            }
        } else {
            if (zStartsWith && zEndsWith) {
                if (strSubstring.length() == 0) {
                    return new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.3
                        @Override // org.apache.commons.codec.language.bm.Rule.RPattern
                        public final boolean ColorUtilsCompanion(CharSequence charSequence) {
                            return charSequence.length() == 0;
                        }
                    };
                }
                return new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.4
                    @Override // org.apache.commons.codec.language.bm.Rule.RPattern
                    public final boolean ColorUtilsCompanion(CharSequence charSequence) {
                        return charSequence.equals(strSubstring);
                    }
                };
            }
            if ((zStartsWith || zEndsWith) && strSubstring.length() == 0) {
                return IsEnabledMessageCompanion;
            }
            if (zStartsWith) {
                return new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.5
                    @Override // org.apache.commons.codec.language.bm.Rule.RPattern
                    public final boolean ColorUtilsCompanion(CharSequence charSequence) {
                        return Rule.ColorUtils(charSequence, strSubstring);
                    }
                };
            }
            if (zEndsWith) {
                return new RPattern() { // from class: org.apache.commons.codec.language.bm.Rule.6
                    @Override // org.apache.commons.codec.language.bm.Rule.RPattern
                    public final boolean ColorUtilsCompanion(CharSequence charSequence) {
                        return Rule.IsEnabledMessageCompanion(charSequence, strSubstring);
                    }
                };
            }
        }
        return new RPattern(str) { // from class: org.apache.commons.codec.language.bm.Rule.10
            Pattern ColorUtils;
            final /* synthetic */ String IsEnabledMessageCompanion;

            {
                this.IsEnabledMessageCompanion = str;
                this.ColorUtils = Pattern.compile(str);
            }

            @Override // org.apache.commons.codec.language.bm.Rule.RPattern
            public final boolean ColorUtilsCompanion(CharSequence charSequence) {
                return this.ColorUtils.matcher(charSequence).find();
            }
        };
    }

    private static String FlutterError(String str) {
        if (str.startsWith("\"")) {
            str = str.substring(1);
        }
        return str.endsWith("\"") ? str.substring(0, str.length() - 1) : str;
    }

    public Rule(String str, String str2, String str3, PhonemeExpr phonemeExpr) {
        this.FlutterError = str;
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append("$");
        this.IsEnabledMessage = IsEnabledMessage(sb.toString());
        StringBuilder sb2 = new StringBuilder("^");
        sb2.append(str3);
        this.Messages_gKt = IsEnabledMessage(sb2.toString());
        this.ColorUtilsCompanion = phonemeExpr;
    }

    public final boolean FlutterError(CharSequence charSequence, int i) {
        if (i < 0) {
            throw new IndexOutOfBoundsException("Can not match pattern at negative indexes");
        }
        int length = this.FlutterError.length() + i;
        if (length <= charSequence.length() && charSequence.subSequence(i, length).equals(this.FlutterError) && this.Messages_gKt.ColorUtilsCompanion(charSequence.subSequence(length, charSequence.length()))) {
            return this.IsEnabledMessage.ColorUtilsCompanion(charSequence.subSequence(0, i));
        }
        return false;
    }

    static /* synthetic */ boolean ColorUtils(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence2.length() > charSequence.length()) {
            return false;
        }
        for (int i = 0; i < charSequence2.length(); i++) {
            if (charSequence.charAt(i) != charSequence2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    static /* synthetic */ boolean IsEnabledMessageCompanion(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence2.length() > charSequence.length()) {
            return false;
        }
        int length = charSequence.length() - 1;
        for (int length2 = charSequence2.length() - 1; length2 >= 0; length2--) {
            if (charSequence.charAt(length) != charSequence2.charAt(length2)) {
                return false;
            }
            length--;
        }
        return true;
    }

    static /* synthetic */ boolean FlutterError(CharSequence charSequence, char c) {
        for (int i = 0; i < charSequence.length(); i++) {
            if (charSequence.charAt(i) == c) {
                return true;
            }
        }
        return false;
    }

    private static Scanner ColorUtilsCompanion(NameType nameType, RuleType ruleType, String str) {
        String str2 = String.format("org/apache/commons/codec/language/bm/%s_%s_%s.txt", nameType.IsEnabledMessage, ruleType.IsEnabledMessageCompanion, str);
        InputStream resourceAsStream = Languages.class.getClassLoader().getResourceAsStream(str2);
        if (resourceAsStream == null) {
            StringBuilder sb = new StringBuilder("Unable to load resource: ");
            sb.append(str2);
            throw new IllegalArgumentException(sb.toString());
        }
        return new Scanner(resourceAsStream, "UTF-8");
    }
}
