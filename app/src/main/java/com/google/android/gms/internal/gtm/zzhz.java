package com.google.android.gms.internal.gtm;

import android.content.Context;
import android.os.RemoteException;
import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.agent.AdkSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public final class zzhz {
    private final Context zza;
    private final String zzb;
    private final zzqg zzc;
    private final com.google.android.gms.tagmanager.zzcp zzd;
    private final com.google.android.gms.tagmanager.zzcg zze;
    private final zzib zzf;
    private final zzre zzg;
    private final zzre zzh;
    private final Set<String> zzi;
    private int zzj;
    private zznt zzk;
    private zzgx zzl;
    private final zzhy zzm;

    public zzhz(Context context, String str, zzqg zzqgVar, zzqp zzqpVar, com.google.android.gms.tagmanager.zzcp zzcpVar, com.google.android.gms.tagmanager.zzcg zzcgVar) {
        zzib zzibVar = new zzib();
        this.zzf = zzibVar;
        zzre zzreVar = new zzre(new HashMap(50));
        this.zzg = zzreVar;
        zzre zzreVar2 = new zzre(new HashMap(10));
        this.zzh = zzreVar2;
        this.zzi = new HashSet();
        zzht zzhtVar = new zzht(this);
        this.zzm = zzhtVar;
        Preconditions.checkNotNull(zzqgVar, "Internal Error: Container resource cannot be null");
        Preconditions.checkNotNull(zzqpVar, "Internal Error: Runtime resource cannot be null");
        Preconditions.checkNotEmpty(str, "Internal Error: ContainerId cannot be empty");
        Preconditions.checkNotNull(zzcpVar);
        Preconditions.checkNotNull(zzcgVar);
        this.zza = context;
        this.zzb = str;
        this.zzc = zzqgVar;
        this.zzd = zzcpVar;
        this.zze = zzcgVar;
        zzibVar.zzc("1", new zzqz(new zzks()));
        zzibVar.zzc("12", new zzqz(new zzkt()));
        zzibVar.zzc("18", new zzqz(new zzku()));
        zzibVar.zzc("19", new zzqz(new zzkv()));
        zzibVar.zzc("20", new zzqz(new zzkw()));
        zzibVar.zzc("21", new zzqz(new zzkx()));
        zzibVar.zzc("23", new zzqz(new zzky()));
        zzibVar.zzc("24", new zzqz(new zzkz()));
        zzibVar.zzc("27", new zzqz(new zzla()));
        zzibVar.zzc("28", new zzqz(new zzlb()));
        zzibVar.zzc("29", new zzqz(new zzlc()));
        zzibVar.zzc("30", new zzqz(new zzld()));
        zzibVar.zzc("32", new zzqz(new zzle()));
        zzibVar.zzc("33", new zzqz(new zzle()));
        zzibVar.zzc("34", new zzqz(new zzlf()));
        zzibVar.zzc("35", new zzqz(new zzlf()));
        zzibVar.zzc("39", new zzqz(new zzlg()));
        zzibVar.zzc("40", new zzqz(new zzlh()));
        zzibVar.zzc(AdkSettings.PLATFORM_TYPE_MOBILE, new zzqz(new zzme()));
        zzibVar.zzc("10", new zzqz(new zzmf()));
        zzibVar.zzc("25", new zzqz(new zzmg()));
        zzibVar.zzc("26", new zzqz(new zzmh()));
        zzibVar.zzc("37", new zzqz(new zzmi()));
        zzibVar.zzc("2", new zzqz(new zzli()));
        zzibVar.zzc("3", new zzqz(new zzlj()));
        zzibVar.zzc("4", new zzqz(new zzlk()));
        zzibVar.zzc("5", new zzqz(new zzll()));
        zzibVar.zzc("6", new zzqz(new zzlm()));
        zzibVar.zzc("7", new zzqz(new zzln()));
        zzibVar.zzc("8", new zzqz(new zzlo()));
        zzibVar.zzc("9", new zzqz(new zzll()));
        zzibVar.zzc("13", new zzqz(new zzlp()));
        zzibVar.zzc("47", new zzqz(new zzlq()));
        zzibVar.zzc("15", new zzqz(new zzlr()));
        zzibVar.zzc("48", new zzqz(new zzls(this)));
        zzlt zzltVar = new zzlt();
        zzibVar.zzc("16", new zzqz(zzltVar));
        zzibVar.zzc("17", new zzqz(zzltVar));
        zzibVar.zzc("22", new zzqz(new zzlv()));
        zzibVar.zzc("45", new zzqz(new zzlw()));
        zzibVar.zzc("46", new zzqz(new zzlx()));
        zzibVar.zzc("36", new zzqz(new zzly()));
        zzibVar.zzc("43", new zzqz(new zzlz()));
        zzibVar.zzc("38", new zzqz(new zzma()));
        zzibVar.zzc("44", new zzqz(new zzmb()));
        zzibVar.zzc("41", new zzqz(new zzmc()));
        zzibVar.zzc("42", new zzqz(new zzmd()));
        zzl(zza.CONTAINS, new zzoq());
        zzl(zza.ENDS_WITH, new zzor());
        zzl(zza.EQUALS, new zzos());
        zzl(zza.GREATER_EQUALS, new zzot());
        zzl(zza.GREATER_THAN, new zzou());
        zzl(zza.LESS_EQUALS, new zzov());
        zzl(zza.LESS_THAN, new zzow());
        zzl(zza.REGEX, new zzoy());
        zzl(zza.STARTS_WITH, new zzoz());
        zzreVar.zzf("advertiserId", new zzqz(new zznj(context)));
        zzreVar.zzf("advertiserTrackingEnabled", new zzqz(new zznk(context)));
        zzreVar.zzf("adwordsClickReferrer", new zzqz(new zznl(context, zzhtVar)));
        zzreVar.zzf("applicationId", new zzqz(new zznm(context)));
        zzreVar.zzf("applicationName", new zzqz(new zznn(context)));
        zzreVar.zzf("applicationVersion", new zzqz(new zzno(context)));
        zzreVar.zzf("applicationVersionName", new zzqz(new zznp(context)));
        zzreVar.zzf("arbitraryPixieMacro", new zzqz(new zzng(1, zzibVar)));
        zzreVar.zzf("carrier", new zzqz(new zznq(context)));
        zzreVar.zzf("constant", new zzqz(new zzly()));
        zzreVar.zzf("containerId", new zzqz(new zznr(new zzrh(str))));
        zzreVar.zzf("containerVersion", new zzqz(new zznr(new zzrh(zzqgVar.zzb()))));
        zzreVar.zzf("customMacro", new zzqz(new zznf(new zzhx(this, null))));
        zzreVar.zzf("deviceBrand", new zzqz(new zznu()));
        zzreVar.zzf(SpaySdk.DEVICE_ID, new zzqz(new zznv(context)));
        zzreVar.zzf("deviceModel", new zzqz(new zznw()));
        zzreVar.zzf("deviceName", new zzqz(new zznx()));
        zzreVar.zzf("encode", new zzqz(new zzny()));
        zzreVar.zzf("encrypt", new zzqz(new zznz()));
        zzreVar.zzf("event", new zzqz(new zzns()));
        zzreVar.zzf("eventParameters", new zzqz(new zzoa(zzhtVar)));
        zzreVar.zzf(EventHubConstants.EventDataKeys.VERSION, new zzqz(new zzob()));
        zzreVar.zzf("hashcode", new zzqz(new zzoc()));
        zzreVar.zzf("installReferrer", new zzqz(new zzod(context)));
        zzreVar.zzf("join", new zzqz(new zzoe()));
        zzreVar.zzf("language", new zzqz(new zzof()));
        zzreVar.zzf("locale", new zzqz(new zzog()));
        zzreVar.zzf("adWordsUniqueId", new zzqz(new zzoi(context)));
        zzreVar.zzf("osVersion", new zzqz(new zzoj()));
        zzreVar.zzf("platform", new zzqz(new zzok()));
        zzreVar.zzf("random", new zzqz(new zzol()));
        zzreVar.zzf("regexGroup", new zzqz(new zzom()));
        zzreVar.zzf("resolution", new zzqz(new zzoo(context)));
        zzreVar.zzf("runtimeVersion", new zzqz(new zzon()));
        zzreVar.zzf("sdkVersion", new zzqz(new zzop()));
        zznt zzntVar = new zznt();
        this.zzk = zzntVar;
        zzreVar.zzf("currentTime", new zzqz(zzntVar));
        zzreVar.zzf("userProperty", new zzqz(new zzoh(context, zzhtVar)));
        zzreVar.zzf("arbitraryPixel", new zzqz(new zzpc(zzgv.zza(context))));
        zzreVar.zzf("customTag", new zzqz(new zznf(new zzhv(this, null))));
        zzreVar.zzf("universalAnalytics", new zzqz(new zzpd(context, zzhtVar)));
        zzreVar.zzf("queueRequest", new zzqz(new zzpa(zzgv.zza(context))));
        zzreVar.zzf("sendMeasurement", new zzqz(new zzpb(zzcpVar, zzhtVar)));
        zzreVar.zzf("arbitraryPixieTag", new zzqz(new zzng(0, zzibVar)));
        zzreVar.zzf("suppressPassthrough", new zzqz(new zzni(context, zzhtVar)));
        zzreVar2.zzf("decodeURI", new zzqz(new zzmz()));
        zzreVar2.zzf("decodeURIComponent", new zzqz(new zzna()));
        zzreVar2.zzf("encodeURI", new zzqz(new zznb()));
        zzreVar2.zzf("encodeURIComponent", new zzqz(new zznc()));
        zzreVar2.zzf("log", new zzqz(new zznh()));
        zzreVar2.zzf("isArray", new zzqz(new zznd()));
        for (zzjs zzjsVar : zzqpVar.zza()) {
            zzjsVar.zzc(this.zzf);
            this.zzf.zzc(zzjsVar.zzb(), new zzqz(zzjsVar));
        }
        zzre zzreVar3 = new zzre(new HashMap(1));
        zzreVar3.zzf("mobile", this.zzg);
        zzreVar3.zzf("common", this.zzh);
        this.zzf.zzc("gtmUtils", zzreVar3);
        zzre zzreVar4 = new zzre(new HashMap(this.zzg.zzi()));
        zzreVar4.zzj();
        zzre zzreVar5 = new zzre(new HashMap(this.zzh.zzi()));
        zzreVar5.zzj();
        if (this.zzf.zzf("main") && (this.zzf.zzb("main") instanceof zzqz)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(zzreVar3);
            zzri.zzd(this.zzf, new zzrf("main", arrayList));
        }
        this.zzg.zzf(TtmlNode.RUBY_BASE, zzreVar4);
        this.zzh.zzf(TtmlNode.RUBY_BASE, zzreVar5);
        zzreVar3.zzj();
        this.zzg.zzj();
        this.zzh.zzj();
    }

    private final zzqw zzg(Map<String, zzqw<?>> map) {
        zzrf zzrfVarZza;
        zzqw<?> zzqwVar = map.get(zzb.FUNCTION.toString());
        if (!(zzqwVar instanceof zzrh)) {
            zzgt.zza("No function id in properties", this.zza);
            return zzra.zze;
        }
        String strZzk = ((zzrh) zzqwVar).zzk();
        if (this.zzf.zzf(strZzk)) {
            HashMap map2 = new HashMap();
            for (Map.Entry<String, zzqw<?>> entry : map.entrySet()) {
                if (entry.getKey().startsWith("vtp_")) {
                    map2.put(entry.getKey().substring(4), entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(new zzre(map2));
            zzrfVarZza = new zzrf(strZzk, arrayList);
        } else {
            String strZzc = zzjr.zzc(strZzk);
            if (strZzc == null || !this.zzg.zzh(strZzc)) {
                StringBuilder sb = new StringBuilder(String.valueOf(strZzk).length() + 30);
                sb.append("functionId '");
                sb.append(strZzk);
                sb.append("' is not supported");
                zzgt.zza(sb.toString(), this.zza);
                return zzra.zze;
            }
            try {
                zzrfVarZza = zzjr.zza(strZzk, map, this.zzf);
            } catch (RuntimeException e) {
                String message = e.getMessage();
                StringBuilder sb2 = new StringBuilder(String.valueOf(strZzk).length() + 30 + String.valueOf(message).length());
                sb2.append("Incorrect keys for function ");
                sb2.append(strZzk);
                sb2.append(". ");
                sb2.append(message);
                zzhl.zza(sb2.toString());
                zzrfVarZza = null;
            }
        }
        if (zzrfVarZza == null) {
            zzgt.zza("Internal error: failed to convert function to a valid statement", this.zza);
            return zzra.zze;
        }
        String strValueOf = String.valueOf(zzrfVarZza.zzi());
        zzhl.zzd(strValueOf.length() != 0 ? "Executing: ".concat(strValueOf) : new String("Executing: "));
        zzqw zzqwVarZzd = zzri.zzd(this.zzf, zzrfVarZza);
        if (!(zzqwVarZzd instanceof zzra)) {
            return zzqwVarZzd;
        }
        zzra zzraVar = (zzra) zzqwVarZzd;
        return zzraVar.zzj() ? zzraVar.zzi() : zzqwVarZzd;
    }

    private final zzqw<?> zzh(zzqs zzqsVar) {
        switch (zzqsVar.zza()) {
            case 1:
                try {
                    return new zzqy(Double.valueOf(Double.parseDouble((String) zzqsVar.zzb())));
                } catch (NumberFormatException unused) {
                    return new zzrh((String) zzqsVar.zzb());
                }
            case 2:
                List list = (List) zzqsVar.zzb();
                ArrayList arrayList = new ArrayList(list.size());
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(zzh((zzqs) it.next()));
                }
                return new zzrd(arrayList);
            case 3:
                Map map = (Map) zzqsVar.zzb();
                HashMap map2 = new HashMap(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    zzqw<?> zzqwVarZzh = zzh((zzqs) entry.getKey());
                    map2.put(zzju.zzd(zzqwVarZzh), zzh((zzqs) entry.getValue()));
                }
                return new zzre(map2);
            case 4:
                zzqw<?> zzqwVarZzi = zzi((String) zzqsVar.zzb());
                if (!(zzqwVarZzi instanceof zzrh) || zzqsVar.zzc().isEmpty()) {
                    return zzqwVarZzi;
                }
                String strZzk = ((zzrh) zzqwVarZzi).zzk();
                Iterator<Integer> it2 = zzqsVar.zzc().iterator();
                while (it2.hasNext()) {
                    int iIntValue = it2.next().intValue();
                    if (iIntValue != 12) {
                        StringBuilder sb = new StringBuilder(39);
                        sb.append("Unsupported Value Escaping: ");
                        sb.append(iIntValue);
                        zzhl.zza(sb.toString());
                    } else {
                        try {
                            strZzk = URLEncoder.encode(strZzk, "UTF-8").replaceAll("\\+", "%20");
                        } catch (UnsupportedEncodingException e) {
                            zzhl.zzb("Escape URI: unsupported encoding", e);
                        }
                    }
                }
                return new zzrh(strZzk);
            case 5:
                return new zzrh((String) zzqsVar.zzb());
            case 6:
                return new zzqy(Double.valueOf(((Integer) zzqsVar.zzb()).doubleValue()));
            case 7:
                StringBuilder sb2 = new StringBuilder();
                Iterator it3 = ((List) zzqsVar.zzb()).iterator();
                while (it3.hasNext()) {
                    sb2.append(zzju.zzd(zzh((zzqs) it3.next())));
                }
                return new zzrh(sb2.toString());
            case 8:
                return new zzqx((Boolean) zzqsVar.zzb());
            default:
                int iZza = zzqsVar.zza();
                StringBuilder sb3 = new StringBuilder(52);
                sb3.append("Attempting to expand unknown Value type ");
                sb3.append(iZza);
                sb3.append(".");
                throw new IllegalStateException(sb3.toString());
        }
    }

    private final zzqw<?> zzi(String str) {
        this.zzj++;
        String strZzj = zzj();
        StringBuilder sb = new StringBuilder(String.valueOf(strZzj).length() + 31 + String.valueOf(str).length());
        sb.append(strZzj);
        sb.append("Beginning to evaluate variable ");
        sb.append(str);
        zzhl.zzd(sb.toString());
        if (this.zzi.contains(str)) {
            this.zzj--;
            String string = this.zzi.toString();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 77 + String.valueOf(string).length());
            sb2.append("Macro cycle detected.  Current macro reference: ");
            sb2.append(str);
            sb2.append(". Previous macro references: ");
            sb2.append(string);
            throw new IllegalStateException(sb2.toString());
        }
        this.zzi.add(str);
        zzqj zzqjVarZza = this.zzc.zza(str);
        if (zzqjVarZza == null) {
            this.zzj--;
            this.zzi.remove(str);
            String strZzj2 = zzj();
            StringBuilder sb3 = new StringBuilder(String.valueOf(strZzj2).length() + 36 + String.valueOf(str).length());
            sb3.append(strZzj2);
            sb3.append("Attempting to resolve unknown macro ");
            sb3.append(str);
            throw new IllegalStateException(sb3.toString());
        }
        zzqw<?> zzqwVarZzg = zzg(zzk(zzqjVarZza.zza()));
        String strZzj3 = zzj();
        StringBuilder sb4 = new StringBuilder(String.valueOf(strZzj3).length() + 25 + String.valueOf(str).length());
        sb4.append(strZzj3);
        sb4.append("Done evaluating variable ");
        sb4.append(str);
        zzhl.zzd(sb4.toString());
        this.zzj--;
        this.zzi.remove(str);
        return zzqwVarZzg;
    }

    private final String zzj() {
        if (this.zzj <= 1) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toString(this.zzj));
        for (int i = 2; i < this.zzj; i++) {
            sb.append(' ');
        }
        sb.append(": ");
        return sb.toString();
    }

    private final Map<String, zzqw<?>> zzk(Map<String, zzqs> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<String, zzqs> entry : map.entrySet()) {
            map2.put(entry.getKey(), zzh(entry.getValue()));
        }
        return map2;
    }

    private final void zzl(zza zzaVar, zzjt zzjtVar) {
        this.zzg.zzf(zzjr.zzb(zzaVar), new zzqz(zzjtVar));
    }

    public final zzqw<?> zzc(String str) {
        if (!this.zzi.contains(str)) {
            this.zzj = 0;
            return zzi(str);
        }
        String string = this.zzi.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 77 + String.valueOf(string).length());
        sb.append("Macro cycle detected.  Current macro reference: ");
        sb.append(str);
        sb.append(". Previous macro references: ");
        sb.append(string);
        throw new IllegalStateException(sb.toString());
    }

    final zzqw<?> zzd(zzqj zzqjVar) {
        this.zzi.clear();
        try {
            zzqw<?> zzqwVarZzg = zzg(zzk(zzqjVar.zza()));
            if (zzqwVarZzg instanceof zzqx) {
                return zzqwVarZzg;
            }
            zzgt.zza("Predicate must return a boolean value", this.zza);
            return new zzqx(false);
        } catch (IllegalStateException unused) {
            zzhl.zza("Error evaluating predicate.");
            return zzra.zzd;
        }
    }

    public final void zze() {
        zzgv.zza(this.zza);
        zzik.zzf().zzi();
    }

    public final void zzf(zzgx zzgxVar) {
        boolean z;
        Object zzqxVar;
        this.zzf.zzc("gtm.globals.eventName", new zzrh(zzgxVar.zzb()));
        this.zzk.zza(zzgxVar);
        this.zzl = zzgxVar;
        HashSet<zzqj> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashMap map = new HashMap();
        Iterator<zzqm> it = this.zzc.zzc().iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            zzqm next = it.next();
            if (next.zza().isEmpty() && next.zzd().isEmpty()) {
                String strValueOf = String.valueOf(next);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 64);
                sb.append("Trigger is not being evaluated since it has no associated tags: ");
                sb.append(strValueOf);
                zzhl.zzd(sb.toString());
            } else {
                String strValueOf2 = String.valueOf(next);
                StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf2).length() + 19);
                sb2.append("Evaluating trigger ");
                sb2.append(strValueOf2);
                zzhl.zzd(sb2.toString());
                Iterator<zzqj> it2 = next.zzb().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        zzqj next2 = it2.next();
                        zzqw<?> zzqwVarZzd = (zzqw) map.get(next2);
                        if (zzqwVarZzd == null) {
                            zzqwVarZzd = zzd(next2);
                            map.put(next2, zzqwVarZzd);
                        }
                        if (zzqwVarZzd != zzra.zzd) {
                            if (((zzqx) zzqwVarZzd).zzi().booleanValue()) {
                                zzqxVar = new zzqx(false);
                                break;
                            }
                        } else {
                            zzqxVar = zzra.zzd;
                            break;
                        }
                    } else {
                        Iterator<zzqj> it3 = next.zzc().iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                zzqxVar = new zzqx(true);
                                break;
                            }
                            zzqj next3 = it3.next();
                            zzqw<?> zzqwVarZzd2 = (zzqw) map.get(next3);
                            if (zzqwVarZzd2 == null) {
                                zzqwVarZzd2 = zzd(next3);
                                map.put(next3, zzqwVarZzd2);
                            }
                            if (zzqwVarZzd2 != zzra.zzd) {
                                if (!((zzqx) zzqwVarZzd2).zzi().booleanValue()) {
                                    zzqxVar = new zzqx(false);
                                    break;
                                }
                            } else {
                                zzqxVar = zzra.zzd;
                                break;
                            }
                        }
                    }
                }
                if (zzqxVar == zzra.zzd) {
                    String strValueOf3 = String.valueOf(next);
                    StringBuilder sb3 = new StringBuilder(String.valueOf(strValueOf3).length() + 41);
                    sb3.append("Error encounted while evaluating trigger ");
                    sb3.append(strValueOf3);
                    zzgt.zzc(sb3.toString(), this.zza);
                    if (!next.zzd().isEmpty()) {
                        String strValueOf4 = String.valueOf(next.zzd());
                        StringBuilder sb4 = new StringBuilder(String.valueOf(strValueOf4).length() + 15);
                        sb4.append("Blocking tags: ");
                        sb4.append(strValueOf4);
                        zzhl.zzd(sb4.toString());
                        hashSet2.addAll(next.zzd());
                    }
                } else if (((zzqx) zzqxVar).zzi().booleanValue()) {
                    String strValueOf5 = String.valueOf(next);
                    StringBuilder sb5 = new StringBuilder(String.valueOf(strValueOf5).length() + 19);
                    sb5.append("Trigger is firing: ");
                    sb5.append(strValueOf5);
                    zzhl.zzd(sb5.toString());
                    if (!next.zza().isEmpty()) {
                        String strValueOf6 = String.valueOf(next.zza());
                        StringBuilder sb6 = new StringBuilder(String.valueOf(strValueOf6).length() + 34);
                        sb6.append("Adding tags to firing candidates: ");
                        sb6.append(strValueOf6);
                        zzhl.zzd(sb6.toString());
                        hashSet.addAll(next.zza());
                    }
                    if (!next.zzd().isEmpty()) {
                        String strValueOf7 = String.valueOf(next.zzd());
                        StringBuilder sb7 = new StringBuilder(String.valueOf(strValueOf7).length() + 24);
                        sb7.append("Blocking disabled tags: ");
                        sb7.append(strValueOf7);
                        zzhl.zzd(sb7.toString());
                        hashSet2.addAll(next.zzd());
                    }
                }
            }
        }
        hashSet.removeAll(hashSet2);
        for (zzqj zzqjVar : hashSet) {
            this.zzi.clear();
            String strValueOf8 = String.valueOf(zzqjVar);
            StringBuilder sb8 = new StringBuilder(String.valueOf(strValueOf8).length() + 21);
            sb8.append("Executing firing tag ");
            sb8.append(strValueOf8);
            zzhl.zzd(sb8.toString());
            try {
                zzg(zzk(zzqjVar.zza()));
                zzqs zzqsVar = zzqjVar.zza().get(zzb.DISPATCH_ON_FIRE.toString());
                if (zzqsVar != null && zzqsVar.zza() == 8 && ((Boolean) zzqsVar.zzb()).booleanValue()) {
                    try {
                        String strValueOf9 = String.valueOf(zzqjVar);
                        StringBuilder sb9 = new StringBuilder(String.valueOf(strValueOf9).length() + 36);
                        sb9.append("Tag configured to dispatch on fire: ");
                        sb9.append(strValueOf9);
                        zzhl.zzd(sb9.toString());
                        z = true;
                    } catch (IllegalStateException e) {
                        e = e;
                        z = true;
                        String strValueOf10 = String.valueOf(zzqjVar);
                        StringBuilder sb10 = new StringBuilder(String.valueOf(strValueOf10).length() + 19);
                        sb10.append("Error firing tag ");
                        sb10.append(strValueOf10);
                        sb10.append(": ");
                        zzgt.zzb(sb10.toString(), e, this.zza);
                    }
                }
            } catch (IllegalStateException e2) {
                e = e2;
            }
        }
        this.zzf.zzd("gtm.globals.eventName");
        if (zzgxVar.zzf()) {
            String strZzb = zzgxVar.zzb();
            StringBuilder sb11 = new StringBuilder(String.valueOf(strZzb).length() + 35);
            sb11.append("Log passthrough event ");
            sb11.append(strZzb);
            sb11.append(" to Firebase.");
            zzhl.zzd(sb11.toString());
            try {
                this.zzd.zzc(zzgxVar.zzc(), zzgxVar.zzb(), zzgxVar.zza(), zzgxVar.currentTimeMillis());
            } catch (RemoteException e3) {
                zzgt.zzb("Error calling measurement proxy: ", e3, this.zza);
            }
        } else {
            String strZzb2 = zzgxVar.zzb();
            StringBuilder sb12 = new StringBuilder(String.valueOf(strZzb2).length() + 63);
            sb12.append("Non-passthrough event ");
            sb12.append(strZzb2);
            sb12.append(" doesn't get logged to Firebase directly.");
            zzhl.zzd(sb12.toString());
        }
        if (z) {
            zzhl.zzd("Dispatch called for dispatchOnFire tags.");
            zze();
        }
    }
}
