package x;

import com.dynatrace.android.callback.OkCallback;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class f0 implements Callback {
    public final /* synthetic */ Function1<String, Unit> IsEnabledMessage;

    @Override // okhttp3.Callback
    public final void onResponse(Call call, Response response) {
        OkCallback.onResponse_enter(call, response);
        try {
            Intrinsics.checkNotNullParameter(call, "");
            Intrinsics.checkNotNullParameter(response, "");
            try {
                this.IsEnabledMessage.invoke(response.header(HttpHeaders.DATE));
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(response, null);
            } finally {
            }
        } finally {
            OkCallback.onResponse_exit();
        }
    }

    @Override // okhttp3.Callback
    public final void onFailure(Call call, IOException iOException) {
        OkCallback.onFailure_enter(call, iOException);
        try {
            Intrinsics.checkNotNullParameter(call, "");
            Intrinsics.checkNotNullParameter(iOException, "");
            iOException.getLocalizedMessage();
            this.IsEnabledMessage.invoke(null);
        } finally {
            OkCallback.onFailure_exit();
        }
    }

    public f0(c0 c0Var) {
        this.IsEnabledMessage = c0Var;
    }
}
