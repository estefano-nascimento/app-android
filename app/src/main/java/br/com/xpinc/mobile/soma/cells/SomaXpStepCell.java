package br.com.xpinc.mobile.soma.cells;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.base.Style;
import br.com.xpinc.mobile.soma.base.StyleTextExtensionKt;
import br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpCellStepBinding;
import br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpCellStepSkeletonBinding;
import br.com.xpinc.mobile.soma.cells.model.StepActionVO;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(level = DeprecationLevel.WARNING, message = "Use the new soma component SomaStep", replaceWith = @ReplaceWith(expression = "<SomaStep />", imports = {"implementation(br.com.xpinc.soma:components:stepper:{SOMA_VERSION})", "import com.xpinc.soma.stepper.somastepper.SomaStep"}))
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000eJ\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u0016\u0010\u001aR\u0016\u0010\r\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u001cR\u0016\u0010\u0018\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u001eR\"\u0010\u001f\u001a\u00020\u00198\u0017@\u0017X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010\u001aR*\u0010&\u001a\u00020$2\u0006\u0010%\u001a\u00020$8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R.\u0010-\u001a\u0004\u0018\u00010,2\b\u0010%\u001a\u0004\u0018\u00010,8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R.\u00103\u001a\u0004\u0018\u00010,2\b\u0010%\u001a\u0004\u0018\u00010,8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010.\u001a\u0004\b4\u00100\"\u0004\b5\u00102R.\u00106\u001a\u0004\u0018\u00010,2\b\u0010%\u001a\u0004\u0018\u00010,8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b6\u0010.\u001a\u0004\b7\u00100\"\u0004\b8\u00102R.\u00109\u001a\u0004\u0018\u00010,2\b\u0010%\u001a\u0004\u0018\u00010,8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010.\u001a\u0004\b:\u00100\"\u0004\b;\u00102R.\u0010<\u001a\u0004\u0018\u00010,2\b\u0010%\u001a\u0004\u0018\u00010,8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010.\u001a\u0004\b=\u00100\"\u0004\b>\u00102R*\u0010?\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR*\u0010E\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bE\u0010@\u001a\u0004\bF\u0010B\"\u0004\bG\u0010DR*\u0010H\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010@\u001a\u0004\bI\u0010B\"\u0004\bJ\u0010DR*\u0010K\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bK\u0010@\u001a\u0004\bL\u0010B\"\u0004\bM\u0010DR*\u0010N\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bN\u0010@\u001a\u0004\bO\u0010B\"\u0004\bP\u0010DR*\u0010Q\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bQ\u0010@\u001a\u0004\bR\u0010B\"\u0004\bS\u0010DR*\u0010U\u001a\u00020T2\u0006\u0010%\u001a\u00020T8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR*\u0010[\u001a\u00020T2\u0006\u0010%\u001a\u00020T8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b[\u0010V\u001a\u0004\b\\\u0010X\"\u0004\b]\u0010ZR*\u0010^\u001a\u00020T2\u0006\u0010%\u001a\u00020T8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b^\u0010V\u001a\u0004\b_\u0010X\"\u0004\b`\u0010ZR*\u0010a\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\ba\u0010@\u001a\u0004\bb\u0010B\"\u0004\bc\u0010DR*\u0010d\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bd\u0010@\u001a\u0004\be\u0010B\"\u0004\bf\u0010DR.\u0010g\u001a\u0004\u0018\u00010\u00152\b\u0010%\u001a\u0004\u0018\u00010\u00158\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010\u0017"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/SomaXpStepCell;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessageCompanion", "()V", "onAttachedToWindow", "ColorUtilsCompanion", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "Lbr/com/xpinc/mobile/soma/cells/model/StepActionVO;", "FlutterError", "(Lbr/com/xpinc/mobile/soma/cells/model/StepActionVO;)V", "IsEnabledMessage", "Landroid/view/View;", "(Landroid/view/View;)V", "Lbr/com/xpinc/mobile/soma/cells/databinding/ViewSomaXpCellStepBinding;", "Lbr/com/xpinc/mobile/soma/cells/databinding/ViewSomaXpCellStepBinding;", "Lbr/com/xpinc/mobile/soma/cells/databinding/ViewSomaXpCellStepSkeletonBinding;", "Lbr/com/xpinc/mobile/soma/cells/databinding/ViewSomaXpCellStepSkeletonBinding;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "titleContentDescription", "getTitleContentDescription", "setTitleContentDescription", "stepDate", "getStepDate", "setStepDate", "description", "getDescription", "setDescription", "spannableDescription", "getSpannableDescription", "setSpannableDescription", "icon", "I", "getIcon", "()I", "setIcon", "(I)V", "iconColor", "getIconColor", "setIconColor", "titleColor", "getTitleColor", "setTitleColor", "stepDateColor", "getStepDateColor", "setStepDateColor", "descriptionColor", "getDescriptionColor", "setDescriptionColor", "stepColor", "getStepColor", "setStepColor", "", "hasPreviousStep", "Z", "getHasPreviousStep", "()Z", "setHasPreviousStep", "(Z)V", "hasNextStep", "getHasNextStep", "setHasNextStep", "hasDivider", "getHasDivider", "setHasDivider", "nextStepColor", "getNextStepColor", "setNextStepColor", "previousStepColor", "getPreviousStepColor", "setPreviousStepColor", "action", "Lbr/com/xpinc/mobile/soma/cells/model/StepActionVO;", "getAction", "()Lbr/com/xpinc/mobile/soma/cells/model/StepActionVO;", "setAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpStepCell extends ConstraintLayout implements StateComponent {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ViewSomaXpCellStepSkeletonBinding IsEnabledMessage;
    private ViewSomaXpCellStepBinding IsEnabledMessageCompanion;
    private StepActionVO action;
    private StateComponent.State currentState;
    private View currentView;
    private String description;
    private int descriptionColor;
    private boolean hasDivider;
    private boolean hasNextStep;
    private boolean hasPreviousStep;
    private int icon;
    private int iconColor;
    private int nextStepColor;
    private int previousStepColor;
    private String spannableDescription;
    private int stepColor;
    private String stepDate;
    private int stepDateColor;
    private String title;
    private int titleColor;
    private String titleContentDescription;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpStepCell(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = ColorUtilsCompanion + 83;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            attributeSet = null;
        }
        i = (i3 & 4) != 0 ? 0 : i;
        if ((i3 & 8) != 0) {
            int i7 = ColorUtilsCompanion + 123;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            i2 = 0;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpStepCell(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArray;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewSomaXpCellStepBinding viewSomaXpCellStepBindingIsEnabledMessage = ViewSomaXpCellStepBinding.IsEnabledMessage(LayoutInflater.from(context), this);
        this.IsEnabledMessageCompanion = viewSomaXpCellStepBindingIsEnabledMessage;
        TypedArray typedArray2 = null;
        if (viewSomaXpCellStepBindingIsEnabledMessage == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpCellStepBindingIsEnabledMessage = null;
        }
        ConstraintLayout constraintLayoutColorUtilsCompanion = viewSomaXpCellStepBindingIsEnabledMessage.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        this.currentView = constraintLayoutColorUtilsCompanion;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        setCurrentState(StateComponent.State.ColorUtilsCompanion);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.IResultReceiver2StubProxy, i2, 0);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ActivityViewModelLazyKtviewModels3);
        if (string != null) {
            int i3 = ColorUtilsCompanion + 85;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                setTitle(string);
                throw null;
            }
            setTitle(string);
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.ActivityViewModelLazyKtviewModels4);
        if (string2 != null) {
            setTitleContentDescription(string2);
        }
        setStepDate(typedArrayObtainStyledAttributes.getString(R.styleable.ActivityViewModelLazyKtviewModelsfactoryPromise2));
        String string3 = typedArrayObtainStyledAttributes.getString(R.styleable.IResultReceiver2Default);
        if (string3 != null) {
            setDescription(string3);
            int i4 = ColorUtilsCompanion + 23;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 2;
            }
        }
        String string4 = typedArrayObtainStyledAttributes.getString(R.styleable.IResultReceiver2_Parcel);
        if (string4 != null) {
            setAction(new StepActionVO.LinkTextAction(string4, null, 2, null));
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ResultReceiverMyRunnable, 0);
        if (resourceId != 0) {
            int i6 = ColorUtils + 77;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            typedArray = typedArrayObtainStyledAttributes;
        } else {
            typedArray = null;
        }
        if (typedArray != null) {
            int i8 = ColorUtils + 113;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                setIcon(resourceId);
                typedArray2.hashCode();
                throw null;
            }
            setIcon(resourceId);
        }
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.ResultReceiver1, 0);
        if (color != 0) {
            int i9 = ColorUtils + 117;
            ColorUtilsCompanion = i9 % 128;
            if (i9 % 2 == 0) {
                typedArray2.hashCode();
                throw null;
            }
            int i10 = 2 % 2;
            typedArray2 = typedArrayObtainStyledAttributes;
        }
        if (typedArray2 != null) {
            setStepColor(color);
        }
        setIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ResultReceiverMyResultReceiver, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.WakelockPlusApiCompanionExternalSyntheticLambda1)));
        setTitleColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityViewModelLazyKtviewModelsfactoryPromise1, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.WakelockPlusApi)));
        setStepDateColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityViewModelLazyKtviewModels2, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ToggleMessage)));
        setDescriptionColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityViewModelLazyKtviewModels1, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ToggleMessage)));
        setHasDivider(typedArrayObtainStyledAttributes.getBoolean(R.styleable.ActivityViewModelLazyKt, true));
        typedArrayObtainStyledAttributes.recycle();
        this.hasDivider = true;
    }

    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        IsEnabledMessageCompanion();
        int i4 = ColorUtils + 41;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding = null;
        ViewSomaXpCellStepSkeletonBinding viewSomaXpCellStepSkeletonBinding = null;
        if (getCurrentState() != StateComponent.State.WakelockPlusApi) {
            removeAllViews();
            ViewSomaXpCellStepBinding viewSomaXpCellStepBindingIsEnabledMessage = ViewSomaXpCellStepBinding.IsEnabledMessage(LayoutInflater.from(getContext()), this);
            this.IsEnabledMessageCompanion = viewSomaXpCellStepBindingIsEnabledMessage;
            if (viewSomaXpCellStepBindingIsEnabledMessage == null) {
                int i2 = ColorUtils + 107;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                viewSomaXpCellStepBinding = viewSomaXpCellStepBindingIsEnabledMessage;
            }
            setCurrentView(viewSomaXpCellStepBinding.ColorUtilsCompanion());
            ColorUtilsCompanion();
            return;
        }
        int i3 = ColorUtils + 47;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        removeAllViews();
        ViewSomaXpCellStepSkeletonBinding viewSomaXpCellStepSkeletonBindingColorUtils = ViewSomaXpCellStepSkeletonBinding.ColorUtils(LayoutInflater.from(getContext()), this);
        this.IsEnabledMessage = viewSomaXpCellStepSkeletonBindingColorUtils;
        if (viewSomaXpCellStepSkeletonBindingColorUtils == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpCellStepSkeletonBindingColorUtils = null;
        }
        setCurrentView(viewSomaXpCellStepSkeletonBindingColorUtils.IsEnabledMessageCompanion());
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ToggleMessageCompanion), PorterDuff.Mode.SRC_IN);
        ViewSomaXpCellStepSkeletonBinding viewSomaXpCellStepSkeletonBinding2 = this.IsEnabledMessage;
        if (viewSomaXpCellStepSkeletonBinding2 == null) {
            int i5 = ColorUtils + 109;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewSomaXpCellStepBinding.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpCellStepSkeletonBinding2 = null;
        }
        PorterDuffColorFilter porterDuffColorFilter2 = porterDuffColorFilter;
        viewSomaXpCellStepSkeletonBinding2.IsEnabledMessage.getBackground().setColorFilter(porterDuffColorFilter2);
        ViewSomaXpCellStepSkeletonBinding viewSomaXpCellStepSkeletonBinding3 = this.IsEnabledMessage;
        if (viewSomaXpCellStepSkeletonBinding3 == null) {
            int i6 = ColorUtils + 59;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpCellStepSkeletonBinding3 = null;
        }
        viewSomaXpCellStepSkeletonBinding3.ColorUtils.getBackground().setColorFilter(porterDuffColorFilter2);
        ViewSomaXpCellStepSkeletonBinding viewSomaXpCellStepSkeletonBinding4 = this.IsEnabledMessage;
        if (viewSomaXpCellStepSkeletonBinding4 == null) {
            int i8 = ColorUtilsCompanion + 109;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            viewSomaXpCellStepSkeletonBinding = viewSomaXpCellStepSkeletonBinding4;
        }
        viewSomaXpCellStepSkeletonBinding.FlutterError.getBackground().setColorFilter(porterDuffColorFilter2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            super.onAttachedToWindow();
            FlutterError();
            IsEnabledMessage();
            int i3 = ColorUtilsCompanion + 125;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        super.onAttachedToWindow();
        FlutterError();
        IsEnabledMessage();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b A[PHI: r1
      0x001b: PHI (r1v5 java.lang.String) = (r1v4 java.lang.String), (r1v8 java.lang.String) binds: [B:8:0x0019, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cells.SomaXpStepCell.ColorUtilsCompanion
            int r1 = r1 + 57
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cells.SomaXpStepCell.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L17
            java.lang.String r1 = r4.title
            r2 = 54
            int r2 = r2 / 0
            if (r1 == 0) goto L1e
            goto L1b
        L17:
            java.lang.String r1 = r4.title
            if (r1 == 0) goto L1e
        L1b:
            r4.setTitle(r1)
        L1e:
            java.lang.String r1 = r4.titleContentDescription
            if (r1 == 0) goto L2e
            int r2 = br.com.xpinc.mobile.soma.cells.SomaXpStepCell.ColorUtils
            int r2 = r2 + 5
            int r3 = r2 % 128
            br.com.xpinc.mobile.soma.cells.SomaXpStepCell.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            r4.setTitleContentDescription(r1)
        L2e:
            java.lang.String r1 = r4.stepDate
            if (r1 == 0) goto L3e
            int r2 = br.com.xpinc.mobile.soma.cells.SomaXpStepCell.ColorUtilsCompanion
            int r2 = r2 + 11
            int r3 = r2 % 128
            br.com.xpinc.mobile.soma.cells.SomaXpStepCell.ColorUtils = r3
            int r2 = r2 % r0
            r4.setStepDate(r1)
        L3e:
            java.lang.String r0 = r4.description
            if (r0 == 0) goto L45
            r4.setDescription(r0)
        L45:
            br.com.xpinc.mobile.soma.cells.model.StepActionVO r0 = r4.action
            if (r0 == 0) goto L4c
            r4.setAction(r0)
        L4c:
            int r0 = r4.icon
            r4.setIcon(r0)
            int r0 = r4.iconColor
            r4.setIconColor(r0)
            int r0 = r4.titleColor
            r4.setTitleColor(r0)
            int r0 = r4.stepDateColor
            r4.setStepDateColor(r0)
            int r0 = r4.descriptionColor
            r4.setDescriptionColor(r0)
            int r0 = r4.stepColor
            r4.setStepColor(r0)
            boolean r0 = r4.hasPreviousStep
            r4.setHasPreviousStep(r0)
            boolean r0 = r4.hasNextStep
            r4.setHasNextStep(r0)
            int r0 = r4.nextStepColor
            r4.setNextStepColor(r0)
            boolean r0 = r4.hasDivider
            r4.setHasDivider(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cells.SomaXpStepCell.ColorUtilsCompanion():void");
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding = null;
        if (i2 % 2 == 0) {
            this.title = str;
            viewSomaXpCellStepBinding.hashCode();
            throw null;
        }
        this.title = str;
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding2 = this.IsEnabledMessageCompanion;
        if (viewSomaXpCellStepBinding2 == null) {
            int i4 = i3 + 31;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpCellStepBinding2 = null;
        }
        viewSomaXpCellStepBinding2.ArtificialStackFrames.setText(str);
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding3 = this.IsEnabledMessageCompanion;
        if (viewSomaXpCellStepBinding3 == null) {
            int i6 = ColorUtilsCompanion + 23;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i8 = ColorUtils + 113;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
        } else {
            viewSomaXpCellStepBinding = viewSomaXpCellStepBinding3;
        }
        SomaTextView somaTextView = viewSomaXpCellStepBinding.ArtificialStackFrames;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        FlutterError(somaTextView);
    }

    public final void setTitleContentDescription(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 47;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.titleContentDescription = str;
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding = this.IsEnabledMessageCompanion;
        if (viewSomaXpCellStepBinding == null) {
            int i5 = i2 + 77;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i7 = ColorUtilsCompanion + 87;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            viewSomaXpCellStepBinding = null;
        }
        viewSomaXpCellStepBinding.ArtificialStackFrames.setContentDescription(str);
    }

    public final void setDescription(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding = null;
        if (i2 % 2 == 0) {
            this.description = str;
            viewSomaXpCellStepBinding.hashCode();
            throw null;
        }
        this.description = str;
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding2 = this.IsEnabledMessageCompanion;
        if (viewSomaXpCellStepBinding2 == null) {
            int i4 = i3 + 35;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 != 0) {
                viewSomaXpCellStepBinding.hashCode();
                throw null;
            }
        } else {
            viewSomaXpCellStepBinding = viewSomaXpCellStepBinding2;
        }
        viewSomaXpCellStepBinding.ColorUtils.setText(str);
    }

    public final void setSpannableDescription(String str) {
        int i = 2 % 2;
        if (str != null) {
            int i2 = ColorUtils + 51;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            this.spannableDescription = str;
            ViewSomaXpCellStepBinding viewSomaXpCellStepBinding = this.IsEnabledMessageCompanion;
            if (viewSomaXpCellStepBinding == null) {
                int i5 = i3 + 23;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i7 = ColorUtilsCompanion + 83;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                viewSomaXpCellStepBinding = null;
            }
            viewSomaXpCellStepBinding.ColorUtils.setText(StyleTextExtensionKt.IsEnabledMessage(str, new Style[0]));
        }
    }

    public final void setIcon(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 29;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.icon = i;
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding = this.IsEnabledMessageCompanion;
        if (viewSomaXpCellStepBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpCellStepBinding = null;
        }
        viewSomaXpCellStepBinding.ToggleMessage.setImageResource(i);
        int i5 = ColorUtils + 109;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setIconColor(int i) {
        int i2 = 2 % 2;
        this.iconColor = i;
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding = this.IsEnabledMessageCompanion;
        if (viewSomaXpCellStepBinding == null) {
            int i3 = ColorUtilsCompanion + 7;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            Object obj = null;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i4 != 0) {
                obj.hashCode();
                throw null;
            }
            viewSomaXpCellStepBinding = null;
        }
        viewSomaXpCellStepBinding.ToggleMessage.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        int i5 = ColorUtilsCompanion + 101;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 49 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setTitleColor(int r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cells.SomaXpStepCell.ColorUtilsCompanion
            int r1 = r1 + 5
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cells.SomaXpStepCell.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L18
            r3.titleColor = r4
            br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpCellStepBinding r1 = r3.IsEnabledMessageCompanion
            r2 = 1
            int r2 = r2 / 0
            if (r1 != 0) goto L2d
            goto L1e
        L18:
            r3.titleColor = r4
            br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpCellStepBinding r1 = r3.IsEnabledMessageCompanion
            if (r1 != 0) goto L2d
        L1e:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            int r1 = br.com.xpinc.mobile.soma.cells.SomaXpStepCell.ColorUtils
            int r1 = r1 + 103
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cells.SomaXpStepCell.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r1 = 0
        L2d:
            com.xpinc.soma.typography.SomaTextView r0 = r1.ArtificialStackFrames
            r0.setTextColor(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cells.SomaXpStepCell.setTitleColor(int):void");
    }

    public final void setStepDateColor(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 19;
        ColorUtils = i4 % 128;
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding = null;
        if (i4 % 2 != 0) {
            this.stepDateColor = i;
            throw null;
        }
        this.stepDateColor = i;
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding2 = this.IsEnabledMessageCompanion;
        if (viewSomaXpCellStepBinding2 == null) {
            int i5 = i3 + 25;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i7 = ColorUtilsCompanion + 97;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        } else {
            viewSomaXpCellStepBinding = viewSomaXpCellStepBinding2;
        }
        viewSomaXpCellStepBinding.IsEnabledMessageCompanion.setTextColor(i);
    }

    public final void setDescriptionColor(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 71;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        this.descriptionColor = i;
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding = this.IsEnabledMessageCompanion;
        if (viewSomaXpCellStepBinding == null) {
            int i6 = i3 + 19;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i7 != 0) {
                int i8 = 88 / 0;
            }
            viewSomaXpCellStepBinding = null;
        }
        viewSomaXpCellStepBinding.ColorUtils.setTextColor(i);
    }

    public final void setStepColor(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 69;
        ColorUtilsCompanion = i3 % 128;
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding = null;
        if (i3 % 2 == 0) {
            this.stepColor = i;
            throw null;
        }
        this.stepColor = i;
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding2 = this.IsEnabledMessageCompanion;
        if (viewSomaXpCellStepBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ColorUtils + 97;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            viewSomaXpCellStepBinding = viewSomaXpCellStepBinding2;
        }
        viewSomaXpCellStepBinding.WakelockPlusApiCompanion.getBackground().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
    }

    public final void setNextStepColor(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 103;
        ColorUtilsCompanion = i3 % 128;
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding = null;
        if (i3 % 2 == 0) {
            this.nextStepColor = i;
            viewSomaXpCellStepBinding.hashCode();
            throw null;
        }
        this.nextStepColor = i;
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding2 = this.IsEnabledMessageCompanion;
        if (viewSomaXpCellStepBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            viewSomaXpCellStepBinding = viewSomaXpCellStepBinding2;
        }
        viewSomaXpCellStepBinding.Messages_gKt.getBackground().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        int i4 = ColorUtils + 31;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 30 / 0;
        }
    }

    public final void setPreviousStepColor(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 49;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.previousStepColor = i;
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding = this.IsEnabledMessageCompanion;
        if (viewSomaXpCellStepBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpCellStepBinding = null;
        }
        viewSomaXpCellStepBinding.WakelockPlusApi.getBackground().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        int i5 = ColorUtils + 27;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setAction(StepActionVO stepActionVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.action = stepActionVO;
            FlutterError(stepActionVO);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.action = stepActionVO;
        FlutterError(stepActionVO);
        int i3 = ColorUtils + 73;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener listener) {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.setOnClickListener(listener);
        if (listener != null) {
            int i4 = ColorUtilsCompanion + 93;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 77 / 0;
                if (this.action != null) {
                    return;
                }
            } else if (this.action != null) {
                return;
            }
            setAction(new StepActionVO.ArrowAction());
        }
    }

    private final void FlutterError(StepActionVO p0) {
        String action;
        int i = 2 % 2;
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding = null;
        if (p0 instanceof StepActionVO.LinkTextAction) {
            ViewSomaXpCellStepBinding viewSomaXpCellStepBinding2 = this.IsEnabledMessageCompanion;
            if (viewSomaXpCellStepBinding2 == null) {
                int i2 = ColorUtils + 59;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    viewSomaXpCellStepBinding.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewSomaXpCellStepBinding2 = null;
            }
            LinkText linkText = viewSomaXpCellStepBinding2.FlutterError;
            StepActionVO.LinkTextAction linkTextAction = (StepActionVO.LinkTextAction) p0;
            Integer actionRes = linkTextAction.getActionRes();
            if (actionRes == null || (action = getContext().getString(actionRes.intValue())) == null) {
                action = linkTextAction.getAction();
            }
            linkText.setText(action);
            ViewSomaXpCellStepBinding viewSomaXpCellStepBinding3 = this.IsEnabledMessageCompanion;
            if (viewSomaXpCellStepBinding3 == null) {
                int i3 = ColorUtils + 19;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i4 = 82 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
            } else {
                viewSomaXpCellStepBinding = viewSomaXpCellStepBinding3;
            }
            LinkText linkText2 = viewSomaXpCellStepBinding.FlutterError;
            Intrinsics.checkNotNullExpressionValue(linkText2, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{linkText2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            return;
        }
        if (p0 instanceof StepActionVO.ArrowAction) {
            ViewSomaXpCellStepBinding viewSomaXpCellStepBinding4 = this.IsEnabledMessageCompanion;
            if (viewSomaXpCellStepBinding4 == null) {
                int i5 = ColorUtils + 107;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                viewSomaXpCellStepBinding = viewSomaXpCellStepBinding4;
            }
            ImageView imageView = viewSomaXpCellStepBinding.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(imageView, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{imageView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            int i7 = ColorUtils + 101;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        ColorUtils = i2 % 128;
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding = null;
        if (i2 % 2 != 0) {
            viewSomaXpCellStepBinding.hashCode();
            throw null;
        }
        if (this.description != null) {
            ConstraintSet constraintSet = new ConstraintSet();
            ViewSomaXpCellStepBinding viewSomaXpCellStepBinding2 = this.IsEnabledMessageCompanion;
            if (viewSomaXpCellStepBinding2 == null) {
                int i3 = ColorUtilsCompanion + 113;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewSomaXpCellStepBinding2 = null;
            }
            constraintSet.ColorUtils(viewSomaXpCellStepBinding2.ToggleMessageCompanion);
            ViewSomaXpCellStepBinding viewSomaXpCellStepBinding3 = this.IsEnabledMessageCompanion;
            if (viewSomaXpCellStepBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewSomaXpCellStepBinding3 = null;
            }
            constraintSet.IsEnabledMessageCompanion(viewSomaXpCellStepBinding3.ArtificialStackFrames.getId(), 4);
            ViewSomaXpCellStepBinding viewSomaXpCellStepBinding4 = this.IsEnabledMessageCompanion;
            if (viewSomaXpCellStepBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i5 = ColorUtilsCompanion + 97;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            } else {
                viewSomaXpCellStepBinding = viewSomaXpCellStepBinding4;
            }
            constraintSet.IsEnabledMessageCompanion(viewSomaXpCellStepBinding.ToggleMessageCompanion);
        }
    }

    private static void FlutterError(View p0) {
        int i = 2 % 2;
        ViewCompat.ColorUtils(p0, new AccessibilityDelegateCompat() { // from class: br.com.xpinc.mobile.soma.cells.SomaXpStepCell$setHeading$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View p02, AccessibilityNodeInfoCompat p1) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 21;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                Intrinsics.checkNotNullParameter(p1, "");
                super.onInitializeAccessibilityNodeInfo(p02, p1);
                p1.WakelockPlusApiCompanioncodec2(true);
                int i5 = IsEnabledMessage + 119;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setStepDate(String str) {
        int i = 2 % 2;
        this.stepDate = str;
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding = this.IsEnabledMessageCompanion;
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding2 = null;
        if (viewSomaXpCellStepBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpCellStepBinding = null;
        }
        viewSomaXpCellStepBinding.IsEnabledMessageCompanion.setText(str);
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding3 = this.IsEnabledMessageCompanion;
        int i2 = 0;
        if (viewSomaXpCellStepBinding3 == null) {
            int i3 = ColorUtilsCompanion + 107;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i4 = 98 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
        } else {
            viewSomaXpCellStepBinding2 = viewSomaXpCellStepBinding3;
        }
        SomaTextView somaTextView = viewSomaXpCellStepBinding2.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        SomaTextView somaTextView2 = somaTextView;
        if (str == null) {
            int i5 = ColorUtils + 87;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 5 % 3;
            }
            i2 = 8;
        }
        somaTextView2.setVisibility(i2);
    }

    public final void setHasPreviousStep(boolean z) {
        int i = 2 % 2;
        this.hasPreviousStep = z;
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding = this.IsEnabledMessageCompanion;
        if (viewSomaXpCellStepBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpCellStepBinding = null;
        }
        View view = viewSomaXpCellStepBinding.WakelockPlusApi;
        Intrinsics.checkNotNullExpressionValue(view, "");
        int i2 = 1;
        if (!(!z)) {
            int i3 = ColorUtilsCompanion + 93;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                i2 = 0;
            }
        } else {
            int i4 = ColorUtilsCompanion + 63;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            i2 = 8;
        }
        view.setVisibility(i2);
    }

    public final void setHasNextStep(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.hasNextStep = z;
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding = this.IsEnabledMessageCompanion;
        int i5 = 0;
        if (viewSomaXpCellStepBinding == null) {
            int i6 = i2 + 75;
            ColorUtils = i6 % 128;
            viewSomaXpCellStepBinding = null;
            if (i6 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i7 = 42 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
        }
        View view = viewSomaXpCellStepBinding.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(view, "");
        if (z) {
            int i8 = ColorUtilsCompanion + 75;
            ColorUtils = i8 % 128;
            if (i8 % 2 != 0) {
                i5 = 1;
            }
        } else {
            i5 = 8;
        }
        view.setVisibility(i5);
        int i9 = ColorUtils + 81;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
    }

    public final void setHasDivider(boolean z) {
        int i = 2 % 2;
        this.hasDivider = z;
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding = this.IsEnabledMessageCompanion;
        int i2 = 0;
        if (viewSomaXpCellStepBinding == null) {
            int i3 = ColorUtils + 101;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i4 = 37 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            viewSomaXpCellStepBinding = null;
        }
        View view = viewSomaXpCellStepBinding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(view, "");
        if (z) {
            int i5 = ColorUtilsCompanion + 89;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                i2 = 1;
            }
        } else {
            i2 = 8;
        }
        view.setVisibility(i2);
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (!this.hasNextStep || this.description == null) {
            return;
        }
        ViewSomaXpCellStepBinding viewSomaXpCellStepBinding = this.IsEnabledMessageCompanion;
        if (viewSomaXpCellStepBinding == null) {
            int i5 = i2 + 9;
            ColorUtils = i5 % 128;
            viewSomaXpCellStepBinding = null;
            if (i5 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = ColorUtils + 13;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        ConstraintLayout constraintLayout = viewSomaXpCellStepBinding.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        final ConstraintLayout constraintLayout2 = constraintLayout;
        Intrinsics.checkExpressionValueIsNotNull(OneShotPreDrawListener.ColorUtils(constraintLayout2, new Runnable() { // from class: br.com.xpinc.mobile.soma.cells.SomaXpStepCell$updateNextStepLineHeight$$inlined$doOnPreDraw$1
            private static int $ColorUtils = 1;
            private static int $IsEnabledMessage;

            @Override // java.lang.Runnable
            public final void run() {
                int i8 = 2 % 2;
                int i9 = $IsEnabledMessage + 83;
                $ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                View view = constraintLayout2;
                Context context = this.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                int iColorUtils = (int) ContextExtensionKt.ColorUtils(context, R.attr.WakelockPlusApiCompanioncodec2);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = view.getHeight() + iColorUtils;
                view.setLayoutParams(layoutParams);
                int i11 = $ColorUtils + 97;
                $IsEnabledMessage = i11 % 128;
                if (i11 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }), "");
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 53;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final String getTitleContentDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.titleContentDescription;
        int i5 = i2 + 31;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getTitleColor() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 109;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.titleColor;
        int i6 = i2 + 55;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 11 / 0;
        }
        return i5;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 == 0) {
            int i4 = 19 / 0;
        }
        return str;
    }

    public final int getStepDateColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 23;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this.stepDateColor;
        int i5 = i2 + 81;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public final String getStepDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.stepDate;
        }
        throw null;
    }

    public final int getStepColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.stepColor;
        }
        throw null;
    }

    public final String getSpannableDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.spannableDescription;
        int i5 = i2 + 117;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getPreviousStepColor() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 3;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 != 0) {
            i = this.previousStepColor;
            int i5 = 46 / 0;
        } else {
            i = this.previousStepColor;
        }
        int i6 = i4 + 111;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i;
        }
        throw null;
    }

    public final int getNextStepColor() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.nextStepColor;
        }
        throw null;
    }

    public final int getIconColor() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 1;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.iconColor;
        int i6 = i2 + 81;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.icon;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getHasPreviousStep() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.hasPreviousStep;
        int i5 = i2 + 23;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean getHasNextStep() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.hasNextStep;
        int i4 = i3 + 5;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 31 / 0;
        }
        return z;
    }

    public final boolean getHasDivider() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        boolean z = this.hasDivider;
        int i4 = i3 + 51;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final int getDescriptionColor() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.descriptionColor;
        int i5 = i3 + 43;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 61;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        View view = this.currentView;
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
        return view;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StateComponent.State state = this.currentState;
        if (i3 == 0) {
            int i4 = 44 / 0;
        }
        return state;
    }

    public final StepActionVO getAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StepActionVO stepActionVO = this.action;
        if (i3 == 0) {
            int i4 = 78 / 0;
        }
        return stepActionVO;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpStepCell(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpStepCell(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpStepCell(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
