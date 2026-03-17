package br.com.xpinc.stock.commons.extensions;

import br.com.xpinc.stock.commons.data.model.ErrorResponse;
import br.com.xpinc.stock.commons.data.model.StockErrorResponse;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory;
import java.io.IOException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lokhttp3/ResponseBody;", "Lbr/com/xpinc/stock/commons/data/model/ErrorResponse;", "IsEnabledMessageCompanion", "(Lokhttp3/ResponseBody;)Lbr/com/xpinc/stock/commons/data/model/ErrorResponse;", "Lbr/com/xpinc/stock/commons/data/model/StockErrorResponse;", "FlutterError", "(Lokhttp3/ResponseBody;)Lbr/com/xpinc/stock/commons/data/model/StockErrorResponse;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ResponseBodyExtensionsKt {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final StockErrorResponse FlutterError(ResponseBody responseBody) throws Exception {
        String strString;
        Object objM1872constructorimpl;
        Object objFromJson;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (responseBody != null) {
            strString = responseBody.string();
            int i3 = IsEnabledMessageCompanion + 25;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        } else {
            strString = null;
        }
        String strIsEnabledMessageCompanion = StringExtensionsKt.IsEnabledMessageCompanion(strString);
        if (strIsEnabledMessageCompanion != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Moshi moshiBuild = new Moshi.Builder().add((JsonAdapter.Factory) new KotlinJsonAdapterFactory()).build();
                Intrinsics.checkNotNullExpressionValue(moshiBuild, "");
                objFromJson = moshiBuild.adapter(StockErrorResponse.class).fromJson(strIsEnabledMessageCompanion);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
            }
            if (objFromJson == null) {
                StringBuilder sb = new StringBuilder("Could not parse json data: ");
                sb.append(strIsEnabledMessageCompanion);
                sb.append(".\nTo object: ");
                sb.append(StockErrorResponse.class);
                throw new IOException(sb.toString());
            }
            objM1872constructorimpl = Result.m1872constructorimpl((StockErrorResponse) objFromJson);
            int i5 = IsEnabledMessage + 113;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            StockErrorResponse stockErrorResponse = (StockErrorResponse) (Result.m1878isFailureimpl(objM1872constructorimpl) ^ true ? objM1872constructorimpl : null);
            if (stockErrorResponse != null) {
                return stockErrorResponse;
            }
        }
        return new StockErrorResponse(null, null, null, null, null, 31, null);
    }

    @Deprecated(message = "This class is deprecated for convertErrorBody", replaceWith = @ReplaceWith(expression = "convertStockErrorBody", imports = {}))
    public static final ErrorResponse IsEnabledMessageCompanion(ResponseBody responseBody) throws IOException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(responseBody, "");
        String string = responseBody.source().toString();
        Moshi moshiBuild = new Moshi.Builder().build();
        Intrinsics.checkNotNullExpressionValue(moshiBuild, "");
        Object objFromJson = moshiBuild.adapter(ErrorResponse.class).fromJson(string);
        if (objFromJson == null) {
            StringBuilder sb = new StringBuilder("Could not parse json data: ");
            sb.append(string);
            sb.append(".\nTo object: ");
            sb.append(ErrorResponse.class);
            throw new IOException(sb.toString());
        }
        int i2 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        ErrorResponse errorResponse = (ErrorResponse) objFromJson;
        if (errorResponse != null) {
            return errorResponse;
        }
        ErrorResponse errorResponse2 = new ErrorResponse(null, null, null, null, 15, null);
        int i3 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return errorResponse2;
    }
}
