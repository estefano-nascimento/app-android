package com.dynatrace.android.agent;

import android.os.Build;
import com.dynatrace.android.agent.util.Utility;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class RootDetector {
    private static final String TEST_KEYS = "test-keys";
    private static final String LOGTAG = Global.LOG_PREFIX + "RootDetector";
    private static final File SU_APK = new File("/system/app/Superuser.apk");
    private static final String[] WHICH_SU = {"/system/xbin/which", "su"};

    public static boolean isDeviceRooted() {
        return checkTestKeys() || checkSuperuserFiles() || checkSuBinary();
    }

    private static boolean checkSuBinary() {
        BufferedReader bufferedReader;
        try {
            Process processExec = Runtime.getRuntime().exec(WHICH_SU);
            try {
                ArrayList arrayList = new ArrayList();
                bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        arrayList.add(line);
                    } catch (Exception e) {
                        e = e;
                        if (Global.DEBUG) {
                            Utility.zlogE(LOGTAG, "unable to read response from 'which' command", e);
                        }
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e2) {
                                if (Global.DEBUG) {
                                    Utility.zlogE(LOGTAG, "unable to close stream", e2);
                                }
                            }
                        }
                        return false;
                    }
                }
                return arrayList.size() > 0;
            } catch (Exception e3) {
                e = e3;
                bufferedReader = null;
            }
        } catch (Exception unused) {
        }
    }

    private static boolean checkSuperuserFiles() {
        try {
            return SU_APK.exists();
        } catch (Exception e) {
            if (!Global.DEBUG) {
                return false;
            }
            Utility.zlogE(LOGTAG, SU_APK.toString(), e);
            return false;
        }
    }

    private static boolean checkTestKeys() {
        String str = Build.TAGS;
        return str != null && str.contains(TEST_KEYS);
    }
}
