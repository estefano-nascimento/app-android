package br.com.xpinc.mobile.commons.network.converter;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005J=\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\r2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/converter/NullOrEmptyConverter;", "Lretrofit2/Converter$Factory;", "<init>", "()V", "ColorUtils", "()Lbr/com/xpinc/mobile/commons/network/converter/NullOrEmptyConverter;", "Ljava/lang/reflect/Type;", "p0", "", "", "p1", "Lretrofit2/Retrofit;", "p2", "Lretrofit2/Converter;", "Lokhttp3/ResponseBody;", "", "ColorUtilsCompanion", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lretrofit2/Converter;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NullOrEmptyConverter extends Converter.Factory {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Inject
    public NullOrEmptyConverter() {
    }

    @Override // retrofit2.Converter.Factory
    public final Converter<ResponseBody, Object> ColorUtilsCompanion(final Type p0, final Annotation[] p1, final Retrofit p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Converter<ResponseBody, Object> converter = new Converter<ResponseBody, Object>(p2, this, p0, p1) { // from class: br.com.xpinc.mobile.commons.network.converter.NullOrEmptyConverter$responseBodyConverter$1
            private static int ColorUtils = 1;
            private static int FlutterError;

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            private final Converter<ResponseBody, Object> FlutterError;

            {
                this.FlutterError = p2.ColorUtilsCompanion(this.ColorUtils(), p0, p1);
            }

            @Override // retrofit2.Converter
            public final /* bridge */ /* synthetic */ Object IsEnabledMessageCompanion(ResponseBody responseBody) throws IOException {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 43;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Object objIsEnabledMessageCompanion2 = IsEnabledMessageCompanion2(responseBody);
                int i5 = FlutterError + 87;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return objIsEnabledMessageCompanion2;
            }

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: avoid collision after fix types in other method */
            private Object IsEnabledMessageCompanion2(ResponseBody p02) throws IOException {
                int i2 = 2 % 2;
                int i3 = FlutterError + 87;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                if (p02.contentLength() == 0) {
                    return null;
                }
                int i5 = FlutterError + 1;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                Object objIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion(p02);
                int i7 = FlutterError + 39;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                return objIsEnabledMessageCompanion;
            }
        };
        int i2 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return converter;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/converter/NullOrEmptyConverter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final NullOrEmptyConverter ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 117;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 61 / 0;
        }
        int i5 = i2 + 47;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 35 / 0;
        }
        return this;
    }

    static {
        int i = FlutterError + 97;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
