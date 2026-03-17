package br.com.xpinc.mobile.soma.cards.xpcard;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.cards.R;
import br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardHeaderBinding;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.BinarySearchSeeker;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.qualtrics.digital.SamplingUtil;
import com.xpinc.soma.tooltip.TooltipTextEncoding;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u001aJ\u001d\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u001dJ\u0015\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b \u0010\u001aJ\u0015\u0010!\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\u001aJ\r\u0010\"\u001a\u00020\u000b¢\u0006\u0004\b\"\u0010\u001dJ\r\u0010#\u001a\u00020\u000b¢\u0006\u0004\b#\u0010\u001dJ\u0015\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u001b\u0010)\u001a\u00020\u000b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0(¢\u0006\u0004\b)\u0010*J>\u0010#\u001a\u00020\u000b2/\u0010\u0003\u001a+\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b,\u0012\u000b\u0012\t\u0018\u00010\u0012¢\u0006\u0002\b,\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b,\u0012\u0004\u0012\u00020\u000b0+¢\u0006\u0004\b#\u0010-J'\u00100\u001a\b\u0012\u0004\u0012\u00020/0.2\u0006\u0010\u0003\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b0\u00101J)\u0010\"\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00122\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.H\u0002¢\u0006\u0004\b\"\u00102J\u000f\u0010)\u001a\u00020\u000bH\u0002¢\u0006\u0004\b)\u0010\u001dJ'\u0010#\u001a\u0002042\u0006\u0010\u0003\u001a\u00020/2\u0006\u0010\u0005\u001a\u0002032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u00105J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020/H\u0002¢\u0006\u0004\b)\u00106J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u000207H\u0002¢\u0006\u0004\b\f\u00108J\u0017\u00100\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u000207H\u0002¢\u0006\u0004\b0\u00108R\u0014\u0010)\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00109R\u0014\u0010#\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00109R\u0016\u0010\f\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010;R*\u0010=\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u00068\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b=\u00109\u001a\u0004\b>\u0010?\"\u0004\b@\u0010\u001aR*\u0010A\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bA\u00109\u001a\u0004\bB\u0010?\"\u0004\bC\u0010\u001aR.\u0010D\u001a\u0004\u0018\u00010\u00122\b\u0010<\u001a\u0004\u0018\u00010\u00128\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010\u0015R*\u0010I\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bI\u00109\u001a\u0004\bJ\u0010?\"\u0004\bK\u0010\u001aR\u001e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010(8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b0\u0010LRA\u00100\u001a-\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b,\u0012\u000b\u0012\t\u0018\u00010\u0012¢\u0006\u0002\b,\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b,\u0012\u0004\u0012\u00020\u000b\u0018\u00010+8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bM\u0010NR0\u0010Q\u001a\b\u0012\u0004\u0012\u00020/0.2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\"\u0010O\"\u0004\b\f\u0010P"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardHeaderView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtils", "(Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardHeaderContent;", "headerContent", "setHeader", "(Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardHeaderContent;)V", "", "icon", "setActionIcon", "(Ljava/lang/String;)V", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "idle", "setActionIcons", "(Ljava/lang/String;Ljava/lang/String;)V", "(I)V", "(II)V", "setActionIconIdle", "()V", "setActionIconActive", "position", "setHeaderActiveActionByPosition", "setHeaderIdleActionByPosition", "FlutterError", "IsEnabledMessage", "Lcom/xpinc/soma/tooltip/TooltipTextEncoding;", "encoding", "setTooltipTextEncoding", "(Lcom/xpinc/soma/tooltip/TooltipTextEncoding;)V", "Lkotlin/Function0;", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "(Lkotlin/jvm/functions/Function3;)V", "", "Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXpHeaderAction;", "ColorUtilsCompanion", "(ILjava/lang/Integer;)Ljava/util/List;", "(Ljava/lang/String;Ljava/util/List;)V", "", "Landroid/widget/ImageView;", "(Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXpHeaderAction;ZI)Landroid/widget/ImageView;", "(Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXpHeaderAction;)I", "Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXpHeaderActionIcon;", "(Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXpHeaderActionIcon;)I", "I", "Lbr/com/xpinc/mobile/soma/cards/databinding/SomaXpCardHeaderBinding;", "Lbr/com/xpinc/mobile/soma/cards/databinding/SomaXpCardHeaderBinding;", "value", "headerLabelTextColor", "getHeaderLabelTextColor", "()I", "setHeaderLabelTextColor", "headerActionIconColor", "getHeaderActionIconColor", "setHeaderActionIconColor", "label", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "setLabel", "marginSeparator", "getMarginSeparator", "setMarginSeparator", "Lkotlin/jvm/functions/Function0;", "WakelockPlusApi", "Lkotlin/jvm/functions/Function3;", "Ljava/util/List;", "(Ljava/util/List;)V", "WakelockPlusApiCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXPCardHeaderView extends LinearLayout {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    private SomaXpCardHeaderBinding ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Function0<Unit> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private List<SomaXpHeaderAction> WakelockPlusApiCompanion;
    private final int IsEnabledMessage;
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private Function3<? super String, ? super String, ? super Integer, Unit> ColorUtilsCompanion;
    private int headerActionIconColor;
    private int headerLabelTextColor;
    private String label;
    private int marginSeparator;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i;
        int i8 = ~i2;
        int i9 = (~(i7 | i8)) | (~(i8 | i4));
        int i10 = ~((~i4) | i | i2);
        int i11 = i9 | i10;
        int i12 = (~(i4 | i8 | i)) | i10;
        int i13 = i | i2;
        int i14 = i + i2 + i6 + ((-1865910757) * i5) + ((-1665280692) * i3);
        int i15 = i14 * i14;
        int i16 = ((i * (-906343980)) - 215482368) + ((-906343980) * i2) + (i11 * (-2063747539)) + (2063747539 * i12) + ((-2063747539) * i13) + (1324875776 * i6) + ((-1540882432) * i5) + ((-912261120) * i3) + (1566179328 * i15);
        int i17 = (i * (-52584228)) + 761582770 + (i2 * (-52584228)) + (i11 * 415) + (i12 * (-415)) + (i13 * 415) + (i6 * (-52583813)) + (i5 * (-195242759)) + (i3 * 1657508740) + (i15 * (-834797568));
        int i18 = i16 + (i17 * i17 * 1251344384);
        return i18 != 1 ? i18 != 2 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXPCardHeaderView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = Messages_gKt + 125;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            int i5 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i6 = WakelockPlusApiCompanion + 109;
            Messages_gKt = i6 % 128;
            if (i6 % 2 != 0) {
                i = R.attr.IsEnabledMessageCompanion;
                int i7 = 65 / 0;
            } else {
                i = R.attr.IsEnabledMessageCompanion;
            }
        }
        this(context, attributeSet, i, (i3 & 8) != 0 ? R.style.ToggleMessageCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXPCardHeaderView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = i;
        this.IsEnabledMessage = i2;
        SomaXpCardHeaderBinding somaXpCardHeaderBindingFlutterError = SomaXpCardHeaderBinding.FlutterError(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaXpCardHeaderBindingFlutterError, "");
        this.ColorUtils = somaXpCardHeaderBindingFlutterError;
        this.headerLabelTextColor = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ArtificialStackFrames);
        this.headerActionIconColor = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.WakelockPlusApiCodec);
        this.WakelockPlusApiCompanion = CollectionsKt.emptyList();
        ColorUtils(attributeSet);
    }

    public final void setHeaderLabelTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 37;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.headerLabelTextColor = i;
        this.ColorUtils.ColorUtils.setTextColor(i);
        int i5 = WakelockPlusApiCompanion + 91;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setHeaderActionIconColor(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 85;
        Messages_gKt = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            this.headerActionIconColor = i;
            ColorUtils(this.WakelockPlusApiCompanion);
            obj.hashCode();
            throw null;
        }
        this.headerActionIconColor = i;
        ColorUtils(this.WakelockPlusApiCompanion);
        int i4 = WakelockPlusApiCompanion + 9;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void setLabel(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 63;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        this.label = str;
        this.ColorUtils.ColorUtils.setText(this.label);
        int i4 = WakelockPlusApiCompanion + 33;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setMarginSeparator(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 119;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        this.marginSeparator = i;
        ColorUtils(this.WakelockPlusApiCompanion);
        int i5 = Messages_gKt + 49;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    private final void ColorUtils(List<SomaXpHeaderAction> list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 37;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            this.WakelockPlusApiCompanion = list;
            IsEnabledMessageCompanion();
            int i3 = 70 / 0;
        } else {
            this.WakelockPlusApiCompanion = list;
            IsEnabledMessageCompanion();
        }
        int i4 = Messages_gKt + 13;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setHeader(SomaXPCardHeaderContent headerContent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(headerContent, "");
        this.ColorUtils.ColorUtils.setText(headerContent.IsEnabledMessageCompanion());
        this.ColorUtils.ColorUtils.setTextColor(this.headerLabelTextColor);
        IsEnabledMessageCompanion(340594827, -340594825, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{this, (String) SomaXPCardHeaderContent.ColorUtils(BinarySearchSeeker.ColorUtils(), -1257127214, 1257127215, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), new Object[]{headerContent}, BinarySearchSeeker.ColorUtils()), headerContent.ColorUtilsCompanion()}, SamplingUtil.IsEnabledMessage());
        this.ColorUtils.IsEnabledMessage.setIcons(headerContent.ColorUtils());
        String strFlutterError = headerContent.FlutterError();
        if (strFlutterError != null) {
            Object obj = null;
            if (!(!StringsKt.isBlank(strFlutterError))) {
                strFlutterError = null;
            }
            if (strFlutterError != null) {
                int i4 = Messages_gKt + 35;
                WakelockPlusApiCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    this.ColorUtils.IsEnabledMessageCompanion.setBackgroundColor(Color.parseColor(strFlutterError));
                    View view = this.ColorUtils.IsEnabledMessageCompanion;
                    Intrinsics.checkNotNullExpressionValue(view, "");
                    ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{view}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
                    return;
                }
                this.ColorUtils.IsEnabledMessageCompanion.setBackgroundColor(Color.parseColor(strFlutterError));
                View view2 = this.ColorUtils.IsEnabledMessageCompanion;
                Intrinsics.checkNotNullExpressionValue(view2, "");
                ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{view2}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
                obj.hashCode();
                throw null;
            }
        }
        View view3 = this.ColorUtils.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(view3, "");
        ExtentionsKt.IsEnabledMessageCompanion(view3);
    }

    public final void setActionIcon(String icon) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(icon, "");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ColorUtils(ColorUtilsCompanion(br.com.xpinc.mobile.soma.base.ExtentionsKt.IsEnabledMessage(context, icon), null));
        int i4 = Messages_gKt + 37;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setActionIcons(String active, String idle) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 7;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(active, "");
        Intrinsics.checkNotNullParameter(idle, "");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        int iIsEnabledMessage = br.com.xpinc.mobile.soma.base.ExtentionsKt.IsEnabledMessage(context, idle);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        ColorUtils(ColorUtilsCompanion(iIsEnabledMessage, Integer.valueOf(br.com.xpinc.mobile.soma.base.ExtentionsKt.IsEnabledMessage(context2, active))));
        int i4 = Messages_gKt + 11;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setActionIcon(int icon) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ColorUtils(ColorUtilsCompanion(icon, null));
        if (i3 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setActionIcons(int active, int idle) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 23;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(ColorUtilsCompanion(idle, Integer.valueOf(active)));
        if (i3 != 0) {
            int i4 = 32 / 0;
        }
    }

    public final void setActionIconIdle() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SomaXpHeaderAction somaXpHeaderAction = (SomaXpHeaderAction) CollectionsKt.firstOrNull((List) this.WakelockPlusApiCompanion);
        if (somaXpHeaderAction != null) {
            ColorUtils(CollectionsKt.listOf(SomaXpHeaderAction.ColorUtilsCompanion(somaXpHeaderAction, false)));
            int i4 = WakelockPlusApiCompanion + 37;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void setActionIconActive() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaXpHeaderAction somaXpHeaderAction = (SomaXpHeaderAction) CollectionsKt.firstOrNull((List) this.WakelockPlusApiCompanion);
        if (somaXpHeaderAction != null) {
            int i4 = WakelockPlusApiCompanion + 105;
            Messages_gKt = i4 % 128;
            ColorUtils(CollectionsKt.listOf(i4 % 2 != 0 ? SomaXpHeaderAction.ColorUtilsCompanion(somaXpHeaderAction, false) : SomaXpHeaderAction.ColorUtilsCompanion(somaXpHeaderAction, true)));
        }
        int i5 = Messages_gKt + 115;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setHeaderActiveActionByPosition(int position) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 99;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SomaXpHeaderAction somaXpHeaderAction = (SomaXpHeaderAction) CollectionsKt.getOrNull(this.WakelockPlusApiCompanion, position);
        if (somaXpHeaderAction != null) {
            int i4 = Messages_gKt + 17;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            SomaXpHeaderAction somaXpHeaderActionColorUtilsCompanion = SomaXpHeaderAction.ColorUtilsCompanion(somaXpHeaderAction, true);
            if (somaXpHeaderActionColorUtilsCompanion != null) {
                List<SomaXpHeaderAction> mutableList = CollectionsKt.toMutableList((Collection) this.WakelockPlusApiCompanion);
                mutableList.set(position, somaXpHeaderActionColorUtilsCompanion);
                ColorUtils(mutableList);
            }
        }
        int i6 = Messages_gKt + 37;
        WakelockPlusApiCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setHeaderIdleActionByPosition(int position) {
        SomaXpHeaderAction somaXpHeaderActionColorUtilsCompanion;
        int i = 2 % 2;
        SomaXpHeaderAction somaXpHeaderAction = (SomaXpHeaderAction) CollectionsKt.getOrNull(this.WakelockPlusApiCompanion, position);
        if (somaXpHeaderAction != null && (somaXpHeaderActionColorUtilsCompanion = SomaXpHeaderAction.ColorUtilsCompanion(somaXpHeaderAction, false)) != null) {
            int i2 = Messages_gKt + 125;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                List<SomaXpHeaderAction> mutableList = CollectionsKt.toMutableList((Collection) this.WakelockPlusApiCompanion);
                mutableList.set(position, somaXpHeaderActionColorUtilsCompanion);
                ColorUtils(mutableList);
                throw null;
            }
            List<SomaXpHeaderAction> mutableList2 = CollectionsKt.toMutableList((Collection) this.WakelockPlusApiCompanion);
            mutableList2.set(position, somaXpHeaderActionColorUtilsCompanion);
            ColorUtils(mutableList2);
            int i3 = WakelockPlusApiCompanion + 39;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = WakelockPlusApiCompanion + 109;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }

    private void FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            LinearLayout linearLayout = this.ColorUtils.FlutterError;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "");
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(linearLayout);
        } else {
            LinearLayout linearLayout2 = this.ColorUtils.FlutterError;
            Intrinsics.checkNotNullExpressionValue(linearLayout2, "");
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(linearLayout2);
            throw null;
        }
    }

    private void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 65;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            LinearLayout linearLayout = this.ColorUtils.FlutterError;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "");
            int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
            ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{linearLayout}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils);
            return;
        }
        LinearLayout linearLayout2 = this.ColorUtils.FlutterError;
        Intrinsics.checkNotNullExpressionValue(linearLayout2, "");
        int iColorUtils2 = DigestSignatureSpi.SHA512_256.ColorUtils();
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{linearLayout2}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils2);
        throw null;
    }

    public final void setTooltipTextEncoding(TooltipTextEncoding encoding) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(encoding, "");
        this.ColorUtils.IsEnabledMessage.setTooltipEncoding(encoding);
        int i4 = WakelockPlusApiCompanion + 121;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 5 / 0;
        }
    }

    private static List<SomaXpHeaderAction> ColorUtilsCompanion(int p0, Integer p1) {
        int i = 2 % 2;
        List<SomaXpHeaderAction> listListOf = CollectionsKt.listOf(new SomaXpHeaderAction(new SomaXpHeaderActionIcon(null, Integer.valueOf(p0), null, p1, 5, null), null, "", false, null, 26, null));
        int i2 = Messages_gKt + 81;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return listListOf;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessageCompanion(java.lang.Object[] r8) {
        /*
            r0 = 0
            r1 = r8[r0]
            br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardHeaderView r1 = (br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardHeaderView) r1
            r2 = 1
            r2 = r8[r2]
            java.lang.String r2 = (java.lang.String) r2
            r3 = 2
            r8 = r8[r3]
            java.util.List r8 = (java.util.List) r8
            int r4 = r3 % r3
            int r4 = br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardHeaderView.WakelockPlusApiCompanion
            int r5 = r4 + 59
            int r6 = r5 % 128
            br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardHeaderView.Messages_gKt = r6
            int r5 = r5 % r3
            r5 = r2
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r6 = 0
            if (r5 == 0) goto L39
            int r4 = r4 + 115
            int r7 = r4 % 128
            br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardHeaderView.Messages_gKt = r7
            int r4 = r4 % r3
            if (r4 == 0) goto L33
            boolean r4 = kotlin.text.StringsKt.isBlank(r5)
            r5 = 89
            int r5 = r5 / r0
            if (r4 == 0) goto L44
            goto L39
        L33:
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)
            if (r0 == 0) goto L44
        L39:
            r0 = r8
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L67
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L67
        L44:
            r1.IsEnabledMessage()
            r0 = r8
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L5f
            int r4 = br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardHeaderView.WakelockPlusApiCompanion
            int r4 = r4 + 99
            int r5 = r4 % 128
            br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardHeaderView.Messages_gKt = r5
            int r4 = r4 % r3
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L5f
            r1.ColorUtils(r8)
            return r6
        L5f:
            if (r2 != 0) goto L63
            java.lang.String r2 = ""
        L63:
            r1.setActionIcon(r2)
            return r6
        L67:
            r1.FlutterError()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardHeaderView.IsEnabledMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    private final void IsEnabledMessageCompanion() {
        LinearLayout linearLayout;
        Iterator it;
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 1;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            linearLayout = this.ColorUtils.FlutterError;
            linearLayout.removeAllViews();
            it = this.WakelockPlusApiCompanion.iterator();
            i = 1;
        } else {
            linearLayout = this.ColorUtils.FlutterError;
            linearLayout.removeAllViews();
            it = this.WakelockPlusApiCompanion.iterator();
            i = 0;
        }
        while (it.hasNext()) {
            Object next = it.next();
            if (i < 0) {
                int i4 = WakelockPlusApiCompanion + 83;
                Messages_gKt = i4 % 128;
                if (i4 % 2 != 0) {
                    CollectionsKt.throwIndexOverflow();
                    int i5 = 0 / 0;
                } else {
                    CollectionsKt.throwIndexOverflow();
                }
            }
            SomaXpHeaderAction somaXpHeaderAction = (SomaXpHeaderAction) next;
            if (i == CollectionsKt.getLastIndex(this.WakelockPlusApiCompanion)) {
                int i6 = WakelockPlusApiCompanion + 51;
                Messages_gKt = i6 % 128;
                int i7 = i6 % 2;
                z = true;
            } else {
                z = false;
            }
            linearLayout.addView((ImageView) IsEnabledMessageCompanion(2134416125, -2134416124, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{this, somaXpHeaderAction, Boolean.valueOf(z), Integer.valueOf(i)}, SamplingUtil.IsEnabledMessage()));
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0029 A[PHI: r1
      0x0029: PHI (r1v5 kotlin.jvm.functions.Function0<kotlin.Unit>) = (r1v4 kotlin.jvm.functions.Function0<kotlin.Unit>), (r1v9 kotlin.jvm.functions.Function0<kotlin.Unit>) binds: [B:8:0x0027, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessageCompanion(br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardHeaderView r10, br.com.xpinc.mobile.soma.cards.xpcard.SomaXpHeaderAction r11, int r12) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardHeaderView.Messages_gKt
            int r1 = r1 + 63
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardHeaderView.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r10.FlutterError
            r3 = 38
            int r3 = r3 / r2
            if (r1 == 0) goto L35
            goto L29
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r10.FlutterError
            if (r1 == 0) goto L35
        L29:
            r1.invoke()
            int r1 = br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardHeaderView.Messages_gKt
            int r1 = r1 + 87
            int r3 = r1 % 128
            br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardHeaderView.WakelockPlusApiCompanion = r3
            int r1 = r1 % r0
        L35:
            kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.lang.String, ? super java.lang.Integer, kotlin.Unit> r10 = r10.ColorUtilsCompanion
            if (r10 == 0) goto L65
            r0 = 1
            java.lang.Object[] r4 = new java.lang.Object[r0]
            r4[r2] = r11
            int r3 = kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils()
            int r6 = kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils()
            int r7 = kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils()
            int r9 = kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils()
            r5 = 790073385(0x2f179029, float:1.3784586E-10)
            r8 = -790073384(0xffffffffd0e86fd8, float:-3.1197151E10)
            java.lang.Object r0 = br.com.xpinc.mobile.soma.cards.xpcard.SomaXpHeaderAction.ColorUtils(r3, r4, r5, r6, r7, r8, r9)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r11 = r11.FlutterError()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r10.invoke(r0, r11, r12)
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardHeaderView.IsEnabledMessageCompanion(br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardHeaderView, br.com.xpinc.mobile.soma.cards.xpcard.SomaXpHeaderAction, int):void");
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        int i;
        final SomaXPCardHeaderView somaXPCardHeaderView = (SomaXPCardHeaderView) objArr[0];
        final SomaXpHeaderAction somaXpHeaderAction = (SomaXpHeaderAction) objArr[1];
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        final int iIntValue = ((Number) objArr[3]).intValue();
        int i2 = 2 % 2;
        ImageView imageView = new ImageView(somaXPCardHeaderView.getContext());
        if (!zBooleanValue) {
            i = somaXPCardHeaderView.marginSeparator;
        } else {
            int i3 = WakelockPlusApiCompanion + 109;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            i = 0;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, 0, i, 0);
        imageView.setLayoutParams(layoutParams);
        imageView.setImageResource(somaXPCardHeaderView.IsEnabledMessageCompanion(somaXpHeaderAction));
        ImageViewExtensionsKt.IsEnabledMessage(imageView, somaXPCardHeaderView.headerActionIconColor);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardHeaderView$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 65;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                SomaXPCardHeaderView somaXPCardHeaderView2 = this.IsEnabledMessageCompanion;
                if (i7 != 0) {
                    SomaXPCardHeaderView.FlutterError(somaXPCardHeaderView2, somaXpHeaderAction, iIntValue, view);
                    return;
                }
                SomaXPCardHeaderView.FlutterError(somaXPCardHeaderView2, somaXpHeaderAction, iIntValue, view);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(imageView, false, false, somaXpHeaderAction.ColorUtilsCompanion(), 3);
        int i5 = Messages_gKt + 55;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return imageView;
    }

    private final int IsEnabledMessageCompanion(SomaXpHeaderAction p0) {
        int iColorUtilsCompanion;
        int i = 2 % 2;
        int iColorUtils = ColorUtils(p0.ColorUtils());
        if (p0.IsEnabledMessageCompanion()) {
            iColorUtilsCompanion = ColorUtilsCompanion(p0.ColorUtils());
        } else {
            int i2 = WakelockPlusApiCompanion + 11;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            iColorUtilsCompanion = iColorUtils;
        }
        if (iColorUtilsCompanion != 0) {
            int i4 = Messages_gKt + 97;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            iColorUtils = iColorUtilsCompanion;
        }
        int i6 = WakelockPlusApiCompanion + 109;
        Messages_gKt = i6 % 128;
        if (i6 % 2 == 0) {
            return iColorUtils;
        }
        throw null;
    }

    private final int ColorUtils(SomaXpHeaderActionIcon p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (p0.ColorUtils() == null) {
            int i4 = Messages_gKt + 55;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                if (p0.FlutterError() == null) {
                    return 0;
                }
            } else {
                p0.FlutterError();
                throw null;
            }
        }
        Integer numColorUtils = p0.ColorUtils();
        if (numColorUtils != null) {
            return numColorUtils.intValue();
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        String strFlutterError = p0.FlutterError();
        return br.com.xpinc.mobile.soma.base.ExtentionsKt.IsEnabledMessage(context, strFlutterError != null ? strFlutterError : "");
    }

    private final int ColorUtilsCompanion(SomaXpHeaderActionIcon p0) {
        int i = 2 % 2;
        if (p0.IsEnabledMessageCompanion() == null && p0.IsEnabledMessage() == null) {
            int i2 = WakelockPlusApiCompanion + 89;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }
        Integer numIsEnabledMessageCompanion = p0.IsEnabledMessageCompanion();
        if (numIsEnabledMessageCompanion == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            String strIsEnabledMessage = p0.IsEnabledMessage();
            return br.com.xpinc.mobile.soma.base.ExtentionsKt.IsEnabledMessage(context, strIsEnabledMessage != null ? strIsEnabledMessage : "");
        }
        int i4 = Messages_gKt + 69;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return numIsEnabledMessageCompanion.intValue();
        }
        numIsEnabledMessageCompanion.intValue();
        throw null;
    }

    private final void ColorUtils(AttributeSet p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(p0, R.styleable.onPanelClosed, this.IsEnabledMessageCompanion, this.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setHeaderLabelTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.onPreparePanel, this.headerLabelTextColor));
        setHeaderActionIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.onNewIntent, this.headerActionIconColor));
        setHeaderActionIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.onNewIntent, this.headerActionIconColor));
        setMarginSeparator((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.onRequestPermissionsResult, 0.0f));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        int i4 = Messages_gKt + 1;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 73 / 0;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SomaXPCardHeaderView somaXPCardHeaderView = (SomaXPCardHeaderView) objArr[0];
        Function3<? super String, ? super String, ? super Integer, Unit> function3 = (Function3) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 7;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function3, "");
        somaXPCardHeaderView.ColorUtilsCompanion = function3;
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 101;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 59 / 0;
        }
        return null;
    }

    public final void IsEnabledMessage(Function3<? super String, ? super String, ? super Integer, Unit> p0) {
        int iIsEnabledMessage = SamplingUtil.IsEnabledMessage();
        int iIsEnabledMessage2 = SamplingUtil.IsEnabledMessage();
        IsEnabledMessageCompanion(1357873228, -1357873228, SamplingUtil.IsEnabledMessage(), iIsEnabledMessage, SamplingUtil.IsEnabledMessage(), new Object[]{this, p0}, iIsEnabledMessage2);
    }

    public final void IsEnabledMessageCompanion(Function0<Unit> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 5;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError = p0;
        int i4 = Messages_gKt + 53;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final int getMarginSeparator() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.marginSeparator;
        int i6 = i3 + 1;
        Messages_gKt = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 19;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 69 / 0;
        }
        return str;
    }

    public final int getHeaderLabelTextColor() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.headerLabelTextColor;
        int i6 = i3 + 5;
        Messages_gKt = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final int getHeaderActionIconColor() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        int i5 = this.headerActionIconColor;
        int i6 = i3 + 19;
        WakelockPlusApiCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 6 / 0;
        }
        return i5;
    }

    private final void FlutterError(String p0, List<SomaXpHeaderAction> p1) {
        int iIsEnabledMessage = SamplingUtil.IsEnabledMessage();
        int iIsEnabledMessage2 = SamplingUtil.IsEnabledMessage();
        IsEnabledMessageCompanion(340594827, -340594825, SamplingUtil.IsEnabledMessage(), iIsEnabledMessage, SamplingUtil.IsEnabledMessage(), new Object[]{this, p0, p1}, iIsEnabledMessage2);
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(SomaXPCardHeaderView somaXPCardHeaderView, SomaXpHeaderAction somaXpHeaderAction, int i, View view) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 67;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(somaXPCardHeaderView, somaXpHeaderAction, i);
            Callback.onClick_exit();
            int i5 = Messages_gKt + 39;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final ImageView IsEnabledMessage(SomaXpHeaderAction p0, boolean p1, int p2) {
        Object[] objArr = {this, p0, Boolean.valueOf(p1), Integer.valueOf(p2)};
        return (ImageView) IsEnabledMessageCompanion(2134416125, -2134416124, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), objArr, SamplingUtil.IsEnabledMessage());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXPCardHeaderView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXPCardHeaderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXPCardHeaderView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void FlutterError(SomaXPCardHeaderView somaXPCardHeaderView, SomaXpHeaderAction somaXpHeaderAction, int i, View view) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 47;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion(somaXPCardHeaderView, somaXpHeaderAction, i, view);
        int i5 = Messages_gKt + 51;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 19 / 0;
        }
    }
}
