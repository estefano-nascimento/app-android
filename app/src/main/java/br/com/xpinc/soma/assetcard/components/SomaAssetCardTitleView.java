package br.com.xpinc.soma.assetcard.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.soma.assetcard.R;
import br.com.xpinc.soma.assetcard.components.vo.SomaAssetCardTitleStampIconVO;
import br.com.xpinc.soma.assetcard.databinding.SomaAssetCardStampDescriptionViewBinding;
import br.com.xpinc.soma.assetcard.databinding.SomaAssetCardTitleViewBinding;
import com.dynatrace.android.callback.Callback;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.signers.Ed25519ctxSigner;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\b\u001f\b\u0000\u0018\u0000 X2\u00020\u0001:\u0001XB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ=\u0010\u0012\u001a\u00020\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0012\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR\"\u0010\u001c\u001a\u00020\u00068\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\"\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R0\u0010'\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0014\u0018\u00010%8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R*\u0010.\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u000e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u00104\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u000e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u0010/\u001a\u0004\b5\u00101\"\u0004\b6\u00103R*\u0010-\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u000e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010/\u001a\u0004\b7\u00101\"\u0004\b8\u00103R6\u0010:\u001a\b\u0012\u0004\u0012\u00020&092\f\u0010-\u001a\b\u0012\u0004\u0012\u00020&098\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R6\u0010@\u001a\b\u0012\u0004\u0012\u00020&092\f\u0010-\u001a\b\u0012\u0004\u0012\u00020&098\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010;\u001a\u0004\bA\u0010=\"\u0004\bB\u0010?R*\u0010C\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010\u001d\u001a\u0004\bD\u0010\u001f\"\u0004\bE\u0010!R*\u0010F\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010\u001d\u001a\u0004\bG\u0010\u001f\"\u0004\bH\u0010!R*\u0010I\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010\u001d\u001a\u0004\bJ\u0010\u001f\"\u0004\bK\u0010!R*\u0010L\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR*\u0010R\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010\u001d\u001a\u0004\bS\u0010\u001f\"\u0004\bT\u0010!R*\u0010U\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010\u001d\u001a\u0004\bV\u0010\u001f\"\u0004\bW\u0010!"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/SomaAssetCardTitleView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lbr/com/xpinc/soma/assetcard/databinding/SomaAssetCardStampDescriptionViewBinding;", "ColorUtilsCompanion", "()Lbr/com/xpinc/soma/assetcard/databinding/SomaAssetCardStampDescriptionViewBinding;", "", "", "p4", "Landroid/widget/ImageView;", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Landroid/content/Context;)Landroid/widget/ImageView;", "", "IsEnabledMessageCompanion", "()V", "Landroid/view/View;", "IsEnabledMessage", "(Landroid/view/View;Ljava/lang/String;)V", "Lbr/com/xpinc/soma/assetcard/databinding/SomaAssetCardTitleViewBinding;", "Lbr/com/xpinc/soma/assetcard/databinding/SomaAssetCardTitleViewBinding;", "headerIconSize", "I", "getHeaderIconSize", "()I", "setHeaderIconSize", "(I)V", "headerIconMargin", "getHeaderIconMargin", "setHeaderIconMargin", "Lkotlin/Function1;", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardTitleStampIconVO;", "onStampClick", "Lkotlin/jvm/functions/Function1;", "getOnStampClick", "()Lkotlin/jvm/functions/Function1;", "setOnStampClick", "(Lkotlin/jvm/functions/Function1;)V", "value", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "subtitle", "getSubtitle", "setSubtitle", "getValue", "setValue", "", "bodyStamps", "Ljava/util/List;", "getBodyStamps", "()Ljava/util/List;", "setBodyStamps", "(Ljava/util/List;)V", "stamps", "getStamps", "setStamps", "titleTextColor", "getTitleTextColor", "setTitleTextColor", "subtitleTextColor", "getSubtitleTextColor", "setSubtitleTextColor", "valueTextColor", "getValueTextColor", "setValueTextColor", "subtitleSingleLine", "Z", "getSubtitleSingleLine", "()Z", "setSubtitleSingleLine", "(Z)V", "titleMinLines", "getTitleMinLines", "setTitleMinLines", "dividerColor", "getDividerColor", "setDividerColor", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaAssetCardTitleView extends ConstraintLayout {
    private static int ColorUtilsCompanion = 1;
    private static final Companion Companion = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final SomaAssetCardTitleViewBinding ColorUtils;
    private List<SomaAssetCardTitleStampIconVO> bodyStamps;
    private int dividerColor;
    private int headerIconMargin;
    private int headerIconSize;
    private Function1<? super SomaAssetCardTitleStampIconVO, Unit> onStampClick;
    private List<SomaAssetCardTitleStampIconVO> stamps;
    private String subtitle;
    private boolean subtitleSingleLine;
    private int subtitleTextColor;
    private String title;
    private int titleMinLines;
    private int titleTextColor;
    private String value;
    private int valueTextColor;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i6;
        int i9 = (~(i7 | i8)) | i2;
        int i10 = i6 | i7;
        int i11 = (~(i6 | i2)) | (~(i7 | (~i2) | i8)) | (~(i2 | i));
        int i12 = i2 + i + i3 + (764943627 * i5) + (189947931 * i4);
        int i13 = i12 * i12;
        int i14 = ((i2 * (-973936384)) - 801505280) + ((-973936384) * i) + (1838296578 * i9) + (1228335359 * i10) + ((-1228335359) * i11) + (2092695552 * i3) + ((-1475084288) * i5) + ((-1479278592) * i4) + ((-626393088) * i13);
        int i15 = (i2 * 1860537600) + 224780607 + (i * 1860537600) + (i9 * 1034) + (i10 * AppToAppConstants.ERROR_AUTH_CODE_INVALID) + (i11 * 517) + (i3 * 1860538117) + (i5 * (-1861700041)) + (i4 * (-831392377)) + (i13 * 995229696);
        return i14 + ((i15 * i15) * 1053163520) != 1 ? IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaAssetCardTitleView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 77;
            FlutterError = i4 % 128;
            Object obj = null;
            if (i4 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i5 = 2 % 2;
            attributeSet = null;
        }
        i = (i3 & 4) != 0 ? R.attr.WakelockPlusApiCompanion : i;
        if ((i3 & 8) != 0) {
            int i6 = IsEnabledMessageCompanion + 91;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            i2 = R.style.WakelockPlusApiCompanion;
            int i8 = FlutterError + 35;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 2 % 2;
            }
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaAssetCardTitleView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaAssetCardTitleViewBinding somaAssetCardTitleViewBindingIsEnabledMessageCompanion = SomaAssetCardTitleViewBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaAssetCardTitleViewBindingIsEnabledMessageCompanion, "");
        this.ColorUtils = somaAssetCardTitleViewBindingIsEnabledMessageCompanion;
        this.title = "";
        this.subtitle = "";
        this.value = "";
        this.bodyStamps = CollectionsKt.emptyList();
        this.stamps = CollectionsKt.emptyList();
        IsEnabledMessageCompanion();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaControllerCompatTransportControlsApi21, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatTransportControlsApi29);
        setTitle(string == null ? this.title : string);
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatPlaybackInfo);
        if (string2 == null) {
            string2 = this.subtitle;
            int i3 = FlutterError + 27;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 2 % 2;
            }
        }
        setSubtitle(string2);
        String string3 = typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompat1);
        if (string3 == null) {
            string3 = this.value;
            int i5 = FlutterError + 11;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
        }
        setValue(string3);
        setTitleTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsApi23, this.titleTextColor));
        setSubtitleTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi29, this.subtitleTextColor));
        setValueTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompat, this.valueTextColor));
        setTitleMinLines(typedArrayObtainStyledAttributes.getInt(R.styleable.MediaControllerCompatTransportControlsBase, this.titleMinLines));
        setSubtitleSingleLine(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaControllerCompatMediaControllerImplBase, this.subtitleSingleLine));
        setDividerColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsApi24, this.dividerColor));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.title = str;
            this.ColorUtils.ToggleMessageCompanion.setText(str);
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            this.title = str;
            this.ColorUtils.ToggleMessageCompanion.setText(str);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setValue(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.value = str;
        SomaTextView somaTextView = this.ColorUtils.Messages_gKt;
        String str2 = str;
        if (str2.length() != 0) {
            somaTextView.setText(str2);
            Intrinsics.checkNotNull(somaTextView);
            ViewExtentionKt.FlutterError(somaTextView);
            return;
        }
        int i2 = FlutterError + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNull(somaTextView);
            ViewExtentionKt.IsEnabledMessageCompanion(somaTextView);
            throw null;
        }
        Intrinsics.checkNotNull(somaTextView);
        ViewExtentionKt.IsEnabledMessageCompanion(somaTextView);
        int i3 = FlutterError + 99;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    private static final void ColorUtilsCompanion(SomaAssetCardTitleView somaAssetCardTitleView, SomaAssetCardTitleStampIconVO somaAssetCardTitleStampIconVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaAssetCardTitleView, "");
        Intrinsics.checkNotNullParameter(somaAssetCardTitleStampIconVO, "");
        Function1<? super SomaAssetCardTitleStampIconVO, Unit> function1 = somaAssetCardTitleView.onStampClick;
        if (function1 != null) {
            int i4 = FlutterError + 57;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            function1.invoke(somaAssetCardTitleStampIconVO);
            int i6 = IsEnabledMessageCompanion + 111;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    private static final void FlutterError(SomaAssetCardTitleView somaAssetCardTitleView, SomaAssetCardTitleStampIconVO somaAssetCardTitleStampIconVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaAssetCardTitleView, "");
        Intrinsics.checkNotNullParameter(somaAssetCardTitleStampIconVO, "");
        Function1<? super SomaAssetCardTitleStampIconVO, Unit> function1 = somaAssetCardTitleView.onStampClick;
        if (function1 != null) {
            int i4 = IsEnabledMessageCompanion + 47;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            function1.invoke(somaAssetCardTitleStampIconVO);
            int i6 = FlutterError + 17;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        int i8 = IsEnabledMessageCompanion + 67;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
    }

    public final void setBodyStamps(List<SomaAssetCardTitleStampIconVO> list) {
        List<SomaAssetCardTitleStampIconVO> list2;
        int i = 2;
        int i2 = 2 % 2;
        int i3 = FlutterError + 77;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.bodyStamps = list;
        if (!list.isEmpty()) {
            int i5 = IsEnabledMessageCompanion + 25;
            int i6 = i5 % 128;
            FlutterError = i6;
            int i7 = i5 % 2;
            int i8 = i6 + 79;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            list2 = list;
        } else {
            list2 = null;
        }
        if (list2 == null) {
            LinearLayout linearLayout = this.ColorUtils.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "");
            ViewExtentionKt.IsEnabledMessageCompanion(linearLayout);
            return;
        }
        LinearLayout linearLayout2 = this.ColorUtils.ColorUtilsCompanion;
        linearLayout2.removeAllViews();
        Intrinsics.checkNotNull(linearLayout2);
        ViewExtentionKt.FlutterError(linearLayout2);
        Iterator<T> it = list2.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            int i11 = IsEnabledMessageCompanion + 53;
            FlutterError = i11 % 128;
            if (i11 % i != 0) {
                it.next();
                throw null;
            }
            Object next = it.next();
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final SomaAssetCardTitleStampIconVO somaAssetCardTitleStampIconVO = (SomaAssetCardTitleStampIconVO) next;
            boolean z = i10 == CollectionsKt.getLastIndex(list);
            SomaAssetCardStampDescriptionViewBinding somaAssetCardStampDescriptionViewBindingColorUtilsCompanion = ColorUtilsCompanion();
            somaAssetCardStampDescriptionViewBindingColorUtilsCompanion.IsEnabledMessage.setText(somaAssetCardTitleStampIconVO.getIconTitle());
            String iconRef = somaAssetCardTitleStampIconVO.getIconRef();
            if (!(!StringsKt.isBlank(iconRef))) {
                iconRef = null;
            }
            if (iconRef != null) {
                ImageView imageView = somaAssetCardStampDescriptionViewBindingColorUtilsCompanion.ColorUtils;
                Context context = linearLayout2.getContext();
                Context context2 = linearLayout2.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "");
                imageView.setImageDrawable(ContextCompat.getDrawable(context, ContextExtensionKt.IsEnabledMessageCompanion(context2, iconRef)));
            }
            String colorHex = somaAssetCardTitleStampIconVO.getColorHex();
            if (colorHex != null) {
                ImageView imageView2 = somaAssetCardStampDescriptionViewBindingColorUtilsCompanion.ColorUtils;
                Intrinsics.checkNotNullExpressionValue(imageView2, "");
                ImageViewExtensionsKt.IsEnabledMessage(imageView2, Color.parseColor(colorHex));
            }
            if (z) {
                LinearLayout linearLayoutFlutterError = somaAssetCardStampDescriptionViewBindingColorUtilsCompanion.FlutterError();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.setMargins(0, 0, this.headerIconMargin, 0);
                linearLayoutFlutterError.setLayoutParams(layoutParams);
            } else {
                LinearLayout linearLayoutFlutterError2 = somaAssetCardStampDescriptionViewBindingColorUtilsCompanion.FlutterError();
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams2.setMargins(0, 0, 48, 0);
                linearLayoutFlutterError2.setLayoutParams(layoutParams2);
            }
            somaAssetCardStampDescriptionViewBindingColorUtilsCompanion.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.soma.assetcard.components.SomaAssetCardTitleView$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i12 = 2 % 2;
                    int i13 = ColorUtils + 55;
                    FlutterError = i13 % 128;
                    if (i13 % 2 != 0) {
                        SomaAssetCardTitleView.FlutterError(2007806474, -2007806474, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), new Object[]{this.IsEnabledMessageCompanion, somaAssetCardTitleStampIconVO, view}, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
                    } else {
                        SomaAssetCardTitleView.FlutterError(2007806474, -2007806474, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), new Object[]{this.IsEnabledMessageCompanion, somaAssetCardTitleStampIconVO, view}, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                }
            });
            somaAssetCardStampDescriptionViewBindingColorUtilsCompanion.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.soma.assetcard.components.SomaAssetCardTitleView$$ExternalSyntheticLambda1
                private static int FlutterError = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i12 = 2 % 2;
                    int i13 = FlutterError + 73;
                    IsEnabledMessageCompanion = i13 % 128;
                    int i14 = i13 % 2;
                    SomaAssetCardTitleView somaAssetCardTitleView = this.ColorUtils;
                    if (i14 != 0) {
                        SomaAssetCardTitleView.ColorUtils(somaAssetCardTitleView, somaAssetCardTitleStampIconVO, view);
                    } else {
                        SomaAssetCardTitleView.ColorUtils(somaAssetCardTitleView, somaAssetCardTitleStampIconVO, view);
                        int i15 = 81 / 0;
                    }
                }
            });
            linearLayout2.addView(somaAssetCardStampDescriptionViewBindingColorUtilsCompanion.FlutterError());
            i10++;
            i = 2;
        }
    }

    private static final void IsEnabledMessageCompanion(SomaAssetCardTitleView somaAssetCardTitleView, SomaAssetCardTitleStampIconVO somaAssetCardTitleStampIconVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaAssetCardTitleView, "");
            Intrinsics.checkNotNullParameter(somaAssetCardTitleStampIconVO, "");
            Function1<? super SomaAssetCardTitleStampIconVO, Unit> function1 = somaAssetCardTitleView.onStampClick;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(somaAssetCardTitleView, "");
        Intrinsics.checkNotNullParameter(somaAssetCardTitleStampIconVO, "");
        Function1<? super SomaAssetCardTitleStampIconVO, Unit> function12 = somaAssetCardTitleView.onStampClick;
        if (function12 != null) {
            function12.invoke(somaAssetCardTitleStampIconVO);
        }
        int i3 = IsEnabledMessageCompanion + 25;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 84 / 0;
        }
    }

    public final void setStamps(List<SomaAssetCardTitleStampIconVO> list) {
        List<SomaAssetCardTitleStampIconVO> list2;
        boolean z;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.stamps = list;
        if (!list.isEmpty()) {
            int i2 = IsEnabledMessageCompanion + 43;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 27;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            list2 = list;
        } else {
            list2 = null;
        }
        if (list2 != null) {
            int i7 = IsEnabledMessageCompanion + 115;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            LinearLayout linearLayout = this.ColorUtils.FlutterError;
            linearLayout.removeAllViews();
            Intrinsics.checkNotNull(linearLayout);
            ViewExtentionKt.FlutterError(linearLayout);
            int i9 = 0;
            for (Object obj : list2) {
                int i10 = IsEnabledMessageCompanion + 75;
                FlutterError = i10 % 128;
                int i11 = i10 % 2;
                if (i9 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final SomaAssetCardTitleStampIconVO somaAssetCardTitleStampIconVO = (SomaAssetCardTitleStampIconVO) obj;
                if (i9 == CollectionsKt.getLastIndex(list)) {
                    int i12 = FlutterError + 125;
                    IsEnabledMessageCompanion = i12 % 128;
                    int i13 = i12 % 2;
                    z = true;
                } else {
                    z = false;
                }
                String iconRef = somaAssetCardTitleStampIconVO.getIconRef();
                String colorHex = somaAssetCardTitleStampIconVO.getColorHex();
                String contentDescription = somaAssetCardTitleStampIconVO.getContentDescription();
                Context context = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                ImageView imageViewColorUtils = ColorUtils(iconRef, colorHex, z, contentDescription, context);
                imageViewColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.soma.assetcard.components.SomaAssetCardTitleView$$ExternalSyntheticLambda2
                    private static int ColorUtils = 1;
                    private static int IsEnabledMessageCompanion;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i14 = 2 % 2;
                        int i15 = ColorUtils + 103;
                        IsEnabledMessageCompanion = i15 % 128;
                        int i16 = i15 % 2;
                        SomaAssetCardTitleView somaAssetCardTitleView = this.ColorUtilsCompanion;
                        if (i16 == 0) {
                            SomaAssetCardTitleView.IsEnabledMessage(somaAssetCardTitleView, somaAssetCardTitleStampIconVO, view);
                        } else {
                            SomaAssetCardTitleView.IsEnabledMessage(somaAssetCardTitleView, somaAssetCardTitleStampIconVO, view);
                            int i17 = 92 / 0;
                        }
                    }
                });
                linearLayout.addView(imageViewColorUtils);
                i9++;
            }
        } else {
            LinearLayout linearLayout2 = this.ColorUtils.FlutterError;
            Intrinsics.checkNotNullExpressionValue(linearLayout2, "");
            ViewExtentionKt.IsEnabledMessageCompanion(linearLayout2);
        }
        int i14 = IsEnabledMessageCompanion + 109;
        FlutterError = i14 % 128;
        if (i14 % 2 != 0) {
            int i15 = 19 / 0;
        }
    }

    private final SomaAssetCardStampDescriptionViewBinding ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            SomaAssetCardStampDescriptionViewBinding somaAssetCardStampDescriptionViewBindingColorUtils = SomaAssetCardStampDescriptionViewBinding.ColorUtils(LayoutInflater.from(getContext()), this);
            Intrinsics.checkNotNullExpressionValue(somaAssetCardStampDescriptionViewBindingColorUtils, "");
            return somaAssetCardStampDescriptionViewBindingColorUtils;
        }
        Intrinsics.checkNotNullExpressionValue(SomaAssetCardStampDescriptionViewBinding.ColorUtils(LayoutInflater.from(getContext()), this), "");
        throw null;
    }

    private final ImageView ColorUtils(String p0, String p1, boolean p2, String p3, Context p4) {
        int i = 2 % 2;
        ImageView imageView = new ImageView(p4);
        int i2 = this.headerIconSize;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i2);
        layoutParams.weight = 1.0f;
        if (!p2) {
            layoutParams.setMargins(0, 0, this.headerIconMargin, 0);
        }
        imageView.setLayoutParams(layoutParams);
        Object obj = null;
        if (p0 != null) {
            if (!(true ^ StringsKt.isBlank(p0))) {
                int i3 = IsEnabledMessageCompanion + 51;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                p0 = null;
            }
            if (p0 != null) {
                imageView.setImageDrawable(ContextCompat.getDrawable(p4, ContextExtensionKt.IsEnabledMessageCompanion(p4, p0)));
            }
        }
        if (p1 != null) {
            ImageViewExtensionsKt.IsEnabledMessage(imageView, Color.parseColor(p1));
        }
        ImageView imageView2 = imageView;
        if (p3 == null) {
            int i5 = IsEnabledMessageCompanion + 95;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            p3 = "";
        }
        IsEnabledMessage(imageView2, p3);
        return imageView;
    }

    public final void setTitleTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 103;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            this.titleTextColor = i;
            this.ColorUtils.ToggleMessageCompanion.setTextColor(i);
        } else {
            this.titleTextColor = i;
            this.ColorUtils.ToggleMessageCompanion.setTextColor(i);
            int i4 = 93 / 0;
        }
    }

    public final void setSubtitleTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 67;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            this.subtitleTextColor = i;
            this.ColorUtils.IsEnabledMessage.setTextColor(i);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.subtitleTextColor = i;
        this.ColorUtils.IsEnabledMessage.setTextColor(i);
        int i4 = IsEnabledMessageCompanion + 125;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setValueTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 5;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.valueTextColor = i;
        this.ColorUtils.Messages_gKt.setTextColor(i);
        int i5 = IsEnabledMessageCompanion + 15;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setSubtitleSingleLine(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.subtitleSingleLine = z;
        SomaTextView somaTextView = this.ColorUtils.IsEnabledMessage;
        if (!z) {
            somaTextView.setSingleLine(false);
            return;
        }
        somaTextView.setSingleLine();
        int i4 = FlutterError + 31;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setTitleMinLines(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 13;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            this.titleMinLines = i;
            throw null;
        }
        this.titleMinLines = i;
        if (i > 0) {
            int i5 = i3 + 87;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            this.ColorUtils.ToggleMessageCompanion.setMinLines(i);
        }
    }

    public final void setDividerColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 3;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            this.dividerColor = i;
            this.ColorUtils.ColorUtils.setBackgroundColor(i);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.dividerColor = i;
        this.ColorUtils.ColorUtils.setBackgroundColor(i);
        int i4 = FlutterError + 109;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 74 / 0;
        }
    }

    private static void IsEnabledMessage(View p0, String p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        p0.setImportantForAccessibility(1);
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(p0, false, false, p1, 3);
        int i4 = IsEnabledMessageCompanion + 61;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/SomaAssetCardTitleView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setSubtitle(String str) {
        int i;
        int i2 = 2 % 2;
        int i3 = FlutterError + 89;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.subtitle = str;
        String str2 = str;
        this.ColorUtils.IsEnabledMessage.setText(str2);
        SomaTextView somaTextView = this.ColorUtils.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        SomaTextView somaTextView2 = somaTextView;
        if (StringsKt.isBlank(str2)) {
            i = 8;
        } else {
            int i5 = FlutterError;
            int i6 = i5 + 59;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = i5 + 55;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            i = 0;
        }
        somaTextView2.setVisibility(i);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SomaAssetCardTitleView somaAssetCardTitleView = (SomaAssetCardTitleView) objArr[0];
        SomaAssetCardTitleStampIconVO somaAssetCardTitleStampIconVO = (SomaAssetCardTitleStampIconVO) objArr[1];
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                FlutterError(somaAssetCardTitleView, somaAssetCardTitleStampIconVO);
                Callback.onClick_exit();
                return null;
            }
            FlutterError(somaAssetCardTitleView, somaAssetCardTitleStampIconVO);
            Callback.onClick_exit();
            int i4 = 79 / 0;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SomaAssetCardTitleView somaAssetCardTitleView = (SomaAssetCardTitleView) objArr[0];
        SomaAssetCardTitleStampIconVO somaAssetCardTitleStampIconVO = (SomaAssetCardTitleStampIconVO) objArr[1];
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(somaAssetCardTitleView, somaAssetCardTitleStampIconVO, view);
        if (i3 == 0) {
            return null;
        }
        throw null;
    }

    public final void setOnStampClick(Function1<? super SomaAssetCardTitleStampIconVO, Unit> function1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 91;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        this.onStampClick = function1;
        if (i4 != 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 43;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setHeaderIconSize(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 85;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        this.headerIconSize = i;
        int i6 = i4 + 47;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setHeaderIconMargin(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 97;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        this.headerIconMargin = i;
        int i6 = i3 + 39;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
    }

    public final int getValueTextColor() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 101;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.valueTextColor;
        int i6 = i2 + 93;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 47;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getTitleTextColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.titleTextColor;
        }
        throw null;
    }

    public final int getTitleMinLines() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 85;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.titleMinLines;
        int i6 = i2 + 39;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 37;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getSubtitleTextColor() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.subtitleTextColor;
        int i5 = i2 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 63 / 0;
        }
        return i4;
    }

    public final boolean getSubtitleSingleLine() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 13;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.subtitleSingleLine;
        int i5 = i2 + 85;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 48 / 0;
        }
        return z;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 41;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.subtitle;
        int i5 = i2 + 21;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final List<SomaAssetCardTitleStampIconVO> getStamps() {
        List<SomaAssetCardTitleStampIconVO> list;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            list = this.stamps;
            int i4 = 36 / 0;
        } else {
            list = this.stamps;
        }
        int i5 = i2 + 33;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 38 / 0;
        }
        return list;
    }

    public final Function1<SomaAssetCardTitleStampIconVO, Unit> getOnStampClick() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 85;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Function1 function1 = this.onStampClick;
        int i4 = i2 + 9;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return function1;
    }

    public final int getHeaderIconSize() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.headerIconSize;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getHeaderIconMargin() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 19;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.headerIconMargin;
        int i6 = i2 + 75;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getDividerColor() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 19;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            i = this.dividerColor;
            int i5 = 45 / 0;
        } else {
            i = this.dividerColor;
        }
        int i6 = i3 + 121;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            return i;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<SomaAssetCardTitleStampIconVO> getBodyStamps() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<SomaAssetCardTitleStampIconVO> list = this.bodyStamps;
        int i5 = i3 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ void WakelockPlusApiCompanion(SomaAssetCardTitleView somaAssetCardTitleView, SomaAssetCardTitleStampIconVO somaAssetCardTitleStampIconVO, View view) {
        int iIsEnabledMessage = Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage();
        FlutterError(1002947556, -1002947555, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), new Object[]{somaAssetCardTitleView, somaAssetCardTitleStampIconVO, view}, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), iIsEnabledMessage);
    }

    private static /* synthetic */ void ColorUtilsCompanion(SomaAssetCardTitleView somaAssetCardTitleView, SomaAssetCardTitleStampIconVO somaAssetCardTitleStampIconVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(somaAssetCardTitleView, somaAssetCardTitleStampIconVO);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 107;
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

    private static /* synthetic */ void IsEnabledMessageCompanion(SomaAssetCardTitleView somaAssetCardTitleView, SomaAssetCardTitleStampIconVO somaAssetCardTitleStampIconVO, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtilsCompanion(somaAssetCardTitleView, somaAssetCardTitleStampIconVO);
                return;
            }
            ColorUtilsCompanion(somaAssetCardTitleView, somaAssetCardTitleStampIconVO);
            Callback.onClick_exit();
            Object obj = null;
            obj.hashCode();
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetCardTitleView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetCardTitleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetCardTitleView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = IsEnabledMessage + 107;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void IsEnabledMessage(SomaAssetCardTitleView somaAssetCardTitleView, SomaAssetCardTitleStampIconVO somaAssetCardTitleStampIconVO, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(somaAssetCardTitleView, somaAssetCardTitleStampIconVO, view);
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 43;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtils(SomaAssetCardTitleView somaAssetCardTitleView, SomaAssetCardTitleStampIconVO somaAssetCardTitleStampIconVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        FlutterError = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[3];
        if (i2 % 2 != 0) {
            objArr[0] = somaAssetCardTitleView;
            objArr[1] = somaAssetCardTitleStampIconVO;
            objArr[2] = view;
            int iIsEnabledMessage = Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage();
            FlutterError(1002947556, -1002947555, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), objArr, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), iIsEnabledMessage);
            throw null;
        }
        objArr[0] = somaAssetCardTitleView;
        objArr[1] = somaAssetCardTitleStampIconVO;
        objArr[2] = view;
        int iIsEnabledMessage2 = Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage();
        FlutterError(1002947556, -1002947555, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), objArr, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), iIsEnabledMessage2);
        int i3 = IsEnabledMessageCompanion + 21;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(SomaAssetCardTitleView somaAssetCardTitleView, SomaAssetCardTitleStampIconVO somaAssetCardTitleStampIconVO, View view) {
        int iIsEnabledMessage = Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage();
        FlutterError(2007806474, -2007806474, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), new Object[]{somaAssetCardTitleView, somaAssetCardTitleStampIconVO, view}, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), iIsEnabledMessage);
    }
}
