package br.com.topaz.q;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes2.dex */
public class b implements d {
    @Override // br.com.topaz.q.d
    public String a() {
        return b();
    }

    private String b() {
        Process processExec;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            processExec = Runtime.getRuntime().exec(new String[]{"which", "su"});
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            processExec = null;
        }
        try {
            if (bufferedReader.readLine() != null) {
                try {
                    bufferedReader.close();
                } catch (IOException unused3) {
                }
                processExec.destroy();
                return "true";
            }
            try {
                bufferedReader.close();
            } catch (IOException unused4) {
            }
            processExec.destroy();
            return "false";
        } catch (Throwable unused5) {
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (IOException unused6) {
                }
            }
            if (processExec != null) {
                processExec.destroy();
            }
            return "false";
        }
    }
}
