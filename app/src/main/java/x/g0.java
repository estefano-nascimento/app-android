package x;

import com.dynatrace.android.callback.OkCallback;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* JADX INFO: loaded from: classes6.dex */
public final class g0 implements e0 {
    public final OkHttpClient ColorUtils;

    @Override // x.e0
    public final void IsEnabledMessage(c0 c0Var) {
        Intrinsics.checkNotNullParameter(c0Var, "");
        OkCallback.enqueue(this.ColorUtils.newCall(new Request.Builder().url("https://cdn.xpi.com.br/bbx/i/mobile.png").get().build()), new f0(c0Var));
    }

    public g0(OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter(okHttpClient, "");
        this.ColorUtils = okHttpClient;
    }
}
