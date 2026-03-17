package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.fasterxml.jackson.core.JsonPointer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes.dex */
public final class ClassMapperLite {
    public static final ClassMapperLite INSTANCE = new ClassMapperLite();

    /* JADX INFO: renamed from: kotlin, reason: collision with root package name */
    private static final String f264kotlin = CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new Character[]{'k', 'o', 't', 'l', 'i', 'n'}), "", null, null, 0, null, null, 62, null);
    private static final Map<String, String> map;

    private ClassMapperLite() {
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"Boolean", "Z", "Char", CoreConstants.Wrapper.Type.CORDOVA, "Byte", "B", "Short", "S", "Int", "I", "Float", CoreConstants.Wrapper.Type.FLUTTER, "Long", "J", "Double", "D"});
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, listListOf.size() - 1, 2);
        if (progressionLastElement >= 0) {
            int i = 0;
            while (true) {
                StringBuilder sb = new StringBuilder();
                String str = f264kotlin;
                sb.append(str);
                sb.append(JsonPointer.SEPARATOR);
                sb.append((String) listListOf.get(i));
                int i2 = i + 1;
                linkedHashMap.put(sb.toString(), listListOf.get(i2));
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(JsonPointer.SEPARATOR);
                sb2.append((String) listListOf.get(i));
                sb2.append("Array");
                String string = sb2.toString();
                StringBuilder sb3 = new StringBuilder("[");
                sb3.append((String) listListOf.get(i2));
                linkedHashMap.put(string, sb3.toString());
                if (i == progressionLastElement) {
                    break;
                } else {
                    i += 2;
                }
            }
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(f264kotlin);
        sb4.append("/Unit");
        linkedHashMap.put(sb4.toString(), "V");
        map$lambda$0$add(linkedHashMap, "Any", "java/lang/Object");
        map$lambda$0$add(linkedHashMap, "Nothing", "java/lang/Void");
        map$lambda$0$add(linkedHashMap, "Annotation", "java/lang/annotation/Annotation");
        for (String str2 : CollectionsKt.listOf((Object[]) new String[]{"String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum"})) {
            StringBuilder sb5 = new StringBuilder("java/lang/");
            sb5.append(str2);
            map$lambda$0$add(linkedHashMap, str2, sb5.toString());
        }
        for (String str3 : CollectionsKt.listOf((Object[]) new String[]{"Iterator", "Collection", "List", "Set", "Map", "ListIterator"})) {
            StringBuilder sb6 = new StringBuilder("collections/");
            sb6.append(str3);
            String string2 = sb6.toString();
            StringBuilder sb7 = new StringBuilder("java/util/");
            sb7.append(str3);
            map$lambda$0$add(linkedHashMap, string2, sb7.toString());
            StringBuilder sb8 = new StringBuilder("collections/Mutable");
            sb8.append(str3);
            String string3 = sb8.toString();
            StringBuilder sb9 = new StringBuilder("java/util/");
            sb9.append(str3);
            map$lambda$0$add(linkedHashMap, string3, sb9.toString());
        }
        map$lambda$0$add(linkedHashMap, "collections/Iterable", "java/lang/Iterable");
        map$lambda$0$add(linkedHashMap, "collections/MutableIterable", "java/lang/Iterable");
        map$lambda$0$add(linkedHashMap, "collections/Map.Entry", "java/util/Map$Entry");
        map$lambda$0$add(linkedHashMap, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        for (int i3 = 0; i3 < 23; i3++) {
            StringBuilder sb10 = new StringBuilder("Function");
            sb10.append(i3);
            String string4 = sb10.toString();
            StringBuilder sb11 = new StringBuilder();
            String str4 = f264kotlin;
            sb11.append(str4);
            sb11.append("/jvm/functions/Function");
            sb11.append(i3);
            map$lambda$0$add(linkedHashMap, string4, sb11.toString());
            StringBuilder sb12 = new StringBuilder("reflect/KFunction");
            sb12.append(i3);
            String string5 = sb12.toString();
            StringBuilder sb13 = new StringBuilder();
            sb13.append(str4);
            sb13.append("/reflect/KFunction");
            map$lambda$0$add(linkedHashMap, string5, sb13.toString());
        }
        for (String str5 : CollectionsKt.listOf((Object[]) new String[]{"Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum"})) {
            StringBuilder sb14 = new StringBuilder();
            sb14.append(str5);
            sb14.append(".Companion");
            String string6 = sb14.toString();
            StringBuilder sb15 = new StringBuilder();
            sb15.append(f264kotlin);
            sb15.append("/jvm/internal/");
            sb15.append(str5);
            sb15.append("CompanionObject");
            map$lambda$0$add(linkedHashMap, string6, sb15.toString());
        }
        map = linkedHashMap;
    }

    private static final void map$lambda$0$add(Map<String, String> map2, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(f264kotlin);
        sb.append(JsonPointer.SEPARATOR);
        sb.append(str);
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder("L");
        sb2.append(str2);
        sb2.append(';');
        map2.put(string, sb2.toString());
    }

    @JvmStatic
    public static final String mapClass(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        String str2 = map.get(str);
        if (str2 != null) {
            return str2;
        }
        StringBuilder sb = new StringBuilder("L");
        sb.append(StringsKt.replace$default(str, '.', Typography.dollar, false, 4, (Object) null));
        sb.append(';');
        return sb.toString();
    }
}
