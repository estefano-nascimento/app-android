package br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation;

import android.view.LayoutInflater;
import br.com.xp.push.databinding.FragmentRolloutOrderViewBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RolloutOrderViewFragment$binding$2 extends FunctionReferenceImpl implements Function1<LayoutInflater, FragmentRolloutOrderViewBinding> {
    public static final RolloutOrderViewFragment$binding$2 ColorUtils = new RolloutOrderViewFragment$binding$2();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    public final FragmentRolloutOrderViewBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(layoutInflater, "");
        FragmentRolloutOrderViewBinding fragmentRolloutOrderViewBindingIsEnabledMessageCompanion = FragmentRolloutOrderViewBinding.IsEnabledMessageCompanion(layoutInflater);
        int i4 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return fragmentRolloutOrderViewBindingIsEnabledMessageCompanion;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ FragmentRolloutOrderViewBinding invoke(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentRolloutOrderViewBinding fragmentRolloutOrderViewBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater);
        if (i3 != 0) {
            int i4 = 78 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return fragmentRolloutOrderViewBindingColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    RolloutOrderViewFragment$binding$2() {
        super(1, FragmentRolloutOrderViewBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lbr/com/xp/push/databinding/FragmentRolloutOrderViewBinding;", 0);
    }

    static {
        int i = FlutterError + 59;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
