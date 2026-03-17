package br.com.topaz.f1;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.security.ProviderInstaller;
import java.io.PrintStream;

/* JADX INFO: loaded from: classes2.dex */
public class r {

    class a implements ProviderInstaller.ProviderInstallListener {
        @Override // com.google.android.gms.security.ProviderInstaller.ProviderInstallListener
        public void onProviderInstalled() {
        }

        @Override // com.google.android.gms.security.ProviderInstaller.ProviderInstallListener
        public void onProviderInstallFailed(int i, Intent intent) {
            PrintStream printStream = System.err;
            StringBuilder sb = new StringBuilder("OFDHB:108 - ");
            sb.append(i);
            printStream.println(sb.toString());
        }

        a() {
        }
    }

    public static void a(Context context) {
        try {
            ProviderInstaller.installIfNeededAsync(context, new a());
        } catch (Exception unused) {
            System.err.println("OFDHB:109");
        }
    }
}
