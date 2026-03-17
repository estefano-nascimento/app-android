package br.com.xpinc.mobile.commons.base;

import androidx.fragment.app.FragmentActivity;
import androidx.view.ViewModelProvider;
import dagger.android.support.DaggerFragment;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u0004H\u0086\b¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u0004H\u0086\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0010\u001a\u00020\u000f8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "Ldagger/android/support/DaggerFragment;", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "VM", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "appActivityViewModel", "()Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "appViewModel", "()Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "requireBaseActivity", "()Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "Lbr/com/xpinc/mobile/commons/base/DaggerViewModelFactory;", "factory", "Lbr/com/xpinc/mobile/commons/base/DaggerViewModelFactory;", "getFactory", "()Lbr/com/xpinc/mobile/commons/base/DaggerViewModelFactory;", "setFactory", "(Lbr/com/xpinc/mobile/commons/base/DaggerViewModelFactory;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BaseMvvmFragment extends DaggerFragment {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public DaggerViewModelFactory factory;

    public final DaggerViewModelFactory getFactory() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        DaggerViewModelFactory daggerViewModelFactory = this.factory;
        if (daggerViewModelFactory != null) {
            return daggerViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = IsEnabledMessageCompanion + 111;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: br.com.xpinc.mobile.commons.base.BaseMvvmFragment$appActivityViewModel$1 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass1 implements Function0<ViewModelProvider.Factory> {
        private static int ColorUtils = 1;
        private static int FlutterError;

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ ViewModelProvider.Factory invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 23;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return ColorUtilsCompanion();
            }
            ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private ViewModelProvider.Factory ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError + 123;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            DaggerViewModelFactory vmFactory = BaseMvvmFragment.this.requireBaseActivity().getVmFactory();
            int i4 = ColorUtils + 83;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return vmFactory;
        }

        public AnonymousClass1() {
        }
    }

    public final /* synthetic */ <VM extends BaseViewModel> ActivityVMFragmentDelegate<VM> appActivityViewModel() {
        int i = 2 % 2;
        Intrinsics.reifiedOperationMarker(4, "VM");
        ActivityVMFragmentDelegate<VM> activityVMFragmentDelegate = new ActivityVMFragmentDelegate<>(Reflection.getOrCreateKotlinClass(BaseViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.mobile.commons.base.BaseMvvmFragment.appActivityViewModel.1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i2 = 2 % 2;
                int i22 = ColorUtils + 23;
                FlutterError = i22 % 128;
                if (i22 % 2 == 0) {
                    return ColorUtilsCompanion();
                }
                ColorUtilsCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private ViewModelProvider.Factory ColorUtilsCompanion() {
                int i2 = 2 % 2;
                int i22 = FlutterError + 123;
                ColorUtils = i22 % 128;
                int i3 = i22 % 2;
                DaggerViewModelFactory vmFactory = BaseMvvmFragment.this.requireBaseActivity().getVmFactory();
                int i4 = ColorUtils + 83;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }

            public AnonymousClass1() {
            }
        });
        int i2 = IsEnabledMessageCompanion + 63;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return activityVMFragmentDelegate;
        }
        throw null;
    }

    /* JADX INFO: renamed from: br.com.xpinc.mobile.commons.base.BaseMvvmFragment$appViewModel$1 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class C03451 implements Function0<DaggerViewModelFactory> {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private DaggerViewModelFactory ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 85;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return BaseMvvmFragment.this.getFactory();
            }
            BaseMvvmFragment.this.getFactory();
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ DaggerViewModelFactory invoke() {
            DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 121;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i3 = 82 / 0;
            } else {
                daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
            }
            int i4 = IsEnabledMessageCompanion + 71;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return daggerViewModelFactoryColorUtilsCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public C03451() {
        }
    }

    public final /* synthetic */ <VM extends BaseViewModel> FragmentViewModelDelegate<VM> appViewModel() {
        int i = 2 % 2;
        Intrinsics.reifiedOperationMarker(4, "VM");
        FragmentViewModelDelegate<VM> fragmentViewModelDelegate = new FragmentViewModelDelegate<>(Reflection.getOrCreateKotlinClass(BaseViewModel.class), this, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.mobile.commons.base.BaseMvvmFragment.appViewModel.1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i2 = 2 % 2;
                int i22 = IsEnabledMessageCompanion + 85;
                IsEnabledMessage = i22 % 128;
                if (i22 % 2 != 0) {
                    return BaseMvvmFragment.this.getFactory();
                }
                BaseMvvmFragment.this.getFactory();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion;
                int i2 = 2 % 2;
                int i22 = IsEnabledMessage + 121;
                IsEnabledMessageCompanion = i22 % 128;
                if (i22 % 2 != 0) {
                    daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                    int i3 = 82 / 0;
                } else {
                    daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                }
                int i4 = IsEnabledMessageCompanion + 71;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return daggerViewModelFactoryColorUtilsCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public C03451() {
            }
        });
        int i2 = IsEnabledMessageCompanion + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return fragmentViewModelDelegate;
    }

    public final BaseMvvmActivity requireBaseActivity() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "");
        BaseMvvmActivity baseMvvmActivity = (BaseMvvmActivity) fragmentActivityRequireActivity;
        int i4 = FlutterError + 63;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return baseMvvmActivity;
        }
        throw null;
    }

    public final void setFactory(DaggerViewModelFactory daggerViewModelFactory) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(daggerViewModelFactory, "");
        this.factory = daggerViewModelFactory;
        if (i3 != 0) {
            int i4 = 60 / 0;
        }
        int i5 = FlutterError + 57;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }
}
