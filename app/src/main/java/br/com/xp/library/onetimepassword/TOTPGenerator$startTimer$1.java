package br.com.xp.library.onetimepassword;

import android.os.Handler;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "run", "()V"}, k = 3, mv = {2, 2, 0})
final class TOTPGenerator$startTimer$1 implements Runnable {
    private static int $FlutterError = 0;
    private static int $IsEnabledMessageCompanion = 1;
    final /* synthetic */ long $ColorUtils;
    final /* synthetic */ Function1 $ColorUtilsCompanion;
    final /* synthetic */ TOTPGenerator IsEnabledMessage;

    @Override // java.lang.Runnable
    public final void run() throws NoSuchAlgorithmException, InvalidKeyException {
        int i = 2 % 2;
        this.$ColorUtilsCompanion.invoke(this.IsEnabledMessage.ColorUtilsCompanion(new Date(System.currentTimeMillis() / 1000)));
        Handler handlerAccess$getHandler$p = TOTPGenerator.access$getHandler$p(this.IsEnabledMessage);
        if (handlerAccess$getHandler$p != null) {
            int i2 = $FlutterError + 7;
            $IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Runnable runnableAccess$getRunnable$p = TOTPGenerator.access$getRunnable$p(this.IsEnabledMessage);
            if (i3 != 0) {
                handlerAccess$getHandler$p.postDelayed(runnableAccess$getRunnable$p, this.$ColorUtils);
                return;
            }
            handlerAccess$getHandler$p.postDelayed(runnableAccess$getRunnable$p, this.$ColorUtils);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
