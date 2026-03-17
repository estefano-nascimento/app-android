package br.com.xpinc.financecomponenents.recycler;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.databinding.InputValueBinding;
import br.com.xpinc.financecomponenents.recycler.InputMoneyType;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.textfield.SomaCurrencyEditText;
import com.xpinc.soma.textfield.watcher.WatcherHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0013\u001a\u00020\u00178\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR*\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010$\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0014\u0010\u0016\u001a\u00020*8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010+"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/InputMoneyValueView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "moneyText", "", "setMoneyText", "(Ljava/lang/String;)V", "Lcom/xpinc/soma/textfield/watcher/WatcherHandler;", "watcherHandler", "setupTextWatcher", "(Lcom/xpinc/soma/textfield/watcher/WatcherHandler;)V", "ColorUtils", "()V", "FlutterError", "ColorUtilsCompanion", "Lbr/com/xpinc/financecomponenents/databinding/InputValueBinding;", "Lbr/com/xpinc/financecomponenents/databinding/InputValueBinding;", "IsEnabledMessage", "()Lbr/com/xpinc/financecomponenents/databinding/InputValueBinding;", "", "value", "canEditValue", "Z", "getCanEditValue", "()Z", "setCanEditValue", "(Z)V", "Lbr/com/xpinc/financecomponenents/recycler/InputMoneyType;", "inputType", "Lbr/com/xpinc/financecomponenents/recycler/InputMoneyType;", "getInputType", "()Lbr/com/xpinc/financecomponenents/recycler/InputMoneyType;", "setInputType", "(Lbr/com/xpinc/financecomponenents/recycler/InputMoneyType;)V", "Lbr/com/xpinc/financecomponenents/recycler/InputMoneyValueView$generalInputMoneyWatcher$1;", "Lbr/com/xpinc/financecomponenents/recycler/InputMoneyValueView$generalInputMoneyWatcher$1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InputMoneyValueView extends LinearLayout {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final InputValueBinding ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final InputMoneyValueView$generalInputMoneyWatcher$1 ColorUtilsCompanion;
    private boolean canEditValue;
    private InputMoneyType inputType;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InputMoneyValueView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ColorUtilsCompanion + 65;
            IsEnabledMessage = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i4 = ColorUtilsCompanion + 65;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r5v4, types: [br.com.xpinc.financecomponenents.recycler.InputMoneyValueView$generalInputMoneyWatcher$1] */
    public InputMoneyValueView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        InputValueBinding inputValueBindingIsEnabledMessage = InputValueBinding.IsEnabledMessage(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(inputValueBindingIsEnabledMessage, "");
        this.ColorUtils = inputValueBindingIsEnabledMessage;
        this.inputType = InputMoneyType.IsEnabledMessage;
        this.ColorUtilsCompanion = new TextWatcher() { // from class: br.com.xpinc.financecomponenents.recycler.InputMoneyValueView$generalInputMoneyWatcher$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            /* JADX WARN: Removed duplicated region for block: B:10:0x0055 A[PHI: r0
              0x0055: PHI (r0v9 androidx.appcompat.widget.AppCompatImageView) = (r0v6 androidx.appcompat.widget.AppCompatImageView), (r0v12 androidx.appcompat.widget.AppCompatImageView) binds: [B:8:0x003b, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:9:0x003d A[PHI: r0 r4
              0x003d: PHI (r0v7 androidx.appcompat.widget.AppCompatImageView) = (r0v6 androidx.appcompat.widget.AppCompatImageView), (r0v12 androidx.appcompat.widget.AppCompatImageView) binds: [B:8:0x003b, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
              0x003d: PHI (r4v4 com.xpinc.soma.textfield.watcher.NumberFormatterWatcher) = 
              (r4v3 com.xpinc.soma.textfield.watcher.NumberFormatterWatcher)
              (r4v11 com.xpinc.soma.textfield.watcher.NumberFormatterWatcher)
             binds: [B:8:0x003b, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // android.text.TextWatcher
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void afterTextChanged(android.text.Editable r9) {
                /*
                    r8 = this;
                    r9 = 2
                    int r0 = r9 % r9
                    int r0 = br.com.xpinc.financecomponenents.recycler.InputMoneyValueView$generalInputMoneyWatcher$1.ColorUtils
                    int r0 = r0 + 95
                    int r1 = r0 % 128
                    br.com.xpinc.financecomponenents.recycler.InputMoneyValueView$generalInputMoneyWatcher$1.IsEnabledMessage = r1
                    int r0 = r0 % r9
                    r1 = 0
                    r2 = 0
                    if (r0 == 0) goto L29
                    br.com.xpinc.financecomponenents.recycler.InputMoneyValueView r0 = r8.IsEnabledMessageCompanion
                    br.com.xpinc.financecomponenents.databinding.InputValueBinding r0 = r0.IsEnabledMessage()
                    androidx.appcompat.widget.AppCompatImageView r0 = r0.ColorUtilsCompanion
                    br.com.xpinc.financecomponenents.recycler.InputMoneyValueView r4 = r8.IsEnabledMessageCompanion
                    br.com.xpinc.financecomponenents.databinding.InputValueBinding r4 = r4.IsEnabledMessage()
                    com.xpinc.soma.textfield.SomaCurrencyEditText r4 = r4.IsEnabledMessageCompanion
                    com.xpinc.soma.textfield.watcher.NumberFormatterWatcher r4 = r4.ColorUtilsCompanion
                    r5 = 14
                    int r5 = r5 / r1
                    if (r4 == 0) goto L55
                    goto L3d
                L29:
                    br.com.xpinc.financecomponenents.recycler.InputMoneyValueView r0 = r8.IsEnabledMessageCompanion
                    br.com.xpinc.financecomponenents.databinding.InputValueBinding r0 = r0.IsEnabledMessage()
                    androidx.appcompat.widget.AppCompatImageView r0 = r0.ColorUtilsCompanion
                    br.com.xpinc.financecomponenents.recycler.InputMoneyValueView r4 = r8.IsEnabledMessageCompanion
                    br.com.xpinc.financecomponenents.databinding.InputValueBinding r4 = r4.IsEnabledMessage()
                    com.xpinc.soma.textfield.SomaCurrencyEditText r4 = r4.IsEnabledMessageCompanion
                    com.xpinc.soma.textfield.watcher.NumberFormatterWatcher r4 = r4.ColorUtilsCompanion
                    if (r4 == 0) goto L55
                L3d:
                    com.xpinc.soma.textfield.SomaCurrencyEditText r5 = r4.ColorUtilsCompanion
                    android.text.Editable r5 = r5.getText()
                    java.lang.String r5 = java.lang.String.valueOf(r5)
                    double r4 = r4.ColorUtils(r5)
                    int r6 = br.com.xpinc.financecomponenents.recycler.InputMoneyValueView$generalInputMoneyWatcher$1.ColorUtils
                    int r6 = r6 + 11
                    int r7 = r6 % 128
                    br.com.xpinc.financecomponenents.recycler.InputMoneyValueView$generalInputMoneyWatcher$1.IsEnabledMessage = r7
                    int r6 = r6 % r9
                    goto L56
                L55:
                    r4 = r2
                L56:
                    int r9 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                    if (r9 <= 0) goto L63
                    br.com.xpinc.financecomponenents.recycler.InputMoneyValueView r9 = r8.IsEnabledMessageCompanion
                    boolean r9 = r9.getCanEditValue()
                    if (r9 == 0) goto L63
                    goto L65
                L63:
                    r1 = 8
                L65:
                    r0.setVisibility(r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.recycler.InputMoneyValueView$generalInputMoneyWatcher$1.afterTextChanged(android.text.Editable):void");
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 77;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 73;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.IMediaControllerCallbackStubProxy);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setCanEditValue(typedArrayObtainStyledAttributes.getBoolean(R.styleable.IMediaSession, false));
        int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.IMediaControllerCallback_Parcel, 0);
        InputMoneyType.Companion companion = InputMoneyType.INSTANCE;
        InputMoneyType inputMoneyTypeColorUtils = InputMoneyType.Companion.ColorUtils(Integer.valueOf(i2));
        if (inputMoneyTypeColorUtils != null) {
            setInputType(inputMoneyTypeColorUtils);
            int i3 = ColorUtilsCompanion + 49;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
        }
        typedArrayObtainStyledAttributes.recycle();
        ColorUtils();
        int i6 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setCanEditValue(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.canEditValue = z;
            ColorUtils();
        } else {
            this.canEditValue = z;
            ColorUtils();
            int i3 = 99 / 0;
        }
    }

    public final void setInputType(InputMoneyType inputMoneyType) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(inputMoneyType, "");
            this.inputType = inputMoneyType;
            ColorUtils();
        } else {
            Intrinsics.checkNotNullParameter(inputMoneyType, "");
            this.inputType = inputMoneyType;
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setMoneyText(String moneyText) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(moneyText, "");
        this.ColorUtils.IsEnabledMessageCompanion.setText(moneyText);
        int i4 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setupTextWatcher(WatcherHandler watcherHandler) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watcherHandler, "");
            SomaCurrencyEditText.FlutterError(this.ColorUtils.IsEnabledMessageCompanion, watcherHandler);
        } else {
            Intrinsics.checkNotNullParameter(watcherHandler, "");
            SomaCurrencyEditText.FlutterError(this.ColorUtils.IsEnabledMessageCompanion, watcherHandler);
            int i3 = 21 / 0;
        }
    }

    private static final void ColorUtils(InputMoneyValueView inputMoneyValueView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(inputMoneyValueView, "");
            inputMoneyValueView.ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(inputMoneyValueView, "");
        inputMoneyValueView.ColorUtilsCompanion();
        int i3 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e A[PHI: r1
      0x002e: PHI (r1v7 int) = (r1v6 int), (r1v20 int) binds: [B:8:0x002c, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtils() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financecomponenents.recycler.InputMoneyValueView.IsEnabledMessage
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.recycler.InputMoneyValueView.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1e
            r4.FlutterError()
            br.com.xpinc.financecomponenents.recycler.InputMoneyType r1 = r4.inputType
            int[] r2 = br.com.xpinc.financecomponenents.recycler.InputMoneyValueView.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r2[r1]
            if (r1 == 0) goto L63
            goto L2e
        L1e:
            r4.FlutterError()
            br.com.xpinc.financecomponenents.recycler.InputMoneyType r1 = r4.inputType
            int[] r2 = br.com.xpinc.financecomponenents.recycler.InputMoneyValueView.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 1
            if (r1 == r2) goto L63
        L2e:
            int r2 = br.com.xpinc.financecomponenents.recycler.InputMoneyValueView.IsEnabledMessage
            int r2 = r2 + 107
            int r3 = r2 % 128
            br.com.xpinc.financecomponenents.recycler.InputMoneyValueView.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            if (r1 != r0) goto L5d
            int r3 = r3 + 37
            int r1 = r3 % 128
            br.com.xpinc.financecomponenents.recycler.InputMoneyValueView.IsEnabledMessage = r1
            int r3 = r3 % r0
            br.com.xpinc.financecomponenents.databinding.InputValueBinding r0 = r4.ColorUtils
            com.xpinc.soma.textfield.SomaCurrencyEditText r0 = r0.IsEnabledMessageCompanion
            br.com.xpinc.financecomponenents.recycler.InputMoneyValueView$generalInputMoneyWatcher$1 r1 = r4.ColorUtilsCompanion
            android.text.TextWatcher r1 = (android.text.TextWatcher) r1
            r0.removeTextChangedListener(r1)
            br.com.xpinc.financecomponenents.databinding.InputValueBinding r0 = r4.ColorUtils
            androidx.appcompat.widget.AppCompatImageView r0 = r0.ColorUtilsCompanion
            int r1 = br.com.xpinc.financecomponenents.R.drawable.ICustomTabsCallbackStub
            r0.setImageResource(r1)
            br.com.xpinc.financecomponenents.databinding.InputValueBinding r0 = r4.ColorUtils
            androidx.appcompat.widget.AppCompatImageView r0 = r0.ColorUtilsCompanion
            r1 = 0
            r0.setOnClickListener(r1)
            goto L83
        L5d:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L63:
            br.com.xpinc.financecomponenents.databinding.InputValueBinding r0 = r4.ColorUtils
            com.xpinc.soma.textfield.SomaCurrencyEditText r0 = r0.IsEnabledMessageCompanion
            br.com.xpinc.financecomponenents.recycler.InputMoneyValueView$generalInputMoneyWatcher$1 r1 = r4.ColorUtilsCompanion
            android.text.TextWatcher r1 = (android.text.TextWatcher) r1
            r0.addTextChangedListener(r1)
            br.com.xpinc.financecomponenents.databinding.InputValueBinding r0 = r4.ColorUtils
            androidx.appcompat.widget.AppCompatImageView r0 = r0.ColorUtilsCompanion
            int r1 = br.com.xpinc.financecomponenents.R.drawable.ICustomTabsCallbackDefault
            r0.setImageResource(r1)
            br.com.xpinc.financecomponenents.databinding.InputValueBinding r0 = r4.ColorUtils
            androidx.appcompat.widget.AppCompatImageView r0 = r0.ColorUtilsCompanion
            br.com.xpinc.financecomponenents.recycler.InputMoneyValueView$$ExternalSyntheticLambda0 r1 = new br.com.xpinc.financecomponenents.recycler.InputMoneyValueView$$ExternalSyntheticLambda0
            r1.<init>()
            r0.setOnClickListener(r1)
        L83:
            br.com.xpinc.financecomponenents.databinding.InputValueBinding r0 = r4.ColorUtils
            com.xpinc.soma.textfield.SomaCurrencyEditText r0 = r0.IsEnabledMessageCompanion
            boolean r1 = r4.canEditValue
            r0.setEnabled(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.recycler.InputMoneyValueView.ColorUtils():void");
    }

    private final void FlutterError() {
        int i = 2 % 2;
        if (this.canEditValue) {
            int i2 = ColorUtilsCompanion + 115;
            IsEnabledMessage = i2 % 128;
            (i2 % 2 == 0 ? this.ColorUtils : this.ColorUtils).ColorUtilsCompanion.setVisibility(0);
        } else {
            this.ColorUtils.ColorUtilsCompanion.setVisibility(8);
            int i3 = ColorUtilsCompanion + 19;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        }
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.IsEnabledMessageCompanion.removeTextChangedListener(this.ColorUtilsCompanion);
        this.ColorUtils.IsEnabledMessageCompanion.setText(getContext().getString(R.string.ICustomTabsCallbackStub));
        this.ColorUtils.IsEnabledMessageCompanion.addTextChangedListener(this.ColorUtilsCompanion);
        int i4 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final InputMoneyType getInputType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        InputMoneyType inputMoneyType = this.inputType;
        if (i3 == 0) {
            int i4 = 51 / 0;
        }
        return inputMoneyType;
    }

    public final boolean getCanEditValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 83;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        boolean z = this.canEditValue;
        int i4 = i2 + 79;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final InputValueBinding IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 101;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        InputValueBinding inputValueBinding = this.ColorUtils;
        int i5 = i2 + 115;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return inputValueBinding;
    }

    private static /* synthetic */ void IsEnabledMessage(InputMoneyValueView inputMoneyValueView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtils(inputMoneyValueView);
                Callback.onClick_exit();
            } else {
                ColorUtils(inputMoneyValueView);
                Callback.onClick_exit();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InputMoneyValueView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[InputMoneyType.values().length];
            try {
                iArr[InputMoneyType.ColorUtils.ordinal()] = 1;
                int i = IsEnabledMessageCompanion + 81;
                ColorUtils = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InputMoneyType.IsEnabledMessage.ordinal()] = 2;
                int i3 = IsEnabledMessageCompanion + 1;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InputMoneyValueView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void ColorUtils(InputMoneyValueView inputMoneyValueView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        IsEnabledMessage(inputMoneyValueView, view);
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}
