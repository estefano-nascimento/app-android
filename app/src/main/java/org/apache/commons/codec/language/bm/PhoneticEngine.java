package org.apache.commons.codec.language.bm;

import com.dynatrace.android.agent.Global;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import org.apache.commons.codec.language.bm.Languages;
import org.apache.commons.codec.language.bm.Rule;

/* JADX INFO: loaded from: classes11.dex */
public class PhoneticEngine {
    private static final Map<NameType, Set<String>> FlutterError;
    private final int ColorUtils;
    private final NameType ColorUtilsCompanion;
    final Lang IsEnabledMessage;
    private final boolean IsEnabledMessageCompanion;
    private final RuleType Messages_gKt;

    static final class PhonemeBuilder {
        final Set<Rule.Phoneme> IsEnabledMessageCompanion;

        /* synthetic */ PhonemeBuilder(Set set, byte b) {
            this((Set<Rule.Phoneme>) set);
        }

        public static PhonemeBuilder ColorUtils(Languages.LanguageSet languageSet) {
            return new PhonemeBuilder(new Rule.Phoneme("", languageSet));
        }

        private PhonemeBuilder(Rule.Phoneme phoneme) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            this.IsEnabledMessageCompanion = linkedHashSet;
            linkedHashSet.add(phoneme);
        }

        private PhonemeBuilder(Set<Rule.Phoneme> set) {
            this.IsEnabledMessageCompanion = set;
        }

