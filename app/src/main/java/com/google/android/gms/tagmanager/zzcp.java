package com.google.android.gms.tagmanager;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface zzcp extends IInterface {
    Map zzb() throws RemoteException;

    void zzc(String str, String str2, Bundle bundle, long j) throws RemoteException;

    void zzd(zzcj zzcjVar) throws RemoteException;

    void zze(zzcm zzcmVar) throws RemoteException;
}
