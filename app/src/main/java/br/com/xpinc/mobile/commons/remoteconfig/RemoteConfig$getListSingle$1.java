package br.com.xpinc.mobile.commons.remoteconfig;

import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import com.squareup.moshi.JsonAdapter;
import java.lang.reflect.ParameterizedType;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class RemoteConfig$getListSingle$1<V> implements Callable {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    final /* synthetic */ ParameterizedType ColorUtils;
    final /* synthetic */ String ColorUtilsCompanion;
    final /* synthetic */ RemoteConfig FlutterError;
    final /* synthetic */ String IsEnabledMessage;

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private List<T> ColorUtils() throws Exception {
        int i = 2 % 2;
        int i2 = ToggleMessage + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        try {
            JsonAdapter jsonAdapterAdapter = MoshiUtilsKt.FlutterError().adapter(this.ColorUtils);
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "");
            List<T> list = (List) jsonAdapterAdapter.lenient().fromJson(this.FlutterError.IsEnabledMessageCompanion().getString(this.IsEnabledMessage));
            if (list == 0) {
                throw new Exception(this.ColorUtilsCompanion);
            }
            int i4 = IsEnabledMessageCompanion + 79;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            return list;
        } catch (Exception unused) {
            throw new Exception(this.ColorUtilsCompanion);
        }
    }
}
