package com.google.android.gms.tagmanager;

import android.os.Looper;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tagmanager.ContainerHolder;

/* JADX INFO: loaded from: classes9.dex */
final class zzaa implements ContainerHolder {
    private final Looper zza;
    private Container zzb;
    private Container zzc;
    private final Status zzd;
    private zzz zze;
    private zzy zzf;
    private boolean zzg;
    private TagManager zzh;

    public zzaa(TagManager tagManager, Looper looper, Container container, zzy zzyVar) {
        this.zzh = tagManager;
        this.zza = looper == null ? Looper.getMainLooper() : looper;
        this.zzb = container;
        this.zzf = zzyVar;
        this.zzd = Status.RESULT_SUCCESS;
        tagManager.zza(this);
    }

    private final void zzf() {
        zzz zzzVar = this.zze;
        if (zzzVar != null) {
            zzzVar.sendMessage(zzzVar.obtainMessage(1, this.zzc.zzc()));
        }
    }

    @Override // com.google.android.gms.tagmanager.ContainerHolder
    public final Container getContainer() {
        synchronized (this) {
            if (this.zzg) {
                zzdh.zza("ContainerHolder is released.");
                return null;
            }
            Container container = this.zzc;
            if (container != null) {
                this.zzb = container;
                this.zzc = null;
            }
            return this.zzb;
        }
    }

    @Override // com.google.android.gms.tagmanager.ContainerHolder
    public final void refresh() {
        synchronized (this) {
            if (this.zzg) {
                zzdh.zza("Refreshing a released ContainerHolder.");
            } else {
                this.zzf.zzb();
            }
        }
    }

    @Override // com.google.android.gms.common.api.Releasable
    public final void release() {
        synchronized (this) {
            if (this.zzg) {
                zzdh.zza("Releasing a released ContainerHolder.");
                return;
            }
            this.zzg = true;
            this.zzh.zzc(this);
            this.zzb.zze();
            this.zzb = null;
            this.zzc = null;
            this.zzf = null;
            this.zze = null;
        }
    }

    @Override // com.google.android.gms.tagmanager.ContainerHolder
    public final void setContainerAvailableListener(ContainerHolder.ContainerAvailableListener containerAvailableListener) {
        synchronized (this) {
            if (this.zzg) {
                zzdh.zza("ContainerHolder is released.");
                return;
            }
            if (containerAvailableListener == null) {
                this.zze = null;
                return;
            }
            this.zze = new zzz(this, containerAvailableListener, this.zza);
            if (this.zzc != null) {
                zzf();
            }
        }
    }

    final String zza() {
        if (!this.zzg) {
            return this.zzb.getContainerId();
        }
        zzdh.zza("getContainerId called on a released ContainerHolder.");
        return "";
    }

    final String zzb() {
        if (!this.zzg) {
            return this.zzf.zza();
        }
        zzdh.zza("setCtfeUrlPathAndQuery called on a released ContainerHolder.");
        return "";
    }

    public final void zzc(Container container) {
        synchronized (this) {
            if (this.zzg) {
                return;
            }
            this.zzc = container;
            zzf();
        }
    }

    public final void zzd(String str) {
        synchronized (this) {
            if (this.zzg) {
                return;
            }
            this.zzb.zzd(str);
        }
    }

    final void zze(String str) {
        if (this.zzg) {
            zzdh.zza("setCtfeUrlPathAndQuery called on a released ContainerHolder.");
        } else {
            this.zzf.zzc(str);
        }
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status getStatus() {
        return this.zzd;
    }

    public zzaa(Status status) {
        this.zzd = status;
        this.zza = null;
    }
}
