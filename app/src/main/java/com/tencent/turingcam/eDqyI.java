package com.tencent.turingcam;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes10.dex */
public class eDqyI implements Callable<F2BEC> {
    @Override // java.util.concurrent.Callable
    public F2BEC call() {
        Context context;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return null;
        }
        synchronized (arWPM.class) {
            context = arWPM.a;
        }
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            kWj12 kwj12 = new kWj12();
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            if (!context.bindService(intent, kwj12, 1)) {
                return null;
            }
            try {
                IBinder iBinderA = kwj12.a();
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    iBinderA.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    String string = parcelObtain2.readString();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    parcelObtain = Parcel.obtain();
                    parcelObtain2 = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                        parcelObtain.writeInt(1);
                        iBinderA.transact(2, parcelObtain, parcelObtain2, 0);
                        parcelObtain2.readException();
                        boolean z = parcelObtain2.readInt() != 0;
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return new F2BEC(string, z);
                    } finally {
                    }
                } finally {
                }
            } catch (Exception unused) {
                return null;
            } finally {
                context.unbindService(kwj12);
            }
        } catch (Exception unused2) {
            return null;
        }
    }
}
