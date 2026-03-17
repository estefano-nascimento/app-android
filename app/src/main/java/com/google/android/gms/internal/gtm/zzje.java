package com.google.android.gms.internal.gtm;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.RemoteException;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.io.File;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes9.dex */
public final class zzje {
    private static volatile zzje zzb;
    private final Context zzd;
    private final com.google.android.gms.tagmanager.zzcp zze;
    private final com.google.android.gms.tagmanager.zzcg zzf;
    private final zzjn zzg;
    private final ExecutorService zzh;
    private final ScheduledExecutorService zzi;
    private final zzhs zzj;
    private final zziz zzk;
    private String zzm;
    private String zzn;
    private static final Pattern zza = Pattern.compile("(gtm-[a-z0-9]{1,10})\\.json", 2);
    private static final zzjd zzc = new zzio();
    private final Object zzl = new Object();
    private int zzo = 1;
    private final Queue<Runnable> zzp = new LinkedList();
    private volatile boolean zzq = false;
    private volatile boolean zzr = false;

    zzje(Context context, com.google.android.gms.tagmanager.zzcp zzcpVar, com.google.android.gms.tagmanager.zzcg zzcgVar, zzjn zzjnVar, ExecutorService executorService, ScheduledExecutorService scheduledExecutorService, zzhs zzhsVar, zziz zzizVar) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(zzcpVar);
        this.zzd = context;
        this.zze = zzcpVar;
        this.zzf = zzcgVar;
        this.zzg = zzjnVar;
        this.zzh = executorService;
        this.zzi = scheduledExecutorService;
        this.zzj = zzhsVar;
        this.zzk = zzizVar;
    }

    public static zzje zzf(Context context, com.google.android.gms.tagmanager.zzcp zzcpVar, com.google.android.gms.tagmanager.zzcg zzcgVar) {
        Preconditions.checkNotNull(context);
        zzje zzjeVar = zzb;
        if (zzjeVar == null) {
            synchronized (zzje.class) {
                zzjeVar = zzb;
                if (zzjeVar == null) {
                    zzjeVar = new zzje(context, zzcpVar, zzcgVar, new zzjn(context, ConnectionTracker.getInstance()), zzjk.zza(context), zzjm.zza, zzhs.zza(), new zziz(context));
                    zzb = zzjeVar;
                }
            }
        }
        return zzjeVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<String, String> zzp(String[] strArr) {
        String str;
        zzhl.zzd("Looking up container asset.");
        String str2 = this.zzm;
        if (str2 != null && (str = this.zzn) != null) {
            return Pair.create(str2, str);
        }
        try {
            String[] strArrZzb = this.zzk.zzb("containers");
            boolean z = false;
            for (int i = 0; i < strArrZzb.length; i++) {
                Pattern pattern = zza;
                Matcher matcher = pattern.matcher(strArrZzb[i]);
                if (!matcher.matches()) {
                    zzhl.zze(String.format("Ignoring container asset %s (does not match %s)", strArrZzb[i], pattern.pattern()));
                } else if (z) {
                    String strValueOf = String.valueOf(strArrZzb[i]);
                    zzhl.zze(strValueOf.length() != 0 ? "Extra container asset found, will not be loaded: ".concat(strValueOf) : new String("Extra container asset found, will not be loaded: "));
                } else {
                    this.zzm = matcher.group(1);
                    String str3 = File.separator;
                    String str4 = strArrZzb[i];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 10 + String.valueOf(str4).length());
                    sb.append("containers");
                    sb.append(str3);
                    sb.append(str4);
                    this.zzn = sb.toString();
                    String strValueOf2 = String.valueOf(this.zzm);
                    zzhl.zzd(strValueOf2.length() != 0 ? "Asset found for container ".concat(strValueOf2) : new String("Asset found for container "));
                    z = true;
                }
            }
            if (!z) {
                zzhl.zze("No container asset found in /assets/containers. Checking top level /assets directory for container assets.");
                try {
                    String[] strArrZza = this.zzk.zza();
                    boolean z2 = false;
                    for (int i2 = 0; i2 < strArrZza.length; i2++) {
                        Matcher matcher2 = zza.matcher(strArrZza[i2]);
                        if (matcher2.matches()) {
                            if (z2) {
                                String strValueOf3 = String.valueOf(strArrZza[i2]);
                                zzhl.zze(strValueOf3.length() != 0 ? "Extra container asset found, will not be loaded: ".concat(strValueOf3) : new String("Extra container asset found, will not be loaded: "));
                            } else {
                                String strGroup = matcher2.group(1);
                                this.zzm = strGroup;
                                this.zzn = strArrZza[i2];
                                String strValueOf4 = String.valueOf(strGroup);
                                zzhl.zzd(strValueOf4.length() != 0 ? "Asset found for container ".concat(strValueOf4) : new String("Asset found for container "));
                                zzhl.zze("Loading container assets from top level /assets directory. Please move the container asset to /assets/containers");
                                z2 = true;
                            }
                        }
                    }
                } catch (IOException e) {
                    zzhl.zzb("Failed to enumerate assets.", e);
                    return Pair.create(null, null);
                }
            }
            return Pair.create(this.zzm, this.zzn);
        } catch (IOException e2) {
            zzhl.zzb(String.format("Failed to enumerate assets in folder %s", "containers"), e2);
            return Pair.create(null, null);
        }
    }

    public final void zzm(String[] strArr) {
        zzhl.zzd("Initializing Tag Manager.");
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.zzl) {
            if (this.zzq) {
                return;
            }
            try {
                Context context = this.zzd;
                try {
                    ServiceInfo serviceInfo = context.getPackageManager().getServiceInfo(new ComponentName(context.getPackageName(), "com.google.android.gms.tagmanager.TagManagerService"), 0);
                    if (serviceInfo != null) {
                        if (serviceInfo.enabled) {
                            Pair<String, String> pairZzp = zzp(null);
                            String str = (String) pairZzp.first;
                            String str2 = (String) pairZzp.second;
                            if (str == null || str2 == null) {
                                zzhl.zze("Tag Manager's event handler WILL NOT be installed (no container loaded)");
                            } else {
                                zzhl.zzc(str.length() != 0 ? "Loading container ".concat(str) : new String("Loading container "));
                                this.zzh.execute(new zzit(this, str, str2, null));
                                this.zzi.schedule(new zziv(this), 5000L, TimeUnit.MILLISECONDS);
                                if (!this.zzr) {
                                    zzhl.zzc("Installing Tag Manager event handler.");
                                    this.zzr = true;
                                    try {
                                        this.zze.zze(new zziq(this));
                                    } catch (RemoteException e) {
                                        zzgt.zzb("Error communicating with measurement proxy: ", e, this.zzd);
                                    }
                                    try {
                                        this.zze.zzd(new zzis(this));
                                    } catch (RemoteException e2) {
                                        zzgt.zzb("Error communicating with measurement proxy: ", e2, this.zzd);
                                    }
                                    this.zzd.registerComponentCallbacks(new zzix(this));
                                    zzhl.zzc("Tag Manager event handler installed.");
                                }
                            }
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            StringBuilder sb = new StringBuilder(53);
                            sb.append("Tag Manager initilization took ");
                            sb.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
                            sb.append("ms");
                            zzhl.zzc(sb.toString());
                            return;
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
                zzhl.zze("Tag Manager fails to initialize (TagManagerService not enabled in the manifest)");
            } finally {
                this.zzq = true;
            }
        }
    }

    final void zzn(Uri uri) {
        this.zzh.execute(new zziy(this, uri));
    }
}
