package br.com.xpinc.stock.management.position.positiontab.di;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\r\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/di/StockPositionModule$Companion$nullOnEmptyConverterFactory$1;", "Lretrofit2/Converter$Factory;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/management/position/positiontab/di/StockPositionModule$Companion$nullOnEmptyConverterFactory$1;", "Ljava/lang/reflect/Type;", "p0", "", "", "p1", "Lretrofit2/Retrofit;", "p2", "Lbr/com/xpinc/stock/management/position/positiontab/di/StockPositionModule$Companion$nullOnEmptyConverterFactory$1$responseBodyConverter$1;", "IsEnabledMessageCompanion", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/management/position/positiontab/di/StockPositionModule$Companion$nullOnEmptyConverterFactory$1$responseBodyConverter$1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionModule$Companion$nullOnEmptyConverterFactory$1 extends Converter.Factory {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    StockPositionModule$Companion$nullOnEmptyConverterFactory$1() {
    }

    @Override // retrofit2.Converter.Factory
    public final /* synthetic */ Converter ColorUtilsCompanion(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockPositionModule$Companion$nullOnEmptyConverterFactory$1$responseBodyConverter$1 stockPositionModule$Companion$nullOnEmptyConverterFactory$1$responseBodyConverter$1IsEnabledMessageCompanion = IsEnabledMessageCompanion(type, annotationArr, retrofit);
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 81;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return stockPositionModule$Companion$nullOnEmptyConverterFactory$1$responseBodyConverter$1IsEnabledMessageCompanion;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [br.com.xpinc.stock.management.position.positiontab.di.StockPositionModule$Companion$nullOnEmptyConverterFactory$1$responseBodyConverter$1] */
    private StockPositionModule$Companion$nullOnEmptyConverterFactory$1$responseBodyConverter$1 IsEnabledMessageCompanion(final Type p0, final Annotation[] p1, final Retrofit p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        ?? r1 = new Converter<ResponseBody, Object>(p2, this, p0, p1) { // from class: br.com.xpinc.stock.management.position.positiontab.di.StockPositionModule$Companion$nullOnEmptyConverterFactory$1$responseBodyConverter$1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;
            private final Converter<ResponseBody, Object> ColorUtils;

            {
                this.ColorUtils = p2.ColorUtilsCompanion(this.ColorUtilsCompanion(), p0, p1);
            }

            @Override // retrofit2.Converter
            public final /* synthetic */ Object IsEnabledMessageCompanion(ResponseBody responseBody) throws IOException {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 1;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Object objIsEnabledMessageCompanion2 = IsEnabledMessageCompanion2(responseBody);
                int i5 = IsEnabledMessage + 21;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return objIsEnabledMessageCompanion2;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: avoid collision after fix types in other method */
            private Object IsEnabledMessageCompanion2(ResponseBody p02) throws IOException {
                int i2 = 2 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                if (p02.contentLength() == 0) {
                    return null;
                }
                int i3 = FlutterError + 63;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Object objIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion(p02);
                int i5 = IsEnabledMessage + 67;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return objIsEnabledMessageCompanion;
            }
        };
        int i2 = ColorUtils + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return r1;
    }

    public final StockPositionModule$Companion$nullOnEmptyConverterFactory$1 ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 5;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return this;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
