package br.com.xpinc.mobile.widgets.empty;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.widgets.R;
import br.com.xpinc.mobile.soma.widgets.databinding.SomaEmptyWidgetBinding;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010\u001e\u001a\u00020\u001d8\u0017@\u0017X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010&\u001a\u00020$2\u0006\u0010%\u001a\u00020$8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R.\u0010,\u001a\u0004\u0018\u00010\u000f2\b\u0010%\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u00102\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R.\u00108\u001a\u0004\u0018\u00010\u000f2\b\u0010%\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b8\u0010-\u001a\u0004\b9\u0010/\"\u0004\b:\u00101R*\u0010;\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b;\u00103\u001a\u0004\b<\u00105\"\u0004\b=\u00107R.\u0010>\u001a\u0004\u0018\u00010\u000f2\b\u0010%\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b>\u0010-\u001a\u0004\b?\u0010/\"\u0004\b@\u00101R*\u0010A\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bA\u00103\u001a\u0004\bB\u00105\"\u0004\bC\u00107"}, d2 = {"Lbr/com/xpinc/mobile/widgets/empty/SomaXpEmptyWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtilsCompanion", "()V", "", "message", "Lkotlin/Function0;", "refreshAction", "setErrorState", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnActionClickListener", "(Landroid/view/View$OnClickListener;)V", "Lbr/com/xpinc/mobile/soma/widgets/databinding/SomaEmptyWidgetBinding;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/soma/widgets/databinding/SomaEmptyWidgetBinding;", "ColorUtils", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "titleResource", "I", "getTitleResource", "()I", "setTitleResource", "(I)V", "description", "getDescription", "setDescription", "descriptionResource", "getDescriptionResource", "setDescriptionResource", "action", "getAction", "setAction", "actionResource", "getActionResource", "setActionResource"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpEmptyWidget extends ConstraintLayout implements StateComponent {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private SomaEmptyWidgetBinding ColorUtils;
    private String action;
    private int actionResource;
    private StateComponent.State currentState;
    private View currentView;
    private String description;
    private int descriptionResource;
    private String title;
    private int titleResource;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpEmptyWidget(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        attributeSet = (i3 & 2) != 0 ? null : attributeSet;
        i = (i3 & 4) != 0 ? 0 : i;
        if ((i3 & 8) != 0) {
            int i4 = FlutterError + 87;
            int i5 = i4 % 128;
            ColorUtils = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 31;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 2 % 2;
            }
            i2 = 0;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpEmptyWidget(Context context, AttributeSet attributeSet, int i, int i2) {
        SomaXpEmptyWidget somaXpEmptyWidget;
        SomaXpEmptyWidget somaXpEmptyWidget2;
        SomaXpEmptyWidget somaXpEmptyWidget3;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaEmptyWidgetBinding somaEmptyWidgetBindingColorUtilsCompanion = SomaEmptyWidgetBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
        this.ColorUtils = somaEmptyWidgetBindingColorUtilsCompanion;
        SomaEmptyWidgetBinding somaEmptyWidgetBinding = null;
        if (somaEmptyWidgetBindingColorUtilsCompanion == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaEmptyWidgetBindingColorUtilsCompanion = null;
        }
        ConstraintLayout constraintLayoutIsEnabledMessage = somaEmptyWidgetBindingColorUtilsCompanion.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutIsEnabledMessage, "");
        this.currentView = constraintLayoutIsEnabledMessage;
        this.currentState = StateComponent.State.FlutterError;
        context.setTheme(ExtentionsKt.ColorUtilsCompanion(context, R.attr.IsEnabledMessage).resourceId);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PlaybackStateCompatApi21Impl, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        int i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.PlaybackStateCompatApi22Impl, StateComponent.State.FlutterError.ColorUtilsCompanion);
        StateComponent.State.Companion companion = StateComponent.State.INSTANCE;
        setCurrentState(StateComponent.State.Companion.ColorUtils(i3));
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompatCustomAction1);
        if (string != null) {
            setTitle(string);
        }
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatCustomAction, 0);
        if (color != 0) {
            somaXpEmptyWidget = this;
        } else {
            int i4 = 2 % 2;
            somaXpEmptyWidget = null;
        }
        if (somaXpEmptyWidget != null) {
            SomaEmptyWidgetBinding somaEmptyWidgetBinding2 = this.ColorUtils;
            if (somaEmptyWidgetBinding2 == null) {
                int i5 = FlutterError + 15;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaEmptyWidgetBinding.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i6 = 2 % 2;
                somaEmptyWidgetBinding2 = null;
            }
            somaEmptyWidgetBinding2.ColorUtilsCompanion.setTextColor(color);
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompatActions);
        if (string2 != null) {
            setDescription(string2);
        }
        int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompat, 0);
        if (color2 != 0) {
            somaXpEmptyWidget2 = this;
        } else {
            int i7 = 2 % 2;
            somaXpEmptyWidget2 = null;
        }
        if (somaXpEmptyWidget2 != null) {
            SomaEmptyWidgetBinding somaEmptyWidgetBinding3 = this.ColorUtils;
            if (somaEmptyWidgetBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaEmptyWidgetBinding3 = null;
            }
            somaEmptyWidgetBinding3.IsEnabledMessage.setTextColor(color2);
        }
        String string3 = typedArrayObtainStyledAttributes.getString(R.styleable.ParcelableVolumeInfo1);
        if (string3 != null) {
            int i8 = FlutterError + 15;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            setAction(string3);
        }
        int color3 = typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompat1, 0);
        if (color3 != 0) {
            int i10 = ColorUtils;
            int i11 = i10 + 105;
            FlutterError = i11 % 128;
            int i12 = i11 % 2;
            int i13 = i10 + 45;
            FlutterError = i13 % 128;
            int i14 = i13 % 2;
            int i15 = 2 % 2;
            somaXpEmptyWidget3 = this;
        } else {
            somaXpEmptyWidget3 = null;
        }
        if (somaXpEmptyWidget3 != null) {
            SomaEmptyWidgetBinding somaEmptyWidgetBinding4 = this.ColorUtils;
            if (somaEmptyWidgetBinding4 == null) {
                int i16 = FlutterError + 63;
                ColorUtils = i16 % 128;
                int i17 = i16 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                somaEmptyWidgetBinding = somaEmptyWidgetBinding4;
            }
            DrawableCompat.ColorUtils(somaEmptyWidgetBinding.IsEnabledMessageCompanion.getDrawable(), color3);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        ColorUtilsCompanion();
        int i4 = ColorUtils + 21;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SomaEmptyWidgetBinding somaEmptyWidgetBinding = null;
        if (WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()] != 1) {
            removeAllViews();
            setCurrentView(LayoutInflater.from(getContext()).inflate(R.layout.ColorUtils, this));
            SomaEmptyWidgetBinding somaEmptyWidgetBinding2 = this.ColorUtils;
            if (somaEmptyWidgetBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                somaEmptyWidgetBinding = somaEmptyWidgetBinding2;
            }
            somaEmptyWidgetBinding.ColorUtils.setVisibility(0);
            return;
        }
        SomaEmptyWidgetBinding somaEmptyWidgetBinding3 = this.ColorUtils;
        if (somaEmptyWidgetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaEmptyWidgetBinding3 = null;
        }
        somaEmptyWidgetBinding3.IsEnabledMessageCompanion.setVisibility(0);
        SomaEmptyWidgetBinding somaEmptyWidgetBinding4 = this.ColorUtils;
        if (somaEmptyWidgetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaEmptyWidgetBinding4 = null;
        }
        somaEmptyWidgetBinding4.ColorUtils.setVisibility(8);
        int i4 = ColorUtils + 103;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        somaEmptyWidgetBinding.hashCode();
        throw null;
    }

    public static /* synthetic */ void setErrorState$default(SomaXpEmptyWidget somaXpEmptyWidget, String str, Function0 function0, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 15;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                str = somaXpEmptyWidget.getResources().getString(R.string.IsEnabledMessageCompanion);
                int i4 = FlutterError + 41;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            } else {
                somaXpEmptyWidget.getResources().getString(R.string.IsEnabledMessageCompanion);
                throw null;
            }
        }
        somaXpEmptyWidget.setErrorState(str, function0);
    }

    private static final void IsEnabledMessage(Function0 function0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
            int i3 = 73 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
        }
        int i4 = ColorUtils + 53;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setErrorState(String message, final Function0<Unit> refreshAction) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(message, "");
        Intrinsics.checkNotNullParameter(refreshAction, "");
        setCurrentState(StateComponent.State.ColorUtils);
        setDescription(message);
        SomaEmptyWidgetBinding somaEmptyWidgetBinding = this.ColorUtils;
        if (somaEmptyWidgetBinding == null) {
            int i2 = FlutterError + 105;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 == 0) {
                throw null;
            }
            somaEmptyWidgetBinding = null;
        }
        somaEmptyWidgetBinding.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.widgets.empty.SomaXpEmptyWidget$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 101;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                SomaXpEmptyWidget.IsEnabledMessage(refreshAction, view);
                int i7 = ColorUtilsCompanion + 23;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
            }
        });
        int i4 = ColorUtils + 39;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        this.title = str;
        SomaEmptyWidgetBinding somaEmptyWidgetBinding = this.ColorUtils;
        if (somaEmptyWidgetBinding == null) {
            int i2 = FlutterError + 57;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 == 0) {
                throw null;
            }
            int i4 = FlutterError + 91;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            somaEmptyWidgetBinding = null;
        }
        somaEmptyWidgetBinding.ColorUtilsCompanion.setText(str);
    }

    public final void setTitleResource(int i) {
        int i2 = 2 % 2;
        this.titleResource = i;
        SomaEmptyWidgetBinding somaEmptyWidgetBinding = this.ColorUtils;
        if (somaEmptyWidgetBinding == null) {
            int i3 = ColorUtils + 113;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i4 != 0) {
                int i5 = 4 / 0;
            }
            somaEmptyWidgetBinding = null;
        }
        somaEmptyWidgetBinding.ColorUtilsCompanion.setText(i);
        int i6 = ColorUtils + 61;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    public final void setDescription(String str) {
        int i = 2 % 2;
        this.description = str;
        SomaEmptyWidgetBinding somaEmptyWidgetBinding = this.ColorUtils;
        if (somaEmptyWidgetBinding == null) {
            int i2 = ColorUtils + 95;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 != 0) {
                int i4 = 11 / 0;
            }
            somaEmptyWidgetBinding = null;
        }
        somaEmptyWidgetBinding.IsEnabledMessage.setText(str);
        int i5 = ColorUtils + 87;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setDescriptionResource(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 81;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.descriptionResource = i;
        SomaEmptyWidgetBinding somaEmptyWidgetBinding = this.ColorUtils;
        if (somaEmptyWidgetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i5 = FlutterError + 119;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            somaEmptyWidgetBinding = null;
        }
        somaEmptyWidgetBinding.IsEnabledMessage.setText(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setAction(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.widgets.empty.SomaXpEmptyWidget.FlutterError
            int r1 = r1 + 33
            int r2 = r1 % 128
            br.com.xpinc.mobile.widgets.empty.SomaXpEmptyWidget.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1b
            r4.action = r5
            br.com.xpinc.mobile.soma.widgets.databinding.SomaEmptyWidgetBinding r1 = r4.ColorUtils
            r3 = 74
            int r3 = r3 / 0
            if (r1 != 0) goto L25
            goto L21
        L1b:
            r4.action = r5
            br.com.xpinc.mobile.soma.widgets.databinding.SomaEmptyWidgetBinding r1 = r4.ColorUtils
            if (r1 != 0) goto L25
        L21:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r1 = 0
        L25:
            com.xpinc.soma.typography.LinkText r1 = r1.ColorUtils
            if (r5 != 0) goto L33
            int r5 = br.com.xpinc.mobile.widgets.empty.SomaXpEmptyWidget.ColorUtils
            int r5 = r5 + 101
            int r3 = r5 % 128
            br.com.xpinc.mobile.widgets.empty.SomaXpEmptyWidget.FlutterError = r3
            int r5 = r5 % r0
            r5 = r2
        L33:
            r1.setText(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.widgets.empty.SomaXpEmptyWidget.setAction(java.lang.String):void");
    }

    public final void setActionResource(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 107;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            this.actionResource = i;
            throw null;
        }
        this.actionResource = i;
        SomaEmptyWidgetBinding somaEmptyWidgetBinding = this.ColorUtils;
        if (somaEmptyWidgetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaEmptyWidgetBinding = null;
        }
        somaEmptyWidgetBinding.ColorUtils.setText(getResources().getString(i));
        int i4 = FlutterError + 31;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setOnActionClickListener(View.OnClickListener listener) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(listener, "");
        SomaEmptyWidgetBinding somaEmptyWidgetBinding = this.ColorUtils;
        if (somaEmptyWidgetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaEmptyWidgetBinding = null;
        }
        somaEmptyWidgetBinding.ColorUtils.setOnClickListener(listener);
        int i4 = ColorUtils + 31;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        int i4 = ColorUtils + 89;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final int getTitleResource() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.titleResource;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getDescriptionResource() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.descriptionResource;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 19;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 57;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        View view = this.currentView;
        int i4 = i3 + 117;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return view;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        StateComponent.State state = this.currentState;
        int i5 = i3 + 17;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return state;
    }

    public final int getActionResource() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 19;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this.actionResource;
        int i5 = i2 + 115;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        throw null;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.action;
        if (i3 != 0) {
            int i4 = 60 / 0;
        }
        return str;
    }

    private static /* synthetic */ void FlutterError(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessage(function0);
                Callback.onClick_exit();
                int i4 = 3 / 0;
            } else {
                IsEnabledMessage(function0);
                Callback.onClick_exit();
            }
            int i5 = FlutterError + 119;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpEmptyWidget(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpEmptyWidget(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 1;
                int i = IsEnabledMessage + 87;
                ColorUtils = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = ColorUtils + 117;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpEmptyWidget(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void IsEnabledMessage(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function0, view);
        if (i3 == 0) {
            int i4 = 7 / 0;
        }
        int i5 = ColorUtils + 111;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }
}
