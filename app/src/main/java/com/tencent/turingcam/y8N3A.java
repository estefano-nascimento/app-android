package com.tencent.turingcam;

import android.content.Context;
import android.content.pm.Signature;
import android.os.IBinder;
import android.os.Parcel;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes10.dex */
public class y8N3A extends SWw7W {
    public static final String a = IJMwu.a(IJMwu.i);

    @Override // com.tencent.turingcam.SWw7W
    public String a(IBinder iBinder) {
        Context context;
        synchronized (arWPM.class) {
            context = arWPM.a;
        }
        String packageName = context.getPackageName();
        Signature[] signatureArrA = vneRm.a(context, packageName);
        String string = null;
        if (signatureArrA != null && signatureArrA.length > 0) {
            byte[] byteArray = signatureArrA[0].toByteArray();
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                if (messageDigest != null) {
                    byte[] bArrDigest = messageDigest.digest(byteArray);
                    StringBuilder sb = new StringBuilder();
                    for (byte b : bArrDigest) {
                        sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
                    }
                    string = sb.toString();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        String strA = IJMwu.a(IJMwu.j);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(a);
            parcelObtain.writeString(packageName);
            parcelObtain.writeString(string);
            parcelObtain.writeString(strA);
            iBinder.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
