package x;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes6.dex */
public final class d4 extends Lambda implements Function0<OkHttpClient> {
    public static final d4 ColorUtils = new d4();

    @Override // kotlin.jvm.functions.Function0
    public final OkHttpClient invoke() {
        return new OkHttpClient();
    }

    public d4() {
        super(0);
    }
}
