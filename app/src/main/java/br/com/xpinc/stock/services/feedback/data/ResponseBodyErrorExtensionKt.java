package br.com.xpinc.stock.services.feedback.data;

import br.com.xpinc.stock.services.feedback.data.model.FeedbackErrorResponse;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lokhttp3/ResponseBody;", "Lbr/com/xpinc/stock/services/feedback/data/model/FeedbackErrorResponse;", "ColorUtils", "(Lokhttp3/ResponseBody;)Lbr/com/xpinc/stock/services/feedback/data/model/FeedbackErrorResponse;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ResponseBodyErrorExtensionKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    public static final FeedbackErrorResponse ColorUtils(ResponseBody responseBody) {
        Object objM1872constructorimpl;
        String strString;
        Object objFromJson;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(responseBody, "");
        Object obj = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            strString = responseBody.string();
            Intrinsics.checkNotNullExpressionValue(strString, "");
            Moshi moshiBuild = new Moshi.Builder().add((JsonAdapter.Factory) new KotlinJsonAdapterFactory()).build();
            Intrinsics.checkNotNullExpressionValue(moshiBuild, "");
            objFromJson = moshiBuild.adapter(FeedbackErrorResponse.class).fromJson(strString);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        if (objFromJson == null) {
            StringBuilder sb = new StringBuilder("Could not parse json data: ");
            sb.append(strString);
            sb.append(".\nTo object: ");
            sb.append(FeedbackErrorResponse.class);
            throw new IOException(sb.toString());
        }
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Result.m1872constructorimpl((FeedbackErrorResponse) objFromJson);
            throw null;
        }
        objM1872constructorimpl = Result.m1872constructorimpl((FeedbackErrorResponse) objFromJson);
        int i3 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            int i5 = ColorUtilsCompanion + 97;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 81 / 0;
            }
        } else {
            obj = objM1872constructorimpl;
        }
        return (FeedbackErrorResponse) obj;
    }
}
