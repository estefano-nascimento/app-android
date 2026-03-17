package br.com.xpinc.global.quickaccess.presentation;

import androidx.fragment.app.Fragment;
import br.com.xpinc.global.quickaccess.presentation.QuickAccessFragment;
import br.com.xpinc.mobile.commons.widgets.presentation.builder.WidgetBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xpinc/global/quickaccess/presentation/QuickAccessWidgetBuilder;", "Lbr/com/xpinc/mobile/commons/widgets/presentation/builder/WidgetBuilder;", "Landroidx/fragment/app/Fragment;", "FlutterError", "()Landroidx/fragment/app/Fragment;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class QuickAccessWidgetBuilder extends WidgetBuilder {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int WakelockPlusApiCompanion = 1;

    @Override // br.com.xpinc.mobile.commons.widgets.presentation.builder.WidgetBuilder
    public final Fragment FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        QuickAccessFragment.Companion companion = QuickAccessFragment.INSTANCE;
        QuickAccessFragment quickAccessFragmentIsEnabledMessage = QuickAccessFragment.Companion.IsEnabledMessage();
        int i4 = WakelockPlusApiCompanion + 113;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 85 / 0;
        }
        return quickAccessFragmentIsEnabledMessage;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/global/quickaccess/presentation/QuickAccessWidgetBuilder$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 52 / 0;
        }
    }
}
