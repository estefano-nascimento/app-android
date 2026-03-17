package br.com.xpinc.stock.widget.feedbackmessage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.databinding.FeedbackMessageBinding;
import com.dynatrace.android.callback.Callback;
import com.facetec.sdk.fp;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\rR$\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00108\u0006@\u0007X\u0086\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00108\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u0012\"\u0004\b\u000e\u0010\u0014R\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u001a8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u001b\"\u0004\b\u0013\u0010\u001cR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u001a8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u001b\"\u0004\b\u000f\u0010\u001cR\u0016\u0010\u0016\u001a\u00020\u001d8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0013\u0010\u001e"}, d2 = {"Lbr/com/xpinc/stock/widget/feedbackmessage/FeedbackMessage;", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "Landroid/content/Context;", "p0", "", "p1", "<init>", "(Landroid/content/Context;I)V", "Landroid/os/Bundle;", "", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "()V", "ColorUtils", "IsEnabledMessage", "Lkotlin/Function0;", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function0;", "FlutterError", "(Lkotlin/jvm/functions/Function0;)V", "", "WakelockPlusApiCompanion", "Ljava/lang/String;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)V", "", "Ljava/lang/CharSequence;", "(Ljava/lang/CharSequence;)V", "Lbr/com/xpinc/stock/widget/databinding/FeedbackMessageBinding;", "Lbr/com/xpinc/stock/widget/databinding/FeedbackMessageBinding;", "Builder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FeedbackMessage extends BottomSheetDialog {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Function0<Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Function0<Unit> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private FeedbackMessageBinding WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private CharSequence ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private CharSequence ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private String IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~((~i) | i7);
        int i9 = ~(i3 | i7);
        int i10 = i8 | i9;
        int i11 = i9 | i;
        int i12 = ~(i7 | i);
        int i13 = i2 + i + i4 + (1577873432 * i5) + (977123338 * i6);
        int i14 = i13 * i13;
        int i15 = (((-1026819430) * i2) - 865599488) + ((-647756440) * i) + (i10 * 189531495) + ((-189531495) * i11) + (189531495 * i12) + ((-837287936) * i4) + ((-767557632) * i5) + (1290797056 * i6) + ((-539361280) * i14);
        int i16 = (i2 * (-1177406726)) + 1326046462 + (i * (-1177405720)) + (i10 * 503) + (i11 * AppToAppConstants.ERROR_INVALID_CARDINPUT) + (i12 * 503) + (i4 * (-1177406223)) + (i5 * 1546282648) + (i6 * (-1884272278)) + (i14 * 70909952);
        int i17 = i15 + (i16 * i16 * 451280896);
        return i17 != 1 ? i17 != 2 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr) : ColorUtilsCompanion(objArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackMessage(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, androidx.view.ComponentDialog, android.app.Dialog
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        super.onCreate(p0);
        this.WakelockPlusApiCompanion = FeedbackMessageBinding.IsEnabledMessage(getLayoutInflater());
        setDismissWithAnimation(true);
        setCancelable(true);
        FeedbackMessageBinding feedbackMessageBinding = this.WakelockPlusApiCompanion;
        if (feedbackMessageBinding == null) {
            int i2 = WakelockPlusApi + 1;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 == 0) {
                int i4 = 99 / 0;
            }
            int i5 = WakelockPlusApi + 101;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            feedbackMessageBinding = null;
        }
        setContentView(feedbackMessageBinding.getRoot());
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.view.ComponentDialog, android.app.Dialog
    public final void onStart() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            super.onStart();
            ColorUtils();
            int i3 = WakelockPlusApi + 63;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        super.onStart();
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessageCompanion(FeedbackMessage feedbackMessage) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 73;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(feedbackMessage, "");
        Function0<Unit> function0 = feedbackMessage.IsEnabledMessage;
        if (function0 != null) {
            int i4 = ToggleMessage + 97;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            function0.invoke();
        }
        feedbackMessage.IsEnabledMessage();
        int i6 = ToggleMessage + 15;
        WakelockPlusApi = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 15;
        ToggleMessage = i3 % 128;
        FeedbackMessageBinding feedbackMessageBinding = null;
        if (i3 % 2 == 0) {
            feedbackMessageBinding.hashCode();
            throw null;
        }
        String str = this.IsEnabledMessageCompanion;
        if (str != null) {
            FeedbackMessageBinding feedbackMessageBinding2 = this.WakelockPlusApiCompanion;
            if (feedbackMessageBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackMessageBinding2 = null;
            }
            SomaTextView somaTextView = feedbackMessageBinding2.ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            FeedbackMessageBinding feedbackMessageBinding3 = this.WakelockPlusApiCompanion;
            if (feedbackMessageBinding3 == null) {
                int i4 = WakelockPlusApi + 75;
                ToggleMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    feedbackMessageBinding.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackMessageBinding3 = null;
            }
            feedbackMessageBinding3.ToggleMessageCompanion.setText(str);
        } else {
            FeedbackMessageBinding feedbackMessageBinding4 = this.WakelockPlusApiCompanion;
            if (feedbackMessageBinding4 == null) {
                int i5 = i2 + 77;
                ToggleMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackMessageBinding4 = null;
            }
            SomaTextView somaTextView2 = feedbackMessageBinding4.ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
            ExtentionsKt.FlutterError(somaTextView2);
        }
        CharSequence charSequence = this.ColorUtils;
        if (charSequence != null) {
            FeedbackMessageBinding feedbackMessageBinding5 = this.WakelockPlusApiCompanion;
            if (feedbackMessageBinding5 == null) {
                int i6 = ToggleMessage + 101;
                WakelockPlusApi = i6 % 128;
                if (i6 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    feedbackMessageBinding.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackMessageBinding5 = null;
            }
            LinkText linkText = feedbackMessageBinding5.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(linkText, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{linkText}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            FeedbackMessageBinding feedbackMessageBinding6 = this.WakelockPlusApiCompanion;
            if (feedbackMessageBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackMessageBinding6 = null;
            }
            feedbackMessageBinding6.ColorUtils.setText(charSequence.toString());
            FeedbackMessageBinding feedbackMessageBinding7 = this.WakelockPlusApiCompanion;
            if (feedbackMessageBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackMessageBinding7 = null;
            }
            feedbackMessageBinding7.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.feedbackmessage.FeedbackMessage$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i7 = 2 % 2;
                    int i8 = ColorUtils + 67;
                    FlutterError = i8 % 128;
                    int i9 = i8 % 2;
                    FeedbackMessage.FlutterError(this.IsEnabledMessage, view);
                    int i10 = FlutterError + 93;
                    ColorUtils = i10 % 128;
                    if (i10 % 2 == 0) {
                        throw null;
                    }
                }
            });
        } else {
            FeedbackMessageBinding feedbackMessageBinding8 = this.WakelockPlusApiCompanion;
            if (feedbackMessageBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackMessageBinding8 = null;
            }
            LinkText linkText2 = feedbackMessageBinding8.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(linkText2, "");
            ExtentionsKt.FlutterError(linkText2);
        }
        CharSequence charSequence2 = this.ColorUtilsCompanion;
        if (charSequence2 != null) {
            FeedbackMessageBinding feedbackMessageBinding9 = this.WakelockPlusApiCompanion;
            if (feedbackMessageBinding9 == null) {
                int i7 = ToggleMessage + 95;
                WakelockPlusApi = i7 % 128;
                if (i7 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackMessageBinding9 = null;
            }
            SomaTextView somaTextView3 = feedbackMessageBinding9.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView3}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            FeedbackMessageBinding feedbackMessageBinding10 = this.WakelockPlusApiCompanion;
            if (feedbackMessageBinding10 == null) {
                int i8 = ToggleMessage + 33;
                WakelockPlusApi = i8 % 128;
                int i9 = i8 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackMessageBinding10 = null;
            }
            feedbackMessageBinding10.IsEnabledMessageCompanion.setText(charSequence2);
        } else {
            FeedbackMessageBinding feedbackMessageBinding11 = this.WakelockPlusApiCompanion;
            if (feedbackMessageBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackMessageBinding11 = null;
            }
            SomaTextView somaTextView4 = feedbackMessageBinding11.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView4, "");
            ExtentionsKt.FlutterError(somaTextView4);
        }
        FeedbackMessageBinding feedbackMessageBinding12 = this.WakelockPlusApiCompanion;
        if (feedbackMessageBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            feedbackMessageBinding = feedbackMessageBinding12;
        }
        feedbackMessageBinding.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.feedbackmessage.FeedbackMessage$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i10 = 2 % 2;
                int i11 = FlutterError + 61;
                IsEnabledMessageCompanion = i11 % 128;
                int i12 = i11 % 2;
                FeedbackMessage.ColorUtilsCompanion(this.IsEnabledMessage, view);
                int i13 = FlutterError + 7;
                IsEnabledMessageCompanion = i13 % 128;
                if (i13 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        FeedbackMessage feedbackMessage = (FeedbackMessage) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(feedbackMessage, "");
        Function0<Unit> function0 = feedbackMessage.FlutterError;
        if (function0 != null) {
            int i2 = WakelockPlusApi + 97;
            ToggleMessage = i2 % 128;
            if (i2 % 2 == 0) {
                function0.invoke();
                throw null;
            }
            function0.invoke();
        }
        feedbackMessage.IsEnabledMessage();
        int i3 = WakelockPlusApi + 17;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 71 / 0;
        }
        return null;
    }

    private void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 27;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        dismiss();
        int i4 = WakelockPlusApi + 93;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\u000e\u001a\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u000b\u001a\u00020\u0011¢\u0006\u0004\b\u000b\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/widget/feedbackmessage/FeedbackMessage$Builder;", "", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "", "FlutterError", "(Ljava/lang/String;)Lbr/com/xpinc/stock/widget/feedbackmessage/FeedbackMessage$Builder;", "", "(Ljava/lang/CharSequence;)Lbr/com/xpinc/stock/widget/feedbackmessage/FeedbackMessage$Builder;", "IsEnabledMessageCompanion", "Lkotlin/Function0;", "", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function0;)Lbr/com/xpinc/stock/widget/feedbackmessage/FeedbackMessage$Builder;", "ColorUtils", "Lbr/com/xpinc/stock/widget/feedbackmessage/FeedbackMessage;", "()Lbr/com/xpinc/stock/widget/feedbackmessage/FeedbackMessage;", "Lbr/com/xpinc/stock/widget/feedbackmessage/FeedbackMessage;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final FeedbackMessage IsEnabledMessage;

        public Builder(Context context) {
            Intrinsics.checkNotNullParameter(context, "");
            this.IsEnabledMessage = new FeedbackMessage(context, R.style.ToggleMessage);
        }

        public final Builder FlutterError(String p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 59;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                this.IsEnabledMessage.IsEnabledMessageCompanion(p0);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessage.IsEnabledMessageCompanion(p0);
            int i3 = IsEnabledMessageCompanion + 3;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return this;
        }

        public final Builder FlutterError(CharSequence p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 105;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                this.IsEnabledMessage.IsEnabledMessage(p0);
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessage.IsEnabledMessage(p0);
            int i3 = ColorUtilsCompanion + 45;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return this;
        }

        public final Builder IsEnabledMessageCompanion(CharSequence p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 81;
            ColorUtilsCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                FeedbackMessage.IsEnabledMessageCompanion(520150423, new Object[]{this.IsEnabledMessage, p0}, -520150421, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            FeedbackMessage.IsEnabledMessageCompanion(520150423, new Object[]{this.IsEnabledMessage, p0}, -520150421, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
            int i3 = IsEnabledMessageCompanion + 119;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return this;
            }
            obj.hashCode();
            throw null;
        }

        public final Builder ColorUtilsCompanion(Function0<Unit> p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 57;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                FeedbackMessage.IsEnabledMessageCompanion(-1837492576, new Object[]{this.IsEnabledMessage, p0}, 1837492577, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
                int i3 = 39 / 0;
            } else {
                FeedbackMessage.IsEnabledMessageCompanion(-1837492576, new Object[]{this.IsEnabledMessage, p0}, 1837492577, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
            }
            int i4 = ColorUtilsCompanion + 101;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return this;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Builder ColorUtils(Function0<Unit> p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 51;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                this.IsEnabledMessage.ColorUtils(p0);
                return this;
            }
            this.IsEnabledMessage.ColorUtils(p0);
            throw null;
        }

        public final FeedbackMessage IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 7;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.IsEnabledMessage;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        FeedbackMessage feedbackMessage = (FeedbackMessage) objArr[0];
        CharSequence charSequence = (CharSequence) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        feedbackMessage.ColorUtilsCompanion = charSequence;
        int i5 = i3 + 91;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 43 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        FeedbackMessage feedbackMessage = (FeedbackMessage) objArr[0];
        Function0<Unit> function0 = (Function0) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        feedbackMessage.FlutterError = function0;
        int i5 = i3 + 11;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    public final void IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 97;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        this.IsEnabledMessageCompanion = str;
        int i5 = i2 + 59;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void ColorUtils(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 37;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        this.IsEnabledMessage = function0;
        int i5 = i2 + 49;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void FlutterError(Function0<Unit> function0) {
        IsEnabledMessageCompanion(-1837492576, new Object[]{this, function0}, 1837492577, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    public final void IsEnabledMessage(CharSequence charSequence) {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 111;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        this.ColorUtils = charSequence;
        int i5 = i2 + 119;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void FlutterError(CharSequence charSequence) {
        IsEnabledMessageCompanion(520150423, new Object[]{this, charSequence}, -520150421, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    private static final void IsEnabledMessage(FeedbackMessage feedbackMessage) {
        IsEnabledMessageCompanion(-24891361, new Object[]{feedbackMessage}, 24891361, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    private static /* synthetic */ void IsEnabledMessage(FeedbackMessage feedbackMessage, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessageCompanion(-24891361, new Object[]{feedbackMessage}, 24891361, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
                Callback.onClick_exit();
                int i4 = 34 / 0;
            } else {
                IsEnabledMessageCompanion(-24891361, new Object[]{feedbackMessage}, 24891361, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ColorUtils(FeedbackMessage feedbackMessage, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessageCompanion(feedbackMessage);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            IsEnabledMessageCompanion(feedbackMessage);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 103;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void FlutterError(FeedbackMessage feedbackMessage, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(feedbackMessage, view);
        int i4 = ToggleMessage + 39;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(FeedbackMessage feedbackMessage, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(feedbackMessage, view);
        if (i3 != 0) {
            throw null;
        }
    }
}
