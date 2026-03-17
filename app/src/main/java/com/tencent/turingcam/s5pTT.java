package com.tencent.turingcam;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.zip.DeflaterOutputStream;

/* JADX INFO: loaded from: classes10.dex */
public class s5pTT {
    public sWkeo a(CvowV cvowV) {
        sWkeo swkeo = new sWkeo();
        swkeo.a = a(cvowV, "KwkMYlgaRO6pFxezS28Ar7bZiDBWVQ0h");
        return swkeo;
    }

    public sWkeo a(XnM3A xnM3A) {
        sWkeo swkeo = new sWkeo();
        swkeo.a = a(xnM3A, "KwkMYlgaRO6pFxezS28Ar7bZiDBWVQ0h");
        return swkeo;
    }

    private byte[] a(kB0t4 kb0t4, String str) {
        byte[] byteArray;
        fa2Ik fa2ik = new fa2Ik(128);
        kb0t4.a(fa2ik);
        byte[] bArrA = fa2ik.a();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream);
        try {
            try {
                deflaterOutputStream.write(bArrA);
                deflaterOutputStream.finish();
                byteArray = byteArrayOutputStream.toByteArray();
                try {
                    byteArrayOutputStream.close();
                    deflaterOutputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } catch (Exception unused) {
                byteArrayOutputStream.close();
                deflaterOutputStream.close();
                byteArray = null;
                return EjxAs.b(byteArray, str.getBytes(Charset.forName("UTF-8")));
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                    deflaterOutputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                throw th;
            }
        } catch (IOException e3) {
            e3.printStackTrace();
            byteArray = null;
            return EjxAs.b(byteArray, str.getBytes(Charset.forName("UTF-8")));
        }
        return EjxAs.b(byteArray, str.getBytes(Charset.forName("UTF-8")));
    }
}
