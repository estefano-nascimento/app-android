package br.com.xpinc.global.customeradditionalquestions.features.presentation.questionswelcome;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import br.com.xpinc.global.customeradditionalquestions.R;
import br.com.xpinc.global.customeradditionalquestions.databinding.FragmentQuestionsWelcomeBinding;
import br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormActivity;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.widgets.core.extensions.ContextExtKt;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0003R\u0016\u0010\u0010\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0018\u001a\u00020\u00148CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionswelcome/QuestionsWelcomeFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/global/customeradditionalquestions/databinding/FragmentQuestionsWelcomeBinding;", "ColorUtils", "Lbr/com/xpinc/global/customeradditionalquestions/databinding/FragmentQuestionsWelcomeBinding;", "Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionswelcome/QuestionsWelcomeViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "IsEnabledMessage", "()Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionswelcome/QuestionsWelcomeViewModel;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuestionsWelcomeFragment extends BaseMvvmFragment {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.property1(new PropertyReference1Impl(QuestionsWelcomeFragment.class, "vm", "getVm()Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionswelcome/QuestionsWelcomeViewModel;", 0))};
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private FragmentQuestionsWelcomeBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FragmentViewModelDelegate ColorUtilsCompanion;

    public QuestionsWelcomeFragment() {
        final QuestionsWelcomeFragment questionsWelcomeFragment = this;
        this.ColorUtilsCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(QuestionsWelcomeViewModel.class), questionsWelcomeFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionswelcome.QuestionsWelcomeFragment$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtils + 79;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return questionsWelcomeFragment.getFactory();
                }
                int i3 = 60 / 0;
                return questionsWelcomeFragment.getFactory();
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 123;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i4 = ColorUtils + 43;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return daggerViewModelFactoryColorUtilsCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    static {
        int i = WakelockPlusApi + 97;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    private final QuestionsWelcomeViewModel IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        QuestionsWelcomeViewModel questionsWelcomeViewModel = (QuestionsWelcomeViewModel) this.ColorUtilsCompanion.FlutterError(this, ColorUtilsCompanion[0]);
        int i4 = IsEnabledMessage + 77;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return questionsWelcomeViewModel;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
            this.IsEnabledMessageCompanion = (FragmentQuestionsWelcomeBinding) ContextExtKt.FlutterError(contextRequireContext, R.layout.ColorUtilsCompanion, p1);
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "");
        FragmentQuestionsWelcomeBinding fragmentQuestionsWelcomeBinding = (FragmentQuestionsWelcomeBinding) ContextExtKt.FlutterError(contextRequireContext2, R.layout.ColorUtilsCompanion, p1);
        this.IsEnabledMessageCompanion = fragmentQuestionsWelcomeBinding;
        if (fragmentQuestionsWelcomeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentQuestionsWelcomeBinding = null;
        }
        fragmentQuestionsWelcomeBinding.setLifecycleOwner(this);
        FragmentQuestionsWelcomeBinding fragmentQuestionsWelcomeBinding2 = this.IsEnabledMessageCompanion;
        if (fragmentQuestionsWelcomeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentQuestionsWelcomeBinding2 = null;
        }
        View root = fragmentQuestionsWelcomeBinding2.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i3 = FlutterError + 93;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return root;
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            IsEnabledMessageCompanion();
            IsEnabledMessage().IsEnabledMessageCompanion();
            IsEnabledMessage().ColorUtils();
            int i3 = 78 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            IsEnabledMessageCompanion();
            IsEnabledMessage().IsEnabledMessageCompanion();
            IsEnabledMessage().ColorUtils();
        }
        int i4 = IsEnabledMessage + 101;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 51;
        IsEnabledMessage = i3 % 128;
        FragmentQuestionsWelcomeBinding fragmentQuestionsWelcomeBinding = null;
        if (i3 % 2 != 0) {
            fragmentQuestionsWelcomeBinding.hashCode();
            throw null;
        }
        FragmentQuestionsWelcomeBinding fragmentQuestionsWelcomeBinding2 = this.IsEnabledMessageCompanion;
        if (fragmentQuestionsWelcomeBinding2 == null) {
            int i4 = i2 + 37;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 != 0) {
                fragmentQuestionsWelcomeBinding.hashCode();
                throw null;
            }
        } else {
            fragmentQuestionsWelcomeBinding = fragmentQuestionsWelcomeBinding2;
        }
        fragmentQuestionsWelcomeBinding.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionswelcome.QuestionsWelcomeFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 37;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                QuestionsWelcomeFragment.FlutterError(this.IsEnabledMessage, view);
                int i9 = ColorUtilsCompanion + 13;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
            }
        });
    }

    private static final void FlutterError(QuestionsWelcomeFragment questionsWelcomeFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(questionsWelcomeFragment, "");
            questionsWelcomeFragment.IsEnabledMessage().FlutterError();
            FragmentActivity activity = questionsWelcomeFragment.getActivity();
            Intrinsics.checkNotNull(activity, "");
            ((QuestionsFormActivity) activity).ColorUtilsCompanion();
            return;
        }
        Intrinsics.checkNotNullParameter(questionsWelcomeFragment, "");
        questionsWelcomeFragment.IsEnabledMessage().FlutterError();
        FragmentActivity activity2 = questionsWelcomeFragment.getActivity();
        Intrinsics.checkNotNull(activity2, "");
        ((QuestionsFormActivity) activity2).ColorUtilsCompanion();
        int i3 = 19 / 0;
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ColorUtilsCompanion(QuestionsWelcomeFragment questionsWelcomeFragment, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                FlutterError(questionsWelcomeFragment);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            FlutterError(questionsWelcomeFragment);
            Callback.onClick_exit();
            int i4 = FlutterError + 67;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void FlutterError(QuestionsWelcomeFragment questionsWelcomeFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(questionsWelcomeFragment, view);
        int i4 = FlutterError + 67;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
