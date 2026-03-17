package br.com.xpinc.mobile.commons.flutter.crossing;

import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ7\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "", "Landroid/content/Context;", "context", "", "initialRoute", "", "useFragmentActivityInstead", "", "crossToFlutter", "(Landroid/content/Context;Ljava/lang/String;Z)V", "engineId", "Landroid/content/Intent;", "buildIntent", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface FlutterCrossingManager {
    Intent buildIntent(Context context, String initialRoute, String engineId, boolean useFragmentActivityInstead);

    void crossToFlutter(Context context, String initialRoute, boolean useFragmentActivityInstead);

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtils = 1;
        private static int FlutterError;

        public static /* synthetic */ void crossToFlutter$default(FlutterCrossingManager flutterCrossingManager, Context context, String str, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 7;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: crossToFlutter");
            }
            if ((i & 2) != 0) {
                int i6 = i4 + 81;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                str = "";
            }
            if ((i & 4) != 0) {
                int i8 = i4 + 59;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                z = false;
            }
            flutterCrossingManager.crossToFlutter(context, str, z);
        }

        public static /* synthetic */ Intent buildIntent$default(FlutterCrossingManager flutterCrossingManager, Context context, String str, String str2, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildIntent");
            }
            int i3 = ColorUtils + 79;
            int i4 = i3 % 128;
            FlutterError = i4;
            if (i3 % 2 == 0 ? (i & 2) != 0 : (i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                int i5 = i4 + 75;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                str2 = null;
            }
            if ((i & 8) != 0) {
                z = false;
            }
            return flutterCrossingManager.buildIntent(context, str, str2, z);
        }
    }
}
