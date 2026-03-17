package com.google.android.gms.internal.gtm;

import android.text.TextUtils;
import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.Global;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.maps.android.BuildConfig;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes9.dex */
public final class zzju {
    public static double zza(zzqw<?> zzqwVar) {
        double dZzb = zzb(zzqwVar);
        return Double.isNaN(dZzb) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : (dZzb == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || dZzb == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || Double.isInfinite(dZzb)) ? dZzb : Math.signum(dZzb) * Math.floor(Math.abs(dZzb));
    }

    public static double zzb(zzqw<?> zzqwVar) {
        Preconditions.checkArgument(zzqwVar != null);
        if (zzqwVar == zzra.zze) {
            return Double.NaN;
        }
        if (zzqwVar == zzra.zzd) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        if (zzqwVar instanceof zzqx) {
            if (((zzqx) zzqwVar).zzi().booleanValue()) {
                return 1.0d;
            }
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        if (zzqwVar instanceof zzqy) {
            return ((zzqy) zzqwVar).zzi().doubleValue();
        }
        if (zzqwVar instanceof zzrd) {
            zzrd zzrdVar = (zzrd) zzqwVar;
            if (zzrdVar.zzk().isEmpty()) {
                return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            }
            if (zzrdVar.zzk().size() == 1) {
                return zzb(new zzrh(zzd(zzrdVar.zzi(0))));
            }
        } else if (zzqwVar instanceof zzrh) {
            zzrh zzrhVar = (zzrh) zzqwVar;
            if (zzrhVar.zzk().isEmpty()) {
                return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            }
            try {
                return Double.parseDouble(zzrhVar.zzk());
            } catch (NumberFormatException unused) {
                return Double.NaN;
            }
        }
        if (!zzj(zzqwVar)) {
            return Double.NaN;
        }
        String strZzc = zzqwVar.zzc();
        StringBuilder sb = new StringBuilder(String.valueOf(strZzc).length() + 41);
        sb.append("Illegal type given to numberEquivalent: ");
        sb.append(strZzc);
        sb.append(".");
        throw new IllegalArgumentException(sb.toString());
    }

    public static double zzc(zzqw<?> zzqwVar, zzqw<?> zzqwVar2) {
        Preconditions.checkArgument(zzqwVar != null);
        Preconditions.checkArgument(zzqwVar2 != null);
        double dZzb = zzb(zzqwVar);
        double dZzb2 = zzb(zzqwVar2);
        if (Double.isNaN(dZzb) || Double.isNaN(dZzb2)) {
            return Double.NaN;
        }
        if ((dZzb == Double.POSITIVE_INFINITY && dZzb2 == Double.NEGATIVE_INFINITY) || (dZzb == Double.NEGATIVE_INFINITY && dZzb2 == Double.POSITIVE_INFINITY)) {
            return Double.NaN;
        }
        return (!Double.isInfinite(dZzb) || Double.isInfinite(dZzb2)) ? (Double.isInfinite(dZzb) || !Double.isInfinite(dZzb2)) ? dZzb + dZzb2 : dZzb2 : dZzb;
    }

    public static String zzd(zzqw<?> zzqwVar) {
        String string;
        Preconditions.checkArgument(zzqwVar != null);
        if (zzqwVar == zzra.zze) {
            return "undefined";
        }
        if (zzqwVar == zzra.zzd) {
            return BuildConfig.TRAVIS;
        }
        if (zzqwVar instanceof zzqx) {
            return true != ((zzqx) zzqwVar).zzi().booleanValue() ? "false" : "true";
        }
        if (!(zzqwVar instanceof zzqy)) {
            if (zzqwVar instanceof zzqz) {
                zzjt zzjtVarZzi = ((zzqz) zzqwVar).zzi();
                if (zzjtVarZzi instanceof zzjs) {
                    return ((zzjs) zzjtVarZzi).zzb();
                }
            } else {
                if (zzqwVar instanceof zzrd) {
                    ArrayList arrayList = new ArrayList();
                    for (zzqw<?> zzqwVar2 : ((zzrd) zzqwVar).zzk()) {
                        if (zzqwVar2 == zzra.zzd || zzqwVar2 == zzra.zze) {
                            arrayList.add("");
                        } else {
                            arrayList.add(zzd(zzqwVar2));
                        }
                    }
                    return TextUtils.join(",", arrayList);
                }
                if (zzqwVar instanceof zzre) {
                    return "[object Object]";
                }
                if (zzqwVar instanceof zzrh) {
                    return ((zzrh) zzqwVar).zzk();
                }
            }
            if (zzj(zzqwVar)) {
                String strZzc = zzqwVar.zzc();
                StringBuilder sb = new StringBuilder(String.valueOf(strZzc).length() + 41);
                sb.append("Illegal type given to stringEquivalent: ");
                sb.append(strZzc);
                sb.append(".");
                string = sb.toString();
            } else {
                string = "Unknown type in stringEquivalent.";
            }
            throw new IllegalArgumentException(string);
        }
        String string2 = Double.toString(((zzqy) zzqwVar).zzi().doubleValue());
        int iIndexOf = string2.indexOf("E");
        if (iIndexOf <= 0) {
            if (!string2.endsWith(".0")) {
                return string2;
            }
            String strSubstring = string2.substring(0, string2.length() - 2);
            return strSubstring.equals("-0") ? AdkSettings.PLATFORM_TYPE_MOBILE : strSubstring;
        }
        int i = Integer.parseInt(string2.substring(iIndexOf + 1, string2.length()));
        if (i >= 0) {
            if (i >= 21) {
                return string2.replace("E", "e+");
            }
            String strReplace = string2.substring(0, iIndexOf).replace(".", "");
            int length = (i + 1) - (strReplace.length() - (strReplace.startsWith(Global.HYPHEN) ? 1 : 0));
            StringBuilder sb2 = new StringBuilder();
            if (length < 0) {
                int length2 = strReplace.length() + length;
                sb2.append(strReplace.substring(0, length2));
                sb2.append(".");
                sb2.append(strReplace.substring(length2, strReplace.length()));
            } else {
                sb2.append(strReplace);
                while (length > 0) {
                    sb2.append(AdkSettings.PLATFORM_TYPE_MOBILE);
                    length--;
                }
            }
            return sb2.toString();
        }
        if (i <= -7) {
            return string2.replace("E", "e");
        }
        String strReplace2 = string2.substring(0, iIndexOf).replace(".", "");
        StringBuilder sb3 = new StringBuilder("0.");
        while (true) {
            i++;
            if (i >= 0) {
                sb3.append(strReplace2);
                return sb3.toString();
            }
            sb3.append(AdkSettings.PLATFORM_TYPE_MOBILE);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean zze(com.google.android.gms.internal.gtm.zzqw<?> r12, com.google.android.gms.internal.gtm.zzqw<?> r13) {
        /*
            Method dump skipped, instruction units count: 508
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzju.zze(com.google.android.gms.internal.gtm.zzqw, com.google.android.gms.internal.gtm.zzqw):boolean");
    }

    public static boolean zzf(zzqw<?> zzqwVar, zzqw<?> zzqwVar2) {
        Preconditions.checkArgument(zzqwVar != null);
        Preconditions.checkArgument(zzqwVar2 != null);
        if (zzj(zzqwVar)) {
            String strZzc = zzqwVar.zzc();
            StringBuilder sb = new StringBuilder(String.valueOf(strZzc).length() + 50);
            sb.append("Illegal type given to abstractRelationalCompare: ");
            sb.append(strZzc);
            sb.append(".");
            throw new IllegalArgumentException(sb.toString());
        }
        if (zzj(zzqwVar2)) {
            String strZzc2 = zzqwVar2.zzc();
            StringBuilder sb2 = new StringBuilder(String.valueOf(strZzc2).length() + 50);
            sb2.append("Illegal type given to abstractRelationalCompare: ");
            sb2.append(strZzc2);
            sb2.append(".");
            throw new IllegalArgumentException(sb2.toString());
        }
        if ((zzqwVar instanceof zzre) || (zzqwVar instanceof zzrd) || (zzqwVar instanceof zzqz)) {
            zzqwVar = new zzrh(zzd(zzqwVar));
        }
        if ((zzqwVar2 instanceof zzre) || (zzqwVar2 instanceof zzrd) || (zzqwVar2 instanceof zzqz)) {
            zzqwVar2 = new zzrh(zzd(zzqwVar2));
        }
        if ((zzqwVar instanceof zzrh) && (zzqwVar2 instanceof zzrh)) {
            return ((zzrh) zzqwVar).zzk().compareTo(((zzrh) zzqwVar2).zzk()) < 0;
        }
        double dZzb = zzb(zzqwVar);
        double dZzb2 = zzb(zzqwVar2);
        if (Double.isNaN(dZzb) || Double.isNaN(dZzb2) || ((dZzb == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && dZzb2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) || ((dZzb == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && dZzb2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) || dZzb == Double.POSITIVE_INFINITY))) {
            return false;
        }
        if (dZzb2 == Double.POSITIVE_INFINITY) {
            return true;
        }
        if (dZzb2 == Double.NEGATIVE_INFINITY) {
            return false;
        }
        return dZzb == Double.NEGATIVE_INFINITY || Double.compare(dZzb, dZzb2) < 0;
    }

    public static boolean zzg(zzqw<?> zzqwVar) {
        Preconditions.checkArgument(zzqwVar != null);
        if (zzqwVar == zzra.zze || zzqwVar == zzra.zzd) {
            return false;
        }
        if (zzqwVar instanceof zzqx) {
            return ((zzqx) zzqwVar).zzi().booleanValue();
        }
        if (zzqwVar instanceof zzqy) {
            zzqy zzqyVar = (zzqy) zzqwVar;
            if (zzqyVar.zzi().doubleValue() == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || zzqyVar.zzi().doubleValue() == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || Double.isNaN(zzqyVar.zzi().doubleValue())) {
                return false;
            }
        } else if (zzqwVar instanceof zzrh) {
            if (((zzrh) zzqwVar).zzk().isEmpty()) {
                return false;
            }
        } else if (zzj(zzqwVar)) {
            String strZzc = zzqwVar.zzc();
            StringBuilder sb = new StringBuilder(String.valueOf(strZzc).length() + 33);
            sb.append("Illegal type given to isTruthy: ");
            sb.append(strZzc);
            sb.append(".");
            throw new IllegalArgumentException(sb.toString());
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:101:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean zzh(com.google.android.gms.internal.gtm.zzqw<?> r7, com.google.android.gms.internal.gtm.zzqw<?> r8) {
        /*
            Method dump skipped, instruction units count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzju.zzh(com.google.android.gms.internal.gtm.zzqw, com.google.android.gms.internal.gtm.zzqw):boolean");
    }

    private static String zzi(zzqw<?> zzqwVar) {
        return zzqwVar == zzra.zze ? "Undefined" : zzqwVar == zzra.zzd ? "Null" : zzqwVar instanceof zzqx ? "Boolean" : zzqwVar instanceof zzqy ? "Number" : zzqwVar instanceof zzrh ? "String" : "Object";
    }

    private static boolean zzj(zzqw<?> zzqwVar) {
        return (zzqwVar instanceof zzrf) || !(!(zzqwVar instanceof zzra) || zzqwVar == zzra.zze || zzqwVar == zzra.zzd);
    }
}
