package br.com.xp.push.pendingItem.fragments.html.presentation;

import android.view.LayoutInflater;
import br.com.xp.push.databinding.FragmentHtmlViewBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class HtmlViewFragment$binding$2 extends FunctionReferenceImpl implements Function1<LayoutInflater, FragmentHtmlViewBinding> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    public static final HtmlViewFragment$binding$2 FlutterError = new HtmlViewFragment$binding$2();
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final FragmentHtmlViewBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(layoutInflater, "");
        FragmentHtmlViewBinding fragmentHtmlViewBindingIsEnabledMessage = FragmentHtmlViewBinding.IsEnabledMessage(layoutInflater);
        int i4 = ColorUtils + 119;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return fragmentHtmlViewBindingIsEnabledMessage;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ FragmentHtmlViewBinding invoke(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        IsEnabledMessage = i2 % 128;
        LayoutInflater layoutInflater2 = layoutInflater;
        if (i2 % 2 != 0) {
            FlutterError(layoutInflater2);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FragmentHtmlViewBinding fragmentHtmlViewBindingFlutterError = FlutterError(layoutInflater2);
        int i3 = IsEnabledMessage + 97;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return fragmentHtmlViewBindingFlutterError;
    }

    HtmlViewFragment$binding$2() {
        super(1, FragmentHtmlViewBinding.class, "IsEnabledMessage", "IsEnabledMessage(Landroid/view/LayoutInflater;)Lbr/com/xp/push/databinding/FragmentHtmlViewBinding;", 0);
    }

    static {
        int i = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
