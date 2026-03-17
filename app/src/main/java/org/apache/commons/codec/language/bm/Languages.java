package org.apache.commons.codec.language.bm;

import java.io.InputStream;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
public class Languages {
    public static final LanguageSet FlutterError;
    private static final Map<NameType, Languages> IsEnabledMessage = new EnumMap(NameType.class);
    public static final LanguageSet IsEnabledMessageCompanion;
    final Set<String> ColorUtils;

    public static abstract class LanguageSet {
        public abstract String ColorUtils();

        public abstract LanguageSet ColorUtils(LanguageSet languageSet);

        abstract LanguageSet FlutterError(LanguageSet languageSet);

        public abstract boolean FlutterError();

        public abstract boolean IsEnabledMessage();

        public static LanguageSet IsEnabledMessage(Set<String> set) {
            return set.isEmpty() ? Languages.IsEnabledMessageCompanion : new SomeLanguages(set, (byte) 0);
        }
    }

    public static final class SomeLanguages extends LanguageSet {
        private final Set<String> ColorUtilsCompanion;

        /* synthetic */ SomeLanguages(Set set, byte b) {
            this(set);
        }

        private SomeLanguages(Set<String> set) {
            this.ColorUtilsCompanion = Collections.unmodifiableSet(set);
        }

        @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
        public final String ColorUtils() {
            return this.ColorUtilsCompanion.iterator().next();
        }

        @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
        public final boolean FlutterError() {
            return this.ColorUtilsCompanion.isEmpty();
        }

        @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
        public final boolean IsEnabledMessage() {
            return this.ColorUtilsCompanion.size() == 1;
        }

        @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
        public final LanguageSet ColorUtils(LanguageSet languageSet) {
            if (languageSet == Languages.IsEnabledMessageCompanion) {
                return languageSet;
            }
            if (languageSet == Languages.FlutterError) {
                return this;
            }
            SomeLanguages someLanguages = (SomeLanguages) languageSet;
            HashSet hashSet = new HashSet(Math.min(this.ColorUtilsCompanion.size(), someLanguages.ColorUtilsCompanion.size()));
            for (String str : this.ColorUtilsCompanion) {
                if (someLanguages.ColorUtilsCompanion.contains(str)) {
                    hashSet.add(str);
                }
            }
            return hashSet.isEmpty() ? Languages.IsEnabledMessageCompanion : new SomeLanguages(hashSet, (byte) 0);
        }

        @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
        public final LanguageSet FlutterError(LanguageSet languageSet) {
            if (languageSet == Languages.IsEnabledMessageCompanion) {
                return this;
            }
            if (languageSet == Languages.FlutterError) {
                return languageSet;
            }
            HashSet hashSet = new HashSet(this.ColorUtilsCompanion);
            Iterator<String> it = ((SomeLanguages) languageSet).ColorUtilsCompanion.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next());
            }
            return hashSet.isEmpty() ? Languages.IsEnabledMessageCompanion : new SomeLanguages(hashSet, (byte) 0);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Languages(");
            sb.append(this.ColorUtilsCompanion.toString());
            sb.append(")");
            return sb.toString();
        }
    }

    static {
        for (NameType nameType : NameType.values()) {
            IsEnabledMessage.put(nameType, IsEnabledMessage(String.format("org/apache/commons/codec/language/bm/%s_languages.txt", nameType.IsEnabledMessage)));
        }
        IsEnabledMessageCompanion = new LanguageSet() { // from class: org.apache.commons.codec.language.bm.Languages.1
            @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
            public final LanguageSet ColorUtils(LanguageSet languageSet) {
                return this;
            }

            @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
            public final LanguageSet FlutterError(LanguageSet languageSet) {
                return languageSet;
            }

            @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
            public final boolean FlutterError() {
                return true;
            }

            @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
            public final boolean IsEnabledMessage() {
                return false;
            }

            @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
            public final String ColorUtils() {
                throw new NoSuchElementException("Can't fetch any language from the empty language set.");
            }

            public final String toString() {
                return "NO_LANGUAGES";
            }
        };
        FlutterError = new LanguageSet() { // from class: org.apache.commons.codec.language.bm.Languages.2
            @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
            public final LanguageSet ColorUtils(LanguageSet languageSet) {
                return languageSet;
            }

            @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
            public final LanguageSet FlutterError(LanguageSet languageSet) {
                return languageSet;
            }

            @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
            public final boolean FlutterError() {
                return false;
            }

            @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
            public final boolean IsEnabledMessage() {
                return false;
            }

            @Override // org.apache.commons.codec.language.bm.Languages.LanguageSet
            public final String ColorUtils() {
                throw new NoSuchElementException("Can't fetch any language from the any language set.");
            }

            public final String toString() {
                return "ANY_LANGUAGE";
            }
        };
    }

    public static Languages IsEnabledMessageCompanion(NameType nameType) {
        return IsEnabledMessage.get(nameType);
    }

    private static Languages IsEnabledMessage(String str) {
        HashSet hashSet = new HashSet();
        InputStream resourceAsStream = Languages.class.getClassLoader().getResourceAsStream(str);
        if (resourceAsStream == null) {
            StringBuilder sb = new StringBuilder("Unable to resolve required resource: ");
            sb.append(str);
            throw new IllegalArgumentException(sb.toString());
        }
        Scanner scanner = new Scanner(resourceAsStream, "UTF-8");
        while (true) {
            boolean z = false;
            while (scanner.hasNextLine()) {
                try {
                    String strTrim = scanner.nextLine().trim();
                    if (z) {
                        if (strTrim.endsWith("*/")) {
                            break;
                        }
                    } else if (strTrim.startsWith("/*")) {
                        z = true;
                    } else if (strTrim.length() > 0) {
                        hashSet.add(strTrim);
                    }
                } catch (Throwable th) {
                    scanner.close();
                    throw th;
                }
            }
            scanner.close();
            return new Languages(Collections.unmodifiableSet(hashSet));
        }
    }

    private Languages(Set<String> set) {
        this.ColorUtils = set;
    }
}
