package org.apache.commons.codec.language.bm;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.regex.Pattern;
import org.apache.commons.codec.language.bm.Languages;

/* JADX INFO: loaded from: classes11.dex */
public class Lang {
    private static final Map<NameType, Lang> IsEnabledMessage = new EnumMap(NameType.class);
    private final List<LangRule> ColorUtils;
    private final Languages ColorUtilsCompanion;

    static final class LangRule {
        final Pattern ColorUtilsCompanion;
        private final Set<String> FlutterError;
        private final boolean IsEnabledMessageCompanion;

        /* synthetic */ LangRule(Pattern pattern, Set set, boolean z, byte b) {
            this(pattern, set, z);
        }

        private LangRule(Pattern pattern, Set<String> set, boolean z) {
            this.ColorUtilsCompanion = pattern;
            this.FlutterError = set;
            this.IsEnabledMessageCompanion = z;
        }
    }

    static {
        for (NameType nameType : NameType.values()) {
            IsEnabledMessage.put(nameType, IsEnabledMessageCompanion(String.format("org/apache/commons/codec/language/bm/%s_lang.txt", nameType.IsEnabledMessage), Languages.IsEnabledMessageCompanion(nameType)));
        }
    }

    public static Lang FlutterError(NameType nameType) {
        return IsEnabledMessage.get(nameType);
    }

    private static Lang IsEnabledMessageCompanion(String str, Languages languages) {
        ArrayList arrayList = new ArrayList();
        InputStream resourceAsStream = Lang.class.getClassLoader().getResourceAsStream(str);
        if (resourceAsStream == null) {
            throw new IllegalStateException("Unable to resolve required resource:org/apache/commons/codec/language/bm/%s_lang.txt");
        }
        Scanner scanner = new Scanner(resourceAsStream, "UTF-8");
        while (true) {
            byte b = 0;
            boolean z = false;
            while (scanner.hasNextLine()) {
                try {
                    String strNextLine = scanner.nextLine();
                    if (z) {
                        if (strNextLine.endsWith("*/")) {
                            break;
                        }
                    } else if (strNextLine.startsWith("/*")) {
                        z = true;
                    } else {
                        int iIndexOf = strNextLine.indexOf("//");
                        String strTrim = (iIndexOf >= 0 ? strNextLine.substring(0, iIndexOf) : strNextLine).trim();
                        if (strTrim.length() != 0) {
                            String[] strArrSplit = strTrim.split("\\s+");
                            if (strArrSplit.length != 3) {
                                StringBuilder sb = new StringBuilder();
                                sb.append("Malformed line '");
                                sb.append(strNextLine);
                                sb.append("' in language resource '");
                                sb.append(str);
                                sb.append("'");
                                throw new IllegalArgumentException(sb.toString());
                            }
                            arrayList.add(new LangRule(Pattern.compile(strArrSplit[0]), new HashSet(Arrays.asList(strArrSplit[1].split("\\+"))), strArrSplit[2].equals("true"), b));
                        }
                    }
                } catch (Throwable th) {
                    scanner.close();
                    throw th;
                }
            }
            scanner.close();
            return new Lang(arrayList, languages);
        }
    }

    private Lang(List<LangRule> list, Languages languages) {
        this.ColorUtils = Collections.unmodifiableList(list);
        this.ColorUtilsCompanion = languages;
    }

    public final Languages.LanguageSet ColorUtils(String str) {
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        HashSet hashSet = new HashSet(this.ColorUtilsCompanion.ColorUtils);
        for (LangRule langRule : this.ColorUtils) {
            if (langRule.ColorUtilsCompanion.matcher(lowerCase).find()) {
                if (langRule.IsEnabledMessageCompanion) {
                    hashSet.retainAll(langRule.FlutterError);
                } else {
                    hashSet.removeAll(langRule.FlutterError);
                }
            }
        }
        Languages.LanguageSet languageSetIsEnabledMessage = Languages.LanguageSet.IsEnabledMessage(hashSet);
        return languageSetIsEnabledMessage.equals(Languages.IsEnabledMessageCompanion) ? Languages.FlutterError : languageSetIsEnabledMessage;
    }
}
