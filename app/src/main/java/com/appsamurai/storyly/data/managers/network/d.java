package com.appsamurai.storyly.data.managers.network;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Base64;
import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.config.StorylyNetworkConfig;
import com.google.common.base.Ascii;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final class d {
    private static final byte[] $$a = {Ascii.US, 10, 97, -60, 8, -7};
    private static final int $$b = 177;

    public static JsonObject a(Context context, STRConfig sTRConfig, String str, String str2, JsonObject jsonObject, Map map, int i) {
        String strEncodeToString;
        String string;
        String upperCase;
        JsonElement jsonArray;
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        STRConfig sTRConfig2 = (i & 2) != 0 ? null : sTRConfig;
        String str3 = (i & 4) != 0 ? null : str;
        String str4 = (i & 8) != 0 ? null : str2;
        JsonObject jsonObject2 = (i & 16) != 0 ? null : jsonObject;
        Map map2 = (i & 32) != 0 ? null : map;
        Intrinsics.checkNotNullParameter(context, "");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        String packageName = context.getPackageName();
        if (packageName == null) {
            packageName = "";
        }
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder2, "bundle", packageName);
        String str5 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        if (str5 == null) {
            str5 = "";
        }
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder2, EventHubConstants.EventDataKeys.VERSION, str5);
        JsonObject jsonObject3 = new JsonObject(jsonObjectBuilder2.IsEnabledMessageCompanion);
        byte b = (byte) 0;
        byte b2 = b;
        Object[] objArr = new Object[1];
        b(b, b2, b2, objArr);
        String str6 = (String) objArr[0];
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(jsonObject3, "");
        jsonObjectBuilder.IsEnabledMessageCompanion.put(str6, jsonObject3);
        Boolean boolValueOf = sTRConfig2 == null ? null : Boolean.valueOf(sTRConfig2.getIsTestMode());
        JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
        JsonElementBuildersKt.FlutterError(jsonObjectBuilder3, "is_test", Boolean.valueOf(boolValueOf == null ? false : boolValueOf.booleanValue()));
        byte[] bytes = "stryly-was-here".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        String strEncodeToString2 = Base64.encodeToString(bytes, 2);
        SharedPreferences sharedPreferences = context.getSharedPreferences("stryly-id", 0);
        String string2 = sharedPreferences.getString(strEncodeToString2, null);
        if (string2 == null) {
            byte[] bytes2 = Intrinsics.stringPlus("stryly-", UUID.randomUUID()).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "");
            strEncodeToString = Base64.encodeToString(bytes2, 2);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString(strEncodeToString2, strEncodeToString);
            editorEdit.apply();
        } else {
            strEncodeToString = string2;
        }
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder3, "unique_id", strEncodeToString);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            string = context.getResources().getConfiguration().getLocales().get(0).toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
        } else {
            string = context.getResources().getConfiguration().locale.toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
        }
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder3, "locale", string);
        String str7 = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(str7, "");
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder3, "make", str7);
        String str8 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(str8, "");
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder3, "model", str8);
        JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder4, "name", "ANDROID");
        String str9 = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(str9, "");
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder4, EventHubConstants.EventDataKeys.VERSION, str9);
        JsonObject jsonObject4 = new JsonObject(jsonObjectBuilder4.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullParameter("os", "");
        Intrinsics.checkNotNullParameter(jsonObject4, "");
        jsonObjectBuilder3.IsEnabledMessageCompanion.put("os", jsonObject4);
        JsonObject jsonObject5 = new JsonObject(jsonObjectBuilder3.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullParameter("device", "");
        Intrinsics.checkNotNullParameter(jsonObject5, "");
        jsonObjectBuilder.IsEnabledMessageCompanion.put("device", jsonObject5);
        JsonObjectBuilder jsonObjectBuilder5 = new JsonObjectBuilder();
        if (i2 >= 24) {
            String country = context.getResources().getConfiguration().getLocales().get(0).getCountry();
            Intrinsics.checkNotNullExpressionValue(country, "");
            Locale locale = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale, "");
            upperCase = country.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "");
        } else {
            String country2 = context.getResources().getConfiguration().locale.getCountry();
            Intrinsics.checkNotNullExpressionValue(country2, "");
            Locale locale2 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale2, "");
            upperCase = country2.toUpperCase(locale2);
            Intrinsics.checkNotNullExpressionValue(upperCase, "");
        }
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder5, "country", upperCase);
        JsonObject jsonObject6 = new JsonObject(jsonObjectBuilder5.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullParameter("geo", "");
        Intrinsics.checkNotNullParameter(jsonObject6, "");
        jsonObjectBuilder.IsEnabledMessageCompanion.put("geo", jsonObject6);
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "sdk_version", "4.15.0");
        JsonObjectBuilder jsonObjectBuilder6 = new JsonObjectBuilder();
        if ((sTRConfig2 == null ? null : sTRConfig2.getLabels()) == null) {
            jsonArray = JsonNull.INSTANCE;
        } else {
            Set<String> labels = sTRConfig2.getLabels();
            if (labels == null || !labels.isEmpty()) {
                JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
                Set<String> labels2 = sTRConfig2.getLabels();
                if (labels2 != null) {
                    Iterator<T> it = labels2.iterator();
                    while (it.hasNext()) {
                        JsonElementBuildersKt.IsEnabledMessage(jsonArrayBuilder, (String) it.next());
                    }
                }
                Unit unit = Unit.INSTANCE;
                jsonArray = new JsonArray(jsonArrayBuilder.IsEnabledMessage);
            } else {
                jsonArray = new JsonArray(CollectionsKt.emptyList());
            }
        }
        Intrinsics.checkNotNullParameter("segments", "");
        Intrinsics.checkNotNullParameter(jsonArray, "");
        jsonObjectBuilder6.IsEnabledMessageCompanion.put("segments", jsonArray);
        if (map2 != null && !map2.isEmpty()) {
            JsonObjectBuilder jsonObjectBuilder7 = new JsonObjectBuilder();
            for (Map.Entry entry : map2.entrySet()) {
                JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder7, (String) entry.getKey(), (String) entry.getValue());
            }
            Unit unit2 = Unit.INSTANCE;
            JsonObject jsonObject7 = new JsonObject(jsonObjectBuilder7.IsEnabledMessageCompanion);
            Intrinsics.checkNotNullParameter("ab_sets", "");
            Intrinsics.checkNotNullParameter(jsonObject7, "");
            jsonObjectBuilder6.IsEnabledMessageCompanion.put("ab_sets", jsonObject7);
        }
        JsonObject jsonObject8 = new JsonObject(jsonObjectBuilder6.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullParameter("user", "");
        Intrinsics.checkNotNullParameter(jsonObject8, "");
        jsonObjectBuilder.IsEnabledMessageCompanion.put("user", jsonObject8);
        JsonObject jsonObjectA = a(sTRConfig2);
        if (jsonObjectA != null) {
            Intrinsics.checkNotNullParameter("network", "");
            Intrinsics.checkNotNullParameter(jsonObjectA, "");
            jsonObjectBuilder.IsEnabledMessageCompanion.put("network", jsonObjectA);
        }
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "custom_parameter", sTRConfig2 == null ? null : sTRConfig2.getCustomParameter());
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "session_id", str3);
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "preview_session_id", str4);
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "locale", sTRConfig2 == null ? null : sTRConfig2.getLocale());
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "framework", sTRConfig2 == null ? null : sTRConfig2.getFramework());
        if (jsonObject2 != null && (setEntrySet = jsonObject2.entrySet()) != null) {
            Iterator<T> it2 = setEntrySet.iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                String str10 = (String) entry2.getKey();
                JsonElement jsonElement = (JsonElement) entry2.getValue();
                Intrinsics.checkNotNullParameter(str10, "");
                Intrinsics.checkNotNullParameter(jsonElement, "");
                jsonObjectBuilder.IsEnabledMessageCompanion.put(str10, jsonElement);
            }
        }
        return new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(short r7, short r8, int r9, java.lang.Object[] r10) {
        /*
            int r7 = r7 * 4
            int r7 = 97 - r7
            byte[] r0 = com.appsamurai.storyly.data.managers.network.d.$$a
            int r8 = r8 * 3
            int r8 = r8 + 4
            int r9 = r9 * 4
            int r9 = 3 - r9
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r8
            r5 = r2
            goto L2b
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r9) goto L26
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L26:
            r3 = r0[r8]
            r6 = r3
            r3 = r8
            r8 = r6
        L2b:
            int r7 = r7 + r8
            int r7 = r7 + 7
            int r8 = r3 + 1
            r3 = r5
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.data.managers.network.d.b(short, short, int, java.lang.Object[]):void");
    }

    public static final JsonObject a(STRConfig sTRConfig) {
        StorylyNetworkConfig network;
        String cdnHost$storyly_release = (sTRConfig == null || (network = sTRConfig.getNetwork()) == null) ? null : network.getCdnHost$storyly_release();
        if (cdnHost$storyly_release == null) {
            return null;
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "cdn_host", cdnHost$storyly_release);
        return new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion);
    }
}
