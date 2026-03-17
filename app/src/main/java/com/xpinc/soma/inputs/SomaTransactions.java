package com.xpinc.soma.inputs;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.buttons.SomaValueActionButton;
import com.xpinc.soma.buttons.model.Action;
import com.xpinc.soma.inputs.SomaTransactionType;
import com.xpinc.soma.inputs.databinding.SomaTransactionsBinding;
import com.xpinc.soma.textfield.SomaCurrencyEditText;
import com.xpinc.soma.textfield.watcher.NumberFormatterWatcher;
import com.xpinc.soma.textfield.watcher.WatcherHandler;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000b\"\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0015\u0010\u0019\u001a\u00020\u00188CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR.\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010\u001c\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020#8G@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R*\u0010*\u001a\u00020)2\u0006\u0010\u001c\u001a\u00020)8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0014\u0010\u0013\u001a\u0002008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u00101R\u0014\u0010\u000e\u001a\u0002028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u0010\u0016\u001a\u0002058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u00106R\u0016\u00103\u001a\u0002078\u0002@CX\u0083\f¢\u0006\u0006\n\u0004\b\u0013\u00108"}, d2 = {"Lcom/xpinc/soma/inputs/SomaTransactions;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "Lcom/xpinc/soma/textfield/watcher/WatcherHandler;", "", "IsEnabledMessage", "([Lcom/xpinc/soma/textfield/watcher/WatcherHandler;)V", "()V", "Lcom/xpinc/soma/buttons/model/Action;", "Lcom/xpinc/soma/buttons/SomaValueActionButton;", "IsEnabledMessageCompanion", "(Lcom/xpinc/soma/buttons/model/Action;Lcom/xpinc/soma/buttons/SomaValueActionButton;)V", "Lcom/xpinc/soma/inputs/SomaTransactionMessageType;", "ColorUtils", "(Lcom/xpinc/soma/inputs/SomaTransactionMessageType;)V", "Lcom/xpinc/soma/inputs/databinding/SomaTransactionsBinding;", "ColorUtilsCompanion", "Lkotlin/Lazy;", "Lcom/xpinc/soma/inputs/SomaTransactionsVO;", "value", "viewObject", "Lcom/xpinc/soma/inputs/SomaTransactionsVO;", "getViewObject", "()Lcom/xpinc/soma/inputs/SomaTransactionsVO;", "setViewObject", "(Lcom/xpinc/soma/inputs/SomaTransactionsVO;)V", "", "D", "getValue", "()D", "setValue", "(D)V", "Lcom/xpinc/soma/inputs/SomaTransactionMessage;", "message", "Lcom/xpinc/soma/inputs/SomaTransactionMessage;", "getMessage", "()Lcom/xpinc/soma/inputs/SomaTransactionMessage;", "setMessage", "(Lcom/xpinc/soma/inputs/SomaTransactionMessage;)V", "Landroid/os/Handler;", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "FlutterError", "Ljava/lang/Runnable;", "Lcom/xpinc/soma/inputs/SomaTransactionsColors;", "Lcom/xpinc/soma/inputs/SomaTransactionsColors;", "", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaTransactions extends ConstraintLayout {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Handler IsEnabledMessageCompanion;
    private final Lazy ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Runnable IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private SomaTransactionsColors ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private boolean FlutterError;
    private SomaTransactionMessage message;
    private double value;
    private SomaTransactionsVO viewObject;

    public /* synthetic */ SomaTransactions(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtils : i, (i3 & 8) != 0 ? R.style.ColorUtilsCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaTransactions(final Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.inputs.SomaTransactions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaTransactions.FlutterError(context, this);
            }
        });
        this.ColorUtilsCompanion = lazy;
        this.message = new SomaTransactionMessage("", null, 0L, 6, null);
        this.IsEnabledMessageCompanion = new Handler(Looper.getMainLooper());
        this.IsEnabledMessage = new Runnable() { // from class: com.xpinc.soma.inputs.SomaTransactions$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                SomaTransactions.FlutterError(this.ColorUtilsCompanion);
            }
        };
        this.ColorUtils = new SomaTransactionsColors(0, 0, 0, 0, 0, 31, null);
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaSessionStub, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        ((SomaTransactionsBinding) lazy.getValue()).WakelockPlusApiCompanion.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSession_Parcel, 0));
        this.ColorUtils = SomaTransactionsColors.ColorUtilsCompanion(this.ColorUtils, 0, 0, 0, typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompat, 0), 0, 23);
        ((SomaTransactionsBinding) lazy.getValue()).IsEnabledMessage.setTextColor(this.ColorUtils.ColorUtilsCompanion);
        SomaTransactionsColors somaTransactionsColorsColorUtilsCompanion = SomaTransactionsColors.ColorUtilsCompanion(this.ColorUtils, typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSession, 0), 0, 0, 0, 0, 30);
        this.ColorUtils = somaTransactionsColorsColorUtilsCompanion;
        SomaTransactionsColors somaTransactionsColorsColorUtilsCompanion2 = SomaTransactionsColors.ColorUtilsCompanion(somaTransactionsColorsColorUtilsCompanion, 0, typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21, 0), 0, 0, 0, 29);
        this.ColorUtils = somaTransactionsColorsColorUtilsCompanion2;
        SomaTransactionsColors somaTransactionsColorsColorUtilsCompanion3 = SomaTransactionsColors.ColorUtilsCompanion(somaTransactionsColorsColorUtilsCompanion2, 0, 0, typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSessionStubProxy, 0), 0, 0, 27);
        this.ColorUtils = somaTransactionsColorsColorUtilsCompanion3;
        this.ColorUtils = SomaTransactionsColors.ColorUtilsCompanion(somaTransactionsColorsColorUtilsCompanion3, 0, 0, 0, 0, typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSessionDefault, 0), 15);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        ((SomaTransactionsBinding) lazy.getValue()).ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.inputs.SomaTransactions$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaTransactions.ColorUtils(this.ColorUtils, view);
            }
        });
    }

    public final double getValue() {
        NumberFormatterWatcher numberFormatterWatcher = ((SomaTransactionsBinding) this.ColorUtilsCompanion.getValue()).IsEnabledMessageCompanion.ColorUtilsCompanion;
        return numberFormatterWatcher != null ? numberFormatterWatcher.ColorUtils(String.valueOf(numberFormatterWatcher.ColorUtilsCompanion.getText())) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    public final void setValue(double d) {
        this.value = d;
        NumberFormatterWatcher numberFormatterWatcher = ((SomaTransactionsBinding) this.ColorUtilsCompanion.getValue()).IsEnabledMessageCompanion.ColorUtilsCompanion;
        if (numberFormatterWatcher != null) {
            numberFormatterWatcher.IsEnabledMessage(d);
        }
    }

    private final void IsEnabledMessageCompanion(Action p0, final SomaValueActionButton p1) {
        if (p0.getOperation() != Action.Operation.UNKNOWN) {
            String contentDescription = p0.getContentDescription();
            if (contentDescription == null) {
                contentDescription = p0.getLabel();
            }
            p1.setImportantForAccessibility(1);
            AccessibilityExtensionsKt.IsEnabledMessageCompanion(p1, false, true, contentDescription, 1);
            p1.setAction(p0);
            p1.setSelected(p0.getStartSelected());
            final Function2 function2 = new Function2() { // from class: com.xpinc.soma.inputs.SomaTransactions$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SomaTransactions.IsEnabledMessageCompanion(this.FlutterError, (Action) obj, (View) obj2);
                }
            };
            Intrinsics.checkNotNullParameter(function2, "");
            p1.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.buttons.SomaValueActionButton$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SomaValueActionButton.ColorUtilsCompanion(p1, function2, view);
                }
            });
        }
    }

    private final void ColorUtils(SomaTransactionMessageType p0) {
        int i = WhenMappings.$EnumSwitchMapping$1[p0.ordinal()];
        if (i == 1) {
            ((SomaTransactionsBinding) this.ColorUtilsCompanion.getValue()).IsEnabledMessage.setTextColor(this.ColorUtils.IsEnabledMessageCompanion);
            ((SomaTransactionsBinding) this.ColorUtilsCompanion.getValue()).ColorUtils.setBackgroundColor(this.ColorUtils.IsEnabledMessageCompanion);
            ((SomaTransactionsBinding) this.ColorUtilsCompanion.getValue()).IsEnabledMessageCompanion.setTextColor(this.ColorUtils.IsEnabledMessageCompanion);
        } else if (i == 2) {
            ((SomaTransactionsBinding) this.ColorUtilsCompanion.getValue()).IsEnabledMessage.setTextColor(this.ColorUtils.ColorUtils);
            ((SomaTransactionsBinding) this.ColorUtilsCompanion.getValue()).ColorUtils.setBackgroundColor(this.ColorUtils.ColorUtils);
            ((SomaTransactionsBinding) this.ColorUtilsCompanion.getValue()).IsEnabledMessageCompanion.setTextColor(this.ColorUtils.FlutterError);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            ((SomaTransactionsBinding) this.ColorUtilsCompanion.getValue()).IsEnabledMessage.setTextColor(this.ColorUtils.ColorUtilsCompanion);
            ((SomaTransactionsBinding) this.ColorUtilsCompanion.getValue()).ColorUtils.setBackgroundColor(this.ColorUtils.IsEnabledMessage);
            ((SomaTransactionsBinding) this.ColorUtilsCompanion.getValue()).IsEnabledMessageCompanion.setTextColor(this.ColorUtils.FlutterError);
        }
    }

    public final void IsEnabledMessage(WatcherHandler... p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        int length = p0.length;
        for (int i = 0; i <= 0; i++) {
            SomaCurrencyEditText.FlutterError(((SomaTransactionsBinding) this.ColorUtilsCompanion.getValue()).IsEnabledMessageCompanion, p0[0]);
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SomaTransactions somaTransactions, Action action, View view) {
        Function1<Action, Unit> function1;
        Intrinsics.checkNotNullParameter(somaTransactions, "");
        Intrinsics.checkNotNullParameter(action, "");
        Intrinsics.checkNotNullParameter(view, "");
        SomaTransactionsBinding somaTransactionsBinding = (SomaTransactionsBinding) somaTransactions.ColorUtilsCompanion.getValue();
        int i = WhenMappings.$EnumSwitchMapping$0[action.getOperation().ordinal()];
        if (i == 1) {
            SomaCurrencyEditText somaCurrencyEditText = somaTransactionsBinding.IsEnabledMessageCompanion;
            double value = action.getValue();
            NumberFormatterWatcher numberFormatterWatcher = somaCurrencyEditText.ColorUtilsCompanion;
            if (numberFormatterWatcher != null) {
                numberFormatterWatcher.IsEnabledMessageCompanion(value);
            }
        } else if (i == 2) {
            SomaCurrencyEditText somaCurrencyEditText2 = somaTransactionsBinding.IsEnabledMessageCompanion;
            double value2 = action.getValue();
            NumberFormatterWatcher numberFormatterWatcher2 = somaCurrencyEditText2.ColorUtilsCompanion;
            if (numberFormatterWatcher2 != null) {
                numberFormatterWatcher2.ColorUtils(value2);
            }
        } else if (i == 3) {
            SomaCurrencyEditText somaCurrencyEditText3 = somaTransactionsBinding.IsEnabledMessageCompanion;
            double value3 = action.getValue();
            NumberFormatterWatcher numberFormatterWatcher3 = somaCurrencyEditText3.ColorUtilsCompanion;
            if (numberFormatterWatcher3 != null) {
                numberFormatterWatcher3.FlutterError(value3);
            }
        } else if (i == 4) {
            SomaCurrencyEditText somaCurrencyEditText4 = somaTransactionsBinding.IsEnabledMessageCompanion;
            double value4 = action.getValue();
            NumberFormatterWatcher numberFormatterWatcher4 = somaCurrencyEditText4.ColorUtilsCompanion;
            if (numberFormatterWatcher4 != null) {
                numberFormatterWatcher4.IsEnabledMessage(value4);
            }
        } else if (i == 5) {
            ((SomaTransactionsBinding) somaTransactions.ColorUtilsCompanion.getValue()).ToggleMessageCompanion.setSelected(false);
            ((SomaTransactionsBinding) somaTransactions.ColorUtilsCompanion.getValue()).Messages_gKt.setSelected(false);
            ((SomaTransactionsBinding) somaTransactions.ColorUtilsCompanion.getValue()).WakelockPlusApi.setSelected(false);
            view.setSelected(true);
            SomaCurrencyEditText somaCurrencyEditText5 = somaTransactionsBinding.IsEnabledMessageCompanion;
            double value5 = action.getValue();
            NumberFormatterWatcher numberFormatterWatcher5 = somaCurrencyEditText5.ColorUtilsCompanion;
            if (numberFormatterWatcher5 != null) {
                numberFormatterWatcher5.IsEnabledMessage(value5);
            }
        }
        SomaTransactionsVO somaTransactionsVO = somaTransactions.viewObject;
        if (somaTransactionsVO != null && (function1 = somaTransactionsVO.ToggleMessageCompanion) != null) {
            function1.invoke(action);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void ColorUtils(SomaTransactions somaTransactions, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaTransactions, "");
            NumberFormatterWatcher numberFormatterWatcher = ((SomaTransactionsBinding) somaTransactions.ColorUtilsCompanion.getValue()).IsEnabledMessageCompanion.ColorUtilsCompanion;
            if (numberFormatterWatcher != null) {
                numberFormatterWatcher.IsEnabledMessage(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ void FlutterError(SomaTransactions somaTransactions) {
        Intrinsics.checkNotNullParameter(somaTransactions, "");
        somaTransactions.IsEnabledMessage();
    }

    public static /* synthetic */ SomaTransactionsBinding FlutterError(Context context, SomaTransactions somaTransactions) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(somaTransactions, "");
        return SomaTransactionsBinding.ColorUtilsCompanion(LayoutInflater.from(context), somaTransactions);
    }

    public final void IsEnabledMessage() {
        String str;
        SomaTransactionsVO somaTransactionsVO = this.viewObject;
        if (somaTransactionsVO == null || (str = somaTransactionsVO.IsEnabledMessageCompanion) == null) {
            return;
        }
        if (str.length() > 0) {
            setMessage(new SomaTransactionMessage(str, null, 0L, 6, null));
        } else {
            ((SomaTransactionsBinding) this.ColorUtilsCompanion.getValue()).IsEnabledMessage.setText("");
            ColorUtils(SomaTransactionMessageType.IsEnabledMessageCompanion);
        }
    }

    public final void setMessage(SomaTransactionMessage somaTransactionMessage) {
        Intrinsics.checkNotNullParameter(somaTransactionMessage, "");
        this.message = somaTransactionMessage;
        ColorUtils(somaTransactionMessage.IsEnabledMessageCompanion);
        ((SomaTransactionsBinding) this.ColorUtilsCompanion.getValue()).IsEnabledMessage.setText(somaTransactionMessage.ColorUtils);
        this.IsEnabledMessageCompanion.removeCallbacks(this.IsEnabledMessage);
        if (somaTransactionMessage.FlutterError != -1) {
            this.IsEnabledMessageCompanion.postDelayed(this.IsEnabledMessage, somaTransactionMessage.FlutterError);
        }
    }

    public final void setViewObject(SomaTransactionsVO somaTransactionsVO) {
        this.viewObject = somaTransactionsVO;
        SomaTransactionsVO somaTransactionsVO2 = this.viewObject;
        if (somaTransactionsVO2 != null) {
            ((SomaTransactionsBinding) this.ColorUtilsCompanion.getValue()).WakelockPlusApiCompanion.setText(somaTransactionsVO2.ColorUtilsCompanion);
            boolean z = somaTransactionsVO2.WakelockPlusApiCompanion;
            SomaTransactionsBinding somaTransactionsBinding = (SomaTransactionsBinding) this.ColorUtilsCompanion.getValue();
            Iterator it = CollectionsKt.listOf(somaTransactionsBinding.ToggleMessageCompanion, somaTransactionsBinding.Messages_gKt, somaTransactionsBinding.WakelockPlusApi, somaTransactionsBinding.ColorUtilsCompanion).iterator();
            while (it.hasNext()) {
                ((View) it.next()).setClickable(!z);
            }
            somaTransactionsBinding.IsEnabledMessageCompanion.setDisabledValue(z);
            this.FlutterError = z;
            SomaTransactionType somaTransactionType = somaTransactionsVO2.FlutterError;
            if (Intrinsics.areEqual(somaTransactionType, SomaTransactionType.Value.INSTANCE)) {
                ((SomaTransactionsBinding) this.ColorUtilsCompanion.getValue()).IsEnabledMessageCompanion.settFormat(0, 2);
            } else if (Intrinsics.areEqual(somaTransactionType, SomaTransactionType.Unit.INSTANCE)) {
                ((SomaTransactionsBinding) this.ColorUtilsCompanion.getValue()).IsEnabledMessageCompanion.settFormat(0, 0);
                ((SomaTransactionsBinding) this.ColorUtilsCompanion.getValue()).ToggleMessage.setText(getContext().getString(R.string.ColorUtils));
            } else if (Intrinsics.areEqual(somaTransactionType, SomaTransactionType.Custom.INSTANCE)) {
                if (somaTransactionsVO2.Messages_gKt) {
                    ((SomaTransactionsBinding) this.ColorUtilsCompanion.getValue()).IsEnabledMessageCompanion.settFormat(0, 2);
                } else {
                    ((SomaTransactionsBinding) this.ColorUtilsCompanion.getValue()).IsEnabledMessageCompanion.settFormat(0, 0);
                }
                ((SomaTransactionsBinding) this.ColorUtilsCompanion.getValue()).ToggleMessage.setText(somaTransactionsVO2.ColorUtils);
            } else {
                throw new NoWhenBranchMatchedException();
            }
            SomaTransactionsBinding somaTransactionsBinding2 = (SomaTransactionsBinding) this.ColorUtilsCompanion.getValue();
            SomaTransactionActionsVO somaTransactionActionsVO = somaTransactionsVO2.WakelockPlusApi;
            if (somaTransactionActionsVO != null) {
                Action action = somaTransactionActionsVO.ColorUtilsCompanion;
                SomaValueActionButton somaValueActionButton = somaTransactionsBinding2.ToggleMessageCompanion;
                Intrinsics.checkNotNullExpressionValue(somaValueActionButton, "");
                IsEnabledMessageCompanion(action, somaValueActionButton);
                Action action2 = somaTransactionActionsVO.FlutterError;
                if (action2 != null) {
                    SomaValueActionButton somaValueActionButton2 = somaTransactionsBinding2.Messages_gKt;
                    Intrinsics.checkNotNullExpressionValue(somaValueActionButton2, "");
                    IsEnabledMessageCompanion(action2, somaValueActionButton2);
                    SomaValueActionButton somaValueActionButton3 = somaTransactionsBinding2.Messages_gKt;
                    Intrinsics.checkNotNullExpressionValue(somaValueActionButton3, "");
                    ViewExtentionKt.FlutterError(somaValueActionButton3);
                } else {
                    SomaValueActionButton somaValueActionButton4 = somaTransactionsBinding2.Messages_gKt;
                    Intrinsics.checkNotNullExpressionValue(somaValueActionButton4, "");
                    ViewExtentionKt.IsEnabledMessageCompanion(somaValueActionButton4);
                }
                Action action3 = somaTransactionActionsVO.ColorUtils;
                SomaValueActionButton somaValueActionButton5 = somaTransactionsBinding2.WakelockPlusApi;
                Intrinsics.checkNotNullExpressionValue(somaValueActionButton5, "");
                IsEnabledMessageCompanion(action3, somaValueActionButton5);
                SomaValueActionButton somaValueActionButton6 = somaTransactionsBinding2.ToggleMessageCompanion;
                Intrinsics.checkNotNullExpressionValue(somaValueActionButton6, "");
                ViewExtentionKt.FlutterError(somaValueActionButton6);
                SomaValueActionButton somaValueActionButton7 = somaTransactionsBinding2.WakelockPlusApi;
                Intrinsics.checkNotNullExpressionValue(somaValueActionButton7, "");
                ViewExtentionKt.FlutterError(somaValueActionButton7);
            }
        }
        IsEnabledMessage();
        SomaCurrencyEditText somaCurrencyEditText = ((SomaTransactionsBinding) this.ColorUtilsCompanion.getValue()).IsEnabledMessageCompanion;
        SomaTransactionsVO somaTransactionsVO3 = this.viewObject;
        double d = somaTransactionsVO3 != null ? somaTransactionsVO3.IsEnabledMessage : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        NumberFormatterWatcher numberFormatterWatcher = somaCurrencyEditText.ColorUtilsCompanion;
        if (numberFormatterWatcher != null) {
            numberFormatterWatcher.IsEnabledMessage(d);
        }
    }

    public final SomaTransactionsVO getViewObject() {
        return this.viewObject;
    }

    public final SomaTransactionMessage getMessage() {
        return this.message;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaTransactions(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Action.Operation.values().length];
            try {
                iArr[Action.Operation.PLUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Action.Operation.MINUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Action.Operation.DIVIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Action.Operation.REPLACE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Action.Operation.SELECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SomaTransactionMessageType.values().length];
            try {
                iArr2[SomaTransactionMessageType.ColorUtils.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[SomaTransactionMessageType.FlutterError.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[SomaTransactionMessageType.IsEnabledMessageCompanion.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaTransactions(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaTransactions(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
