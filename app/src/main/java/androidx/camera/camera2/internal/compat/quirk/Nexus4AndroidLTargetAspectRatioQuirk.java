package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.Quirk;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class Nexus4AndroidLTargetAspectRatioQuirk implements Quirk {
    private static final List<String> FlutterError = Arrays.asList("NEXUS 4");

    public static int IsEnabledMessageCompanion() {
        return 2;
    }

    static boolean IsEnabledMessage() {
        "GOOGLE".equals(Build.BRAND.toUpperCase());
        return false;
    }
}
