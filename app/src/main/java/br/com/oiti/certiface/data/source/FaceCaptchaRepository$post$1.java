package br.com.oiti.certiface.data.source;

import java.io.InterruptedIOException;
import java.util.ConcurrentModificationException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "run", "()V"}, k = 3, mv = {1, 4, 2})
public final class FaceCaptchaRepository$post$1 implements Runnable {
    final /* synthetic */ Function0 $IsEnabledMessage;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.$IsEnabledMessage.invoke();
        } catch (InterruptedIOException e) {
            e.printStackTrace();
        } catch (ConcurrentModificationException e2) {
            e2.printStackTrace();
        }
    }

    public FaceCaptchaRepository$post$1(Function0 function0) {
        this.$IsEnabledMessage = function0;
    }
}
