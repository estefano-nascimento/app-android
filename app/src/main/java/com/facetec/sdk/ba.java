package com.facetec.sdk;

import android.content.Context;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes4.dex */
final class ba {
    ba() {
    }

    static void c(final Context context) {
        dk.b(new Runnable() { // from class: com.facetec.sdk.ba$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                ba.a(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Context context) throws Throwable {
        bc.a("BT");
        bc.c("BT");
        bc.a("RWT");
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("tmp_rw", 0);
            fileOutputStreamOpenFileOutput.write("abcdefghijklmnopqrstuvwxyz1234567890".getBytes());
            fileOutputStreamOpenFileOutput.flush();
            fileOutputStreamOpenFileOutput.close();
        } catch (Exception unused) {
        }
        try {
            FileInputStream fileInputStreamOpenFileInput = context.openFileInput("tmp_rw");
            while (fileInputStreamOpenFileInput.read() != -1) {
            }
            fileInputStreamOpenFileInput.close();
        } catch (Exception unused2) {
        }
        bc.c("RWT");
    }
}
