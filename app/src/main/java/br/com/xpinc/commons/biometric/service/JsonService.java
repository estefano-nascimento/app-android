package br.com.xpinc.commons.biometric.service;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/commons/biometric/service/JsonService;", "", "<init>", "()V", "Lcom/squareup/moshi/Moshi;", "IsEnabledMessage", "Lcom/squareup/moshi/Moshi;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class JsonService {
    private static int FlutterError = 1;
    public static final JsonService INSTANCE = new JsonService();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final Moshi ColorUtilsCompanion;
    private static int IsEnabledMessageCompanion;

    private JsonService() {
    }

    static {
        Moshi moshiBuild = new Moshi.Builder().add((JsonAdapter.Factory) new KotlinJsonAdapterFactory()).build();
        Intrinsics.checkNotNullExpressionValue(moshiBuild, "");
        ColorUtilsCompanion = moshiBuild;
        int i = IsEnabledMessageCompanion + 33;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
