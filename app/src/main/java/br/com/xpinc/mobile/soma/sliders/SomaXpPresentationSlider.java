package br.com.xpinc.mobile.soma.sliders;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import br.com.xpinc.mobile.commons.mvp.R;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.sliders.databinding.ViewSomaXpPresentationSliderBinding;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.typography.SomaTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b(\u0018\u00002\u00020\u0001:\u0001gB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\f\u001a\u00020\u000b*\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\f\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0014\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0014\u0010\u0018J'\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u000f\u0010\u0019R\u0016\u0010\u0014\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001eR6\u0010#\u001a\b\u0012\u0004\u0012\u00020!0 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R.\u0010*\u001a\u0004\u0018\u00010)2\b\u0010\"\u001a\u0004\u0018\u00010)8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R6\u00101\u001a\b\u0012\u0004\u0012\u00020\u000b002\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b008\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106RF\u00109\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u000108\u0012\u0004\u0012\u00020\u000b072\u0014\u0010\"\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u000108\u0012\u0004\u0012\u00020\u000b078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010@\u001a\u0004\u0018\u00010?8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010F\u001a\u00020\u000e8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010L\u001a\u00020\u000e8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010G\u001a\u0004\bM\u0010I\"\u0004\bN\u0010KR:\u0010O\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001002\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001008\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bO\u00102\u001a\u0004\bP\u00104\"\u0004\bQ\u00106R:\u0010R\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001002\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001008\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bR\u00102\u001a\u0004\bS\u00104\"\u0004\bT\u00106R*\u0010U\u001a\u00020)2\u0006\u0010\"\u001a\u00020)8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010+\u001a\u0004\bV\u0010-\"\u0004\bW\u0010/R*\u0010X\u001a\u00020)2\u0006\u0010\"\u001a\u00020)8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bX\u0010+\u001a\u0004\bY\u0010-\"\u0004\bZ\u0010/R\"\u0010[\u001a\u00020)8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b[\u0010+\u001a\u0004\b\\\u0010-\"\u0004\b]\u0010/R*\u0010^\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR*\u0010d\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bd\u0010_\u001a\u0004\be\u0010a\"\u0004\bf\u0010c"}, d2 = {"Lbr/com/xpinc/mobile/soma/sliders/SomaXpPresentationSlider;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;IB)V", "", "IsEnabledMessage", "()V", "", "ColorUtilsCompanion", "(I)Z", "Landroid/widget/ImageView;", "(Landroid/widget/ImageView;Z)V", "Landroid/view/View;", "FlutterError", "(Landroid/view/View;Landroid/view/View;)V", "", "Landroid/animation/ObjectAnimator;", "(Landroid/view/View;J)Landroid/animation/ObjectAnimator;", "(Landroid/view/View;Landroid/view/View;J)V", "Lbr/com/xpinc/mobile/soma/sliders/databinding/ViewSomaXpPresentationSliderBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/soma/sliders/databinding/ViewSomaXpPresentationSliderBinding;", "Lbr/com/xpinc/mobile/soma/sliders/SomaXpPresentationAdapter;", "Lbr/com/xpinc/mobile/soma/sliders/SomaXpPresentationAdapter;", "ColorUtils", "", "Lbr/com/xpinc/mobile/soma/sliders/PresentationVO;", "value", "presentations", "Ljava/util/List;", "getPresentations", "()Ljava/util/List;", "setPresentations", "(Ljava/util/List;)V", "", "linkTextMessage", "Ljava/lang/String;", "getLinkTextMessage", "()Ljava/lang/String;", "setLinkTextMessage", "(Ljava/lang/String;)V", "Lkotlin/Function0;", "onLinkPressed", "Lkotlin/jvm/functions/Function0;", "getOnLinkPressed", "()Lkotlin/jvm/functions/Function0;", "setOnLinkPressed", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function1;", "", "onButtonActionPressed", "Lkotlin/jvm/functions/Function1;", "getOnButtonActionPressed", "()Lkotlin/jvm/functions/Function1;", "setOnButtonActionPressed", "(Lkotlin/jvm/functions/Function1;)V", "Lbr/com/xpinc/mobile/soma/sliders/SomaXpPresentationSlider$SomaXpPresentationSliderListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lbr/com/xpinc/mobile/soma/sliders/SomaXpPresentationSlider$SomaXpPresentationSliderListener;", "getListener", "()Lbr/com/xpinc/mobile/soma/sliders/SomaXpPresentationSlider$SomaXpPresentationSliderListener;", "setListener", "(Lbr/com/xpinc/mobile/soma/sliders/SomaXpPresentationSlider$SomaXpPresentationSliderListener;)V", "shouldReplaceTabsOnLastSlide", "Z", "getShouldReplaceTabsOnLastSlide", "()Z", "setShouldReplaceTabsOnLastSlide", "(Z)V", "shouldShowBottomButtonOnLastSlide", "getShouldShowBottomButtonOnLastSlide", "setShouldShowBottomButtonOnLastSlide", "onClickBottomButton", "getOnClickBottomButton", "setOnClickBottomButton", "onClickFloatingText", "getOnClickFloatingText", "setOnClickFloatingText", "bottomButtonMessage", "getBottomButtonMessage", "setBottomButtonMessage", "floatingTextMessage", "getFloatingTextMessage", "setFloatingTextMessage", "floatingTextLastMessage", "getFloatingTextLastMessage", "setFloatingTextLastMessage", "floatingTextColor", "I", "getFloatingTextColor", "()I", "setFloatingTextColor", "(I)V", "layoutBackgroundColor", "getLayoutBackgroundColor", "setLayoutBackgroundColor", "SomaXpPresentationSliderListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpPresentationSlider extends ConstraintLayout {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SomaXpPresentationAdapter ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ViewSomaXpPresentationSliderBinding FlutterError;
    private String bottomButtonMessage;
    private int floatingTextColor;
    private String floatingTextLastMessage;
    private String floatingTextMessage;
    private int layoutBackgroundColor;
    private String linkTextMessage;
    private SomaXpPresentationSliderListener listener;
    private Function1<Object, Unit> onButtonActionPressed;
    private Function0<Unit> onClickBottomButton;
    private Function0<Unit> onClickFloatingText;
    private Function0<Unit> onLinkPressed;
    private List<PresentationVO> presentations;
    private boolean shouldReplaceTabsOnLastSlide;
    private boolean shouldShowBottomButtonOnLastSlide;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\bf\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xpinc/mobile/soma/sliders/SomaXpPresentationSlider$SomaXpPresentationSliderListener;", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface SomaXpPresentationSliderListener {
    }

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i6;
        int i8 = (~i4) | i7;
        int i9 = ~i8;
        int i10 = (~(i7 | i2)) | i9;
        int i11 = (~(i7 | (~i2) | i4)) | (~(i8 | i2)) | (~(i6 | i2 | i4));
        int i12 = (~(i4 | i6)) | i2 | i9;
        int i13 = i6 + i2 + i3 + (5090439 * i5) + ((-1076018391) * i);
        int i14 = i13 * i13;
        int i15 = ((1425068070 * i6) - 1475346432) + (1088368604 * i2) + (i10 * (-168349733)) + ((-168349733) * i11) + (168349733 * i12) + (1256718336 * i3) + (1616379904 * i5) + ((-1222115328) * i) + (1028194304 * i14);
        int i16 = (i6 * (-1092730454)) + 799718796 + (i2 * (-1092731068)) + (i10 * (-307)) + (i11 * (-307)) + (i12 * StatusLine.HTTP_TEMP_REDIRECT) + (i3 * (-1092730761)) + (i5 * 1582232257) + (i * 741505039) + (i14 * (-1125187584));
        int i17 = i15 + (i16 * i16 * (-410583040));
        return i17 != 1 ? i17 != 2 ? i17 != 3 ? i17 != 4 ? i17 != 5 ? FlutterError(objArr) : ToggleMessage(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpPresentationSlider(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = FlutterError + 5;
            int i5 = i4 % 128;
            ColorUtilsCompanion = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 119;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 2 % 2;
            }
            attributeSet = null;
        }
        this(context, attributeSet, (i3 & 4) != 0 ? 0 : i, (byte) 0);
    }

    public static final /* synthetic */ void ColorUtils(SomaXpPresentationSlider somaXpPresentationSlider, View view, View view2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        somaXpPresentationSlider.FlutterError(view, view2);
        if (i3 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        ImageView imageView = (ImageView) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(imageView, zBooleanValue);
        if (i3 != 0) {
            int i4 = 50 / 0;
        }
        int i5 = FlutterError + 93;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    public static final /* synthetic */ ObjectAnimator IsEnabledMessageCompanion(View view, long j) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ObjectAnimator objectAnimatorFlutterError = FlutterError(view, j);
        int i4 = ColorUtilsCompanion + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 97 / 0;
        }
        return objectAnimatorFlutterError;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        SomaXpPresentationSlider somaXpPresentationSlider = (SomaXpPresentationSlider) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtilsCompanion = somaXpPresentationSlider.ColorUtilsCompanion(iIntValue);
        int i4 = ColorUtilsCompanion + 57;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return Boolean.valueOf(zColorUtilsCompanion);
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpPresentationSlider(Context context, AttributeSet attributeSet, int i, byte b) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewSomaXpPresentationSliderBinding viewSomaXpPresentationSliderBindingIsEnabledMessage = ViewSomaXpPresentationSliderBinding.IsEnabledMessage(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpPresentationSliderBindingIsEnabledMessage, "");
        this.FlutterError = viewSomaXpPresentationSliderBindingIsEnabledMessage;
        this.ColorUtils = new SomaXpPresentationAdapter();
        this.presentations = CollectionsKt.emptyList();
        this.linkTextMessage = (String) ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context}, 1738735734, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1738735734);
        this.onLinkPressed = new Function0() { // from class: br.com.xpinc.mobile.soma.sliders.SomaXpPresentationSlider$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 107;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = SomaXpPresentationSlider.ColorUtilsCompanion();
                int i5 = ColorUtils + 21;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 9 / 0;
                }
                return unitColorUtilsCompanion;
            }
        };
        this.onButtonActionPressed = new Function1() { // from class: br.com.xpinc.mobile.soma.sliders.SomaXpPresentationSlider$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 21;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    SomaXpPresentationSlider.ColorUtils();
                    throw null;
                }
                Unit unitColorUtils = SomaXpPresentationSlider.ColorUtils();
                int i4 = IsEnabledMessageCompanion + 85;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtils;
            }
        };
        this.shouldReplaceTabsOnLastSlide = true;
        this.bottomButtonMessage = (String) ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context}, 1738735734, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1738735734);
        this.floatingTextMessage = (String) ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context}, 1738735734, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1738735734);
        this.floatingTextLastMessage = (String) ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context}, 1738735734, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1738735734);
        this.floatingTextColor = -1;
        this.layoutBackgroundColor = -1;
        IsEnabledMessage();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setPresentations(java.util.List<br.com.xpinc.mobile.soma.sliders.PresentationVO> r12) {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.sliders.SomaXpPresentationSlider.ColorUtilsCompanion
            int r1 = r1 + 121
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.sliders.SomaXpPresentationSlider.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 1
            java.lang.String r4 = ""
            if (r1 == 0) goto L24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r4)
            r11.presentations = r12
            br.com.xpinc.mobile.soma.sliders.SomaXpPresentationAdapter r1 = r11.ColorUtils
            r1.FlutterError(r12)
            boolean r12 = r11.shouldShowBottomButtonOnLastSlide
            r1 = 61
            int r1 = r1 / r2
            if (r12 == 0) goto L97
            goto L33
        L24:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r4)
            r11.presentations = r12
            br.com.xpinc.mobile.soma.sliders.SomaXpPresentationAdapter r1 = r11.ColorUtils
            r1.FlutterError(r12)
            boolean r12 = r11.shouldShowBottomButtonOnLastSlide
            r12 = r12 ^ r3
            if (r12 == r3) goto L97
        L33:
            boolean r12 = r11.ColorUtilsCompanion(r2)
            if (r12 == r3) goto L3a
            goto L97
        L3a:
            int r12 = br.com.xpinc.mobile.soma.sliders.SomaXpPresentationSlider.FlutterError
            int r12 = r12 + 113
            int r1 = r12 % 128
            br.com.xpinc.mobile.soma.sliders.SomaXpPresentationSlider.ColorUtilsCompanion = r1
            int r12 = r12 % r0
            if (r12 == 0) goto L6c
            br.com.xpinc.mobile.soma.sliders.databinding.ViewSomaXpPresentationSliderBinding r12 = r11.FlutterError
            com.xpinc.soma.buttons.SomaButton r12 = r12.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r4)
            android.view.View r12 = (android.view.View) r12
            java.lang.Object[] r7 = new java.lang.Object[r3]
            r7[r2] = r12
            int r6 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r4 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r5 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r9 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            r8 = -178984740(0xfffffffff554e8dc, float:-2.69895E32)
            r10 = 178984742(0xaab1726, float:1.6475408E-32)
            br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(r4, r5, r6, r7, r8, r9, r10)
            return
        L6c:
            br.com.xpinc.mobile.soma.sliders.databinding.ViewSomaXpPresentationSliderBinding r12 = r11.FlutterError
            com.xpinc.soma.buttons.SomaButton r12 = r12.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r4)
            android.view.View r12 = (android.view.View) r12
            java.lang.Object[] r7 = new java.lang.Object[r3]
            r7[r2] = r12
            int r6 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r4 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r5 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r9 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            r8 = -178984740(0xfffffffff554e8dc, float:-2.69895E32)
            r10 = 178984742(0xaab1726, float:1.6475408E-32)
            br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(r4, r5, r6, r7, r8, r9, r10)
            r12 = 0
            r12.hashCode()
            throw r12
        L97:
            br.com.xpinc.mobile.soma.sliders.databinding.ViewSomaXpPresentationSliderBinding r12 = r11.FlutterError
            com.xpinc.soma.buttons.SomaButton r12 = r12.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r4)
            android.view.View r12 = (android.view.View) r12
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.sliders.SomaXpPresentationSlider.setPresentations(java.util.List):void");
    }

    public final void setLinkTextMessage(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.linkTextMessage = str;
        this.FlutterError.ToggleMessageCompanion.setText(str);
        int i4 = FlutterError + 95;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            return unit;
        }
        throw null;
    }

    private static final void IsEnabledMessageCompanion(Function0 function0) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        int i4 = FlutterError + 121;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setOnLinkPressed(final Function0<Unit> function0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        this.onLinkPressed = function0;
        this.FlutterError.ToggleMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.sliders.SomaXpPresentationSlider$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 47;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SomaXpPresentationSlider.ColorUtilsCompanion(function0, view);
                int i5 = ColorUtils + 27;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = FlutterError + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 35;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void setOnButtonActionPressed(Function1<Object, Unit> function1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            this.onButtonActionPressed = function1;
            this.ColorUtils.IsEnabledMessage(function1);
            int i3 = 6 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            this.onButtonActionPressed = function1;
            this.ColorUtils.IsEnabledMessage(function1);
        }
        int i4 = ColorUtilsCompanion + 17;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setOnClickBottomButton(final Function0<Unit> function0) {
        int i = 2 % 2;
        this.onClickBottomButton = function0;
        this.FlutterError.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.sliders.SomaXpPresentationSlider$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 119;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SomaXpPresentationSlider.ColorUtils(function0, view);
                if (i4 == 0) {
                    throw null;
                }
            }
        });
        int i2 = ColorUtilsCompanion + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final void ColorUtils(Function0 function0) {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (function0 != null) {
            function0.invoke();
            int i3 = FlutterError + 55;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = FlutterError + 9;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 12 / 0;
        }
    }

    public final void setOnClickFloatingText(final Function0<Unit> function0) {
        int i = 2 % 2;
        this.onClickFloatingText = function0;
        this.FlutterError.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.sliders.SomaXpPresentationSlider$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 115;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SomaXpPresentationSlider.IsEnabledMessage(function0, view);
                if (i4 == 0) {
                    int i5 = 52 / 0;
                }
            }
        });
        int i2 = FlutterError + 121;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void FlutterError(Function0 function0) {
        int i = 2 % 2;
        if (function0 != null) {
            function0.invoke();
            int i2 = ColorUtilsCompanion + 125;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = ColorUtilsCompanion + 67;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 87 / 0;
        }
    }

    public final void setBottomButtonMessage(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.bottomButtonMessage = str;
            this.FlutterError.IsEnabledMessageCompanion.setText(str);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        this.bottomButtonMessage = str;
        this.FlutterError.IsEnabledMessageCompanion.setText(str);
        int i3 = FlutterError + 87;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setFloatingTextMessage(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.floatingTextMessage = str;
        String str2 = str;
        this.FlutterError.ColorUtilsCompanion.setText(str2);
        if (str2.length() == 0) {
            int i4 = ColorUtilsCompanion + 121;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            SomaTextView somaTextView = this.FlutterError.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            return;
        }
        SomaTextView somaTextView2 = this.FlutterError.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        int i6 = ColorUtilsCompanion + 35;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    public final void setFloatingTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 33;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            this.floatingTextColor = i;
            this.FlutterError.ColorUtilsCompanion.setTextColor(i);
        } else {
            this.floatingTextColor = i;
            this.FlutterError.ColorUtilsCompanion.setTextColor(i);
            throw null;
        }
    }

    public final void setLayoutBackgroundColor(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 83;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.layoutBackgroundColor = i;
        this.ColorUtils.IsEnabledMessageCompanion(i);
        int i5 = FlutterError + 29;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    private static final void ColorUtils(ViewSomaXpPresentationSliderBinding viewSomaXpPresentationSliderBinding) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(viewSomaXpPresentationSliderBinding, "");
            int i3 = viewSomaXpPresentationSliderBinding.ToggleMessage.IsEnabledMessage;
            throw null;
        }
        Intrinsics.checkNotNullParameter(viewSomaXpPresentationSliderBinding, "");
        if (viewSomaXpPresentationSliderBinding.ToggleMessage.IsEnabledMessage > 0) {
            viewSomaXpPresentationSliderBinding.ToggleMessage.setCurrentItem(viewSomaXpPresentationSliderBinding.ToggleMessage.IsEnabledMessage - 1, true);
        }
        int i4 = ColorUtilsCompanion + 43;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void IsEnabledMessage(SomaXpPresentationSlider somaXpPresentationSlider, ViewSomaXpPresentationSliderBinding viewSomaXpPresentationSliderBinding) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(somaXpPresentationSlider, "");
            Intrinsics.checkNotNullParameter(viewSomaXpPresentationSliderBinding, "");
            somaXpPresentationSlider.ColorUtilsCompanion(viewSomaXpPresentationSliderBinding.ToggleMessage.IsEnabledMessage);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(somaXpPresentationSlider, "");
        Intrinsics.checkNotNullParameter(viewSomaXpPresentationSliderBinding, "");
        if (somaXpPresentationSlider.ColorUtilsCompanion(viewSomaXpPresentationSliderBinding.ToggleMessage.IsEnabledMessage)) {
            return;
        }
        viewSomaXpPresentationSliderBinding.ToggleMessage.setCurrentItem(viewSomaXpPresentationSliderBinding.ToggleMessage.IsEnabledMessage + 1, true);
        int i3 = FlutterError + 75;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SomaXpPresentationSlider somaXpPresentationSlider = (SomaXpPresentationSlider) objArr[0];
        TabLayout.Tab tab = (TabLayout.Tab) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpPresentationSlider, "");
        Intrinsics.checkNotNullParameter(tab, "");
        tab.setContentDescription(somaXpPresentationSlider.getResources().getString(R.string.IsEnabledMessageCompanion, Integer.valueOf(iIntValue + 1)));
        if (iIntValue == CollectionsKt.getLastIndex(somaXpPresentationSlider.presentations)) {
            int i4 = ColorUtilsCompanion + 31;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            tab.setContentDescription(somaXpPresentationSlider.getResources().getString(R.string.ColorUtilsCompanion));
            int i6 = FlutterError + 51;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        int i8 = ColorUtilsCompanion + 111;
        FlutterError = i8 % 128;
        Object obj = null;
        if (i8 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        final ViewSomaXpPresentationSliderBinding viewSomaXpPresentationSliderBinding = this.FlutterError;
        viewSomaXpPresentationSliderBinding.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.sliders.SomaXpPresentationSlider$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 77;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = {viewSomaXpPresentationSliderBinding, view};
                    SomaXpPresentationSlider.ColorUtilsCompanion(R.id.ColorUtils(), -1737066685, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), objArr, 1737066689);
                } else {
                    Object[] objArr2 = {viewSomaXpPresentationSliderBinding, view};
                    SomaXpPresentationSlider.ColorUtilsCompanion(R.id.ColorUtils(), -1737066685, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), objArr2, 1737066689);
                    int i4 = 74 / 0;
                }
            }
        });
        viewSomaXpPresentationSliderBinding.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.sliders.SomaXpPresentationSlider$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 69;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    SomaXpPresentationSlider.IsEnabledMessage(this.FlutterError, viewSomaXpPresentationSliderBinding, view);
                    throw null;
                }
                SomaXpPresentationSlider.IsEnabledMessage(this.FlutterError, viewSomaXpPresentationSliderBinding, view);
                int i4 = ColorUtilsCompanion + 75;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
            }
        });
        ViewPager2 viewPager2 = viewSomaXpPresentationSliderBinding.ToggleMessage;
        viewPager2.FlutterError.FlutterError.add(new ViewPager2.OnPageChangeCallback() { // from class: br.com.xpinc.mobile.soma.sliders.SomaXpPresentationSlider$setupViewPager$1$3
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            /* JADX WARN: Removed duplicated region for block: B:31:0x01ea  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x0271 A[PHI: r2
              0x0271: PHI (r2v41 com.xpinc.soma.typography.SomaTextView) = (r2v37 com.xpinc.soma.typography.SomaTextView), (r2v44 com.xpinc.soma.typography.SomaTextView) binds: [B:42:0x026e, B:39:0x0255] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void onPageSelected(int r33) {
                /*
                    Method dump skipped, instruction units count: 740
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.sliders.SomaXpPresentationSlider$setupViewPager$1$3.onPageSelected(int):void");
            }
        });
        viewSomaXpPresentationSliderBinding.ToggleMessage.setAdapter(this.ColorUtils);
        viewSomaXpPresentationSliderBinding.WakelockPlusApi.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: br.com.xpinc.mobile.soma.sliders.SomaXpPresentationSlider$setupViewPager$1$4
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabSelected(TabLayout.Tab p0) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 95;
                int i4 = i3 % 128;
                IsEnabledMessageCompanion = i4;
                if (i3 % 2 != 0) {
                    int i5 = 87 / 0;
                    if (p0 == null) {
                        return;
                    }
                } else if (p0 == null) {
                    return;
                }
                int i6 = i4 + 77;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                p0.setContentDescription(this.FlutterError.getContext().getString(R.string.ColorUtils));
                int i8 = ColorUtils + 19;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabUnselected(TabLayout.Tab p0) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 125;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                if (p0 != null) {
                    p0.setContentDescription(this.FlutterError.getResources().getString(R.string.IsEnabledMessageCompanion, Integer.valueOf(viewSomaXpPresentationSliderBinding.ToggleMessage.IsEnabledMessage + 1)));
                    int i5 = ColorUtils + 43;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                }
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabReselected(TabLayout.Tab p0) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 87;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
            }
        });
        new TabLayoutMediator(viewSomaXpPresentationSliderBinding.WakelockPlusApi, viewSomaXpPresentationSliderBinding.ToggleMessage, new TabLayoutMediator.TabConfigurationStrategy() { // from class: br.com.xpinc.mobile.soma.sliders.SomaXpPresentationSlider$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i2) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 39;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                SomaXpPresentationSlider.IsEnabledMessageCompanion(this.ColorUtilsCompanion, tab, i2);
                if (i5 != 0) {
                    throw null;
                }
            }
        }).attach();
        int i2 = FlutterError + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private final boolean ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            CollectionsKt.getLastIndex(this.presentations);
            throw null;
        }
        if (p0 == CollectionsKt.getLastIndex(this.presentations)) {
            int i3 = ColorUtilsCompanion + 87;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return true;
        }
        int i5 = ColorUtilsCompanion + 65;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    private static void IsEnabledMessage(ImageView imageView, boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (z) {
            imageView.setAlpha(1.0f);
            imageView.setClickable(true);
            imageView.setImportantForAccessibility(1);
        } else {
            imageView.setClickable(false);
            imageView.setAlpha(0.5f);
            imageView.setImportantForAccessibility(2);
            int i3 = ColorUtilsCompanion + 89;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    private final void FlutterError(View p0, View p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (p0.getVisibility() == 4) {
            return;
        }
        ColorUtilsCompanion(p0, p1, getResources().getInteger(android.R.integer.config_shortAnimTime));
        int i4 = ColorUtilsCompanion + 115;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(final View p0, final View p1, final long p2) {
        int i = 2 % 2;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(p0, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(p2);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: br.com.xpinc.mobile.soma.sliders.SomaXpPresentationSlider$setupHideAnim$$inlined$addListener$default$1
            private static int ColorUtilsCompanion = 0;
            private static int ToggleMessageCompanion = 1;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator p02) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 83;
                ToggleMessageCompanion = i3 % 128;
                Object obj = null;
                if (i3 % 2 == 0) {
                    ExtentionsKt.IsEnabledMessageCompanion(p0);
                    SomaXpPresentationSlider.IsEnabledMessageCompanion(p1, p2).start();
                    obj.hashCode();
                    throw null;
                }
                ExtentionsKt.IsEnabledMessageCompanion(p0);
                SomaXpPresentationSlider.IsEnabledMessageCompanion(p1, p2).start();
                int i4 = ToggleMessageCompanion + 49;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator p02) {
                int i2 = 2 % 2;
                int i3 = ToggleMessageCompanion + 9;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator p02) {
                int i2 = 2 % 2;
                int i3 = ToggleMessageCompanion + 79;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator p02) {
                int i2 = 2 % 2;
                int i3 = ToggleMessageCompanion + 75;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
            }
        });
        objectAnimatorOfFloat.start();
        int i2 = FlutterError + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 1 / 0;
        }
    }

    private static ObjectAnimator FlutterError(final View p0, long p1) {
        int i = 2 % 2;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(p0, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(p1);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: br.com.xpinc.mobile.soma.sliders.SomaXpPresentationSlider$setupShowAnim$$inlined$addListener$default$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator p02) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 3;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                p0.setAlpha(0.0f);
                ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{p0}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                int i5 = ColorUtils + 11;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator p02) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 93;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator p02) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 101;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator p02) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 45;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 2 / 0;
                }
            }
        });
        int i2 = ColorUtilsCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return objectAnimatorOfFloat;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ViewSomaXpPresentationSliderBinding viewSomaXpPresentationSliderBinding = (ViewSomaXpPresentationSliderBinding) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(viewSomaXpPresentationSliderBinding, view);
        if (i3 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SomaXpPresentationSlider somaXpPresentationSlider = (SomaXpPresentationSlider) objArr[0];
        ViewSomaXpPresentationSliderBinding viewSomaXpPresentationSliderBinding = (ViewSomaXpPresentationSliderBinding) objArr[1];
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(somaXpPresentationSlider, viewSomaXpPresentationSliderBinding);
            Callback.onClick_exit();
            int i4 = FlutterError + 7;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 4 / 0;
            }
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public final void setShouldShowBottomButtonOnLastSlide(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.shouldShowBottomButtonOnLastSlide = z;
        int i5 = i3 + 63;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setShouldReplaceTabsOnLastSlide(boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.shouldReplaceTabsOnLastSlide = z;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 65;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setListener(SomaXpPresentationSliderListener somaXpPresentationSliderListener) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.listener = somaXpPresentationSliderListener;
        if (i3 == 0) {
            int i4 = 21 / 0;
        }
    }

    public final void setFloatingTextLastMessage(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.floatingTextLastMessage = str;
        if (i3 != 0) {
            throw null;
        }
    }

    public final boolean getShouldShowBottomButtonOnLastSlide() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.shouldShowBottomButtonOnLastSlide;
        }
        throw null;
    }

    public final boolean getShouldReplaceTabsOnLastSlide() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        boolean z = this.shouldReplaceTabsOnLastSlide;
        int i4 = i3 + 3;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    public final List<PresentationVO> getPresentations() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<PresentationVO> list = this.presentations;
        int i5 = i3 + 115;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final Function0<Unit> getOnLinkPressed() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Function0<Unit> function0 = this.onLinkPressed;
        int i5 = i3 + 105;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return function0;
    }

    public final Function0<Unit> getOnClickFloatingText() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Function0<Unit> function0 = this.onClickFloatingText;
        int i5 = i3 + 103;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return function0;
        }
        throw null;
    }

    public final Function0<Unit> getOnClickBottomButton() {
        Function0<Unit> function0;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 31;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            function0 = this.onClickBottomButton;
            int i4 = 6 / 0;
        } else {
            function0 = this.onClickBottomButton;
        }
        int i5 = i2 + 87;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return function0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function1<Object, Unit> getOnButtonActionPressed() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 87;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Function1<Object, Unit> function1 = this.onButtonActionPressed;
        int i5 = i2 + 81;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }

    public final SomaXpPresentationSliderListener getListener() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 109;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        SomaXpPresentationSliderListener somaXpPresentationSliderListener = this.listener;
        int i5 = i2 + 77;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return somaXpPresentationSliderListener;
    }

    public final String getLinkTextMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.linkTextMessage;
        int i5 = i3 + 31;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getLayoutBackgroundColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.layoutBackgroundColor;
        int i6 = i3 + 75;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 91 / 0;
        }
        return i5;
    }

    public final String getFloatingTextMessage() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.floatingTextMessage;
            int i4 = 31 / 0;
        } else {
            str = this.floatingTextMessage;
        }
        int i5 = i3 + 45;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getFloatingTextLastMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.floatingTextLastMessage;
        int i5 = i3 + 63;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getFloatingTextColor() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.floatingTextColor;
        if (i3 == 0) {
            int i5 = 79 / 0;
        }
        return i4;
    }

    public final String getBottomButtonMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.bottomButtonMessage;
        if (i3 == 0) {
            int i4 = 55 / 0;
        }
        return str;
    }

    private static final void ColorUtils(SomaXpPresentationSlider somaXpPresentationSlider, TabLayout.Tab tab, int i) {
        Object[] objArr = {somaXpPresentationSlider, tab, Integer.valueOf(i)};
        ColorUtilsCompanion(R.id.ColorUtils(), 949836247, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), objArr, -949836245);
    }

    private static final Unit IsEnabledMessageCompanion() {
        int iColorUtils = R.id.ColorUtils();
        int iColorUtils2 = R.id.ColorUtils();
        int iColorUtils3 = R.id.ColorUtils();
        return (Unit) ColorUtilsCompanion(R.id.ColorUtils(), 424113715, iColorUtils2, iColorUtils, iColorUtils3, new Object[0], -424113712);
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(SomaXpPresentationSlider somaXpPresentationSlider, ViewSomaXpPresentationSliderBinding viewSomaXpPresentationSliderBinding, View view) {
        int iColorUtils = R.id.ColorUtils();
        ColorUtilsCompanion(R.id.ColorUtils(), 319977259, R.id.ColorUtils(), iColorUtils, R.id.ColorUtils(), new Object[]{somaXpPresentationSlider, viewSomaXpPresentationSliderBinding, view}, -319977259);
    }

    private static /* synthetic */ void FlutterError(ViewSomaXpPresentationSliderBinding viewSomaXpPresentationSliderBinding, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(viewSomaXpPresentationSliderBinding);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 45;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ToggleMessage(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(function0);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 25;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void IsEnabledMessageCompanion(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                FlutterError(function0);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            FlutterError(function0);
            Callback.onClick_exit();
            int i4 = FlutterError + 43;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void FlutterError(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtils(function0);
                Callback.onClick_exit();
                int i4 = 91 / 0;
            } else {
                ColorUtils(function0);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static final /* synthetic */ void ColorUtils(ImageView imageView, boolean z) {
        Object[] objArr = {imageView, Boolean.valueOf(z)};
        ColorUtilsCompanion(R.id.ColorUtils(), 888377638, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), objArr, -888377637);
    }

    public static final /* synthetic */ boolean ColorUtilsCompanion(SomaXpPresentationSlider somaXpPresentationSlider, int i) {
        Object[] objArr = {somaXpPresentationSlider, Integer.valueOf(i)};
        return ((Boolean) ColorUtilsCompanion(R.id.ColorUtils(), -1135847849, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), objArr, 1135847854)).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpPresentationSlider(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpPresentationSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpPresentationSlider(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void IsEnabledMessage(ViewSomaXpPresentationSliderBinding viewSomaXpPresentationSliderBinding, View view) {
        int iColorUtils = R.id.ColorUtils();
        ColorUtilsCompanion(R.id.ColorUtils(), -1737066685, R.id.ColorUtils(), iColorUtils, R.id.ColorUtils(), new Object[]{viewSomaXpPresentationSliderBinding, view}, 1737066689);
    }

    public static /* synthetic */ void IsEnabledMessage(SomaXpPresentationSlider somaXpPresentationSlider, ViewSomaXpPresentationSliderBinding viewSomaXpPresentationSliderBinding, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = R.id.ColorUtils();
        ColorUtilsCompanion(R.id.ColorUtils(), 319977259, R.id.ColorUtils(), iColorUtils, R.id.ColorUtils(), new Object[]{somaXpPresentationSlider, viewSomaXpPresentationSliderBinding, view}, -319977259);
        int i4 = ColorUtilsCompanion + 125;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object[] objArr = new Object[0];
        int iColorUtils = R.id.ColorUtils();
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unit = (Unit) ColorUtilsCompanion(R.id.ColorUtils(), 424113715, R.id.ColorUtils(), iColorUtils, R.id.ColorUtils(), objArr, -424113712);
        int i4 = FlutterError + 7;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ void ColorUtils(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function0, view);
        int i4 = ColorUtilsCompanion + 23;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function0, view);
        int i4 = FlutterError + 63;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError();
        if (i3 == 0) {
            int i4 = 65 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaXpPresentationSlider somaXpPresentationSlider, TabLayout.Tab tab, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 109;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object[] objArr = {somaXpPresentationSlider, tab, Integer.valueOf(i)};
            ColorUtilsCompanion(R.id.ColorUtils(), 949836247, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), objArr, -949836245);
        } else {
            Object[] objArr2 = {somaXpPresentationSlider, tab, Integer.valueOf(i)};
            ColorUtilsCompanion(R.id.ColorUtils(), 949836247, R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), objArr2, -949836245);
            throw null;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function0, view);
        int i4 = FlutterError + 31;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 73 / 0;
        }
    }
}
