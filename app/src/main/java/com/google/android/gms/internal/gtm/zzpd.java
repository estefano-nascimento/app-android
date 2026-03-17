package com.google.android.gms.internal.gtm;

import android.content.Context;
import com.dynatrace.android.agent.AdkSettings;
import com.google.android.gms.analytics.ecommerce.Product;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes9.dex */
public final class zzpd extends zzjv {
    private static final String zza = zza.UNIVERSAL_ANALYTICS.toString();
    private static final List<String> zzb = Arrays.asList("detail", ProductAction.ACTION_CHECKOUT, ProductAction.ACTION_CHECKOUT_OPTION, "click", ProductAction.ACTION_ADD, ProductAction.ACTION_REMOVE, "purchase", "refund");
    private static final Pattern zzc = Pattern.compile("dimension(\\d+)");
    private static final Pattern zzd = Pattern.compile("metric(\\d+)");
    private static final Set<String> zze = CollectionUtils.setOf("", AdkSettings.PLATFORM_TYPE_MOBILE, "false");
    private static final Map<String, String> zzf = CollectionUtils.mapOf("transactionId", "&ti", "transactionAffiliation", "&ta", "transactionTax", "&tt", "transactionShipping", "&ts", "transactionTotal", "&tr", "transactionCurrency", "&cu");
    private static final Map<String, String> zzg = CollectionUtils.mapOf("name", "&in", "sku", "&ic", "category", "&iv", FirebaseAnalytics.Param.PRICE, "&ip", FirebaseAnalytics.Param.QUANTITY, "&iq", FirebaseAnalytics.Param.CURRENCY, "&cu");
    private final zzjp zzh;
    private final zzhy zzi;
    private Map<String, Object> zzj;

    public zzpd(Context context, zzhy zzhyVar) {
        zzjp zzjpVar = new zzjp(context);
        this.zzi = zzhyVar;
        this.zzh = zzjpVar;
    }

    private static final Map<String, String> zzb(zzqw<?> zzqwVar) {
        Preconditions.checkNotNull(zzqwVar);
        Preconditions.checkArgument(zzqwVar instanceof zzre);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        zzri.zze(zzqwVar);
        Object objZzg = zzri.zzg(zzqwVar);
        Preconditions.checkState(objZzg instanceof Map);
        for (Map.Entry entry : ((Map) objZzg).entrySet()) {
            linkedHashMap.put(entry.getKey().toString(), entry.getValue().toString());
        }
        return linkedHashMap;
    }

    private static final Double zzc(Object obj) {
        if (obj instanceof String) {
            try {
                return Double.valueOf((String) obj);
            } catch (NumberFormatException e) {
                String strValueOf = String.valueOf(e.getMessage());
                throw new RuntimeException(strValueOf.length() != 0 ? "Cannot convert the object to Double: ".concat(strValueOf) : new String("Cannot convert the object to Double: "));
            }
        }
        if (obj instanceof Integer) {
            return Double.valueOf(((Integer) obj).doubleValue());
        }
        if (obj instanceof Double) {
            return (Double) obj;
        }
        String strValueOf2 = String.valueOf(obj.toString());
        throw new RuntimeException(strValueOf2.length() != 0 ? "Cannot convert the object to Double: ".concat(strValueOf2) : new String("Cannot convert the object to Double: "));
    }

