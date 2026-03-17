package br.com.xpinc.widgets.tabbar.presentation;

import android.view.View;
import br.com.xpinc.widgets.tabbar.databinding.FragmentTabBarBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class TabBarFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, FragmentTabBarBinding> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public static final TabBarFragment$binding$2 IsEnabledMessage = new TabBarFragment$binding$2();
    private static int IsEnabledMessageCompanion = 1;

    public final FragmentTabBarBinding IsEnabledMessage(View view) {
        FragmentTabBarBinding fragmentTabBarBindingColorUtils;
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(view, "");
            fragmentTabBarBindingColorUtils = FragmentTabBarBinding.ColorUtils(view);
            int i3 = 9 / 0;
        } else {
            Intrinsics.checkNotNullParameter(view, "");
            fragmentTabBarBindingColorUtils = FragmentTabBarBinding.ColorUtils(view);
        }
        int i4 = ColorUtils + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return fragmentTabBarBindingColorUtils;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ FragmentTabBarBinding invoke(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FragmentTabBarBinding fragmentTabBarBindingIsEnabledMessage = IsEnabledMessage(view);
        int i4 = FlutterError + 109;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return fragmentTabBarBindingIsEnabledMessage;
    }

    TabBarFragment$binding$2() {
        super(1, FragmentTabBarBinding.class, "ColorUtils", "ColorUtils(Landroid/view/View;)Lbr/com/xpinc/widgets/tabbar/databinding/FragmentTabBarBinding;", 0);
    }

    static {
        int i = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
