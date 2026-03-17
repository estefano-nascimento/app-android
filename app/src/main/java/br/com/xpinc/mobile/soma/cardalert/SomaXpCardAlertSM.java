package br.com.xpinc.mobile.soma.cardalert;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.view.ContextThemeWrapper;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.xpinc.soma.view.StateComponent;
import io.ktor.client.request.BuildersKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u0000 U2\u00020\u00012\u00020\u0002:\u0001UB/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001b\u0010\r\u001a\u00020\u000f8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0016\u001a\u00020\u00138CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0018\u001a\u00020\u00178CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0016\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010#\u001a\u00020!2\u0006\u0010\"\u001a\u00020!8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R.\u0010*\u001a\u0004\u0018\u00010)2\b\u0010\"\u001a\u0004\u0018\u00010)8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R.\u00100\u001a\u0004\u0018\u00010)2\b\u0010\"\u001a\u0004\u0018\u00010)8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-\"\u0004\b2\u0010/R.\u00103\u001a\u0004\u0018\u00010)2\b\u0010\"\u001a\u0004\u0018\u00010)8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010+\u001a\u0004\b4\u0010-\"\u0004\b5\u0010/R:\u00107\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u0001062\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u0001068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R:\u0010=\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u0001062\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u0001068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b=\u00108\u001a\u0004\b>\u0010:\"\u0004\b?\u0010<R:\u0010@\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u0001062\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u0001068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b@\u00108\u001a\u0004\bA\u0010:\"\u0004\bB\u0010<R*\u0010C\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR*\u0010I\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010D\u001a\u0004\bJ\u0010F\"\u0004\bK\u0010HR*\u0010L\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010D\u001a\u0004\bM\u0010F\"\u0004\bN\u0010HR*\u0010O\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010D\u001a\u0004\bP\u0010F\"\u0004\bQ\u0010HR*\u0010R\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010D\u001a\u0004\bS\u0010F\"\u0004\bT\u0010H"}, d2 = {"Lbr/com/xpinc/mobile/soma/cardalert/SomaXpCardAlertSM;", "Landroid/widget/LinearLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtils", "()V", "Lbr/com/xpinc/mobile/soma/cardalert/SomaXpCardAlertSMNormal;", "Lkotlin/Lazy;", "ColorUtilsCompanion", "()Lbr/com/xpinc/mobile/soma/cardalert/SomaXpCardAlertSMNormal;", "Lbr/com/xpinc/mobile/soma/cardalert/SomaXpCardAlertSMError;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/mobile/soma/cardalert/SomaXpCardAlertSMError;", "FlutterError", "Lbr/com/xpinc/mobile/soma/cardalert/SomaXpCardAlertSMSkeleton;", "IsEnabledMessage", "()Lbr/com/xpinc/mobile/soma/cardalert/SomaXpCardAlertSMSkeleton;", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "action", "getAction", "setAction", "errorMessage", "getErrorMessage", "setErrorMessage", "Lkotlin/Function0;", "onRetryCallback", "Lkotlin/jvm/functions/Function0;", "getOnRetryCallback", "()Lkotlin/jvm/functions/Function0;", "setOnRetryCallback", "(Lkotlin/jvm/functions/Function0;)V", "onCardClickCallback", "getOnCardClickCallback", "setOnCardClickCallback", "onButtonClickCallback", "getOnButtonClickCallback", "setOnButtonClickCallback", "iconColor", "I", "getIconColor", "()I", "setIconColor", "(I)V", "iconErrorColor", "getIconErrorColor", "setIconErrorColor", "icon", "getIcon", "setIcon", "iconError", "getIconError", "setIconError", "background", "getBackground", "setBackground", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpCardAlertSM extends LinearLayout implements StateComponent {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    private final Lazy ColorUtils;
    private final Lazy IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy FlutterError;
    private String action;
    private int background;
    private StateComponent.State currentState;
    private View currentView;
    private String errorMessage;
    private int icon;
    private int iconColor;
    private int iconError;
    private int iconErrorColor;
    private Function0<Unit> onButtonClickCallback;
    private Function0<Unit> onCardClickCallback;
    private Function0<Unit> onRetryCallback;
    private String title;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i;
        int i9 = (~((~i6) | i8)) | i7;
        int i10 = i3 | i8;
        int i11 = (~(i6 | i7 | i8)) | (~(i | i3));
        int i12 = i + i3 + i4 + (2049387148 * i5) + ((-609071723) * i2);
        int i13 = i12 * i12;
        int i14 = ((1483459036 * i) - 1284505600) + (2005429323 * i3) + (i9 * 1605645861) + (1083675574 * i10) + (1605645861 * i11) + ((-1205862400) * i4) + ((-243269632) * i5) + ((-895483904) * i2) + ((-1334837248) * i13);
        int i15 = ((i * 335895516) - 1139737737) + (i3 * 335898315) + (i9 * 933) + (i10 * (-1866)) + (i11 * 933) + (i4 * 335896449) + (i5 * (-616405876)) + (i2 * 126640917) + (i13 * 2020605952);
        if (i14 + (i15 * i15 * (-544210944)) == 1) {
            return ColorUtilsCompanion(objArr);
        }
        SomaXpCardAlertSM somaXpCardAlertSM = (SomaXpCardAlertSM) objArr[0];
        int i16 = 2 % 2;
        int i17 = ColorUtilsCompanion + 69;
        FlutterError = i17 % 128;
        int i18 = i17 % 2;
        SomaXpCardAlertSMSkeleton somaXpCardAlertSMSkeleton = (SomaXpCardAlertSMSkeleton) somaXpCardAlertSM.IsEnabledMessage.getValue();
        int i19 = FlutterError + 19;
        ColorUtilsCompanion = i19 % 128;
        int i20 = i19 % 2;
        return somaXpCardAlertSMSkeleton;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpCardAlertSM(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = ColorUtilsCompanion + 5;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            int i5 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i6 = ColorUtilsCompanion + 87;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                i = R.attr.ToggleMessageCompanion;
                int i7 = 15 / 0;
            } else {
                i = R.attr.ToggleMessageCompanion;
            }
            int i8 = 2 % 2;
        }
        this(context, attributeSet, i, (i3 & 8) != 0 ? R.style.ColorUtilsCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpCardAlertSM(final Context context, final AttributeSet attributeSet, final int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.soma.cardalert.SomaXpCardAlertSM$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 11;
                IsEnabledMessageCompanion = i4 % 128;
                Object obj = null;
                if (i4 % 2 == 0) {
                    throw null;
                }
                SomaXpCardAlertSMNormal somaXpCardAlertSMNormal = (SomaXpCardAlertSMNormal) SomaXpCardAlertSM.FlutterError(-34309215, BuildersKt.IsEnabledMessage(), 34309216, new Object[]{context, attributeSet, Integer.valueOf(i)}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
                int i5 = ColorUtilsCompanion + 57;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return somaXpCardAlertSMNormal;
                }
                obj.hashCode();
                throw null;
            }
        });
        this.FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.soma.cardalert.SomaXpCardAlertSM$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 17;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    SomaXpCardAlertSM.IsEnabledMessageCompanion(context, attributeSet, i);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                SomaXpCardAlertSMError somaXpCardAlertSMErrorIsEnabledMessageCompanion = SomaXpCardAlertSM.IsEnabledMessageCompanion(context, attributeSet, i);
                int i5 = IsEnabledMessage + 9;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 69 / 0;
                }
                return somaXpCardAlertSMErrorIsEnabledMessageCompanion;
            }
        });
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.soma.cardalert.SomaXpCardAlertSM$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 23;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                Context context2 = context;
                if (i5 == 0) {
                    return SomaXpCardAlertSM.IsEnabledMessage(context2, attributeSet, i);
                }
                int i6 = 93 / 0;
                return SomaXpCardAlertSM.IsEnabledMessage(context2, attributeSet, i);
            }
        });
        this.currentView = (SomaXpCardAlertSMSkeleton) FlutterError(856528007, BuildersKt.IsEnabledMessage(), -856528007, new Object[]{this}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
        this.currentState = StateComponent.State.WakelockPlusApi;
        this.title = ExtentionsKt.FlutterError(context);
        this.action = ExtentionsKt.FlutterError(context);
        this.errorMessage = ExtentionsKt.FlutterError(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.onTrimMemory, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setBackground(typedArrayObtainStyledAttributes.getResourceId(R.styleable.onUserLeaveHint, 0));
        setIcon(typedArrayObtainStyledAttributes.getResourceId(R.styleable.peekAvailableContext, 0));
        setIconError(typedArrayObtainStyledAttributes.getResourceId(R.styleable.removeMenuProvider, 0));
        setIconColor(typedArrayObtainStyledAttributes.getResourceId(R.styleable.removeOnContextAvailableListener, 0));
        setIconErrorColor(typedArrayObtainStyledAttributes.getResourceId(R.styleable.registerForActivityResult, 0));
        setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.removeOnUserLeaveHintListener));
        setAction(typedArrayObtainStyledAttributes.getString(R.styleable.onSaveInstanceState));
        setErrorMessage(typedArrayObtainStyledAttributes.getString(R.styleable.removeOnConfigurationChangedListener));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        setCurrentState(StateComponent.State.WakelockPlusApi);
    }

    private final SomaXpCardAlertSMNormal ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaXpCardAlertSMNormal somaXpCardAlertSMNormal = (SomaXpCardAlertSMNormal) this.ColorUtils.getValue();
        int i4 = FlutterError + 17;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaXpCardAlertSMNormal;
    }

    private static final SomaXpCardAlertSMNormal ColorUtils(Context context, AttributeSet attributeSet, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        SomaXpCardAlertSMNormal somaXpCardAlertSMNormal = new SomaXpCardAlertSMNormal(context, attributeSet, i, 0, 8, null);
        int i3 = FlutterError + 21;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return somaXpCardAlertSMNormal;
    }

    private final SomaXpCardAlertSMError IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return (SomaXpCardAlertSMError) this.FlutterError.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SomaXpCardAlertSMError FlutterError(Context context, AttributeSet attributeSet, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        SomaXpCardAlertSMError somaXpCardAlertSMError = new SomaXpCardAlertSMError(context, attributeSet, i, 0, 8, null);
        int i3 = FlutterError + 25;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return somaXpCardAlertSMError;
        }
        throw null;
    }

    private static final SomaXpCardAlertSMSkeleton WakelockPlusApiCompanion(Context context, AttributeSet attributeSet, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        SomaXpCardAlertSMSkeleton somaXpCardAlertSMSkeleton = new SomaXpCardAlertSMSkeleton(context, attributeSet, i, 0, 8, null);
        int i3 = FlutterError + 121;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return somaXpCardAlertSMSkeleton;
    }

    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        ColorUtils();
        int i4 = FlutterError + 37;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.title = str;
        ColorUtilsCompanion().setTitle(str);
        int i4 = ColorUtilsCompanion + 1;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setAction(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.action = str;
        ColorUtilsCompanion().setAction(str);
        int i4 = FlutterError + 67;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void setErrorMessage(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.errorMessage = str;
            IsEnabledMessageCompanion().setMessage(str);
        } else {
            this.errorMessage = str;
            IsEnabledMessageCompanion().setMessage(str);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setOnRetryCallback(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.onRetryCallback = function0;
            IsEnabledMessageCompanion().setOnRetry(function0);
        } else {
            this.onRetryCallback = function0;
            IsEnabledMessageCompanion().setOnRetry(function0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setOnCardClickCallback(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.onCardClickCallback = function0;
            ColorUtilsCompanion().setOnCardClick(function0);
            throw null;
        }
        this.onCardClickCallback = function0;
        ColorUtilsCompanion().setOnCardClick(function0);
        int i3 = ColorUtilsCompanion + 95;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setOnButtonClickCallback(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.onButtonClickCallback = function0;
        ColorUtilsCompanion().setOnButtonClick(function0);
        int i4 = FlutterError + 93;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setIconColor(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 17;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.iconColor = i;
        ColorUtilsCompanion().setIconColor(Integer.valueOf(i));
        int i5 = FlutterError + 29;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setIconErrorColor(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 23;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            this.iconErrorColor = i;
            IsEnabledMessageCompanion().setIconColor(Integer.valueOf(i));
        } else {
            this.iconErrorColor = i;
            IsEnabledMessageCompanion().setIconColor(Integer.valueOf(i));
            int i4 = 36 / 0;
        }
    }

    public final void setIcon(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 111;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            this.icon = i;
            ColorUtilsCompanion().setIcon(i);
            int i4 = 63 / 0;
        } else {
            this.icon = i;
            ColorUtilsCompanion().setIcon(i);
        }
        int i5 = FlutterError + 93;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setIconError(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 95;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.iconError = i;
        IsEnabledMessageCompanion().setIcon(i);
        int i5 = FlutterError + 51;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setBackground(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.background = i;
        IsEnabledMessageCompanion().setBackground(i);
        ColorUtilsCompanion().setBackground(i);
        ((SomaXpCardAlertSMSkeleton) FlutterError(856528007, BuildersKt.IsEnabledMessage(), -856528007, new Object[]{this}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage())).setBackground(i);
        int i5 = FlutterError + 103;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    private void ColorUtils() {
        SomaXpCardAlertSMNormal somaXpCardAlertSMNormalColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            removeAllViews();
            int i3 = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
            throw null;
        }
        removeAllViews();
        switch (WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()]) {
            case 1:
                somaXpCardAlertSMNormalColorUtilsCompanion = ColorUtilsCompanion();
                break;
            case 2:
                somaXpCardAlertSMNormalColorUtilsCompanion = (SomaXpCardAlertSMSkeleton) FlutterError(856528007, BuildersKt.IsEnabledMessage(), -856528007, new Object[]{this}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
                int i4 = FlutterError + 43;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                break;
            case 3:
                somaXpCardAlertSMNormalColorUtilsCompanion = IsEnabledMessageCompanion();
                break;
            case 4:
            case 5:
            case 6:
                getCurrentView().setVisibility(8);
                somaXpCardAlertSMNormalColorUtilsCompanion = (SomaXpCardAlertSMSkeleton) FlutterError(856528007, BuildersKt.IsEnabledMessage(), -856528007, new Object[]{this}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        setCurrentView(somaXpCardAlertSMNormalColorUtilsCompanion);
        addView(getCurrentView());
        int i6 = ColorUtilsCompanion + 43;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/cardalert/SomaXpCardAlertSM$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Context context = (Context) objArr[0];
        AttributeSet attributeSet = (AttributeSet) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SomaXpCardAlertSMNormal somaXpCardAlertSMNormalColorUtils = ColorUtils(context, attributeSet, iIntValue);
        int i4 = FlutterError + 99;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return somaXpCardAlertSMNormalColorUtils;
        }
        throw null;
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        throw null;
    }

    public final Function0<Unit> getOnRetryCallback() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Function0<Unit> function0 = this.onRetryCallback;
        if (i3 == 0) {
            int i4 = 43 / 0;
        }
        return function0;
    }

    public final Function0<Unit> getOnCardClickCallback() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.onCardClickCallback;
        }
        throw null;
    }

    public final Function0<Unit> getOnButtonClickCallback() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 7;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Function0<Unit> function0 = this.onButtonClickCallback;
        int i5 = i2 + 83;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return function0;
        }
        throw null;
    }

    public final int getIconErrorColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.iconErrorColor;
        int i6 = i3 + 13;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 86 / 0;
        }
        return i5;
    }

    public final int getIconError() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.iconError;
        int i6 = i3 + 107;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getIconColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.iconColor;
        }
        throw null;
    }

    public final int getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 67;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.icon;
        int i5 = i2 + 41;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public final String getErrorMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.errorMessage;
        }
        throw null;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        View view = this.currentView;
        int i5 = i3 + 59;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return view;
        }
        throw null;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StateComponent.State state = this.currentState;
        if (i3 != 0) {
            int i4 = 15 / 0;
        }
        return state;
    }

    @Override // android.view.View
    public final int getBackground() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 59;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.background;
        int i6 = i2 + 87;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.action;
        int i4 = i3 + 31;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    private final SomaXpCardAlertSMSkeleton FlutterError() {
        return (SomaXpCardAlertSMSkeleton) FlutterError(856528007, BuildersKt.IsEnabledMessage(), -856528007, new Object[]{this}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardAlertSM(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardAlertSM(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardAlertSM(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = ToggleMessage + 1;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ SomaXpCardAlertSMError IsEnabledMessageCompanion(Context context, AttributeSet attributeSet, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 37;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        SomaXpCardAlertSMError somaXpCardAlertSMErrorFlutterError = FlutterError(context, attributeSet, i);
        int i5 = ColorUtilsCompanion + 91;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return somaXpCardAlertSMErrorFlutterError;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 1;
                int i = 2 % 2;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 2;
                int i2 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StateComponent.State.FlutterError.ordinal()] = 4;
                int i3 = FlutterError + 51;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 2 % 2;
                }
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StateComponent.State.IsEnabledMessageCompanion.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[StateComponent.State.IsEnabledMessage.ordinal()] = 6;
                int i5 = FlutterError + 15;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 2 % 2;
                }
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ SomaXpCardAlertSMSkeleton IsEnabledMessage(Context context, AttributeSet attributeSet, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 45;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return WakelockPlusApiCompanion(context, attributeSet, i);
        }
        WakelockPlusApiCompanion(context, attributeSet, i);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SomaXpCardAlertSMNormal ColorUtilsCompanion(Context context, AttributeSet attributeSet, int i) {
        return (SomaXpCardAlertSMNormal) FlutterError(-34309215, BuildersKt.IsEnabledMessage(), 34309216, new Object[]{context, attributeSet, Integer.valueOf(i)}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
    }
}
