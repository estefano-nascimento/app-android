package br.com.xp.dynamic.component;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import br.com.xp.dynamic.data.model.TextInputVO;
import br.com.xp.dynamic.databinding.ViewDynamicFormatedInputBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.google.android.material.textfield.TextInputLayout;
import com.jakewharton.rxbinding2.InitialValueObservable;
import com.jakewharton.rxbinding2.widget.TextViewTextChangeEvent;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.math.BigDecimal;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001/B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\u000bR\u0016\u0010\r\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eRB\u0010\"\u001a\"\u0012\t\u0012\u00070 ¢\u0006\u0002\b!\u0012\u000b\u0012\t\u0018\u00010\u0018¢\u0006\u0002\b!\u0012\u0004\u0012\u00020\t\u0018\u00010\u001f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R.\u0010)\u001a\u0004\u0018\u00010(2\b\u0010\u0019\u001a\u0004\u0018\u00010(8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010."}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicCurrencyFormattedInputView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "_reporter", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;Landroid/content/Context;)V", "", "onAttachedToWindow", "()V", "onDetachedFromWindow", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lbr/com/xp/dynamic/databinding/ViewDynamicFormatedInputBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicFormatedInputBinding;", "", "isEditing", "Z", "Lio/reactivex/disposables/CompositeDisposable;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "setValue", "(Ljava/lang/String;)V", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "valueListener", "Lkotlin/jvm/functions/Function2;", "getValueListener", "()Lkotlin/jvm/functions/Function2;", "setValueListener", "(Lkotlin/jvm/functions/Function2;)V", "Lbr/com/xp/dynamic/data/model/TextInputVO;", "textInputVO", "Lbr/com/xp/dynamic/data/model/TextInputVO;", "getTextInputVO", "()Lbr/com/xp/dynamic/data/model/TextInputVO;", "setTextInputVO", "(Lbr/com/xp/dynamic/data/model/TextInputVO;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicCurrencyFormattedInputView extends LinearLayout {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static final String NUMBER_DEFAULT = "0";
    private ViewDynamicFormatedInputBinding binding;
    private final CompositeDisposable compositeDisposable;
    private boolean isEditing;
    private IReporter reporter;
    private TextInputVO textInputVO;
    private String value;
    private Function2<? super Double, ? super String, Unit> valueListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicCurrencyFormattedInputView(final Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.compositeDisposable = new CompositeDisposable();
        this.value = "";
        ViewDynamicFormatedInputBinding viewDynamicFormatedInputBindingIsEnabledMessageCompanion = ViewDynamicFormatedInputBinding.IsEnabledMessageCompanion(ContextExtensionKt.ColorUtils(context));
        this.binding = viewDynamicFormatedInputBindingIsEnabledMessageCompanion;
        addView(viewDynamicFormatedInputBindingIsEnabledMessageCompanion.IsEnabledMessage());
        EditText editText = this.binding.FlutterError.getEditText();
        if (editText != null) {
            editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: br.com.xp.dynamic.component.XPDynamicCurrencyFormattedInputView$$ExternalSyntheticLambda1
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 85;
                    ColorUtils = i3 % 128;
                    if (i3 % 2 != 0) {
                        XPDynamicCurrencyFormattedInputView.$r8$lambda$SEcGO5S_V0or7tVwFaF5hl6AIdU(context, textView, i, keyEvent);
                        throw null;
                    }
                    boolean z$r8$lambda$SEcGO5S_V0or7tVwFaF5hl6AIdU = XPDynamicCurrencyFormattedInputView.$r8$lambda$SEcGO5S_V0or7tVwFaF5hl6AIdU(context, textView, i, keyEvent);
                    int i4 = ColorUtils + 21;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return z$r8$lambda$SEcGO5S_V0or7tVwFaF5hl6AIdU;
                }
            });
            int i = IsEnabledMessage + 45;
            FlutterError = i % 128;
            int i2 = i % 2;
            int i3 = 2 % 2;
        }
        int i4 = IsEnabledMessage + 23;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public XPDynamicCurrencyFormattedInputView(IReporter iReporter, Context context) {
        this(context);
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(context, "");
        this.reporter = iReporter;
    }

    public final void setTextInputVO(TextInputVO textInputVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.textInputVO = textInputVO;
            TextInputLayout textInputLayout = this.binding.FlutterError;
            str.hashCode();
            throw null;
        }
        this.textInputVO = textInputVO;
        TextInputLayout textInputLayout2 = this.binding.FlutterError;
        TextInputVO textInputVO2 = this.textInputVO;
        textInputLayout2.setHint(textInputVO2 != null ? textInputVO2.getTitle() : null);
        int i3 = FlutterError + 31;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final boolean _init_$lambda$0(Context context, TextView textView, int i, KeyEvent keyEvent) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 63;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        if (i != 2) {
            return false;
        }
        Intrinsics.checkNotNull(textView);
        ContextExtensionKt.ColorUtils(context, textView);
        int i5 = FlutterError + 63;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 29 / 0;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        EditText editText;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            super.onAttachedToWindow();
            editText = this.binding.FlutterError.getEditText();
            int i3 = 87 / 0;
            if (editText == null) {
                return;
            }
        } else {
            super.onAttachedToWindow();
            editText = this.binding.FlutterError.getEditText();
            if (editText == null) {
                return;
            }
        }
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        InitialValueObservable.Skipped skipped = new InitialValueObservable.Skipped();
        final Function1 function1 = new Function1() { // from class: br.com.xp.dynamic.component.XPDynamicCurrencyFormattedInputView$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 53;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                Boolean boolValueOf = Boolean.valueOf(XPDynamicCurrencyFormattedInputView.m144$r8$lambda$vNOP44iEwGDP_xygye75tQwmuk(this.f$0, (TextViewTextChangeEvent) obj));
                int i7 = IsEnabledMessageCompanion + 123;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    return boolValueOf;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Observable<T> observableFilter = skipped.filter(new Predicate() { // from class: br.com.xp.dynamic.component.XPDynamicCurrencyFormattedInputView$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 103;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                Function1 function12 = function1;
                if (i6 != 0) {
                    return XPDynamicCurrencyFormattedInputView.$r8$lambda$h7chgfLTf1VYSiUnE3GvnJ2z6GQ(function12, obj);
                }
                XPDynamicCurrencyFormattedInputView.$r8$lambda$h7chgfLTf1VYSiUnE3GvnJ2z6GQ(function12, obj);
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.dynamic.component.XPDynamicCurrencyFormattedInputView$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 125;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                String str$r8$lambda$q7VKxMKgucX90CgAc99dxrw66i4 = XPDynamicCurrencyFormattedInputView.$r8$lambda$q7VKxMKgucX90CgAc99dxrw66i4((TextViewTextChangeEvent) obj);
                if (i6 == 0) {
                    int i7 = 95 / 0;
                }
                int i8 = FlutterError + 105;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                return str$r8$lambda$q7VKxMKgucX90CgAc99dxrw66i4;
            }
        };
        Observable map = observableFilter.map(new Function() { // from class: br.com.xp.dynamic.component.XPDynamicCurrencyFormattedInputView$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 51;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                String str$r8$lambda$DCHl3sVC_lBcUTmwYfIWCFVVvCk = XPDynamicCurrencyFormattedInputView.$r8$lambda$DCHl3sVC_lBcUTmwYfIWCFVVvCk(function12, obj);
                int i7 = IsEnabledMessage + 123;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 80 / 0;
                }
                return str$r8$lambda$DCHl3sVC_lBcUTmwYfIWCFVVvCk;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xp.dynamic.component.XPDynamicCurrencyFormattedInputView$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 63;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                Double d$r8$lambda$dY6Ab5qYYUPr7F2U0aNYNPikHrM = XPDynamicCurrencyFormattedInputView.$r8$lambda$dY6Ab5qYYUPr7F2U0aNYNPikHrM((String) obj);
                int i7 = ColorUtils + 75;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    return d$r8$lambda$dY6Ab5qYYUPr7F2U0aNYNPikHrM;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Observable map2 = map.map(new Function() { // from class: br.com.xp.dynamic.component.XPDynamicCurrencyFormattedInputView$$ExternalSyntheticLambda6
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 79;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                Double dM142$r8$lambda$AjdlZpsKDRNGOh7MJG4lsahOEw = XPDynamicCurrencyFormattedInputView.m142$r8$lambda$AjdlZpsKDRNGOh7MJG4lsahOEw(function13, obj);
                int i7 = IsEnabledMessage + 13;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    return dM142$r8$lambda$AjdlZpsKDRNGOh7MJG4lsahOEw;
                }
                throw null;
            }
        });
        final Function1 function14 = new Function1() { // from class: br.com.xp.dynamic.component.XPDynamicCurrencyFormattedInputView$$ExternalSyntheticLambda7
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 75;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                XPDynamicCurrencyFormattedInputView xPDynamicCurrencyFormattedInputView = this.f$0;
                Double d = (Double) obj;
                if (i6 == 0) {
                    return XPDynamicCurrencyFormattedInputView.m143$r8$lambda$CgTek12ckVXNbhZdLBHv0byZco(xPDynamicCurrencyFormattedInputView, d);
                }
                XPDynamicCurrencyFormattedInputView.m143$r8$lambda$CgTek12ckVXNbhZdLBHv0byZco(xPDynamicCurrencyFormattedInputView, d);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer consumer = new Consumer() { // from class: br.com.xp.dynamic.component.XPDynamicCurrencyFormattedInputView$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 113;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                XPDynamicCurrencyFormattedInputView.$r8$lambda$gZQl9zuVfpFqpmcllIkgpLdeJn0(function14, obj);
                int i7 = ColorUtils + 125;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 31 / 0;
                }
            }
        };
        final Function1 function15 = new Function1() { // from class: br.com.xp.dynamic.component.XPDynamicCurrencyFormattedInputView$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 25;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                XPDynamicCurrencyFormattedInputView xPDynamicCurrencyFormattedInputView = this.f$0;
                Throwable th = (Throwable) obj;
                if (i6 != 0) {
                    return XPDynamicCurrencyFormattedInputView.$r8$lambda$HvuEpCorTj2NcKmeisGW7o1cyZ0(xPDynamicCurrencyFormattedInputView, th);
                }
                XPDynamicCurrencyFormattedInputView.$r8$lambda$HvuEpCorTj2NcKmeisGW7o1cyZ0(xPDynamicCurrencyFormattedInputView, th);
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(map2.subscribe(consumer, new Consumer() { // from class: br.com.xp.dynamic.component.XPDynamicCurrencyFormattedInputView$$ExternalSyntheticLambda10
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 103;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                XPDynamicCurrencyFormattedInputView.m141$r8$lambda$9H3UeR7LdWPdzLbezzCx6OEm6Y(function15, obj);
                int i7 = ColorUtils + 83;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 73 / 0;
                }
            }
        }));
        int i4 = FlutterError + 69;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final boolean onAttachedToWindow$lambda$11$lambda$1(XPDynamicCurrencyFormattedInputView xPDynamicCurrencyFormattedInputView, TextViewTextChangeEvent textViewTextChangeEvent) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicCurrencyFormattedInputView, "");
        Intrinsics.checkNotNullParameter(textViewTextChangeEvent, "");
        boolean z = !xPDynamicCurrencyFormattedInputView.isEditing;
        int i4 = FlutterError + 77;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        throw null;
    }

    private static final boolean onAttachedToWindow$lambda$11$lambda$2(Function1 function1, Object obj) {
        boolean zBooleanValue;
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
            int i3 = 19 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        }
        int i4 = FlutterError + 23;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return zBooleanValue;
        }
        throw null;
    }

    private static final String onAttachedToWindow$lambda$11$lambda$4(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (String) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final String onAttachedToWindow$lambda$11$lambda$3(TextViewTextChangeEvent textViewTextChangeEvent) {
        String string;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(textViewTextChangeEvent, "");
        Regex regex = new Regex("\\d");
        CharSequence charSequenceIsEnabledMessageCompanion = textViewTextChangeEvent.IsEnabledMessageCompanion();
        Intrinsics.checkNotNullExpressionValue(charSequenceIsEnabledMessageCompanion, "");
        Sequence sequenceFindAll$default = Regex.findAll$default(regex, charSequenceIsEnabledMessageCompanion, 0, 2, null);
        StringBuilder sb = new StringBuilder();
        Iterator it = sequenceFindAll$default.iterator();
        while (!(!it.hasNext())) {
            int i2 = IsEnabledMessage + 27;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            sb.append(((MatchResult) it.next()).getValue());
        }
        if (sb.length() == 0) {
            string = "0";
        } else {
            string = sb.toString();
            Intrinsics.checkNotNull(string);
        }
        int i4 = FlutterError + 21;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 62 / 0;
        }
        return string;
    }

    private static final Double onAttachedToWindow$lambda$11$lambda$6(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Double) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Double onAttachedToWindow$lambda$11$lambda$5(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        BigDecimal scale = new BigDecimal(str).setScale(2);
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(100L);
        Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf, "");
        Double dValueOf = Double.valueOf(scale.divide(bigDecimalValueOf).doubleValue());
        int i2 = FlutterError + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return dValueOf;
    }

    private static final void onAttachedToWindow$lambda$11$lambda$8(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = FlutterError + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final void onAttachedToWindow$lambda$11$lambda$10(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 52 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = FlutterError + 75;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit onAttachedToWindow$lambda$11$lambda$7(XPDynamicCurrencyFormattedInputView xPDynamicCurrencyFormattedInputView, Double d) {
        String questionId;
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicCurrencyFormattedInputView, "");
        String strColorUtilsCompanion = KotlinExtensionsKt.ColorUtilsCompanion(d);
        xPDynamicCurrencyFormattedInputView.isEditing = true;
        EditText editText = xPDynamicCurrencyFormattedInputView.binding.FlutterError.getEditText();
        if (editText != null) {
            editText.setText(new SpannableStringBuilder(strColorUtilsCompanion));
        }
        EditText editText2 = xPDynamicCurrencyFormattedInputView.binding.FlutterError.getEditText();
        if (editText2 != null) {
            editText2.setSelection(strColorUtilsCompanion.length());
        }
        xPDynamicCurrencyFormattedInputView.isEditing = false;
        xPDynamicCurrencyFormattedInputView.value = strColorUtilsCompanion;
        Function2<? super Double, ? super String, Unit> function2 = xPDynamicCurrencyFormattedInputView.valueListener;
        if (function2 != null) {
            Intrinsics.checkNotNull(d);
            TextInputVO textInputVO = xPDynamicCurrencyFormattedInputView.textInputVO;
            if (textInputVO != null) {
                int i4 = IsEnabledMessage + 17;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                questionId = textInputVO.getQuestionId();
            } else {
                questionId = null;
            }
            function2.invoke(d, questionId);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024 A[PHI: r4
      0x0024: PHI (r4v2 br.com.xpinc.mobile.commons.reporter.IReporter) = (r4v1 br.com.xpinc.mobile.commons.reporter.IReporter), (r4v9 br.com.xpinc.mobile.commons.reporter.IReporter) binds: [B:8:0x0022, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit onAttachedToWindow$lambda$11$lambda$9(br.com.xp.dynamic.component.XPDynamicCurrencyFormattedInputView r4, java.lang.Throwable r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.component.XPDynamicCurrencyFormattedInputView.IsEnabledMessage
            int r1 = r1 + 75
            int r2 = r1 % 128
            br.com.xp.dynamic.component.XPDynamicCurrencyFormattedInputView.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L1b
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            r4.isEditing = r2
            br.com.xpinc.mobile.commons.reporter.IReporter r4 = r4.reporter
            if (r4 == 0) goto L39
            goto L24
        L1b:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            r4.isEditing = r2
            br.com.xpinc.mobile.commons.reporter.IReporter r4 = r4.reporter
            if (r4 == 0) goto L39
        L24:
            if (r4 != 0) goto L2a
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r4 = 0
        L2a:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            r4.FlutterError(r5)
            int r4 = br.com.xp.dynamic.component.XPDynamicCurrencyFormattedInputView.FlutterError
            int r4 = r4 + 47
            int r5 = r4 % 128
            br.com.xp.dynamic.component.XPDynamicCurrencyFormattedInputView.IsEnabledMessage = r5
            int r4 = r4 % r0
        L39:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.component.XPDynamicCurrencyFormattedInputView.onAttachedToWindow$lambda$11$lambda$9(br.com.xp.dynamic.component.XPDynamicCurrencyFormattedInputView, java.lang.Throwable):kotlin.Unit");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onDetachedFromWindow();
        this.compositeDisposable.ColorUtilsCompanion();
        int i4 = FlutterError + 97;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicCurrencyFormattedInputView$Companion;", "", "<init>", "()V", "", "NUMBER_DEFAULT", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setValueListener(Function2<? super Double, ? super String, Unit> function2) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 107;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.valueListener = function2;
        if (i4 != 0) {
            int i5 = 10 / 0;
        }
        int i6 = i2 + 71;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setValue(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.value = str;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function2<Double, String, Unit> getValueListener() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Function2 function2 = this.valueListener;
        int i5 = i3 + 19;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return function2;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 3;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final TextInputVO getTextInputVO() {
        TextInputVO textInputVO;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            textInputVO = this.textInputVO;
            int i4 = 40 / 0;
        } else {
            textInputVO = this.textInputVO;
        }
        int i5 = i3 + 99;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return textInputVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 113;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 32 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$vNOP44iEwGDP_xygye7-5tQwmuk, reason: not valid java name */
    public static /* synthetic */ boolean m144$r8$lambda$vNOP44iEwGDP_xygye75tQwmuk(XPDynamicCurrencyFormattedInputView xPDynamicCurrencyFormattedInputView, TextViewTextChangeEvent textViewTextChangeEvent) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean zOnAttachedToWindow$lambda$11$lambda$1 = onAttachedToWindow$lambda$11$lambda$1(xPDynamicCurrencyFormattedInputView, textViewTextChangeEvent);
        if (i3 == 0) {
            int i4 = 72 / 0;
        }
        return zOnAttachedToWindow$lambda$11$lambda$1;
    }

    public static /* synthetic */ String $r8$lambda$q7VKxMKgucX90CgAc99dxrw66i4(TextViewTextChangeEvent textViewTextChangeEvent) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strOnAttachedToWindow$lambda$11$lambda$3 = onAttachedToWindow$lambda$11$lambda$3(textViewTextChangeEvent);
        int i4 = IsEnabledMessage + 9;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return strOnAttachedToWindow$lambda$11$lambda$3;
    }

    public static /* synthetic */ boolean $r8$lambda$h7chgfLTf1VYSiUnE3GvnJ2z6GQ(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessage = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            onAttachedToWindow$lambda$11$lambda$2(function1, obj);
            obj2.hashCode();
            throw null;
        }
        boolean zOnAttachedToWindow$lambda$11$lambda$2 = onAttachedToWindow$lambda$11$lambda$2(function1, obj);
        int i3 = IsEnabledMessage + 3;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return zOnAttachedToWindow$lambda$11$lambda$2;
        }
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$gZQl9zuVfpFqpmcllIkgpLdeJn0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        onAttachedToWindow$lambda$11$lambda$8(function1, obj);
        if (i3 != 0) {
            int i4 = 4 / 0;
        }
        int i5 = FlutterError + 49;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 49 / 0;
        }
    }

    public static /* synthetic */ Double $r8$lambda$dY6Ab5qYYUPr7F2U0aNYNPikHrM(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Double dOnAttachedToWindow$lambda$11$lambda$5 = onAttachedToWindow$lambda$11$lambda$5(str);
        int i4 = IsEnabledMessage + 83;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return dOnAttachedToWindow$lambda$11$lambda$5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ boolean $r8$lambda$SEcGO5S_V0or7tVwFaF5hl6AIdU(Context context, TextView textView, int i, KeyEvent keyEvent) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 101;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z_init_$lambda$0 = _init_$lambda$0(context, textView, i, keyEvent);
        int i5 = FlutterError + 69;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z_init_$lambda$0;
    }

    public static /* synthetic */ Unit $r8$lambda$HvuEpCorTj2NcKmeisGW7o1cyZ0(XPDynamicCurrencyFormattedInputView xPDynamicCurrencyFormattedInputView, Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitOnAttachedToWindow$lambda$11$lambda$9 = onAttachedToWindow$lambda$11$lambda$9(xPDynamicCurrencyFormattedInputView, th);
        int i4 = FlutterError + 105;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unitOnAttachedToWindow$lambda$11$lambda$9;
        }
        throw null;
    }

    public static /* synthetic */ String $r8$lambda$DCHl3sVC_lBcUTmwYfIWCFVVvCk(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            onAttachedToWindow$lambda$11$lambda$4(function1, obj);
            throw null;
        }
        String strOnAttachedToWindow$lambda$11$lambda$4 = onAttachedToWindow$lambda$11$lambda$4(function1, obj);
        int i3 = IsEnabledMessage + 3;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return strOnAttachedToWindow$lambda$11$lambda$4;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$CgTek12ckVXNbhZdLB-Hv0byZco, reason: not valid java name */
    public static /* synthetic */ Unit m143$r8$lambda$CgTek12ckVXNbhZdLBHv0byZco(XPDynamicCurrencyFormattedInputView xPDynamicCurrencyFormattedInputView, Double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitOnAttachedToWindow$lambda$11$lambda$7 = onAttachedToWindow$lambda$11$lambda$7(xPDynamicCurrencyFormattedInputView, d);
        if (i3 != 0) {
            int i4 = 41 / 0;
        }
        return unitOnAttachedToWindow$lambda$11$lambda$7;
    }

    /* JADX INFO: renamed from: $r8$lambda$AjdlZpsKDRNGOh7MJG4ls-ahOEw, reason: not valid java name */
    public static /* synthetic */ Double m142$r8$lambda$AjdlZpsKDRNGOh7MJG4lsahOEw(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return onAttachedToWindow$lambda$11$lambda$6(function1, obj);
        }
        onAttachedToWindow$lambda$11$lambda$6(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$9H3UeR7LdWPdz-LbezzCx6OEm6Y, reason: not valid java name */
    public static /* synthetic */ void m141$r8$lambda$9H3UeR7LdWPdzLbezzCx6OEm6Y(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        onAttachedToWindow$lambda$11$lambda$10(function1, obj);
        int i4 = IsEnabledMessage + 59;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 77 / 0;
        }
    }
}
