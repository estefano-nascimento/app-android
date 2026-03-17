package br.com.xpinc.mobile.commons.base;

import androidx.fragment.app.FragmentActivity;
import dagger.android.support.DaggerDialogFragment;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\b\u001a\u00020\u00078\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/mobile/commons/base/BaseMvvmDialogFragment;", "Ldagger/android/support/DaggerDialogFragment;", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "ColorUtilsCompanion", "()Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "Lbr/com/xpinc/mobile/commons/base/DaggerViewModelFactory;", "factory", "Lbr/com/xpinc/mobile/commons/base/DaggerViewModelFactory;", "getFactory", "()Lbr/com/xpinc/mobile/commons/base/DaggerViewModelFactory;", "setFactory", "(Lbr/com/xpinc/mobile/commons/base/DaggerViewModelFactory;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BaseMvvmDialogFragment extends DaggerDialogFragment {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public DaggerViewModelFactory factory;

    public final DaggerViewModelFactory getFactory() {
        int i = 2 % 2;
        DaggerViewModelFactory daggerViewModelFactory = this.factory;
        Object obj = null;
        if (daggerViewModelFactory != null) {
            int i2 = IsEnabledMessageCompanion + 7;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return daggerViewModelFactory;
            }
            throw null;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = ColorUtils + 75;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    public final BaseMvvmActivity ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "");
        BaseMvvmActivity baseMvvmActivity = (BaseMvvmActivity) fragmentActivityRequireActivity;
        int i4 = IsEnabledMessageCompanion + 111;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return baseMvvmActivity;
    }

    public final void setFactory(DaggerViewModelFactory daggerViewModelFactory) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(daggerViewModelFactory, "");
        this.factory = daggerViewModelFactory;
        int i4 = IsEnabledMessageCompanion + 35;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 9 / 0;
        }
    }
}
