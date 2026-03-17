package br.com.xpinc.stock.services.survey.presentation.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LiveData;
import androidx.view.NavController;
import androidx.view.NavDirections;
import androidx.view.ViewModelProvider;
import androidx.view.fragment.NavHostFragment;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.dynamiclink.domain.SelectedDynamicLinkEnvironmentImpl_Factory;
import br.com.xpinc.stock.commons.util.DiffUtilDelegate;
import br.com.xpinc.stock.services.R;
import br.com.xpinc.stock.services.databinding.SurveyQuestionFragmentBinding;
import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity;
import br.com.xpinc.stock.services.survey.domain.model.Answer;
import br.com.xpinc.stock.services.survey.domain.model.QuestionType;
import br.com.xpinc.stock.services.survey.presentation.model.QuestionScreen;
import br.com.xpinc.stock.services.survey.presentation.view.SurveyQuestionFragmentDirections;
import br.com.xpinc.stock.services.survey.presentation.view.adapter.AnswerClickListener;
import br.com.xpinc.stock.services.survey.presentation.view.adapter.MultipleAnswerAdapter;
import br.com.xpinc.stock.services.survey.presentation.view.adapter.SingleAnswerAdapter;
import br.com.xpinc.stock.services.survey.presentation.viewmodel.FooterButtonClickState;
import br.com.xpinc.stock.services.survey.presentation.viewmodel.ScreenState;
import br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.wallet.LineItem;
import com.xpinc.soma.alerts.SomaAlert;
import com.xpinc.soma.buttons.SomaLoadingButton;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0015\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u0012\u0010\u001cJ\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u001d\u0010\u0012\u001a\u00020\u000e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0016¢\u0006\u0004\b\u0012\u0010\u001fR\u0016\u0010\u0014\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010\u0012\u001a\u00020#8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010$\u001a\u0004\b!\u0010%"}, d2 = {"Lbr/com/xpinc/stock/services/survey/presentation/view/SurveyQuestionFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/AnswerClickListener;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)V", "FlutterError", "IsEnabledMessage", "Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/ScreenState$Success;", "(Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/ScreenState$Success;)V", "Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/ScreenState$Error;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/ScreenState$Error;)V", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "(Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;)V", "", "Lbr/com/xpinc/stock/services/survey/domain/model/Answer;", "(Ljava/util/Set;)V", "Lbr/com/xpinc/stock/services/databinding/SurveyQuestionFragmentBinding;", "ColorUtils", "Lbr/com/xpinc/stock/services/databinding/SurveyQuestionFragmentBinding;", "Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/SurveyViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "()Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/SurveyViewModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SurveyQuestionFragment extends BaseMvvmFragment implements AnswerClickListener {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.property1(new PropertyReference1Impl(SurveyQuestionFragment.class, "viewModel", "getViewModel()Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/SurveyViewModel;", 0))};
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private SurveyQuestionFragmentBinding FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i3;
        int i9 = ~(i7 | i8 | i);
        int i10 = ~i;
        int i11 = (~(i7 | i10)) | (~(i8 | i2 | i));
        int i12 = (~(i | i7)) | (~(i8 | i10));
        int i13 = i2 + i3 + i4 + ((-1255669517) * i6) + (533247121 * i5);
        int i14 = i13 * i13;
        int i15 = ((i2 * (-1895547823)) - 858849280) + ((-1895547823) * i3) + (i9 * (-204618832)) + (i11 * (-204618832)) + ((-204618832) * i12) + ((-2100166656) * i4) + (760610816 * i6) + ((-1057882112) * i5) + (1344208896 * i14);
        int i16 = ((i2 * (-122328301)) - 2132886715) + (i3 * (-122328301)) + (i9 * 272) + (i11 * 272) + (i12 * 272) + (i4 * (-122328029)) + (i6 * (-1196579527)) + (i5 * 656595923) + (i14 * 138215424);
        int i17 = i15 + (i16 * i16 * (-833028096));
        return i17 != 1 ? i17 != 2 ? i17 != 3 ? i17 != 4 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr) : ColorUtils(objArr) : IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    public SurveyQuestionFragment() {
        final SurveyQuestionFragment surveyQuestionFragment = this;
        this.IsEnabledMessageCompanion = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(SurveyViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.stock.services.survey.presentation.view.SurveyQuestionFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 19;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i4 = ColorUtils + 103;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return factoryIsEnabledMessageCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private ViewModelProvider.Factory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 91;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = surveyQuestionFragment.requireBaseActivity().getVmFactory();
                int i4 = ColorUtilsCompanion + 97;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return vmFactory;
                }
                throw null;
            }
        });
    }

    static {
        int i = ToggleMessage + 3;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    private SurveyViewModel ColorUtils() {
        ActivityVMFragmentDelegate activityVMFragmentDelegate;
        SurveyQuestionFragment surveyQuestionFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            activityVMFragmentDelegate = this.IsEnabledMessageCompanion;
            surveyQuestionFragment = this;
            kProperty = ColorUtilsCompanion[1];
        } else {
            activityVMFragmentDelegate = this.IsEnabledMessageCompanion;
            surveyQuestionFragment = this;
            kProperty = ColorUtilsCompanion[0];
        }
        SurveyViewModel surveyViewModel = (SurveyViewModel) activityVMFragmentDelegate.IsEnabledMessage(surveyQuestionFragment, kProperty);
        int i3 = IsEnabledMessageCompanion + 89;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return surveyViewModel;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SurveyQuestionFragmentBinding surveyQuestionFragmentBindingColorUtils = SurveyQuestionFragmentBinding.ColorUtils(p0, p1);
        this.FlutterError = surveyQuestionFragmentBindingColorUtils;
        if (surveyQuestionFragmentBindingColorUtils == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = IsEnabledMessageCompanion + 51;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            surveyQuestionFragmentBindingColorUtils = null;
        }
        ConstraintLayout constraintLayoutIsEnabledMessage = surveyQuestionFragmentBindingColorUtils.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutIsEnabledMessage, "");
        return constraintLayoutIsEnabledMessage;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SurveyQuestionFragment surveyQuestionFragment = (SurveyQuestionFragment) objArr[0];
        View view = (View) objArr[1];
        Bundle bundle = (Bundle) objArr[2];
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(view, "");
            super.onViewCreated(view, bundle);
            surveyQuestionFragment.FlutterError();
            surveyQuestionFragment.IsEnabledMessage();
            return null;
        }
        Intrinsics.checkNotNullParameter(view, "");
        super.onViewCreated(view, bundle);
        surveyQuestionFragment.FlutterError();
        surveyQuestionFragment.IsEnabledMessage();
        throw null;
    }

    private final void IsEnabledMessageCompanion(String p0) {
        SurveyActivity surveyActivity;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FragmentActivity activity = getActivity();
        if (activity instanceof SurveyActivity) {
            surveyActivity = (SurveyActivity) activity;
        } else {
            int i4 = FlutterError + 109;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            surveyActivity = null;
        }
        if (surveyActivity != null) {
            surveyActivity.setTitle(p0);
            surveyActivity.ColorUtilsCompanion();
        }
    }

    private static final void IsEnabledMessageCompanion(SurveyQuestionFragment surveyQuestionFragment, boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(surveyQuestionFragment, "");
            surveyQuestionFragment.ColorUtils().FlutterError(z);
        } else {
            Intrinsics.checkNotNullParameter(surveyQuestionFragment, "");
            surveyQuestionFragment.ColorUtils().FlutterError(z);
            int i3 = 67 / 0;
        }
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessageCompanion = i2 % 128;
        SurveyQuestionFragmentBinding surveyQuestionFragmentBinding = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        SurveyQuestionFragmentBinding surveyQuestionFragmentBinding2 = this.FlutterError;
        if (surveyQuestionFragmentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            surveyQuestionFragmentBinding2 = null;
        }
        surveyQuestionFragmentBinding2.ColorUtils.IsEnabledMessage.FlutterError.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.stock.services.survey.presentation.view.SurveyQuestionFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 65;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    SurveyQuestionFragment.IsEnabledMessage(this.IsEnabledMessageCompanion, z);
                    int i5 = 86 / 0;
                } else {
                    SurveyQuestionFragment.IsEnabledMessage(this.IsEnabledMessageCompanion, z);
                }
                int i6 = IsEnabledMessage + 17;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    throw null;
                }
            }
        });
        SurveyQuestionFragmentBinding surveyQuestionFragmentBinding3 = this.FlutterError;
        if (surveyQuestionFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = FlutterError + 67;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            surveyQuestionFragmentBinding = surveyQuestionFragmentBinding3;
        }
        surveyQuestionFragmentBinding.ColorUtils.IsEnabledMessage.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.services.survey.presentation.view.SurveyQuestionFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 31;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    SurveyQuestionFragment.IsEnabledMessageCompanion(new Object[]{this.ColorUtilsCompanion, view}, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 1299216555, -1299216553, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage());
                    int i7 = 76 / 0;
                } else {
                    SurveyQuestionFragment.IsEnabledMessageCompanion(new Object[]{this.ColorUtilsCompanion, view}, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 1299216555, -1299216553, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage());
                }
                int i8 = FlutterError + 65;
                ColorUtils = i8 % 128;
                if (i8 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static final void IsEnabledMessage(SurveyQuestionFragment surveyQuestionFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(surveyQuestionFragment, "");
        surveyQuestionFragment.ColorUtils().ToggleMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 21;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtilsCompanion(SurveyQuestionFragment surveyQuestionFragment, ScreenState screenState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(surveyQuestionFragment, "");
        SurveyQuestionFragmentBinding surveyQuestionFragmentBinding = surveyQuestionFragment.FlutterError;
        if (surveyQuestionFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            surveyQuestionFragmentBinding = null;
        }
        surveyQuestionFragmentBinding.FlutterError.setDisplayedChild(screenState.ColorUtils());
        if (!(screenState instanceof ScreenState.Loading)) {
            if (screenState instanceof ScreenState.Success) {
                int i2 = FlutterError + 13;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    surveyQuestionFragment.IsEnabledMessage((ScreenState.Success) screenState);
                    throw null;
                }
                surveyQuestionFragment.IsEnabledMessage((ScreenState.Success) screenState);
                int i3 = FlutterError + 85;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 2 % 4;
                }
            } else {
                if (!(screenState instanceof ScreenState.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                int i5 = FlutterError + 35;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    surveyQuestionFragment.ColorUtilsCompanion((ScreenState.Error) screenState);
                    throw null;
                }
                surveyQuestionFragment.ColorUtilsCompanion((ScreenState.Error) screenState);
            }
        }
        Unit unit = Unit.INSTANCE;
        int i6 = FlutterError + 49;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SurveyQuestionFragment surveyQuestionFragment = (SurveyQuestionFragment) objArr[0];
        FooterButtonClickState footerButtonClickState = (FooterButtonClickState) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(surveyQuestionFragment, "");
        SurveyQuestionFragmentBinding surveyQuestionFragmentBinding = surveyQuestionFragment.FlutterError;
        Object obj = null;
        if (surveyQuestionFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            surveyQuestionFragmentBinding = null;
        }
        SomaLoadingButton somaLoadingButton = surveyQuestionFragmentBinding.ColorUtils.IsEnabledMessage.IsEnabledMessage;
        boolean z = footerButtonClickState instanceof FooterButtonClickState.Loading;
        somaLoadingButton.setLoading(z);
        if (!z) {
            int i2 = FlutterError;
            int i3 = i2 + 61;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (footerButtonClickState instanceof FooterButtonClickState.GoToFeedback) {
                int i5 = i2 + 103;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    surveyQuestionFragment.IsEnabledMessageCompanion(((FooterButtonClickState.GoToFeedback) footerButtonClickState).ColorUtilsCompanion());
                    obj.hashCode();
                    throw null;
                }
                surveyQuestionFragment.IsEnabledMessageCompanion(((FooterButtonClickState.GoToFeedback) footerButtonClickState).ColorUtilsCompanion());
            } else if (footerButtonClickState instanceof FooterButtonClickState.GoToNextQuestion) {
                surveyQuestionFragment.IsEnabledMessageCompanion();
            } else {
                if (!(footerButtonClickState instanceof FooterButtonClickState.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                surveyQuestionFragment.ColorUtilsCompanion();
                int i6 = IsEnabledMessageCompanion + 1;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
            }
        }
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        ((LiveData) SurveyViewModel.ColorUtils(-791768737, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), new Object[]{ColorUtils()}, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), 791768739)).observe(getViewLifecycleOwner(), new SurveyQuestionFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.services.survey.presentation.view.SurveyQuestionFragment$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 49;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    SurveyQuestionFragment.IsEnabledMessageCompanion(this.FlutterError, (ScreenState) obj);
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = SurveyQuestionFragment.IsEnabledMessageCompanion(this.FlutterError, (ScreenState) obj);
                int i4 = ColorUtils + 35;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        }));
        ColorUtils().IsEnabledMessage().observe(getViewLifecycleOwner(), new SurveyQuestionFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.services.survey.presentation.view.SurveyQuestionFragment$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 95;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    SurveyQuestionFragment.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (FooterButtonClickState) obj);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = SurveyQuestionFragment.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (FooterButtonClickState) obj);
                int i4 = ColorUtils + 79;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        }));
        ColorUtils().ColorUtils().observe(getViewLifecycleOwner(), new SurveyQuestionFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.services.survey.presentation.view.SurveyQuestionFragment$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 45;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    SurveyQuestionFragment.ColorUtils(this.FlutterError, (Boolean) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtils = SurveyQuestionFragment.ColorUtils(this.FlutterError, (Boolean) obj);
                int i4 = ColorUtilsCompanion + 23;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtils;
            }
        }));
        int i2 = FlutterError + 35;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessage(java.lang.Object[] r5) {
        /*
            r0 = 0
            r1 = r5[r0]
            br.com.xpinc.stock.services.survey.presentation.view.SurveyQuestionFragment r1 = (br.com.xpinc.stock.services.survey.presentation.view.SurveyQuestionFragment) r1
            r2 = 1
            r5 = r5[r2]
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            r2 = 2
            int r3 = r2 % r2
            int r3 = br.com.xpinc.stock.services.survey.presentation.view.SurveyQuestionFragment.FlutterError
            int r3 = r3 + 13
            int r4 = r3 % 128
            br.com.xpinc.stock.services.survey.presentation.view.SurveyQuestionFragment.IsEnabledMessageCompanion = r4
            int r3 = r3 % r2
            java.lang.String r4 = ""
            if (r3 != 0) goto L25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            br.com.xpinc.stock.services.databinding.SurveyQuestionFragmentBinding r1 = r1.FlutterError
            r3 = 12
            int r3 = r3 / r0
            if (r1 != 0) goto L30
            goto L2c
        L25:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            br.com.xpinc.stock.services.databinding.SurveyQuestionFragmentBinding r1 = r1.FlutterError
            if (r1 != 0) goto L30
        L2c:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r1 = 0
        L30:
            br.com.xpinc.stock.services.databinding.SurveyAnswersIncludeBinding r0 = r1.ColorUtils
            br.com.xpinc.stock.services.databinding.SurveyFooterIncludeBinding r0 = r0.IsEnabledMessage
            com.xpinc.soma.buttons.SomaLoadingButton r0 = r0.IsEnabledMessage
            boolean r5 = r5.booleanValue()
            r0.setEnabled(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            int r0 = br.com.xpinc.stock.services.survey.presentation.view.SurveyQuestionFragment.IsEnabledMessageCompanion
            int r0 = r0 + 93
            int r1 = r0 % 128
            br.com.xpinc.stock.services.survey.presentation.view.SurveyQuestionFragment.FlutterError = r1
            int r0 = r0 % r2
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.survey.presentation.view.SurveyQuestionFragment.IsEnabledMessage(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void IsEnabledMessage(ScreenState.Success p0) {
        RecyclerView.Adapter singleAnswerAdapter;
        int i = 2 % 2;
        QuestionScreen questionScreenFlutterError = p0.FlutterError();
        IsEnabledMessageCompanion(questionScreenFlutterError.getScreenTitle());
        SurveyQuestionFragmentBinding surveyQuestionFragmentBinding = this.FlutterError;
        SurveyQuestionFragmentBinding surveyQuestionFragmentBinding2 = null;
        if (surveyQuestionFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            surveyQuestionFragmentBinding = null;
        }
        surveyQuestionFragmentBinding.ColorUtils.ColorUtils.setText(questionScreenFlutterError.getMainTitle());
        SurveyQuestionFragmentBinding surveyQuestionFragmentBinding3 = this.FlutterError;
        if (surveyQuestionFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            surveyQuestionFragmentBinding3 = null;
        }
        surveyQuestionFragmentBinding3.ColorUtils.FlutterError.setText(questionScreenFlutterError.getMainText());
        SurveyQuestionFragmentBinding surveyQuestionFragmentBinding4 = this.FlutterError;
        if (surveyQuestionFragmentBinding4 == null) {
            int i2 = IsEnabledMessageCompanion + 117;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            surveyQuestionFragmentBinding4 = null;
        }
        surveyQuestionFragmentBinding4.ColorUtils.ColorUtilsCompanion.setText(questionScreenFlutterError.getQuestionTitle());
        int i4 = WhenMappings.$EnumSwitchMapping$0[questionScreenFlutterError.getType().ordinal()];
        if (i4 == 1) {
            singleAnswerAdapter = new SingleAnswerAdapter(this);
        } else {
            if (i4 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            singleAnswerAdapter = new MultipleAnswerAdapter(this);
        }
        SurveyQuestionFragmentBinding surveyQuestionFragmentBinding5 = this.FlutterError;
        if (surveyQuestionFragmentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            surveyQuestionFragmentBinding5 = null;
        }
        RecyclerView.Adapter adapter = singleAnswerAdapter;
        surveyQuestionFragmentBinding5.ColorUtils.IsEnabledMessageCompanion.setAdapter(singleAnswerAdapter);
        ((DiffUtilDelegate) singleAnswerAdapter).ColorUtilsCompanion(questionScreenFlutterError.getAnswers());
        SurveyQuestionFragmentBinding surveyQuestionFragmentBinding6 = this.FlutterError;
        if (surveyQuestionFragmentBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            surveyQuestionFragmentBinding6 = null;
        }
        surveyQuestionFragmentBinding6.ColorUtils.IsEnabledMessage.IsEnabledMessage.setText(questionScreenFlutterError.getButton());
        if (questionScreenFlutterError.getCheckbox() != null) {
            SurveyQuestionFragmentBinding surveyQuestionFragmentBinding7 = this.FlutterError;
            if (surveyQuestionFragmentBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                surveyQuestionFragmentBinding7 = null;
            }
            surveyQuestionFragmentBinding7.ColorUtils.IsEnabledMessage.WakelockPlusApiCompanion.setText(questionScreenFlutterError.getCheckbox());
            int i5 = IsEnabledMessageCompanion + 35;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return;
            }
            surveyQuestionFragmentBinding2.hashCode();
            throw null;
        }
        SurveyQuestionFragmentBinding surveyQuestionFragmentBinding8 = this.FlutterError;
        if (surveyQuestionFragmentBinding8 == null) {
            int i6 = FlutterError + 51;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            surveyQuestionFragmentBinding2 = surveyQuestionFragmentBinding8;
        }
        surveyQuestionFragmentBinding2.ColorUtils.IsEnabledMessage.IsEnabledMessageCompanion.setVisibility(8);
        int i8 = IsEnabledMessageCompanion + 81;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
    }

    private static final Unit ColorUtils(SurveyQuestionFragment surveyQuestionFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(surveyQuestionFragment, "");
        FragmentActivity activity = surveyQuestionFragment.getActivity();
        if (activity != null) {
            int i2 = IsEnabledMessageCompanion + 41;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            activity.finish();
        }
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 77;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void ColorUtilsCompanion(ScreenState.Error p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 29;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        SurveyQuestionFragmentBinding surveyQuestionFragmentBinding = this.FlutterError;
        SurveyQuestionFragmentBinding surveyQuestionFragmentBinding2 = null;
        if (surveyQuestionFragmentBinding == null) {
            int i5 = i2 + 5;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i7 = IsEnabledMessageCompanion + 97;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            surveyQuestionFragmentBinding = null;
        }
        surveyQuestionFragmentBinding.IsEnabledMessage.ColorUtils.setFeedbackMessageTitle(p0.FlutterError());
        SurveyQuestionFragmentBinding surveyQuestionFragmentBinding3 = this.FlutterError;
        if (surveyQuestionFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            surveyQuestionFragmentBinding3 = null;
        }
        surveyQuestionFragmentBinding3.IsEnabledMessage.ColorUtils.setFeedbackMessageSubtitle(p0.IsEnabledMessage());
        SurveyQuestionFragmentBinding surveyQuestionFragmentBinding4 = this.FlutterError;
        if (surveyQuestionFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            surveyQuestionFragmentBinding4 = null;
        }
        surveyQuestionFragmentBinding4.IsEnabledMessage.ColorUtils.setFeedbackMessageIconAction(new Function0() { // from class: br.com.xpinc.stock.services.survey.presentation.view.SurveyQuestionFragment$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = 2 % 2;
                int i10 = FlutterError + 25;
                ColorUtilsCompanion = i10 % 128;
                int i11 = i10 % 2;
                Unit unitIsEnabledMessageCompanion = SurveyQuestionFragment.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
                int i12 = FlutterError + 119;
                ColorUtilsCompanion = i12 % 128;
                if (i12 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        SurveyQuestionFragmentBinding surveyQuestionFragmentBinding5 = this.FlutterError;
        if (surveyQuestionFragmentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            surveyQuestionFragmentBinding2 = surveyQuestionFragmentBinding5;
        }
        surveyQuestionFragmentBinding2.IsEnabledMessage.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.services.survey.presentation.view.SurveyQuestionFragment$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i9 = 2 % 2;
                int i10 = IsEnabledMessageCompanion + 83;
                ColorUtilsCompanion = i10 % 128;
                if (i10 % 2 == 0) {
                    SurveyQuestionFragment.FlutterError(this.FlutterError, view);
                    int i11 = 21 / 0;
                } else {
                    SurveyQuestionFragment.FlutterError(this.FlutterError, view);
                }
                int i12 = ColorUtilsCompanion + 75;
                IsEnabledMessageCompanion = i12 % 128;
                if (i12 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static final void ColorUtilsCompanion(SurveyQuestionFragment surveyQuestionFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(surveyQuestionFragment, "");
        FragmentActivity activity = surveyQuestionFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        int i4 = IsEnabledMessageCompanion + 31;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessageCompanion(Feedback p0) {
        int i = 2 % 2;
        ServicesFeedbackActivity.Companion companion = ServicesFeedbackActivity.IsEnabledMessage;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
        startActivity(ServicesFeedbackActivity.Companion.ColorUtils(fragmentActivityRequireActivity, p0, null));
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(-1, new Intent());
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            int i2 = FlutterError + 31;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            activity2.finish();
            if (i3 == 0) {
                int i4 = 40 / 0;
            }
            int i5 = IsEnabledMessageCompanion + 85;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        NavHostFragment.Companion companion = NavHostFragment.INSTANCE;
        NavController navControllerFlutterError = NavHostFragment.Companion.FlutterError(this);
        SurveyQuestionFragmentDirections.Companion companion2 = SurveyQuestionFragmentDirections.INSTANCE;
        NavDirections navDirectionsFlutterError = SurveyQuestionFragmentDirections.Companion.FlutterError();
        Intrinsics.checkNotNullParameter(navDirectionsFlutterError, "");
        navControllerFlutterError.IsEnabledMessageCompanion(navDirectionsFlutterError.getIsEnabledMessageCompanion(), navDirectionsFlutterError.getColorUtils(), null);
        int i4 = FlutterError + 13;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaAlert.Companion companion = SomaAlert.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
        String string = getString(R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(string, "");
        FragmentActivity fragmentActivity = fragmentActivityRequireActivity;
        SomaAlert.Companion.IsEnabledMessage(fragmentActivity, null, string, SomaAlert.Mode.Type.ColorUtilsCompanion, SomaAlert.Gravity.Type.ColorUtils, 4000L, false, 66).show();
        int i4 = IsEnabledMessageCompanion + 19;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.stock.services.survey.presentation.view.adapter.AnswerClickListener
    public final void IsEnabledMessageCompanion(Set<Answer> p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtils().ColorUtils(p0);
        int i4 = IsEnabledMessageCompanion + 3;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SurveyQuestionFragment surveyQuestionFragment = (SurveyQuestionFragment) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(surveyQuestionFragment);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 51;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SurveyQuestionFragment surveyQuestionFragment = (SurveyQuestionFragment) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(new Object[]{surveyQuestionFragment, view}, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -1069149843, 1069149847, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage());
            return null;
        }
        IsEnabledMessageCompanion(new Object[]{surveyQuestionFragment, view}, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -1069149843, 1069149847, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage());
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        IsEnabledMessageCompanion(new Object[]{this, p0, p1}, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 1428432737, -1428432734, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage());
    }

    private static final Unit FlutterError(SurveyQuestionFragment surveyQuestionFragment, Boolean bool) {
        return (Unit) IsEnabledMessageCompanion(new Object[]{surveyQuestionFragment, bool}, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 1605740610, -1605740610, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage());
    }

    private static final Unit ColorUtilsCompanion(SurveyQuestionFragment surveyQuestionFragment, FooterButtonClickState footerButtonClickState) {
        return (Unit) IsEnabledMessageCompanion(new Object[]{surveyQuestionFragment, footerButtonClickState}, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -2067835390, 2067835391, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage());
    }

    private static /* synthetic */ void ColorUtilsCompanion(SurveyQuestionFragment surveyQuestionFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(surveyQuestionFragment);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 77;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ Unit ColorUtils(SurveyQuestionFragment surveyQuestionFragment, Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(new Object[]{surveyQuestionFragment, bool}, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 1605740610, -1605740610, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage());
        int i4 = FlutterError + 117;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SurveyQuestionFragment surveyQuestionFragment, ScreenState screenState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(surveyQuestionFragment, screenState);
        if (i3 != 0) {
            int i4 = 44 / 0;
        }
        int i5 = FlutterError + 93;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SurveyQuestionFragment surveyQuestionFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(surveyQuestionFragment);
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 41;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ void FlutterError(SurveyQuestionFragment surveyQuestionFragment, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(surveyQuestionFragment, view);
        if (i3 == 0) {
            int i4 = 85 / 0;
        }
        int i5 = FlutterError + 93;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ void IsEnabledMessage(SurveyQuestionFragment surveyQuestionFragment, boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(surveyQuestionFragment, z);
        int i4 = IsEnabledMessageCompanion + 25;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        static {
            int[] iArr = new int[QuestionType.values().length];
            try {
                iArr[QuestionType.SINGLE_ANSWER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QuestionType.MULTI_ANSWERS.ordinal()] = 2;
                int i = ColorUtilsCompanion + 75;
                FlutterError = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = FlutterError + 65;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SurveyQuestionFragment surveyQuestionFragment, FooterButtonClickState footerButtonClickState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(new Object[]{surveyQuestionFragment, footerButtonClickState}, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -2067835390, 2067835391, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage());
        int i4 = IsEnabledMessageCompanion + 115;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }
}
