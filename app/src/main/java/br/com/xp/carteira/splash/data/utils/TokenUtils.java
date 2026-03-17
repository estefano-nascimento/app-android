package br.com.xp.carteira.splash.data.utils;

import android.util.Base64;
import com.dynatrace.android.agent.Global;
import com.squareup.moshi.Moshi;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\t\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0004\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0086\b¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/carteira/splash/data/utils/TokenUtils;", "", "<init>", "()V", "T", "", "jwt", "Lcom/squareup/moshi/Moshi;", "moshi", "parseJwt", "(Ljava/lang/String;Lcom/squareup/moshi/Moshi;)Ljava/lang/Object;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TokenUtils {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    public static final TokenUtils INSTANCE = new TokenUtils();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    private TokenUtils() {
    }

    public final /* synthetic */ <T> T parseJwt(String jwt, Moshi moshi) throws IOException {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(jwt, "");
        Intrinsics.checkNotNullParameter(moshi, "");
        List listSplit$default = StringsKt.split$default((CharSequence) jwt, new String[]{"."}, false, 0, 6, (Object) null);
        Object obj = null;
        if (listSplit$default.size() <= 1) {
            return null;
        }
        byte[] bArrDecode = Base64.decode(StringsKt.replace$default(StringsKt.replace$default((String) listSplit$default.get(1), Global.HYPHEN, "+", false, 4, (Object) null), Global.UNDERSCORE, "/", false, 4, (Object) null), 0);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "");
        String str = new String(bArrDecode, Charsets.UTF_8);
        Intrinsics.reifiedOperationMarker(4, "T");
        T tFromJson = moshi.adapter((Class) Object.class).fromJson(str);
        int i4 = IsEnabledMessageCompanion + 11;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return tFromJson;
        }
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 13;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