        public final void ColorUtilsCompanion(Rule.PhonemeExpr phonemeExpr, int i) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(i);
            loop0: for (Rule.Phoneme phoneme : this.IsEnabledMessageCompanion) {
                for (Rule.Phoneme phoneme2 : phonemeExpr.FlutterError()) {
                    Languages.LanguageSet languageSetColorUtils = phoneme.IsEnabledMessage.ColorUtils(phoneme2.IsEnabledMessage);
                    if (!languageSetColorUtils.FlutterError()) {
                        Rule.Phoneme phoneme3 = new Rule.Phoneme(phoneme, phoneme2, languageSetColorUtils);
                        if (linkedHashSet.size() < i) {
                            linkedHashSet.add(phoneme3);
                            if (linkedHashSet.size() >= i) {
                                break loop0;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            this.IsEnabledMessageCompanion.clear();
            this.IsEnabledMessageCompanion.addAll(linkedHashSet);
        }

        public final String IsEnabledMessageCompanion() {
            StringBuilder sb = new StringBuilder();
            for (Rule.Phoneme phoneme : this.IsEnabledMessageCompanion) {
                if (sb.length() > 0) {
                    sb.append("|");
                }
                sb.append((CharSequence) phoneme.IsEnabledMessageCompanion);
            }
            return sb.toString();
        }
    }

    static final class RulesApplication {
        private final Map<String, List<Rule>> ColorUtils;
        int ColorUtilsCompanion;
        boolean FlutterError;
        private final CharSequence IsEnabledMessage;
        PhonemeBuilder IsEnabledMessageCompanion;
        private final int WakelockPlusApiCompanion;

        public RulesApplication(Map<String, List<Rule>> map, CharSequence charSequence, PhonemeBuilder phonemeBuilder, int i, int i2) {
            if (map == null) {
                throw new NullPointerException("The finalRules argument must not be null");
            }
            this.ColorUtils = map;
            this.IsEnabledMessageCompanion = phonemeBuilder;
            this.IsEnabledMessage = charSequence;
            this.ColorUtilsCompanion = i;
            this.WakelockPlusApiCompanion = i2;
        }

        public final RulesApplication ColorUtilsCompanion() {
            int i;
            this.FlutterError = false;
            Map<String, List<Rule>> map = this.ColorUtils;
            CharSequence charSequence = this.IsEnabledMessage;
            int i2 = this.ColorUtilsCompanion;
            List<Rule> list = map.get(charSequence.subSequence(i2, i2 + 1));
            if (list != null) {
                Iterator<Rule> it = list.iterator();
                i = 1;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Rule next = it.next();
                    int length = next.FlutterError.length();
                    if (next.FlutterError(this.IsEnabledMessage, this.ColorUtilsCompanion)) {
                        this.IsEnabledMessageCompanion.ColorUtilsCompanion(next.ColorUtilsCompanion, this.WakelockPlusApiCompanion);
                        this.FlutterError = true;
                        i = length;
                        break;
                    }
                    i = length;
                }
            } else {
                i = 1;
            }
            this.ColorUtilsCompanion += this.FlutterError ? i : 1;
            return this;
        }
    }

    static {
        EnumMap enumMap = new EnumMap(NameType.class);
        FlutterError = enumMap;
        enumMap.put(NameType.ASHKENAZI, Collections.unmodifiableSet(new HashSet(Arrays.asList("bar", "ben", "da", "de", "van", "von"))));
        enumMap.put(NameType.SEPHARDIC, Collections.unmodifiableSet(new HashSet(Arrays.asList("al", "el", "da", "dal", "de", "del", "dela", "de la", "della", "des", "di", "do", "dos", "du", "van", "von"))));
        enumMap.put(NameType.GENERIC, Collections.unmodifiableSet(new HashSet(Arrays.asList("da", "dal", "de", "del", "dela", "de la", "della", "des", "di", "do", "dos", "du", "van", "von"))));
    }

    private static String IsEnabledMessageCompanion(Iterable<String> iterable, String str) {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = iterable.iterator();
        if (it.hasNext()) {
            sb.append(it.next());
        }
        while (it.hasNext()) {
            sb.append(str);
            sb.append(it.next());
        }
        return sb.toString();
    }

    public PhoneticEngine(NameType nameType, RuleType ruleType) {
        this(nameType, ruleType, true);
    }

    private PhoneticEngine(NameType nameType, RuleType ruleType, boolean z) {
        if (ruleType == RuleType.RULES) {
            StringBuilder sb = new StringBuilder("ruleType must not be ");
            sb.append(RuleType.RULES);
            throw new IllegalArgumentException(sb.toString());
        }
        this.ColorUtilsCompanion = nameType;
        this.Messages_gKt = ruleType;
        this.IsEnabledMessageCompanion = true;
        this.IsEnabledMessage = Lang.FlutterError(nameType);
        this.ColorUtils = 20;
    }

    private PhonemeBuilder FlutterError(PhonemeBuilder phonemeBuilder, Map<String, List<Rule>> map) {
        if (map == null) {
            throw new NullPointerException("finalRules can not be null");
        }
        if (map.isEmpty()) {
            return phonemeBuilder;
        }
        TreeMap treeMap = new TreeMap(Rule.Phoneme.ColorUtilsCompanion);
        Iterator<Rule.Phoneme> it = phonemeBuilder.IsEnabledMessageCompanion.iterator();
        while (true) {
            int i = 0;
            byte b = 0;
            if (it.hasNext()) {
                Rule.Phoneme next = it.next();
                PhonemeBuilder phonemeBuilderColorUtils = PhonemeBuilder.ColorUtils(next.IsEnabledMessage);
                String string = next.IsEnabledMessageCompanion.toString();
                PhonemeBuilder phonemeBuilder2 = phonemeBuilderColorUtils;
                while (i < string.length()) {
                    RulesApplication rulesApplicationColorUtilsCompanion = new RulesApplication(map, string, phonemeBuilder2, i, this.ColorUtils).ColorUtilsCompanion();
                    boolean z = rulesApplicationColorUtilsCompanion.FlutterError;
                    phonemeBuilder2 = rulesApplicationColorUtilsCompanion.IsEnabledMessageCompanion;
                    if (!z) {
                        CharSequence charSequenceSubSequence = string.subSequence(i, i + 1);
                        Iterator<Rule.Phoneme> it2 = phonemeBuilder2.IsEnabledMessageCompanion.iterator();
                        while (it2.hasNext()) {
                            it2.next().IsEnabledMessageCompanion.append(charSequenceSubSequence);
                        }
                    }
                    i = rulesApplicationColorUtilsCompanion.ColorUtilsCompanion;
                }
                for (Rule.Phoneme phoneme : phonemeBuilder2.IsEnabledMessageCompanion) {
                    if (treeMap.containsKey(phoneme)) {
                        Rule.Phoneme phoneme2 = (Rule.Phoneme) treeMap.remove(phoneme);
                        Rule.Phoneme phoneme3 = new Rule.Phoneme(phoneme2.IsEnabledMessageCompanion.toString(), phoneme2.IsEnabledMessage.FlutterError(phoneme.IsEnabledMessage));
                        treeMap.put(phoneme3, phoneme3);
                    } else {
                        treeMap.put(phoneme, phoneme);
                    }
                }
            } else {
                return new PhonemeBuilder(treeMap.keySet(), b == true ? 1 : 0);
            }
        }
    }

    public final String IsEnabledMessageCompanion(String str, Languages.LanguageSet languageSet) {
        String strIsEnabledMessageCompanion;
        Map<String, List<Rule>> mapFlutterError = Rule.FlutterError(this.ColorUtilsCompanion, RuleType.RULES, languageSet);
        Map<String, List<Rule>> mapColorUtils = Rule.ColorUtils(this.ColorUtilsCompanion, this.Messages_gKt, "common");
        Map<String, List<Rule>> mapFlutterError2 = Rule.FlutterError(this.ColorUtilsCompanion, this.Messages_gKt, languageSet);
        String strTrim = str.toLowerCase(Locale.ENGLISH).replace('-', ' ').trim();
        if (this.ColorUtilsCompanion == NameType.GENERIC) {
            if (strTrim.length() >= 2 && strTrim.substring(0, 2).equals("d'")) {
                String strSubstring = strTrim.substring(2);
                StringBuilder sb = new StringBuilder("d");
                sb.append(strSubstring);
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder("(");
                sb2.append(IsEnabledMessageCompanion(strSubstring, this.IsEnabledMessage.ColorUtils(strSubstring)));
                sb2.append(")-(");
                sb2.append(IsEnabledMessageCompanion(string, this.IsEnabledMessage.ColorUtils(string)));
                sb2.append(")");
                return sb2.toString();
            }
            for (String str2 : FlutterError.get(this.ColorUtilsCompanion)) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str2);
                sb3.append(" ");
                if (strTrim.startsWith(sb3.toString())) {
                    String strSubstring2 = strTrim.substring(str2.length() + 1);
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(str2);
                    sb4.append(strSubstring2);
                    String string2 = sb4.toString();
                    StringBuilder sb5 = new StringBuilder("(");
                    sb5.append(IsEnabledMessageCompanion(strSubstring2, this.IsEnabledMessage.ColorUtils(strSubstring2)));
                    sb5.append(")-(");
                    sb5.append(IsEnabledMessageCompanion(string2, this.IsEnabledMessage.ColorUtils(string2)));
                    sb5.append(")");
                    return sb5.toString();
                }
            }
        }
        List listAsList = Arrays.asList(strTrim.split("\\s+"));
        ArrayList<String> arrayList = new ArrayList();
        int i = AnonymousClass1.ColorUtilsCompanion[this.ColorUtilsCompanion.ordinal()];
        if (i == 1) {
            Iterator it = listAsList.iterator();
            while (it.hasNext()) {
                String[] strArrSplit = ((String) it.next()).split("'");
                arrayList.add(strArrSplit[strArrSplit.length - 1]);
            }
            arrayList.removeAll(FlutterError.get(this.ColorUtilsCompanion));
        } else if (i == 2) {
            arrayList.addAll(listAsList);
            arrayList.removeAll(FlutterError.get(this.ColorUtilsCompanion));
        } else if (i == 3) {
            arrayList.addAll(listAsList);
        } else {
            StringBuilder sb6 = new StringBuilder("Unreachable case: ");
            sb6.append(this.ColorUtilsCompanion);
            throw new IllegalStateException(sb6.toString());
        }
        if (this.IsEnabledMessageCompanion) {
            strIsEnabledMessageCompanion = IsEnabledMessageCompanion(arrayList, " ");
        } else if (arrayList.size() == 1) {
            strIsEnabledMessageCompanion = (String) listAsList.iterator().next();
        } else {
            StringBuilder sb7 = new StringBuilder();
            for (String str3 : arrayList) {
                sb7.append(Global.HYPHEN);
                sb7.append(IsEnabledMessageCompanion(str3, this.IsEnabledMessage.ColorUtils(str3)));
            }
            return sb7.substring(1);
        }
        int i2 = 0;
        PhonemeBuilder phonemeBuilderColorUtils = PhonemeBuilder.ColorUtils(languageSet);
        while (i2 < strIsEnabledMessageCompanion.length()) {
            RulesApplication rulesApplicationColorUtilsCompanion = new RulesApplication(mapFlutterError, strIsEnabledMessageCompanion, phonemeBuilderColorUtils, i2, this.ColorUtils).ColorUtilsCompanion();
            i2 = rulesApplicationColorUtilsCompanion.ColorUtilsCompanion;
            phonemeBuilderColorUtils = rulesApplicationColorUtilsCompanion.IsEnabledMessageCompanion;
        }
        return FlutterError(FlutterError(phonemeBuilderColorUtils, mapColorUtils), mapFlutterError2).IsEnabledMessageCompanion();
    }

    /* JADX INFO: renamed from: org.apache.commons.codec.language.bm.PhoneticEngine$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ColorUtilsCompanion;

        static {
            int[] iArr = new int[NameType.values().length];
            ColorUtilsCompanion = iArr;
            try {
                iArr[NameType.SEPHARDIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtilsCompanion[NameType.ASHKENAZI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ColorUtilsCompanion[NameType.GENERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }
}
