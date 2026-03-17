package br.com.xpinc.stock.widget.input.options;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.stock.commons.extensions.ContextExtensionKt;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.databinding.InputBottomSheetOptionsBinding;
import br.com.xpinc.stock.widget.input.options.OptionsBottomSheetDialog;
import br.com.xpinc.stock.widget.input.options.model.BottomSheetOption;
import com.dynatrace.android.callback.Callback;
import com.facetec.sdk.fp;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u000b\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\f\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R*\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010 \u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR*\u0010#\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR6\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020'0&8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010/\u001a\u0004\u0018\u00010.8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u00105\u001a\u0004\u0018\u00010.8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u00100\u001a\u0004\b6\u00102\"\u0004\b7\u00104R0\u00109\u001a\u0010\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\b\u0018\u0001088\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R*\u0010@\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010?8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E"}, d2 = {"Lbr/com/xpinc/stock/widget/input/options/InputBottomSheetOptionsView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "IsEnabledMessageCompanion", "()V", "FlutterError", "IsEnabledMessage", "", "enabled", "setEnabled", "(Z)V", "ColorUtilsCompanion", "()Z", "Lbr/com/xpinc/stock/widget/databinding/InputBottomSheetOptionsBinding;", "ColorUtils", "Lbr/com/xpinc/stock/widget/databinding/InputBottomSheetOptionsBinding;", "Lbr/com/xpinc/stock/widget/input/options/OptionsBottomSheetDialog;", "Lbr/com/xpinc/stock/widget/input/options/OptionsBottomSheetDialog;", "", "value", "dialogTittle", "Ljava/lang/String;", "getDialogTittle", "()Ljava/lang/String;", "setDialogTittle", "(Ljava/lang/String;)V", "hintText", "getHintText", "setHintText", "text", "getText", "setText", "", "Lbr/com/xpinc/stock/widget/input/options/model/BottomSheetOption;", "options", "Ljava/util/List;", "getOptions", "()Ljava/util/List;", "setOptions", "(Ljava/util/List;)V", "Landroid/content/res/ColorStateList;", "hintColor", "Landroid/content/res/ColorStateList;", "getHintColor", "()Landroid/content/res/ColorStateList;", "setHintColor", "(Landroid/content/res/ColorStateList;)V", "textColor", "getTextColor", "setTextColor", "Lkotlin/Function1;", "onOptionSelected", "Lkotlin/jvm/functions/Function1;", "getOnOptionSelected", "()Lkotlin/jvm/functions/Function1;", "setOnOptionSelected", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "onShowDialog", "Lkotlin/jvm/functions/Function0;", "getOnShowDialog", "()Lkotlin/jvm/functions/Function0;", "setOnShowDialog", "(Lkotlin/jvm/functions/Function0;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InputBottomSheetOptionsView extends ConstraintLayout {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private InputBottomSheetOptionsBinding FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private OptionsBottomSheetDialog IsEnabledMessage;
    private String dialogTittle;
    private ColorStateList hintColor;
    private String hintText;
    private Function1<? super BottomSheetOption, Unit> onOptionSelected;
    private Function0<Unit> onShowDialog;
    private List<BottomSheetOption> options;
    private String text;
    private ColorStateList textColor;

    public static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i3;
        int i9 = ~(i7 | i8);
        int i10 = (~(i7 | i6)) | i9;
        int i11 = (~((~i6) | i7 | i3)) | (~(i8 | i2));
        int i12 = i2 + i3 + i4 + (531708263 * i) + ((-608630064) * i5);
        int i13 = i12 * i12;
        int i14 = (i2 * (-228234701)) + 730857472 + ((-228234701) * i3) + (i9 * (-1010133554)) + (i10 * (-1010133554)) + ((-1010133554) * i11) + ((-1238368256) * i4) + ((-45088768) * i) + ((-419430400) * i5) + ((-1471938560) * i13);
        int i15 = ((i2 * (-1679524527)) - 150938974) + (i3 * (-1679524527)) + (i9 * 282) + (i10 * 282) + (i11 * 282) + (i4 * (-1679524245)) + (i * (-166744051)) + (i5 * 2062148848) + (i13 * (-865337344));
        return i14 + ((i15 * i15) * (-1617166336)) != 1 ? FlutterError(objArr) : ColorUtilsCompanion(objArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputBottomSheetOptionsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        String str = "";
        Intrinsics.checkNotNullParameter(context, "");
        this.dialogTittle = new String();
        this.hintText = new String();
        this.text = new String();
        this.options = CollectionsKt.emptyList();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26, 0, 0);
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi21);
            setDialogTittle(string == null ? "" : string);
            this.hintColor = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.MediaDescriptionCompat);
            String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.MediaBrowserCompatSubscriptionCallback);
            if (string2 == null) {
                int i = IsEnabledMessageCompanion + 85;
                FlutterError = i % 128;
                if (i % 2 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                int i2 = 2 % 2;
            } else {
                str = string2;
            }
            setHintText(str);
            this.textColor = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.MediaDescriptionCompat1);
            typedArrayObtainStyledAttributes.recycle();
            int i3 = FlutterError + 115;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
        }
        IsEnabledMessageCompanion();
    }

    public final void setHintText(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        IsEnabledMessageCompanion = i2 % 128;
        InputBottomSheetOptionsBinding inputBottomSheetOptionsBinding = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.hintText = str;
            ColorUtilsCompanion();
            inputBottomSheetOptionsBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        this.hintText = str;
        if (ColorUtilsCompanion()) {
            InputBottomSheetOptionsBinding inputBottomSheetOptionsBinding2 = this.FlutterError;
            if (inputBottomSheetOptionsBinding2 == null) {
                int i3 = FlutterError + 9;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i5 = FlutterError + 33;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            } else {
                inputBottomSheetOptionsBinding = inputBottomSheetOptionsBinding2;
            }
            inputBottomSheetOptionsBinding.IsEnabledMessageCompanion.setText(str);
            int i7 = IsEnabledMessageCompanion + 61;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        }
        int i9 = IsEnabledMessageCompanion + 103;
        FlutterError = i9 % 128;
        if (i9 % 2 != 0) {
            int i10 = 3 / 0;
        }
    }

    public final void setText(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessageCompanion = i2 % 128;
        InputBottomSheetOptionsBinding inputBottomSheetOptionsBinding = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.text = str;
            ColorUtilsCompanion();
            inputBottomSheetOptionsBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        this.text = str;
        if (ColorUtilsCompanion()) {
            InputBottomSheetOptionsBinding inputBottomSheetOptionsBinding2 = this.FlutterError;
            if (inputBottomSheetOptionsBinding2 == null) {
                int i3 = FlutterError + 17;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                if (i4 == 0) {
                    int i5 = 65 / 0;
                }
            } else {
                inputBottomSheetOptionsBinding = inputBottomSheetOptionsBinding2;
            }
            inputBottomSheetOptionsBinding.FlutterError.setText(str);
        }
    }

    public final void setOptions(List<BottomSheetOption> list) {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(list, "");
            this.options = list;
            if (!list.isEmpty()) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(list, "");
            this.options = list;
            if (!(!list.isEmpty())) {
                return;
            }
        }
        OptionsBottomSheetDialog optionsBottomSheetDialog = this.IsEnabledMessage;
        Object obj = null;
        if (optionsBottomSheetDialog == null) {
            int i3 = IsEnabledMessageCompanion + 41;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            optionsBottomSheetDialog = null;
        }
        optionsBottomSheetDialog.ColorUtilsCompanion(list);
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            int i5 = FlutterError + 113;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            Object next = it.next();
            if (((BottomSheetOption) next).isChecked()) {
                obj = next;
                break;
            }
        }
        BottomSheetOption bottomSheetOption = (BottomSheetOption) obj;
        if (bottomSheetOption != null) {
            setText(bottomSheetOption.getTitle());
        }
    }

    private void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        this.FlutterError = InputBottomSheetOptionsBinding.IsEnabledMessage(ContextExtensionKt.IsEnabledMessageCompanion(context), this);
        IsEnabledMessage();
        FlutterError();
        int i4 = IsEnabledMessageCompanion + 79;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessage(br.com.xpinc.stock.widget.input.options.InputBottomSheetOptionsView r4, br.com.xpinc.stock.widget.input.options.model.BottomSheetOption r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.input.options.InputBottomSheetOptionsView.FlutterError
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.input.options.InputBottomSheetOptionsView.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            br.com.xpinc.stock.widget.databinding.InputBottomSheetOptionsBinding r1 = r4.FlutterError
            r3 = 9
            int r3 = r3 / 0
            if (r1 != 0) goto L2d
            goto L29
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            br.com.xpinc.stock.widget.databinding.InputBottomSheetOptionsBinding r1 = r4.FlutterError
            if (r1 != 0) goto L2d
        L29:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r1 = 0
        L2d:
            com.xpinc.soma.typography.SomaTextView r1 = r1.FlutterError
            java.lang.String r2 = r5.getTitle()
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r1.setText(r2)
            kotlin.jvm.functions.Function1<? super br.com.xpinc.stock.widget.input.options.model.BottomSheetOption, kotlin.Unit> r4 = r4.onOptionSelected
            if (r4 == 0) goto L48
            r4.invoke(r5)
            int r4 = br.com.xpinc.stock.widget.input.options.InputBottomSheetOptionsView.FlutterError
            int r4 = r4 + 3
            int r5 = r4 % 128
            br.com.xpinc.stock.widget.input.options.InputBottomSheetOptionsView.IsEnabledMessageCompanion = r5
            int r4 = r4 % r0
        L48:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.input.options.InputBottomSheetOptionsView.IsEnabledMessage(br.com.xpinc.stock.widget.input.options.InputBottomSheetOptionsView, br.com.xpinc.stock.widget.input.options.model.BottomSheetOption):kotlin.Unit");
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        InputBottomSheetOptionsView inputBottomSheetOptionsView = (InputBottomSheetOptionsView) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(inputBottomSheetOptionsView, "");
            Function0<Unit> function0 = inputBottomSheetOptionsView.onShowDialog;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(inputBottomSheetOptionsView, "");
        Function0<Unit> function02 = inputBottomSheetOptionsView.onShowDialog;
        if (function02 != null) {
            int i3 = FlutterError + 107;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            function02.invoke();
            if (i4 == 0) {
                int i5 = 58 / 0;
            }
        }
        Unit unit = Unit.INSTANCE;
        int i6 = IsEnabledMessageCompanion + 25;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return unit;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        this.IsEnabledMessage = new OptionsBottomSheetDialog.Builder(context).ColorUtils(this.dialogTittle).IsEnabledMessageCompanion(this.options).ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.stock.widget.input.options.InputBottomSheetOptionsView$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 21;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) InputBottomSheetOptionsView.IsEnabledMessageCompanion(new Object[]{this.ColorUtilsCompanion, (BottomSheetOption) obj}, fp.AnonymousClass4.ColorUtils(), -1875362627, 1875362627, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
                int i5 = IsEnabledMessage + 9;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 51 / 0;
                }
                return unit;
            }
        }).ColorUtils(new Function0() { // from class: br.com.xpinc.stock.widget.input.options.InputBottomSheetOptionsView$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unitIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = FlutterError + 57;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    unitIsEnabledMessageCompanion = InputBottomSheetOptionsView.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
                    int i4 = 56 / 0;
                } else {
                    unitIsEnabledMessageCompanion = InputBottomSheetOptionsView.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
                }
                int i5 = FlutterError + 113;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }).IsEnabledMessageCompanion();
        int i2 = FlutterError + 113;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void ColorUtilsCompanion(br.com.xpinc.stock.widget.input.options.InputBottomSheetOptionsView r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.input.options.InputBottomSheetOptionsView.IsEnabledMessageCompanion
            int r1 = r1 + 117
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.input.options.InputBottomSheetOptionsView.FlutterError = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            br.com.xpinc.stock.widget.input.options.OptionsBottomSheetDialog r3 = r3.IsEnabledMessage
            r1 = 51
            int r1 = r1 / 0
            if (r3 != 0) goto L27
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            br.com.xpinc.stock.widget.input.options.OptionsBottomSheetDialog r3 = r3.IsEnabledMessage
            if (r3 != 0) goto L27
        L23:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r3 = 0
        L27:
            r3.ColorUtils()
            int r3 = br.com.xpinc.stock.widget.input.options.InputBottomSheetOptionsView.FlutterError
            int r3 = r3 + 15
            int r1 = r3 % 128
            br.com.xpinc.stock.widget.input.options.InputBottomSheetOptionsView.IsEnabledMessageCompanion = r1
            int r3 = r3 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.input.options.InputBottomSheetOptionsView.ColorUtilsCompanion(br.com.xpinc.stock.widget.input.options.InputBottomSheetOptionsView):void");
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessageCompanion = i2 % 128;
        InputBottomSheetOptionsBinding inputBottomSheetOptionsBinding = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        ColorStateList colorStateList = this.hintColor;
        if (colorStateList != null) {
            InputBottomSheetOptionsBinding inputBottomSheetOptionsBinding2 = this.FlutterError;
            if (inputBottomSheetOptionsBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = FlutterError + 89;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                inputBottomSheetOptionsBinding2 = null;
            }
            inputBottomSheetOptionsBinding2.IsEnabledMessageCompanion.setTextColor(colorStateList);
        }
        ColorStateList colorStateList2 = this.textColor;
        if (colorStateList2 != null) {
            InputBottomSheetOptionsBinding inputBottomSheetOptionsBinding3 = this.FlutterError;
            if (inputBottomSheetOptionsBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                inputBottomSheetOptionsBinding3 = null;
            }
            inputBottomSheetOptionsBinding3.ColorUtilsCompanion.setImageTintList(colorStateList2);
            InputBottomSheetOptionsBinding inputBottomSheetOptionsBinding4 = this.FlutterError;
            if (inputBottomSheetOptionsBinding4 == null) {
                int i5 = FlutterError + 31;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i6 = 97 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
                inputBottomSheetOptionsBinding4 = null;
            }
            inputBottomSheetOptionsBinding4.FlutterError.setTextColor(colorStateList2);
            int i7 = FlutterError + 51;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        InputBottomSheetOptionsBinding inputBottomSheetOptionsBinding5 = this.FlutterError;
        if (inputBottomSheetOptionsBinding5 == null) {
            int i9 = FlutterError + 101;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i11 = IsEnabledMessageCompanion + 65;
            FlutterError = i11 % 128;
            int i12 = i11 % 2;
            inputBottomSheetOptionsBinding5 = null;
        }
        inputBottomSheetOptionsBinding5.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.input.options.InputBottomSheetOptionsView$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i13 = 2 % 2;
                int i14 = ColorUtilsCompanion + 67;
                ColorUtils = i14 % 128;
                if (i14 % 2 != 0) {
                    InputBottomSheetOptionsView.ColorUtils(this.IsEnabledMessage, view);
                    int i15 = 70 / 0;
                } else {
                    InputBottomSheetOptionsView.ColorUtils(this.IsEnabledMessage, view);
                }
                int i16 = ColorUtilsCompanion + 13;
                ColorUtils = i16 % 128;
                int i17 = i16 % 2;
            }
        });
        InputBottomSheetOptionsBinding inputBottomSheetOptionsBinding6 = this.FlutterError;
        if (inputBottomSheetOptionsBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i13 = FlutterError + 101;
            IsEnabledMessageCompanion = i13 % 128;
            int i14 = i13 % 2;
            inputBottomSheetOptionsBinding6 = null;
        }
        inputBottomSheetOptionsBinding6.IsEnabledMessageCompanion.setText(this.hintText);
        InputBottomSheetOptionsBinding inputBottomSheetOptionsBinding7 = this.FlutterError;
        if (inputBottomSheetOptionsBinding7 == null) {
            int i15 = IsEnabledMessageCompanion + 71;
            FlutterError = i15 % 128;
            if (i15 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            inputBottomSheetOptionsBinding = inputBottomSheetOptionsBinding7;
        }
        inputBottomSheetOptionsBinding.FlutterError.setText(this.text);
    }

    @Override // android.view.View
    public final void setEnabled(boolean enabled) {
        int i = 2 % 2;
        super.setEnabled(enabled);
        if (!ColorUtilsCompanion()) {
            return;
        }
        InputBottomSheetOptionsBinding inputBottomSheetOptionsBinding = this.FlutterError;
        InputBottomSheetOptionsBinding inputBottomSheetOptionsBinding2 = null;
        if (inputBottomSheetOptionsBinding == null) {
            int i2 = FlutterError + 15;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            inputBottomSheetOptionsBinding = null;
        }
        inputBottomSheetOptionsBinding.IsEnabledMessageCompanion.setEnabled(enabled);
        InputBottomSheetOptionsBinding inputBottomSheetOptionsBinding3 = this.FlutterError;
        if (inputBottomSheetOptionsBinding3 == null) {
            int i3 = FlutterError + 77;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            inputBottomSheetOptionsBinding3 = null;
        }
        inputBottomSheetOptionsBinding3.FlutterError.setEnabled(enabled);
        InputBottomSheetOptionsBinding inputBottomSheetOptionsBinding4 = this.FlutterError;
        if (inputBottomSheetOptionsBinding4 == null) {
            int i5 = FlutterError + 49;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i7 = FlutterError + 27;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        } else {
            inputBottomSheetOptionsBinding2 = inputBottomSheetOptionsBinding4;
        }
        inputBottomSheetOptionsBinding2.ColorUtilsCompanion.setEnabled(enabled);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        InputBottomSheetOptionsView inputBottomSheetOptionsView = (InputBottomSheetOptionsView) objArr[0];
        BottomSheetOption bottomSheetOption = (BottomSheetOption) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(inputBottomSheetOptionsView, bottomSheetOption);
        }
        IsEnabledMessage(inputBottomSheetOptionsView, bottomSheetOption);
        throw null;
    }

    public final void setTextColor(ColorStateList colorStateList) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 67;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.textColor = colorStateList;
        int i5 = i2 + 23;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setOnShowDialog(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 9;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.onShowDialog = function0;
        int i5 = i2 + 33;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setOnOptionSelected(Function1<? super BottomSheetOption, Unit> function1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.onOptionSelected = function1;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setHintColor(ColorStateList colorStateList) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.hintColor = colorStateList;
        int i5 = i3 + 41;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setDialogTittle(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.dialogTittle = str;
        if (i3 != 0) {
            int i4 = 85 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 23;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ColorStateList getTextColor() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 101;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ColorStateList colorStateList = this.textColor;
        int i5 = i2 + 5;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return colorStateList;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 33;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.text;
        int i5 = i2 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 68 / 0;
        }
        return str;
    }

    public final List<BottomSheetOption> getOptions() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<BottomSheetOption> list = this.options;
        int i4 = i3 + 27;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final Function0<Unit> getOnShowDialog() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Function0<Unit> function0 = this.onShowDialog;
        int i5 = i3 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return function0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function1<BottomSheetOption, Unit> getOnOptionSelected() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.onOptionSelected;
        int i5 = i3 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }

    public final String getHintText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.hintText;
        int i4 = i3 + 25;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final ColorStateList getHintColor() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        ColorStateList colorStateList = this.hintColor;
        int i4 = i3 + 91;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return colorStateList;
    }

    public final String getDialogTittle() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.dialogTittle;
        int i5 = i3 + 79;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    private static final Unit IsEnabledMessage(InputBottomSheetOptionsView inputBottomSheetOptionsView) {
        return (Unit) IsEnabledMessageCompanion(new Object[]{inputBottomSheetOptionsView}, fp.AnonymousClass4.ColorUtils(), 732633517, -732633516, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    private final boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 103;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.FlutterError != null;
        int i5 = i2 + 19;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ void ColorUtilsCompanion(InputBottomSheetOptionsView inputBottomSheetOptionsView, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtilsCompanion(inputBottomSheetOptionsView);
            } else {
                ColorUtilsCompanion(inputBottomSheetOptionsView);
                Callback.onClick_exit();
                throw null;
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(InputBottomSheetOptionsView inputBottomSheetOptionsView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        Unit unit = (Unit) IsEnabledMessageCompanion(new Object[]{inputBottomSheetOptionsView}, fp.AnonymousClass4.ColorUtils(), 732633517, -732633516, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
        int i3 = FlutterError + 91;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    public static /* synthetic */ void ColorUtils(InputBottomSheetOptionsView inputBottomSheetOptionsView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(inputBottomSheetOptionsView, view);
        int i4 = FlutterError + 13;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 65 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtils(InputBottomSheetOptionsView inputBottomSheetOptionsView, BottomSheetOption bottomSheetOption) {
        return (Unit) IsEnabledMessageCompanion(new Object[]{inputBottomSheetOptionsView, bottomSheetOption}, fp.AnonymousClass4.ColorUtils(), -1875362627, 1875362627, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }
}
