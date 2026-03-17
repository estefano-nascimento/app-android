package br.com.xpinc.mobile.soma.feedback;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import br.com.xpinc.login.tokenlegacy.storage.di.LocalStorageInjector;
import br.com.xpinc.mobile.soma.feedback.databinding.ViewSomaXpFeedbackEvaluationBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 D2\u00020\u0001:\u0001DB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\f\u0010\u0014J\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\u000fJ0\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0017\u0010\u0005\u001a\u0013\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u0016\u0012\u0004\u0012\u00020\u000b0\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0019R\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\u0014\u0010\u0017\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR*\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010$\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010&\"\u0004\b'\u0010\u0011R*\u0010(\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0019\u001a\u0004\b)\u0010&\"\u0004\b*\u0010\u0011R*\u0010+\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0019\u001a\u0004\b,\u0010&\"\u0004\b-\u0010\u0011R*\u0010.\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0019\u001a\u0004\b/\u0010&\"\u0004\b0\u0010\u0011R.\u00101\u001a\u0004\u0018\u00010\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u00138\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u0010\u0014R0\u00107\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00158\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R*\u0010>\u001a\u00020=2\u0006\u0010\u001d\u001a\u00020=8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C"}, d2 = {"Lbr/com/xpinc/mobile/soma/feedback/SomaXpFeedbackEvaluation;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtilsCompanion", "(Landroid/util/AttributeSet;)V", "IsEnabledMessageCompanion", "()V", "ColorUtils", "(I)V", "IsEnabledMessage", "Lbr/com/xpinc/mobile/soma/feedback/SomaXpFeedbackEvaluationOptions;", "(Lbr/com/xpinc/mobile/soma/feedback/SomaXpFeedbackEvaluationOptions;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "FlutterError", "(ILkotlin/jvm/functions/Function1;)V", "I", "Lbr/com/xpinc/mobile/soma/feedback/databinding/ViewSomaXpFeedbackEvaluationBinding;", "Lbr/com/xpinc/mobile/soma/feedback/databinding/ViewSomaXpFeedbackEvaluationBinding;", "", "value", "feedbackTitle", "Ljava/lang/String;", "getFeedbackTitle", "()Ljava/lang/String;", "setFeedbackTitle", "(Ljava/lang/String;)V", "feedbackBackgroundColor", "getFeedbackBackgroundColor", "()I", "setFeedbackBackgroundColor", "feedbackTitleColor", "getFeedbackTitleColor", "setFeedbackTitleColor", "feedbackOptionOptionTextColor", "getFeedbackOptionOptionTextColor", "setFeedbackOptionOptionTextColor", "feedbackOptionIconTintColor", "getFeedbackOptionIconTintColor", "setFeedbackOptionIconTintColor", "feedbackOptions", "Lbr/com/xpinc/mobile/soma/feedback/SomaXpFeedbackEvaluationOptions;", "getFeedbackOptions", "()Lbr/com/xpinc/mobile/soma/feedback/SomaXpFeedbackEvaluationOptions;", "setFeedbackOptions", "Lbr/com/xpinc/mobile/soma/feedback/FeedbackEvaluationOption;", "onFeedbackOptionSelected", "Lkotlin/jvm/functions/Function1;", "getOnFeedbackOptionSelected", "()Lkotlin/jvm/functions/Function1;", "setOnFeedbackOptionSelected", "(Lkotlin/jvm/functions/Function1;)V", "", "enableOptions", "Z", "getEnableOptions", "()Z", "setEnableOptions", "(Z)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpFeedbackEvaluation extends LinearLayout {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ViewSomaXpFeedbackEvaluationBinding FlutterError;
    private boolean enableOptions;
    private int feedbackBackgroundColor;
    private int feedbackOptionIconTintColor;
    private int feedbackOptionOptionTextColor;
    private SomaXpFeedbackEvaluationOptions feedbackOptions;
    private String feedbackTitle;
    private int feedbackTitleColor;
    private Function1<? super FeedbackEvaluationOption, Unit> onFeedbackOptionSelected;

    public static /* synthetic */ Object ColorUtils(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~((~i) | i7 | i3);
        int i9 = ~i3;
        int i10 = (~(i7 | i)) | (~(i7 | i9)) | (~(i9 | i));
        int i11 = (~(i9 | i5)) | i;
        int i12 = i5 + i + i4 + ((-946781377) * i2) + ((-59450693) * i6);
        int i13 = i12 * i12;
        int i14 = (((-143250568) * i5) - 346488832) + (357422218 * i) + (i8 * (-1897147255)) + ((-1897147255) * i10) + (1897147255 * i11) + ((-2040397824) * i4) + ((-1205993472) * i2) + ((-1651113984) * i6) + ((-884408320) * i13);
        int i15 = ((i5 * 358501064) - 1042343473) + (i * 358500518) + (i8 * (-273)) + (i10 * (-273)) + (i11 * 273) + (i4 * 358500791) + (i2 * (-249165559)) + (i6 * 1905372845) + (i13 * 573505536);
        int i16 = i14 + (i15 * i15 * (-553189376));
        if (i16 == 1) {
            return IsEnabledMessage(objArr);
        }
        if (i16 != 2) {
            return IsEnabledMessageCompanion(objArr);
        }
        SomaXpFeedbackEvaluation somaXpFeedbackEvaluation = (SomaXpFeedbackEvaluation) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i17 = 2 % 2;
        int i18 = ColorUtils + 59;
        IsEnabledMessageCompanion = i18 % 128;
        int i19 = i18 % 2;
        somaXpFeedbackEvaluation.ColorUtils(iIntValue);
        int i20 = ColorUtils + 49;
        IsEnabledMessageCompanion = i20 % 128;
        int i21 = i20 % 2;
        return null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpFeedbackEvaluation(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = ColorUtils + 67;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 47 / 0;
            }
            int i6 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            i = R.attr.ColorUtilsCompanion;
            int i7 = 2 % 2;
        }
        if ((i3 & 8) != 0) {
            int i8 = IsEnabledMessageCompanion + 69;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            i2 = R.style.ColorUtilsCompanion;
            int i10 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpFeedbackEvaluation(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = i;
        this.ColorUtils = i2;
        ViewSomaXpFeedbackEvaluationBinding viewSomaXpFeedbackEvaluationBindingFlutterError = ViewSomaXpFeedbackEvaluationBinding.FlutterError(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpFeedbackEvaluationBindingFlutterError, "");
        this.FlutterError = viewSomaXpFeedbackEvaluationBindingFlutterError;
        this.feedbackTitle = "";
        this.enableOptions = true;
        IsEnabledMessage();
        ColorUtils(600233969, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{this, attributeSet}, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), -600233969, LocalStorageInjector.ColorUtilsCompanion());
    }

    public final void setFeedbackTitle(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.feedbackTitle = str;
        this.FlutterError.IsEnabledMessage.setText(str);
        int i4 = ColorUtils + 97;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setFeedbackBackgroundColor(int i) {
        int i2 = 2 % 2;
        this.feedbackBackgroundColor = i;
        ColorUtils(-735551232, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{Integer.valueOf(i), new Function1() { // from class: br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackEvaluation$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 81;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                SomaXpFeedbackEvaluation somaXpFeedbackEvaluation = this.ColorUtilsCompanion;
                int iIntValue = ((Integer) obj).intValue();
                if (i5 != 0) {
                    return SomaXpFeedbackEvaluation.IsEnabledMessageCompanion(somaXpFeedbackEvaluation, iIntValue);
                }
                SomaXpFeedbackEvaluation.IsEnabledMessageCompanion(somaXpFeedbackEvaluation, iIntValue);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }}, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), 735551233, LocalStorageInjector.ColorUtilsCompanion());
        int i3 = ColorUtils + 7;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 57 / 0;
        }
    }

    private static final Unit ToggleMessageCompanion(SomaXpFeedbackEvaluation somaXpFeedbackEvaluation, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 15;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaXpFeedbackEvaluation, "");
            somaXpFeedbackEvaluation.FlutterError.FlutterError.setBackgroundColor(i);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(somaXpFeedbackEvaluation, "");
        somaXpFeedbackEvaluation.FlutterError.FlutterError.setBackgroundColor(i);
        int i4 = 60 / 0;
        return Unit.INSTANCE;
    }

    public final void setFeedbackTitleColor(int i) {
        int i2 = 2 % 2;
        this.feedbackTitleColor = i;
        ColorUtils(-735551232, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{Integer.valueOf(i), new Function1() { // from class: br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackEvaluation$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 25;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                Unit unitColorUtilsCompanion = SomaXpFeedbackEvaluation.ColorUtilsCompanion(this.FlutterError, ((Integer) obj).intValue());
                int i6 = IsEnabledMessageCompanion + 31;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }}, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), 735551233, LocalStorageInjector.ColorUtilsCompanion());
        int i3 = IsEnabledMessageCompanion + 15;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit WakelockPlusApiCompanion(SomaXpFeedbackEvaluation somaXpFeedbackEvaluation, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 41;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(somaXpFeedbackEvaluation, "");
            somaXpFeedbackEvaluation.FlutterError.IsEnabledMessage.setTextColor(i);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(somaXpFeedbackEvaluation, "");
        somaXpFeedbackEvaluation.FlutterError.IsEnabledMessage.setTextColor(i);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    public final void setFeedbackOptionOptionTextColor(int i) {
        int i2 = 2 % 2;
        this.feedbackOptionOptionTextColor = i;
        ColorUtils(-735551232, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{Integer.valueOf(i), new Function1() { // from class: br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackEvaluation$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 117;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                Unit unitIsEnabledMessage = SomaXpFeedbackEvaluation.IsEnabledMessage(this.IsEnabledMessage, ((Integer) obj).intValue());
                int i6 = FlutterError + 47;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    return unitIsEnabledMessage;
                }
                throw null;
            }
        }}, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), 735551233, LocalStorageInjector.ColorUtilsCompanion());
        int i3 = IsEnabledMessageCompanion + 49;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 83 / 0;
        }
    }

    private static final Unit WakelockPlusApi(SomaXpFeedbackEvaluation somaXpFeedbackEvaluation, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 53;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(somaXpFeedbackEvaluation, "");
        ViewSomaXpFeedbackEvaluationBinding viewSomaXpFeedbackEvaluationBinding = somaXpFeedbackEvaluation.FlutterError;
        viewSomaXpFeedbackEvaluationBinding.ColorUtilsCompanion.setOptionTextColor(i);
        viewSomaXpFeedbackEvaluationBinding.IsEnabledMessageCompanion.setOptionTextColor(i);
        Unit unit = Unit.INSTANCE;
        int i5 = IsEnabledMessageCompanion + 41;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 8 / 0;
        }
        return unit;
    }

    public final void setFeedbackOptionIconTintColor(int i) {
        int i2 = 2 % 2;
        this.feedbackOptionIconTintColor = i;
        ColorUtils(-735551232, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{Integer.valueOf(i), new Function1() { // from class: br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackEvaluation$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 83;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                Unit unitFlutterError = SomaXpFeedbackEvaluation.FlutterError(this.IsEnabledMessageCompanion, ((Integer) obj).intValue());
                int i6 = FlutterError + 65;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return unitFlutterError;
            }
        }}, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), 735551233, LocalStorageInjector.ColorUtilsCompanion());
        int i3 = IsEnabledMessageCompanion + 43;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit Messages_gKt(SomaXpFeedbackEvaluation somaXpFeedbackEvaluation, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 101;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(somaXpFeedbackEvaluation, "");
        ViewSomaXpFeedbackEvaluationBinding viewSomaXpFeedbackEvaluationBinding = somaXpFeedbackEvaluation.FlutterError;
        viewSomaXpFeedbackEvaluationBinding.ColorUtilsCompanion.setOptionIconTintColor(i);
        viewSomaXpFeedbackEvaluationBinding.IsEnabledMessageCompanion.setOptionIconTintColor(i);
        Unit unit = Unit.INSTANCE;
        int i5 = ColorUtils + 119;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public final void setFeedbackOptions(SomaXpFeedbackEvaluationOptions somaXpFeedbackEvaluationOptions) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.feedbackOptions = somaXpFeedbackEvaluationOptions;
        IsEnabledMessage();
        int i4 = ColorUtils + 43;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setEnableOptions(boolean z) {
        int i = 2 % 2;
        this.enableOptions = z;
        if (!z) {
            ColorUtils();
            int i2 = IsEnabledMessageCompanion + 121;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        int i4 = ColorUtils + 99;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        IsEnabledMessageCompanion();
        if (i5 == 0) {
            throw null;
        }
    }

    private final void IsEnabledMessageCompanion() {
        ViewSomaXpFeedbackEvaluationBinding viewSomaXpFeedbackEvaluationBinding;
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            viewSomaXpFeedbackEvaluationBinding = this.FlutterError;
            viewSomaXpFeedbackEvaluationBinding.ColorUtilsCompanion.setClickable(true);
        } else {
            viewSomaXpFeedbackEvaluationBinding = this.FlutterError;
            viewSomaXpFeedbackEvaluationBinding.ColorUtilsCompanion.setClickable(true);
        }
        viewSomaXpFeedbackEvaluationBinding.IsEnabledMessageCompanion.setClickable(true);
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ViewSomaXpFeedbackEvaluationBinding viewSomaXpFeedbackEvaluationBinding = this.FlutterError;
        viewSomaXpFeedbackEvaluationBinding.ColorUtilsCompanion.setClickable(false);
        viewSomaXpFeedbackEvaluationBinding.IsEnabledMessageCompanion.setClickable(false);
        int i4 = ColorUtils + 41;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils(int p0) {
        int i = 2 % 2;
        if (p0 == R.id.ToggleMessageCompanion) {
            Function1<? super FeedbackEvaluationOption, Unit> function1 = this.onFeedbackOptionSelected;
            if (function1 != null) {
                function1.invoke(FeedbackEvaluationOption.IsEnabledMessage);
            }
            this.FlutterError.IsEnabledMessageCompanion.setOptionSelected(false);
            return;
        }
        if (p0 == R.id.ColorUtilsCompanion) {
            Function1<? super FeedbackEvaluationOption, Unit> function12 = this.onFeedbackOptionSelected;
            if (function12 != null) {
                function12.invoke(FeedbackEvaluationOption.ColorUtils);
            }
            this.FlutterError.ColorUtilsCompanion.setOptionSelected(false);
            int i2 = ColorUtils + 11;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = IsEnabledMessageCompanion + 65;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        SomaXpFeedbackEvaluationOptions somaXpFeedbackEvaluationOptions = this.feedbackOptions;
        if (somaXpFeedbackEvaluationOptions != null) {
            int i2 = IsEnabledMessageCompanion + 25;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            ColorUtilsCompanion(somaXpFeedbackEvaluationOptions);
            if (i3 != 0) {
                throw null;
            }
            return;
        }
        ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 77;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 1 / 0;
        }
    }

    private final void ColorUtilsCompanion(SomaXpFeedbackEvaluationOptions p0) {
        int i = 2 % 2;
        SomaXpFeedbackRadioOptionView somaXpFeedbackRadioOptionView = this.FlutterError.ColorUtilsCompanion;
        somaXpFeedbackRadioOptionView.setOption(p0.IsEnabledMessageCompanion());
        somaXpFeedbackRadioOptionView.setOnOptionSelected(new SomaXpFeedbackEvaluation$bindOptions$1$1(this));
        SomaXpFeedbackRadioOptionView somaXpFeedbackRadioOptionView2 = this.FlutterError.IsEnabledMessageCompanion;
        somaXpFeedbackRadioOptionView2.setOption(p0.ColorUtilsCompanion());
        somaXpFeedbackRadioOptionView2.setOnOptionSelected(new SomaXpFeedbackEvaluation$bindOptions$2$1(this));
        int i2 = ColorUtils + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 10 / 0;
        }
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        String string = getContext().getString(R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(string, "");
        SomaXpFeedbackEvaluationOption somaXpFeedbackEvaluationOption = new SomaXpFeedbackEvaluationOption(string, R.drawable.IsEnabledMessage, R.drawable.ColorUtils, true, false, "soma_xp_feedback_like_unselect.json", "soma_xp_feedback_like_select.json", null, null, 400, null);
        String string2 = getContext().getString(R.string.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        setFeedbackOptions(new SomaXpFeedbackEvaluationOptions(somaXpFeedbackEvaluationOption, new SomaXpFeedbackEvaluationOption(string2, R.drawable.FlutterError, R.drawable.ColorUtilsCompanion, true, true, "soma_xp_feedback_like_unselect.json", "soma_xp_feedback_like_select.json", null, null, 384, null)));
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int iIntValue = ((Number) objArr[0]).intValue();
        Function1 function1 = (Function1) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 75;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (iIntValue != 0) {
            int i5 = i2 + 71;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            function1.invoke(Integer.valueOf(iIntValue));
            if (i6 != 0) {
                throw null;
            }
        }
        return null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/feedback/SomaXpFeedbackEvaluation$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SomaXpFeedbackEvaluation somaXpFeedbackEvaluation = (SomaXpFeedbackEvaluation) objArr[0];
        AttributeSet attributeSet = (AttributeSet) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TypedArray typedArrayObtainStyledAttributes = somaXpFeedbackEvaluation.getContext().getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatRegistrationCallbackHandler, somaXpFeedbackEvaluation.ColorUtilsCompanion, somaXpFeedbackEvaluation.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatResultReceiverWrapper);
        if (string == null) {
            int i4 = IsEnabledMessageCompanion + 67;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            string = somaXpFeedbackEvaluation.getContext().getString(R.string.FlutterError);
            Intrinsics.checkNotNullExpressionValue(string, "");
        }
        somaXpFeedbackEvaluation.setFeedbackTitle(string);
        somaXpFeedbackEvaluation.setFeedbackBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatQueueItem1, somaXpFeedbackEvaluation.feedbackBackgroundColor));
        somaXpFeedbackEvaluation.setFeedbackTitleColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatResultReceiverWrapper1, somaXpFeedbackEvaluation.feedbackTitleColor));
        somaXpFeedbackEvaluation.setFeedbackOptionOptionTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ParcelableVolumeInfo, somaXpFeedbackEvaluation.feedbackOptionOptionTextColor));
        somaXpFeedbackEvaluation.setFeedbackOptionIconTintColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatToken1, somaXpFeedbackEvaluation.feedbackOptionIconTintColor));
        somaXpFeedbackEvaluation.setEnableOptions(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaSessionCompatToken, true));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        return null;
    }

    public final void setOnFeedbackOptionSelected(Function1<? super FeedbackEvaluationOption, Unit> function1) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 63;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.onFeedbackOptionSelected = function1;
        int i5 = i2 + 19;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 83 / 0;
        }
    }

    public final Function1<FeedbackEvaluationOption, Unit> getOnFeedbackOptionSelected() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Function1 function1 = this.onFeedbackOptionSelected;
        int i4 = i3 + 5;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return function1;
    }

    public final int getFeedbackTitleColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 13;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.feedbackTitleColor;
        int i6 = i2 + 91;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 20 / 0;
        }
        return i5;
    }

    public final String getFeedbackTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 109;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.feedbackTitle;
        int i4 = i2 + 79;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final SomaXpFeedbackEvaluationOptions getFeedbackOptions() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SomaXpFeedbackEvaluationOptions somaXpFeedbackEvaluationOptions = this.feedbackOptions;
        if (i3 != 0) {
            int i4 = 16 / 0;
        }
        return somaXpFeedbackEvaluationOptions;
    }

    public final int getFeedbackOptionOptionTextColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.feedbackOptionOptionTextColor;
        int i6 = i3 + 17;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getFeedbackOptionIconTintColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.feedbackOptionIconTintColor;
        int i6 = i3 + 103;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 21 / 0;
        }
        return i5;
    }

    public final int getFeedbackBackgroundColor() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.feedbackBackgroundColor;
        int i6 = i3 + 59;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getEnableOptions() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.enableOptions;
        if (i3 != 0) {
            int i4 = 72 / 0;
        }
        return z;
    }

    private static void FlutterError(int p0, Function1<? super Integer, Unit> p1) {
        ColorUtils(-735551232, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{Integer.valueOf(p0), p1}, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), 735551233, LocalStorageInjector.ColorUtilsCompanion());
    }

    private final void ColorUtilsCompanion(AttributeSet p0) {
        ColorUtils(600233969, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{this, p0}, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), -600233969, LocalStorageInjector.ColorUtilsCompanion());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpFeedbackEvaluation(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpFeedbackEvaluation(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpFeedbackEvaluation(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = ToggleMessage + 41;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit FlutterError(SomaXpFeedbackEvaluation somaXpFeedbackEvaluation, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 71;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Messages_gKt(somaXpFeedbackEvaluation, i);
            throw null;
        }
        Unit unitMessages_gKt = Messages_gKt(somaXpFeedbackEvaluation, i);
        int i4 = ColorUtils + 69;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitMessages_gKt;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SomaXpFeedbackEvaluation somaXpFeedbackEvaluation, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 11;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(somaXpFeedbackEvaluation, i);
        int i5 = IsEnabledMessageCompanion + 79;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return unitWakelockPlusApiCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(SomaXpFeedbackEvaluation somaXpFeedbackEvaluation, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 77;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return WakelockPlusApi(somaXpFeedbackEvaluation, i);
        }
        WakelockPlusApi(somaXpFeedbackEvaluation, i);
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SomaXpFeedbackEvaluation somaXpFeedbackEvaluation, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 73;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(somaXpFeedbackEvaluation, i);
        int i5 = IsEnabledMessageCompanion + 17;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 57 / 0;
        }
        return unitToggleMessageCompanion;
    }
}
