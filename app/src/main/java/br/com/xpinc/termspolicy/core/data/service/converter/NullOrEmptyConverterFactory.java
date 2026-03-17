package br.com.xpinc.termspolicy.core.data.service.converter;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\r\u001a\f\u0012\u0004\u0012\u00020\f\u0012\u0002\b\u00030\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/termspolicy/core/data/service/converter/NullOrEmptyConverterFactory;", "Lretrofit2/Converter$Factory;", "<init>", "()V", "Ljava/lang/reflect/Type;", "p0", "", "", "p1", "Lretrofit2/Retrofit;", "p2", "Lretrofit2/Converter;", "Lokhttp3/ResponseBody;", "ColorUtilsCompanion", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lretrofit2/Converter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NullOrEmptyConverterFactory extends Converter.Factory {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // retrofit2.Converter.Factory
    public final Converter<ResponseBody, ?> ColorUtilsCompanion(Type p0, Annotation[] p1, Retrofit p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        final Converter converterColorUtilsCompanion = p2.ColorUtilsCompanion(this, p0, p1);
        Intrinsics.checkNotNullExpressionValue(converterColorUtilsCompanion, "");
        Converter<ResponseBody, ?> converter = new Converter() { // from class: br.com.xpinc.termspolicy.core.data.service.converter.NullOrEmptyConverterFactory$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // retrofit2.Converter
            public final Object IsEnabledMessageCompanion(Object obj) throws IOException {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 125;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Object objFlutterError = NullOrEmptyConverterFactory.FlutterError(converterColorUtilsCompanion, (ResponseBody) obj);
                int i5 = IsEnabledMessage + 101;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return objFlutterError;
            }
        };
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return converter;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002b, code lost:
    
        r6 = r6.IsEnabledMessageCompanion(r7);
        r7 = br.com.xpinc.termspolicy.core.data.service.converter.NullOrEmptyConverterFactory.IsEnabledMessageCompanion + 79;
        br.com.xpinc.termspolicy.core.data.service.converter.NullOrEmptyConverterFactory.ColorUtilsCompanion = r7 % 128;
        r7 = r7 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001b, code lost:
    
        if (r7.contentLength() == 0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r7.contentLength() == 0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final java.lang.Object IsEnabledMessageCompanion(retrofit2.Converter r6, okhttp3.ResponseBody r7) throws java.io.IOException {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.termspolicy.core.data.service.converter.NullOrEmptyConverterFactory.ColorUtilsCompanion
            int r1 = r1 + 95
            int r2 = r1 % 128
            br.com.xpinc.termspolicy.core.data.service.converter.NullOrEmptyConverterFactory.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r4 = ""
            if (r1 != 0) goto L1e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
            long r4 = r7.contentLength()
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 != 0) goto L2b
            goto L29
        L1e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
            long r4 = r7.contentLength()
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 != 0) goto L2b
        L29:
            r6 = 0
            goto L38
        L2b:
            java.lang.Object r6 = r6.IsEnabledMessageCompanion(r7)
            int r7 = br.com.xpinc.termspolicy.core.data.service.converter.NullOrEmptyConverterFactory.IsEnabledMessageCompanion
            int r7 = r7 + 79
            int r1 = r7 % 128
            br.com.xpinc.termspolicy.core.data.service.converter.NullOrEmptyConverterFactory.ColorUtilsCompanion = r1
            int r7 = r7 % r0
        L38:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.termspolicy.core.data.service.converter.NullOrEmptyConverterFactory.IsEnabledMessageCompanion(retrofit2.Converter, okhttp3.ResponseBody):java.lang.Object");
    }

    public static /* synthetic */ Object FlutterError(Converter converter, ResponseBody responseBody) throws IOException {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessageCompanion = IsEnabledMessageCompanion(converter, responseBody);
        if (i3 != 0) {
            int i4 = 68 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return objIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
