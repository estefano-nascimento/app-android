package retrofit2;

import com.google.common.base.Ascii;
import java.io.EOFException;
import java.io.IOException;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import kotlin.text.Charsets;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;

/* JADX INFO: loaded from: classes5.dex */
final class RequestBuilder {

    @Nullable
    RequestBody ColorUtils;

    @Nullable
    MediaType FlutterError;
    final HttpUrl IsEnabledMessage;

    @Nullable
    FormBody.Builder IsEnabledMessageCompanion;
    final String Messages_gKt;
    final boolean ToggleMessage;

    @Nullable
    MultipartBody.Builder ToggleMessageCompanion;

    @Nullable
    String WakelockPlusApi;
    final Headers.Builder WakelockPlusApiCompanion;
    final Request.Builder WakelockPlusApiCompanionExternalSyntheticLambda0 = new Request.Builder();

    @Nullable
    HttpUrl.Builder WakelockPlusApiCompanioncodec2;
    private static final char[] WakelockPlusApiCompanionExternalSyntheticLambda1 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    static final Pattern ColorUtilsCompanion = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    RequestBuilder(String str, HttpUrl httpUrl, @Nullable String str2, @Nullable Headers headers, @Nullable MediaType mediaType, boolean z, boolean z2, boolean z3) {
        this.Messages_gKt = str;
        this.IsEnabledMessage = httpUrl;
        this.WakelockPlusApi = str2;
        this.FlutterError = mediaType;
        this.ToggleMessage = z;
        if (headers != null) {
            this.WakelockPlusApiCompanion = headers.newBuilder();
        } else {
            this.WakelockPlusApiCompanion = new Headers.Builder();
        }
        if (z2) {
            this.IsEnabledMessageCompanion = new FormBody.Builder();
        } else if (z3) {
            MultipartBody.Builder builder = new MultipartBody.Builder();
            this.ToggleMessageCompanion = builder;
            builder.setType(MultipartBody.FORM);
        }
    }

    final void ColorUtils(String str, String str2) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            try {
                this.FlutterError = MediaType.get(str2);
                return;
            } catch (IllegalArgumentException e) {
                StringBuilder sb = new StringBuilder("Malformed content type: ");
                sb.append(str2);
                throw new IllegalArgumentException(sb.toString(), e);
            }
        }
        this.WakelockPlusApiCompanion.add(str, str2);
    }

    static String IsEnabledMessageCompanion(String str, boolean z) throws EOFException {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt < 127 && " \"<>^`{}|\\?#".indexOf(iCodePointAt) == -1 && (z || (iCodePointAt != 47 && iCodePointAt != 37))) {
                iCharCount += Character.charCount(iCodePointAt);
            } else {
                Buffer buffer = new Buffer();
                buffer.FlutterError(str, 0, iCharCount);
                Buffer buffer2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 < 32 || iCodePointAt2 >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt2) != -1 || (!z && (iCodePointAt2 == 47 || iCodePointAt2 == 37))) {
                            if (buffer2 == null) {
                                buffer2 = new Buffer();
                            }
                            buffer2.ToggleMessage(iCodePointAt2);
                            while (buffer2.size != 0) {
                                byte bMessages_gKt = buffer2.Messages_gKt();
                                buffer.FlutterError(37);
                                char[] cArr = WakelockPlusApiCompanionExternalSyntheticLambda1;
                                buffer.FlutterError((int) cArr[((bMessages_gKt & 255) >> 4) & 15]);
                                buffer.FlutterError((int) cArr[bMessages_gKt & Ascii.SI]);
                            }
                        } else {
                            buffer.ToggleMessage(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                }
                return buffer.IsEnabledMessageCompanion(buffer.size, Charsets.UTF_8);
            }
        }
        return str;
    }

    final void FlutterError(String str, @Nullable String str2, boolean z) {
        String str3 = this.WakelockPlusApi;
        if (str3 != null) {
            HttpUrl.Builder builderNewBuilder = this.IsEnabledMessage.newBuilder(str3);
            this.WakelockPlusApiCompanioncodec2 = builderNewBuilder;
            if (builderNewBuilder == null) {
                StringBuilder sb = new StringBuilder("Malformed URL. Base: ");
                sb.append(this.IsEnabledMessage);
                sb.append(", Relative: ");
                sb.append(this.WakelockPlusApi);
                throw new IllegalArgumentException(sb.toString());
            }
            this.WakelockPlusApi = null;
        }
        if (z) {
            this.WakelockPlusApiCompanioncodec2.addEncodedQueryParameter(str, str2);
        } else {
            this.WakelockPlusApiCompanioncodec2.addQueryParameter(str, str2);
        }
    }

    static class ContentTypeOverridingRequestBody extends RequestBody {
        private final MediaType ColorUtils;
        private final RequestBody ColorUtilsCompanion;

        ContentTypeOverridingRequestBody(RequestBody requestBody, MediaType mediaType) {
            this.ColorUtilsCompanion = requestBody;
            this.ColorUtils = mediaType;
        }

        @Override // okhttp3.RequestBody
        public long contentLength() throws IOException {
            return this.ColorUtilsCompanion.contentLength();
        }

        @Override // okhttp3.RequestBody
        public void writeTo(BufferedSink bufferedSink) throws IOException {
            this.ColorUtilsCompanion.writeTo(bufferedSink);
        }

        @Override // okhttp3.RequestBody
        public MediaType contentType() {
            return this.ColorUtils;
        }
    }
}
