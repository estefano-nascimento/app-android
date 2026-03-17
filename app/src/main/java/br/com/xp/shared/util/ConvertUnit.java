package br.com.xp.shared.util;

import android.content.res.Resources;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "This class is deprecated and will be removed after investment module refactor")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/shared/util/ConvertUnit;", "", "<init>", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ConvertUnit {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/shared/util/ConvertUnit$Companion;", "", "<init>", "()V", "", "p0", "FlutterError", "(I)I", "", "ColorUtilsCompanion", "()F"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Deprecated(message = "This method is deprecated", replaceWith = @ReplaceWith(expression = "Use resources.getDimension(...)", imports = {"android.content.res.Resources"}))
        public static int FlutterError(int p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 85;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = (int) (p0 * Resources.getSystem().getDisplayMetrics().density);
            int i5 = IsEnabledMessage + 59;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        @Deprecated(message = "This method is deprecated", replaceWith = @ReplaceWith(expression = "Use resources.getDimension(...)", imports = {"android.content.res.Resources"}))
        public static float ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 9;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            float f = Resources.getSystem().getDisplayMetrics().density * 12.0f;
            int i4 = ColorUtilsCompanion + 35;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return f;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessage + 85;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
