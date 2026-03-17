package retrofit2.converter.scalars;

import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes5.dex */
final class ScalarResponseBodyConverters {
    private ScalarResponseBodyConverters() {
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class StringResponseBodyConverter implements Converter<ResponseBody, String> {
        static final StringResponseBodyConverter FlutterError = new StringResponseBodyConverter();

        StringResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        public final /* synthetic */ String IsEnabledMessageCompanion(ResponseBody responseBody) throws IOException {
            return responseBody.string();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class BooleanResponseBodyConverter implements Converter<ResponseBody, Boolean> {
        static final BooleanResponseBodyConverter ColorUtilsCompanion = new BooleanResponseBodyConverter();

        BooleanResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        public final /* synthetic */ Boolean IsEnabledMessageCompanion(ResponseBody responseBody) throws IOException {
            return Boolean.valueOf(responseBody.string());
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class ByteResponseBodyConverter implements Converter<ResponseBody, Byte> {
        static final ByteResponseBodyConverter IsEnabledMessage = new ByteResponseBodyConverter();

        ByteResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        public final /* synthetic */ Byte IsEnabledMessageCompanion(ResponseBody responseBody) throws IOException {
            return Byte.valueOf(responseBody.string());
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class CharacterResponseBodyConverter implements Converter<ResponseBody, Character> {
        static final CharacterResponseBodyConverter FlutterError = new CharacterResponseBodyConverter();

        CharacterResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        public final /* synthetic */ Character IsEnabledMessageCompanion(ResponseBody responseBody) throws Exception {
            String strString = responseBody.string();
            if (strString.length() != 1) {
                StringBuilder sb = new StringBuilder("Expected body of length 1 for Character conversion but was ");
                sb.append(strString.length());
                throw new IOException(sb.toString());
            }
            return Character.valueOf(strString.charAt(0));
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class DoubleResponseBodyConverter implements Converter<ResponseBody, Double> {
        static final DoubleResponseBodyConverter ColorUtilsCompanion = new DoubleResponseBodyConverter();

        DoubleResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        public final /* synthetic */ Double IsEnabledMessageCompanion(ResponseBody responseBody) throws IOException {
            return Double.valueOf(responseBody.string());
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class FloatResponseBodyConverter implements Converter<ResponseBody, Float> {
        static final FloatResponseBodyConverter ColorUtilsCompanion = new FloatResponseBodyConverter();

        FloatResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        public final /* synthetic */ Float IsEnabledMessageCompanion(ResponseBody responseBody) throws IOException {
            return Float.valueOf(responseBody.string());
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class IntegerResponseBodyConverter implements Converter<ResponseBody, Integer> {
        static final IntegerResponseBodyConverter IsEnabledMessage = new IntegerResponseBodyConverter();

        IntegerResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        public final /* synthetic */ Integer IsEnabledMessageCompanion(ResponseBody responseBody) throws IOException {
            return Integer.valueOf(responseBody.string());
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class LongResponseBodyConverter implements Converter<ResponseBody, Long> {
        static final LongResponseBodyConverter ColorUtils = new LongResponseBodyConverter();

        LongResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        public final /* synthetic */ Long IsEnabledMessageCompanion(ResponseBody responseBody) throws IOException {
            return Long.valueOf(responseBody.string());
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class ShortResponseBodyConverter implements Converter<ResponseBody, Short> {
        static final ShortResponseBodyConverter ColorUtilsCompanion = new ShortResponseBodyConverter();

        ShortResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        public final /* synthetic */ Short IsEnabledMessageCompanion(ResponseBody responseBody) throws IOException {
            return Short.valueOf(responseBody.string());
        }
    }
}
