package org.apache.commons.codec.language;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: loaded from: classes11.dex */
public class DaitchMokotoffSoundex implements StringEncoder {
    private static final Map<Character, Character> ColorUtilsCompanion;
    private static final Map<Character, List<Rule>> FlutterError;
    private final boolean IsEnabledMessageCompanion;

    static final class Branch {
        String ColorUtilsCompanion;
        String FlutterError;
        final StringBuilder IsEnabledMessage;

        /* synthetic */ Branch(byte b) {
            this();
        }

        private Branch() {
            this.IsEnabledMessage = new StringBuilder();
            this.ColorUtilsCompanion = null;
            this.FlutterError = null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Branch) {
                return toString().equals(((Branch) obj).toString());
            }
            return false;
        }

        public final int hashCode() {
            return toString().hashCode();
        }

        public final String toString() {
            if (this.FlutterError == null) {
                this.FlutterError = this.IsEnabledMessage.toString();
            }
            return this.FlutterError;
        }
    }

    static final class Rule {
        final String[] ColorUtils;
        final String[] ColorUtilsCompanion;
        final String[] FlutterError;
        final String IsEnabledMessageCompanion;

        static boolean ColorUtils(char c) {
            return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
        }

        protected Rule(String str, String str2, String str3, String str4) {
            this.IsEnabledMessageCompanion = str;
            this.FlutterError = str2.split("\\|");
            this.ColorUtils = str3.split("\\|");
            this.ColorUtilsCompanion = str4.split("\\|");
        }

        public final String toString() {
            return String.format("%s=(%s,%s,%s)", this.IsEnabledMessageCompanion, Arrays.asList(this.FlutterError), Arrays.asList(this.ColorUtils), Arrays.asList(this.ColorUtilsCompanion));
        }
    }

    static {
        HashMap map = new HashMap();
        FlutterError = map;
        HashMap map2 = new HashMap();
        ColorUtilsCompanion = map2;
        InputStream resourceAsStream = DaitchMokotoffSoundex.class.getClassLoader().getResourceAsStream("org/apache/commons/codec/language/dmrules.txt");
        if (resourceAsStream == null) {
            throw new IllegalArgumentException("Unable to load resource: org/apache/commons/codec/language/dmrules.txt");
        }
        Scanner scanner = new Scanner(resourceAsStream, "UTF-8");
        int i = 0;
        boolean z = false;
        while (scanner.hasNextLine()) {
            i++;
            String strNextLine = scanner.nextLine();
            if (z) {
                if (strNextLine.endsWith("*/")) {
                    z = false;
                }
            } else if (strNextLine.startsWith("/*")) {
                z = true;
            } else {
                int iIndexOf = strNextLine.indexOf("//");
                String strTrim = (iIndexOf >= 0 ? strNextLine.substring(0, iIndexOf) : strNextLine).trim();
                if (strTrim.length() == 0) {
                    continue;
                } else if (strTrim.contains("=")) {
                    String[] strArrSplit = strTrim.split("=");
                    if (strArrSplit.length != 2) {
                        StringBuilder sb = new StringBuilder("Malformed folding statement split into ");
                        sb.append(strArrSplit.length);
                        sb.append(" parts: ");
                        sb.append(strNextLine);
                        sb.append(" in ");
                        sb.append("org/apache/commons/codec/language/dmrules.txt");
                        throw new IllegalArgumentException(sb.toString());
                    }
                    String str = strArrSplit[0];
                    String str2 = strArrSplit[1];
                    if (str.length() != 1 || str2.length() != 1) {
                        StringBuilder sb2 = new StringBuilder("Malformed folding statement - patterns are not single characters: ");
                        sb2.append(strNextLine);
                        sb2.append(" in ");
                        sb2.append("org/apache/commons/codec/language/dmrules.txt");
                        throw new IllegalArgumentException(sb2.toString());
                    }
                    map2.put(Character.valueOf(str.charAt(0)), Character.valueOf(str2.charAt(0)));
                } else {
                    String[] strArrSplit2 = strTrim.split("\\s+");
                    if (strArrSplit2.length != 4) {
                        StringBuilder sb3 = new StringBuilder("Malformed rule statement split into ");
                        sb3.append(strArrSplit2.length);
                        sb3.append(" parts: ");
                        sb3.append(strNextLine);
                        sb3.append(" in ");
                        sb3.append("org/apache/commons/codec/language/dmrules.txt");
                        throw new IllegalArgumentException(sb3.toString());
                    }
                    try {
                        Rule rule = new Rule(FlutterError(strArrSplit2[0]), FlutterError(strArrSplit2[1]), FlutterError(strArrSplit2[2]), FlutterError(strArrSplit2[3]));
                        char cCharAt = rule.IsEnabledMessageCompanion.charAt(0);
                        List arrayList = (List) map.get(Character.valueOf(cCharAt));
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            map.put(Character.valueOf(cCharAt), arrayList);
                        }
                        arrayList.add(rule);
                    } catch (IllegalArgumentException e) {
                        StringBuilder sb4 = new StringBuilder("Problem parsing line '");
                        sb4.append(i);
                        sb4.append("' in ");
                        sb4.append("org/apache/commons/codec/language/dmrules.txt");
                        throw new IllegalStateException(sb4.toString(), e);
                    }
                }
            }
        }
        scanner.close();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Collections.sort((List) ((Map.Entry) it.next()).getValue(), new Comparator<Rule>() { // from class: org.apache.commons.codec.language.DaitchMokotoffSoundex.1
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(Rule rule2, Rule rule3) {
                    return rule3.IsEnabledMessageCompanion.length() - rule2.IsEnabledMessageCompanion.length();
                }
            });
        }
    }

    private static String FlutterError(String str) {
        if (str.startsWith("\"")) {
            str = str.substring(1);
        }
        return str.endsWith("\"") ? str.substring(0, str.length() - 1) : str;
    }

    public DaitchMokotoffSoundex() {
        this((byte) 0);
    }

    private DaitchMokotoffSoundex(byte b) {
        this.IsEnabledMessageCompanion = true;
    }

    @Override // org.apache.commons.codec.Encoder
    public final Object IsEnabledMessageCompanion(Object obj) throws EncoderException {
        if (!(obj instanceof String)) {
            throw new EncoderException("Parameter supplied to DaitchMokotoffSoundex encode is not of type java.lang.String");
        }
        return IsEnabledMessage((String) obj);
    }

    @Override // org.apache.commons.codec.StringEncoder
    public final String IsEnabledMessage(String str) {
        String[] strArr;
        String[] strArr2 = null;
        if (str == null) {
            return null;
        }
        byte b = 0;
        if (str != null) {
            StringBuilder sb = new StringBuilder();
            for (char c : str.toCharArray()) {
                if (!Character.isWhitespace(c)) {
                    char lowerCase = Character.toLowerCase(c);
                    if (this.IsEnabledMessageCompanion) {
                        Map<Character, Character> map = ColorUtilsCompanion;
                        if (map.containsKey(Character.valueOf(lowerCase))) {
                            lowerCase = map.get(Character.valueOf(lowerCase)).charValue();
                        }
                    }
                    sb.append(lowerCase);
                }
            }
            String string = sb.toString();
            LinkedHashSet<Branch> linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(new Branch(b));
            int length = 0;
            char c2 = 0;
            while (length < string.length()) {
                char cCharAt = string.charAt(length);
                if (!Character.isWhitespace(cCharAt)) {
                    String strSubstring = string.substring(length);
                    List<Rule> list = FlutterError.get(Character.valueOf(cCharAt));
                    if (list != null) {
                        Iterator<Rule> it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Rule next = it.next();
                            if (strSubstring.startsWith(next.IsEnabledMessageCompanion)) {
                                if (c2 == 0) {
                                    strArr = next.FlutterError;
                                } else {
                                    int length2 = next.IsEnabledMessageCompanion.length();
                                    strArr = (length2 >= strSubstring.length() || !Rule.ColorUtils(strSubstring.charAt(length2))) ? next.ColorUtilsCompanion : next.ColorUtils;
                                }
                                int length3 = strArr.length;
                                for (Branch branch : linkedHashSet) {
                                    if (strArr.length > 0) {
                                        String str2 = strArr[b];
                                        boolean z = (c2 == 'm' && cCharAt == 'n') || (c2 == 'n' && cCharAt == 'm');
                                        String str3 = branch.ColorUtilsCompanion;
                                        if ((str3 == null || !str3.endsWith(str2) || z) && branch.IsEnabledMessage.length() < 6) {
                                            branch.IsEnabledMessage.append(str2);
                                            if (branch.IsEnabledMessage.length() > 6) {
                                                StringBuilder sb2 = branch.IsEnabledMessage;
                                                sb2.delete(6, sb2.length());
                                            }
                                            branch.FlutterError = null;
                                        }
                                        branch.ColorUtilsCompanion = str2;
                                    }
                                    b = 0;
                                }
                                length += next.IsEnabledMessageCompanion.length() - 1;
                            }
                        }
                        c2 = cCharAt;
                    }
                }
                length++;
                b = 0;
            }
            String[] strArr3 = new String[linkedHashSet.size()];
            int i = 0;
            for (Branch branch2 : linkedHashSet) {
                while (branch2.IsEnabledMessage.length() < 6) {
                    branch2.IsEnabledMessage.append('0');
                    branch2.FlutterError = null;
                }
                strArr3[i] = branch2.toString();
                i++;
            }
            strArr2 = strArr3;
            b = 0;
        }
        return strArr2[b];
    }
}
