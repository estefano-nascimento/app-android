package br.com.xpinc.mobile.soma.cells;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpHeaderSummaryCellBinding;
import br.com.xpinc.mobile.soma.cells.delegate.SomaXpImageViewDelegate;
import br.com.xpinc.mobile.soma.cells.delegate.SomaXpTextViewDelegate;
import br.com.xpinc.mobile.soma.cells.model.HeaderSummaryInfoVO;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR)\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8B@CX\u0082\u008e\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R)\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8B@CX\u0083\u008e\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0011\"\u0004\b\u0015\u0010\u0013R)\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8B@CX\u0083\u008e\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0011\"\u0004\b\u0014\u0010\u0013R)\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8B@CX\u0083\u008e\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0011\"\u0004\b\u0016\u0010\u0013R)\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8B@CX\u0083\u008e\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0011\"\u0004\b\r\u0010\u0013R)\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8B@CX\u0083\u008e\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0011\"\u0004\b\u0018\u0010\u0013R)\u0010\u001b\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00068B@CX\u0083\u008e\u0002¢\u0006\f\n\u0004\b\r\u0010\u0019\"\u0004\b\u0018\u0010\u001aR.\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/SomaXpHeaderSummaryCell;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrSet", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/mobile/soma/cells/databinding/ViewSomaXpHeaderSummaryCellBinding;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/soma/cells/databinding/ViewSomaXpHeaderSummaryCellBinding;", "IsEnabledMessageCompanion", "", "p0", "WakelockPlusApi", "Lbr/com/xpinc/mobile/soma/cells/delegate/SomaXpTextViewDelegate;", "ToggleMessageCompanion", "(Ljava/lang/String;)V", "IsEnabledMessage", "ColorUtils", "ColorUtilsCompanion", "Messages_gKt", "FlutterError", "Lbr/com/xpinc/mobile/soma/cells/delegate/SomaXpImageViewDelegate;", "(Ljava/lang/Integer;)V", "ToggleMessage", "Lbr/com/xpinc/mobile/soma/cells/model/HeaderSummaryInfoVO;", "value", "headerSummaryInfoVO", "Lbr/com/xpinc/mobile/soma/cells/model/HeaderSummaryInfoVO;", "getHeaderSummaryInfoVO", "()Lbr/com/xpinc/mobile/soma/cells/model/HeaderSummaryInfoVO;", "setHeaderSummaryInfoVO", "(Lbr/com/xpinc/mobile/soma/cells/model/HeaderSummaryInfoVO;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpHeaderSummaryCell extends LinearLayout {
    private static int ArtificialStackFrames = 1;
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(SomaXpHeaderSummaryCell.class, "receiverValue", "getReceiverValue()Ljava/lang/String;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SomaXpHeaderSummaryCell.class, "receiverLabel", "getReceiverLabel()Ljava/lang/String;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SomaXpHeaderSummaryCell.class, "documentValue", "getDocumentValue()Ljava/lang/String;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SomaXpHeaderSummaryCell.class, "agencyValue", "getAgencyValue()Ljava/lang/String;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SomaXpHeaderSummaryCell.class, "bankValue", "getBankValue()Ljava/lang/String;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SomaXpHeaderSummaryCell.class, "abbreviationValue", "getAbbreviationValue()Ljava/lang/String;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SomaXpHeaderSummaryCell.class, "abbreviationIcon", "getAbbreviationIcon()Ljava/lang/Integer;", 0))};
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SomaXpTextViewDelegate WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SomaXpTextViewDelegate ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SomaXpTextViewDelegate ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SomaXpImageViewDelegate ToggleMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final SomaXpTextViewDelegate FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final SomaXpTextViewDelegate ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final SomaXpTextViewDelegate IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final ViewSomaXpHeaderSummaryCellBinding IsEnabledMessageCompanion;
    private HeaderSummaryInfoVO headerSummaryInfoVO;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpHeaderSummaryCell(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = WakelockPlusApiCompanioncodec2 + 91;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 2 % 2;
            }
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            if (i5 % 2 == 0) {
                i = R.style.ToggleMessageCompanion;
                int i6 = 78 / 0;
            } else {
                i = R.style.ToggleMessageCompanion;
            }
            int i7 = 2 % 2;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaXpHeaderSummaryCell(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewSomaXpHeaderSummaryCellBinding viewSomaXpHeaderSummaryCellBindingFlutterError = ViewSomaXpHeaderSummaryCellBinding.FlutterError(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpHeaderSummaryCellBindingFlutterError, "");
        this.IsEnabledMessageCompanion = viewSomaXpHeaderSummaryCellBindingFlutterError;
        SomaTextView somaTextView = viewSomaXpHeaderSummaryCellBindingFlutterError.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        this.IsEnabledMessage = new SomaXpTextViewDelegate(somaTextView, null, 2, null);
        SomaTextView somaTextView2 = viewSomaXpHeaderSummaryCellBindingFlutterError.WakelockPlusApiCompanion;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        this.ColorUtilsCompanion = new SomaXpTextViewDelegate(somaTextView2, null, 2, null);
        SomaTextView somaTextView3 = viewSomaXpHeaderSummaryCellBindingFlutterError.ToggleMessage;
        Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
        this.FlutterError = new SomaXpTextViewDelegate(somaTextView3, null, 2, null);
        SomaTextView somaTextView4 = viewSomaXpHeaderSummaryCellBindingFlutterError.FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaTextView4, "");
        this.ColorUtils = new SomaXpTextViewDelegate(somaTextView4, null, 2, null);
        SomaTextView somaTextView5 = viewSomaXpHeaderSummaryCellBindingFlutterError.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(somaTextView5, "");
        this.WakelockPlusApi = new SomaXpTextViewDelegate(somaTextView5, null, 2, null);
        SomaTextView somaTextView6 = viewSomaXpHeaderSummaryCellBindingFlutterError.WakelockPlusApi;
        Intrinsics.checkNotNullExpressionValue(somaTextView6, "");
        this.ToggleMessageCompanion = new SomaXpTextViewDelegate(somaTextView6, null, 2, null);
        ImageView imageView = viewSomaXpHeaderSummaryCellBindingFlutterError.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        this.ToggleMessage = new SomaXpImageViewDelegate(imageView, null, 2, null);
    }

    static {
        int i = ToggleMessage + 73;
        ArtificialStackFrames = i % 128;
        int i2 = i % 2;
    }

    private final void ToggleMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.ColorUtils(this, ColorUtilsCompanion[0], str);
        int i4 = WakelockPlusApiCompanioncodec2 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void ColorUtils(String str) {
        SomaXpTextViewDelegate somaXpTextViewDelegate;
        SomaXpHeaderSummaryCell somaXpHeaderSummaryCell;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            somaXpTextViewDelegate = this.ColorUtilsCompanion;
            somaXpHeaderSummaryCell = this;
            kProperty = ColorUtilsCompanion[1];
        } else {
            somaXpTextViewDelegate = this.ColorUtilsCompanion;
            somaXpHeaderSummaryCell = this;
            kProperty = ColorUtilsCompanion[1];
        }
        somaXpTextViewDelegate.ColorUtils(somaXpHeaderSummaryCell, kProperty, str);
        int i3 = WakelockPlusApiCompanioncodec2 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.ColorUtils(this, ColorUtilsCompanion[2], str);
        int i4 = WakelockPlusApiCompanioncodec2 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.ColorUtils(this, ColorUtilsCompanion[3], str);
        int i4 = WakelockPlusApiCompanioncodec2 + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessageCompanion(String str) {
        SomaXpTextViewDelegate somaXpTextViewDelegate;
        SomaXpHeaderSummaryCell somaXpHeaderSummaryCell;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            somaXpTextViewDelegate = this.WakelockPlusApi;
            somaXpHeaderSummaryCell = this;
            kProperty = ColorUtilsCompanion[3];
        } else {
            somaXpTextViewDelegate = this.WakelockPlusApi;
            somaXpHeaderSummaryCell = this;
            kProperty = ColorUtilsCompanion[4];
        }
        somaXpTextViewDelegate.ColorUtils(somaXpHeaderSummaryCell, kProperty, str);
    }

    private final void FlutterError(String str) {
        SomaXpTextViewDelegate somaXpTextViewDelegate;
        SomaXpHeaderSummaryCell somaXpHeaderSummaryCell;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 7;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            somaXpTextViewDelegate = this.ToggleMessageCompanion;
            somaXpHeaderSummaryCell = this;
            kProperty = ColorUtilsCompanion[2];
        } else {
            somaXpTextViewDelegate = this.ToggleMessageCompanion;
            somaXpHeaderSummaryCell = this;
            kProperty = ColorUtilsCompanion[5];
        }
        somaXpTextViewDelegate.ColorUtils(somaXpHeaderSummaryCell, kProperty, str);
        int i3 = WakelockPlusApiCompanioncodec2 + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void FlutterError(Integer num) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        this.ToggleMessage.IsEnabledMessageCompanion(this, ColorUtilsCompanion[6], num);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setHeaderSummaryInfoVO(HeaderSummaryInfoVO headerSummaryInfoVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 123;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        this.headerSummaryInfoVO = headerSummaryInfoVO;
        if (headerSummaryInfoVO != null) {
            int i5 = i3 + 25;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            int i6 = i5 % 2;
            ToggleMessageCompanion(headerSummaryInfoVO.getReceiverName());
            ColorUtils(headerSummaryInfoVO.getReceiverLabel());
            IsEnabledMessage(headerSummaryInfoVO.getDocument());
            ColorUtilsCompanion(headerSummaryInfoVO.getAgency());
            IsEnabledMessageCompanion(headerSummaryInfoVO.getBankName());
            FlutterError(headerSummaryInfoVO.getAbbreviatedName());
            FlutterError(headerSummaryInfoVO.getIcon());
        }
        int i7 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        WakelockPlusApiCompanioncodec2 = i7 % 128;
        if (i7 % 2 == 0) {
            throw null;
        }
    }

    public final HeaderSummaryInfoVO getHeaderSummaryInfoVO() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        HeaderSummaryInfoVO headerSummaryInfoVO = this.headerSummaryInfoVO;
        int i5 = i2 + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return headerSummaryInfoVO;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpHeaderSummaryCell(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpHeaderSummaryCell(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
