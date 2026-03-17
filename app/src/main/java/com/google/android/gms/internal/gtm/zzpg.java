package com.google.android.gms.internal.gtm;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class zzpg {
    public static zzjs zza(Object obj) throws JSONException {
        String string;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            string = jSONObject.getString("name");
            jSONArray2 = jSONObject.getJSONArray("params");
            jSONArray = jSONObject.getJSONArray("instructions");
        } else {
            if (!(obj instanceof JSONArray)) {
                throw new IllegalArgumentException("invalid JSON in runtime section");
            }
            JSONArray jSONArray3 = (JSONArray) obj;
            Preconditions.checkArgument(jSONArray3.length() >= 3);
            string = jSONArray3.getString(1);
            JSONArray jSONArray4 = jSONArray3.getJSONArray(2);
            JSONArray jSONArray5 = new JSONArray();
            for (int i = 1; i < jSONArray4.length(); i++) {
                Preconditions.checkArgument(jSONArray4.get(i) instanceof String);
                jSONArray5.put(jSONArray4.get(i));
            }
            JSONArray jSONArray6 = new JSONArray();
            for (int i2 = 3; i2 < jSONArray3.length(); i2++) {
                jSONArray6.put(jSONArray3.get(i2));
            }
            jSONArray = jSONArray6;
            jSONArray2 = jSONArray5;
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
            arrayList.add(jSONArray2.getString(i3));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i4 = 0; i4 < jSONArray.length(); i4++) {
            JSONArray jSONArray7 = jSONArray.getJSONArray(i4);
            if (jSONArray7.length() != 0) {
                arrayList2.add(zze(jSONArray7));
            }
        }
        return new zzjs(null, string, arrayList, arrayList2);
    }

    static zzqm zzb(JSONArray jSONArray, List<zzqj> list, List<zzqj> list2) throws JSONException, zzpf {
        zzqk zzqkVar = new zzqk();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONArray jSONArray2 = jSONArray.getJSONArray(i);
            int i2 = 1;
            if (jSONArray2.getString(0).equals("if")) {
                while (i2 < jSONArray2.length()) {
                    zzqkVar.zzc(list2.get(jSONArray2.getInt(i2)));
                    i2++;
                }
            } else if (jSONArray2.getString(0).equals("unless")) {
                while (i2 < jSONArray2.length()) {
                    zzqkVar.zzb(list2.get(jSONArray2.getInt(i2)));
                    i2++;
                }
            } else if (jSONArray2.getString(0).equals(ProductAction.ACTION_ADD)) {
                while (i2 < jSONArray2.length()) {
                    zzqkVar.zza(list.get(jSONArray2.getInt(i2)));
                    i2++;
                }
            } else if (jSONArray2.getString(0).equals("block")) {
                while (i2 < jSONArray2.length()) {
                    zzqkVar.zzd(list.get(jSONArray2.getInt(i2)));
                    i2++;
                }
            } else {
                String strValueOf = String.valueOf(jSONArray2.getString(0));
                zzf(strValueOf.length() != 0 ? "Unknown Rule property: ".concat(strValueOf) : new String("Unknown Rule property: "));
            }
        }
        return zzqkVar.zze();
    }

    static zzqq zzc(Object obj, List<String> list) throws JSONException, zzpf {
        zzqq zzqqVar;
        if (obj instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) obj;
            String string = jSONArray.getString(0);
            if (string.equals("escape")) {
                zzqq zzqqVarZzc = zzc(jSONArray.get(1), list);
                for (int i = 2; i < jSONArray.length(); i++) {
                    zzqqVarZzc.zza(jSONArray.getInt(i));
                }
                return zzqqVarZzc;
            }
            if (string.equals("list")) {
                ArrayList arrayList = new ArrayList();
                for (int i2 = 1; i2 < jSONArray.length(); i2++) {
                    arrayList.add(zzc(jSONArray.get(i2), list).zzc());
                }
                zzqqVar = new zzqq(2, arrayList);
                zzqqVar.zzb(true);
            } else if (string.equals("map")) {
                HashMap map = new HashMap();
                for (int i3 = 1; i3 < jSONArray.length(); i3 += 2) {
                    map.put(zzc(jSONArray.get(i3), list).zzc(), zzc(jSONArray.get(i3 + 1), list).zzc());
                }
                zzqqVar = new zzqq(3, map);
                zzqqVar.zzb(true);
            } else {
                if (string.equals("macro")) {
                    zzqq zzqqVar2 = new zzqq(4, list.get(jSONArray.getInt(1)));
                    zzqqVar2.zzb(true);
                    return zzqqVar2;
                }
                if (!string.equals(MessagingConstants.ContentCard.UIKeys.TEMPLATE)) {
                    String strValueOf = String.valueOf(obj);
                    StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 20);
                    sb.append("Invalid value type: ");
                    sb.append(strValueOf);
                    zzf(sb.toString());
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                for (int i4 = 1; i4 < jSONArray.length(); i4++) {
                    arrayList2.add(zzc(jSONArray.get(i4), list).zzc());
                }
                zzqqVar = new zzqq(7, arrayList2);
                zzqqVar.zzb(true);
            }
        } else if (obj instanceof Boolean) {
            zzqqVar = new zzqq(8, obj);
        } else if (obj instanceof Integer) {
            zzqqVar = new zzqq(6, obj);
        } else {
            if (!(obj instanceof String)) {
                String strValueOf2 = String.valueOf(obj);
                StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf2).length() + 20);
                sb2.append("Invalid value type: ");
                sb2.append(strValueOf2);
                zzf(sb2.toString());
                return null;
            }
            zzqqVar = new zzqq(1, obj);
        }
        return zzqqVar;
    }

    static List<zzqj> zzd(JSONArray jSONArray, List<String> list) throws JSONException, zzpf {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            zzqh zzqhVar = new zzqh();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                zzqs zzqsVarZzc = zzc(jSONObject.get(next), list).zzc();
                if ("push_after_evaluate".equals(next)) {
                    zzqhVar.zzb(zzqsVarZzc);
                } else {
                    zzqhVar.zza(next, zzqsVarZzc);
                }
            }
            arrayList.add(zzqhVar.zzc());
        }
        return arrayList;
    }

    private static zzrf zze(JSONArray jSONArray) throws JSONException {
        Preconditions.checkArgument(jSONArray.length() > 0);
        String string = jSONArray.getString(0);
        ArrayList arrayList = new ArrayList();
        for (int i = 1; i < jSONArray.length(); i++) {
            Object obj = jSONArray.get(i);
            if (obj instanceof JSONArray) {
                JSONArray jSONArray2 = (JSONArray) obj;
                if (jSONArray2.length() != 0) {
                    arrayList.add(zze(jSONArray2));
                }
            } else if (obj == JSONObject.NULL) {
                arrayList.add(zzra.zzd);
            } else {
                arrayList.add(zzri.zzb(obj));
            }
        }
        return new zzrf(string, arrayList);
    }

    private static void zzf(String str) throws zzpf {
        zzhl.zza(str);
        throw new zzpf(str);
    }
}
