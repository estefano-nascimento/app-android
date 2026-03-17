package br.com.xpinc.stock.trading.order.di;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001J\r\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0002\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/trading/order/di/StockTradingOrderModule$Companion$nullOnEmptyConverterFactory$1;", "Lretrofit2/Converter$Factory;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/trading/order/di/StockTradingOrderModule$Companion$nullOnEmptyConverterFactory$1;", "Ljava/lang/reflect/Type;", "p0", "", "", "p1", "Lretrofit2/Retrofit;", "p2", "Lbr/com/xpinc/stock/trading/order/di/StockTradingOrderModule$Companion$nullOnEmptyConverterFactory$1$responseBodyConverter$1;", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/trading/order/di/StockTradingOrderModule$Companion$nullOnEmptyConverterFactory$1$responseBodyConverter$1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderModule$Companion$nullOnEmptyConverterFactory$1 extends Converter.Factory {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    StockTradingOrderModule$Companion$nullOnEmptyConverterFactory$1() {
    }

    @Override // retrofit2.Converter.Factory
    public final /* synthetic */ Converter ColorUtilsCompanion(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderModule$Companion$nullOnEmptyConverterFactory$1$responseBodyConverter$1 stockTradingOrderModule$Companion$nullOnEmptyConverterFactory$1$responseBodyConverter$1IsEnabledMessageCompanion = IsEnabledMessageCompanion(type, annotationArr, retrofit);
        int i4 = ColorUtilsCompanion + 9;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingOrderModule$Companion$nullOnEmptyConverterFactory$1$responseBodyConverter$1IsEnabledMessageCompanion;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [br.com.xpinc.stock.trading.order.di.StockTradingOrderModule$Companion$nullOnEmptyConverterFactory$1$responseBodyConverter$1] */
    private StockTradingOrderModule$Companion$nullOnEmptyConverterFactory$1$responseBodyConverter$1 IsEnabledMessageCompanion(final Type p0, final Annotation[] p1, final Retrofit p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        ?? r1 = new Converter<ResponseBody, Object>(p2, this, p0, p1) { // from class: br.com.xpinc.stock.trading.order.di.StockTradingOrderModule$Companion$nullOnEmptyConverterFactory$1$responseBodyConverter$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
            private final Converter<ResponseBody, Object> FlutterError;

            {
                this.FlutterError = p2.ColorUtilsCompanion(this.IsEnabledMessageCompanion(), p0, p1);
            }

            @Override // retrofit2.Converter
            public final /* synthetic */ Object IsEnabledMessageCompanion(ResponseBody responseBody) throws IOException {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 79;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object objColorUtilsCompanion = ColorUtilsCompanion(responseBody);
                int i5 = IsEnabledMessageCompanion + 117;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return objColorUtilsCompanion;
            }

            private Object ColorUtilsCompanion(ResponseBody p02) throws IOException {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 47;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                if (p02.contentLength() == 0) {
                    return null;
                }
                int i5 = ColorUtils + 47;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                Object objIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion(p02);
                if (i6 == 0) {
                    return objIsEnabledMessageCompanion;
                }
                int i7 = 43 / 0;
                return objIsEnabledMessageCompanion;
            }
        };
        int i2 = ColorUtils + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return r1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockTradingOrderModule$Companion$nullOnEmptyConverterFactory$1 IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 59;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 87;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return this;
    }
}
