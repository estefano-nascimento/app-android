package com.google.android.gms.internal.p003firebaseauthapi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.auth.api.phone.SmsRetriever;
import com.google.android.gms.common.api.Status;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes9.dex */
final class zzacb extends BroadcastReceiver {
    final /* synthetic */ zzacd zza;
    private final String zzb;

    public zzacb(zzacd zzacdVar, String str) {
        this.zza = zzacdVar;
        this.zzb = str;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (SmsRetriever.SMS_RETRIEVED_ACTION.equals(intent.getAction())) {
            Bundle extras = intent.getExtras();
            if (((Status) extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS")).getStatusCode() == 0) {
                String str = (String) extras.get(SmsRetriever.EXTRA_SMS_MESSAGE);
                zzacc zzaccVar = (zzacc) this.zza.zzd.get(this.zzb);
                if (zzaccVar == null) {
                    zzacd.zza.e("Verification code received with no active retrieval session.", new Object[0]);
                } else {
                    Matcher matcher = Pattern.compile("(?<!\\d)\\d{6}(?!\\d)").matcher(str);
                    zzaccVar.zze = matcher.find() ? matcher.group() : null;
                    if (zzaccVar.zze == null) {
                        zzacd.zza.e("Unable to extract verification code.", new Object[0]);
                    } else if (!zzag.zzd(zzaccVar.zzd)) {
                        zzacd.zzd(this.zza, this.zzb);
                    }
                }
            }
            context.getApplicationContext().unregisterReceiver(this);
        }
    }
}
