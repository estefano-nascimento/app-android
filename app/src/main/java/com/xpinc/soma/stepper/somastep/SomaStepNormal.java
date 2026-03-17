package com.xpinc.soma.stepper.somastep;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.OneShotPreDrawListener;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.stepper.R;
import com.xpinc.soma.stepper.databinding.SomaStepNormalBinding;
import com.xpinc.soma.stepper.models.SomaStepAction;
import com.xpinc.soma.stepper.models.SomaStepDescription;
import com.xpinc.soma.stepper.models.SomaStepStatus;
import com.xpinc.soma.stepper.models.SomaStepVO;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0011\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018R.\u0010\u001b\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0014\u0010\u000f\u001a\u00020!8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010$\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0016\u0010%\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b$\u0010\u0014R\u0016\u0010&\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b&\u0010\u0014R\u0016\u0010'\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b'\u0010\u0014R\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b%\u0010\u0014"}, d2 = {"Lcom/xpinc/soma/stepper/somastep/SomaStepNormal;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "onAttachedToWindow", "()V", "Lcom/xpinc/soma/stepper/models/SomaStepStatus;", "IsEnabledMessage", "(Lcom/xpinc/soma/stepper/models/SomaStepStatus;)I", "ColorUtils", "Landroid/util/AttributeSet;", "FlutterError", "I", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "", "Z", "Lcom/xpinc/soma/stepper/models/SomaStepVO;", "value", "viewObject", "Lcom/xpinc/soma/stepper/models/SomaStepVO;", "getViewObject", "()Lcom/xpinc/soma/stepper/models/SomaStepVO;", "setViewObject", "(Lcom/xpinc/soma/stepper/models/SomaStepVO;)V", "Lcom/xpinc/soma/stepper/databinding/SomaStepNormalBinding;", "WakelockPlusApiCompanion", "Lcom/xpinc/soma/stepper/databinding/SomaStepNormalBinding;", "Messages_gKt", "WakelockPlusApi", "ToggleMessage", "ToggleMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaStepNormal extends ConstraintLayout {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AttributeSet FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int WakelockPlusApi;
    private int ToggleMessage;
    private int ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final SomaStepNormalBinding IsEnabledMessage;
    private SomaStepVO viewObject;

    public /* synthetic */ SomaStepNormal(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessageCompanion : i, (i3 & 8) != 0 ? R.style.IsEnabledMessage : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaStepNormal(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = attributeSet;
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessageCompanion = i2;
        this.ColorUtils = true;
        SomaStepNormalBinding somaStepNormalBindingIsEnabledMessage = SomaStepNormalBinding.IsEnabledMessage(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaStepNormalBindingIsEnabledMessage, "");
        this.IsEnabledMessage = somaStepNormalBindingIsEnabledMessage;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        super.onAttachedToWindow();
        SomaStepVO somaStepVO = this.viewObject;
        if ((somaStepVO != null ? somaStepVO.getPreviousStepStatus() : null) != null) {
            SomaStepVO somaStepVO2 = this.viewObject;
            if ((somaStepVO2 != null ? somaStepVO2.getDescription() : null) != null && this.ColorUtils) {
                final SomaStepNormal somaStepNormal = this;
                Intrinsics.checkExpressionValueIsNotNull(OneShotPreDrawListener.ColorUtils(somaStepNormal, new Runnable() { // from class: com.xpinc.soma.stepper.somastep.SomaStepNormal$updateNextStepLineHeight$$inlined$doOnPreDraw$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        View view = somaStepNormal;
                        int dimension = (int) this.getResources().getDimension(R.dimen.IsEnabledMessage);
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        layoutParams.height = view.getHeight() + dimension;
                        view.setLayoutParams(layoutParams);
                        this.ColorUtils = false;
                    }
                }), "");
            }
        }
        SomaStepVO somaStepVO3 = this.viewObject;
        if ((somaStepVO3 != null ? somaStepVO3.getDescription() : null) != null) {
            ConstraintSet constraintSet = new ConstraintSet();
            SomaStepNormal somaStepNormal2 = this;
            constraintSet.ColorUtils(somaStepNormal2);
            constraintSet.IsEnabledMessageCompanion(R.id.WakelockPlusApi, 4);
            constraintSet.IsEnabledMessageCompanion(somaStepNormal2);
        }
    }

    private final int IsEnabledMessage(SomaStepStatus p0) {
        if (p0 == null) {
            return 0;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
        if (i == 1) {
            return this.Messages_gKt;
        }
        if (i == 2) {
            return this.WakelockPlusApi;
        }
        if (i == 3) {
            return this.ToggleMessage;
        }
        if (i == 4) {
            return this.ToggleMessageCompanion;
        }
        if (i != 5) {
            return 0;
        }
        return this.WakelockPlusApiCompanion;
    }

    public static /* synthetic */ void ColorUtilsCompanion(SomaStepAction somaStepAction, SomaStepNormal somaStepNormal, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaStepNormal, "");
            Function1<SomaStepVO, Unit> listener = ((SomaStepAction.LinkTextAction) somaStepAction).getListener();
            if (listener != null) {
                listener.invoke(somaStepNormal.viewObject);
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public final void setViewObject(SomaStepVO somaStepVO) {
        SomaStepStatus status;
        this.viewObject = somaStepVO;
        if (somaStepVO != null) {
            Resources.Theme theme = getContext().getTheme();
            AttributeSet attributeSet = this.FlutterError;
            int[] iArr = R.styleable.IMediaControllerCallback;
            int i = this.ColorUtilsCompanion;
            SomaStepVO somaStepVO2 = this.viewObject;
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, i, (somaStepVO2 == null || (status = somaStepVO2.getStatus()) == null) ? this.IsEnabledMessageCompanion : status.getTheme());
            Intrinsics.checkNotNull(typedArrayObtainStyledAttributes);
            this.IsEnabledMessage.ToggleMessageCompanion.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver, 0));
            this.IsEnabledMessage.FlutterError.setColorFilter(new PorterDuffColorFilter(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallback_Parcel, 0), PorterDuff.Mode.SRC_IN));
            this.IsEnabledMessage.IsEnabledMessageCompanion.setIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallbackStub, 0));
            this.IsEnabledMessage.IsEnabledMessage.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSessionDefault, 0));
            this.IsEnabledMessage.ColorUtils.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSession, 0));
            this.IsEnabledMessage.IsEnabledMessageCompanion.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSessionStub, 0));
            this.IsEnabledMessage.ColorUtilsCompanion.getBackground().setColorFilter(new PorterDuffColorFilter(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSessionStubProxy, 0), PorterDuff.Mode.SRC_IN));
            this.Messages_gKt = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallbackMessageHandler, 0);
            this.WakelockPlusApi = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21, 0);
            this.ToggleMessage = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallback, 0);
            this.ToggleMessageCompanion = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompat, 0);
            this.WakelockPlusApiCompanion = typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSession_Parcel, 0);
            this.IsEnabledMessage.ToggleMessageCompanion.setText(somaStepVO.getTitle());
            SomaTextView somaTextView = this.IsEnabledMessage.IsEnabledMessage;
            SomaStepDescription description = somaStepVO.getDescription();
            somaTextView.setText(description != null ? description.getText() : null);
            this.IsEnabledMessage.ColorUtils.setText(somaStepVO.getDate());
            if (somaStepVO.getIcon() != null) {
                this.IsEnabledMessage.FlutterError.setImageResource(somaStepVO.getIcon().intValue());
                FrameLayout frameLayout = this.IsEnabledMessage.ColorUtilsCompanion;
                Intrinsics.checkNotNullExpressionValue(frameLayout, "");
                ViewExtentionKt.FlutterError(frameLayout);
            } else {
                FrameLayout frameLayout2 = this.IsEnabledMessage.ColorUtilsCompanion;
                Intrinsics.checkNotNullExpressionValue(frameLayout2, "");
                ViewExtentionKt.IsEnabledMessageCompanion(frameLayout2);
            }
            final SomaStepAction action = somaStepVO.getAction();
            if (action instanceof SomaStepAction.LinkTextAction) {
                LinkText linkText = this.IsEnabledMessage.IsEnabledMessageCompanion;
                SomaStepAction.LinkTextAction linkTextAction = (SomaStepAction.LinkTextAction) action;
                linkText.setText(linkTextAction.getText());
                linkText.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.stepper.somastep.SomaStepNormal$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SomaStepNormal.ColorUtilsCompanion(action, this, view);
                    }
                });
                if (linkTextAction.getIcon() != null) {
                    linkText.setIconResource(linkTextAction.getIcon().intValue());
                }
                LinkText linkText2 = this.IsEnabledMessage.IsEnabledMessageCompanion;
                Intrinsics.checkNotNullExpressionValue(linkText2, "");
                ViewExtentionKt.FlutterError(linkText2);
            } else if (action instanceof SomaStepAction.NoneAction) {
                LinkText linkText3 = this.IsEnabledMessage.IsEnabledMessageCompanion;
                Intrinsics.checkNotNullExpressionValue(linkText3, "");
                ViewExtentionKt.IsEnabledMessageCompanion(linkText3);
            } else {
                Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
            }
            SomaStepStatus nextStepStatus = somaStepVO.getNextStepStatus();
            if (nextStepStatus != null) {
                int iIsEnabledMessage = IsEnabledMessage(nextStepStatus);
                View view = this.IsEnabledMessage.ToggleMessage;
                if (iIsEnabledMessage != 0) {
                    view.getBackground().setColorFilter(new PorterDuffColorFilter(iIsEnabledMessage, PorterDuff.Mode.SRC_IN));
                    Intrinsics.checkNotNull(view);
                    ViewExtentionKt.FlutterError(view);
                } else {
                    Intrinsics.checkNotNull(view);
                    ViewExtentionKt.IsEnabledMessageCompanion(view);
                }
            }
            SomaStepStatus previousStepStatus = somaStepVO.getPreviousStepStatus();
            if (previousStepStatus != null) {
                int iIsEnabledMessage2 = IsEnabledMessage(previousStepStatus);
                View view2 = this.IsEnabledMessage.WakelockPlusApi;
                if (iIsEnabledMessage2 != 0) {
                    view2.getBackground().setColorFilter(new PorterDuffColorFilter(iIsEnabledMessage2, PorterDuff.Mode.SRC_IN));
                    Intrinsics.checkNotNull(view2);
                    ViewExtentionKt.FlutterError(view2);
                } else {
                    Intrinsics.checkNotNull(view2);
                    ViewExtentionKt.IsEnabledMessageCompanion(view2);
                }
            }
            String date = somaStepVO.getDate();
            if (date != null && date.length() != 0) {
                SomaTextView somaTextView2 = this.IsEnabledMessage.ColorUtils;
                Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
                ViewExtentionKt.FlutterError(somaTextView2);
            }
            ViewExtentionKt.FlutterError(this);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final SomaStepVO getViewObject() {
        return this.viewObject;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaStepNormal(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaStepNormal(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SomaStepStatus.values().length];
            try {
                iArr[SomaStepStatus.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SomaStepStatus.IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SomaStepStatus.NEXT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SomaStepStatus.WARNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SomaStepStatus.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaStepNormal(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
