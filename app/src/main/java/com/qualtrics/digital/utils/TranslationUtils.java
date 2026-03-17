package com.qualtrics.digital.utils;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J;\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\fJ9\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\b2\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\fJQ\u0010\u0011\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\b2&\u0010\u000f\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\b0\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u00020\u00142\u0018\u0010\u0013\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\b¢\u0006\u0004\b\u0015\u0010\u0016"}, d2 = {"Lcom/qualtrics/digital/utils/TranslationUtils;", "", "<init>", "()V", "", "langKey", "a", "(Ljava/lang/String;)Ljava/lang/String;", "", "map", Constants.KEY, "default", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "originalLangKey", "getTranslationFromMapOrDefault", "translationsDictionary", "langCode", "getTranslationsInSupportedLang", "(Ljava/util/Map;Ljava/lang/String;)Ljava/util/Map;", "translations", "", "isLanguageCodePresentAndEnabled", "(Ljava/util/Map;)Z", "Companion"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TranslationUtils {
    private static final Map a = MapsKt.mapOf(TuplesKt.to("ZH-S", CollectionsKt.listOf((Object[]) new String[]{"ZH-CN", "ZH-HANS"})), TuplesKt.to("ZH-T", CollectionsKt.listOf((Object[]) new String[]{"ZH-TW", "ZH-HANT"})));
    private static final Map b = MapsKt.mapOf(TuplesKt.to("ES", "ES-419"), TuplesKt.to("ZH-S", "ZH-HANS"), TuplesKt.to("ZH-T", "ZH-HANT"), TuplesKt.to("ZH-CN", "ZH-HANS"), TuplesKt.to("ZH-TW", "ZH-HANT"));

    private final String a(String langKey) {
        return a(b, langKey, langKey);
    }

    public final String getTranslationFromMapOrDefault(Map<String, String> map, String originalLangKey, String str) {
        Intrinsics.checkNotNullParameter(map, "");
        return a(map, a(originalLangKey), str);
    }

    public final Map<String, String> getTranslationsInSupportedLang(Map<String, ? extends Map<String, String>> translationsDictionary, String langCode) {
        Intrinsics.checkNotNullParameter(translationsDictionary, "");
        List listListOf = (List) a.get(langCode);
        if (listListOf == null) {
            listListOf = CollectionsKt.listOf(langCode);
        }
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            Map<String, String> map = translationsDictionary.get((String) it.next());
            if (isLanguageCodePresentAndEnabled(map)) {
                return map;
            }
        }
        return null;
    }

    public final boolean isLanguageCodePresentAndEnabled(Map<String, String> translations) {
        String str;
        Boolean booleanStrictOrNull;
        if (translations == null || (str = translations.get("A")) == null || (booleanStrictOrNull = StringsKt.toBooleanStrictOrNull(str)) == null) {
            return false;
        }
        return booleanStrictOrNull.booleanValue();
    }

    private final String a(Map map, String key, String str) {
        return map.containsKey(key) ? (String) map.get(key) : str;
    }
}
