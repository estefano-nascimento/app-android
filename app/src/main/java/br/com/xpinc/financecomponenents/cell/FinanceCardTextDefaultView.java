package br.com.xpinc.financecomponenents.cell;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.SimpleSwipeListener;
import br.com.xpinc.financecomponenents.databinding.FinanceCardTextDefaultViewBinding;
import br.com.xpinc.riskgenius.geniusenable.BuildConfig;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00188\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R.\u0010(\u001a\u0004\u0018\u00010'2\b\u0010 \u001a\u0004\u0018\u00010'8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R.\u0010.\u001a\u0004\u0018\u00010'2\b\u0010 \u001a\u0004\u0018\u00010'8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010)\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R.\u00101\u001a\u0004\u0018\u00010'2\b\u0010 \u001a\u0004\u0018\u00010'8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010)\u001a\u0004\b2\u0010+\"\u0004\b3\u0010-R.\u00104\u001a\u0004\u0018\u00010'2\b\u0010 \u001a\u0004\u0018\u00010'8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u0010)\u001a\u0004\b5\u0010+\"\u0004\b6\u0010-R.\u00107\u001a\u0004\u0018\u00010'2\b\u0010 \u001a\u0004\u0018\u00010'8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b7\u0010)\u001a\u0004\b8\u0010+\"\u0004\b9\u0010-R.\u0010:\u001a\u0004\u0018\u00010'2\b\u0010 \u001a\u0004\u0018\u00010'8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010)\u001a\u0004\b;\u0010+\"\u0004\b<\u0010-R.\u0010=\u001a\u0004\u0018\u00010\u00042\b\u0010 \u001a\u0004\u0018\u00010\u00048\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR.\u0010C\u001a\u0004\u0018\u00010\u00042\b\u0010 \u001a\u0004\u0018\u00010\u00048\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010>\u001a\u0004\bD\u0010@\"\u0004\bE\u0010BR.\u0010F\u001a\u0004\u0018\u00010\u00042\b\u0010 \u001a\u0004\u0018\u00010\u00048\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010>\u001a\u0004\bG\u0010@\"\u0004\bH\u0010BR*\u0010I\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010\"\u001a\u0004\bJ\u0010$\"\u0004\bK\u0010&R\u001b\u0010M\u001a\u00020L8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bM\u0010O"}, d2 = {"Lbr/com/xpinc/financecomponenents/cell/FinanceCardTextDefaultView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "", "p1", "Landroid/util/AttributeSet;", "p2", "<init>", "(Landroid/content/Context;ILandroid/util/AttributeSet;)V", "", "FlutterError", "()V", "ColorUtilsCompanion", "IsEnabledMessage", "IsEnabledMessageCompanion", "Landroid/util/AttributeSet;", "Lbr/com/xpinc/financecomponenents/databinding/FinanceCardTextDefaultViewBinding;", "binding", "Lbr/com/xpinc/financecomponenents/databinding/FinanceCardTextDefaultViewBinding;", "getBinding", "()Lbr/com/xpinc/financecomponenents/databinding/FinanceCardTextDefaultViewBinding;", "setBinding", "(Lbr/com/xpinc/financecomponenents/databinding/FinanceCardTextDefaultViewBinding;)V", "Lkotlin/Function0;", "clickListener", "Lkotlin/jvm/functions/Function0;", "getClickListener", "()Lkotlin/jvm/functions/Function0;", "setClickListener", "(Lkotlin/jvm/functions/Function0;)V", "", "value", "hasSwipe", "Z", "getHasSwipe", "()Z", "setHasSwipe", "(Z)V", "", "headingText", "Ljava/lang/String;", "getHeadingText", "()Ljava/lang/String;", "setHeadingText", "(Ljava/lang/String;)V", "firstDescription", "getFirstDescription", "setFirstDescription", "secondDescription", "getSecondDescription", "setSecondDescription", "firstDescriptionValue", "getFirstDescriptionValue", "setFirstDescriptionValue", "secondDescriptionValue", "getSecondDescriptionValue", "setSecondDescriptionValue", "statusDescription", "getStatusDescription", "setStatusDescription", "statusIcon", "Ljava/lang/Integer;", "getStatusIcon", "()Ljava/lang/Integer;", "setStatusIcon", "(Ljava/lang/Integer;)V", "statusColor", "getStatusColor", "setStatusColor", "cardViewBackgroundColor", "getCardViewBackgroundColor", "setCardViewBackgroundColor", "hasAction", "getHasAction", "setHasAction", "Lbr/com/xpinc/financecomponenents/SimpleSwipeListener;", "ColorUtils", "Lkotlin/Lazy;", "()Lbr/com/xpinc/financecomponenents/SimpleSwipeListener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinanceCardTextDefaultView extends LinearLayout {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Lazy ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final AttributeSet FlutterError;
    private FinanceCardTextDefaultViewBinding binding;
    private Integer cardViewBackgroundColor;
    private Function0<Unit> clickListener;
    private String firstDescription;
    private String firstDescriptionValue;
    private boolean hasAction;
    private boolean hasSwipe;
    private String headingText;
    private String secondDescription;
    private String secondDescriptionValue;
    private Integer statusColor;
    private String statusDescription;
    private Integer statusIcon;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i3 | i2 | i5;
        int i8 = (~((~i5) | i2)) | i3;
        int i9 = ~((~i3) | i2);
        int i10 = i3 + i2 + i6 + (1132004924 * i) + ((-2047965933) * i4);
        int i11 = i10 * i10;
        int i12 = ((1650805025 * i3) - 289800192) + ((-1513965855) * i2) + ((-565098208) * i7) + (i8 * 565098208) + (565098208 * i9) + ((-2079064064) * i6) + (1823473664 * i) + (830210048 * i4) + ((-1143341056) * i11);
        int i13 = ((i3 * (-767560105)) - 1188649921) + (i2 * (-767559017)) + (i7 * (-544)) + (i8 * 544) + (i9 * 544) + (i6 * (-767559561)) + (i * 1544553956) + (i4 * (-1468578859)) + (i11 * (-2108293120));
        int i14 = i12 + (i13 * i13 * (-2075787264));
        if (i14 != 1) {
            return i14 != 2 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
        }
        final FinanceCardTextDefaultView financeCardTextDefaultView = (FinanceCardTextDefaultView) objArr[0];
        int i15 = 2 % 2;
        financeCardTextDefaultView.binding.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage.add(financeCardTextDefaultView.ColorUtils());
        financeCardTextDefaultView.binding.WakelockPlusApiCompanionExternalSyntheticLambda0.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.financecomponenents.cell.FinanceCardTextDefaultView$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i16 = 2 % 2;
                int i17 = FlutterError + 33;
                IsEnabledMessageCompanion = i17 % 128;
                int i18 = i17 % 2;
                FinanceCardTextDefaultView.FlutterError(this.IsEnabledMessage, view);
                int i19 = IsEnabledMessageCompanion + 79;
                FlutterError = i19 % 128;
                if (i19 % 2 != 0) {
                    int i20 = 31 / 0;
                }
            }
        });
        int i16 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i16 % 128;
        int i17 = i16 % 2;
        return null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FinanceCardTextDefaultView(Context context, int i, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            i = R.attr.FlutterError;
            int i3 = 2 % 2;
        }
        if ((i2 & 4) != 0) {
            int i4 = ColorUtilsCompanion + 95;
            int i5 = i4 % 128;
            IsEnabledMessage = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 65;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            attributeSet = null;
        }
        this(context, i, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private FinanceCardTextDefaultView(Context context, int i, AttributeSet attributeSet) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = attributeSet;
        FinanceCardTextDefaultViewBinding financeCardTextDefaultViewBindingIsEnabledMessage = FinanceCardTextDefaultViewBinding.IsEnabledMessage(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(financeCardTextDefaultViewBindingIsEnabledMessage, "");
        this.binding = financeCardTextDefaultViewBindingIsEnabledMessage;
        this.hasAction = true;
        this.ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financecomponenents.cell.FinanceCardTextDefaultView$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                SimpleSwipeListener simpleSwipeListenerColorUtils;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 51;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    simpleSwipeListenerColorUtils = FinanceCardTextDefaultView.ColorUtils(this.IsEnabledMessage);
                    int i4 = 33 / 0;
                } else {
                    simpleSwipeListenerColorUtils = FinanceCardTextDefaultView.ColorUtils(this.IsEnabledMessage);
                }
                int i5 = ColorUtilsCompanion + 23;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return simpleSwipeListenerColorUtils;
                }
                throw null;
            }
        });
        ColorUtilsCompanion(BuildConfig.IsEnabledMessage(), new Object[]{this}, -831653074, 831653076, BuildConfig.IsEnabledMessage(), BuildConfig.IsEnabledMessage(), BuildConfig.IsEnabledMessage());
        ColorUtilsCompanion(BuildConfig.IsEnabledMessage(), new Object[]{this}, -1942515618, 1942515619, BuildConfig.IsEnabledMessage(), BuildConfig.IsEnabledMessage(), BuildConfig.IsEnabledMessage());
    }

    public final void setHasSwipe(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.hasSwipe = z;
            this.binding.WakelockPlusApiCompanionExternalSyntheticLambda0.setSwipeEnabled(this.hasSwipe);
        } else {
            this.hasSwipe = z;
            this.binding.WakelockPlusApiCompanionExternalSyntheticLambda0.setSwipeEnabled(this.hasSwipe);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setHeadingText(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financecomponenents.cell.FinanceCardTextDefaultView.IsEnabledMessage
            int r1 = r1 + 47
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.cell.FinanceCardTextDefaultView.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            r3.headingText = r4
            r1 = 48
            int r1 = r1 / 0
            if (r4 == 0) goto L24
            goto L1b
        L17:
            r3.headingText = r4
            if (r4 == 0) goto L24
        L1b:
            br.com.xpinc.financecomponenents.databinding.FinanceCardTextDefaultViewBinding r1 = r3.binding
            com.xpinc.soma.typography.SomaTextView r1 = r1.ToggleMessageCompanion
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r1.setText(r4)
        L24:
            int r4 = br.com.xpinc.financecomponenents.cell.FinanceCardTextDefaultView.IsEnabledMessage
            int r4 = r4 + 117
            int r1 = r4 % 128
            br.com.xpinc.financecomponenents.cell.FinanceCardTextDefaultView.ColorUtilsCompanion = r1
            int r4 = r4 % r0
            if (r4 != 0) goto L33
            r4 = 83
            int r4 = r4 / 0
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.cell.FinanceCardTextDefaultView.setHeadingText(java.lang.String):void");
    }

    public final void setFirstDescription(String str) {
        int i = 2 % 2;
        this.firstDescription = str;
        if (str != null) {
            this.binding.IsEnabledMessageCompanion.setText(str);
            int i2 = ColorUtilsCompanion + 105;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setSecondDescription(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financecomponenents.cell.FinanceCardTextDefaultView.IsEnabledMessage
            int r1 = r1 + 111
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.cell.FinanceCardTextDefaultView.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            r3.secondDescription = r4
            r1 = 8
            int r1 = r1 / 0
            if (r4 == 0) goto L24
            goto L1b
        L17:
            r3.secondDescription = r4
            if (r4 == 0) goto L24
        L1b:
            br.com.xpinc.financecomponenents.databinding.FinanceCardTextDefaultViewBinding r1 = r3.binding
            com.xpinc.soma.typography.SomaTextView r1 = r1.Messages_gKt
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r1.setText(r4)
        L24:
            int r4 = br.com.xpinc.financecomponenents.cell.FinanceCardTextDefaultView.IsEnabledMessage
            int r4 = r4 + 33
            int r1 = r4 % 128
            br.com.xpinc.financecomponenents.cell.FinanceCardTextDefaultView.ColorUtilsCompanion = r1
            int r4 = r4 % r0
            if (r4 == 0) goto L30
            return
        L30:
            r4 = 0
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.cell.FinanceCardTextDefaultView.setSecondDescription(java.lang.String):void");
    }

    public final void setFirstDescriptionValue(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 21;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.firstDescriptionValue = str;
        if (str != null) {
            int i5 = i2 + 125;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            this.binding.ColorUtils.setText(str);
        }
    }

    public final void setSecondDescriptionValue(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.secondDescriptionValue = str;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.secondDescriptionValue = str;
        if (str != null) {
            this.binding.ToggleMessage.setText(str);
            int i3 = IsEnabledMessage + 9;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    public final void setStatusDescription(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.statusDescription = str;
        if (str != null) {
            this.binding.WakelockPlusApiCompanion.setText(str);
        }
        int i4 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 85 / 0;
        }
    }

    public final void setStatusIcon(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 45;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.statusIcon = num;
        if (num != null) {
            int i5 = i2 + 57;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            Drawable drawable = ContextCompat.getDrawable(getContext(), num.intValue());
            int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.ToggleMessage);
            SomaTextView somaTextView = this.binding.WakelockPlusApiCompanion;
            somaTextView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            somaTextView.setCompoundDrawablePadding(dimensionPixelOffset);
        }
        int i7 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
    }

    public final void setStatusColor(Integer num) {
        int i = 2 % 2;
        this.statusColor = num;
        if (num != null) {
            int i2 = IsEnabledMessage + 25;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int color = ContextCompat.getColor(getContext(), num.intValue());
            SomaTextView somaTextView = this.binding.WakelockPlusApiCompanion;
            somaTextView.setTextColor(color);
            Drawable[] compoundDrawables = somaTextView.getCompoundDrawables();
            Intrinsics.checkNotNullExpressionValue(compoundDrawables, "");
            Drawable drawable = (Drawable) ArraysKt.firstOrNull(compoundDrawables);
            if (drawable != null) {
                drawable.setTint(color);
                int i4 = IsEnabledMessage + 123;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        }
    }

    public final void setCardViewBackgroundColor(Integer num) {
        int i = 2 % 2;
        this.cardViewBackgroundColor = num;
        if (num != null) {
            this.binding.FlutterError.setCardBackgroundColor(ContextCompat.getColor(getContext(), num.intValue()));
            int i2 = IsEnabledMessage + 111;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final void ColorUtilsCompanion(FinanceCardTextDefaultView financeCardTextDefaultView) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(financeCardTextDefaultView, "");
        Function0<Unit> function0 = financeCardTextDefaultView.clickListener;
        if (function0 != null) {
            int i2 = ColorUtilsCompanion + 63;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            function0.invoke();
            int i4 = ColorUtilsCompanion + 67;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        financeCardTextDefaultView.IsEnabledMessage();
    }

    public final void setHasAction(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.hasAction = z;
        if (!z) {
            this.binding.IsEnabledMessage.setOnClickListener(null);
            this.binding.IsEnabledMessage.setBackground(null);
            return;
        }
        this.binding.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.financecomponenents.cell.FinanceCardTextDefaultView$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 49;
                IsEnabledMessageCompanion = i5 % 128;
                Object obj = null;
                if (i5 % 2 != 0) {
                    FinanceCardTextDefaultView.IsEnabledMessage(this.ColorUtilsCompanion, view);
                    throw null;
                }
                FinanceCardTextDefaultView.IsEnabledMessage(this.ColorUtilsCompanion, view);
                int i6 = ColorUtils + 109;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        });
        int i4 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final SimpleSwipeListener ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (SimpleSwipeListener) this.ColorUtils.getValue();
        }
        throw null;
    }

    private static final SimpleSwipeListener WakelockPlusApi(final FinanceCardTextDefaultView financeCardTextDefaultView) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(financeCardTextDefaultView, "");
        SimpleSwipeListener simpleSwipeListener = new SimpleSwipeListener(new Function0() { // from class: br.com.xpinc.financecomponenents.cell.FinanceCardTextDefaultView$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 73;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = FinanceCardTextDefaultView.FlutterError(this.FlutterError);
                int i5 = ColorUtilsCompanion + 37;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        }, new Function0() { // from class: br.com.xpinc.financecomponenents.cell.FinanceCardTextDefaultView$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 113;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = FinanceCardTextDefaultView.IsEnabledMessage(this.IsEnabledMessageCompanion);
                int i5 = ColorUtils + 9;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        });
        int i2 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return simpleSwipeListener;
    }

    private static final Unit ToggleMessageCompanion(FinanceCardTextDefaultView financeCardTextDefaultView) {
        View view;
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 91;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(financeCardTextDefaultView, "");
            view = financeCardTextDefaultView.binding.WakelockPlusApi;
            i = 1;
        } else {
            Intrinsics.checkNotNullParameter(financeCardTextDefaultView, "");
            view = financeCardTextDefaultView.binding.WakelockPlusApi;
            i = 0;
        }
        view.setVisibility(i);
        return Unit.INSTANCE;
    }

    private static final Unit ToggleMessage(FinanceCardTextDefaultView financeCardTextDefaultView) {
        View view;
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 117;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(financeCardTextDefaultView, "");
            view = financeCardTextDefaultView.binding.WakelockPlusApi;
            i = 91;
        } else {
            Intrinsics.checkNotNullParameter(financeCardTextDefaultView, "");
            view = financeCardTextDefaultView.binding.WakelockPlusApi;
            i = 8;
        }
        view.setVisibility(i);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 48 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        FinanceCardTextDefaultView financeCardTextDefaultView = (FinanceCardTextDefaultView) objArr[0];
        int i = 2 % 2;
        TypedArray typedArrayObtainStyledAttributes = financeCardTextDefaultView.getContext().obtainStyledAttributes(financeCardTextDefaultView.FlutterError, R.styleable.MediaBrowserCompatMediaBrowserImplApi213);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.MediaBrowserCompatMediaBrowserImplApi216);
        if (string != null) {
            int i2 = IsEnabledMessage + 49;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            financeCardTextDefaultView.setFirstDescription(string);
        }
        financeCardTextDefaultView.setCardViewBackgroundColor(Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaBrowserCompatMediaBrowserImplApi215, R.color.ToggleMessage)));
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.MediaBrowserCompatMediaBrowserImplApi212);
        if (string2 != null) {
            financeCardTextDefaultView.setFirstDescriptionValue(string2);
        }
        String string3 = typedArrayObtainStyledAttributes.getString(R.styleable.MediaBrowserCompatMediaBrowserImplApi26);
        Object obj = null;
        if (string3 != null) {
            int i4 = ColorUtilsCompanion + 27;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                financeCardTextDefaultView.setSecondDescription(string3);
                obj.hashCode();
                throw null;
            }
            financeCardTextDefaultView.setSecondDescription(string3);
        }
        String string4 = typedArrayObtainStyledAttributes.getString(R.styleable.MediaBrowserCompatMediaBrowserImplBase1);
        if (string4 != null) {
            financeCardTextDefaultView.setSecondDescriptionValue(string4);
        }
        String string5 = typedArrayObtainStyledAttributes.getString(R.styleable.MediaBrowserCompatMediaBrowserImplApi217);
        if (string5 != null) {
            financeCardTextDefaultView.setHeadingText(string5);
            int i5 = ColorUtilsCompanion + 61;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        String string6 = typedArrayObtainStyledAttributes.getString(R.styleable.MediaBrowserCompatMediaBrowserImplBase);
        if (string6 != null) {
            int i7 = ColorUtilsCompanion + 43;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 != 0) {
                financeCardTextDefaultView.setStatusDescription(string6);
                obj.hashCode();
                throw null;
            }
            financeCardTextDefaultView.setStatusDescription(string6);
        }
        financeCardTextDefaultView.setHasAction(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaBrowserCompatMediaBrowserImplApi214, true));
        typedArrayObtainStyledAttributes.recycle();
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        FinanceCardTextDefaultView financeCardTextDefaultView = (FinanceCardTextDefaultView) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(financeCardTextDefaultView, "");
            Function0<Unit> function0 = financeCardTextDefaultView.clickListener;
            throw null;
        }
        Intrinsics.checkNotNullParameter(financeCardTextDefaultView, "");
        Function0<Unit> function02 = financeCardTextDefaultView.clickListener;
        if (function02 != null) {
            int i3 = IsEnabledMessage + 87;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            function02.invoke();
        }
        financeCardTextDefaultView.IsEnabledMessage();
        return null;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        new Handler().postDelayed(new Runnable() { // from class: br.com.xpinc.financecomponenents.cell.FinanceCardTextDefaultView$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 83;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                FinanceCardTextDefaultView.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
                int i5 = ColorUtilsCompanion + 3;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        }, 300L);
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void WakelockPlusApiCompanion(FinanceCardTextDefaultView financeCardTextDefaultView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(financeCardTextDefaultView, "");
        financeCardTextDefaultView.binding.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
        financeCardTextDefaultView.binding.WakelockPlusApi.setVisibility(8);
        int i4 = IsEnabledMessage + 55;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setClickListener(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.clickListener = function0;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setBinding(FinanceCardTextDefaultViewBinding financeCardTextDefaultViewBinding) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(financeCardTextDefaultViewBinding, "");
        this.binding = financeCardTextDefaultViewBinding;
        int i4 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final Integer getStatusIcon() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Integer num = this.statusIcon;
        int i5 = i3 + 79;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getStatusDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.statusDescription;
        if (i3 != 0) {
            int i4 = 9 / 0;
        }
        return str;
    }

    public final Integer getStatusColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 23;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.statusColor;
        int i5 = i2 + 105;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String getSecondDescriptionValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 81;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.secondDescriptionValue;
        int i5 = i2 + 57;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getSecondDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.secondDescription;
        int i5 = i2 + 61;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getHeadingText() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.headingText;
            int i4 = 27 / 0;
        } else {
            str = this.headingText;
        }
        int i5 = i3 + 89;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean getHasSwipe() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 5;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.hasSwipe;
        int i5 = i2 + 55;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean getHasAction() {
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            z = this.hasAction;
            int i4 = 76 / 0;
        } else {
            z = this.hasAction;
        }
        int i5 = i3 + 53;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String getFirstDescriptionValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.firstDescriptionValue;
        int i5 = i3 + 41;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getFirstDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 67;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.firstDescription;
        int i4 = i2 + 41;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 45 / 0;
        }
        return str;
    }

    public final Function0<Unit> getClickListener() {
        Function0<Unit> function0;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            function0 = this.clickListener;
            int i4 = 55 / 0;
        } else {
            function0 = this.clickListener;
        }
        int i5 = i3 + 83;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return function0;
        }
        throw null;
    }

    public final Integer getCardViewBackgroundColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Integer num = this.cardViewBackgroundColor;
        int i5 = i3 + 83;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final FinanceCardTextDefaultViewBinding getBinding() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 93;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        FinanceCardTextDefaultViewBinding financeCardTextDefaultViewBinding = this.binding;
        int i5 = i2 + 91;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return financeCardTextDefaultViewBinding;
    }

    private final void FlutterError() {
        ColorUtilsCompanion(BuildConfig.IsEnabledMessage(), new Object[]{this}, -831653074, 831653076, BuildConfig.IsEnabledMessage(), BuildConfig.IsEnabledMessage(), BuildConfig.IsEnabledMessage());
    }

    private static final void Messages_gKt(FinanceCardTextDefaultView financeCardTextDefaultView) {
        ColorUtilsCompanion(BuildConfig.IsEnabledMessage(), new Object[]{financeCardTextDefaultView}, 1748131420, -1748131420, BuildConfig.IsEnabledMessage(), BuildConfig.IsEnabledMessage(), BuildConfig.IsEnabledMessage());
    }

    private final void ColorUtilsCompanion() {
        ColorUtilsCompanion(BuildConfig.IsEnabledMessage(), new Object[]{this}, -1942515618, 1942515619, BuildConfig.IsEnabledMessage(), BuildConfig.IsEnabledMessage(), BuildConfig.IsEnabledMessage());
    }

    private static /* synthetic */ void ColorUtils(FinanceCardTextDefaultView financeCardTextDefaultView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(BuildConfig.IsEnabledMessage(), new Object[]{financeCardTextDefaultView}, 1748131420, -1748131420, BuildConfig.IsEnabledMessage(), BuildConfig.IsEnabledMessage(), BuildConfig.IsEnabledMessage());
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 89;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ColorUtilsCompanion(FinanceCardTextDefaultView financeCardTextDefaultView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                ColorUtilsCompanion(financeCardTextDefaultView);
                Callback.onClick_exit();
                obj.hashCode();
                throw null;
            }
            ColorUtilsCompanion(financeCardTextDefaultView);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 27;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinanceCardTextDefaultView(Context context) {
        this(context, 0, null, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ Unit FlutterError(FinanceCardTextDefaultView financeCardTextDefaultView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(financeCardTextDefaultView);
        int i4 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessageCompanion;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(FinanceCardTextDefaultView financeCardTextDefaultView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(financeCardTextDefaultView);
        int i4 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(FinanceCardTextDefaultView financeCardTextDefaultView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(financeCardTextDefaultView);
        int i4 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitToggleMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(FinanceCardTextDefaultView financeCardTextDefaultView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(financeCardTextDefaultView, view);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 87;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ SimpleSwipeListener ColorUtils(FinanceCardTextDefaultView financeCardTextDefaultView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SimpleSwipeListener simpleSwipeListenerWakelockPlusApi = WakelockPlusApi(financeCardTextDefaultView);
        int i4 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return simpleSwipeListenerWakelockPlusApi;
    }

    public static /* synthetic */ void IsEnabledMessage(FinanceCardTextDefaultView financeCardTextDefaultView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(financeCardTextDefaultView, view);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
