package br.com.xpinc.mobile.commons.extensions;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001b\u0010\u0005\u001a\u00020\u00008GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/squareup/moshi/Moshi;", "ColorUtilsCompanion", "Lkotlin/Lazy;", "FlutterError", "()Lcom/squareup/moshi/Moshi;", "IsEnabledMessageCompanion"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class MoshiUtilsKt {
    private static int ColorUtils = 1;
    private static final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt$$ExternalSyntheticLambda0
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 109;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Moshi moshiColorUtilsCompanion = MoshiUtilsKt.ColorUtilsCompanion();
            int i4 = IsEnabledMessage + 73;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 41 / 0;
            }
            return moshiColorUtilsCompanion;
        }
    });
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    static {
        int i = FlutterError + 99;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static final Moshi FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object value = ColorUtilsCompanion.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "");
        Moshi moshi = (Moshi) value;
        int i4 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return moshi;
    }

    private static final Moshi ColorUtils() {
        int i = 2 % 2;
        Moshi moshiBuild = new Moshi.Builder().add((JsonAdapter.Factory) new KotlinJsonAdapterFactory()).build();
        int i2 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return moshiBuild;
    }

    public static /* synthetic */ Moshi ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Moshi moshiColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return moshiColorUtils;
        }
        throw null;
    }
}
