package br.com.xpinc.mobile.soma.cards;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.cardview.widget.CardView;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBinding;
import br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardSkeletonBinding;
import br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardBodyContent;
import br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardHeaderContent;
import br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardHeaderView;
import br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardIconContent;
import br.com.xpinc.mobile.soma.cards.xpcard.SomaXPIconView;
import br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtonContent;
import br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.BinarySearchSeeker;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.qualtrics.digital.SamplingUtil;
import com.xpinc.soma.tooltip.TooltipTextEncoding;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u0000 \u008b\u00012\u00020\u00012\u00020\u0002:\u0002\u008b\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000fJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\r\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u001dJ\u001d\u0010 \u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0019¢\u0006\u0004\b \u0010!J\u001d\u0010 \u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007¢\u0006\u0004\b \u0010\"J\r\u0010#\u001a\u00020\f¢\u0006\u0004\b#\u0010\u000fJ\r\u0010$\u001a\u00020\f¢\u0006\u0004\b$\u0010\u000fJ\u0015\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u0007¢\u0006\u0004\b&\u0010\u001dJ\u0015\u0010'\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u0007¢\u0006\u0004\b'\u0010\u001dJ\u0015\u0010*\u001a\u00020\f2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u001f\u0010\r\u001a\u00020\f2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,H\u0002¢\u0006\u0004\b\r\u0010.J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020/H\u0002¢\u0006\u0004\b\r\u00100J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u000201H\u0002¢\u0006\u0004\b\r\u00102J\u001f\u0010\u0016\u001a\u00020\f2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,H\u0002¢\u0006\u0004\b\u0016\u0010.J\u001d\u0010\u0015\u001a\u00020\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002030,H\u0002¢\u0006\u0004\b\u0015\u0010.J\u001d\u0010\u0016\u001a\u00020\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\f04H\u0002¢\u0006\u0004\b\u0016\u00105R\u0014\u0010\u0016\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u00106R\u0014\u0010\u0015\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u00106R5\u00109\u001a\u0015\u0012\t\u0012\u00070\u0019¢\u0006\u0002\b8\u0012\u0004\u0012\u00020\f\u0018\u0001078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R5\u0010?\u001a\u0015\u0012\t\u0012\u00070\u0019¢\u0006\u0002\b8\u0012\u0004\u0012\u00020\f\u0018\u0001078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010:\u001a\u0004\b@\u0010<\"\u0004\bA\u0010>R*\u0010B\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u0001048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u00105RM\u0010H\u001a-\u0012\t\u0012\u00070\u0019¢\u0006\u0002\b8\u0012\u000b\u0012\t\u0018\u00010\u0019¢\u0006\u0002\b8\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b8\u0012\u0004\u0012\u00020\f\u0018\u00010G8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0016\u0010\r\u001a\u00020N8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010O\u001a\u00020Q8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0016\u0010RR*\u0010U\u001a\u00020S2\u0006\u0010T\u001a\u00020S8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010\\\u001a\u00020[8\u0017@\u0017X\u0097.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010b\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bb\u00106\u001a\u0004\bc\u0010d\"\u0004\be\u0010\u001dR*\u0010f\u001a\u00020\u00072\u0006\u0010T\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bf\u00106\u001a\u0004\bg\u0010d\"\u0004\bh\u0010\u001dR*\u0010i\u001a\u00020\u00072\u0006\u0010T\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bi\u00106\u001a\u0004\bj\u0010d\"\u0004\bk\u0010\u001dR*\u0010l\u001a\u00020\u00072\u0006\u0010T\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bl\u00106\u001a\u0004\bm\u0010d\"\u0004\bn\u0010\u001dR*\u0010o\u001a\u00020\u00072\u0006\u0010T\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bo\u00106\u001a\u0004\bp\u0010d\"\u0004\bq\u0010\u001dR.\u0010r\u001a\u0004\u0018\u00010\u00192\b\u0010T\u001a\u0004\u0018\u00010\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010\u001cR*\u0010w\u001a\u00020\u00072\u0006\u0010T\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bw\u00106\u001a\u0004\bx\u0010d\"\u0004\by\u0010\u001dR.\u0010z\u001a\u0004\u0018\u00010\u00192\b\u0010T\u001a\u0004\u0018\u00010\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bz\u0010s\u001a\u0004\b{\u0010u\"\u0004\b|\u0010\u001cR.\u0010~\u001a\u00020}2\u0006\u0010T\u001a\u00020}8\u0007@GX\u0087\u000e¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R2\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00192\b\u0010T\u001a\u0004\u0018\u00010\u00198\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010s\u001a\u0005\b\u0085\u0001\u0010u\"\u0005\b\u0086\u0001\u0010\u001cR2\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00192\b\u0010T\u001a\u0004\u0018\u00010\u00198\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010s\u001a\u0005\b\u0088\u0001\u0010u\"\u0005\b\u0089\u0001\u0010\u001cR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0014\u0010\u008a\u0001"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/SomaXpCard;", "Landroidx/cardview/widget/CardView;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtilsCompanion", "(Landroid/util/AttributeSet;)V", "()V", "Lbr/com/xpinc/mobile/soma/cards/SomaXpCardContent;", "cardContent", "setCardXpData", "(Lbr/com/xpinc/mobile/soma/cards/SomaXpCardContent;)V", "IsEnabledMessage", "ColorUtils", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardHeaderContent;", "(Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardHeaderContent;)V", "", "icon", "setHeaderActionIcon", "(Ljava/lang/String;)V", "(I)V", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "idle", "setHeaderActionIcons", "(Ljava/lang/String;Ljava/lang/String;)V", "(II)V", "setHeaderActionIconIdle", "setHeaderActionIconActive", "position", "setHeaderActiveActionByPosition", "setHeaderIdleActionByPosition", "Lcom/xpinc/soma/tooltip/TooltipTextEncoding;", "encoding", "setTooltipTextEncoding", "(Lcom/xpinc/soma/tooltip/TooltipTextEncoding;)V", "", "Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardIconContent;", "(Ljava/util/List;)V", "Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardBodyContent;", "(Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardBodyContent;)V", "Lbr/com/xpinc/mobile/soma/cards/SomaXpCardFooterContent;", "(Lbr/com/xpinc/mobile/soma/cards/SomaXpCardFooterContent;)V", "Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXpCardButtonContent;", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)V", "I", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "cardClickAction", "Lkotlin/jvm/functions/Function1;", "getCardClickAction", "()Lkotlin/jvm/functions/Function1;", "setCardClickAction", "(Lkotlin/jvm/functions/Function1;)V", "buttonClickAction", "getButtonClickAction", "setButtonClickAction", "headerIconAction", "Lkotlin/jvm/functions/Function0;", "getHeaderIconAction", "()Lkotlin/jvm/functions/Function0;", "setHeaderIconAction", "Lkotlin/Function3;", "onActionsClicked", "Lkotlin/jvm/functions/Function3;", "getOnActionsClicked", "()Lkotlin/jvm/functions/Function3;", "setOnActionsClicked", "(Lkotlin/jvm/functions/Function3;)V", "Lbr/com/xpinc/mobile/soma/cards/databinding/SomaXpCardBinding;", "FlutterError", "Lbr/com/xpinc/mobile/soma/cards/databinding/SomaXpCardBinding;", "Lbr/com/xpinc/mobile/soma/cards/databinding/SomaXpCardSkeletonBinding;", "Lbr/com/xpinc/mobile/soma/cards/databinding/SomaXpCardSkeletonBinding;", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "xpCardBackgroundColor", "getXpCardBackgroundColor", "()I", "setXpCardBackgroundColor", "cardTextPrimaryColor", "getCardTextPrimaryColor", "setCardTextPrimaryColor", "cardTextSecondaryColor", "getCardTextSecondaryColor", "setCardTextSecondaryColor", "headerSeparatorColor", "getHeaderSeparatorColor", "setHeaderSeparatorColor", "headerSeparatorSize", "getHeaderSeparatorSize", "setHeaderSeparatorSize", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "setTitleMinLines", "getSetTitleMinLines", "setSetTitleMinLines", "subtitle", "getSubtitle", "setSubtitle", "", "setSingleLine", "Z", "getSetSingleLine", "()Z", "setSetSingleLine", "(Z)V", "headerValue", "getHeaderValue", "setHeaderValue", "footerText", "getFooterText", "setFooterText", "Lbr/com/xpinc/mobile/soma/cards/SomaXpCardContent;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpCard extends CardView implements StateComponent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private SomaXpCardBinding ColorUtilsCompanion;
    private SomaXpCardContent IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private SomaXpCardSkeletonBinding FlutterError;
    private Function1<? super String, Unit> buttonClickAction;
    private Function1<? super String, Unit> cardClickAction;
    private int cardTextPrimaryColor;
    private int cardTextSecondaryColor;
    private StateComponent.State currentState;
    public View currentView;
    private String footerText;
    private Function0<Unit> headerIconAction;
    private int headerSeparatorColor;
    private int headerSeparatorSize;
    private String headerValue;
    private Function3<? super String, ? super String, ? super Integer, Unit> onActionsClicked;
    private boolean setSingleLine;
    private int setTitleMinLines;
    private String subtitle;
    private String title;
    private int xpCardBackgroundColor;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i5;
        int i8 = ~i3;
        int i9 = ~i4;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = ~(i8 | i5 | i4);
        int i12 = (~(i4 | i5)) | (~(i7 | i9)) | i8;
        int i13 = i3 + i5 + i + (62936680 * i2) + ((-2032430997) * i6);
        int i14 = i13 * i13;
        int i15 = ((-476632153) * i3) + 797966336 + (1756943451 * i5) + (i10 * (-1030695846)) + ((-1030695846) * i11) + (1030695846 * i12) + ((-1507328000) * i) + ((-264241152) * i2) + ((-222822400) * i6) + (2040594432 * i14);
        int i16 = ((i3 * 1175661207) - 43826732) + (i5 * 1175659659) + (i10 * (-774)) + (i11 * (-774)) + (i12 * 774) + (i * 1175660433) + (i2 * 1188219112) + (i6 * (-816965221)) + (i14 * 1798373376);
        switch (i15 + (i16 * i16 * 914292736)) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return IsEnabledMessage(objArr);
            case 4:
                return ColorUtils(objArr);
            case 5:
                return WakelockPlusApi(objArr);
            case 6:
                return Messages_gKt(objArr);
            case 7:
                return WakelockPlusApiCompanion(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpCard(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = WakelockPlusApiCompanion;
            int i5 = i4 + 47;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 93;
            ToggleMessage = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            attributeSet = null;
        }
        i = (i3 & 4) != 0 ? R.attr.ColorUtilsCompanion : i;
        if ((i3 & 8) != 0) {
            int i10 = WakelockPlusApiCompanion + 55;
            ToggleMessage = i10 % 128;
            if (i10 % 2 != 0) {
                i2 = R.style.ColorUtils;
                int i11 = 54 / 0;
            } else {
                i2 = R.style.ColorUtils;
            }
            int i12 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpCard(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = i;
        this.ColorUtils = i2;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        this.cardTextPrimaryColor = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.WakelockPlusApiCodec);
        this.cardTextSecondaryColor = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ArtificialStackFrames);
        this.headerSeparatorColor = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.WakelockPlusApiCompanionExternalSyntheticLambda1);
        this.headerSeparatorSize = (int) ContextExtensionKt.ColorUtils(context, R.attr.WakelockPlusApiCompanioncodec2);
        IsEnabledMessage(br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), 2078395072, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), -2078395072, new Object[]{this, attributeSet}, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage());
        setCurrentState(StateComponent.State.WakelockPlusApi);
    }

    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 87;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            ColorUtilsCompanion();
            throw null;
        }
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        ColorUtilsCompanion();
        int i3 = ToggleMessage + 57;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        View view = this.currentView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i2 = ToggleMessage;
        int i3 = i2 + 101;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 57 / 0;
        }
        int i5 = i2 + 37;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return view;
    }

    public final void setCardTextPrimaryColor(final int i) {
        int i2 = 2 % 2;
        this.cardTextPrimaryColor = i;
        IsEnabledMessageCompanion(new Function0() { // from class: br.com.xpinc.mobile.soma.cards.SomaXpCard$$ExternalSyntheticLambda9
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = FlutterError + 87;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                SomaXpCard somaXpCard = this.ColorUtils;
                if (i5 != 0) {
                    return SomaXpCard.IsEnabledMessageCompanion(somaXpCard, i);
                }
                int i6 = 93 / 0;
                return SomaXpCard.IsEnabledMessageCompanion(somaXpCard, i);
            }
        });
        int i3 = WakelockPlusApiCompanion + 23;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtils(br.com.xpinc.mobile.soma.cards.SomaXpCard r5, int r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cards.SomaXpCard.WakelockPlusApiCompanion
            int r1 = r1 + 21
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cards.SomaXpCard.ToggleMessage = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 == 0) goto L1d
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBinding r1 = r5.ColorUtilsCompanion
            r4 = 56
            int r4 = r4 / 0
            if (r1 != 0) goto L28
            goto L24
        L1d:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBinding r1 = r5.ColorUtilsCompanion
            if (r1 != 0) goto L28
        L24:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r1 = r2
        L28:
            com.xpinc.soma.typography.SomaTextView r1 = r1.ToggleMessageCompanion
            r1.setTextColor(r6)
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBinding r5 = r5.ColorUtilsCompanion
            if (r5 != 0) goto L47
            int r5 = br.com.xpinc.mobile.soma.cards.SomaXpCard.WakelockPlusApiCompanion
            int r5 = r5 + 81
            int r1 = r5 % 128
            br.com.xpinc.mobile.soma.cards.SomaXpCard.ToggleMessage = r1
            int r5 = r5 % r0
            if (r5 != 0) goto L40
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            goto L48
        L40:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r2.hashCode()
            throw r2
        L47:
            r2 = r5
        L48:
            com.xpinc.soma.typography.SomaTextView r5 = r2.WakelockPlusApiCompanion
            r5.setTextColor(r6)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cards.SomaXpCard.ColorUtils(br.com.xpinc.mobile.soma.cards.SomaXpCard, int):kotlin.Unit");
    }

    public final void setCardTextSecondaryColor(final int i) {
        int i2 = 2 % 2;
        this.cardTextSecondaryColor = i;
        IsEnabledMessageCompanion(new Function0() { // from class: br.com.xpinc.mobile.soma.cards.SomaXpCard$$ExternalSyntheticLambda8
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unitIsEnabledMessage;
                int i3 = 2 % 2;
                int i4 = FlutterError + 33;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    unitIsEnabledMessage = SomaXpCard.IsEnabledMessage(this.ColorUtils, i);
                    int i5 = 92 / 0;
                } else {
                    unitIsEnabledMessage = SomaXpCard.IsEnabledMessage(this.ColorUtils, i);
                }
                int i6 = FlutterError + 69;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return unitIsEnabledMessage;
            }
        });
        int i3 = WakelockPlusApiCompanion + 57;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit WakelockPlusApi(SomaXpCard somaXpCard, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCard, "");
        SomaXpCardBinding somaXpCardBinding = somaXpCard.ColorUtilsCompanion;
        SomaXpCardBinding somaXpCardBinding2 = null;
        if (somaXpCardBinding == null) {
            int i3 = WakelockPlusApiCompanion + 119;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaXpCardBinding = null;
        }
        somaXpCardBinding.IsEnabledMessageCompanion.setTextColor(i);
        SomaXpCardBinding somaXpCardBinding3 = somaXpCard.ColorUtilsCompanion;
        if (somaXpCardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i5 = WakelockPlusApiCompanion + 99;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
        } else {
            somaXpCardBinding2 = somaXpCardBinding3;
        }
        somaXpCardBinding2.Messages_gKt.setTextColor(i);
        return Unit.INSTANCE;
    }

    public final void setHeaderSeparatorColor(final int i) {
        int i2 = 2 % 2;
        this.headerSeparatorColor = i;
        IsEnabledMessageCompanion(new Function0() { // from class: br.com.xpinc.mobile.soma.cards.SomaXpCard$$ExternalSyntheticLambda13
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = FlutterError + 25;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                Unit unitColorUtilsCompanion = SomaXpCard.ColorUtilsCompanion(this.ColorUtilsCompanion, i);
                int i6 = IsEnabledMessage + 101;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return unitColorUtilsCompanion;
            }
        });
        int i3 = WakelockPlusApiCompanion + 113;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 78 / 0;
        }
    }

    private static final Unit ToggleMessage(SomaXpCard somaXpCard, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCard, "");
        SomaXpCardBinding somaXpCardBinding = somaXpCard.ColorUtilsCompanion;
        Object obj = null;
        if (somaXpCardBinding == null) {
            int i3 = WakelockPlusApiCompanion + 55;
            ToggleMessage = i3 % 128;
            if (i3 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i4 = 1 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            somaXpCardBinding = null;
        }
        somaXpCardBinding.ToggleMessage.setBackgroundColor(i);
        Unit unit = Unit.INSTANCE;
        int i5 = ToggleMessage + 57;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    public final void setHeaderSeparatorSize(final int i) {
        int i2 = 2 % 2;
        this.headerSeparatorSize = i;
        IsEnabledMessageCompanion(new Function0() { // from class: br.com.xpinc.mobile.soma.cards.SomaXpCard$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 113;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                Unit unitFlutterError = SomaXpCard.FlutterError(this.FlutterError, i);
                int i6 = ColorUtilsCompanion + 89;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return unitFlutterError;
            }
        });
        int i3 = WakelockPlusApiCompanion + 31;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        this.title = str;
        IsEnabledMessageCompanion(new Function0() { // from class: br.com.xpinc.mobile.soma.cards.SomaXpCard$$ExternalSyntheticLambda12
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 99;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    SomaXpCard.ColorUtilsCompanion(this.ColorUtilsCompanion);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Unit unitColorUtilsCompanion = SomaXpCard.ColorUtilsCompanion(this.ColorUtilsCompanion);
                int i4 = ColorUtils + 109;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtilsCompanion;
            }
        });
        int i2 = WakelockPlusApiCompanion + 47;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApi(SomaXpCard somaXpCard) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 45;
        ToggleMessage = i2 % 128;
        SomaXpCardBinding somaXpCardBinding = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaXpCard, "");
            SomaXpCardBinding somaXpCardBinding2 = somaXpCard.ColorUtilsCompanion;
            somaXpCardBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(somaXpCard, "");
        SomaXpCardBinding somaXpCardBinding3 = somaXpCard.ColorUtilsCompanion;
        if (somaXpCardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = WakelockPlusApiCompanion + 15;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
        } else {
            somaXpCardBinding = somaXpCardBinding3;
        }
        somaXpCardBinding.ToggleMessageCompanion.setText(somaXpCard.title);
        Unit unit = Unit.INSTANCE;
        int i5 = WakelockPlusApiCompanion + 79;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 23 / 0;
        }
        return unit;
    }

    public final void setSetTitleMinLines(final int i) {
        int i2 = 2 % 2;
        this.setTitleMinLines = i;
        IsEnabledMessageCompanion(new Function0() { // from class: br.com.xpinc.mobile.soma.cards.SomaXpCard$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 23;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                int i6 = i;
                if (i5 == 0) {
                    return SomaXpCard.ColorUtilsCompanion(i6, this);
                }
                SomaXpCard.ColorUtilsCompanion(i6, this);
                throw null;
            }
        });
        int i3 = ToggleMessage + 107;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit IsEnabledMessage(int i, SomaXpCard somaXpCard) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCard, "");
        if (i > 0) {
            int i3 = WakelockPlusApiCompanion + 39;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            SomaXpCardBinding somaXpCardBinding = somaXpCard.ColorUtilsCompanion;
            if (somaXpCardBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i5 = WakelockPlusApiCompanion + 11;
                ToggleMessage = i5 % 128;
                int i6 = i5 % 2;
                somaXpCardBinding = null;
            }
            somaXpCardBinding.ToggleMessageCompanion.setMinLines(i);
        }
        return Unit.INSTANCE;
    }

    public final void setSubtitle(String str) {
        int i = 2 % 2;
        this.subtitle = str;
        IsEnabledMessageCompanion(new Function0() { // from class: br.com.xpinc.mobile.soma.cards.SomaXpCard$$ExternalSyntheticLambda10
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 97;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) SomaXpCard.IsEnabledMessage(br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), -775842841, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), 775842842, new Object[]{this.ColorUtilsCompanion}, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage());
                int i5 = IsEnabledMessage + 117;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit;
                }
                throw null;
            }
        });
        int i2 = WakelockPlusApiCompanion + 111;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit Messages_gKt(SomaXpCard somaXpCard) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCard, "");
        SomaXpCardBinding somaXpCardBinding = somaXpCard.ColorUtilsCompanion;
        int i2 = 0;
        SomaXpCardBinding somaXpCardBinding2 = null;
        if (somaXpCardBinding == null) {
            int i3 = WakelockPlusApiCompanion + 119;
            ToggleMessage = i3 % 128;
            if (i3 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i4 = 11 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            somaXpCardBinding = null;
        }
        somaXpCardBinding.Messages_gKt.setText(somaXpCard.subtitle);
        SomaXpCardBinding somaXpCardBinding3 = somaXpCard.ColorUtilsCompanion;
        if (somaXpCardBinding3 == null) {
            int i5 = ToggleMessage + 9;
            WakelockPlusApiCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaXpCardBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            somaXpCardBinding2 = somaXpCardBinding3;
        }
        SomaTextView somaTextView = somaXpCardBinding2.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        SomaTextView somaTextView2 = somaTextView;
        String str = somaXpCard.subtitle;
        if (!(!(str == null || StringsKt.isBlank(str)))) {
            int i6 = WakelockPlusApiCompanion + 49;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
            i2 = 8;
        }
        somaTextView2.setVisibility(i2);
        return Unit.INSTANCE;
    }

    public final void setSetSingleLine(final boolean z) {
        int i = 2 % 2;
        this.setSingleLine = z;
        IsEnabledMessageCompanion(new Function0() { // from class: br.com.xpinc.mobile.soma.cards.SomaXpCard$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 109;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = SomaXpCard.ColorUtilsCompanion(z, this);
                int i5 = ColorUtilsCompanion + 115;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        });
        int i2 = WakelockPlusApiCompanion + 119;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(boolean z, SomaXpCard somaXpCard) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCard, "");
        SomaXpCardBinding somaXpCardBinding = null;
        if (!z) {
            SomaXpCardBinding somaXpCardBinding2 = somaXpCard.ColorUtilsCompanion;
            if (somaXpCardBinding2 == null) {
                int i2 = WakelockPlusApiCompanion + 33;
                ToggleMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i3 = 87 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
            } else {
                somaXpCardBinding = somaXpCardBinding2;
            }
            somaXpCardBinding.Messages_gKt.setSingleLine(false);
        } else {
            SomaXpCardBinding somaXpCardBinding3 = somaXpCard.ColorUtilsCompanion;
            if (somaXpCardBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaXpCardBinding3 = null;
            }
            somaXpCardBinding3.Messages_gKt.setSingleLine();
            SomaXpCardBinding somaXpCardBinding4 = somaXpCard.ColorUtilsCompanion;
            if (somaXpCardBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                somaXpCardBinding = somaXpCardBinding4;
            }
            somaXpCardBinding.Messages_gKt.setEllipsize(TextUtils.TruncateAt.END);
            int i4 = WakelockPlusApiCompanion + 51;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        Unit unit = Unit.INSTANCE;
        int i6 = ToggleMessage + 31;
        WakelockPlusApiCompanion = i6 % 128;
        int i7 = i6 % 2;
        return unit;
    }

    public final void setHeaderValue(String str) {
        int i = 2 % 2;
        this.headerValue = str;
        IsEnabledMessageCompanion(new Function0() { // from class: br.com.xpinc.mobile.soma.cards.SomaXpCard$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 99;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    SomaXpCard.IsEnabledMessageCompanion(this.ColorUtils);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = SomaXpCard.IsEnabledMessageCompanion(this.ColorUtils);
                int i4 = IsEnabledMessageCompanion + 53;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        int i2 = WakelockPlusApiCompanion + 39;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ToggleMessage(br.com.xpinc.mobile.soma.cards.SomaXpCard r7) {
        /*
            java.lang.String r0 = ""
            r1 = 2
            int r2 = r1 % r1
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBinding r2 = r7.ColorUtilsCompanion
            r3 = 0
            if (r2 != 0) goto L11
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r2 = r3
        L11:
            com.xpinc.soma.typography.SomaTextView r2 = r2.WakelockPlusApiCompanion
            java.lang.String r4 = r7.headerValue
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r2.setText(r4)
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBinding r2 = r7.ColorUtilsCompanion
            r4 = 0
            if (r2 != 0) goto L34
            int r2 = br.com.xpinc.mobile.soma.cards.SomaXpCard.ToggleMessage
            int r2 = r2 + 31
            int r5 = r2 % 128
            br.com.xpinc.mobile.soma.cards.SomaXpCard.WakelockPlusApiCompanion = r5
            int r2 = r2 % r1
            if (r2 != 0) goto L30
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r2 = 1
            int r2 = r2 / r4
            goto L33
        L30:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L33:
            r2 = r3
        L34:
            com.xpinc.soma.typography.SomaTextView r2 = r2.WakelockPlusApiCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            android.view.View r2 = (android.view.View) r2
            java.lang.String r7 = r7.headerValue
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            r0 = 1
            if (r7 == 0) goto L5c
            int r5 = br.com.xpinc.mobile.soma.cards.SomaXpCard.WakelockPlusApiCompanion
            int r5 = r5 + 121
            int r6 = r5 % 128
            br.com.xpinc.mobile.soma.cards.SomaXpCard.ToggleMessage = r6
            int r5 = r5 % r1
            if (r5 != 0) goto L55
            boolean r7 = kotlin.text.StringsKt.isBlank(r7)
            if (r7 != 0) goto L5c
            r7 = r4
            goto L66
        L55:
            kotlin.text.StringsKt.isBlank(r7)
            r3.hashCode()
            throw r3
        L5c:
            int r7 = br.com.xpinc.mobile.soma.cards.SomaXpCard.WakelockPlusApiCompanion
            int r7 = r7 + 57
            int r3 = r7 % 128
            br.com.xpinc.mobile.soma.cards.SomaXpCard.ToggleMessage = r3
            int r7 = r7 % r1
            r7 = r0
        L66:
            r7 = r7 ^ r0
            if (r7 == 0) goto L6a
            goto L75
        L6a:
            int r7 = br.com.xpinc.mobile.soma.cards.SomaXpCard.ToggleMessage
            int r7 = r7 + 67
            int r0 = r7 % 128
            br.com.xpinc.mobile.soma.cards.SomaXpCard.WakelockPlusApiCompanion = r0
            int r7 = r7 % r1
            r4 = 8
        L75:
            r2.setVisibility(r4)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cards.SomaXpCard.ToggleMessage(br.com.xpinc.mobile.soma.cards.SomaXpCard):kotlin.Unit");
    }

    public final void setFooterText(String str) {
        int i = 2 % 2;
        this.footerText = str;
        IsEnabledMessageCompanion(new Function0() { // from class: br.com.xpinc.mobile.soma.cards.SomaXpCard$$ExternalSyntheticLambda7
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 121;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) SomaXpCard.IsEnabledMessage(br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), 1577667447, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), -1577667441, new Object[]{this.ColorUtils}, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage());
                int i5 = FlutterError + 81;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        });
        int i2 = WakelockPlusApiCompanion + 49;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApiCompanion(SomaXpCard somaXpCard) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 101;
        ToggleMessage = i2 % 128;
        SomaXpCardBinding somaXpCardBinding = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaXpCard, "");
            SomaXpCardBinding somaXpCardBinding2 = somaXpCard.ColorUtilsCompanion;
            throw null;
        }
        Intrinsics.checkNotNullParameter(somaXpCard, "");
        SomaXpCardBinding somaXpCardBinding3 = somaXpCard.ColorUtilsCompanion;
        if (somaXpCardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = ToggleMessage + 97;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 3 % 3;
            }
        } else {
            somaXpCardBinding = somaXpCardBinding3;
        }
        somaXpCardBinding.IsEnabledMessageCompanion.setText(somaXpCard.footerText);
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SomaXpCard somaXpCard = (SomaXpCard) objArr[0];
        AttributeSet attributeSet = (AttributeSet) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        TypedArray typedArrayObtainStyledAttributes = somaXpCard.getContext().getTheme().obtainStyledAttributes(attributeSet, R.styleable.getLastCustomNonConfigurationInstance, somaXpCard.IsEnabledMessageCompanion, somaXpCard.ColorUtils);
        somaXpCard.xpCardBackgroundColor = typedArrayObtainStyledAttributes.getColor(R.styleable.onUserLeaveHint, somaXpCard.xpCardBackgroundColor);
        somaXpCard.setCardTextPrimaryColor(typedArrayObtainStyledAttributes.getColor(R.styleable.removeOnConfigurationChangedListener, somaXpCard.cardTextPrimaryColor));
        somaXpCard.setCardTextSecondaryColor(typedArrayObtainStyledAttributes.getColor(R.styleable.removeMenuProvider, somaXpCard.cardTextSecondaryColor));
        somaXpCard.setHeaderSeparatorColor(typedArrayObtainStyledAttributes.getColor(R.styleable.registerForActivityResult, somaXpCard.headerSeparatorColor));
        int i4 = R.styleable.removeOnContextAvailableListener;
        Context context = somaXpCard.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        somaXpCard.setHeaderSeparatorSize((int) typedArrayObtainStyledAttributes.getDimension(i4, ContextExtensionKt.ColorUtils(context, R.attr.WakelockPlusApiCompanioncodec2)));
        somaXpCard.setSetTitleMinLines(typedArrayObtainStyledAttributes.getInt(R.styleable.removeOnNewIntentListener, somaXpCard.setTitleMinLines));
        somaXpCard.setSetSingleLine(typedArrayObtainStyledAttributes.getBoolean(R.styleable.peekAvailableContext, somaXpCard.setSingleLine));
        typedArrayObtainStyledAttributes.recycle();
        int i5 = WakelockPlusApiCompanion + 123;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 88 / 0;
        }
        return null;
    }

    private void ColorUtilsCompanion() {
        int i = 2 % 2;
        removeAllViews();
        switch (WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()]) {
            case 1:
                this.ColorUtilsCompanion = SomaXpCardBinding.IsEnabledMessage(LayoutInflater.from(getContext()), this);
                IsEnabledMessage(br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), -1824167893, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), 1824167896, new Object[]{this}, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage());
                return;
            case 2:
                this.FlutterError = SomaXpCardSkeletonBinding.ColorUtilsCompanion(LayoutInflater.from(getContext()), this);
                IsEnabledMessageCompanion();
                int i2 = ToggleMessage + 11;
                WakelockPlusApiCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    throw null;
                }
                return;
            case 3:
            case 4:
            case 5:
            case 6:
                ViewExtentionKt.IsEnabledMessageCompanion(this);
                int i3 = WakelockPlusApiCompanion + 81;
                ToggleMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void setCardXpData(SomaXpCardContent cardContent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 93;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(cardContent, "");
        this.IsEnabledMessage = cardContent;
        setCurrentState(StateComponent.State.ColorUtilsCompanion);
        int i4 = ToggleMessage + 51;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ToggleMessageCompanion(SomaXpCard somaXpCard) {
        String strIsEnabledMessage;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 115;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCard, "");
        SomaXpCardContent somaXpCardContent = somaXpCard.IsEnabledMessage;
        if (somaXpCardContent == null || (strIsEnabledMessage = somaXpCardContent.IsEnabledMessage()) == null) {
            return;
        }
        int i4 = ToggleMessage + 85;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        Function1<? super String, Unit> function1 = somaXpCard.cardClickAction;
        if (i5 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (function1 != null) {
            function1.invoke(strIsEnabledMessage);
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final SomaXpCard somaXpCard = (SomaXpCard) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            somaXpCard.ColorUtils();
            SomaXpCardBinding somaXpCardBinding = somaXpCard.ColorUtilsCompanion;
            obj.hashCode();
            throw null;
        }
        somaXpCard.ColorUtils();
        SomaXpCardBinding somaXpCardBinding2 = somaXpCard.ColorUtilsCompanion;
        if (somaXpCardBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaXpCardBinding2 = null;
        }
        somaXpCardBinding2.FlutterError.setBackgroundColor(somaXpCard.xpCardBackgroundColor);
        SomaXpCardBinding somaXpCardBinding3 = somaXpCard.ColorUtilsCompanion;
        if (somaXpCardBinding3 == null) {
            int i3 = ToggleMessage + 9;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaXpCardBinding3 = null;
        }
        somaXpCardBinding3.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.cards.SomaXpCard$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 91;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    SomaXpCard.FlutterError(this.ColorUtils, view);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                SomaXpCard.FlutterError(this.ColorUtils, view);
                int i7 = ColorUtilsCompanion + 67;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
            }
        });
        SomaXpCardContent somaXpCardContent = somaXpCard.IsEnabledMessage;
        if (somaXpCardContent != null) {
            IsEnabledMessage(br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), 1175313693, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), -1175313686, new Object[]{somaXpCard, somaXpCardContent.ColorUtilsCompanion()}, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage());
            somaXpCard.ColorUtilsCompanion(somaXpCardContent.IsEnabledMessageCompanion());
            somaXpCard.ColorUtilsCompanion(somaXpCardContent.FlutterError());
            int i5 = WakelockPlusApiCompanion + 3;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        return null;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 95;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        setCardTextSecondaryColor(this.cardTextSecondaryColor);
        setCardTextPrimaryColor(this.cardTextPrimaryColor);
        setHeaderSeparatorColor(this.headerSeparatorColor);
        setHeaderSeparatorSize(this.headerSeparatorSize);
        setSetTitleMinLines(this.setTitleMinLines);
        setSetSingleLine(this.setSingleLine);
        int i4 = ToggleMessage + 15;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 41;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        SomaXpCardSkeletonBinding somaXpCardSkeletonBinding = this.FlutterError;
        if (somaXpCardSkeletonBinding == null) {
            int i5 = i2 + 107;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            somaXpCardSkeletonBinding = null;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i6 != 0) {
                int i7 = 45 / 0;
            }
        }
        somaXpCardSkeletonBinding.ToggleMessageCompanion.setCardBackgroundColor(this.xpCardBackgroundColor);
        int i8 = ToggleMessage + 15;
        WakelockPlusApiCompanion = i8 % 128;
        int i9 = i8 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SomaXpCard somaXpCard = (SomaXpCard) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCard, "");
        Function0<Unit> function0 = somaXpCard.headerIconAction;
        if (function0 != null) {
            int i2 = WakelockPlusApiCompanion + 33;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            function0.invoke();
            int i4 = WakelockPlusApiCompanion + 67;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        SomaXpCard somaXpCard = (SomaXpCard) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        int iIntValue = ((Number) objArr[3]).intValue();
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCard, "");
        Intrinsics.checkNotNullParameter(str, "");
        Function3<? super String, ? super String, ? super Integer, Unit> function3 = somaXpCard.onActionsClicked;
        if (function3 != null) {
            int i2 = WakelockPlusApiCompanion + 121;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                function3.invoke(str, str2, Integer.valueOf(iIntValue));
                throw null;
            }
            function3.invoke(str, str2, Integer.valueOf(iIntValue));
        }
        Unit unit = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanion + 51;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        final SomaXpCard somaXpCard = (SomaXpCard) objArr[0];
        SomaXPCardHeaderContent somaXPCardHeaderContent = (SomaXPCardHeaderContent) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        somaXpCard.setTitle((String) SomaXPCardHeaderContent.ColorUtils(BinarySearchSeeker.ColorUtils(), -1509588208, 1509588208, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), new Object[]{somaXPCardHeaderContent}, BinarySearchSeeker.ColorUtils()));
        somaXpCard.setSubtitle(somaXPCardHeaderContent.WakelockPlusApiCompanion());
        somaXpCard.setHeaderValue(somaXPCardHeaderContent.ToggleMessageCompanion());
        SomaXpCardBinding somaXpCardBinding = somaXpCard.ColorUtilsCompanion;
        if (somaXpCardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaXpCardBinding = null;
        }
        somaXpCardBinding.WakelockPlusApi.setHeader(somaXPCardHeaderContent);
        SomaXpCardBinding somaXpCardBinding2 = somaXpCard.ColorUtilsCompanion;
        if (somaXpCardBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaXpCardBinding2 = null;
        }
        somaXpCardBinding2.WakelockPlusApi.IsEnabledMessageCompanion(new Function0() { // from class: br.com.xpinc.mobile.soma.cards.SomaXpCard$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 115;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                Unit unitIsEnabledMessage = SomaXpCard.IsEnabledMessage(this.ColorUtils);
                int i7 = FlutterError + 111;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 93 / 0;
                }
                return unitIsEnabledMessage;
            }
        });
        SomaXpCardBinding somaXpCardBinding3 = somaXpCard.ColorUtilsCompanion;
        if (somaXpCardBinding3 == null) {
            int i4 = WakelockPlusApiCompanion + 75;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i5 = 46 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            somaXpCardBinding3 = null;
        }
        SomaXPCardHeaderView.IsEnabledMessageCompanion(1357873228, -1357873228, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{somaXpCardBinding3.WakelockPlusApi, new Function3() { // from class: br.com.xpinc.mobile.soma.cards.SomaXpCard$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 31;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                SomaXpCard somaXpCard2 = this.IsEnabledMessageCompanion;
                String str = (String) obj;
                if (i8 == 0) {
                    return SomaXpCard.ColorUtils(somaXpCard2, str, (String) obj2, ((Integer) obj3).intValue());
                }
                SomaXpCard.ColorUtils(somaXpCard2, str, (String) obj2, ((Integer) obj3).intValue());
                Object obj4 = null;
                obj4.hashCode();
                throw null;
            }
        }}, SamplingUtil.IsEnabledMessage());
        IsEnabledMessage(br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), 962277256, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), -962277254, new Object[]{somaXpCard, somaXPCardHeaderContent.ToggleMessage()}, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage());
        return null;
    }

    public final void setHeaderActionIcon(String icon) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(icon, "");
        SomaXpCardBinding somaXpCardBinding = this.ColorUtilsCompanion;
        if (somaXpCardBinding == null) {
            int i2 = ToggleMessage + 65;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 == 0) {
                throw null;
            }
            int i4 = ToggleMessage + 123;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            somaXpCardBinding = null;
        }
        somaXpCardBinding.WakelockPlusApi.setActionIcon(icon);
    }

    public final void setHeaderActionIcon(int icon) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        SomaXpCardBinding somaXpCardBinding = this.ColorUtilsCompanion;
        if (somaXpCardBinding == null) {
            int i4 = i3 + 89;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 != 0) {
                throw null;
            }
            somaXpCardBinding = null;
        }
        somaXpCardBinding.WakelockPlusApi.setActionIcon(icon);
        int i6 = WakelockPlusApiCompanion + 31;
        ToggleMessage = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    public final void setHeaderActionIcons(String active, String idle) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(active, "");
        Intrinsics.checkNotNullParameter(idle, "");
        SomaXpCardBinding somaXpCardBinding = this.ColorUtilsCompanion;
        if (somaXpCardBinding == null) {
            int i4 = WakelockPlusApiCompanion + 1;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = ToggleMessage + 71;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
            somaXpCardBinding = null;
        }
        somaXpCardBinding.WakelockPlusApi.setActionIcons(active, idle);
    }

    public final void setHeaderActionIcons(int active, int idle) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        SomaXpCardBinding somaXpCardBinding = this.ColorUtilsCompanion;
        if (somaXpCardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaXpCardBinding = null;
        }
        somaXpCardBinding.WakelockPlusApi.setActionIcons(active, idle);
        int i3 = ToggleMessage + 89;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public final void setHeaderActionIconIdle() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 75;
        WakelockPlusApiCompanion = i2 % 128;
        SomaXpCardBinding somaXpCardBinding = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        SomaXpCardBinding somaXpCardBinding2 = this.ColorUtilsCompanion;
        if (somaXpCardBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            somaXpCardBinding = somaXpCardBinding2;
        }
        somaXpCardBinding.WakelockPlusApi.setActionIconIdle();
        int i3 = ToggleMessage + 59;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 87 / 0;
        }
    }

    public final void setHeaderActionIconActive() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        SomaXpCardBinding somaXpCardBinding = this.ColorUtilsCompanion;
        if (somaXpCardBinding == null) {
            int i5 = i3 + 79;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i7 = ToggleMessage + 77;
            WakelockPlusApiCompanion = i7 % 128;
            int i8 = i7 % 2;
            somaXpCardBinding = null;
        }
        somaXpCardBinding.WakelockPlusApi.setActionIconActive();
    }

    public final void setHeaderActiveActionByPosition(int position) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 43;
        ToggleMessage = i3 % 128;
        SomaXpCardBinding somaXpCardBinding = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        SomaXpCardBinding somaXpCardBinding2 = this.ColorUtilsCompanion;
        if (somaXpCardBinding2 == null) {
            int i4 = i2 + 39;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            somaXpCardBinding = somaXpCardBinding2;
        }
        somaXpCardBinding.WakelockPlusApi.setHeaderActiveActionByPosition(position);
    }

    public final void setHeaderIdleActionByPosition(int position) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 63;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SomaXpCardBinding somaXpCardBinding = this.ColorUtilsCompanion;
        if (somaXpCardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApiCompanion + 101;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            somaXpCardBinding = null;
        }
        somaXpCardBinding.WakelockPlusApi.setHeaderIdleActionByPosition(position);
    }

    public final void setTooltipTextEncoding(TooltipTextEncoding encoding) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 55;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(encoding, "");
        SomaXpCardBinding somaXpCardBinding = this.ColorUtilsCompanion;
        if (somaXpCardBinding == null) {
            int i4 = WakelockPlusApiCompanion + 95;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 != 0) {
                throw null;
            }
            somaXpCardBinding = null;
        }
        somaXpCardBinding.WakelockPlusApi.setTooltipTextEncoding(encoding);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        boolean z;
        SomaXpCard somaXpCard = (SomaXpCard) objArr[0];
        List<SomaXPCardIconContent> list = (List) objArr[1];
        int i = 2 % 2;
        List<SomaXPCardIconContent> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            int i2 = WakelockPlusApiCompanion + 101;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            z = false;
        }
        if (!(!z)) {
            list = null;
        }
        if (list == null) {
            SomaXpCardBinding somaXpCardBinding = somaXpCard.ColorUtilsCompanion;
            if (somaXpCardBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaXpCardBinding = null;
            }
            SomaXPIconView somaXPIconView = somaXpCardBinding.WakelockPlusApiCompanioncodec2;
            Intrinsics.checkNotNullExpressionValue(somaXPIconView, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaXPIconView);
            return null;
        }
        SomaXpCardBinding somaXpCardBinding2 = somaXpCard.ColorUtilsCompanion;
        if (somaXpCardBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaXpCardBinding2 = null;
        }
        somaXpCardBinding2.WakelockPlusApiCompanioncodec2.setIcons(list);
        SomaXpCardBinding somaXpCardBinding3 = somaXpCard.ColorUtilsCompanion;
        if (somaXpCardBinding3 == null) {
            int i4 = WakelockPlusApiCompanion + 55;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i5 = ToggleMessage + 109;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            somaXpCardBinding3 = null;
        }
        SomaXPIconView somaXPIconView2 = somaXpCardBinding3.WakelockPlusApiCompanioncodec2;
        Intrinsics.checkNotNullExpressionValue(somaXPIconView2, "");
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaXPIconView2}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        int i7 = WakelockPlusApiCompanion + 125;
        ToggleMessage = i7 % 128;
        int i8 = i7 % 2;
        return null;
    }

    private final void ColorUtilsCompanion(SomaXPCardBodyContent p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        WakelockPlusApiCompanion = i2 % 128;
        SomaXpCardBinding somaXpCardBinding = null;
        if (i2 % 2 == 0) {
            somaXpCardBinding.hashCode();
            throw null;
        }
        SomaXpCardBinding somaXpCardBinding2 = this.ColorUtilsCompanion;
        if (somaXpCardBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = WakelockPlusApiCompanion + 95;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
        } else {
            somaXpCardBinding = somaXpCardBinding2;
        }
        somaXpCardBinding.IsEnabledMessage.setItems(p0);
    }

    private final void ColorUtilsCompanion(SomaXpCardFooterContent p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 107;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SomaXpCardBinding somaXpCardBinding = null;
        if (p0.FlutterError() == null || !(!StringsKt.isBlank(r1))) {
            SomaXpCardBinding somaXpCardBinding2 = this.ColorUtilsCompanion;
            if (somaXpCardBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                somaXpCardBinding = somaXpCardBinding2;
            }
            SomaTextView somaTextView = somaXpCardBinding.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.IsEnabledMessage(somaTextView);
        } else {
            setFooterText(p0.FlutterError());
            SomaXpCardBinding somaXpCardBinding3 = this.ColorUtilsCompanion;
            if (somaXpCardBinding3 == null) {
                int i4 = ToggleMessage + 67;
                WakelockPlusApiCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                int i5 = WakelockPlusApiCompanion + 123;
                ToggleMessage = i5 % 128;
                int i6 = i5 % 2;
                somaXpCardBinding = somaXpCardBinding3;
            }
            SomaTextView somaTextView2 = somaXpCardBinding.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
            ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaTextView2}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
            int i7 = ToggleMessage + 41;
            WakelockPlusApiCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 3 % 4;
            }
        }
        IsEnabledMessageCompanion(p0.IsEnabledMessageCompanion());
        ColorUtils(p0.ColorUtilsCompanion());
    }

    private final void IsEnabledMessageCompanion(List<SomaXPCardIconContent> p0) {
        int i = 2 % 2;
        SomaXpCardBinding somaXpCardBinding = null;
        if (p0 != null) {
            if ((p0.isEmpty() ^ true ? p0 : null) != null) {
                SomaXpCardBinding somaXpCardBinding2 = this.ColorUtilsCompanion;
                if (somaXpCardBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i2 = WakelockPlusApiCompanion + 125;
                    ToggleMessage = i2 % 128;
                    int i3 = i2 % 2;
                    somaXpCardBinding2 = null;
                }
                somaXpCardBinding2.ColorUtilsCompanion.setIcons(p0);
                SomaXpCardBinding somaXpCardBinding3 = this.ColorUtilsCompanion;
                if (somaXpCardBinding3 == null) {
                    int i4 = ToggleMessage + 5;
                    WakelockPlusApiCompanion = i4 % 128;
                    if (i4 % 2 == 0) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        throw null;
                    }
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    somaXpCardBinding = somaXpCardBinding3;
                }
                SomaXPIconView somaXPIconView = somaXpCardBinding.ColorUtilsCompanion;
                Intrinsics.checkNotNullExpressionValue(somaXPIconView, "");
                ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaXPIconView}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
                return;
            }
        }
        SomaXpCardBinding somaXpCardBinding4 = this.ColorUtilsCompanion;
        if (somaXpCardBinding4 == null) {
            int i5 = ToggleMessage + 117;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            somaXpCardBinding = somaXpCardBinding4;
        }
        SomaXPIconView somaXPIconView2 = somaXpCardBinding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaXPIconView2, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaXPIconView2);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0029 A[PHI: r3
      0x0029: PHI (r3v2 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>) = 
      (r3v1 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>)
      (r3v4 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>)
     binds: [B:8:0x0027, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtilsCompanion(br.com.xpinc.mobile.soma.cards.SomaXpCard r3, java.lang.String r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cards.SomaXpCard.ToggleMessage
            int r1 = r1 + 9
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cards.SomaXpCard.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r3 = r3.buttonClickAction
            r1 = 52
            int r1 = r1 / 0
            if (r3 == 0) goto L2c
            goto L29
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r3 = r3.buttonClickAction
            if (r3 == 0) goto L2c
        L29:
            r3.invoke(r4)
        L2c:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            int r4 = br.com.xpinc.mobile.soma.cards.SomaXpCard.WakelockPlusApiCompanion
            int r4 = r4 + 115
            int r1 = r4 % 128
            br.com.xpinc.mobile.soma.cards.SomaXpCard.ToggleMessage = r1
            int r4 = r4 % r0
            if (r4 == 0) goto L3d
            r4 = 59
            int r4 = r4 / 0
        L3d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cards.SomaXpCard.ColorUtilsCompanion(br.com.xpinc.mobile.soma.cards.SomaXpCard, java.lang.String):kotlin.Unit");
    }

    private final void ColorUtils(List<SomaXpCardButtonContent> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 1;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        SomaXpCardBinding somaXpCardBinding = this.ColorUtilsCompanion;
        if (somaXpCardBinding == null) {
            int i5 = i2 + 51;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaXpCardBinding = null;
        }
        SomaXpCardButtons somaXpCardButtons = somaXpCardBinding.ColorUtils;
        somaXpCardButtons.setClickAction(new Function1() { // from class: br.com.xpinc.mobile.soma.cards.SomaXpCard$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessageCompanion + 51;
                FlutterError = i8 % 128;
                if (i8 % 2 != 0) {
                    SomaXpCard.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (String) obj);
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = SomaXpCard.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (String) obj);
                int i9 = IsEnabledMessageCompanion + 41;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        somaXpCardButtons.IsEnabledMessage(p0);
    }

    private final void IsEnabledMessageCompanion(Function0<Unit> p0) {
        int i = 2 % 2;
        if (getCurrentState() == StateComponent.State.ColorUtilsCompanion) {
            int i2 = WakelockPlusApiCompanion + 45;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            if (this.ColorUtilsCompanion != null) {
                p0.invoke();
                int i4 = ToggleMessage + 81;
                WakelockPlusApiCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/SomaXpCard$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ToggleMessageCompanion(br.com.xpinc.mobile.soma.cards.SomaXpCard r3, int r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cards.SomaXpCard.WakelockPlusApiCompanion
            int r1 = r1 + 93
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cards.SomaXpCard.ToggleMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBinding r3 = r3.ColorUtilsCompanion
            r1 = 8
            int r1 = r1 / 0
            if (r3 != 0) goto L30
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBinding r3 = r3.ColorUtilsCompanion
            if (r3 != 0) goto L30
        L23:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            int r3 = br.com.xpinc.mobile.soma.cards.SomaXpCard.WakelockPlusApiCompanion
            int r3 = r3 + 69
            int r1 = r3 % 128
            br.com.xpinc.mobile.soma.cards.SomaXpCard.ToggleMessage = r1
            int r3 = r3 % r0
            r3 = 0
        L30:
            android.view.View r3 = r3.ToggleMessage
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            android.view.ViewGroup$LayoutParams r0 = r3.getLayoutParams()
            if (r0 == 0) goto L43
            r0.height = r4
            r3.setLayoutParams(r0)
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        L43:
            kotlin.TypeCastException r3 = new kotlin.TypeCastException
            java.lang.String r4 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cards.SomaXpCard.ToggleMessageCompanion(br.com.xpinc.mobile.soma.cards.SomaXpCard, int):kotlin.Unit");
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        SomaXpCard somaXpCard = (SomaXpCard) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 107;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(somaXpCard);
        int i4 = WakelockPlusApiCompanion + 21;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unitWakelockPlusApiCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SomaXpCard somaXpCard = (SomaXpCard) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 113;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return Messages_gKt(somaXpCard);
        }
        Messages_gKt(somaXpCard);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setXpCardBackgroundColor(int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 55;
        int i4 = i3 % 128;
        WakelockPlusApiCompanion = i4;
        int i5 = i3 % 2;
        this.xpCardBackgroundColor = i;
        if (i5 == 0) {
            throw null;
        }
        int i6 = i4 + 1;
        ToggleMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setOnActionsClicked(Function3<? super String, ? super String, ? super Integer, Unit> function3) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 39;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        this.onActionsClicked = function3;
        int i5 = i3 + 19;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setHeaderIconAction(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.headerIconAction = function0;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        int i4 = WakelockPlusApiCompanion + 95;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setCardClickAction(Function1<? super String, Unit> function1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        this.cardClickAction = function1;
        int i5 = i3 + 33;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 44 / 0;
        }
    }

    public final void setButtonClickAction(Function1<? super String, Unit> function1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 91;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        this.buttonClickAction = function1;
        if (i4 != 0) {
            int i5 = 4 / 0;
        }
        int i6 = i2 + 87;
        ToggleMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    public final int getXpCardBackgroundColor() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 33;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.xpCardBackgroundColor;
        int i6 = i2 + 121;
        WakelockPlusApiCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 56 / 0;
        }
        return i5;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        throw null;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 5;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.subtitle;
        int i5 = i2 + 61;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int getSetTitleMinLines() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 105;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.setTitleMinLines;
        int i6 = i2 + 103;
        ToggleMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getSetSingleLine() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 61;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.setSingleLine;
        int i5 = i3 + 79;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 67 / 0;
        }
        return z;
    }

    public final Function3<String, String, Integer, Unit> getOnActionsClicked() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 83;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        Function3 function3 = this.onActionsClicked;
        int i5 = i3 + 11;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return function3;
    }

    public final String getHeaderValue() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 1;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        String str = this.headerValue;
        int i5 = i3 + 93;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final int getHeaderSeparatorSize() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 73;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.headerSeparatorSize;
        int i6 = i3 + 65;
        ToggleMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getHeaderSeparatorColor() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 109;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.headerSeparatorColor;
        if (i3 == 0) {
            int i5 = 35 / 0;
        }
        return i4;
    }

    public final Function0<Unit> getHeaderIconAction() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 9;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        Function0<Unit> function0 = this.headerIconAction;
        int i5 = i3 + 37;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return function0;
        }
        throw null;
    }

    public final String getFooterText() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 95;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        String str = this.footerText;
        int i5 = i3 + 13;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 43;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        StateComponent.State state = this.currentState;
        int i4 = i3 + 49;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return state;
        }
        throw null;
    }

    public final int getCardTextSecondaryColor() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 39;
        ToggleMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.cardTextSecondaryColor;
        int i5 = i2 + 29;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public final int getCardTextPrimaryColor() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 95;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.cardTextPrimaryColor;
        int i6 = i2 + 35;
        WakelockPlusApiCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Function1<String, Unit> getCardClickAction() {
        Function1 function1;
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 79;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 25 / 0;
            function1 = this.cardClickAction;
        } else {
            function1 = this.cardClickAction;
        }
        int i5 = i2 + 79;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return function1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function1<String, Unit> getButtonClickAction() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 19;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.buttonClickAction;
        int i5 = i3 + 65;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }

    private final void ColorUtilsCompanion(AttributeSet p0) {
        IsEnabledMessage(br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), 2078395072, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), -2078395072, new Object[]{this, p0}, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage());
    }

    private final void ColorUtilsCompanion(List<SomaXPCardIconContent> p0) {
        IsEnabledMessage(br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), 962277256, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), -962277254, new Object[]{this, p0}, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage());
    }

    private static final Unit IsEnabledMessage(SomaXpCard somaXpCard, String str, String str2, int i) {
        return (Unit) IsEnabledMessage(br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), -595455607, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), 595455612, new Object[]{somaXpCard, str, str2, Integer.valueOf(i)}, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage());
    }

    private static final Unit ArtificialStackFrames(SomaXpCard somaXpCard) {
        return (Unit) IsEnabledMessage(br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), -1429613569, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), 1429613573, new Object[]{somaXpCard}, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage());
    }

    private final void ColorUtilsCompanion(SomaXPCardHeaderContent p0) {
        IsEnabledMessage(br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), 1175313693, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), -1175313686, new Object[]{this, p0}, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage());
    }

    private final void IsEnabledMessage() {
        IsEnabledMessage(br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), -1824167893, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), 1824167896, new Object[]{this}, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage());
    }

    private static /* synthetic */ void ColorUtils(SomaXpCard somaXpCard, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ToggleMessageCompanion(somaXpCard);
            Callback.onClick_exit();
            int i4 = ToggleMessage + 125;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCard(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCard(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCard(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = WakelockPlusApi + 17;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(SomaXpCard somaXpCard, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 17;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return WakelockPlusApi(somaXpCard, i);
        }
        WakelockPlusApi(somaXpCard, i);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(SomaXpCard somaXpCard, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 91;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(somaXpCard, i);
        if (i4 != 0) {
            int i5 = 67 / 0;
        }
        int i6 = ToggleMessage + 101;
        WakelockPlusApiCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 49 / 0;
        }
        return unitToggleMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(boolean z, SomaXpCard somaXpCard) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(z, somaXpCard);
        if (i3 != 0) {
            int i4 = 32 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessage(SomaXpCard somaXpCard) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 41;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            unit = (Unit) IsEnabledMessage(br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), -1429613569, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), 1429613573, new Object[]{somaXpCard}, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage());
            int i3 = 68 / 0;
        } else {
            unit = (Unit) IsEnabledMessage(br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), -1429613569, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), 1429613573, new Object[]{somaXpCard}, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage());
        }
        int i4 = WakelockPlusApiCompanion + 111;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SomaXpCard somaXpCard, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 101;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(somaXpCard, str);
        }
        ColorUtilsCompanion(somaXpCard, str);
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SomaXpCard somaXpCard, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 33;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        Unit unitColorUtils = ColorUtils(somaXpCard, i);
        int i5 = ToggleMessage + 39;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SomaXpCard somaXpCard) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(somaXpCard);
        if (i3 != 0) {
            int i4 = 34 / 0;
        }
        int i5 = ToggleMessage + 111;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unitWakelockPlusApi;
    }

    public static /* synthetic */ Unit ColorUtils(SomaXpCard somaXpCard) {
        return (Unit) IsEnabledMessage(br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), 1577667447, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), -1577667441, new Object[]{somaXpCard}, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage());
    }

    public static /* synthetic */ Unit ColorUtils(SomaXpCard somaXpCard, String str, String str2, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 15;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        Unit unit = (Unit) IsEnabledMessage(br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), -595455607, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), 595455612, new Object[]{somaXpCard, str, str2, Integer.valueOf(i)}, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage());
        int i5 = WakelockPlusApiCompanion + 47;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 38 / 0;
        }
        return unit;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(int i, SomaXpCard somaXpCard) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 101;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(i, somaXpCard);
        int i5 = WakelockPlusApiCompanion + 97;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit FlutterError(SomaXpCard somaXpCard) {
        return (Unit) IsEnabledMessage(br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), -775842841, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage(), 775842842, new Object[]{somaXpCard}, br.com.xpinc.riskgenius.geniusenable.BuildConfig.IsEnabledMessage());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SomaXpCard somaXpCard, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 107;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        Unit unitToggleMessage = ToggleMessage(somaXpCard, i);
        int i5 = ToggleMessage + 75;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 10 / 0;
        }
        return unitToggleMessage;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int FlutterError;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 1;
                int i = 2 % 2;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 3;
                int i2 = ColorUtils + 15;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StateComponent.State.FlutterError.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StateComponent.State.IsEnabledMessageCompanion.ordinal()] = 5;
                int i4 = 2 % 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[StateComponent.State.IsEnabledMessage.ordinal()] = 6;
                int i5 = 2 % 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i6 = ColorUtils + 69;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public static /* synthetic */ void FlutterError(SomaXpCard somaXpCard, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(somaXpCard, view);
        int i4 = ToggleMessage + 77;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 22 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SomaXpCard somaXpCard) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 81;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(somaXpCard);
        if (i3 != 0) {
            int i4 = 91 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 63;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return unitToggleMessage;
        }
        throw null;
    }
}
