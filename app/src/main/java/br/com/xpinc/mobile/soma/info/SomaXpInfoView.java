package br.com.xpinc.mobile.soma.info;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.base.statecomponent.StateComponent;
import br.com.xpinc.mobile.soma.info.SomaXpInfoView;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpInfoBinding;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpInfoSkeletonBinding;
import com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.rx2.RxSingleKt$$ExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "you need to use the SomaInfoView inside Soma Core")
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001TB%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\nJ(\u0010\u0019\u001a\u00020\u000b2\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000b0\u0016¢\u0006\u0002\b\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ(\u0010\u001c\u001a\u00020\u000b2\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000b0\u0016¢\u0006\u0002\b\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\rJ\u000f\u0010\u0015\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u0015\u0010\u001dJ)\u0010\u001f\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0013\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0011\u0010\u001f\u001a\u00020\u00078\u0006¢\u0006\u0006\n\u0004\b\u001c\u0010!R \u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\"R\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010$R*\u0010'\u001a\u00020%2\u0006\u0010&\u001a\u00020%8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R*\u0010-\u001a\u00020%2\u0006\u0010&\u001a\u00020%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010(\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R*\u00100\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b0\u0010!\u001a\u0004\b1\u00102\"\u0004\b3\u00104R*\u00105\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010!\u001a\u0004\b6\u00102\"\u0004\b7\u00104R.\u00109\u001a\u0004\u0018\u0001082\b\u0010&\u001a\u0004\u0018\u0001088\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R*\u0010?\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010!\u001a\u0004\b@\u00102\"\u0004\bA\u00104R*\u0010C\u001a\u00020B2\u0006\u0010&\u001a\u00020B8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0016\u0010\u001c\u001a\u00020I8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0019\u0010JR\u0016\u0010\u0015\u001a\u00020K8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\f\u0010LR\"\u0010N\u001a\u00020M8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010S"}, d2 = {"Lbr/com/xpinc/mobile/soma/info/SomaXpInfoView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "ColorUtils", "()V", "Lkotlin/Function0;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnActionListener", "(Lkotlin/jvm/functions/Function0;)V", "p0", "p1", "p2", "IsEnabledMessage", "Lkotlin/Function1;", "Lbr/com/xpinc/mobile/soma/info/SomaXpInfoView$InfoViewItemVo;", "Lkotlin/ExtensionFunctionType;", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function1;)V", "Lbr/com/xpinc/mobile/soma/info/SomaXpInfoViewItem;", "FlutterError", "()Lbr/com/xpinc/mobile/soma/info/SomaXpInfoViewItem;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/soma/info/SomaXpInfoView$InfoViewItemVo;Lbr/com/xpinc/mobile/soma/info/SomaXpInfoViewItem;Z)V", "I", "Lkotlin/jvm/functions/Function0;", "", "Ljava/util/List;", "", "value", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "message", "getMessage", "setMessage", "icon", "getIcon", "()I", "setIcon", "(I)V", "image", "getImage", "setImage", "Landroid/graphics/drawable/Drawable;", "imageDrawable", "Landroid/graphics/drawable/Drawable;", "getImageDrawable", "()Landroid/graphics/drawable/Drawable;", "setImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "lineSpacingExtra", "getLineSpacingExtra", "setLineSpacingExtra", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "currentState", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "getCurrentState", "()Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "setCurrentState", "(Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;)V", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpInfoSkeletonBinding;", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpInfoSkeletonBinding;", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpInfoBinding;", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpInfoBinding;", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "InfoViewItemVo"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpInfoView extends ConstraintLayout implements StateComponent {
    private static int Messages_gKt = 1;
    private static int ToggleMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private ViewSomaXpInfoBinding IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private List<InfoViewItemVo> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Function0<Unit> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ViewSomaXpInfoSkeletonBinding FlutterError;
    private StateComponent.State currentState;
    private View currentView;
    private int icon;
    private int image;
    private Drawable imageDrawable;
    private int lineSpacingExtra;
    private String message;
    private String title;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i6;
        int i8 = ~i3;
        int i9 = ~(i7 | i8);
        int i10 = (~(i7 | i5)) | i9 | (~(i8 | i5));
        int i11 = ~i5;
        int i12 = (~(i11 | i8 | i6)) | (~(i7 | i11 | i3));
        int i13 = i6 + i3 + i4 + ((-195996979) * i2) + ((-904719387) * i);
        int i14 = i13 * i13;
        int i15 = (i6 * 1886715248) + 940376064 + (1886715248 * i3) + (i10 * (-42925423)) + (i9 * (-42925423)) + ((-42925423) * i12) + (1843789824 * i4) + ((-1389494272) * i2) + (1623064576 * i) + (1510801408 * i14);
        int i16 = (i6 * 1590984816) + 1398186415 + (i3 * 1590984816) + (i10 * 737) + (i9 * 737) + (i12 * 737) + (i4 * 1590985553) + (i2 * (-1025631779)) + (i * 1121679989) + (i14 * 622657536);
        int i17 = i15 + (i16 * i16 * (-1928134656));
        if (i17 == 1) {
            return FlutterError(objArr);
        }
        if (i17 == 2) {
            return IsEnabledMessage(objArr);
        }
        if (i17 != 3) {
            return i17 != 4 ? i17 != 5 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
        }
        String str = (String) objArr[0];
        SomaXpInfoViewItem somaXpInfoViewItem = (SomaXpInfoViewItem) objArr[1];
        int i18 = 2 % 2;
        int i19 = ToggleMessage + 109;
        Messages_gKt = i19 % 128;
        int i20 = i19 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, somaXpInfoViewItem);
        int i21 = ToggleMessage + 41;
        Messages_gKt = i21 % 128;
        int i22 = i21 % 2;
        return unitIsEnabledMessageCompanion;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpInfoView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ToggleMessage + 87;
            Messages_gKt = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 2 % 2;
            }
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i5 = Messages_gKt + 37;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaXpInfoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessageCompanion = new ArrayList();
        this.title = ExtentionsKt.FlutterError(context);
        this.message = ExtentionsKt.FlutterError(context);
        this.currentState = StateComponent.State.Normal.INSTANCE;
        ViewSomaXpInfoSkeletonBinding viewSomaXpInfoSkeletonBindingFlutterError = ViewSomaXpInfoSkeletonBinding.FlutterError(LayoutInflater.from(context), this);
        this.FlutterError = viewSomaXpInfoSkeletonBindingFlutterError;
        if (viewSomaXpInfoSkeletonBindingFlutterError == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = ToggleMessage + 83;
            Messages_gKt = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 % 2;
            }
            viewSomaXpInfoSkeletonBindingFlutterError = null;
        }
        ShimmerFrameLayout shimmerFrameLayoutColorUtils = viewSomaXpInfoSkeletonBindingFlutterError.ColorUtils();
        Intrinsics.checkNotNullExpressionValue(shimmerFrameLayoutColorUtils, "");
        this.currentView = shimmerFrameLayoutColorUtils;
        IsEnabledMessage(context, attributeSet, i);
        int i4 = Messages_gKt + 5;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 81 / 0;
        }
    }

    private static final Unit IsEnabledMessage(String str, InfoViewItemVo infoViewItemVo) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(infoViewItemVo, "");
        int iIsEnabledMessage = RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage();
        int iIsEnabledMessage2 = RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage();
        InfoViewItemVo.FlutterError(RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), -2023049466, 2023049468, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{infoViewItemVo, str}, iIsEnabledMessage, iIsEnabledMessage2);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 95;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void setTitle(final String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.mobile.soma.info.SomaXpInfoView$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 57;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = SomaXpInfoView.IsEnabledMessageCompanion(str, (SomaXpInfoView.InfoViewItemVo) obj);
                int i5 = FlutterError + 73;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        Object[] objArr = {this, new Function1() { // from class: br.com.xpinc.mobile.soma.info.SomaXpInfoView$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 83;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    SomaXpInfoView.IsEnabledMessage(str, (SomaXpInfoViewItem) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessage = SomaXpInfoView.IsEnabledMessage(str, (SomaXpInfoViewItem) obj);
                int i4 = ColorUtilsCompanion + 117;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessage;
            }
        }};
        int iFlutterError = R.animator.FlutterError();
        ColorUtilsCompanion(R.animator.FlutterError(), R.animator.FlutterError(), -706721092, R.animator.FlutterError(), iFlutterError, objArr, 706721094);
        int i2 = ToggleMessage + 45;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtils(String str, SomaXpInfoViewItem somaXpInfoViewItem) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(somaXpInfoViewItem, "");
        somaXpInfoViewItem.setTitle(str);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 23;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        String str = (String) objArr[0];
        InfoViewItemVo infoViewItemVo = (InfoViewItemVo) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 89;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(infoViewItemVo, "");
            int iIsEnabledMessage = RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage();
            int iIsEnabledMessage2 = RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage();
            InfoViewItemVo.FlutterError(RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), 252460603, -252460603, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{infoViewItemVo, str}, iIsEnabledMessage, iIsEnabledMessage2);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(infoViewItemVo, "");
        int iIsEnabledMessage3 = RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage();
        int iIsEnabledMessage4 = RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage();
        InfoViewItemVo.FlutterError(RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), 252460603, -252460603, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{infoViewItemVo, str}, iIsEnabledMessage3, iIsEnabledMessage4);
        Unit unit2 = Unit.INSTANCE;
        int i3 = Messages_gKt + 53;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    public final void setMessage(final String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.message = str;
        IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.mobile.soma.info.SomaXpInfoView$$ExternalSyntheticLambda8
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 35;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    SomaXpInfoView.ColorUtilsCompanion(str, (SomaXpInfoView.InfoViewItemVo) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtilsCompanion = SomaXpInfoView.ColorUtilsCompanion(str, (SomaXpInfoView.InfoViewItemVo) obj);
                int i4 = IsEnabledMessageCompanion + 105;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 75 / 0;
                }
                return unitColorUtilsCompanion;
            }
        });
        Object[] objArr = {this, new Function1() { // from class: br.com.xpinc.mobile.soma.info.SomaXpInfoView$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 71;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr2 = {str, (SomaXpInfoViewItem) obj};
                    int iFlutterError = R.animator.FlutterError();
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Object[] objArr3 = {str, (SomaXpInfoViewItem) obj};
                int iFlutterError2 = R.animator.FlutterError();
                Unit unit = (Unit) SomaXpInfoView.ColorUtilsCompanion(R.animator.FlutterError(), R.animator.FlutterError(), 1498196791, R.animator.FlutterError(), iFlutterError2, objArr3, -1498196788);
                int i4 = ColorUtilsCompanion + 5;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 24 / 0;
                }
                return unit;
            }
        }};
        int iFlutterError = R.animator.FlutterError();
        ColorUtilsCompanion(R.animator.FlutterError(), R.animator.FlutterError(), -706721092, R.animator.FlutterError(), iFlutterError, objArr, 706721094);
        int i2 = Messages_gKt + 71;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(String str, SomaXpInfoViewItem somaXpInfoViewItem) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(somaXpInfoViewItem, "");
            somaXpInfoViewItem.setMessage(str);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(somaXpInfoViewItem, "");
        somaXpInfoViewItem.setMessage(str);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final Unit IsEnabledMessage(int i, Ref.IntRef intRef, InfoViewItemVo infoViewItemVo) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 95;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(intRef, "");
            Intrinsics.checkNotNullParameter(infoViewItemVo, "");
            infoViewItemVo.ColorUtilsCompanion(i);
            intRef.element = infoViewItemVo.IsEnabledMessageCompanion();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(intRef, "");
        Intrinsics.checkNotNullParameter(infoViewItemVo, "");
        infoViewItemVo.ColorUtilsCompanion(i);
        intRef.element = infoViewItemVo.IsEnabledMessageCompanion();
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setIcon(final int i) {
        int i2 = 2 % 2;
        this.icon = i;
        final Ref.IntRef intRef = new Ref.IntRef();
        IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.mobile.soma.info.SomaXpInfoView$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 45;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                int i6 = i;
                if (i5 != 0) {
                    return SomaXpInfoView.ColorUtils(i6, intRef, (SomaXpInfoView.InfoViewItemVo) obj);
                }
                SomaXpInfoView.ColorUtils(i6, intRef, (SomaXpInfoView.InfoViewItemVo) obj);
                throw null;
            }
        });
        Object[] objArr = {this, new Function1() { // from class: br.com.xpinc.mobile.soma.info.SomaXpInfoView$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessage;
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 105;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    unitIsEnabledMessage = SomaXpInfoView.IsEnabledMessage(i, intRef, (SomaXpInfoViewItem) obj);
                    int i5 = 34 / 0;
                } else {
                    unitIsEnabledMessage = SomaXpInfoView.IsEnabledMessage(i, intRef, (SomaXpInfoViewItem) obj);
                }
                int i6 = ColorUtilsCompanion + 123;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 4 / 0;
                }
                return unitIsEnabledMessage;
            }
        }};
        int iFlutterError = R.animator.FlutterError();
        ColorUtilsCompanion(R.animator.FlutterError(), R.animator.FlutterError(), -706721092, R.animator.FlutterError(), iFlutterError, objArr, 706721094);
        int i3 = ToggleMessage + 7;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ColorUtilsCompanion(int i, Ref.IntRef intRef, SomaXpInfoViewItem somaXpInfoViewItem) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 115;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(intRef, "");
        Intrinsics.checkNotNullParameter(somaXpInfoViewItem, "");
        somaXpInfoViewItem.setIcon(ContextCompat.getDrawable(somaXpInfoViewItem.getContext(), i));
        somaXpInfoViewItem.IsEnabledMessageCompanion(intRef.element);
        Unit unit = Unit.INSTANCE;
        int i5 = Messages_gKt + 53;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessage(SomaXpInfoView somaXpInfoView, int i, InfoViewItemVo infoViewItemVo) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 103;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(somaXpInfoView, "");
        Intrinsics.checkNotNullParameter(infoViewItemVo, "");
        somaXpInfoView.setImage(i);
        Unit unit = Unit.INSTANCE;
        int i5 = Messages_gKt + 101;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 47 / 0;
        }
        return unit;
    }

    public final void setImage(final int i) {
        int i2 = 2 % 2;
        this.image = i;
        IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.mobile.soma.info.SomaXpInfoView$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessageCompanion;
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 25;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    unitIsEnabledMessageCompanion = SomaXpInfoView.IsEnabledMessageCompanion(this.ColorUtils, i, (SomaXpInfoView.InfoViewItemVo) obj);
                    int i5 = 84 / 0;
                } else {
                    unitIsEnabledMessageCompanion = SomaXpInfoView.IsEnabledMessageCompanion(this.ColorUtils, i, (SomaXpInfoView.InfoViewItemVo) obj);
                }
                int i6 = FlutterError + 83;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Object[] objArr = {this, new Function1() { // from class: br.com.xpinc.mobile.soma.info.SomaXpInfoView$$ExternalSyntheticLambda11
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 3;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    Object[] objArr2 = {Integer.valueOf(i), (SomaXpInfoViewItem) obj};
                    int iFlutterError = R.animator.FlutterError();
                    return (Unit) SomaXpInfoView.ColorUtilsCompanion(R.animator.FlutterError(), R.animator.FlutterError(), -1538921216, R.animator.FlutterError(), iFlutterError, objArr2, 1538921221);
                }
                Object[] objArr3 = {Integer.valueOf(i), (SomaXpInfoViewItem) obj};
                int iFlutterError2 = R.animator.FlutterError();
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }};
        int iFlutterError = R.animator.FlutterError();
        ColorUtilsCompanion(R.animator.FlutterError(), R.animator.FlutterError(), -706721092, R.animator.FlutterError(), iFlutterError, objArr, 706721094);
        int i3 = Messages_gKt + 23;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ColorUtilsCompanion(int i, SomaXpInfoViewItem somaXpInfoViewItem) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 37;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(somaXpInfoViewItem, "");
            somaXpInfoViewItem.setImage(i);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(somaXpInfoViewItem, "");
        somaXpInfoViewItem.setImage(i);
        int i4 = 80 / 0;
        return Unit.INSTANCE;
    }

    private static final Unit FlutterError(SomaXpInfoView somaXpInfoView, Drawable drawable, InfoViewItemVo infoViewItemVo) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(somaXpInfoView, "");
            Intrinsics.checkNotNullParameter(infoViewItemVo, "");
            somaXpInfoView.setImageDrawable(drawable);
            unit = Unit.INSTANCE;
            int i3 = 16 / 0;
        } else {
            Intrinsics.checkNotNullParameter(somaXpInfoView, "");
            Intrinsics.checkNotNullParameter(infoViewItemVo, "");
            somaXpInfoView.setImageDrawable(drawable);
            unit = Unit.INSTANCE;
        }
        int i4 = Messages_gKt + 93;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setImageDrawable(final Drawable drawable) {
        int i = 2 % 2;
        this.imageDrawable = drawable;
        IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.mobile.soma.info.SomaXpInfoView$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtils;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 41;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    unitColorUtils = SomaXpInfoView.ColorUtils(this.ColorUtils, drawable, (SomaXpInfoView.InfoViewItemVo) obj);
                    int i4 = 77 / 0;
                } else {
                    unitColorUtils = SomaXpInfoView.ColorUtils(this.ColorUtils, drawable, (SomaXpInfoView.InfoViewItemVo) obj);
                }
                int i5 = IsEnabledMessage + 95;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        });
        Object[] objArr = {this, new Function1() { // from class: br.com.xpinc.mobile.soma.info.SomaXpInfoView$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 77;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    SomaXpInfoView.FlutterError(drawable, (SomaXpInfoViewItem) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitFlutterError = SomaXpInfoView.FlutterError(drawable, (SomaXpInfoViewItem) obj);
                int i4 = ColorUtils + 37;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 81 / 0;
                }
                return unitFlutterError;
            }
        }};
        int iFlutterError = R.animator.FlutterError();
        ColorUtilsCompanion(R.animator.FlutterError(), R.animator.FlutterError(), -706721092, R.animator.FlutterError(), iFlutterError, objArr, 706721094);
        int i2 = Messages_gKt + 55;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessage(Drawable drawable, SomaXpInfoViewItem somaXpInfoViewItem) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpInfoViewItem, "");
        somaXpInfoViewItem.setImageDrawable(drawable);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 31;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 72 / 0;
        }
        return unit;
    }

    public final void setLineSpacingExtra(final int i) {
        int i2 = 2 % 2;
        this.lineSpacingExtra = i;
        IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.mobile.soma.info.SomaXpInfoView$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 113;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                Unit unitIsEnabledMessageCompanion = SomaXpInfoView.IsEnabledMessageCompanion(i, (SomaXpInfoView.InfoViewItemVo) obj);
                int i6 = ColorUtils + 15;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        int i3 = ToggleMessage + 63;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 4 / 0;
        }
    }

    private static final Unit IsEnabledMessage(int i, InfoViewItemVo infoViewItemVo) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 109;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(infoViewItemVo, "");
            infoViewItemVo.IsEnabledMessageCompanion(i);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(infoViewItemVo, "");
        infoViewItemVo.IsEnabledMessageCompanion(i);
        Unit unit2 = Unit.INSTANCE;
        int i4 = Messages_gKt + 125;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 96 / 0;
        }
        return unit2;
    }

    @Override // br.com.xpinc.mobile.soma.base.statecomponent.StateComponent
    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        ColorUtils();
        int i3 = Messages_gKt + 63;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 59 / 0;
        }
    }

    private void ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        StateComponent.State currentState = getCurrentState();
        ViewSomaXpInfoSkeletonBinding viewSomaXpInfoSkeletonBinding = null;
        ViewSomaXpInfoBinding viewSomaXpInfoBinding = null;
        if (!(!Intrinsics.areEqual(currentState, StateComponent.State.Skeleton.INSTANCE))) {
            int i4 = ToggleMessage + 7;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                removeAllViews();
                this.FlutterError = ViewSomaXpInfoSkeletonBinding.FlutterError(LayoutInflater.from(getContext()), this);
                viewSomaXpInfoSkeletonBinding.hashCode();
                throw null;
            }
            removeAllViews();
            ViewSomaXpInfoSkeletonBinding viewSomaXpInfoSkeletonBindingFlutterError = ViewSomaXpInfoSkeletonBinding.FlutterError(LayoutInflater.from(getContext()), this);
            this.FlutterError = viewSomaXpInfoSkeletonBindingFlutterError;
            if (viewSomaXpInfoSkeletonBindingFlutterError == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                viewSomaXpInfoSkeletonBinding = viewSomaXpInfoSkeletonBindingFlutterError;
            }
            viewSomaXpInfoSkeletonBinding.IsEnabledMessage.showShimmer(true);
            setCurrentView(viewSomaXpInfoSkeletonBinding.ColorUtils());
            return;
        }
        if (!Intrinsics.areEqual(currentState, StateComponent.State.Normal.INSTANCE)) {
            Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
            return;
        }
        int i5 = Messages_gKt + 87;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            removeAllViews();
            this.IsEnabledMessage = ViewSomaXpInfoBinding.ColorUtilsCompanion(LayoutInflater.from(getContext()), this);
            viewSomaXpInfoSkeletonBinding.hashCode();
            throw null;
        }
        removeAllViews();
        ViewSomaXpInfoBinding viewSomaXpInfoBindingColorUtilsCompanion = ViewSomaXpInfoBinding.ColorUtilsCompanion(LayoutInflater.from(getContext()), this);
        this.IsEnabledMessage = viewSomaXpInfoBindingColorUtilsCompanion;
        if (viewSomaXpInfoBindingColorUtilsCompanion == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = ToggleMessage + 53;
            Messages_gKt = i6 % 128;
            int i7 = i6 % 2;
        } else {
            viewSomaXpInfoBinding = viewSomaXpInfoBindingColorUtilsCompanion;
        }
        setCurrentView(viewSomaXpInfoBinding.ColorUtilsCompanion());
        int iFlutterError = R.animator.FlutterError();
        ColorUtilsCompanion(R.animator.FlutterError(), R.animator.FlutterError(), 1180122827, R.animator.FlutterError(), iFlutterError, new Object[]{this}, -1180122826);
    }

    private final void IsEnabledMessage(Context p0, AttributeSet p1, int p2) {
        int i = 2 % 2;
        TypedArray typedArrayObtainStyledAttributes = p0.obtainStyledAttributes(p1, br.com.xpinc.mobile.soma.xpComponents.R.styleable.ComponentActivity4, p2, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.IsEnabledMessageCompanion.add(new InfoViewItemVo(typedArrayObtainStyledAttributes.getString(br.com.xpinc.mobile.soma.xpComponents.R.styleable.ComponentActivitydefaultViewModelProviderFactory2), typedArrayObtainStyledAttributes.getString(br.com.xpinc.mobile.soma.xpComponents.R.styleable.ComponentActivityactivityResultRegistry1), typedArrayObtainStyledAttributes.getDrawable(br.com.xpinc.mobile.soma.xpComponents.R.styleable.ComponentActivityCompanion), typedArrayObtainStyledAttributes.getDrawable(br.com.xpinc.mobile.soma.xpComponents.R.styleable.ComponentActivityReportFullyDrawnExecutorImpl), typedArrayObtainStyledAttributes.getDrawable(br.com.xpinc.mobile.soma.xpComponents.R.styleable.ComponentActivityactivityResultRegistry1ExternalSyntheticLambda0), 0, typedArrayObtainStyledAttributes.getColor(br.com.xpinc.mobile.soma.xpComponents.R.styleable.ComponentActivityReportFullyDrawnExecutorImplExternalSyntheticLambda0, 0), typedArrayObtainStyledAttributes.getColor(br.com.xpinc.mobile.soma.xpComponents.R.styleable.ComponentActivityNonConfigurationInstances, 0), null, typedArrayObtainStyledAttributes.getDimensionPixelSize(br.com.xpinc.mobile.soma.xpComponents.R.styleable.ComponentActivityactivityResultRegistry1ExternalSyntheticLambda1, 0), 256, null));
        typedArrayObtainStyledAttributes.recycle();
        ColorUtils();
        int iFlutterError = R.animator.FlutterError();
        int iFlutterError2 = R.animator.FlutterError();
        ColorUtilsCompanion(R.animator.FlutterError(), R.animator.FlutterError(), 1180122827, iFlutterError2, iFlutterError, new Object[]{this}, -1180122826);
        int i2 = Messages_gKt + 99;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 10 / 0;
        }
    }

    private final void IsEnabledMessageCompanion(Function1<? super InfoViewItemVo, Unit> p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        InfoViewItemVo infoViewItemVo = (InfoViewItemVo) CollectionsKt.firstOrNull((List) this.IsEnabledMessageCompanion);
        if (infoViewItemVo != null) {
            int i4 = Messages_gKt + 103;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            p0.invoke(infoViewItemVo);
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        View childAt;
        SomaXpInfoView somaXpInfoView = (SomaXpInfoView) objArr[0];
        Function1 function1 = (Function1) objArr[1];
        int i = 2 % 2;
        ViewSomaXpInfoBinding viewSomaXpInfoBinding = somaXpInfoView.IsEnabledMessage;
        if (viewSomaXpInfoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpInfoBinding = null;
        }
        LinearLayout linearLayout = viewSomaXpInfoBinding.FlutterError;
        if (linearLayout.getChildCount() > 0) {
            int i2 = Messages_gKt + 35;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                childAt = linearLayout.getChildAt(1);
                Intrinsics.checkNotNull(childAt, "");
            } else {
                childAt = linearLayout.getChildAt(0);
                Intrinsics.checkNotNull(childAt, "");
            }
            function1.invoke((SomaXpInfoViewItem) childAt);
            int i3 = ToggleMessage + 31;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = ToggleMessage + 105;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        boolean z;
        SomaXpInfoView somaXpInfoView = (SomaXpInfoView) objArr[0];
        int i = 2 % 2;
        ViewSomaXpInfoBinding viewSomaXpInfoBinding = somaXpInfoView.IsEnabledMessage;
        if (viewSomaXpInfoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpInfoBinding = null;
        }
        viewSomaXpInfoBinding.FlutterError.removeAllViews();
        int i2 = 0;
        for (Object obj : somaXpInfoView.IsEnabledMessageCompanion) {
            int i3 = ToggleMessage + 49;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
                int i5 = ToggleMessage + 9;
                Messages_gKt = i5 % 128;
                int i6 = i5 % 2;
            }
            InfoViewItemVo infoViewItemVo = (InfoViewItemVo) obj;
            if (i2 == 0) {
                z = true;
            } else {
                int i7 = Messages_gKt + 19;
                ToggleMessage = i7 % 128;
                int i8 = i7 % 2;
                z = false;
            }
            SomaXpInfoViewItem somaXpInfoViewItemIsEnabledMessage = somaXpInfoView.IsEnabledMessage();
            somaXpInfoView.ColorUtilsCompanion(infoViewItemVo, somaXpInfoViewItemIsEnabledMessage, z);
            ViewSomaXpInfoBinding viewSomaXpInfoBinding2 = somaXpInfoView.IsEnabledMessage;
            if (viewSomaXpInfoBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewSomaXpInfoBinding2 = null;
            }
            viewSomaXpInfoBinding2.FlutterError.addView(somaXpInfoViewItemIsEnabledMessage);
            i2++;
        }
        int i9 = ToggleMessage + 41;
        Messages_gKt = i9 % 128;
        int i10 = i9 % 2;
        return null;
    }

    private final SomaXpInfoViewItem IsEnabledMessage() {
        int i = 2 % 2;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        SomaXpInfoViewItem somaXpInfoViewItem = new SomaXpInfoViewItem(context, null, 0, 6, null);
        somaXpInfoViewItem.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        int i2 = Messages_gKt + 41;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return somaXpInfoViewItem;
    }

    private static final Unit IsEnabledMessageCompanion(SomaXpInfoView somaXpInfoView) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpInfoView, "");
        Function0<Unit> function0 = somaXpInfoView.ColorUtils;
        if (function0 != null) {
            function0.invoke();
        }
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 63;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(InfoViewItemVo p0, SomaXpInfoViewItem p1, boolean p2) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        if (p0 != null) {
            int i5 = i3 + 29;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            p1.setTitle(p0.WakelockPlusApi());
            p1.setMessage(p0.Messages_gKt());
            Spannable spannableToggleMessageCompanion = p0.ToggleMessageCompanion();
            if (spannableToggleMessageCompanion != null) {
                p1.setSpannableMessage(spannableToggleMessageCompanion);
            }
            p1.setLineSpacingExtra(p0.WakelockPlusApiCompanion());
            p1.setIcon(p0.IsEnabledMessage());
            p1.setIconRs(p0.FlutterError());
            p1.setImageDrawable(p0.ToggleMessage());
            p1.IsEnabledMessageCompanion(p0.IsEnabledMessageCompanion());
            if (p2) {
                p1.IsEnabledMessageCompanion(p0.ColorUtilsCompanion(), p0.ColorUtils(), new Function0() { // from class: br.com.xpinc.mobile.soma.info.SomaXpInfoView$$ExternalSyntheticLambda7
                    private static int IsEnabledMessage = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i7 = 2 % 2;
                        int i8 = IsEnabledMessage + 23;
                        IsEnabledMessageCompanion = i8 % 128;
                        if (i8 % 2 != 0) {
                            Object[] objArr = {this.FlutterError};
                            int iFlutterError = R.animator.FlutterError();
                            return (Unit) SomaXpInfoView.ColorUtilsCompanion(R.animator.FlutterError(), R.animator.FlutterError(), -1189826497, R.animator.FlutterError(), iFlutterError, objArr, 1189826497);
                        }
                        Object[] objArr2 = {this.FlutterError};
                        int iFlutterError2 = R.animator.FlutterError();
                        throw null;
                    }
                });
            } else {
                p1.IsEnabledMessage();
            }
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001dR$\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001dR\u001e\u0010#\u001a\u0004\u0018\u00010\u00058\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u001e\u0010!\u001a\u0004\b \u0010\"R\u001e\u0010 \u001a\u0004\u0018\u00010\u00058\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b#\u0010\"R\u001e\u0010$\u001a\u0004\u0018\u00010\u00058\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u0019\u0010\"R\"\u0010'\u001a\u00020\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010%\u001a\u0004\b\u001e\u0010\u0016\"\u0004\b \u0010&R\u001c\u0010(\u001a\u00020\t8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010\u0016R\u001c\u0010\u001f\u001a\u00020\t8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b \u0010%\u001a\u0004\b\u001c\u0010\u0016R\u001e\u0010\u001b\u001a\u0004\u0018\u00010\r8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b(\u0010*R\"\u0010\u0019\u001a\u00020\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010%\u001a\u0004\b'\u0010\u0016\"\u0004\b$\u0010&"}, d2 = {"Lbr/com/xpinc/mobile/soma/info/SomaXpInfoView$InfoViewItemVo;", "", "", "p0", "p1", "Landroid/graphics/drawable/Drawable;", "p2", "p3", "p4", "", "p5", "p6", "p7", "Landroid/text/Spannable;", "p8", "p9", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;IIILandroid/text/Spannable;I)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ToggleMessage", "Ljava/lang/String;", "WakelockPlusApi", "ColorUtils", "(Ljava/lang/String;)V", "FlutterError", "Messages_gKt", "ColorUtilsCompanion", "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", "IsEnabledMessage", "IsEnabledMessageCompanion", "I", "(I)V", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "Landroid/text/Spannable;", "()Landroid/text/Spannable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class InfoViewItemVo {
        private static int WakelockPlusApiCodec = 0;
        private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private Drawable ColorUtilsCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private int Messages_gKt;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private Drawable IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private int WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private int ToggleMessageCompanion;

        /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
        private Drawable IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        private String FlutterError;

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        private int ToggleMessage;

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        private String ColorUtils;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        private Spannable WakelockPlusApi;

        public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
            int i7 = ~i3;
            int i8 = ~(i7 | i2);
            int i9 = ~i2;
            int i10 = ~((~i5) | i9);
            int i11 = ~(i9 | i3);
            int i12 = i10 | i11;
            int i13 = (~(i5 | i7)) | i11 | i8;
            int i14 = i2 + i3 + i6 + ((-168536539) * i4) + (1787681333 * i);
            int i15 = i14 * i14;
            int i16 = ((-1349843359) * i2) + 1460535296 + ((-923239215) * i3) + ((-1716058528) * i8) + (i12 * (-1289454384)) + ((-1289454384) * i13) + (366215168 * i6) + (1604583424 * i4) + (216268800 * i) + (1778253824 * i15);
            int i17 = (i2 * (-925914073)) + 175428941 + (i3 * (-925912777)) + (i8 * (-864)) + (i12 * 432) + (i13 * 432) + (i6 * (-925913209)) + (i4 * 1252505731) + (i * 30625011) + (i15 * (-2030960640));
            int i18 = i16 + (i17 * i17 * 899809280);
            return i18 != 1 ? i18 != 2 ? FlutterError(objArr) : ColorUtilsCompanion(objArr) : ColorUtils(objArr);
        }

        private InfoViewItemVo(String str, String str2, Drawable drawable, Drawable drawable2, Drawable drawable3, int i, int i2, int i3, Spannable spannable, int i4) {
            this.FlutterError = str;
            this.ColorUtils = str2;
            this.IsEnabledMessage = drawable;
            this.ColorUtilsCompanion = drawable2;
            this.IsEnabledMessageCompanion = drawable3;
            this.WakelockPlusApiCompanion = i;
            this.ToggleMessageCompanion = i2;
            this.Messages_gKt = i3;
            this.WakelockPlusApi = spannable;
            this.ToggleMessage = i4;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ InfoViewItemVo(String str, String str2, Drawable drawable, Drawable drawable2, Drawable drawable3, int i, int i2, int i3, Spannable spannable, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            String str3;
            Drawable drawable4;
            Drawable drawable5;
            Drawable drawable6;
            int i6;
            int i7;
            int i8;
            Spannable spannable2 = null;
            String str4 = (i5 & 1) != 0 ? null : str;
            if ((i5 & 2) != 0) {
                int i9 = WakelockPlusApiCodec + 17;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i9 % 128;
                if (i9 % 2 == 0) {
                    throw null;
                }
                str3 = null;
            } else {
                str3 = str2;
            }
            if ((i5 & 4) != 0) {
                int i10 = WakelockPlusApiCodec + 101;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i10 % 128;
                int i11 = i10 % 2;
                int i12 = 2 % 2;
                drawable4 = null;
            } else {
                drawable4 = drawable;
            }
            if ((i5 & 8) != 0) {
                int i13 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 111;
                WakelockPlusApiCodec = i13 % 128;
                int i14 = i13 % 2;
                drawable5 = null;
            } else {
                drawable5 = drawable2;
            }
            if ((i5 & 16) != 0) {
                int i15 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 107;
                WakelockPlusApiCodec = i15 % 128;
                if (i15 % 2 == 0) {
                    int i16 = 2 % 2;
                }
                drawable6 = null;
            } else {
                drawable6 = drawable3;
            }
            if ((i5 & 32) != 0) {
                int i17 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 111;
                WakelockPlusApiCodec = i17 % 128;
                int i18 = i17 % 2;
                int i19 = 2 % 2;
                i6 = 0;
            } else {
                i6 = i;
            }
            if ((i5 & 64) != 0) {
                int i20 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 87;
                WakelockPlusApiCodec = i20 % 128;
                int i21 = i20 % 2;
                i7 = 0;
            } else {
                i7 = i2;
            }
            if ((i5 & 128) != 0) {
                int i22 = 2 % 2;
                i8 = 0;
            } else {
                i8 = i3;
            }
            if ((i5 & 256) != 0) {
                int i23 = 2 % 2;
            } else {
                spannable2 = spannable;
            }
            this(str4, str3, drawable4, drawable5, drawable6, i6, i7, i8, spannable2, (i5 & 512) == 0 ? i4 : 0);
        }

        private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
            InfoViewItemVo infoViewItemVo = (InfoViewItemVo) objArr[0];
            String str = (String) objArr[1];
            int i = 2 % 2;
            int i2 = WakelockPlusApiCodec;
            int i3 = i2 + 101;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
            int i4 = i3 % 2;
            infoViewItemVo.FlutterError = str;
            if (i4 == 0) {
                int i5 = 36 / 0;
            }
            int i6 = i2 + 33;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 69 / 0;
            }
            return null;
        }

        private static /* synthetic */ Object ColorUtils(Object[] objArr) {
            InfoViewItemVo infoViewItemVo = (InfoViewItemVo) objArr[0];
            Object obj = objArr[1];
            int i = 2 % 2;
            if (infoViewItemVo == obj) {
                int i2 = WakelockPlusApiCodec + 109;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(obj instanceof InfoViewItemVo)) {
                return false;
            }
            InfoViewItemVo infoViewItemVo2 = (InfoViewItemVo) obj;
            if (!Intrinsics.areEqual(infoViewItemVo.FlutterError, infoViewItemVo2.FlutterError)) {
                int i4 = WakelockPlusApiCodec + 73;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
                return i4 % 2 == 0;
            }
            if (!Intrinsics.areEqual(infoViewItemVo.ColorUtils, infoViewItemVo2.ColorUtils)) {
                int i5 = WakelockPlusApiCodec + 45;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(infoViewItemVo.IsEnabledMessage, infoViewItemVo2.IsEnabledMessage)) {
                return false;
            }
            if (!Intrinsics.areEqual(infoViewItemVo.ColorUtilsCompanion, infoViewItemVo2.ColorUtilsCompanion)) {
                int i7 = WakelockPlusApiCodec + 29;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i7 % 128;
                if (i7 % 2 != 0) {
                    return false;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            if (!Intrinsics.areEqual(infoViewItemVo.IsEnabledMessageCompanion, infoViewItemVo2.IsEnabledMessageCompanion) || infoViewItemVo.WakelockPlusApiCompanion != infoViewItemVo2.WakelockPlusApiCompanion || infoViewItemVo.ToggleMessageCompanion != infoViewItemVo2.ToggleMessageCompanion) {
                return false;
            }
            if (infoViewItemVo.Messages_gKt != infoViewItemVo2.Messages_gKt) {
                int i8 = WakelockPlusApiCodec + 115;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i8 % 128;
                return i8 % 2 == 0;
            }
            if (!Intrinsics.areEqual(infoViewItemVo.WakelockPlusApi, infoViewItemVo2.WakelockPlusApi)) {
                int i9 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
                WakelockPlusApiCodec = i9 % 128;
                int i10 = i9 % 2;
                return false;
            }
            if (infoViewItemVo.ToggleMessage == infoViewItemVo2.ToggleMessage) {
                return true;
            }
            int i11 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 61;
            WakelockPlusApiCodec = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }

        private static /* synthetic */ Object FlutterError(Object[] objArr) {
            InfoViewItemVo infoViewItemVo = (InfoViewItemVo) objArr[0];
            String str = (String) objArr[1];
            int i = 2 % 2;
            int i2 = WakelockPlusApiCodec;
            int i3 = i2 + 71;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
            int i4 = i3 % 2;
            infoViewItemVo.ColorUtils = str;
            int i5 = i2 + 19;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
            Object obj = null;
            if (i5 % 2 != 0) {
                return null;
            }
            obj.hashCode();
            throw null;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.FlutterError;
            String str2 = this.ColorUtils;
            Drawable drawable = this.IsEnabledMessage;
            Drawable drawable2 = this.ColorUtilsCompanion;
            Drawable drawable3 = this.IsEnabledMessageCompanion;
            int i2 = this.WakelockPlusApiCompanion;
            int i3 = this.ToggleMessageCompanion;
            int i4 = this.Messages_gKt;
            Spannable spannable = this.WakelockPlusApi;
            int i5 = this.ToggleMessage;
            StringBuilder sb = new StringBuilder("InfoViewItemVo(FlutterError=");
            sb.append(str);
            sb.append(", ColorUtils=");
            sb.append(str2);
            sb.append(", IsEnabledMessage=");
            sb.append(drawable);
            sb.append(", ColorUtilsCompanion=");
            sb.append(drawable2);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(drawable3);
            sb.append(", WakelockPlusApiCompanion=");
            sb.append(i2);
            sb.append(", ToggleMessageCompanion=");
            sb.append(i3);
            sb.append(", Messages_gKt=");
            sb.append(i4);
            sb.append(", WakelockPlusApi=");
            sb.append((Object) spannable);
            sb.append(", ToggleMessage=");
            sb.append(i5);
            sb.append(")");
            String string = sb.toString();
            int i6 = WakelockPlusApiCodec + 69;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
            if (i6 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final void ColorUtils(String str) {
            int iIsEnabledMessage = RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage();
            int iIsEnabledMessage2 = RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage();
            FlutterError(RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), -2023049466, 2023049468, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{this, str}, iIsEnabledMessage, iIsEnabledMessage2);
        }

        public final void ColorUtilsCompanion(String str) {
            int iIsEnabledMessage = RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage();
            int iIsEnabledMessage2 = RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage();
            FlutterError(RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), 252460603, -252460603, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{this, str}, iIsEnabledMessage, iIsEnabledMessage2);
        }

        public final void IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
            this.ToggleMessage = i;
            if (i4 != 0) {
                throw null;
            }
        }

        public final void ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 87;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
            this.WakelockPlusApiCompanion = i;
            if (i4 != 0) {
                int i5 = 93 / 0;
            }
        }

        public final int hashCode() {
            int iHashCode;
            int iHashCode2;
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i3 = i2 + 29;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
            String str = this.FlutterError;
            int iHashCode3 = 0;
            if (str == null) {
                int i5 = i2 + 89;
                WakelockPlusApiCodec = i5 % 128;
                int i6 = i5 % 2;
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
            }
            String str2 = this.ColorUtils;
            int iHashCode4 = str2 == null ? 0 : str2.hashCode();
            Drawable drawable = this.IsEnabledMessage;
            int iHashCode5 = 1;
            if (drawable == null) {
                int i7 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 63;
                WakelockPlusApiCodec = i7 % 128;
                iHashCode2 = i7 % 2 != 0 ? 1 : 0;
            } else {
                iHashCode2 = drawable.hashCode();
            }
            Drawable drawable2 = this.ColorUtilsCompanion;
            if (drawable2 == null) {
                int i8 = WakelockPlusApiCodec + 13;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i8 % 128;
                if (i8 % 2 != 0) {
                    iHashCode5 = 0;
                }
            } else {
                iHashCode5 = drawable2.hashCode();
            }
            Drawable drawable3 = this.IsEnabledMessageCompanion;
            int iHashCode6 = drawable3 == null ? 0 : drawable3.hashCode();
            int i9 = this.WakelockPlusApiCompanion;
            int i10 = this.ToggleMessageCompanion;
            int i11 = this.Messages_gKt;
            Spannable spannable = this.WakelockPlusApi;
            if (spannable != null) {
                int i12 = WakelockPlusApiCodec + 19;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i12 % 128;
                if (i12 % 2 == 0) {
                    spannable.hashCode();
                    throw null;
                }
                iHashCode3 = spannable.hashCode();
            }
            return (((((((((((((((((iHashCode * 31) + iHashCode4) * 31) + iHashCode2) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + i9) * 31) + i10) * 31) + i11) * 31) + iHashCode3) * 31) + this.ToggleMessage;
        }

        public final String WakelockPlusApi() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 83;
            WakelockPlusApiCodec = i2 % 128;
            if (i2 % 2 == 0) {
                return this.FlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Spannable ToggleMessageCompanion() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i3 = i2 + 95;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
            Spannable spannable = this.WakelockPlusApi;
            int i5 = i2 + 63;
            WakelockPlusApiCodec = i5 % 128;
            if (i5 % 2 == 0) {
                return spannable;
            }
            throw null;
        }

        public final String Messages_gKt() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 35;
            int i3 = i2 % 128;
            WakelockPlusApiCodec = i3;
            int i4 = i2 % 2;
            String str = this.ColorUtils;
            int i5 = i3 + 105;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 79 / 0;
            }
            return str;
        }

        public final int WakelockPlusApiCompanion() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCodec;
            int i3 = i2 + 1;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.ToggleMessage;
            int i6 = i2 + 101;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final Drawable ToggleMessage() {
            Drawable drawable;
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
            int i3 = i2 % 128;
            WakelockPlusApiCodec = i3;
            if (i2 % 2 != 0) {
                drawable = this.IsEnabledMessageCompanion;
                int i4 = 3 / 0;
            } else {
                drawable = this.IsEnabledMessageCompanion;
            }
            int i5 = i3 + 95;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
            if (i5 % 2 != 0) {
                return drawable;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i3 = i2 + 89;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.ToggleMessageCompanion;
            int i6 = i2 + 55;
            WakelockPlusApiCodec = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int FlutterError() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
            WakelockPlusApiCodec = i2 % 128;
            int i3 = i2 % 2;
            int i4 = this.WakelockPlusApiCompanion;
            if (i3 != 0) {
                int i5 = 20 / 0;
            }
            return i4;
        }

        public final Drawable IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
            WakelockPlusApiCodec = i2 % 128;
            if (i2 % 2 == 0) {
                return this.ColorUtilsCompanion;
            }
            throw null;
        }

        public final int ColorUtils() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCodec + 105;
            int i3 = i2 % 128;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            int i4 = this.Messages_gKt;
            int i5 = i3 + 123;
            WakelockPlusApiCodec = i5 % 128;
            if (i5 % 2 == 0) {
                return i4;
            }
            throw null;
        }

        public final Drawable ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 39;
            int i3 = i2 % 128;
            WakelockPlusApiCodec = i3;
            int i4 = i2 % 2;
            Drawable drawable = this.IsEnabledMessage;
            int i5 = i3 + 1;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
            int i6 = i5 % 2;
            return drawable;
        }

        public final boolean equals(Object p0) {
            return ((Boolean) FlutterError(RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), 58826139, -58826138, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{this, p0}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage())).booleanValue();
        }

        public InfoViewItemVo() {
            this(null, null, null, null, null, 0, 0, 0, null, 0, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        int iIntValue = ((Number) objArr[0]).intValue();
        SomaXpInfoViewItem somaXpInfoViewItem = (SomaXpInfoViewItem) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 101;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(iIntValue, somaXpInfoViewItem);
        int i4 = ToggleMessage + 11;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SomaXpInfoView somaXpInfoView = (SomaXpInfoView) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(somaXpInfoView);
        int i4 = Messages_gKt + 75;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public final void setOnActionListener(Function0<Unit> listener) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 113;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(listener, "");
        this.ColorUtils = listener;
        int i4 = Messages_gKt + 47;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 47;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 75;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 75;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.message;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getLineSpacingExtra() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.lineSpacingExtra;
        int i6 = i3 + 63;
        Messages_gKt = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final Drawable getImageDrawable() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        Drawable drawable = this.imageDrawable;
        int i5 = i3 + 23;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return drawable;
    }

    public final int getImage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 43;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return this.image;
        }
        throw null;
    }

    public final int getIcon() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.icon;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final View getCurrentView() {
        View view;
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        if (i2 % 2 == 0) {
            view = this.currentView;
            int i4 = 6 / 0;
        } else {
            view = this.currentView;
        }
        int i5 = i3 + 93;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return view;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 93;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        StateComponent.State state = this.currentState;
        int i5 = i2 + 75;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return state;
    }

    private final void FlutterError(Function1<? super SomaXpInfoViewItem, Unit> p0) {
        int iFlutterError = R.animator.FlutterError();
        int iFlutterError2 = R.animator.FlutterError();
        ColorUtilsCompanion(R.animator.FlutterError(), R.animator.FlutterError(), -706721092, iFlutterError2, iFlutterError, new Object[]{this, p0}, 706721094);
    }

    private final void IsEnabledMessageCompanion() {
        int iFlutterError = R.animator.FlutterError();
        int iFlutterError2 = R.animator.FlutterError();
        ColorUtilsCompanion(R.animator.FlutterError(), R.animator.FlutterError(), 1180122827, iFlutterError2, iFlutterError, new Object[]{this}, -1180122826);
    }

    private static final Unit ColorUtils(String str, InfoViewItemVo infoViewItemVo) {
        Object[] objArr = {str, infoViewItemVo};
        int iFlutterError = R.animator.FlutterError();
        return (Unit) ColorUtilsCompanion(R.animator.FlutterError(), R.animator.FlutterError(), -424352300, R.animator.FlutterError(), iFlutterError, objArr, 424352304);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpInfoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpInfoView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(String str, InfoViewItemVo infoViewItemVo) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = R.animator.FlutterError();
        int iFlutterError2 = R.animator.FlutterError();
        Unit unit = (Unit) ColorUtilsCompanion(R.animator.FlutterError(), R.animator.FlutterError(), -424352300, iFlutterError2, iFlutterError, new Object[]{str, infoViewItemVo}, 424352304);
        int i4 = Messages_gKt + 89;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SomaXpInfoView somaXpInfoView, int i, InfoViewItemVo infoViewItemVo) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 11;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return IsEnabledMessage(somaXpInfoView, i, infoViewItemVo);
        }
        IsEnabledMessage(somaXpInfoView, i, infoViewItemVo);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(SomaXpInfoView somaXpInfoView, Drawable drawable, InfoViewItemVo infoViewItemVo) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(somaXpInfoView, drawable, infoViewItemVo);
        int i4 = ToggleMessage + 91;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit IsEnabledMessage(int i, Ref.IntRef intRef, SomaXpInfoViewItem somaXpInfoViewItem) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 83;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(i, intRef, somaXpInfoViewItem);
        int i5 = Messages_gKt + 77;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(Drawable drawable, SomaXpInfoViewItem somaXpInfoViewItem) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 17;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(drawable, somaXpInfoViewItem);
        int i4 = Messages_gKt + 19;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 84 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(String str, InfoViewItemVo infoViewItemVo) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 55;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(str, infoViewItemVo);
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(str, infoViewItemVo);
        int i3 = ToggleMessage + 103;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessage(String str, SomaXpInfoViewItem somaXpInfoViewItem) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(str, somaXpInfoViewItem);
        int i4 = ToggleMessage + 9;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(int i, InfoViewItemVo infoViewItemVo) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 75;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return IsEnabledMessage(i, infoViewItemVo);
        }
        IsEnabledMessage(i, infoViewItemVo);
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(int i, Ref.IntRef intRef, InfoViewItemVo infoViewItemVo) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 13;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return IsEnabledMessage(i, intRef, infoViewItemVo);
        }
        IsEnabledMessage(i, intRef, infoViewItemVo);
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(String str, SomaXpInfoViewItem somaXpInfoViewItem) {
        Object[] objArr = {str, somaXpInfoViewItem};
        int iFlutterError = R.animator.FlutterError();
        return (Unit) ColorUtilsCompanion(R.animator.FlutterError(), R.animator.FlutterError(), 1498196791, R.animator.FlutterError(), iFlutterError, objArr, -1498196788);
    }

    public static /* synthetic */ Unit IsEnabledMessage(SomaXpInfoView somaXpInfoView) {
        Object[] objArr = {somaXpInfoView};
        int iFlutterError = R.animator.FlutterError();
        return (Unit) ColorUtilsCompanion(R.animator.FlutterError(), R.animator.FlutterError(), -1189826497, R.animator.FlutterError(), iFlutterError, objArr, 1189826497);
    }

    public static /* synthetic */ Unit IsEnabledMessage(int i, SomaXpInfoViewItem somaXpInfoViewItem) {
        Object[] objArr = {Integer.valueOf(i), somaXpInfoViewItem};
        int iFlutterError = R.animator.FlutterError();
        return (Unit) ColorUtilsCompanion(R.animator.FlutterError(), R.animator.FlutterError(), -1538921216, R.animator.FlutterError(), iFlutterError, objArr, 1538921221);
    }
}