    private static final Integer zze(Object obj) {
        if (obj instanceof String) {
            try {
                return Integer.valueOf((String) obj);
            } catch (NumberFormatException e) {
                String strValueOf = String.valueOf(e.getMessage());
                throw new RuntimeException(strValueOf.length() != 0 ? "Cannot convert the object to Integer: ".concat(strValueOf) : new String("Cannot convert the object to Integer: "));
            }
        }
        if (obj instanceof Double) {
            return Integer.valueOf(((Double) obj).intValue());
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        String strValueOf2 = String.valueOf(obj.toString());
        throw new RuntimeException(strValueOf2.length() != 0 ? "Cannot convert the object to Integer: ".concat(strValueOf2) : new String("Cannot convert the object to Integer: "));
    }

    private static final Map<String, String> zzf(zzqw<?> zzqwVar) {
        Map<String, String> mapZzb = zzb(zzqwVar);
        String str = mapZzb.get("&aip");
        if (str != null && zze.contains(str.toLowerCase())) {
            mapZzb.remove("&aip");
        }
        return mapZzb;
    }

    private static final Product zzg(Map<String, Object> map) {
        Product product = new Product();
        Object obj = map.get("id");
        if (obj != null) {
            product.setId(String.valueOf(obj));
        }
        Object obj2 = map.get("name");
        if (obj2 != null) {
            product.setName(String.valueOf(obj2));
        }
        Object obj3 = map.get("brand");
        if (obj3 != null) {
            product.setBrand(String.valueOf(obj3));
        }
        Object obj4 = map.get("category");
        if (obj4 != null) {
            product.setCategory(String.valueOf(obj4));
        }
        Object obj5 = map.get("variant");
        if (obj5 != null) {
            product.setVariant(String.valueOf(obj5));
        }
        Object obj6 = map.get(FirebaseAnalytics.Param.COUPON);
        if (obj6 != null) {
            product.setCouponCode(String.valueOf(obj6));
        }
        Object obj7 = map.get("position");
        if (obj7 != null) {
            product.setPosition(zze(obj7).intValue());
        }
        Object obj8 = map.get(FirebaseAnalytics.Param.PRICE);
        if (obj8 != null) {
            product.setPrice(zzc(obj8).doubleValue());
        }
        Object obj9 = map.get(FirebaseAnalytics.Param.QUANTITY);
        if (obj9 != null) {
            product.setQuantity(zze(obj9).intValue());
        }
        for (String str : map.keySet()) {
            Matcher matcher = zzc.matcher(str);
            if (matcher.matches()) {
                try {
                    product.setCustomDimension(Integer.parseInt(matcher.group(1)), String.valueOf(map.get(str)));
                } catch (NumberFormatException unused) {
                    String strValueOf = String.valueOf(str);
                    zzhl.zze(strValueOf.length() != 0 ? "illegal number in custom dimension value: ".concat(strValueOf) : new String("illegal number in custom dimension value: "));
                }
            } else {
                Matcher matcher2 = zzd.matcher(str);
                if (matcher2.matches()) {
                    try {
                        product.setCustomMetric(Integer.parseInt(matcher2.group(1)), zze(map.get(str)).intValue());
                    } catch (NumberFormatException unused2) {
                        String strValueOf2 = String.valueOf(str);
                        zzhl.zze(strValueOf2.length() != 0 ? "illegal number in custom metric value: ".concat(strValueOf2) : new String("illegal number in custom metric value: "));
                    }
                }
            }
        }
        return product;
    }

    /* JADX WARN: Code restructure failed: missing block: B:136:0x021e, code lost:
    
        r5 = (java.util.Map) r5.get(r4);
        r0 = (java.util.List) r5.get("products");
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x022d, code lost:
    
        if (r0 == null) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x022f, code lost:
    
        r6 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0237, code lost:
    
        if (r6.hasNext() == false) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x023f, code lost:
    
        r7.addProduct(zzg((java.util.Map) r6.next()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0247, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0248, code lost:
    
        r0 = java.lang.String.valueOf(r0.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0254, code lost:
    
        if (r0.length() != 0) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0256, code lost:
    
        r0 = "Failed to extract a product from event data. ".concat(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x025b, code lost:
    
        r0 = new java.lang.String("Failed to extract a product from event data. ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0260, code lost:
    
        com.google.android.gms.internal.gtm.zzhl.zza(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0268, code lost:
    
        if (r5.containsKey("actionField") == false) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x026a, code lost:
    
        r0 = (java.util.Map) r5.get("actionField");
        r2 = new com.google.android.gms.analytics.ecommerce.ProductAction(r4);
        r3 = r0.get("id");
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0279, code lost:
    
        if (r3 == null) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x027b, code lost:
    
        r2.setTransactionId(java.lang.String.valueOf(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0282, code lost:
    
        r3 = r0.get(com.google.firebase.analytics.FirebaseAnalytics.Param.AFFILIATION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0288, code lost:
    
        if (r3 == null) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x028a, code lost:
    
        r2.setTransactionAffiliation(java.lang.String.valueOf(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0291, code lost:
    
        r3 = r0.get(com.google.firebase.analytics.FirebaseAnalytics.Param.COUPON);
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0297, code lost:
    
        if (r3 == null) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0299, code lost:
    
        r2.setTransactionCouponCode(java.lang.String.valueOf(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02a0, code lost:
    
        r3 = r0.get("list");
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02a4, code lost:
    
        if (r3 == null) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x02a6, code lost:
    
        r2.setProductActionList(java.lang.String.valueOf(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02ad, code lost:
    
        r3 = r0.get("option");
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x02b3, code lost:
    
        if (r3 == null) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x02b5, code lost:
    
        r2.setCheckoutOptions(java.lang.String.valueOf(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x02bc, code lost:
    
        r3 = r0.get("revenue");
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02c2, code lost:
    
        if (r3 == null) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x02c4, code lost:
    
        r2.setTransactionRevenue(zzc(r3).doubleValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x02cf, code lost:
    
        r3 = r0.get(com.google.firebase.analytics.FirebaseAnalytics.Param.TAX);
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x02d5, code lost:
    
        if (r3 == null) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x02d7, code lost:
    
        r2.setTransactionTax(zzc(r3).doubleValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x02e2, code lost:
    
        r3 = r0.get(com.google.firebase.analytics.FirebaseAnalytics.Param.SHIPPING);
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x02e8, code lost:
    
        if (r3 == null) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x02ea, code lost:
    
        r2.setTransactionShipping(zzc(r3).doubleValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x02f5, code lost:
    
        r0 = r0.get("step");
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x02fb, code lost:
    
        if (r0 == null) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x02fd, code lost:
    
        r2.setCheckoutStep(zze(r0).intValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0309, code lost:
    
        r2 = new com.google.android.gms.analytics.ecommerce.ProductAction(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x030e, code lost:
    
        r7.setProductAction(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0312, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0313, code lost:
    
        r0 = java.lang.String.valueOf(r0.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x031f, code lost:
    
        if (r0.length() != 0) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0321, code lost:
    
        r0 = "Failed to extract a product action from event data. ".concat(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0328, code lost:
    
        r0 = new java.lang.String("Failed to extract a product action from event data. ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x032f, code lost:
    
        com.google.android.gms.internal.gtm.zzhl.zza(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0212 A[Catch: all -> 0x0471, TryCatch #0 {all -> 0x0471, blocks: (B:7:0x0020, B:9:0x0034, B:13:0x0043, B:17:0x004e, B:21:0x0056, B:25:0x005e, B:29:0x0069, B:34:0x0077, B:38:0x0082, B:40:0x008a, B:42:0x0093, B:47:0x009b, B:49:0x00a2, B:54:0x00aa, B:56:0x00b1, B:61:0x00bb, B:64:0x00d5, B:66:0x00e7, B:68:0x00f7, B:70:0x00fb, B:72:0x0105, B:74:0x010f, B:75:0x0112, B:78:0x0120, B:79:0x0126, B:81:0x012c, B:82:0x0132, B:85:0x0141, B:87:0x014f, B:89:0x0159, B:88:0x0154, B:90:0x015d, B:93:0x0165, B:101:0x018a, B:102:0x018e, B:104:0x0194, B:105:0x019a, B:107:0x01a7, B:108:0x01aa, B:110:0x01b2, B:111:0x01b5, B:113:0x01bf, B:114:0x01c2, B:116:0x01cc, B:117:0x01cf, B:120:0x01d4, B:123:0x01e4, B:125:0x01ee, B:124:0x01e9, B:126:0x01f2, B:129:0x01fa, B:130:0x0201, B:131:0x0206, B:132:0x020c, B:134:0x0212, B:136:0x021e, B:138:0x022f, B:139:0x0233, B:141:0x0239, B:142:0x023f, B:145:0x0248, B:147:0x0256, B:149:0x0260, B:148:0x025b, B:151:0x0264, B:153:0x026a, B:155:0x027b, B:156:0x0282, B:158:0x028a, B:159:0x0291, B:161:0x0299, B:162:0x02a0, B:164:0x02a6, B:165:0x02ad, B:167:0x02b5, B:168:0x02bc, B:170:0x02c4, B:171:0x02cf, B:173:0x02d7, B:174:0x02e2, B:176:0x02ea, B:177:0x02f5, B:179:0x02fd, B:181:0x030e, B:180:0x0309, B:184:0x0313, B:186:0x0321, B:188:0x032f, B:187:0x0328, B:94:0x0172, B:96:0x0178, B:189:0x0332, B:67:0x00f0, B:190:0x033a, B:192:0x0340, B:194:0x034a, B:196:0x0350, B:198:0x035c, B:199:0x0362, B:200:0x0367, B:202:0x0376, B:204:0x037d, B:205:0x0385, B:207:0x038b, B:209:0x039f, B:210:0x03a9, B:224:0x03db, B:225:0x03df, B:227:0x03e5, B:229:0x03f1, B:230:0x03f8, B:232:0x040a, B:234:0x0411, B:235:0x0419, B:237:0x041f, B:239:0x042f, B:240:0x043d, B:233:0x040d, B:241:0x0441, B:242:0x0445, B:244:0x044b, B:213:0x03b8, B:215:0x03bc, B:216:0x03c2, B:218:0x03c8, B:221:0x03d1, B:222:0x03d8, B:245:0x0455, B:246:0x045c, B:203:0x0379, B:248:0x045e, B:249:0x0465, B:39:0x0085, B:35:0x007a, B:31:0x006e, B:26:0x0061, B:22:0x0059, B:18:0x0051, B:14:0x0046, B:10:0x0037), top: B:256:0x0020, inners: #1, #2, #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x044b A[Catch: IllegalArgumentException -> 0x045d, all -> 0x0471, LOOP:7: B:242:0x0445->B:244:0x044b, LOOP_END, TryCatch #5 {IllegalArgumentException -> 0x045d, blocks: (B:200:0x0367, B:202:0x0376, B:204:0x037d, B:205:0x0385, B:207:0x038b, B:209:0x039f, B:210:0x03a9, B:224:0x03db, B:225:0x03df, B:227:0x03e5, B:229:0x03f1, B:230:0x03f8, B:232:0x040a, B:234:0x0411, B:235:0x0419, B:237:0x041f, B:239:0x042f, B:240:0x043d, B:233:0x040d, B:241:0x0441, B:242:0x0445, B:244:0x044b, B:213:0x03b8, B:215:0x03bc, B:216:0x03c2, B:218:0x03c8, B:221:0x03d1, B:222:0x03d8, B:245:0x0455, B:246:0x045c, B:203:0x0379), top: B:265:0x0367, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0332 A[EDGE_INSN: B:275:0x0332->B:189:0x0332 BREAK  A[LOOP:2: B:132:0x020c->B:277:?], SYNTHETIC] */
    @Override // com.google.android.gms.internal.gtm.zzjv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final com.google.android.gms.internal.gtm.zzqw<?> zza(com.google.android.gms.internal.gtm.zzib r20, com.google.android.gms.internal.gtm.zzqw<?>... r21) {
        /*
            Method dump skipped, instruction units count: 1142
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzpd.zza(com.google.android.gms.internal.gtm.zzib, com.google.android.gms.internal.gtm.zzqw[]):com.google.android.gms.internal.gtm.zzqw");
    }
}
