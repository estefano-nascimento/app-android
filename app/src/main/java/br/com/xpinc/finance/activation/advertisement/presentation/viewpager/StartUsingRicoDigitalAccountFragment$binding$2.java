package br.com.xpinc.finance.activation.advertisement.presentation.viewpager;

import android.view.LayoutInflater;
import br.com.xpinc.finance.activation.advertisement.databinding.FragmentStartUsingDigitalAccountRicoBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StartUsingRicoDigitalAccountFragment$binding$2 extends FunctionReferenceImpl implements Function1<LayoutInflater, FragmentStartUsingDigitalAccountRicoBinding> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    public static final StartUsingRicoDigitalAccountFragment$binding$2 IsEnabledMessage = new StartUsingRicoDigitalAccountFragment$binding$2();
    private static int IsEnabledMessageCompanion = 1;

    public final FragmentStartUsingDigitalAccountRicoBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(layoutInflater, "");
        FragmentStartUsingDigitalAccountRicoBinding fragmentStartUsingDigitalAccountRicoBindingColorUtils = FragmentStartUsingDigitalAccountRicoBinding.ColorUtils(layoutInflater);
        int i4 = ColorUtilsCompanion + 15;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return fragmentStartUsingDigitalAccountRicoBindingColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ FragmentStartUsingDigitalAccountRicoBinding invoke(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FragmentStartUsingDigitalAccountRicoBinding fragmentStartUsingDigitalAccountRicoBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater);
        int i4 = ColorUtils + 65;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return fragmentStartUsingDigitalAccountRicoBindingColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    StartUsingRicoDigitalAccountFragment$binding$2() {
        super(1, FragmentStartUsingDigitalAccountRicoBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lbr/com/xpinc/finance/activation/advertisement/databinding/FragmentStartUsingDigitalAccountRicoBinding;", 0);
    }

    static {
        int i = IsEnabledMessageCompanion + 39;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
