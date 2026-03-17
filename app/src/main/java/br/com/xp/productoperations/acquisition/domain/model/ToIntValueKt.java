package br.com.xp.productoperations.acquisition.domain.model;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a-\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\b*\b\u0012\u0004\u0012\u00020\u00050\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "", "ColorUtils", "(Lretrofit2/Response;)I", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "", "p0", "Lkotlin/Pair;", "ColorUtilsCompanion", "(Lretrofit2/Response;Z)Lkotlin/Pair;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ToIntValueKt {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public static final int ColorUtils(Response<ResponseBody> response) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        int iCode = response.rawResponse.code();
        int i4 = FlutterError + 111;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iCode;
    }

    public static /* synthetic */ Pair ColorUtilsCompanion$default(Response response, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 95;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            z = false;
        }
        Pair<Integer, OrderProductValidation> pairColorUtilsCompanion = ColorUtilsCompanion(response, z);
        int i5 = ColorUtilsCompanion + 29;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return pairColorUtilsCompanion;
    }

    public static final Pair<Integer, OrderProductValidation> ColorUtilsCompanion(Response<OrderProductValidation> response, boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        OrderProductValidation orderProductValidation = response.body;
        if (orderProductValidation != null) {
            orderProductValidation.setOrderTrackId(UUID.randomUUID().toString());
            orderProductValidation.getValidations().setShouldTruncateValue(z);
            return new Pair<>(Integer.valueOf(response.rawResponse.code()), orderProductValidation);
        }
        Pair<Integer, OrderProductValidation> pair = new Pair<>(Integer.valueOf(response.rawResponse.code()), new OrderProductValidation(CollectionsKt.emptyList(), new Validations(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt.emptyList(), null, false, null, null, null, null, null, null, false, null, null, -536870912, null), null, null, null, null, CollectionsKt.emptyList(), null, null, 256, null));
        int i4 = FlutterError + 89;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pair;
    }
}
