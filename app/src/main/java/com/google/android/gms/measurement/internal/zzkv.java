package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.text.TextUtils;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.android.gms.internal.measurement.zzra;
import java.util.HashMap;

/* JADX INFO: loaded from: classes9.dex */
public final class zzkv extends zzks {
    zzkv(zzlg zzlgVar) {
        super(zzlgVar);
    }

    private final String zzd(String str) throws Throwable {
        String strZzi = this.zzf.zzo().zzi(str);
        if (TextUtils.isEmpty(strZzi)) {
            return (String) zzeh.zzq.zza(null);
        }
        Uri uri = Uri.parse((String) zzeh.zzq.zza(null));
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.authority(strZzi + "." + uri.getAuthority());
        return builderBuildUpon.build().toString();
    }

    public final zzku zza(String str) throws Throwable {
        zzra.zzc();
        zzku zzkuVar = null;
        if (this.zzt.zzf().zzs(null, zzeh.zzaq)) {
            this.zzt.zzaA().zzj().zza("sgtm feature flag enabled.");
            zzh zzhVarZzj = this.zzf.zzi().zzj(str);
            if (zzhVarZzj == null) {
                return new zzku(zzd(str));
            }
            if (zzhVarZzj.zzan()) {
                this.zzt.zzaA().zzj().zza("sgtm upload enabled in manifest.");
                com.google.android.gms.internal.measurement.zzff zzffVarZze = this.zzf.zzo().zze(zzhVarZzj.zzu());
                if (zzffVarZze != null) {
                    String strZzj = zzffVarZze.zzj();
                    if (!TextUtils.isEmpty(strZzj)) {
                        String strZzi = zzffVarZze.zzi();
                        this.zzt.zzaA().zzj().zzc("sgtm configured with upload_url, server_info", strZzj, true != TextUtils.isEmpty(strZzi) ? CoreConstants.Wrapper.Type.NONE : "Y");
                        if (TextUtils.isEmpty(strZzi)) {
                            this.zzt.zzay();
                            zzkuVar = new zzku(strZzj);
                        } else {
                            HashMap map = new HashMap();
                            map.put("x-google-sgtm-server-info", strZzi);
                            zzkuVar = new zzku(strZzj, map);
                        }
                    }
                }
            }
            if (zzkuVar != null) {
                return zzkuVar;
            }
        }
        return new zzku(zzd(str));
    }
}
