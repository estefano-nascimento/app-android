package br.com.xpinc.mobile.soma.feedback;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.mobile.soma.feedback.databinding.ViewSomaXpFeedbackOptionBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 C2\u00020\u0001:\u0001CB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ0\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0017\u0010\u0005\u001a\u0013\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u000f\u0012\u0004\u0012\u00020\u000b0\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R*\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010!\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0015\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R*\u0010&\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0015\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R*\u0010)\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0015\u001a\u0004\b*\u0010#\"\u0004\b+\u0010%R0\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000e8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u00103\u001a\u0002022\u0006\u0010\u001a\u001a\u0002028\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R.\u0010:\u001a\u0004\u0018\u0001092\b\u0010\u001a\u001a\u0004\u0018\u0001098\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R*\u0010@\u001a\u0002022\u0006\u0010\u001a\u001a\u0002028\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b@\u00104\u001a\u0004\bA\u00106\"\u0004\bB\u00108"}, d2 = {"Lbr/com/xpinc/mobile/soma/feedback/SomaXpFeedbackRadioOptionView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtilsCompanion", "(Landroid/util/AttributeSet;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "ColorUtils", "(ILkotlin/jvm/functions/Function1;)V", "IsEnabledMessage", "()V", "FlutterError", "I", "Lbr/com/xpinc/mobile/soma/feedback/databinding/ViewSomaXpFeedbackOptionBinding;", "Lbr/com/xpinc/mobile/soma/feedback/databinding/ViewSomaXpFeedbackOptionBinding;", "IsEnabledMessageCompanion", "", "value", "optionText", "Ljava/lang/String;", "getOptionText", "()Ljava/lang/String;", "setOptionText", "(Ljava/lang/String;)V", "optionTextColor", "getOptionTextColor", "()I", "setOptionTextColor", "(I)V", "optionIconRes", "getOptionIconRes", "setOptionIconRes", "optionIconTintColor", "getOptionIconTintColor", "setOptionIconTintColor", "onOptionSelected", "Lkotlin/jvm/functions/Function1;", "getOnOptionSelected", "()Lkotlin/jvm/functions/Function1;", "setOnOptionSelected", "(Lkotlin/jvm/functions/Function1;)V", "", "optionSelected", "Z", "getOptionSelected", "()Z", "setOptionSelected", "(Z)V", "Lbr/com/xpinc/mobile/soma/feedback/SomaXpFeedbackEvaluationOption;", "option", "Lbr/com/xpinc/mobile/soma/feedback/SomaXpFeedbackEvaluationOption;", "getOption", "()Lbr/com/xpinc/mobile/soma/feedback/SomaXpFeedbackEvaluationOption;", "setOption", "(Lbr/com/xpinc/mobile/soma/feedback/SomaXpFeedbackEvaluationOption;)V", "rotateIcon", "getRotateIcon", "setRotateIcon", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpFeedbackRadioOptionView extends LinearLayout {
    private static int ColorUtilsCompanion = 1;
    private static final Companion Companion;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ViewSomaXpFeedbackOptionBinding IsEnabledMessageCompanion;
    private Function1<? super Integer, Unit> onOptionSelected;
    private SomaXpFeedbackEvaluationOption option;
    private int optionIconRes;
    private int optionIconTintColor;
    private boolean optionSelected;
    private String optionText;
    private int optionTextColor;
    private boolean rotateIcon;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~(i | i3 | i4);
        int i8 = ~i3;
        int i9 = (~(i8 | i4)) | (~((~i4) | i));
        int i10 = (~(i4 | (~i))) | i8;
        int i11 = i + i3 + i5 + ((-2044576983) * i2) + (1743660113 * i6);
        int i12 = i11 * i11;
        int i13 = ((1047202342 * i) - 713031680) + (164951516 * i3) + (i7 * 441125413) + (441125413 * i9) + ((-441125413) * i10) + (606076928 * i5) + (689963008 * i2) + ((-299892736) * i6) + ((-1081737216) * i12);
        int i14 = ((i * 2048727874) - 782056376) + (i3 * 2048728756) + (i7 * (-441)) + (i9 * (-441)) + (i10 * 441) + (i5 * 2048728315) + (i2 * 2142076211) + (i6 * (-1448904853)) + (i12 * 1885470720);
        int i15 = i13 + (i14 * i14 * (-1618345984));
        return i15 != 1 ? i15 != 2 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpFeedbackRadioOptionView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i3 & 2) != 0) {
            int i4 = ColorUtilsCompanion;
            int i5 = i4 + 21;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 115;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            i = R.attr.FlutterError;
            int i10 = ColorUtilsCompanion + 15;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            int i12 = 2 % 2;
        }
        if ((i3 & 8) != 0) {
            int i13 = ColorUtilsCompanion + 75;
            IsEnabledMessageCompanion = i13 % 128;
            if (i13 % 2 != 0) {
                int i14 = R.style.ColorUtils;
                obj.hashCode();
                throw null;
            }
            i2 = R.style.ColorUtils;
            int i15 = ColorUtilsCompanion + 89;
            IsEnabledMessageCompanion = i15 % 128;
            if (i15 % 2 == 0) {
                int i16 = 2 % 2;
            }
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpFeedbackRadioOptionView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = i;
        this.ColorUtilsCompanion = i2;
        ViewSomaXpFeedbackOptionBinding viewSomaXpFeedbackOptionBindingFlutterError = ViewSomaXpFeedbackOptionBinding.FlutterError(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpFeedbackOptionBindingFlutterError, "");
        this.IsEnabledMessageCompanion = viewSomaXpFeedbackOptionBindingFlutterError;
        this.optionText = "";
        ColorUtilsCompanion(attributeSet);
        IsEnabledMessage();
    }

    public final void setOptionText(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.optionText = str;
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setText(str);
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            this.optionText = str;
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setText(str);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setOptionTextColor(int i) {
        int i2 = 2 % 2;
        this.optionTextColor = i;
        ColorUtils(i, (Function1<? super Integer, Unit>) new Function1() { // from class: br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackRadioOptionView$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 3;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                Unit unitIsEnabledMessageCompanion = SomaXpFeedbackRadioOptionView.IsEnabledMessageCompanion(this.ColorUtils, ((Integer) obj).intValue());
                int i6 = ColorUtilsCompanion + 85;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 38 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        });
        int i3 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApi(SomaXpFeedbackRadioOptionView somaXpFeedbackRadioOptionView, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(somaXpFeedbackRadioOptionView, "");
            somaXpFeedbackRadioOptionView.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setTextColor(i);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(somaXpFeedbackRadioOptionView, "");
        somaXpFeedbackRadioOptionView.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setTextColor(i);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    public final void setOptionIconRes(int i) {
        int i2 = 2 % 2;
        this.optionIconRes = i;
        ColorUtils(i, (Function1<? super Integer, Unit>) new Function1() { // from class: br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackRadioOptionView$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 109;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                Unit unitColorUtilsCompanion = SomaXpFeedbackRadioOptionView.ColorUtilsCompanion(this.ColorUtilsCompanion, ((Integer) obj).intValue());
                int i6 = ColorUtils + 121;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        });
        int i3 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit IsEnabledMessage(SomaXpFeedbackRadioOptionView somaXpFeedbackRadioOptionView, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(somaXpFeedbackRadioOptionView, "");
        somaXpFeedbackRadioOptionView.IsEnabledMessageCompanion.IsEnabledMessage.setImageResource(i);
        Unit unit = Unit.INSTANCE;
        int i5 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setOptionIconTintColor(int i) {
        int i2 = 2 % 2;
        this.optionIconTintColor = i;
        ColorUtils(i, (Function1<? super Integer, Unit>) new Function1() { // from class: br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackRadioOptionView$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 25;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                SomaXpFeedbackRadioOptionView somaXpFeedbackRadioOptionView = this.IsEnabledMessage;
                int iIntValue = ((Integer) obj).intValue();
                if (i5 == 0) {
                    return SomaXpFeedbackRadioOptionView.ColorUtils(somaXpFeedbackRadioOptionView, iIntValue);
                }
                SomaXpFeedbackRadioOptionView.ColorUtils(somaXpFeedbackRadioOptionView, iIntValue);
                throw null;
            }
        });
        int i3 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(SomaXpFeedbackRadioOptionView somaXpFeedbackRadioOptionView, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(somaXpFeedbackRadioOptionView, "");
        somaXpFeedbackRadioOptionView.IsEnabledMessageCompanion.IsEnabledMessage.setImageTintList(ColorStateList.valueOf(i));
        Unit unit = Unit.INSTANCE;
        int i5 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unit;
    }

    public final void setOptionSelected(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.optionSelected = z;
            ColorUtils();
        } else {
            this.optionSelected = z;
            ColorUtils();
            throw null;
        }
    }

    public final void setOption(SomaXpFeedbackEvaluationOption somaXpFeedbackEvaluationOption) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.option = somaXpFeedbackEvaluationOption;
            int i3 = 2 / 0;
            if (somaXpFeedbackEvaluationOption == null) {
                return;
            }
        } else {
            this.option = somaXpFeedbackEvaluationOption;
            if (somaXpFeedbackEvaluationOption == null) {
                return;
            }
        }
        setOptionText(somaXpFeedbackEvaluationOption.ColorUtilsCompanion());
        ConstraintLayout constraintLayoutFlutterError = this.IsEnabledMessageCompanion.FlutterError();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFlutterError, "");
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(constraintLayoutFlutterError, false, true, somaXpFeedbackEvaluationOption.ColorUtilsCompanion(), 1);
        setOptionSelected(this.optionSelected);
        int i4 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setRotateIcon(boolean z) {
        int i = 2 % 2;
        this.rotateIcon = z;
        if (!z) {
            this.IsEnabledMessageCompanion.IsEnabledMessage.setRotation(0.0f);
            return;
        }
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion.IsEnabledMessage.setRotation(180.0f);
            throw null;
        }
        this.IsEnabledMessageCompanion.IsEnabledMessage.setRotation(180.0f);
        int i3 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private static void ColorUtils(int p0, Function1<? super Integer, Unit> p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (p0 != 0) {
            p1.invoke(Integer.valueOf(p0));
        }
        int i4 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 78 / 0;
        }
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackRadioOptionView$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 35;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SomaXpFeedbackRadioOptionView.IsEnabledMessageCompanion(this.FlutterError, view);
                int i5 = IsEnabledMessageCompanion + 51;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtils(java.lang.Object[] r6) {
        /*
            r0 = 0
            r1 = r6[r0]
            br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackRadioOptionView r1 = (br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackRadioOptionView) r1
            r2 = 1
            r6 = r6[r2]
            android.view.View r6 = (android.view.View) r6
            r3 = 2
            int r4 = r3 % r3
            int r4 = br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackRadioOptionView.IsEnabledMessageCompanion
            int r4 = r4 + 117
            int r5 = r4 % 128
            br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackRadioOptionView.ColorUtilsCompanion = r5
            int r4 = r4 % r3
            java.lang.String r5 = ""
            if (r4 != 0) goto L26
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r5)
            boolean r4 = r1.optionSelected
            r5 = 6
            int r5 = r5 / r0
            r0 = r4 ^ 1
            if (r0 == 0) goto L3f
            goto L2d
        L26:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r5)
            boolean r0 = r1.optionSelected
            if (r0 != 0) goto L3f
        L2d:
            r1.setOptionSelected(r2)
            kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r0 = r1.onOptionSelected
            if (r0 == 0) goto L3f
            int r6 = r6.getId()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r0.invoke(r6)
        L3f:
            int r6 = br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackRadioOptionView.IsEnabledMessageCompanion
            int r6 = r6 + 43
            int r0 = r6 % 128
            br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackRadioOptionView.ColorUtilsCompanion = r0
            int r6 = r6 % r3
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackRadioOptionView.ColorUtils(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtils() {
        /*
            r12 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackRadioOptionView.ColorUtilsCompanion
            int r2 = r1 + 67
            int r3 = r2 % 128
            br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackRadioOptionView.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackEvaluationOption r2 = r12.option
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L35
            int r1 = r1 + 29
            int r5 = r1 % 128
            br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackRadioOptionView.IsEnabledMessageCompanion = r5
            int r1 = r1 % r0
            boolean r1 = r2.Messages_gKt()
            if (r1 != r4) goto L35
            br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackEvaluationOption r1 = r12.option
            if (r1 == 0) goto L35
            int r2 = br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackRadioOptionView.IsEnabledMessageCompanion
            int r2 = r2 + 33
            int r5 = r2 % 128
            br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackRadioOptionView.ColorUtilsCompanion = r5
            int r2 = r2 % r0
            boolean r1 = r1.IsEnabledMessage()
            if (r1 == r4) goto L33
            goto L35
        L33:
            r1 = r4
            goto L3f
        L35:
            int r1 = br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackRadioOptionView.IsEnabledMessageCompanion
            int r1 = r1 + 107
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackRadioOptionView.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r1 = r3
        L3f:
            r12.setRotateIcon(r1)
            boolean r1 = r12.optionSelected
            r1 = r1 ^ r4
            if (r1 == 0) goto L4b
            r12.ColorUtilsCompanion()
            return
        L4b:
            int r1 = br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackRadioOptionView.ColorUtilsCompanion
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackRadioOptionView.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L77
            java.lang.Object[] r8 = new java.lang.Object[r4]
            r8[r3] = r12
            int r9 = br.com.xp.carteira.di.DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion()
            int r10 = br.com.xp.carteira.di.DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion()
            int r6 = br.com.xp.carteira.di.DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion()
            int r11 = br.com.xp.carteira.di.DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion()
            r5 = 189655803(0xb4deafb, float:3.9658344E-32)
            r7 = -189655802(0xfffffffff4b21506, float:-1.12872955E32)
            FlutterError(r5, r6, r7, r8, r9, r10, r11)
            r0 = 87
            int r0 = r0 / r3
            return
        L77:
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r4[r3] = r12
            int r5 = br.com.xp.carteira.di.DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion()
            int r6 = br.com.xp.carteira.di.DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion()
            int r2 = br.com.xp.carteira.di.DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion()
            int r7 = br.com.xp.carteira.di.DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion()
            r1 = 189655803(0xb4deafb, float:3.9658344E-32)
            r3 = -189655802(0xfffffffff4b21506, float:-1.12872955E32)
            FlutterError(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackRadioOptionView.ColorUtils():void");
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Integer numToggleMessage;
        SomaXpFeedbackRadioOptionView somaXpFeedbackRadioOptionView = (SomaXpFeedbackRadioOptionView) objArr[0];
        int i = 2 % 2;
        LottieAnimationView lottieAnimationView = somaXpFeedbackRadioOptionView.IsEnabledMessageCompanion.IsEnabledMessage;
        SomaXpFeedbackEvaluationOption somaXpFeedbackEvaluationOption = somaXpFeedbackRadioOptionView.option;
        Object obj = null;
        if (somaXpFeedbackEvaluationOption == null || somaXpFeedbackEvaluationOption.IsEnabledMessage()) {
            lottieAnimationView.setRepeatCount(0);
            SomaXpFeedbackEvaluationOption somaXpFeedbackEvaluationOption2 = somaXpFeedbackRadioOptionView.option;
            if (somaXpFeedbackEvaluationOption2 != null && (numToggleMessage = somaXpFeedbackEvaluationOption2.ToggleMessage()) != null) {
                lottieAnimationView.setAnimation(numToggleMessage.intValue());
                if (!lottieAnimationView.isShown()) {
                    lottieAnimationView.IsEnabledMessage = true;
                    return null;
                }
                lottieAnimationView.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                lottieAnimationView.ColorUtilsCompanion();
                return null;
            }
            SomaXpFeedbackEvaluationOption somaXpFeedbackEvaluationOption3 = somaXpFeedbackRadioOptionView.option;
            if (somaXpFeedbackEvaluationOption3 != null) {
                String str = (String) SomaXpFeedbackEvaluationOption.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaXpFeedbackEvaluationOption3}, 2105571058, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -2105571057);
                if (str != null) {
                    lottieAnimationView.setAnimation(str);
                    if (!lottieAnimationView.isShown()) {
                        lottieAnimationView.IsEnabledMessage = true;
                        return null;
                    }
                    int i2 = ColorUtilsCompanion + 83;
                    IsEnabledMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    lottieAnimationView.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                    lottieAnimationView.ColorUtilsCompanion();
                    return null;
                }
            }
            SomaXpFeedbackEvaluationOption somaXpFeedbackEvaluationOption4 = somaXpFeedbackRadioOptionView.option;
            if (somaXpFeedbackEvaluationOption4 != null) {
                int i4 = IsEnabledMessageCompanion + 61;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    somaXpFeedbackRadioOptionView.setOptionIconRes(((Integer) SomaXpFeedbackEvaluationOption.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaXpFeedbackEvaluationOption4}, 477856217, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -477856217)).intValue());
                    int i5 = 74 / 0;
                } else {
                    somaXpFeedbackRadioOptionView.setOptionIconRes(((Integer) SomaXpFeedbackEvaluationOption.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaXpFeedbackEvaluationOption4}, 477856217, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -477856217)).intValue());
                }
            }
        } else {
            int i6 = IsEnabledMessageCompanion + 15;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            SomaXpFeedbackEvaluationOption somaXpFeedbackEvaluationOption5 = somaXpFeedbackRadioOptionView.option;
            if (somaXpFeedbackEvaluationOption5 != null) {
                somaXpFeedbackRadioOptionView.setOptionIconRes(((Integer) SomaXpFeedbackEvaluationOption.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaXpFeedbackEvaluationOption5}, 477856217, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -477856217)).intValue());
                return null;
            }
        }
        int i8 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        LottieAnimationView lottieAnimationView = this.IsEnabledMessageCompanion.IsEnabledMessage;
        SomaXpFeedbackEvaluationOption somaXpFeedbackEvaluationOption = this.option;
        if (somaXpFeedbackEvaluationOption != null) {
            int i2 = IsEnabledMessageCompanion + 29;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (!somaXpFeedbackEvaluationOption.IsEnabledMessage()) {
                SomaXpFeedbackEvaluationOption somaXpFeedbackEvaluationOption2 = this.option;
                if (somaXpFeedbackEvaluationOption2 != null) {
                    setOptionIconRes(somaXpFeedbackEvaluationOption2.FlutterError());
                    return;
                }
                return;
            }
        }
        lottieAnimationView.setRepeatCount(0);
        SomaXpFeedbackEvaluationOption somaXpFeedbackEvaluationOption3 = this.option;
        if (somaXpFeedbackEvaluationOption3 != null) {
            int i4 = ColorUtilsCompanion + 67;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                somaXpFeedbackEvaluationOption3.IsEnabledMessageCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Integer numIsEnabledMessageCompanion = somaXpFeedbackEvaluationOption3.IsEnabledMessageCompanion();
            if (numIsEnabledMessageCompanion != null) {
                lottieAnimationView.setAnimation(numIsEnabledMessageCompanion.intValue());
                if (!lottieAnimationView.isShown()) {
                    lottieAnimationView.IsEnabledMessage = true;
                    return;
                } else {
                    lottieAnimationView.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                    lottieAnimationView.ColorUtilsCompanion();
                    return;
                }
            }
        }
        SomaXpFeedbackEvaluationOption somaXpFeedbackEvaluationOption4 = this.option;
        if (somaXpFeedbackEvaluationOption4 != null) {
            int i5 = IsEnabledMessageCompanion + 1;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            String strColorUtils = somaXpFeedbackEvaluationOption4.ColorUtils();
            if (strColorUtils != null) {
                lottieAnimationView.setAnimation(strColorUtils);
                if (!lottieAnimationView.isShown()) {
                    lottieAnimationView.IsEnabledMessage = true;
                    return;
                }
                int i7 = ColorUtilsCompanion + 59;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    lottieAnimationView.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                    lottieAnimationView.ColorUtilsCompanion();
                    return;
                } else {
                    lottieAnimationView.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                    lottieAnimationView.ColorUtilsCompanion();
                    int i8 = 45 / 0;
                    return;
                }
            }
        }
        SomaXpFeedbackEvaluationOption somaXpFeedbackEvaluationOption5 = this.option;
        if (somaXpFeedbackEvaluationOption5 != null) {
            int i9 = ColorUtilsCompanion + 111;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            setOptionIconRes(somaXpFeedbackEvaluationOption5.FlutterError());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/feedback/SomaXpFeedbackRadioOptionView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void ColorUtilsCompanion(AttributeSet p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(p0, R.styleable.MediaSessionCompatRegistrationCallbackHandler, this.FlutterError, this.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompatApi21Impl);
        setOptionText(string != null ? string : "");
        setOptionTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompat, this.optionTextColor));
        setOptionIconRes(typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlaybackStateCompat1, this.optionIconRes));
        setOptionIconTintColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatActions, this.optionIconTintColor));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        int i4 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SomaXpFeedbackRadioOptionView somaXpFeedbackRadioOptionView = (SomaXpFeedbackRadioOptionView) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(646438835, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -646438833, new Object[]{somaXpFeedbackRadioOptionView, view}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion());
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 21;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 20 / 0;
            }
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public final void setOnOptionSelected(Function1<? super Integer, Unit> function1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 59;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.onOptionSelected = function1;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final boolean getRotateIcon() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 61;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.rotateIcon;
        int i5 = i2 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 89 / 0;
        }
        return z;
    }

    public final int getOptionTextColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.optionTextColor;
        }
        throw null;
    }

    public final String getOptionText() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.optionText;
        int i5 = i3 + 15;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean getOptionSelected() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 1;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.optionSelected;
        int i5 = i2 + 99;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final int getOptionIconTintColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.optionIconTintColor;
        int i6 = i3 + 35;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getOptionIconRes() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.optionIconRes;
        int i6 = i3 + 85;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final SomaXpFeedbackEvaluationOption getOption() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 53;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        SomaXpFeedbackEvaluationOption somaXpFeedbackEvaluationOption = this.option;
        int i4 = i2 + 93;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return somaXpFeedbackEvaluationOption;
        }
        throw null;
    }

    public final Function1<Integer, Unit> getOnOptionSelected() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 73;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Function1 function1 = this.onOptionSelected;
        int i4 = i2 + 67;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return function1;
        }
        throw null;
    }

    private static final void FlutterError(SomaXpFeedbackRadioOptionView somaXpFeedbackRadioOptionView, View view) {
        FlutterError(646438835, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -646438833, new Object[]{somaXpFeedbackRadioOptionView, view}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion());
    }

    private final void FlutterError() {
        FlutterError(189655803, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -189655802, new Object[]{this}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpFeedbackRadioOptionView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpFeedbackRadioOptionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpFeedbackRadioOptionView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        Companion = new Companion(defaultConstructorMarker);
        int i = WakelockPlusApi + 69;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(SomaXpFeedbackRadioOptionView somaXpFeedbackRadioOptionView, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Unit unitFlutterError = FlutterError(somaXpFeedbackRadioOptionView, i);
        int i5 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SomaXpFeedbackRadioOptionView somaXpFeedbackRadioOptionView, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return IsEnabledMessage(somaXpFeedbackRadioOptionView, i);
        }
        IsEnabledMessage(somaXpFeedbackRadioOptionView, i);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SomaXpFeedbackRadioOptionView somaXpFeedbackRadioOptionView, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(somaXpFeedbackRadioOptionView, i);
        int i5 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return unitWakelockPlusApi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaXpFeedbackRadioOptionView somaXpFeedbackRadioOptionView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(-981448002, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 981448002, new Object[]{somaXpFeedbackRadioOptionView, view}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion());
        int i4 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
