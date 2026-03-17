package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.model.base.PixServiceException;
import com.squareup.moshi.Moshi;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import retrofit2.HttpException;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/pix/pix_service/api/CoroutineNetworkHelper;", "Lbr/com/xpinc/pix/pix_service/api/ICoroutineNetworkHelper;", "Lcom/squareup/moshi/Moshi;", "p0", "<init>", "(Lcom/squareup/moshi/Moshi;)V", "Lretrofit2/HttpException;", "Lbr/com/xpinc/pix/pix_service/model/base/PixServiceException;", "ColorUtilsCompanion", "(Lretrofit2/HttpException;)Lbr/com/xpinc/pix/pix_service/model/base/PixServiceException;", "IsEnabledMessageCompanion", "Lcom/squareup/moshi/Moshi;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CoroutineNetworkHelper implements ICoroutineNetworkHelper {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Moshi ColorUtils;

    @Inject
    public CoroutineNetworkHelper(Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "");
        this.ColorUtils = moshi;
    }

    public static final /* synthetic */ PixServiceException IsEnabledMessage(CoroutineNetworkHelper coroutineNetworkHelper, HttpException httpException) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return coroutineNetworkHelper.ColorUtilsCompanion(httpException);
        }
        coroutineNetworkHelper.ColorUtilsCompanion(httpException);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final PixServiceException ColorUtilsCompanion(HttpException p0) {
        int i = 2 % 2;
        try {
            Response<?> response = p0.FlutterError;
            if (response == null) {
                return null;
            }
            int i2 = ColorUtilsCompanion + 71;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            ResponseBody responseBody = response.errorBody;
            if (responseBody == null) {
                return null;
            }
            int i4 = ColorUtilsCompanion + 7;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            BufferedSource bufferedSourceSource = responseBody.source();
            if (bufferedSourceSource == null) {
                return null;
            }
            int i6 = ColorUtilsCompanion + 1;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return (PixServiceException) this.ColorUtils.adapter(PixServiceException.class).fromJson(bufferedSourceSource);
        } catch (Exception unused) {
            return null;
        }
    }
}
