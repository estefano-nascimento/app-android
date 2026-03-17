package io.jsonwebtoken.lang;

import java.security.Provider;
import java.security.Security;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public final class RuntimeEnvironment {
    private static final AtomicBoolean ColorUtilsCompanion = new AtomicBoolean(false);
    public static final boolean IsEnabledMessageCompanion = Classes.FlutterError("org.bouncycastle.jce.provider.BouncyCastleProvider");

    private RuntimeEnvironment() {
    }

    static {
        ColorUtils();
    }

    public static void ColorUtils() {
        if (!IsEnabledMessageCompanion || ColorUtilsCompanion.get()) {
            return;
        }
        try {
            Class clsColorUtils = Classes.ColorUtils("org.bouncycastle.jce.provider.BouncyCastleProvider");
            for (Provider provider : Security.getProviders()) {
                if (clsColorUtils.isInstance(provider)) {
                    ColorUtilsCompanion.set(true);
                    return;
                }
            }
            Security.addProvider((Provider) Classes.IsEnabledMessageCompanion(clsColorUtils));
            ColorUtilsCompanion.set(true);
        } catch (UnknownClassException unused) {
        }
    }
}
