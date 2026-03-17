package br.com.xpinc.acquisition.external;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class OpenActionKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    private static final Unit WakelockPlusApi(Activity activity, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(activity, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intent intent = new Intent("android.intent.action.VIEW");
        String str2 = String.format("https://api.whatsapp.com/send?phone=%s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "");
        intent.setData(Uri.parse(str2));
        activity.startActivity(intent);
        Unit unit = Unit.INSTANCE;
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 79 / 0;
        }
        return unit;
    }

    private static final Unit FlutterError(Activity activity, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(activity, "");
        Intrinsics.checkNotNullParameter(str, "");
        StringBuilder sb = new StringBuilder("tel:");
        sb.append(str);
        activity.startActivity(new Intent("android.intent.action.DIAL", Uri.parse(sb.toString())));
        Unit unit = Unit.INSTANCE;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final Unit ColorUtilsCompanion(Activity activity, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(activity, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.addFlags(402653184);
        activity.startActivity(intent);
        Unit unit = Unit.INSTANCE;
        int i2 = IsEnabledMessage + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(Activity activity, String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(activity, str);
        int i4 = IsEnabledMessage + 101;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 60 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessage(Activity activity, String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(activity, str);
        }
        FlutterError(activity, str);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(Activity activity, String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(activity, str);
        int i4 = IsEnabledMessage + 39;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApi;
    }
}
