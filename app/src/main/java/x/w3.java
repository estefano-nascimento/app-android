package x;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import x.w;

/* JADX INFO: loaded from: classes6.dex */
public final class w3 extends Lambda implements Function0<w> {
    public static final w3 FlutterError = new w3();

    @Override // kotlin.jvm.functions.Function0
    public final w invoke() {
        w.a aVar = w.ColorUtils;
        w wVar = w.FlutterError;
        if (wVar == null) {
            synchronized (aVar) {
                wVar = w.FlutterError;
                if (wVar == null) {
                    wVar = new w();
                    w.FlutterError = wVar;
                }
            }
        }
        return wVar;
    }

    public w3() {
        super(0);
    }
}
