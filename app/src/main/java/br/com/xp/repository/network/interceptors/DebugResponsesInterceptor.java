package br.com.xp.repository.network.interceptors;

import android.content.Context;
import java.io.IOException;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\u00020\u0004*\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0016\u0010\u0011\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xp/repository/network/interceptors/DebugResponsesInterceptor;", "Lokhttp3/Interceptor;", "Landroid/content/Context;", "context", "", "baseUrl", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "clearParameters", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "Ljava/lang/String;", "response", "Lokhttp3/Response;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DebugResponsesInterceptor implements Interceptor {
    private static final String CONST_CONTENT_TYPE = "Content-Type";
    private static final int CONST_RESPONSE_CODE = 200;
    private static final long CONST_SLEEP_REQUEST = 1000;
    public static final String CONST_TYPE_RESPONSE = "application/json";
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String baseUrl;
    private final Context context;
    private Response response;

    @Inject
    public DebugResponsesInterceptor(Context context, @Named(IsEnabledMessage = "BaseUrl") String str) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.context = context;
        this.baseUrl = str;
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xp/repository/network/interceptors/DebugResponsesInterceptor$Companion;", "", "<init>", "()V", "", "CONST_TYPE_RESPONSE", "Ljava/lang/String;", "CONST_CONTENT_TYPE", "", "CONST_RESPONSE_CODE", "I", "", "CONST_SLEEP_REQUEST", "J"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(chain, "");
        Intrinsics.checkNotNullExpressionValue(chain.request().url().toString(), "");
        Response responseProceed = chain.proceed(chain.request());
        this.response = responseProceed;
        if (responseProceed != null) {
            return responseProceed;
        }
        int i4 = ColorUtils + 43;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    private final String clearParameters(String str) {
        String strRemoveSuffix;
        String str2;
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessage = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                String[] strArr = new String[1];
                strArr[1] = "{";
                str2 = (String) StringsKt.split$default((CharSequence) str, strArr, true, 1, 91, (Object) null).get(0);
            } else {
                str2 = (String) StringsKt.split$default((CharSequence) str, new String[]{"{"}, false, 0, 6, (Object) null).get(0);
            }
            strRemoveSuffix = StringsKt.removeSuffix(str2, (CharSequence) "/");
        } catch (Exception unused) {
            strRemoveSuffix = "";
        }
        int i3 = IsEnabledMessage + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return strRemoveSuffix;
    }

    static {
        int i = FlutterError + 115;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 68 / 0;
        }
    }
}
