package br.com.xpinc.global.customeradditionalquestions.components;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import androidx.core.view.ViewGroupKt;
import androidx.core.widget.TextViewCompat;
import br.com.xpinc.global.customeradditionalquestions.R;
import br.com.xpinc.global.customeradditionalquestions.components.model.ErrorType;
import br.com.xpinc.global.customeradditionalquestions.components.model.FormOptionVO;
import br.com.xpinc.global.customeradditionalquestions.components.model.FormVO;
import br.com.xpinc.global.customeradditionalquestions.components.model.TypeField;
import br.com.xpinc.global.customeradditionalquestions.databinding.ViewQuestionsDynamicFormBinding;
import br.com.xpinc.global.customeradditionalquestions.databinding.ViewQuestionsDynamicFormEditTextBinding;
import br.com.xpinc.global.customeradditionalquestions.extensions.EditTextExtKt;
import br.com.xpinc.global.customeradditionalquestions.extensions.StringExtKt;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.Text;
import br.com.xpinc.widgets.core.extensions.ContextExtKt;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.messaging.Constants;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.toggles.SomaRadioButton;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.Style;
import com.xpinc.soma.utils.StyleTextExtensionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import io.ktor.client.request.BuildersKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 ^2\u00020\u00012\u00020\u0002:\u0001^B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u000b*\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\rJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u0010\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u0010\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u0010\u0010\u001fJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020 H\u0002¢\u0006\u0004\b\u001c\u0010!J\u001f\u0010\u0014\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010$J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010&J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0014\u0010&J\u0017\u0010'\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b'\u0010&J\u0017\u0010(\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b(\u0010&J\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0010\u0010&J\u000f\u0010(\u001a\u00020\u0018H\u0002¢\u0006\u0004\b(\u0010\u0019J\u0017\u0010\u0017\u001a\u00020)2\u0006\u0010\u000f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0017\u0010*J\u0017\u0010+\u001a\u00020)2\u0006\u0010\u000f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b+\u0010*J\u000f\u0010%\u001a\u00020\u000bH\u0002¢\u0006\u0004\b%\u0010\rJ\r\u0010\u001c\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\rJ\u000f\u0010+\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\r\u0010\u0014\u001a\u00020)¢\u0006\u0004\b\u0014\u0010,R\u0016\u0010+\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010.R4\u00101\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018000/8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R[\u00109\u001a;\u0012\u001b\u0012\u0019\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018000/¢\u0006\u0002\b8\u0012\t\u0012\u00070\u0018¢\u0006\u0002\b8\u0012\t\u0012\u00070\u0018¢\u0006\u0002\b8\u0012\u0004\u0012\u00020\u000b078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010?\u001a\u00020)8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010,\"\u0004\bB\u0010CR.\u0010F\u001a\u0004\u0018\u00010D2\b\u0010E\u001a\u0004\u0018\u00010D8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR.\u0010L\u001a\u0004\u0018\u00010\u000e2\b\u0010E\u001a\u0004\u0018\u00010\u000e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010\u0011R*\u0010R\u001a\u00020Q2\u0006\u0010E\u001a\u00020Q8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010X\u001a\u00020\u001b8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/components/QuestionsDynamicFormView;", "Landroid/widget/LinearLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Messages_gKt", "()V", "Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO;", "p0", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO;)V", "Landroid/widget/EditText;", "Lbr/com/xpinc/global/customeradditionalquestions/components/model/TypeField;", "IsEnabledMessage", "(Landroid/widget/EditText;Lbr/com/xpinc/global/customeradditionalquestions/components/model/TypeField;)V", "ToggleMessageCompanion", "ToggleMessage", "", "()Ljava/lang/String;", "Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO$FormTextFieldVO;", "Landroid/view/View;", "FlutterError", "(Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO$FormTextFieldVO;)Landroid/view/View;", "Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO$FormRadioButtonGroupVO;", "(Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO$FormRadioButtonGroupVO;)Landroid/view/View;", "Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO$FormMultiSelectGroupVO;", "(Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO$FormMultiSelectGroupVO;)Landroid/view/View;", "Landroid/widget/RadioGroup;", "p1", "(Landroid/widget/RadioGroup;I)Landroid/widget/RadioGroup;", "ColorUtils", "(Ljava/lang/String;)V", "WakelockPlusApi", "WakelockPlusApiCompanion", "", "(Ljava/lang/String;)Z", "ColorUtilsCompanion", "()Z", "Lbr/com/xpinc/global/customeradditionalquestions/databinding/ViewQuestionsDynamicFormBinding;", "Lbr/com/xpinc/global/customeradditionalquestions/databinding/ViewQuestionsDynamicFormBinding;", "", "Lkotlin/Pair;", "answers", "Ljava/util/List;", "getAnswers", "()Ljava/util/List;", "setAnswers", "(Ljava/util/List;)V", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "answered", "Lkotlin/jvm/functions/Function3;", "getAnswered", "()Lkotlin/jvm/functions/Function3;", "setAnswered", "(Lkotlin/jvm/functions/Function3;)V", "answerIsValid", "Z", "getAnswerIsValid", "setAnswerIsValid", "(Z)V", "Lbr/com/xpinc/global/customeradditionalquestions/components/model/ErrorType;", "value", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lbr/com/xpinc/global/customeradditionalquestions/components/model/ErrorType;", "getError", "()Lbr/com/xpinc/global/customeradditionalquestions/components/model/ErrorType;", "setError", "(Lbr/com/xpinc/global/customeradditionalquestions/components/model/ErrorType;)V", "vo", "Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO;", "getVo", "()Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO;", "setVo", "Lcom/xpinc/soma/view/StateComponent$State;", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuestionsDynamicFormView extends LinearLayout implements StateComponent {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ViewQuestionsDynamicFormBinding ColorUtilsCompanion;
    private boolean answerIsValid;
    private Function3<? super List<Pair<String, String>>, ? super String, ? super String, Unit> answered;
    private List<Pair<String, String>> answers;
    private StateComponent.State currentState;
    private View currentView;
    private ErrorType error;
    private FormVO vo;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i3;
        int i9 = ~((~i6) | i8);
        int i10 = i6 | i8;
        int i11 = i3 + i + i5 + ((-189913888) * i2) + ((-1809372279) * i4);
        int i12 = i11 * i11;
        int i13 = (((-554582804) * i3) - 1671495680) + (10634006 * i) + (i7 * 282608405) + (282608405 * i9) + ((-282608405) * i10) + ((-271974400) * i5) + (952107008 * i2) + (1092222976 * i4) + ((-70844416) * i12);
        int i14 = (i3 * 986545540) + 223666697 + (i * 986543778) + (i7 * (-881)) + (i9 * (-881)) + (i10 * 881) + (i5 * 986544659) + (i2 * 1843362976) + (i4 * (-1872984789)) + (i12 * (-2050686976));
        int i15 = i13 + (i14 * i14 * 1179713536);
        return i15 != 1 ? i15 != 2 ? i15 != 3 ? i15 != 4 ? i15 != 5 ? ColorUtils(objArr) : ToggleMessage(objArr) : IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ QuestionsDynamicFormView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = 2 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i4 = IsEnabledMessage + 1;
            int i5 = i4 % 128;
            IsEnabledMessageCompanion = i5;
            i = i4 % 2 == 0 ? 1 : 0;
            int i6 = i5 + 89;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 % 2;
            }
        }
        this(context, attributeSet, i);
    }

    public static final /* synthetic */ void FlutterError(QuestionsDynamicFormView questionsDynamicFormView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        questionsDynamicFormView.ToggleMessage();
        int i4 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void FlutterError(QuestionsDynamicFormView questionsDynamicFormView, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        questionsDynamicFormView.ColorUtils(str);
        int i4 = IsEnabledMessageCompanion + 3;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 98 / 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuestionsDynamicFormView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewQuestionsDynamicFormBinding viewQuestionsDynamicFormBindingColorUtils = ViewQuestionsDynamicFormBinding.ColorUtils(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewQuestionsDynamicFormBindingColorUtils, "");
        this.ColorUtilsCompanion = viewQuestionsDynamicFormBindingColorUtils;
        this.answers = new ArrayList();
        this.answered = new Function3() { // from class: br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 103;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = QuestionsDynamicFormView.IsEnabledMessageCompanion((List) obj, (String) obj2, (String) obj3);
                int i5 = FlutterError + 77;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessageCompanion;
                }
                Object obj4 = null;
                obj4.hashCode();
                throw null;
            }
        };
        setOrientation(1);
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        View root = this.ColorUtilsCompanion.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        this.currentView = root;
    }

    private static final Unit IsEnabledMessage(List list, String str, String str2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(list, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        int i3 = 16 / 0;
        return Unit.INSTANCE;
    }

    public final void setError(ErrorType errorType) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.error = errorType;
            ToggleMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.error = errorType;
        ToggleMessageCompanion();
        int i3 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setVo(FormVO formVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 123;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.vo = formVO;
        if (formVO == null) {
            ViewExtentionKt.IsEnabledMessageCompanion(this);
            int i5 = IsEnabledMessageCompanion + 51;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
            return;
        }
        int i6 = i2 + 61;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            IsEnabledMessageCompanion(formVO);
            ViewExtentionKt.FlutterError(this);
        } else {
            IsEnabledMessageCompanion(formVO);
            ViewExtentionKt.FlutterError(this);
            throw null;
        }
    }

    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            Messages_gKt();
        } else {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            Messages_gKt();
            int i3 = 29 / 0;
        }
    }

    private void Messages_gKt() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            removeAllViews();
            ViewQuestionsDynamicFormBinding viewQuestionsDynamicFormBindingColorUtils = ViewQuestionsDynamicFormBinding.ColorUtils(LayoutInflater.from(getContext()), this);
            this.ColorUtilsCompanion = viewQuestionsDynamicFormBindingColorUtils;
            setCurrentView(viewQuestionsDynamicFormBindingColorUtils.getRoot());
            int i3 = 76 / 0;
        } else {
            removeAllViews();
            ViewQuestionsDynamicFormBinding viewQuestionsDynamicFormBindingColorUtils2 = ViewQuestionsDynamicFormBinding.ColorUtils(LayoutInflater.from(getContext()), this);
            this.ColorUtilsCompanion = viewQuestionsDynamicFormBindingColorUtils2;
            setCurrentView(viewQuestionsDynamicFormBindingColorUtils2.getRoot());
        }
        int i4 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessageCompanion(FormVO p0) {
        View viewFlutterError;
        String theme;
        String theme2;
        int i = 2 % 2;
        setCurrentState(StateComponent.State.ColorUtilsCompanion);
        Text title = p0.getTitle();
        if (title != null) {
            int i2 = IsEnabledMessage + 19;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                title.getText();
                throw null;
            }
            String text = title.getText();
            if (text != null) {
                String str = text;
                if (str.length() > 0) {
                    int i3 = IsEnabledMessage + 55;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    SomaTextView somaTextView = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
                    Intrinsics.checkNotNull(somaTextView);
                    ViewExtentionKt.FlutterError(somaTextView);
                    somaTextView.setText(str);
                    Text title2 = p0.getTitle();
                    if (title2 != null && (theme2 = title2.getTheme()) != null) {
                        String strFlutterError = StringExtKt.FlutterError(theme2);
                        Context context = somaTextView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "");
                        Integer numIsEnabledMessageCompanion = ContextExtKt.IsEnabledMessageCompanion(context, strFlutterError);
                        if (numIsEnabledMessageCompanion != null) {
                            TextViewCompat.FlutterError(somaTextView, numIsEnabledMessageCompanion.intValue());
                        }
                    }
                }
            }
        }
        Text description = p0.getDescription();
        if (description != null) {
            int i5 = IsEnabledMessageCompanion + 29;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            String text2 = description.getText();
            if (text2 != null && text2.length() > 0) {
                int i7 = IsEnabledMessageCompanion + 47;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                SomaTextView somaTextView2 = this.ColorUtilsCompanion.ColorUtils;
                Intrinsics.checkNotNull(somaTextView2);
                ViewExtentionKt.FlutterError(somaTextView2);
                somaTextView2.setText(StyleTextExtensionKt.IsEnabledMessage(text2, Style.FlutterError));
                Text description2 = p0.getDescription();
                if (description2 != null && (theme = description2.getTheme()) != null) {
                    int i9 = IsEnabledMessage + 45;
                    IsEnabledMessageCompanion = i9 % 128;
                    int i10 = i9 % 2;
                    String strFlutterError2 = StringExtKt.FlutterError(theme);
                    Context context2 = somaTextView2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "");
                    Integer numIsEnabledMessageCompanion2 = ContextExtKt.IsEnabledMessageCompanion(context2, strFlutterError2);
                    if (numIsEnabledMessageCompanion2 != null) {
                        int i11 = IsEnabledMessageCompanion + 83;
                        IsEnabledMessage = i11 % 128;
                        if (i11 % 2 != 0) {
                            TextViewCompat.FlutterError(somaTextView2, numIsEnabledMessageCompanion2.intValue());
                            int i12 = 19 / 0;
                        } else {
                            TextViewCompat.FlutterError(somaTextView2, numIsEnabledMessageCompanion2.intValue());
                        }
                        int i13 = IsEnabledMessageCompanion + 39;
                        IsEnabledMessage = i13 % 128;
                        int i14 = i13 % 2;
                    }
                }
            }
        }
        this.answers = p0.getAnswers();
        if (p0 instanceof FormVO.FormTextFieldVO) {
            viewFlutterError = FlutterError((FormVO.FormTextFieldVO) p0);
        } else if (p0 instanceof FormVO.FormRadioButtonGroupVO) {
            viewFlutterError = IsEnabledMessageCompanion((FormVO.FormRadioButtonGroupVO) p0);
        } else {
            if (!(p0 instanceof FormVO.FormMultiSelectGroupVO)) {
                throw new NoWhenBranchMatchedException();
            }
            viewFlutterError = FlutterError((FormVO.FormMultiSelectGroupVO) p0);
        }
        this.ColorUtilsCompanion.FlutterError.addView(viewFlutterError);
        ColorUtils();
        int i15 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i15 % 128;
        int i16 = i15 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        EditText editText = (EditText) objArr[0];
        TypeField typeField = (TypeField) objArr[1];
        int i = 2 % 2;
        if (typeField == null) {
            return null;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[typeField.ordinal()];
        if (i2 == 1) {
            editText.setInputType(2);
            EditTextExtKt.IsEnabledMessage(editText);
            int i3 = IsEnabledMessage + 53;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 41 / 0;
            }
            return null;
        }
        if (i2 == 2) {
            editText.setInputType(2);
            EditTextExtKt.FlutterError(editText);
            return null;
        }
        int i5 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        if (i2 != 3) {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            editText.setInputType(1);
            EditTextExtKt.ColorUtils(editText);
            return null;
        }
        editText.setInputType(2);
        EditTextExtKt.IsEnabledMessageCompanion(editText);
        int i7 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x002e A[PHI: r1
      0x002e: PHI (r1v8 com.xpinc.soma.textfield.SomaEditText) = (r1v7 com.xpinc.soma.textfield.SomaEditText), (r1v16 com.xpinc.soma.textfield.SomaEditText) binds: [B:27:0x002c, B:24:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ToggleMessageCompanion() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessageCompanion
            int r1 = r1 + 121
            int r2 = r1 % 128
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L20
            br.com.xpinc.global.customeradditionalquestions.databinding.ViewQuestionsDynamicFormBinding r1 = r4.ColorUtilsCompanion
            android.widget.LinearLayout r1 = r1.FlutterError
            int r2 = br.com.xpinc.global.customeradditionalquestions.R.id.WakelockPlusApi
            android.view.View r1 = r1.findViewById(r2)
            com.xpinc.soma.textfield.SomaEditText r1 = (com.xpinc.soma.textfield.SomaEditText) r1
            r2 = 4
            int r2 = r2 / 0
            if (r1 == 0) goto L45
            goto L2e
        L20:
            br.com.xpinc.global.customeradditionalquestions.databinding.ViewQuestionsDynamicFormBinding r1 = r4.ColorUtilsCompanion
            android.widget.LinearLayout r1 = r1.FlutterError
            int r2 = br.com.xpinc.global.customeradditionalquestions.R.id.WakelockPlusApi
            android.view.View r1 = r1.findViewById(r2)
            com.xpinc.soma.textfield.SomaEditText r1 = (com.xpinc.soma.textfield.SomaEditText) r1
            if (r1 == 0) goto L45
        L2e:
            int r2 = br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessageCompanion
            int r2 = r2 + 29
            int r3 = r2 % 128
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessage = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L3d
            r1.requestFocus()
            goto L45
        L3d:
            r1.requestFocus()
            r0 = 0
            r0.hashCode()
            throw r0
        L45:
            br.com.xpinc.global.customeradditionalquestions.databinding.ViewQuestionsDynamicFormBinding r1 = r4.ColorUtilsCompanion
            android.widget.LinearLayout r1 = r1.FlutterError
            int r2 = br.com.xpinc.global.customeradditionalquestions.R.id.WakelockPlusApiCompanion
            android.view.View r1 = r1.findViewById(r2)
            com.xpinc.soma.textfield.SomaInputLayout r1 = (com.xpinc.soma.textfield.SomaInputLayout) r1
            if (r1 == 0) goto L65
            int r2 = br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessage
            int r2 = r2 + 7
            int r3 = r2 % 128
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            java.lang.String r0 = r4.IsEnabledMessageCompanion()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r1.setError(r0)
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.ToggleMessageCompanion():void");
    }

    private final void ToggleMessage() {
        SomaInputLayout somaInputLayout;
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            somaInputLayout = (SomaInputLayout) this.ColorUtilsCompanion.FlutterError.findViewById(R.id.WakelockPlusApiCompanion);
            i = 33;
        } else {
            somaInputLayout = (SomaInputLayout) this.ColorUtilsCompanion.FlutterError.findViewById(R.id.WakelockPlusApiCompanion);
            i = 7;
        }
        SomaInputLayout.ColorUtilsCompanion(somaInputLayout, false, false, false, i);
        somaInputLayout.setHelperText(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String IsEnabledMessageCompanion() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.global.customeradditionalquestions.components.model.ErrorType r1 = r4.error
            if (r1 == 0) goto L2b
            int[] r2 = br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.WhenMappings.$EnumSwitchMapping$1
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 1
            if (r1 != r2) goto L2b
            int r1 = br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessageCompanion
            int r1 = r1 + 39
            int r2 = r1 % 128
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessage = r2
            int r1 = r1 % r0
            br.com.xpinc.global.customeradditionalquestions.components.model.FormVO r1 = r4.vo
            if (r1 == 0) goto L3d
            int r2 = r2 + 87
            int r3 = r2 % 128
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            java.lang.String r1 = r1.getRequiredMessage()
            goto L3e
        L2b:
            br.com.xpinc.global.customeradditionalquestions.components.model.FormVO r1 = r4.vo
            if (r1 == 0) goto L3d
            int r2 = br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessageCompanion
            int r2 = r2 + 21
            int r3 = r2 % 128
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessage = r3
            int r2 = r2 % r0
            java.lang.String r1 = r1.getInvalidMessage()
            goto L3e
        L3d:
            r1 = 0
        L3e:
            int r2 = br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessageCompanion
            int r2 = r2 + 99
            int r3 = r2 % 128
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessage = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L4d
            r0 = 14
            int r0 = r0 / 0
        L4d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessageCompanion():java.lang.String");
    }

    private static final void ColorUtils(QuestionsDynamicFormView questionsDynamicFormView, RadioGroup radioGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(questionsDynamicFormView, "");
            questionsDynamicFormView.FlutterError(((SomaRadioButton) radioGroup.findViewById(i)).getText().toString());
            int i4 = 64 / 0;
        } else {
            Intrinsics.checkNotNullParameter(questionsDynamicFormView, "");
            questionsDynamicFormView.FlutterError(((SomaRadioButton) radioGroup.findViewById(i)).getText().toString());
        }
        int i5 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final View IsEnabledMessageCompanion(FormVO.FormRadioButtonGroupVO p0) {
        int i = 2 % 2;
        RadioGroup radioGroup = new RadioGroup(getContext());
        int i2 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = 0;
        int i5 = -1;
        for (Object obj : p0.getOptions()) {
            int i6 = IsEnabledMessage + 117;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            if (i4 < 0) {
                int i8 = IsEnabledMessageCompanion + 107;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                CollectionsKt.throwIndexOverflow();
            }
            FormOptionVO formOptionVO = (FormOptionVO) obj;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            SomaRadioButton somaRadioButton = new SomaRadioButton(context, null, 0, 0, 12, null);
            RadioGroup.LayoutParams layoutParams = new RadioGroup.LayoutParams(-2, -2);
            Context context2 = somaRadioButton.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            int iColorUtils = (int) ContextExtensionKt.ColorUtils(context2, R.attr.FlutterError);
            layoutParams.setMargins(iColorUtils, iColorUtils, iColorUtils, iColorUtils);
            somaRadioButton.setLayoutParams(layoutParams);
            somaRadioButton.setText(formOptionVO.getText());
            somaRadioButton.setContentDescription(formOptionVO.getText());
            if (ColorUtilsCompanion(formOptionVO.getValue())) {
                int i10 = IsEnabledMessage + 87;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
                i5 = i4;
            }
            radioGroup.addView(somaRadioButton);
            i4++;
        }
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup2, int i12) {
                int i13 = 2 % 2;
                int i14 = IsEnabledMessageCompanion + 107;
                FlutterError = i14 % 128;
                int i15 = i14 % 2;
                QuestionsDynamicFormView.FlutterError(this.ColorUtils, radioGroup2, i12);
                if (i15 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        if (i5 != -1) {
            radioGroup = IsEnabledMessage(radioGroup, i5);
            int i12 = IsEnabledMessageCompanion + 27;
            IsEnabledMessage = i12 % 128;
            int i13 = i12 % 2;
        }
        return radioGroup;
    }

    private static final void FlutterError(QuestionsDynamicFormView questionsDynamicFormView, FormOptionVO formOptionVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(questionsDynamicFormView, "");
            Intrinsics.checkNotNullParameter(formOptionVO, "");
            questionsDynamicFormView.IsEnabledMessage(formOptionVO.getText());
        } else {
            Intrinsics.checkNotNullParameter(questionsDynamicFormView, "");
            Intrinsics.checkNotNullParameter(formOptionVO, "");
            questionsDynamicFormView.IsEnabledMessage(formOptionVO.getText());
            int i3 = 42 / 0;
        }
    }

    private final View FlutterError(FormVO.FormMultiSelectGroupVO p0) {
        int i = 2 % 2;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        for (final FormOptionVO formOptionVO : p0.getOptions()) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            SomaCheckBox somaCheckBox = new SomaCheckBox(context, null, 0, 0, 14, null);
            somaCheckBox.setText(formOptionVO.getText());
            somaCheckBox.setContentDescription(formOptionVO.getText());
            somaCheckBox.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView$$ExternalSyntheticLambda0
                private static int FlutterError = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 85;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    QuestionsDynamicFormView.IsEnabledMessageCompanion(-1038629699, BuildersKt.IsEnabledMessage(), new Object[]{this.ColorUtilsCompanion, formOptionVO, view}, 1038629704, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
                    int i5 = FlutterError + 55;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        throw null;
                    }
                }
            });
            somaCheckBox.setChecked(((Boolean) IsEnabledMessageCompanion(-2019029345, BuildersKt.IsEnabledMessage(), new Object[]{this, formOptionVO.getValue()}, 2019029348, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage())).booleanValue());
            SomaCheckBox somaCheckBox2 = somaCheckBox;
            linearLayout.addView(somaCheckBox2);
            ViewGroup.LayoutParams layoutParams = somaCheckBox2.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            int i2 = IsEnabledMessage + 93;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            marginLayoutParams.bottomMargin = (int) ContextExtensionKt.ColorUtils(context2, R.attr.IsEnabledMessageCompanion);
            somaCheckBox2.setLayoutParams(marginLayoutParams);
            int i4 = IsEnabledMessage + 71;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        return linearLayout;
    }

    private static RadioGroup IsEnabledMessage(RadioGroup p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = 0;
        for (View view : ViewGroupKt.IsEnabledMessageCompanion(p0)) {
            int i5 = IsEnabledMessage + 113;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            if (i4 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            View view2 = view;
            if (i4 == p1) {
                Intrinsics.checkNotNull(view2, "");
                ((SomaRadioButton) view2).setChecked(true);
            }
            i4++;
            int i7 = IsEnabledMessage + 67;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        return p0;
    }

    private final void ColorUtils(String p0) {
        FormVO formVO;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 103;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            formVO = this.vo;
            int i4 = 23 / 0;
            if (formVO == null) {
                return;
            }
        } else {
            formVO = this.vo;
            if (formVO == null) {
                return;
            }
        }
        int i5 = i2 + 91;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            WakelockPlusApi(p0);
            this.answered.invoke(this.answers, formVO.getId(), "");
        } else {
            WakelockPlusApi(p0);
            this.answered.invoke(this.answers, formVO.getId(), "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private final void FlutterError(String p0) {
        int i = 2 % 2;
        FormVO formVO = this.vo;
        if (formVO != null) {
            int i2 = IsEnabledMessage + 31;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            WakelockPlusApiCompanion(formVO.getOptionValue(p0));
            this.answered.invoke(this.answers, formVO.getId(), formVO.getOptionId(p0));
            int i4 = IsEnabledMessage + 23;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    private final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        FormVO formVO = this.vo;
        if (formVO != null) {
            int i2 = IsEnabledMessageCompanion + 97;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                IsEnabledMessageCompanion(formVO.getOptionValue(p0));
                this.answered.invoke(this.answers, formVO.getId(), formVO.getOptionId(p0));
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            IsEnabledMessageCompanion(formVO.getOptionValue(p0));
            this.answered.invoke(this.answers, formVO.getId(), formVO.getOptionId(p0));
        }
        int i3 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void WakelockPlusApi(String p0) {
        FormVO formVO;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            formVO = this.vo;
            int i4 = 24 / 0;
            if (formVO == null) {
                return;
            }
        } else {
            formVO = this.vo;
            if (formVO == null) {
                return;
            }
        }
        int i5 = i3 + 85;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            this.answers.isEmpty();
            throw null;
        }
        if (this.answers.isEmpty()) {
            this.answers.add(new Pair<>(formVO.getId(), p0));
            int i6 = IsEnabledMessage + 29;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        } else {
            this.answers.set(0, new Pair<>(formVO.getId(), p0));
        }
        ColorUtils();
    }

    private final void WakelockPlusApiCompanion(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FormVO formVO = this.vo;
        if (formVO != null) {
            ArrayList arrayList = new ArrayList();
            this.answers = arrayList;
            arrayList.add(new Pair(formVO.getId(), p0));
            ColorUtils();
            int i4 = IsEnabledMessage + 89;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private static final boolean IsEnabledMessageCompanion(FormVO formVO, String str, Pair pair) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(formVO, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(pair, "");
        if (Intrinsics.areEqual(pair.getFirst(), formVO.getId()) && !(!Intrinsics.areEqual(pair.getSecond(), str))) {
            return true;
        }
        int i4 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    private final void IsEnabledMessageCompanion(final String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        final FormVO formVO = this.vo;
        if (formVO != null) {
            if (!CollectionsKt.removeAll((List) this.answers, new Function1() { // from class: br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView$$ExternalSyntheticLambda2
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 47;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    FormVO formVO2 = formVO;
                    if (i6 == 0) {
                        return Boolean.valueOf(QuestionsDynamicFormView.ColorUtils(formVO2, p0, (Pair) obj));
                    }
                    Boolean.valueOf(QuestionsDynamicFormView.ColorUtils(formVO2, p0, (Pair) obj));
                    throw null;
                }
            })) {
                this.answers.add(new Pair<>(formVO.getId(), p0));
            }
            ColorUtils();
        }
        int i4 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final String WakelockPlusApiCompanion() {
        String defaultTextField;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        FormVO formVO = this.vo;
        if (formVO != null) {
            if (!this.answers.isEmpty()) {
                int i3 = IsEnabledMessage + 47;
                IsEnabledMessageCompanion = i3 % 128;
                defaultTextField = (i3 % 2 == 0 ? this.answers.get(1) : this.answers.get(0)).getSecond();
            } else {
                defaultTextField = formVO.getDefaultTextField();
            }
            if (defaultTextField != null) {
                return defaultTextField;
            }
        }
        int i4 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 5 / 4;
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtilsCompanion(java.lang.Object[] r7) {
        /*
            r0 = 0
            r1 = r7[r0]
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView r1 = (br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView) r1
            r2 = 1
            r7 = r7[r2]
            java.lang.String r7 = (java.lang.String) r7
            r3 = 2
            int r4 = r3 % r3
            br.com.xpinc.global.customeradditionalquestions.components.model.FormVO r4 = r1.vo
            if (r4 == 0) goto L65
            int r4 = br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessageCompanion
            int r5 = r4 + 87
            int r6 = r5 % 128
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessage = r6
            int r5 = r5 % r3
            java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r1 = r1.answers
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r5 = r1 instanceof java.util.Collection
            if (r5 == 0) goto L41
            int r4 = r4 + 77
            int r5 = r4 % 128
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessage = r5
            int r4 = r4 % r3
            if (r4 == 0) goto L37
            r4 = r1
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            r5 = 3
            int r5 = r5 / r0
            if (r4 == 0) goto L41
            goto L65
        L37:
            r4 = r1
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L41
            goto L65
        L41:
            java.util.Iterator r1 = r1.iterator()
        L45:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L65
            java.lang.Object r4 = r1.next()
            kotlin.Pair r4 = (kotlin.Pair) r4
            java.lang.Object r4 = r4.getSecond()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r7)
            if (r4 == 0) goto L45
            int r7 = br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessage
            int r7 = r7 + 53
            int r0 = r7 % 128
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessageCompanion = r0
            int r7 = r7 % r3
            r0 = r2
        L65:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.ColorUtilsCompanion(java.lang.Object[]):java.lang.Object");
    }

    private final boolean ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (this.vo == null) {
            return false;
        }
        List<Pair<String, String>> list = this.answers;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Pair) it.next()).getSecond(), p0)) {
                }
            }
            return false;
        }
        int i4 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return false;
        }
        return true;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i2 % 128;
        boolean z = true;
        if (i2 % 2 != 0 ? !(!this.answers.isEmpty()) : !this.answers.isEmpty()) {
            z = false;
            break;
        }
        List<Pair<String, String>> list = this.answers;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                CharSequence charSequence = (CharSequence) pair.getSecond();
                if (charSequence != null) {
                    int i3 = IsEnabledMessage + 119;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    if (charSequence.length() != 0) {
                        int i5 = IsEnabledMessageCompanion + 93;
                        IsEnabledMessage = i5 % 128;
                        int i6 = i5 % 2;
                        if (!StringExtKt.ColorUtils((String) pair.getSecond())) {
                        }
                    }
                }
                z = false;
            }
        }
        this.answerIsValid = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError() {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.global.customeradditionalquestions.components.model.FormVO r1 = r3.vo
            boolean r1 = r1 instanceof br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO
            if (r1 != 0) goto La
            return
        La:
            java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r1 = r3.answers
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r1 = r1 ^ 1
            if (r1 == 0) goto La2
            int r1 = br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessage
            int r1 = r1 + 117
            int r2 = r1 % 128
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            br.com.xpinc.global.customeradditionalquestions.components.model.FormVO r1 = r3.vo
            java.lang.String r2 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            br.com.xpinc.global.customeradditionalquestions.components.model.FormVO$FormTextFieldVO r1 = (br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO) r1
            br.com.xpinc.global.customeradditionalquestions.components.model.TypeField r1 = r1.getType()
            if (r1 != 0) goto L3f
            int r1 = br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessage
            int r1 = r1 + 39
            int r2 = r1 % 128
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = -1
            if (r1 != 0) goto L47
            r1 = 19
            int r1 = r1 / 0
            goto L47
        L3f:
            int[] r2 = br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r2 = r2[r1]
        L47:
            if (r2 == r0) goto L8d
            r1 = 3
            if (r2 != r1) goto La2
            int r1 = br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessage
            int r1 = r1 + 79
            int r2 = r1 % 128
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L74
            br.com.xpinc.mobile.commons.extensions.CNPJUtils r1 = br.com.xpinc.mobile.commons.extensions.CNPJUtils.INSTANCE
            java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r1 = r3.answers
            java.lang.Object r1 = kotlin.collections.CollectionsKt.last(r1)
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r1 = r1.getSecond()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = br.com.xpinc.mobile.commons.extensions.MasksUtilsKt.ColorUtils(r1)
            boolean r1 = br.com.xpinc.mobile.commons.extensions.CNPJUtils.IsEnabledMessage(r1)
            r2 = 93
            int r2 = r2 / 0
            goto La7
        L74:
            br.com.xpinc.mobile.commons.extensions.CNPJUtils r1 = br.com.xpinc.mobile.commons.extensions.CNPJUtils.INSTANCE
            java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r1 = r3.answers
            java.lang.Object r1 = kotlin.collections.CollectionsKt.last(r1)
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r1 = r1.getSecond()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = br.com.xpinc.mobile.commons.extensions.MasksUtilsKt.ColorUtils(r1)
            boolean r1 = br.com.xpinc.mobile.commons.extensions.CNPJUtils.IsEnabledMessage(r1)
            goto La7
        L8d:
            br.com.xpinc.mobile.commons.extensions.CPFUtils$Companion r1 = br.com.xpinc.mobile.commons.extensions.CPFUtils.INSTANCE
            java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r1 = r3.answers
            java.lang.Object r1 = kotlin.collections.CollectionsKt.last(r1)
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r1 = r1.getSecond()
            java.lang.String r1 = (java.lang.String) r1
            boolean r1 = br.com.xpinc.mobile.commons.extensions.CPFUtils.Companion.ColorUtilsCompanion(r1)
            goto La7
        La2:
            r3.ColorUtils()
            boolean r1 = r3.answerIsValid
        La7:
            r3.answerIsValid = r1
            int r1 = br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessageCompanion
            int r1 = r1 + 7
            int r2 = r1 % 128
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessage = r2
            int r1 = r1 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.FlutterError():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x003c A[PHI: r6
      0x003c: PHI (r6v6 java.util.List<kotlin.Pair<java.lang.String, java.lang.String>>) = 
      (r6v5 java.util.List<kotlin.Pair<java.lang.String, java.lang.String>>)
      (r6v10 java.util.List<kotlin.Pair<java.lang.String, java.lang.String>>)
     binds: [B:51:0x003a, B:48:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0047 A[PHI: r6
      0x0047: PHI (r6v7 java.util.List<kotlin.Pair<java.lang.String, java.lang.String>>) = 
      (r6v5 java.util.List<kotlin.Pair<java.lang.String, java.lang.String>>)
      (r6v6 java.util.List<kotlin.Pair<java.lang.String, java.lang.String>>)
      (r6v10 java.util.List<kotlin.Pair<java.lang.String, java.lang.String>>)
     binds: [B:51:0x003a, B:53:0x0043, B:48:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0085 A[PHI: r2 r4
      0x0085: PHI (r2v24 kotlin.Pair) = (r2v23 kotlin.Pair), (r2v29 kotlin.Pair) binds: [B:64:0x0083, B:61:0x0074] A[DONT_GENERATE, DONT_INLINE]
      0x0085: PHI (r4v5 java.lang.CharSequence) = (r4v4 java.lang.CharSequence), (r4v8 java.lang.CharSequence) binds: [B:64:0x0083, B:61:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessage(java.lang.Object[] r6) {
        /*
            r0 = 0
            r6 = r6[r0]
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView r6 = (br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView) r6
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessageCompanion
            int r2 = r2 + 3
            int r3 = r2 % 128
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessage = r3
            int r2 = r2 % r1
            java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r2 = r6.answers
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            r3 = 1
            r2 = r2 ^ r3
            if (r2 == 0) goto L99
            int r2 = br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessage
            int r2 = r2 + 3
            int r4 = r2 % 128
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessageCompanion = r4
            int r2 = r2 % r1
            if (r2 != 0) goto L34
            java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r6 = r6.answers
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            boolean r2 = r6 instanceof java.util.Collection
            r4 = 82
            int r4 = r4 / r0
            if (r2 == 0) goto L47
            goto L3c
        L34:
            java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r6 = r6.answers
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            boolean r2 = r6 instanceof java.util.Collection
            if (r2 == 0) goto L47
        L3c:
            r2 = r6
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L47
        L45:
            r0 = r3
            goto L99
        L47:
            java.util.Iterator r6 = r6.iterator()
            int r2 = br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessageCompanion
            int r2 = r2 + 15
            int r4 = r2 % 128
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessage = r4
            int r2 = r2 % r1
        L54:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L45
            int r2 = br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessageCompanion
            int r2 = r2 + 25
            int r4 = r2 % 128
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessage = r4
            int r2 = r2 % r1
            if (r2 == 0) goto L77
            java.lang.Object r2 = r6.next()
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r4 = r2.getFirst()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r5 = 68
            int r5 = r5 / r0
            if (r4 == 0) goto L99
            goto L85
        L77:
            java.lang.Object r2 = r6.next()
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r4 = r2.getFirst()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            if (r4 == 0) goto L99
        L85:
            int r4 = r4.length()
            if (r4 == 0) goto L99
            java.lang.Object r2 = r2.getSecond()
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            if (r2 == 0) goto L54
            int r2 = r2.length()
            if (r2 == 0) goto L54
        L99:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessage(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0020 A[PHI: r2
      0x0020: PHI (r2v5 br.com.xpinc.global.customeradditionalquestions.components.model.FormVO) = 
      (r2v4 br.com.xpinc.global.customeradditionalquestions.components.model.FormVO)
      (r2v12 br.com.xpinc.global.customeradditionalquestions.components.model.FormVO)
     binds: [B:27:0x001e, B:24:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtils(java.lang.Object[] r11) {
        /*
            r0 = 0
            r11 = r11[r0]
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView r11 = (br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView) r11
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessage
            int r2 = r2 + 75
            int r3 = r2 % 128
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessageCompanion = r3
            int r2 = r2 % r1
            r3 = 1
            if (r2 != 0) goto L1c
            br.com.xpinc.global.customeradditionalquestions.components.model.FormVO r2 = r11.vo
            r4 = 37
            int r4 = r4 / r0
            if (r2 == 0) goto L26
            goto L20
        L1c:
            br.com.xpinc.global.customeradditionalquestions.components.model.FormVO r2 = r11.vo
            if (r2 == 0) goto L26
        L20:
            boolean r2 = r2.isRequired()
            if (r2 != 0) goto L4c
        L26:
            java.lang.Object[] r6 = new java.lang.Object[r3]
            r6[r0] = r11
            int r10 = io.ktor.client.request.BuildersKt.IsEnabledMessage()
            int r9 = io.ktor.client.request.BuildersKt.IsEnabledMessage()
            int r5 = io.ktor.client.request.BuildersKt.IsEnabledMessage()
            int r8 = io.ktor.client.request.BuildersKt.IsEnabledMessage()
            r7 = 1694345964(0x64fdaaec, float:3.743474E22)
            r4 = -1694345960(0xffffffff9b025518, float:-1.0780843E-22)
            java.lang.Object r2 = IsEnabledMessageCompanion(r4, r5, r6, r7, r8, r9, r10)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L5b
        L4c:
            boolean r11 = r11.answerIsValid
            if (r11 != 0) goto L5b
            int r11 = br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessage
            int r11 = r11 + 125
            int r0 = r11 % 128
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessageCompanion = r0
            int r11 = r11 % r1
            r0 = r3
            goto L64
        L5b:
            int r11 = br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessageCompanion
            int r11 = r11 + 99
            int r2 = r11 % 128
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessage = r2
            int r11 = r11 % r1
        L64:
            int r11 = br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessageCompanion
            int r11 = r11 + 85
            int r2 = r11 % 128
            br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.IsEnabledMessage = r2
            int r11 = r11 % r1
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r0)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView.ColorUtils(java.lang.Object[]):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/components/QuestionsDynamicFormView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final View FlutterError(FormVO.FormTextFieldVO p0) {
        int i = 2 % 2;
        ViewQuestionsDynamicFormEditTextBinding viewQuestionsDynamicFormEditTextBindingIsEnabledMessage = ViewQuestionsDynamicFormEditTextBinding.IsEnabledMessage(LayoutInflater.from(getContext()), this.ColorUtilsCompanion.FlutterError);
        viewQuestionsDynamicFormEditTextBindingIsEnabledMessage.IsEnabledMessage.setHint(p0.getHint());
        SomaEditText somaEditText = viewQuestionsDynamicFormEditTextBindingIsEnabledMessage.FlutterError;
        somaEditText.setText(WakelockPlusApiCompanion());
        Intrinsics.checkNotNull(somaEditText);
        somaEditText.addTextChangedListener(new TextWatcher() { // from class: br.com.xpinc.global.customeradditionalquestions.components.QuestionsDynamicFormView$createTextFieldView$lambda$13$lambda$11$$inlined$doAfterTextChanged$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable p02) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 27;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                QuestionsDynamicFormView.FlutterError(this.IsEnabledMessage);
                QuestionsDynamicFormView.FlutterError(this.IsEnabledMessage, String.valueOf(p02));
                int i5 = ColorUtilsCompanion + 69;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence p02, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 103;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence p02, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 3;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 81 / 0;
                }
            }
        });
        IsEnabledMessageCompanion(-2010963060, BuildersKt.IsEnabledMessage(), new Object[]{somaEditText, p0.getType()}, 2010963062, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
        View root = viewQuestionsDynamicFormEditTextBindingIsEnabledMessage.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        int i2 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        marginLayoutParams.bottomMargin = (int) ContextExtensionKt.ColorUtils(context, R.attr.IsEnabledMessageCompanion);
        root.setLayoutParams(marginLayoutParams);
        Intrinsics.checkNotNullExpressionValue(viewQuestionsDynamicFormEditTextBindingIsEnabledMessage, "");
        View root2 = viewQuestionsDynamicFormEditTextBindingIsEnabledMessage.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "");
        int i4 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return root2;
        }
        throw null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        QuestionsDynamicFormView questionsDynamicFormView = (QuestionsDynamicFormView) objArr[0];
        FormOptionVO formOptionVO = (FormOptionVO) objArr[1];
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(1575168213, BuildersKt.IsEnabledMessage(), new Object[]{questionsDynamicFormView, formOptionVO, view}, -1575168212, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
            obj.hashCode();
            throw null;
        }
        IsEnabledMessageCompanion(1575168213, BuildersKt.IsEnabledMessage(), new Object[]{questionsDynamicFormView, formOptionVO, view}, -1575168212, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
        int i3 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 96 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        QuestionsDynamicFormView questionsDynamicFormView = (QuestionsDynamicFormView) objArr[0];
        FormOptionVO formOptionVO = (FormOptionVO) objArr[1];
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                FlutterError(questionsDynamicFormView, formOptionVO);
                Callback.onClick_exit();
                return null;
            }
            FlutterError(questionsDynamicFormView, formOptionVO);
            Callback.onClick_exit();
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setAnswers(List<Pair<String, String>> list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.answers = list;
        int i4 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setAnswered(Function3<? super List<Pair<String, String>>, ? super String, ? super String, Unit> function3) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function3, "");
        this.answered = function3;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setAnswerIsValid(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.answerIsValid = z;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 91;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final boolean IsEnabledMessage() {
        return ((Boolean) IsEnabledMessageCompanion(-1565071070, BuildersKt.IsEnabledMessage(), new Object[]{this}, 1565071070, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage())).booleanValue();
    }

    public final FormVO getVo() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 45;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        FormVO formVO = this.vo;
        int i5 = i2 + 75;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 35 / 0;
        }
        return formVO;
    }

    public final ErrorType getError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 83;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ErrorType errorType = this.error;
        int i4 = i2 + 83;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 32 / 0;
        }
        return errorType;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 65;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        View view = this.currentView;
        int i4 = i2 + 33;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return view;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        StateComponent.State state = this.currentState;
        int i5 = i3 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return state;
    }

    public final List<Pair<String, String>> getAnswers() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 61;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<Pair<String, String>> list = this.answers;
        int i5 = i2 + 33;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final Function3<List<Pair<String, String>>, String, String, Unit> getAnswered() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Function3 function3 = this.answered;
        int i5 = i3 + 83;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return function3;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getAnswerIsValid() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.answerIsValid;
        int i5 = i3 + 11;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    private final boolean ToggleMessage(String p0) {
        return ((Boolean) IsEnabledMessageCompanion(-2019029345, BuildersKt.IsEnabledMessage(), new Object[]{this, p0}, 2019029348, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage())).booleanValue();
    }

    private static void IsEnabledMessage(EditText editText, TypeField typeField) {
        IsEnabledMessageCompanion(-2010963060, BuildersKt.IsEnabledMessage(), new Object[]{editText, typeField}, 2010963062, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
    }

    private final boolean ColorUtilsCompanion() {
        return ((Boolean) IsEnabledMessageCompanion(-1694345960, BuildersKt.IsEnabledMessage(), new Object[]{this}, 1694345964, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage())).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QuestionsDynamicFormView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QuestionsDynamicFormView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = ColorUtilsCompanion + 121;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(List list, String str, String str2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(list, str, str2);
        int i4 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        private static int ColorUtils = 1;
        private static int FlutterError;

        static {
            int[] iArr = new int[TypeField.values().length];
            try {
                iArr[TypeField.CURRENCY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TypeField.CPF.ordinal()] = 2;
                int i = FlutterError + 55;
                ColorUtils = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TypeField.CNPJ.ordinal()] = 3;
                int i4 = ColorUtils + 67;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TypeField.TEXT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ErrorType.values().length];
            try {
                iArr2[ErrorType.REQUIRED.ordinal()] = 1;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int i7 = ColorUtils + 33;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                throw null;
            }
        }
    }

    public static /* synthetic */ void FlutterError(QuestionsDynamicFormView questionsDynamicFormView, RadioGroup radioGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils(questionsDynamicFormView, radioGroup, i);
        int i5 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ boolean ColorUtils(FormVO formVO, String str, Pair pair) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(formVO, str, pair);
        int i4 = IsEnabledMessageCompanion + 113;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 31 / 0;
        }
        return zIsEnabledMessageCompanion;
    }
}
