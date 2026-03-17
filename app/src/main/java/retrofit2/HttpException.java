package retrofit2;

import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class HttpException extends RuntimeException {
    private final String ColorUtils;
    public final transient Response<?> FlutterError;
    public final int IsEnabledMessage;

    public HttpException(Response<?> response) {
        Objects.requireNonNull(response, "response == null");
        StringBuilder sb = new StringBuilder("HTTP ");
        sb.append(response.rawResponse.code());
        sb.append(" ");
        sb.append(response.rawResponse.message());
        super(sb.toString());
        this.IsEnabledMessage = response.rawResponse.code();
        this.ColorUtils = response.rawResponse.message();
        this.FlutterError = response;
    }
}
