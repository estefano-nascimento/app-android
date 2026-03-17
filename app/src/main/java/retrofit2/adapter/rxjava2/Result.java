package retrofit2.adapter.rxjava2;

import javax.annotation.Nullable;
import retrofit2.Response;

/* JADX INFO: loaded from: classes11.dex */
public final class Result<T> {

    @Nullable
    private final Throwable ColorUtils;

    @Nullable
    private final Response<T> FlutterError;

    public static <T> Result<T> ColorUtils(Throwable th) {
        if (th == null) {
            throw new NullPointerException("error == null");
        }
        return new Result<>(null, th);
    }

    public static <T> Result<T> IsEnabledMessageCompanion(Response<T> response) {
        if (response == null) {
            throw new NullPointerException("response == null");
        }
        return new Result<>(response, null);
    }

    private Result(@Nullable Response<T> response, @Nullable Throwable th) {
        this.FlutterError = response;
        this.ColorUtils = th;
    }
}
