package br.com.xpinc.acquisition.components.toolbar;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.acquisition.components.R;
import br.com.xpinc.acquisition.components.databinding.ExpandableToolbarContentBinding;
import br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueView;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import com.xpinc.soma.toolbar.SomaToolbar;
import io.grpc.internal.DelayedStream;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0016\u001a\u00020\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010#J-\u0010)\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\f0\u0019H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\fH\u0002¢\u0006\u0004\b+\u0010#J\u000f\u0010,\u001a\u00020\fH\u0002¢\u0006\u0004\b,\u0010#J\u000f\u0010-\u001a\u00020\fH\u0002¢\u0006\u0004\b-\u0010#R\u0016\u0010\"\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u001b\u0010/\u001a\u00020\u00018CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u00101\u001a\u0004\b)\u00102R\u001b\u0010$\u001a\u0002038CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b4\u00101\u001a\u0004\b4\u00105R\u001b\u00104\u001a\u0002068CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b$\u00101\u001a\u0004\b/\u00107R\u001b\u0010)\u001a\u0002088CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b+\u00101\u001a\u0004\b9\u0010:R\u0016\u0010+\u001a\u00020;8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\"\u0010<"}, d2 = {"Lbr/com/xpinc/acquisition/components/toolbar/ExpandableToolbarView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "", "setupToolbar", "(Landroidx/appcompat/app/AppCompatActivity;)V", "", "title", "setTitle", "(Landroidx/appcompat/app/AppCompatActivity;Ljava/lang/String;)V", "", "Lbr/com/xpinc/acquisition/components/titlevalue/AcquisitionTitleValueView;", "titleValueList", "setInfoItems", "(Ljava/util/List;)V", "icon", "Lkotlin/Function0;", "block", "setRightIcon", "(ILkotlin/jvm/functions/Function0;)V", "maxLines", "setTextMaxLines", "(I)V", "setLeftIcon", "(Landroidx/appcompat/app/AppCompatActivity;I)V", "ColorUtils", "()V", "ColorUtilsCompanion", "ToggleMessage", "p0", "p1", "p2", "IsEnabledMessage", "(IILkotlin/jvm/functions/Function0;)V", "Messages_gKt", "WakelockPlusApiCompanion", "WakelockPlusApi", "Lbr/com/xpinc/acquisition/components/databinding/ExpandableToolbarContentBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/acquisition/components/databinding/ExpandableToolbarContentBinding;", "Lkotlin/Lazy;", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/LinearLayout;", "FlutterError", "()Landroid/widget/LinearLayout;", "Landroid/widget/FrameLayout;", "()Landroid/widget/FrameLayout;", "Lcom/xpinc/soma/toolbar/SomaToolbar;", "ToggleMessageCompanion", "()Lcom/xpinc/soma/toolbar/SomaToolbar;", "", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ExpandableToolbarView extends ConstraintLayout {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private boolean Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ExpandableToolbarContentBinding ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~((~i5) | i7 | i6);
        int i9 = (~(i7 | (~i6))) | (~(i6 | i5));
        int i10 = (~(i5 | i4)) | i6;
        int i11 = i6 + i4 + i + ((-407681510) * i3) + ((-298114539) * i2);
        int i12 = i11 * i11;
        int i13 = ((-1498977624) * i6) + 672923648 + (2103481690 * i4) + (i8 * 346253991) + (346253991 * i9) + ((-346253991) * i10) + ((-1845231616) * i) + ((-328728576) * i3) + ((-2108424192) * i2) + ((-1296629760) * i12);
        int i14 = ((i6 * 57881544) - 1472685786) + (i4 * 57881954) + (i8 * PaymentManager.ERROR_BILLING_ADDRESS_NOT_EXIST) + (i9 * PaymentManager.ERROR_BILLING_ADDRESS_NOT_EXIST) + (i10 * 205) + (i * 57881749) + (i3 * 289608994) + (i2 * 969284153) + (i12 * 813891584);
        int i15 = i13 + (i14 * i14 * 454098944);
        if (i15 == 1) {
            return ColorUtilsCompanion(objArr);
        }
        if (i15 == 2) {
            return FlutterError(objArr);
        }
        if (i15 == 3) {
            return IsEnabledMessage(objArr);
        }
        if (i15 == 4) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i15 == 5) {
            return ColorUtils(objArr);
        }
        final ExpandableToolbarView expandableToolbarView = (ExpandableToolbarView) objArr[0];
        int i16 = 2 % 2;
        expandableToolbarView.ToggleMessageCompanion().setRightActionIcon(ContextCompat.getDrawable(expandableToolbarView.getContext(), R.drawable.IsEnabledMessageCompanion), new Function0() { // from class: br.com.xpinc.acquisition.components.toolbar.ExpandableToolbarView$$ExternalSyntheticLambda9
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i17 = 2 % 2;
                int i18 = IsEnabledMessage + 31;
                IsEnabledMessageCompanion = i18 % 128;
                int i19 = i18 % 2;
                Unit unitFlutterError = ExpandableToolbarView.FlutterError(this.ColorUtils);
                int i20 = IsEnabledMessageCompanion + 125;
                IsEnabledMessage = i20 % 128;
                if (i20 % 2 != 0) {
                    return unitFlutterError;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i17 = ToggleMessage + 85;
        WakelockPlusApiCompanion = i17 % 128;
        int i18 = i17 % 2;
        return null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ExpandableToolbarView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = WakelockPlusApiCompanion + 49;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i6 = ToggleMessage + 81;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandableToolbarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ExpandableToolbarContentBinding expandableToolbarContentBindingColorUtils = ExpandableToolbarContentBinding.ColorUtils(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(expandableToolbarContentBindingColorUtils, "");
        this.ColorUtils = expandableToolbarContentBindingColorUtils;
        this.IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.acquisition.components.toolbar.ExpandableToolbarView$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 25;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ExpandableToolbarView expandableToolbarView = this.ColorUtils;
                if (i4 == 0) {
                    return ExpandableToolbarView.ToggleMessage(expandableToolbarView);
                }
                ExpandableToolbarView.ToggleMessage(expandableToolbarView);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.acquisition.components.toolbar.ExpandableToolbarView$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 65;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                LinearLayout linearLayoutColorUtilsCompanion = ExpandableToolbarView.ColorUtilsCompanion(this.ColorUtilsCompanion);
                int i5 = IsEnabledMessageCompanion + 113;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 82 / 0;
                }
                return linearLayoutColorUtilsCompanion;
            }
        });
        this.FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.acquisition.components.toolbar.ExpandableToolbarView$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 61;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                FrameLayout frameLayoutMessages_gKt = ExpandableToolbarView.Messages_gKt(this.FlutterError);
                int i5 = ColorUtilsCompanion + 125;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return frameLayoutMessages_gKt;
            }
        });
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.acquisition.components.toolbar.ExpandableToolbarView$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 49;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                SomaToolbar somaToolbar = (SomaToolbar) ExpandableToolbarView.ColorUtilsCompanion(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 549382659, new Object[]{this.FlutterError}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -549382658);
                int i4 = ColorUtilsCompanion + 95;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 74 / 0;
                }
                return somaToolbar;
            }
        });
    }

    private final ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (ConstraintLayout) this.IsEnabledMessageCompanion.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final ConstraintLayout WakelockPlusApiCompanionExternalSyntheticLambda1(ExpandableToolbarView expandableToolbarView) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 47;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(expandableToolbarView, "");
            return expandableToolbarView.ColorUtils.ColorUtilsCompanion;
        }
        Intrinsics.checkNotNullParameter(expandableToolbarView, "");
        int i3 = 63 / 0;
        return expandableToolbarView.ColorUtils.ColorUtilsCompanion;
    }

    private final LinearLayout FlutterError() {
        LinearLayout linearLayout;
        int i = 2 % 2;
        int i2 = ToggleMessage + 105;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            linearLayout = (LinearLayout) this.ColorUtilsCompanion.getValue();
            int i3 = 28 / 0;
        } else {
            linearLayout = (LinearLayout) this.ColorUtilsCompanion.getValue();
        }
        int i4 = WakelockPlusApiCompanion + 91;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 80 / 0;
        }
        return linearLayout;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        ExpandableToolbarView expandableToolbarView = (ExpandableToolbarView) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 33;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(expandableToolbarView, "");
        LinearLayout linearLayout = expandableToolbarView.ColorUtils.IsEnabledMessage;
        int i4 = WakelockPlusApiCompanion + 117;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 5 / 0;
        }
        return linearLayout;
    }

    private final FrameLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        FrameLayout frameLayout = (FrameLayout) this.FlutterError.getValue();
        int i4 = WakelockPlusApiCompanion + 3;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return frameLayout;
    }

    private static final FrameLayout ToggleMessageCompanion(ExpandableToolbarView expandableToolbarView) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(expandableToolbarView, "");
        FrameLayout frameLayout = expandableToolbarView.ColorUtils.ColorUtils;
        int i4 = WakelockPlusApiCompanion + 1;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return frameLayout;
    }

    private static final SomaToolbar ICustomTabsCallbackDefault(ExpandableToolbarView expandableToolbarView) {
        SomaToolbar somaToolbar;
        int i = 2 % 2;
        int i2 = ToggleMessage + 67;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(expandableToolbarView, "");
            somaToolbar = expandableToolbarView.ColorUtils.FlutterError;
            int i3 = 28 / 0;
        } else {
            Intrinsics.checkNotNullParameter(expandableToolbarView, "");
            somaToolbar = expandableToolbarView.ColorUtils.FlutterError;
        }
        int i4 = WakelockPlusApiCompanion + 125;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return somaToolbar;
    }

    private final SomaToolbar ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaToolbar somaToolbar = (SomaToolbar) this.IsEnabledMessage.getValue();
        int i4 = ToggleMessage + 39;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaToolbar;
    }

    public final void setupToolbar(AppCompatActivity activity) {
        SomaToolbar somaToolbarToggleMessageCompanion;
        boolean z;
        Drawable drawable;
        int i;
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 105;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(activity, "");
            activity.setSupportActionBar(ToggleMessageCompanion());
            somaToolbarToggleMessageCompanion = ToggleMessageCompanion();
            z = true;
            drawable = null;
            i = 5;
        } else {
            Intrinsics.checkNotNullParameter(activity, "");
            activity.setSupportActionBar(ToggleMessageCompanion());
            somaToolbarToggleMessageCompanion = ToggleMessageCompanion();
            z = true;
            drawable = null;
            i = 4;
        }
        SomaToolbar.setBackEnabled$default(somaToolbarToggleMessageCompanion, activity, z, drawable, i, null);
        setTitle(activity, "");
    }

    public final void setTitle(AppCompatActivity activity, String title) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(activity, "");
            activity.getSupportActionBar();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(activity, "");
        ActionBar supportActionBar = activity.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.IsEnabledMessage(title);
            int i3 = ToggleMessage + 65;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    public final void setInfoItems(List<AcquisitionTitleValueView> titleValueList) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 43;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(titleValueList, "");
        ColorUtilsCompanion(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 2066267902, new Object[]{this}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -2066267902);
        Iterator<T> it = titleValueList.iterator();
        int i4 = WakelockPlusApiCompanion + 73;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        while (!(!it.hasNext())) {
            int i6 = ToggleMessage + 79;
            WakelockPlusApiCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                FlutterError().addView((AcquisitionTitleValueView) it.next());
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            FlutterError().addView((AcquisitionTitleValueView) it.next());
        }
    }

    public final void setRightIcon(int icon, final Function0<Unit> block) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(block, "");
        ToggleMessageCompanion().setRightActionIcon(ContextCompat.getDrawable(getContext(), icon), new Function0() { // from class: br.com.xpinc.acquisition.components.toolbar.ExpandableToolbarView$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 123;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    ExpandableToolbarView.ColorUtils(block);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Unit unitColorUtils = ExpandableToolbarView.ColorUtils(block);
                int i4 = ColorUtils + 57;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtils;
            }
        });
        int i2 = ToggleMessage + 81;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit FlutterError(Function0 function0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 41;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 85;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void setTextMaxLines(int maxLines) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 47;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion().setTextMaxLines(maxLines);
        int i4 = ToggleMessage + 45;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setLeftIcon(AppCompatActivity activity, int icon) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 29;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(activity, "");
        ToggleMessageCompanion().setBackDrawable(activity, ContextCompat.getDrawable(getContext(), icon));
        int i4 = ToggleMessage + 87;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int iIsEnabledMessageCompanion = DelayedStream.AnonymousClass6.IsEnabledMessageCompanion();
        ColorUtilsCompanion(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 2066267902, new Object[]{this}, iIsEnabledMessageCompanion, -2066267902);
        this.Messages_gKt = false;
        IsEnabledMessage(FlutterError().getHeight(), 1, new Function0() { // from class: br.com.xpinc.acquisition.components.toolbar.ExpandableToolbarView$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 75;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) ExpandableToolbarView.ColorUtilsCompanion(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -1474118205, new Object[]{this.ColorUtils}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 1474118210);
                int i5 = IsEnabledMessage + 31;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        });
        int i2 = WakelockPlusApiCompanion + 107;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit WakelockPlusApi(ExpandableToolbarView expandableToolbarView) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 125;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(expandableToolbarView, "");
        } else {
            Intrinsics.checkNotNullParameter(expandableToolbarView, "");
        }
        expandableToolbarView.FlutterError().animate().alpha(0.0f).start();
        return Unit.INSTANCE;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        WakelockPlusApiCompanion();
        this.Messages_gKt = true;
        ToggleMessage();
        IsEnabledMessage(IsEnabledMessageCompanion().getHeight(), IsEnabledMessageCompanion().getMeasuredHeight(), new Function0() { // from class: br.com.xpinc.acquisition.components.toolbar.ExpandableToolbarView$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 39;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = ExpandableToolbarView.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
                if (i4 != 0) {
                    int i5 = 97 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        });
        int i2 = WakelockPlusApiCompanion + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit WakelockPlusApiCodec(ExpandableToolbarView expandableToolbarView) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        float f;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(expandableToolbarView, "");
            viewPropertyAnimatorAnimate = expandableToolbarView.FlutterError().animate();
            f = 0.0f;
        } else {
            Intrinsics.checkNotNullParameter(expandableToolbarView, "");
            viewPropertyAnimatorAnimate = expandableToolbarView.FlutterError().animate();
            f = 1.0f;
        }
        viewPropertyAnimatorAnimate.alpha(f).start();
        return Unit.INSTANCE;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion().measure(View.MeasureSpec.makeMeasureSpec(IsEnabledMessage().getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(IsEnabledMessage().getWidth(), Integer.MIN_VALUE));
        int i4 = ToggleMessage + 117;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final void IsEnabledMessageCompanion(FrameLayout frameLayout, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 39;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(frameLayout, "");
            Intrinsics.checkNotNullParameter(valueAnimator, "");
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "");
            layoutParams.height = ((Integer) animatedValue).intValue();
            frameLayout.requestLayout();
            return;
        }
        Intrinsics.checkNotNullParameter(frameLayout, "");
        Intrinsics.checkNotNullParameter(valueAnimator, "");
        ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
        Object animatedValue2 = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "");
        layoutParams2.height = ((Integer) animatedValue2).intValue();
        frameLayout.requestLayout();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(int p0, int p1, final Function0<Unit> p2) {
        int i = 2 % 2;
        final FrameLayout frameLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(p0, p1);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: br.com.xpinc.acquisition.components.toolbar.ExpandableToolbarView$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 77;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ExpandableToolbarView.ColorUtilsCompanion(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -1044589055, new Object[]{frameLayoutIsEnabledMessageCompanion, valueAnimator}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 1044589058);
                int i5 = ColorUtilsCompanion + 45;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        valueAnimatorOfInt.addListener(new Animator.AnimatorListener() { // from class: br.com.xpinc.acquisition.components.toolbar.ExpandableToolbarView$animateInfoViewHeight$1$2
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator p02) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 81;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                p2.invoke();
                int i5 = IsEnabledMessage + 21;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator p02) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 95;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                int i5 = ColorUtils + 3;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator p02) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 117;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                int i5 = ColorUtils + 57;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator p02) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 51;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                if (i4 != 0) {
                    throw null;
                }
                int i5 = IsEnabledMessage + 65;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.start();
        int i2 = ToggleMessage + 75;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApiCompanioncodec2(ExpandableToolbarView expandableToolbarView) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(expandableToolbarView, "");
            expandableToolbarView.WakelockPlusApi();
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(expandableToolbarView, "");
        expandableToolbarView.WakelockPlusApi();
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessage + 57;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        ToggleMessageCompanion().setRightActionIcon(ContextCompat.getDrawable(getContext(), R.drawable.ColorUtils), new Function0() { // from class: br.com.xpinc.acquisition.components.toolbar.ExpandableToolbarView$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 47;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = ExpandableToolbarView.ColorUtils(this.IsEnabledMessage);
                int i5 = FlutterError + 57;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        });
        int i2 = WakelockPlusApiCompanion + 25;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 70 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ExpandableToolbarView expandableToolbarView = (ExpandableToolbarView) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 1;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(expandableToolbarView, "");
        expandableToolbarView.WakelockPlusApi();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 21;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 18 / 0;
        }
        return unit;
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        if (!this.Messages_gKt) {
            ColorUtilsCompanion();
            int i2 = ToggleMessage + 15;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        int i4 = WakelockPlusApiCompanion + 53;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        ColorUtils();
        if (i5 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ExpandableToolbarView expandableToolbarView = (ExpandableToolbarView) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            WakelockPlusApi(expandableToolbarView);
            throw null;
        }
        Unit unitWakelockPlusApi = WakelockPlusApi(expandableToolbarView);
        int i3 = ToggleMessage + 95;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return unitWakelockPlusApi;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        ValueAnimator valueAnimator = (ValueAnimator) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        IsEnabledMessageCompanion(frameLayout, valueAnimator);
        if (i3 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        ExpandableToolbarView expandableToolbarView = (ExpandableToolbarView) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaToolbar somaToolbarICustomTabsCallbackDefault = ICustomTabsCallbackDefault(expandableToolbarView);
        int i4 = WakelockPlusApiCompanion + 49;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return somaToolbarICustomTabsCallbackDefault;
        }
        throw null;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(ExpandableToolbarView expandableToolbarView) {
        return (Unit) ColorUtilsCompanion(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 691791088, new Object[]{expandableToolbarView}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -691791084);
    }

    private final void Messages_gKt() {
        int iIsEnabledMessageCompanion = DelayedStream.AnonymousClass6.IsEnabledMessageCompanion();
        ColorUtilsCompanion(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 2066267902, new Object[]{this}, iIsEnabledMessageCompanion, -2066267902);
    }

    private static final LinearLayout ArtificialStackFrames(ExpandableToolbarView expandableToolbarView) {
        return (LinearLayout) ColorUtilsCompanion(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -1370795426, new Object[]{expandableToolbarView}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 1370795428);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandableToolbarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandableToolbarView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ FrameLayout Messages_gKt(ExpandableToolbarView expandableToolbarView) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 7;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        FrameLayout frameLayoutToggleMessageCompanion = ToggleMessageCompanion(expandableToolbarView);
        int i4 = WakelockPlusApiCompanion + 89;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return frameLayoutToggleMessageCompanion;
    }

    public static /* synthetic */ ConstraintLayout ToggleMessage(ExpandableToolbarView expandableToolbarView) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(expandableToolbarView);
        int i4 = ToggleMessage + 105;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 11 / 0;
        }
        return constraintLayoutWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(ExpandableToolbarView expandableToolbarView) {
        return (Unit) ColorUtilsCompanion(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -1474118205, new Object[]{expandableToolbarView}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 1474118210);
    }

    public static /* synthetic */ Unit ColorUtils(ExpandableToolbarView expandableToolbarView) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int iIsEnabledMessageCompanion = DelayedStream.AnonymousClass6.IsEnabledMessageCompanion();
            throw null;
        }
        int iIsEnabledMessageCompanion2 = DelayedStream.AnonymousClass6.IsEnabledMessageCompanion();
        Unit unit = (Unit) ColorUtilsCompanion(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 691791088, new Object[]{expandableToolbarView}, iIsEnabledMessageCompanion2, -691791084);
        int i3 = WakelockPlusApiCompanion + 79;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(ExpandableToolbarView expandableToolbarView) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 95;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCodec = WakelockPlusApiCodec(expandableToolbarView);
        int i4 = ToggleMessage + 67;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 10 / 0;
        }
        return unitWakelockPlusApiCodec;
    }

    public static /* synthetic */ Unit ColorUtils(Function0 function0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 61;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(function0);
        int i4 = WakelockPlusApiCompanion + 57;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit FlutterError(ExpandableToolbarView expandableToolbarView) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApiCompanioncodec2(expandableToolbarView);
        }
        WakelockPlusApiCompanioncodec2(expandableToolbarView);
        throw null;
    }

    public static /* synthetic */ LinearLayout ColorUtilsCompanion(ExpandableToolbarView expandableToolbarView) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 17;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (LinearLayout) ColorUtilsCompanion(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -1370795426, new Object[]{expandableToolbarView}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 1370795428);
        }
        int iIsEnabledMessageCompanion = DelayedStream.AnonymousClass6.IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SomaToolbar IsEnabledMessage(ExpandableToolbarView expandableToolbarView) {
        return (SomaToolbar) ColorUtilsCompanion(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 549382659, new Object[]{expandableToolbarView}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -549382658);
    }

    public static /* synthetic */ void FlutterError(FrameLayout frameLayout, ValueAnimator valueAnimator) {
        int iIsEnabledMessageCompanion = DelayedStream.AnonymousClass6.IsEnabledMessageCompanion();
        ColorUtilsCompanion(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -1044589055, new Object[]{frameLayout, valueAnimator}, iIsEnabledMessageCompanion, 1044589058);
    }
}
