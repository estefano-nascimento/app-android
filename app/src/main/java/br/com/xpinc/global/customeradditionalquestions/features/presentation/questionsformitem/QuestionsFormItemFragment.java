package br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.view.LifecycleOwner;
import br.com.xpinc.global.customeradditionalquestions.R;
import br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView;
import br.com.xpinc.global.customeradditionalquestions.components.model.ErrorType;
import br.com.xpinc.global.customeradditionalquestions.components.model.FormVO;
import br.com.xpinc.global.customeradditionalquestions.databinding.FragmentQuestionsFormItemBinding;
import br.com.xpinc.global.customeradditionalquestions.extensions.QuestionExtKt;
import br.com.xpinc.global.customeradditionalquestions.features.data.model.ActionAnalytics;
import br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.Action;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.FormGroup;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.Question;
import br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormActivity;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.widgets.core.extensions.ContextExtKt;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.buttons.SomaButton;
import io.ktor.client.request.BuildersKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.bouncycastle.crypto.digests.Kangaroo;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 .2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0013¢\u0006\u0004\b\u0012\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#0\"0!H\u0002¢\u0006\u0004\b\u001f\u0010$J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0!H\u0002¢\u0006\u0004\b\u0019\u0010$J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001c\u0010%J)\u0010\u0016\u001a\u00020\u001b2\u0018\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#0\"0&H\u0002¢\u0006\u0004\b\u0016\u0010'R\u0016\u0010\u001f\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010)R\u001b\u0010\u001c\u001a\u00020*8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010+\u001a\u0004\b\u0016\u0010,R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010-"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsformitem/QuestionsFormItemFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onPause", "ToggleMessage", "IsEnabledMessageCompanion", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/FormGroup;", "(Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/FormGroup;)V", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Question;", "IsEnabledMessage", "(Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Question;)V", "", "ColorUtils", "(I)V", "", "FlutterError", "()Z", "Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO;", "ColorUtilsCompanion", "(Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO;)V", "", "Lkotlin/Pair;", "", "()Ljava/util/List;", "(Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO;)Z", "", "(Ljava/util/List;)Z", "Lbr/com/xpinc/global/customeradditionalquestions/databinding/FragmentQuestionsFormItemBinding;", "Lbr/com/xpinc/global/customeradditionalquestions/databinding/FragmentQuestionsFormItemBinding;", "Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsformitem/QuestionsFormItemViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsformitem/QuestionsFormItemViewModel;", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/FormGroup;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuestionsFormItemFragment extends BaseMvvmFragment {
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion = 1;
    private FormGroup ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final FragmentViewModelDelegate FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private FragmentQuestionsFormItemBinding ColorUtilsCompanion;
    static final /* synthetic */ KProperty<Object>[] FlutterError = {Reflection.property1(new PropertyReference1Impl(QuestionsFormItemFragment.class, "vm", "getVm()Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsformitem/QuestionsFormItemViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i6;
        int i9 = ~((~i5) | i8);
        int i10 = i5 | i8;
        int i11 = i6 + i + i2 + ((-189913888) * i3) + ((-1809372279) * i4);
        int i12 = i11 * i11;
        int i13 = (((-554582804) * i6) - 1671495680) + (10634006 * i) + (i7 * 282608405) + (282608405 * i9) + ((-282608405) * i10) + ((-271974400) * i2) + (952107008 * i3) + (1092222976 * i4) + ((-70844416) * i12);
        int i14 = (i6 * 986545540) + 223666697 + (i * 986543778) + (i7 * (-881)) + (i9 * (-881)) + (i10 * 881) + (i2 * 986544659) + (i3 * 1843362976) + (i4 * (-1872984789)) + (i12 * (-2050686976));
        int i15 = i13 + (i14 * i14 * 1179713536);
        return i15 != 1 ? i15 != 2 ? i15 != 3 ? i15 != 4 ? ColorUtils(objArr) : FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
    }

    public QuestionsFormItemFragment() {
        final QuestionsFormItemFragment questionsFormItemFragment = this;
        this.FlutterError = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(QuestionsFormItemViewModel.class), questionsFormItemFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            private DaggerViewModelFactory ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 69;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = questionsFormItemFragment.getFactory();
                int i4 = ColorUtilsCompanion + 51;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 79;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtils = ColorUtils();
                int i4 = IsEnabledMessage + 13;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return daggerViewModelFactoryColorUtils;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    static {
        Object obj = null;
        int i = ToggleMessageCompanion + 85;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        QuestionsFormItemFragment questionsFormItemFragment = (QuestionsFormItemFragment) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        WakelockPlusApiCompanion = i2 % 128;
        QuestionsFormItemViewModel questionsFormItemViewModel = (QuestionsFormItemViewModel) (i2 % 2 == 0 ? questionsFormItemFragment.FlutterError.FlutterError(questionsFormItemFragment, FlutterError[1]) : questionsFormItemFragment.FlutterError.FlutterError(questionsFormItemFragment, FlutterError[0]));
        int i3 = IsEnabledMessageCompanion + 103;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return questionsFormItemViewModel;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        QuestionsFormItemFragment questionsFormItemFragment = (QuestionsFormItemFragment) objArr[0];
        LayoutInflater layoutInflater = (LayoutInflater) objArr[1];
        ViewGroup viewGroup = (ViewGroup) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(layoutInflater, "");
        Context contextRequireContext = questionsFormItemFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        FragmentQuestionsFormItemBinding fragmentQuestionsFormItemBinding = (FragmentQuestionsFormItemBinding) ContextExtKt.FlutterError(contextRequireContext, R.layout.IsEnabledMessage, viewGroup);
        questionsFormItemFragment.ColorUtilsCompanion = fragmentQuestionsFormItemBinding;
        FragmentQuestionsFormItemBinding fragmentQuestionsFormItemBinding2 = null;
        if (fragmentQuestionsFormItemBinding == null) {
            int i2 = IsEnabledMessageCompanion + 85;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 4 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            fragmentQuestionsFormItemBinding = null;
        }
        fragmentQuestionsFormItemBinding.setLifecycleOwner(questionsFormItemFragment);
        FragmentQuestionsFormItemBinding fragmentQuestionsFormItemBinding3 = questionsFormItemFragment.ColorUtilsCompanion;
        if (fragmentQuestionsFormItemBinding3 == null) {
            int i4 = WakelockPlusApiCompanion + 15;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentQuestionsFormItemBinding2 = fragmentQuestionsFormItemBinding3;
        }
        View root = fragmentQuestionsFormItemBinding2.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        ToggleMessage();
        IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 115;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            super.onPause();
            br.com.xpinc.global.customeradditionalquestions.extensions.ContextExtKt.FlutterError(this);
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "");
            ((QuestionsFormActivity) activity).IsEnabledMessageCompanion(ColorUtilsCompanion());
            int i3 = 93 / 0;
            return;
        }
        super.onPause();
        br.com.xpinc.global.customeradditionalquestions.extensions.ContextExtKt.FlutterError(this);
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "");
        ((QuestionsFormActivity) activity2).IsEnabledMessageCompanion(ColorUtilsCompanion());
    }

    private final void ToggleMessage() {
        List<Question> questions;
        ViewAnalytics analytics;
        Action action;
        int i = 2 % 2;
        QuestionsFormItemViewModel questionsFormItemViewModel = (QuestionsFormItemViewModel) IsEnabledMessageCompanion(1303497368, new Object[]{this}, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), -1303497368);
        FormGroup formGroup = this.ColorUtils;
        String title = null;
        if (formGroup != null) {
            questions = formGroup.getQuestions();
            int i2 = WakelockPlusApiCompanion + 71;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 / 4;
            }
        } else {
            questions = null;
        }
        questionsFormItemViewModel.ColorUtilsCompanion(questions);
        QuestionsFormItemViewModel questionsFormItemViewModel2 = (QuestionsFormItemViewModel) IsEnabledMessageCompanion(1303497368, new Object[]{this}, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), -1303497368);
        FormGroup formGroup2 = this.ColorUtils;
        if (formGroup2 != null) {
            int i4 = IsEnabledMessageCompanion + 25;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            analytics = formGroup2.getAnalytics();
        } else {
            analytics = null;
        }
        questionsFormItemViewModel2.IsEnabledMessageCompanion(analytics);
        FragmentQuestionsFormItemBinding fragmentQuestionsFormItemBinding = this.ColorUtilsCompanion;
        if (fragmentQuestionsFormItemBinding == null) {
            int i6 = IsEnabledMessageCompanion + 41;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentQuestionsFormItemBinding = null;
        }
        SomaButton somaButton = fragmentQuestionsFormItemBinding.FlutterError;
        FormGroup formGroup3 = this.ColorUtils;
        if (formGroup3 != null && (action = formGroup3.getAction()) != null) {
            int i8 = WakelockPlusApiCompanion + 67;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            title = action.getTitle();
        }
        somaButton.setText(title);
        somaButton.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i10 = 2 % 2;
                int i11 = ColorUtils + 67;
                IsEnabledMessage = i11 % 128;
                int i12 = i11 % 2;
                QuestionsFormItemFragment.ColorUtils(this.IsEnabledMessageCompanion, view);
                if (i12 != 0) {
                    throw null;
                }
            }
        });
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ActionAnalytics analytics;
        Action action;
        QuestionsFormItemFragment questionsFormItemFragment = (QuestionsFormItemFragment) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(questionsFormItemFragment, "");
        if (questionsFormItemFragment.FlutterError()) {
            br.com.xpinc.global.customeradditionalquestions.extensions.ContextExtKt.FlutterError(questionsFormItemFragment);
            QuestionsFormItemViewModel questionsFormItemViewModel = (QuestionsFormItemViewModel) IsEnabledMessageCompanion(1303497368, new Object[]{questionsFormItemFragment}, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), -1303497368);
            FormGroup formGroup = questionsFormItemFragment.ColorUtils;
            if (formGroup == null || (action = formGroup.getAction()) == null) {
                analytics = null;
            } else {
                int i2 = IsEnabledMessageCompanion + 17;
                WakelockPlusApiCompanion = i2 % 128;
                int i3 = i2 % 2;
                analytics = action.getAnalytics();
                int i4 = WakelockPlusApiCompanion + 55;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 2 / 2;
                }
            }
            questionsFormItemViewModel.IsEnabledMessage(analytics);
            FragmentActivity activity = questionsFormItemFragment.getActivity();
            Intrinsics.checkNotNull(activity, "");
            ((QuestionsFormActivity) activity).ColorUtilsCompanion();
        }
        return null;
    }

    private static final Unit IsEnabledMessage(QuestionsFormItemFragment questionsFormItemFragment, List list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(questionsFormItemFragment, "");
        Intrinsics.checkNotNull(list);
        Iterator it = list.iterator();
        while (!(!it.hasNext())) {
            int i4 = IsEnabledMessageCompanion + 105;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                questionsFormItemFragment.IsEnabledMessage((Question) it.next());
                ((QuestionsFormItemViewModel) IsEnabledMessageCompanion(1303497368, new Object[]{questionsFormItemFragment}, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), -1303497368)).ColorUtils(questionsFormItemFragment.ColorUtils());
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            questionsFormItemFragment.IsEnabledMessage((Question) it.next());
            ((QuestionsFormItemViewModel) IsEnabledMessageCompanion(1303497368, new Object[]{questionsFormItemFragment}, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), -1303497368)).ColorUtils(questionsFormItemFragment.ColorUtils());
        }
        Unit unit = Unit.INSTANCE;
        int i5 = WakelockPlusApiCompanion + 79;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 19 / 0;
        }
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtils(br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment r3, java.lang.Boolean r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment.WakelockPlusApiCompanion
            int r1 = r1 + 45
            int r2 = r1 % 128
            br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            br.com.xpinc.global.customeradditionalquestions.databinding.FragmentQuestionsFormItemBinding r3 = r3.ColorUtilsCompanion
            r1 = 85
            int r1 = r1 / 0
            if (r3 != 0) goto L27
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            br.com.xpinc.global.customeradditionalquestions.databinding.FragmentQuestionsFormItemBinding r3 = r3.ColorUtilsCompanion
            if (r3 != 0) goto L27
        L23:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r3 = 0
        L27:
            com.xpinc.soma.buttons.SomaButton r3 = r3.FlutterError
            boolean r4 = r4.booleanValue()
            r3.setEnabled(r4)
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            int r4 = br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment.WakelockPlusApiCompanion
            int r4 = r4 + 13
            int r1 = r4 % 128
            br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment.IsEnabledMessageCompanion = r1
            int r4 = r4 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment.ColorUtils(br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment, java.lang.Boolean):kotlin.Unit");
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ((QuestionsFormItemViewModel) IsEnabledMessageCompanion(1303497368, new Object[]{this}, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), -1303497368)).IsEnabledMessageCompanion().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 1;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    QuestionsFormItemFragment.ColorUtilsCompanion(this.ColorUtilsCompanion, (List) obj);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtilsCompanion = QuestionsFormItemFragment.ColorUtilsCompanion(this.ColorUtilsCompanion, (List) obj);
                int i4 = IsEnabledMessageCompanion + 95;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        }));
        ((QuestionsFormItemViewModel) IsEnabledMessageCompanion(1303497368, new Object[]{this}, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), -1303497368)).IsEnabledMessage().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 117;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                QuestionsFormItemFragment questionsFormItemFragment = this.ColorUtilsCompanion;
                Boolean bool = (Boolean) obj;
                if (i4 == 0) {
                    return QuestionsFormItemFragment.FlutterError(questionsFormItemFragment, bool);
                }
                QuestionsFormItemFragment.FlutterError(questionsFormItemFragment, bool);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        SingleLiveEvent<Integer> singleLiveEventFlutterError = ((QuestionsFormItemViewModel) IsEnabledMessageCompanion(1303497368, new Object[]{this}, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), -1303497368)).FlutterError();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "");
        singleLiveEventFlutterError.observe(viewLifecycleOwner, new SafeObserver(new Function1() { // from class: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 21;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return (Unit) QuestionsFormItemFragment.IsEnabledMessageCompanion(-839394702, new Object[]{this.ColorUtilsCompanion, Integer.valueOf(((Integer) obj).intValue())}, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), 839394704);
                }
                int i4 = 61 / 0;
                return (Unit) QuestionsFormItemFragment.IsEnabledMessageCompanion(-839394702, new Object[]{this.ColorUtilsCompanion, Integer.valueOf(((Integer) obj).intValue())}, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), 839394704);
            }
        }));
        int i2 = IsEnabledMessageCompanion + 13;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit ColorUtils(QuestionsFormItemFragment questionsFormItemFragment, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 61;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(questionsFormItemFragment, "");
        questionsFormItemFragment.ColorUtils(i);
        Unit unit = Unit.INSTANCE;
        int i5 = IsEnabledMessageCompanion + 67;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(Question p0) {
        int i = 2 % 2;
        FragmentQuestionsFormItemBinding fragmentQuestionsFormItemBinding = this.ColorUtilsCompanion;
        FormVO formVOIsEnabledMessageCompanion = null;
        if (fragmentQuestionsFormItemBinding == null) {
            int i2 = IsEnabledMessageCompanion + 79;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 == 0) {
                throw null;
            }
            fragmentQuestionsFormItemBinding = null;
        }
        LinearLayout linearLayout = fragmentQuestionsFormItemBinding.IsEnabledMessageCompanion;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        QuestionsDynamicFormView questionsDynamicFormView = new QuestionsDynamicFormView(contextRequireContext, null, 0);
        if (p0 != null) {
            int i4 = WakelockPlusApiCompanion + 75;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                QuestionExtKt.IsEnabledMessageCompanion(p0);
                formVOIsEnabledMessageCompanion.hashCode();
                throw null;
            }
            formVOIsEnabledMessageCompanion = QuestionExtKt.IsEnabledMessageCompanion(p0);
        }
        questionsDynamicFormView.setVo(formVOIsEnabledMessageCompanion);
        questionsDynamicFormView.setAnswered(new Function3() { // from class: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit unitIsEnabledMessageCompanion;
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 55;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    unitIsEnabledMessageCompanion = QuestionsFormItemFragment.IsEnabledMessageCompanion(this.FlutterError, (List) obj, (String) obj2, (String) obj3);
                    int i7 = 94 / 0;
                } else {
                    unitIsEnabledMessageCompanion = QuestionsFormItemFragment.IsEnabledMessageCompanion(this.FlutterError, (List) obj, (String) obj2, (String) obj3);
                }
                int i8 = ColorUtilsCompanion + 61;
                ColorUtils = i8 % 128;
                if (i8 % 2 == 0) {
                    return unitIsEnabledMessageCompanion;
                }
                Object obj4 = null;
                obj4.hashCode();
                throw null;
            }
        });
        linearLayout.addView(questionsDynamicFormView);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007e A[PHI: r5 r9
      0x007e: PHI (r5v6 br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemViewModel) = 
      (r5v5 br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemViewModel)
      (r5v9 br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemViewModel)
     binds: [B:24:0x007c, B:21:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x007e: PHI (r9v2 br.com.xpinc.global.customeradditionalquestions.features.domain.model.FormGroup) = 
      (r9v1 br.com.xpinc.global.customeradditionalquestions.features.domain.model.FormGroup)
      (r9v4 br.com.xpinc.global.customeradditionalquestions.features.domain.model.FormGroup)
     binds: [B:24:0x007c, B:21:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtils(br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment r18, java.util.List r19, java.lang.String r20, java.lang.String r21) {
        /*
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = 2
            int r5 = r4 % r4
            int r5 = br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment.IsEnabledMessageCompanion
            int r5 = r5 + 111
            int r6 = r5 % 128
            br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment.WakelockPlusApiCompanion = r6
            int r5 = r5 % r4
            r6 = 0
            r7 = 1
            r8 = 0
            java.lang.String r9 = ""
            if (r5 != 0) goto L4e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r9)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r9)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r9)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r9)
            java.lang.Object[] r11 = new java.lang.Object[r7]
            r11[r8] = r0
            int r15 = org.bouncycastle.crypto.digests.Kangaroo.FlutterError()
            int r12 = org.bouncycastle.crypto.digests.Kangaroo.FlutterError()
            int r13 = org.bouncycastle.crypto.digests.Kangaroo.FlutterError()
            int r14 = org.bouncycastle.crypto.digests.Kangaroo.FlutterError()
            r16 = -1303497368(0xffffffffb24e3568, float:-1.2002921E-8)
            r10 = 1303497368(0x4db1ca98, float:3.7285555E8)
            java.lang.Object r5 = IsEnabledMessageCompanion(r10, r11, r12, r13, r14, r15, r16)
            br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemViewModel r5 = (br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemViewModel) r5
            br.com.xpinc.global.customeradditionalquestions.features.domain.model.FormGroup r9 = r0.ColorUtils
            r10 = 7
            int r10 = r10 / r8
            if (r9 == 0) goto L95
            goto L7e
        L4e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r9)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r9)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r9)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r9)
            java.lang.Object[] r12 = new java.lang.Object[r7]
            r12[r8] = r0
            int r16 = org.bouncycastle.crypto.digests.Kangaroo.FlutterError()
            int r13 = org.bouncycastle.crypto.digests.Kangaroo.FlutterError()
            int r14 = org.bouncycastle.crypto.digests.Kangaroo.FlutterError()
            int r15 = org.bouncycastle.crypto.digests.Kangaroo.FlutterError()
            r17 = -1303497368(0xffffffffb24e3568, float:-1.2002921E-8)
            r11 = 1303497368(0x4db1ca98, float:3.7285555E8)
            java.lang.Object r5 = IsEnabledMessageCompanion(r11, r12, r13, r14, r15, r16, r17)
            br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemViewModel r5 = (br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemViewModel) r5
            br.com.xpinc.global.customeradditionalquestions.features.domain.model.FormGroup r9 = r0.ColorUtils
            if (r9 == 0) goto L95
        L7e:
            int r10 = br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment.WakelockPlusApiCompanion
            int r10 = r10 + 89
            int r11 = r10 % 128
            br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment.IsEnabledMessageCompanion = r11
            int r10 = r10 % r4
            if (r10 != 0) goto L8e
            java.util.List r6 = r9.getQuestions()
            goto L95
        L8e:
            r9.getQuestions()
            r6.hashCode()
            throw r6
        L95:
            r5.ColorUtilsCompanion(r6, r1, r2, r3)
            java.lang.Object[] r10 = new java.lang.Object[r7]
            r10[r8] = r0
            int r14 = org.bouncycastle.crypto.digests.Kangaroo.FlutterError()
            int r11 = org.bouncycastle.crypto.digests.Kangaroo.FlutterError()
            int r12 = org.bouncycastle.crypto.digests.Kangaroo.FlutterError()
            int r13 = org.bouncycastle.crypto.digests.Kangaroo.FlutterError()
            r15 = -1303497368(0xffffffffb24e3568, float:-1.2002921E-8)
            r9 = 1303497368(0x4db1ca98, float:3.7285555E8)
            java.lang.Object r1 = IsEnabledMessageCompanion(r9, r10, r11, r12, r13, r14, r15)
            br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemViewModel r1 = (br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemViewModel) r1
            java.util.List r0 = r18.ColorUtils()
            r1.ColorUtils(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment.ColorUtils(br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment, java.util.List, java.lang.String, java.lang.String):kotlin.Unit");
    }

    private final void ColorUtils(int p0) {
        int i = 2 % 2;
        FragmentQuestionsFormItemBinding fragmentQuestionsFormItemBinding = this.ColorUtilsCompanion;
        if (fragmentQuestionsFormItemBinding == null) {
            int i2 = IsEnabledMessageCompanion + 93;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 94 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            fragmentQuestionsFormItemBinding = null;
        }
        if (fragmentQuestionsFormItemBinding.IsEnabledMessageCompanion.getChildCount() > 1) {
            int i4 = IsEnabledMessageCompanion + 5;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            for (int i6 = 1; i6 < p0; i6++) {
                FragmentQuestionsFormItemBinding fragmentQuestionsFormItemBinding2 = this.ColorUtilsCompanion;
                if (fragmentQuestionsFormItemBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i7 = WakelockPlusApiCompanion + 125;
                    IsEnabledMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    fragmentQuestionsFormItemBinding2 = null;
                }
                LinearLayout linearLayout = fragmentQuestionsFormItemBinding2.IsEnabledMessageCompanion;
                FragmentQuestionsFormItemBinding fragmentQuestionsFormItemBinding3 = this.ColorUtilsCompanion;
                if (fragmentQuestionsFormItemBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    fragmentQuestionsFormItemBinding3 = null;
                }
                linearLayout.removeViewAt(fragmentQuestionsFormItemBinding3.IsEnabledMessageCompanion.getChildCount() - 1);
            }
        }
    }

    private final boolean FlutterError() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        FragmentQuestionsFormItemBinding fragmentQuestionsFormItemBinding = this.ColorUtilsCompanion;
        Object obj = null;
        if (fragmentQuestionsFormItemBinding == null) {
            int i2 = IsEnabledMessageCompanion + 99;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentQuestionsFormItemBinding = null;
        }
        int childCount = fragmentQuestionsFormItemBinding.IsEnabledMessageCompanion.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            int i4 = IsEnabledMessageCompanion + 51;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            FragmentQuestionsFormItemBinding fragmentQuestionsFormItemBinding2 = this.ColorUtilsCompanion;
            if (fragmentQuestionsFormItemBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentQuestionsFormItemBinding2 = null;
            }
            View childAt = fragmentQuestionsFormItemBinding2.IsEnabledMessageCompanion.getChildAt(i3);
            if (childAt instanceof QuestionsDynamicFormView) {
                arrayList.add(childAt);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        ArrayList<QuestionsDynamicFormView> arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            int i6 = WakelockPlusApiCompanion + 121;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 4 / 2;
            }
            for (QuestionsDynamicFormView questionsDynamicFormView : arrayList2) {
                questionsDynamicFormView.FlutterError();
                FormVO vo = questionsDynamicFormView.getVo();
                if (vo == null) {
                    return false;
                }
                if (((Boolean) QuestionsDynamicFormView.IsEnabledMessageCompanion(-1565071070, BuildersKt.IsEnabledMessage(), new Object[]{questionsDynamicFormView}, 1565071070, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage())).booleanValue()) {
                    questionsDynamicFormView.setError(FlutterError(vo) ? ErrorType.REQUIRED : ErrorType.INVALID);
                    ColorUtilsCompanion(vo);
                    int i8 = IsEnabledMessageCompanion + 49;
                    WakelockPlusApiCompanion = i8 % 128;
                    if (i8 % 2 == 0) {
                        int i9 = 92 / 0;
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private final void ColorUtilsCompanion(FormVO p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ((QuestionsFormItemViewModel) IsEnabledMessageCompanion(1303497368, new Object[]{this}, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), -1303497368)).IsEnabledMessage(ColorUtilsCompanion());
            ((QuestionsFormItemViewModel) IsEnabledMessageCompanion(1303497368, new Object[]{this}, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), -1303497368)).IsEnabledMessage(p0.getAnswers());
        } else {
            ((QuestionsFormItemViewModel) IsEnabledMessageCompanion(1303497368, new Object[]{this}, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), -1303497368)).IsEnabledMessage(ColorUtilsCompanion());
            ((QuestionsFormItemViewModel) IsEnabledMessageCompanion(1303497368, new Object[]{this}, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), -1303497368)).IsEnabledMessage(p0.getAnswers());
            throw null;
        }
    }

    private final List<Pair<String, String>> ColorUtilsCompanion() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        FragmentQuestionsFormItemBinding fragmentQuestionsFormItemBinding = this.ColorUtilsCompanion;
        if (fragmentQuestionsFormItemBinding == null) {
            int i2 = WakelockPlusApiCompanion + 27;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 49 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            fragmentQuestionsFormItemBinding = null;
        }
        int childCount = fragmentQuestionsFormItemBinding.IsEnabledMessageCompanion.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            int i5 = IsEnabledMessageCompanion + 7;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            FragmentQuestionsFormItemBinding fragmentQuestionsFormItemBinding2 = this.ColorUtilsCompanion;
            if (fragmentQuestionsFormItemBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentQuestionsFormItemBinding2 = null;
            }
            View childAt = fragmentQuestionsFormItemBinding2.IsEnabledMessageCompanion.getChildAt(i4);
            Intrinsics.checkNotNull(childAt, "");
            arrayList.addAll(((QuestionsDynamicFormView) childAt).getAnswers());
        }
        return arrayList;
    }

    private final List<Boolean> ColorUtils() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        FragmentQuestionsFormItemBinding fragmentQuestionsFormItemBinding = this.ColorUtilsCompanion;
        Object obj = null;
        if (fragmentQuestionsFormItemBinding == null) {
            int i2 = IsEnabledMessageCompanion + 45;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentQuestionsFormItemBinding = null;
        }
        int childCount = fragmentQuestionsFormItemBinding.IsEnabledMessageCompanion.getChildCount();
        int i3 = 0;
        while (i3 < childCount) {
            int i4 = WakelockPlusApiCompanion + 109;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
            FragmentQuestionsFormItemBinding fragmentQuestionsFormItemBinding2 = this.ColorUtilsCompanion;
            if (fragmentQuestionsFormItemBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentQuestionsFormItemBinding2 = null;
            }
            View childAt = fragmentQuestionsFormItemBinding2.IsEnabledMessageCompanion.getChildAt(i3);
            Intrinsics.checkNotNull(childAt, "");
            arrayList.add(Boolean.valueOf(((QuestionsDynamicFormView) childAt).getAnswerIsValid()));
            i3++;
            int i5 = WakelockPlusApiCompanion + 117;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        return arrayList;
    }

    private final boolean FlutterError(FormVO p0) {
        int i = 2 % 2;
        List<Pair<String, String>> listColorUtilsCompanion = ColorUtilsCompanion();
        if (listColorUtilsCompanion.isEmpty()) {
            return true;
        }
        int i2 = IsEnabledMessageCompanion + 1;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            p0.getAnswers().isEmpty();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (p0.getAnswers().isEmpty() || IsEnabledMessage(listColorUtilsCompanion)) {
            return true;
        }
        int i3 = IsEnabledMessageCompanion + 7;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return IsEnabledMessage(p0.getAnswers());
    }

    private static boolean IsEnabledMessage(List<Pair<String, String>> p0) {
        int i = 2 % 2;
        List<Pair<String, String>> list = p0;
        if ((list instanceof Collection) && list.isEmpty()) {
            int i2 = WakelockPlusApiCompanion + 119;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            if (((CharSequence) pair.getFirst()).length() != 0) {
                int i4 = IsEnabledMessageCompanion + 3;
                WakelockPlusApiCompanion = i4 % 128;
                int i5 = i4 % 2;
                if (((CharSequence) pair.getSecond()).length() == 0) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsformitem/QuestionsFormItemFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        QuestionsFormItemFragment questionsFormItemFragment = (QuestionsFormItemFragment) objArr[0];
        FormGroup formGroup = (FormGroup) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(formGroup, "");
        questionsFormItemFragment.ColorUtils = formGroup;
        if (i3 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        QuestionsFormItemFragment questionsFormItemFragment = (QuestionsFormItemFragment) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(questionsFormItemFragment, iIntValue);
        int i4 = WakelockPlusApiCompanion + 27;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public final void IsEnabledMessageCompanion(FormGroup p0) {
        IsEnabledMessageCompanion(-1128993456, new Object[]{this, p0}, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), 1128993460);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        return (View) IsEnabledMessageCompanion(-414086898, new Object[]{this, p0, p1, p2}, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), 414086899);
    }

    private static final void FlutterError(QuestionsFormItemFragment questionsFormItemFragment) {
        IsEnabledMessageCompanion(-895881740, new Object[]{questionsFormItemFragment}, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), 895881743);
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(QuestionsFormItemFragment questionsFormItemFragment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessageCompanion(-895881740, new Object[]{questionsFormItemFragment}, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), 895881743);
                Callback.onClick_exit();
                int i4 = 7 / 0;
            } else {
                IsEnabledMessageCompanion(-895881740, new Object[]{questionsFormItemFragment}, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), 895881743);
                Callback.onClick_exit();
            }
            int i5 = IsEnabledMessageCompanion + 29;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final QuestionsFormItemViewModel IsEnabledMessage() {
        return (QuestionsFormItemViewModel) IsEnabledMessageCompanion(1303497368, new Object[]{this}, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), -1303497368);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(QuestionsFormItemFragment questionsFormItemFragment, List list, String str, String str2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(questionsFormItemFragment, list, str, str2);
        int i4 = WakelockPlusApiCompanion + 55;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(QuestionsFormItemFragment questionsFormItemFragment, int i) {
        return (Unit) IsEnabledMessageCompanion(-839394702, new Object[]{questionsFormItemFragment, Integer.valueOf(i)}, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), 839394704);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(QuestionsFormItemFragment questionsFormItemFragment, List list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(questionsFormItemFragment, list);
        int i4 = IsEnabledMessageCompanion + 39;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit FlutterError(QuestionsFormItemFragment questionsFormItemFragment, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(questionsFormItemFragment, bool);
        }
        ColorUtils(questionsFormItemFragment, bool);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtils(QuestionsFormItemFragment questionsFormItemFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(questionsFormItemFragment, view);
        int i4 = IsEnabledMessageCompanion + 35;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
