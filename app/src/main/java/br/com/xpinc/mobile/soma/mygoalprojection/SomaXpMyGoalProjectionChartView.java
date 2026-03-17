package br.com.xpinc.mobile.soma.mygoalprojection;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.xpcharts.chart.adapter.ChartAdapter;
import br.com.xp.xpcharts.chart.guide.GuideLineAdapter;
import br.com.xp.xpcharts.chart.multipleline.MultipleLineChartAdapter;
import br.com.xp.xpcharts.chart.multipleline.MultipleLineChartViewV2;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.mygoalprojection.databinding.ViewSomaXpMyGoalProjectionChartBinding;
import br.com.xpinc.mobile.soma.subtitlebullet.SomaXpSubtitleBulletView;
import com.dynatrace.android.callback.Callback;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import io.reactivex.internal.operators.flowable.FlowableSamplePublisher;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010 \n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\u0012R\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\u0018R(\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R3\u0010$\u001a\u0013\u0012\t\u0012\u00070\"¢\u0006\u0002\b#\u0012\u0004\u0012\u00020\u000b0!8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R(\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001c\u001a\u0004\b+\u0010\u001e\"\u0004\b,\u0010 R$\u00101\u001a\u00020-2\u0006\u0010\u0003\u001a\u00020-8\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b.\u0010/\"\u0004\b\u0019\u00100R*\u00103\u001a\u00020-2\u0006\u00102\u001a\u00020-8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010/\u001a\u0004\b4\u00105\"\u0004\b6\u00100R.\u00108\u001a\u0004\u0018\u0001072\b\u00102\u001a\u0004\u0018\u0001078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R*\u0010>\u001a\u00020-2\u0006\u00102\u001a\u00020-8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b>\u0010/\u001a\u0004\b?\u00105\"\u0004\b@\u00100R*\u0010A\u001a\u00020-2\u0006\u00102\u001a\u00020-8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bA\u0010/\u001a\u0004\bB\u00105\"\u0004\bC\u00100R*\u0010D\u001a\u00020-2\u0006\u00102\u001a\u00020-8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010/\u001a\u0004\bE\u00105\"\u0004\bF\u00100R*\u0010G\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u000e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010\u0010R.\u0010M\u001a\u0004\u0018\u00010L2\b\u00102\u001a\u0004\u0018\u00010L8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010T\u001a\u00020-2\u0006\u0010\u0003\u001a\u00020-8\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\bS\u0010/\"\u0004\b1\u00100R$\u0010V\u001a\u00020-2\u0006\u0010\u0003\u001a\u00020-8\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\bU\u0010/\"\u0004\b\u000f\u00100R$\u0010\u0011\u001a\u00020-2\u0006\u0010\u0003\u001a\u00020-8\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\bW\u0010/\"\u0004\bT\u00100R.\u0010X\u001a\u0004\u0018\u00010-2\b\u00102\u001a\u0004\u0018\u00010-8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bX\u0010/\u001a\u0004\bY\u00105\"\u0004\bZ\u00100R$\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000e8\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b[\u0010H\"\u0004\bT\u0010\u0010R$\u0010\u0013\u001a\u00020-2\u0006\u0010\u0003\u001a\u00020-8\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\\\u0010/\"\u0004\b\f\u00100R$\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\bV\u0010\u0015\"\u0004\b\u0014\u0010]R$\u0010\\\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0015\"\u0004\b\u0013\u0010]R$\u0010[\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0015\"\u0004\b\u0019\u0010]R$\u0010U\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u0015\"\u0004\b1\u0010]R$\u0010.\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\bT\u0010\u0015\"\u0004\b\u000f\u0010]R$\u0010W\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b1\u0010\u0015\"\u0004\b\f\u0010]R*\u0010^\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b^\u0010\u0015\u001a\u0004\b_\u0010`\"\u0004\ba\u0010]R*\u0010b\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bb\u0010\u0015\u001a\u0004\bc\u0010`\"\u0004\bd\u0010]R:\u0010g\u001a\n\u0012\u0004\u0012\u00020f\u0018\u00010e2\u000e\u00102\u001a\n\u0012\u0004\u0012\u00020f\u0018\u00010e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR*\u0010n\u001a\u00020m2\u0006\u00102\u001a\u00020m8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR*\u0010u\u001a\u00020t2\u0006\u00102\u001a\u00020t8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR,\u0010|\u001a\u00020{2\u0006\u00102\u001a\u00020{8\u0007@GX\u0087\u000e¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R:\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020-0e2\f\u00102\u001a\b\u0012\u0004\u0012\u00020-0e8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010h\u001a\u0005\b\u0083\u0001\u0010j\"\u0005\b\u0084\u0001\u0010lR%\u0010\u0085\u0001\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u0015\"\u0004\bT\u0010]R:\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060e2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00060e8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0086\u0001\u0010h\u001a\u0005\b\u0087\u0001\u0010j\"\u0005\b\u0088\u0001\u0010l"}, d2 = {"Lbr/com/xpinc/mobile/soma/mygoalprojection/SomaXpMyGoalProjectionChartView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtilsCompanion", "(Landroid/util/AttributeSet;)V", "", "ColorUtils", "(Z)V", "ToggleMessage", "()V", "WakelockPlusApiCompanion", "Messages_gKt", "I", "ToggleMessageCompanion", "Lbr/com/xpinc/mobile/soma/mygoalprojection/databinding/ViewSomaXpMyGoalProjectionChartBinding;", "Lbr/com/xpinc/mobile/soma/mygoalprojection/databinding/ViewSomaXpMyGoalProjectionChartBinding;", "FlutterError", "Lkotlin/Function0;", "onReminderButtonClick", "Lkotlin/jvm/functions/Function0;", "getOnReminderButtonClick", "()Lkotlin/jvm/functions/Function0;", "setOnReminderButtonClick", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function1;", "Landroid/view/View;", "Lkotlin/ParameterName;", "onInfoButtonClick", "Lkotlin/jvm/functions/Function1;", "getOnInfoButtonClick", "()Lkotlin/jvm/functions/Function1;", "setOnInfoButtonClick", "(Lkotlin/jvm/functions/Function1;)V", "onDisclaimerClick", "getOnDisclaimerClick", "setOnDisclaimerClick", "", "WakelockPlusApiCompanioncodec2", "Ljava/lang/String;", "(Ljava/lang/String;)V", "IsEnabledMessageCompanion", "value", "projectionDescription", "getProjectionDescription", "()Ljava/lang/String;", "setProjectionDescription", "Landroid/text/SpannableStringBuilder;", "spannableProjectionDescription", "Landroid/text/SpannableStringBuilder;", "getSpannableProjectionDescription", "()Landroid/text/SpannableStringBuilder;", "setSpannableProjectionDescription", "(Landroid/text/SpannableStringBuilder;)V", "projectionInputValue", "getProjectionInputValue", "setProjectionInputValue", "notificationTargetValue", "getNotificationTargetValue", "setNotificationTargetValue", "notificationBaseValue", "getNotificationBaseValue", "setNotificationBaseValue", "filterComponentLabels", "Z", "getFilterComponentLabels", "()Z", "setFilterComponentLabels", "Landroid/graphics/drawable/Drawable;", "underGraphicDividerBackground", "Landroid/graphics/drawable/Drawable;", "getUnderGraphicDividerBackground", "()Landroid/graphics/drawable/Drawable;", "setUnderGraphicDividerBackground", "(Landroid/graphics/drawable/Drawable;)V", "_CREATION", "IsEnabledMessage", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApi", "WakelockPlusApiCompanionExternalSyntheticLambda1", "disclaimerText", "getDisclaimerText", "setDisclaimerText", "WakelockPlusApiCodec", "ArtificialStackFrames", "(I)V", "notificationTargetBackground", "getNotificationTargetBackground", "()I", "setNotificationTargetBackground", "notificationBaseBackground", "getNotificationBaseBackground", "setNotificationBaseBackground", "", "", "chartData", "Ljava/util/List;", "getChartData", "()Ljava/util/List;", "setChartData", "(Ljava/util/List;)V", "Lbr/com/xp/xpcharts/chart/adapter/ChartAdapter;", "chartAdapter", "Lbr/com/xp/xpcharts/chart/adapter/ChartAdapter;", "getChartAdapter", "()Lbr/com/xp/xpcharts/chart/adapter/ChartAdapter;", "setChartAdapter", "(Lbr/com/xp/xpcharts/chart/adapter/ChartAdapter;)V", "Lbr/com/xp/xpcharts/chart/guide/GuideLineAdapter;", "guideLineAdapter", "Lbr/com/xp/xpcharts/chart/guide/GuideLineAdapter;", "getGuideLineAdapter", "()Lbr/com/xp/xpcharts/chart/guide/GuideLineAdapter;", "setGuideLineAdapter", "(Lbr/com/xp/xpcharts/chart/guide/GuideLineAdapter;)V", "Lbr/com/xpinc/mobile/soma/mygoalprojection/SomaXpIntervalAdapter;", "intervalAdapter", "Lbr/com/xpinc/mobile/soma/mygoalprojection/SomaXpIntervalAdapter;", "getIntervalAdapter", "()Lbr/com/xpinc/mobile/soma/mygoalprojection/SomaXpIntervalAdapter;", "setIntervalAdapter", "(Lbr/com/xpinc/mobile/soma/mygoalprojection/SomaXpIntervalAdapter;)V", "intervalData", "getIntervalData", "setIntervalData", "ICustomTabsCallback", "chartLinesColors", "getChartLinesColors", "setChartLinesColors"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpMyGoalProjectionChartView extends ConstraintLayout {
    private static int ICustomTabsCallback = 0;
    private static int _BOUNDARY = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private String WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private ViewSomaXpMyGoalProjectionChartBinding FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int ICustomTabsCallback;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private int ArtificialStackFrames;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private int ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private boolean Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private int WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private String WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private String ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private String IsEnabledMessage;
    private ChartAdapter chartAdapter;
    private List<float[]> chartData;
    private List<Integer> chartLinesColors;
    private String disclaimerText;
    private boolean filterComponentLabels;
    private GuideLineAdapter guideLineAdapter;
    private SomaXpIntervalAdapter intervalAdapter;
    private List<String> intervalData;
    private int notificationBaseBackground;
    private String notificationBaseValue;
    private int notificationTargetBackground;
    private String notificationTargetValue;
    private Function0<Unit> onDisclaimerClick;
    private Function1<? super View, Unit> onInfoButtonClick;
    private Function0<Unit> onReminderButtonClick;
    private String projectionDescription;
    private String projectionInputValue;
    private SpannableStringBuilder spannableProjectionDescription;
    private Drawable underGraphicDividerBackground;

    public static /* synthetic */ Object ColorUtils(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i2;
        int i9 = ~(i7 | i8);
        int i10 = ~i5;
        int i11 = ~(i10 | i8);
        int i12 = i9 | i11 | (~(i4 | i5 | i2));
        int i13 = i7 | i10;
        int i14 = i9 | (~i13) | i11;
        int i15 = (~(i2 | i5)) | (~(i13 | i8)) | (~(i4 | i2));
        int i16 = i4 + i5 + i + ((-298151579) * i3) + ((-427515960) * i6);
        int i17 = i16 * i16;
        int i18 = (i4 * (-431502880)) + 875560960 + ((-431502880) * i5) + ((-1881159201) * i12) + ((-532648894) * i14) + (1881159201 * i15) + (1449656320 * i) + ((-16252928) * i3) + (423624704 * i6) + (1109590016 * i17);
        int i19 = ((i4 * (-2003555040)) - 1632655964) + (i5 * (-2003555040)) + (i12 * (-423)) + (i14 * 846) + (i15 * 423) + (i * (-2003554617)) + (i3 * 1812671363) + (i6 * (-1519508360)) + (i17 * (-1288372224));
        int i20 = i18 + (i19 * i19 * (-1796407296));
        if (i20 == 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i20 != 2) {
            if (i20 != 3) {
                return i20 != 4 ? i20 != 5 ? IsEnabledMessage(objArr) : FlutterError(objArr) : ColorUtils(objArr);
            }
            View view = (View) objArr[0];
            int i21 = 2 % 2;
            int i22 = _BOUNDARY + 71;
            ICustomTabsCallback = i22 % 128;
            int i23 = i22 % 2;
            Unit unitColorUtilsCompanion = ColorUtilsCompanion(view);
            int i24 = _BOUNDARY + 55;
            ICustomTabsCallback = i24 % 128;
            int i25 = i24 % 2;
            return unitColorUtilsCompanion;
        }
        SomaXpMyGoalProjectionChartView somaXpMyGoalProjectionChartView = (SomaXpMyGoalProjectionChartView) objArr[0];
        String str = (String) objArr[1];
        int i26 = 2 % 2;
        int i27 = _BOUNDARY;
        int i28 = i27 + 55;
        ICustomTabsCallback = i28 % 128;
        int i29 = i28 % 2;
        somaXpMyGoalProjectionChartView.WakelockPlusApiCompanion = str;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = somaXpMyGoalProjectionChartView.FlutterError;
        if (viewSomaXpMyGoalProjectionChartBinding == null) {
            int i30 = i27 + 47;
            ICustomTabsCallback = i30 % 128;
            int i31 = i30 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpMyGoalProjectionChartBinding = null;
        }
        viewSomaXpMyGoalProjectionChartBinding.WakelockPlusApiCodec.setText(str);
        return null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpMyGoalProjectionChartView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = ICustomTabsCallback + 125;
            _BOUNDARY = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 96 / 0;
            }
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i6 = _BOUNDARY + 23;
            ICustomTabsCallback = i6 % 128;
            int i7 = i6 % 2;
            i = R.attr.ColorUtilsCompanion;
        }
        if ((i3 & 8) != 0) {
            i2 = R.style.IsEnabledMessageCompanion;
            int i8 = _BOUNDARY + 49;
            ICustomTabsCallback = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 2 % 2;
            }
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpMyGoalProjectionChartView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = i;
        this.ColorUtilsCompanion = i2;
        this.onReminderButtonClick = new Function0() { // from class: br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 105;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                Unit unitFlutterError = SomaXpMyGoalProjectionChartView.FlutterError();
                int i6 = ColorUtilsCompanion + 69;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return unitFlutterError;
            }
        };
        this.onInfoButtonClick = new SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4();
        this.onDisclaimerClick = new Function0() { // from class: br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 115;
                IsEnabledMessageCompanion = i4 % 128;
                Object obj = null;
                if (i4 % 2 != 0) {
                    SomaXpMyGoalProjectionChartView.IsEnabledMessage();
                    obj.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessage = SomaXpMyGoalProjectionChartView.IsEnabledMessage();
                int i5 = IsEnabledMessage + 111;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessage;
                }
                obj.hashCode();
                throw null;
            }
        };
        this.IsEnabledMessageCompanion = ExtentionsKt.FlutterError(context);
        this.projectionDescription = ExtentionsKt.FlutterError(context);
        this.projectionInputValue = ExtentionsKt.FlutterError(context);
        this.notificationTargetValue = ExtentionsKt.FlutterError(context);
        this.notificationBaseValue = ExtentionsKt.FlutterError(context);
        this.underGraphicDividerBackground = ContextCompat.getDrawable(context, R.drawable.IsEnabledMessage);
        this.IsEnabledMessage = ExtentionsKt.FlutterError(context);
        this.WakelockPlusApi = ExtentionsKt.FlutterError(context);
        this.ToggleMessage = ExtentionsKt.FlutterError(context);
        this.disclaimerText = ExtentionsKt.FlutterError(context);
        this.Messages_gKt = true;
        this.WakelockPlusApiCompanion = ExtentionsKt.FlutterError(context);
        this.ToggleMessageCompanion = -1;
        this.ArtificialStackFrames = -1;
        this.WakelockPlusApiCodec = -1;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = -1;
        this.WakelockPlusApiCompanioncodec2 = -1;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1;
        this.notificationTargetBackground = -1;
        this.notificationBaseBackground = -1;
        this.chartAdapter = new MultipleLineChartAdapter();
        this.guideLineAdapter = new GuideLineAdapter();
        this.intervalAdapter = new SomaXpIntervalAdapter();
        this.intervalData = CollectionsKt.emptyList();
        this.ICustomTabsCallback = 5;
        this.chartLinesColors = CollectionsKt.emptyList();
        this.FlutterError = ViewSomaXpMyGoalProjectionChartBinding.FlutterError(br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(context), this);
        ColorUtilsCompanion(attributeSet);
    }

    private static final Unit IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 111;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = _BOUNDARY + 3;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 115;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(view, "");
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(view, "");
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtils() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 81;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            int i4 = 36 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SomaXpMyGoalProjectionChartView somaXpMyGoalProjectionChartView = (SomaXpMyGoalProjectionChartView) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = _BOUNDARY;
        int i3 = i2 + 83;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        somaXpMyGoalProjectionChartView.IsEnabledMessageCompanion = str;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = somaXpMyGoalProjectionChartView.FlutterError;
        if (viewSomaXpMyGoalProjectionChartBinding == null) {
            int i5 = i2 + 77;
            ICustomTabsCallback = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i6 != 0) {
                int i7 = 8 / 0;
            }
            viewSomaXpMyGoalProjectionChartBinding = null;
        }
        viewSomaXpMyGoalProjectionChartBinding.ICustomTabsCallbackStub.setText(str);
        return null;
    }

    public final void setProjectionDescription(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.projectionDescription = str;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = this.FlutterError;
        if (viewSomaXpMyGoalProjectionChartBinding == null) {
            int i2 = ICustomTabsCallback + 105;
            _BOUNDARY = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpMyGoalProjectionChartBinding = null;
        }
        viewSomaXpMyGoalProjectionChartBinding._BOUNDARY.setText(str);
        int i4 = _BOUNDARY + 1;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void setSpannableProjectionDescription(SpannableStringBuilder spannableStringBuilder) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 103;
        _BOUNDARY = i3 % 128;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = null;
        if (i3 % 2 == 0) {
            viewSomaXpMyGoalProjectionChartBinding.hashCode();
            throw null;
        }
        if (spannableStringBuilder != null) {
            this.spannableProjectionDescription = spannableStringBuilder;
            ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding2 = this.FlutterError;
            if (viewSomaXpMyGoalProjectionChartBinding2 == null) {
                int i4 = i2 + 27;
                _BOUNDARY = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                if (i5 == 0) {
                    viewSomaXpMyGoalProjectionChartBinding.hashCode();
                    throw null;
                }
            } else {
                viewSomaXpMyGoalProjectionChartBinding = viewSomaXpMyGoalProjectionChartBinding2;
            }
            viewSomaXpMyGoalProjectionChartBinding._BOUNDARY.setText(this.spannableProjectionDescription);
        }
    }

    public final void setProjectionInputValue(String str) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 21;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.projectionInputValue = str;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = this.FlutterError;
        if (viewSomaXpMyGoalProjectionChartBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ICustomTabsCallback + 79;
            _BOUNDARY = i4 % 128;
            int i5 = i4 % 2;
            viewSomaXpMyGoalProjectionChartBinding = null;
        }
        viewSomaXpMyGoalProjectionChartBinding._CREATION.setText(str);
    }

    public final void setNotificationTargetValue(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.notificationTargetValue = str;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = this.FlutterError;
        if (viewSomaXpMyGoalProjectionChartBinding == null) {
            int i2 = _BOUNDARY + 105;
            ICustomTabsCallback = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpMyGoalProjectionChartBinding = null;
        }
        viewSomaXpMyGoalProjectionChartBinding.IsEnabledMessage.setText(str);
        int i4 = _BOUNDARY + 51;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setNotificationBaseValue(String str) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 53;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.notificationBaseValue = str;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = this.FlutterError;
        Object obj = null;
        if (viewSomaXpMyGoalProjectionChartBinding == null) {
            int i4 = ICustomTabsCallback + 17;
            _BOUNDARY = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 == 0) {
                throw null;
            }
            viewSomaXpMyGoalProjectionChartBinding = null;
        }
        viewSomaXpMyGoalProjectionChartBinding.ColorUtilsCompanion.setText(str);
        int i6 = ICustomTabsCallback + 15;
        _BOUNDARY = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setFilterComponentLabels(boolean z) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 11;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        this.filterComponentLabels = z;
        if (z) {
            int i5 = i3 + 71;
            _BOUNDARY = i5 % 128;
            int i6 = i5 % 2;
            ColorUtilsCompanion();
            if (i6 == 0) {
                throw null;
            }
        }
    }

    public final void setUnderGraphicDividerBackground(Drawable drawable) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 71;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        this.underGraphicDividerBackground = drawable;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = this.FlutterError;
        if (viewSomaXpMyGoalProjectionChartBinding == null) {
            int i5 = i2 + 69;
            _BOUNDARY = i5 % 128;
            int i6 = i5 % 2;
            viewSomaXpMyGoalProjectionChartBinding = null;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i6 == 0) {
                throw null;
            }
        }
        viewSomaXpMyGoalProjectionChartBinding.ICustomTabsCallback_Parcel.setBackground(drawable);
    }

    private final void IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        this.IsEnabledMessage = str;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = this.FlutterError;
        if (viewSomaXpMyGoalProjectionChartBinding == null) {
            int i2 = _BOUNDARY + 55;
            ICustomTabsCallback = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpMyGoalProjectionChartBinding = null;
        }
        viewSomaXpMyGoalProjectionChartBinding.ICustomTabsCallbackDefault.setSubtitleText(str);
        int i4 = _BOUNDARY + 61;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 32 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SomaXpMyGoalProjectionChartView somaXpMyGoalProjectionChartView = (SomaXpMyGoalProjectionChartView) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 79;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        somaXpMyGoalProjectionChartView.WakelockPlusApi = str;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = somaXpMyGoalProjectionChartView.FlutterError;
        if (viewSomaXpMyGoalProjectionChartBinding == null) {
            int i5 = i2 + 119;
            _BOUNDARY = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i6 == 0) {
                throw null;
            }
            viewSomaXpMyGoalProjectionChartBinding = null;
        }
        viewSomaXpMyGoalProjectionChartBinding.ICustomTabsCallback.setSubtitleText(str);
        return null;
    }

    private final void IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = _BOUNDARY;
        int i3 = i2 + 89;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 != 0) {
            this.ToggleMessage = str;
            throw null;
        }
        this.ToggleMessage = str;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = this.FlutterError;
        if (viewSomaXpMyGoalProjectionChartBinding == null) {
            int i4 = i2 + 23;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpMyGoalProjectionChartBinding = null;
        }
        viewSomaXpMyGoalProjectionChartBinding.WakelockPlusApiCompanionExternalSyntheticLambda1.setText(str);
        int i6 = ICustomTabsCallback + 115;
        _BOUNDARY = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    public final void setDisclaimerText(String str) {
        int i = 2 % 2;
        this.disclaimerText = str;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = this.FlutterError;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding2 = null;
        if (viewSomaXpMyGoalProjectionChartBinding == null) {
            int i2 = ICustomTabsCallback + 29;
            _BOUNDARY = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewSomaXpMyGoalProjectionChartBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpMyGoalProjectionChartBinding = null;
        }
        viewSomaXpMyGoalProjectionChartBinding.WakelockPlusApi.setText(str);
        if (str == null) {
            ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding3 = this.FlutterError;
            if (viewSomaXpMyGoalProjectionChartBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewSomaXpMyGoalProjectionChartBinding3 = null;
            }
            LinkText linkText = viewSomaXpMyGoalProjectionChartBinding3.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(linkText, "");
            ViewExtentionKt.IsEnabledMessageCompanion(linkText);
            ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding4 = this.FlutterError;
            if (viewSomaXpMyGoalProjectionChartBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                viewSomaXpMyGoalProjectionChartBinding2 = viewSomaXpMyGoalProjectionChartBinding4;
            }
            ImageView imageView = viewSomaXpMyGoalProjectionChartBinding2.WakelockPlusApiCompanion;
            Intrinsics.checkNotNullExpressionValue(imageView, "");
            ViewExtentionKt.IsEnabledMessageCompanion(imageView);
            return;
        }
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding5 = this.FlutterError;
        if (viewSomaXpMyGoalProjectionChartBinding5 == null) {
            int i3 = _BOUNDARY + 85;
            ICustomTabsCallback = i3 % 128;
            if (i3 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i4 = 41 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            viewSomaXpMyGoalProjectionChartBinding5 = null;
        }
        LinkText linkText2 = viewSomaXpMyGoalProjectionChartBinding5.WakelockPlusApi;
        Intrinsics.checkNotNullExpressionValue(linkText2, "");
        ViewExtentionKt.FlutterError(linkText2);
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding6 = this.FlutterError;
        if (viewSomaXpMyGoalProjectionChartBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            viewSomaXpMyGoalProjectionChartBinding2 = viewSomaXpMyGoalProjectionChartBinding6;
        }
        ImageView imageView2 = viewSomaXpMyGoalProjectionChartBinding2.WakelockPlusApiCompanion;
        Intrinsics.checkNotNullExpressionValue(imageView2, "");
        ViewExtentionKt.FlutterError(imageView2);
    }

    private final void IsEnabledMessage(boolean z) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 77;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            this.Messages_gKt = z;
            ColorUtils(new Object[]{this, Boolean.valueOf(z)}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -1845466209, 1845466214, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
        } else {
            this.Messages_gKt = z;
            ColorUtils(new Object[]{this, Boolean.valueOf(z)}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -1845466209, 1845466214, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private final void Messages_gKt(int i) {
        int i2 = 2 % 2;
        this.ToggleMessageCompanion = i;
        if (-1 != i) {
            int i3 = _BOUNDARY + 105;
            ICustomTabsCallback = i3 % 128;
            ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = null;
            if (i3 % 2 != 0) {
                throw null;
            }
            ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding2 = this.FlutterError;
            if (viewSomaXpMyGoalProjectionChartBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewSomaXpMyGoalProjectionChartBinding2 = null;
            }
            viewSomaXpMyGoalProjectionChartBinding2.ICustomTabsCallbackStub.setTextColor(i);
            ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding3 = this.FlutterError;
            if (viewSomaXpMyGoalProjectionChartBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewSomaXpMyGoalProjectionChartBinding3 = null;
            }
            viewSomaXpMyGoalProjectionChartBinding3._BOUNDARY.setTextColor(i);
            ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding4 = this.FlutterError;
            if (viewSomaXpMyGoalProjectionChartBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewSomaXpMyGoalProjectionChartBinding4 = null;
            }
            viewSomaXpMyGoalProjectionChartBinding4._CREATION.setTextColor(i);
            ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding5 = this.FlutterError;
            if (viewSomaXpMyGoalProjectionChartBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewSomaXpMyGoalProjectionChartBinding5 = null;
            }
            viewSomaXpMyGoalProjectionChartBinding5.WakelockPlusApiCompanionExternalSyntheticLambda1.setTextColor(i);
            ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding6 = this.FlutterError;
            if (viewSomaXpMyGoalProjectionChartBinding6 == null) {
                int i4 = ICustomTabsCallback + 99;
                _BOUNDARY = i4 % 128;
                if (i4 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    viewSomaXpMyGoalProjectionChartBinding.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i5 = ICustomTabsCallback + 29;
                _BOUNDARY = i5 % 128;
                int i6 = i5 % 2;
                viewSomaXpMyGoalProjectionChartBinding6 = null;
            }
            viewSomaXpMyGoalProjectionChartBinding6.WakelockPlusApiCodec.setTextColor(i);
            ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding7 = this.FlutterError;
            if (viewSomaXpMyGoalProjectionChartBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i7 = _BOUNDARY + 117;
                ICustomTabsCallback = i7 % 128;
                int i8 = i7 % 2;
                viewSomaXpMyGoalProjectionChartBinding7 = null;
            }
            viewSomaXpMyGoalProjectionChartBinding7.ICustomTabsCallback.setSubtitleTextColor(i);
            ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding8 = this.FlutterError;
            if (viewSomaXpMyGoalProjectionChartBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewSomaXpMyGoalProjectionChartBinding8 = null;
            }
            viewSomaXpMyGoalProjectionChartBinding8.ICustomTabsCallbackDefault.setSubtitleTextColor(i);
            ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding9 = this.FlutterError;
            if (viewSomaXpMyGoalProjectionChartBinding9 == null) {
                int i9 = _BOUNDARY + 3;
                ICustomTabsCallback = i9 % 128;
                int i10 = i9 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                viewSomaXpMyGoalProjectionChartBinding = viewSomaXpMyGoalProjectionChartBinding9;
            }
            viewSomaXpMyGoalProjectionChartBinding.WakelockPlusApi.setTextColor(i);
        }
    }

    private final void WakelockPlusApiCompanion(int i) {
        int i2 = 2 % 2;
        this.ArtificialStackFrames = i;
        if (-1 != i) {
            ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = this.FlutterError;
            ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding2 = null;
            if (viewSomaXpMyGoalProjectionChartBinding == null) {
                int i3 = ICustomTabsCallback + 35;
                _BOUNDARY = i3 % 128;
                if (i3 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    viewSomaXpMyGoalProjectionChartBinding2.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewSomaXpMyGoalProjectionChartBinding = null;
            }
            ImageView imageView = viewSomaXpMyGoalProjectionChartBinding.Messages_gKt;
            Intrinsics.checkNotNullExpressionValue(imageView, "");
            br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(imageView, i);
            ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding3 = this.FlutterError;
            if (viewSomaXpMyGoalProjectionChartBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewSomaXpMyGoalProjectionChartBinding3 = null;
            }
            viewSomaXpMyGoalProjectionChartBinding3.WakelockPlusApiCodec.setIconTint(ColorStateList.valueOf(i));
            ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding4 = this.FlutterError;
            if (viewSomaXpMyGoalProjectionChartBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i4 = ICustomTabsCallback + 61;
                _BOUNDARY = i4 % 128;
                int i5 = i4 % 2;
            } else {
                viewSomaXpMyGoalProjectionChartBinding2 = viewSomaXpMyGoalProjectionChartBinding4;
            }
            viewSomaXpMyGoalProjectionChartBinding2.WakelockPlusApi.setIconColor(i);
            int i6 = _BOUNDARY + 5;
            ICustomTabsCallback = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    private final void FlutterError(int i) {
        int i2 = 2 % 2;
        int i3 = _BOUNDARY;
        int i4 = i3 + 17;
        ICustomTabsCallback = i4 % 128;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = null;
        if (i4 % 2 != 0) {
            this.WakelockPlusApiCodec = i;
            throw null;
        }
        this.WakelockPlusApiCodec = i;
        if (-1 != i) {
            ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding2 = this.FlutterError;
            if (viewSomaXpMyGoalProjectionChartBinding2 == null) {
                int i5 = i3 + 119;
                ICustomTabsCallback = i5 % 128;
                int i6 = i5 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                if (i6 != 0) {
                    throw null;
                }
            } else {
                viewSomaXpMyGoalProjectionChartBinding = viewSomaXpMyGoalProjectionChartBinding2;
            }
            viewSomaXpMyGoalProjectionChartBinding.ArtificialStackFrames.setBackgroundColor(i);
            int i7 = ICustomTabsCallback + 85;
            _BOUNDARY = i7 % 128;
            int i8 = i7 % 2;
        }
    }

    private final void IsEnabledMessageCompanion(int i) {
        int i2 = 2 % 2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i;
        if (-1 != i) {
            ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = this.FlutterError;
            if (viewSomaXpMyGoalProjectionChartBinding == null) {
                int i3 = ICustomTabsCallback + 125;
                _BOUNDARY = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                if (i4 == 0) {
                    throw null;
                }
                viewSomaXpMyGoalProjectionChartBinding = null;
            }
            viewSomaXpMyGoalProjectionChartBinding.ICustomTabsCallbackDefault.setBulletColor(i);
            int i5 = ICustomTabsCallback + 93;
            _BOUNDARY = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 3 % 3;
            }
        }
    }

    private final void ColorUtils(int i) {
        int i2 = 2 % 2;
        int i3 = _BOUNDARY + 61;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        this.WakelockPlusApiCompanioncodec2 = i;
        if (-1 != i) {
            ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = this.FlutterError;
            if (viewSomaXpMyGoalProjectionChartBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewSomaXpMyGoalProjectionChartBinding = null;
            }
            viewSomaXpMyGoalProjectionChartBinding.ICustomTabsCallback.setBulletColor(i);
        }
        int i5 = _BOUNDARY + 23;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
    }

    private final void ColorUtilsCompanion(int i) {
        int i2 = 2 % 2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = this.FlutterError;
        Object obj = null;
        if (viewSomaXpMyGoalProjectionChartBinding == null) {
            int i3 = ICustomTabsCallback + 17;
            _BOUNDARY = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i4 == 0) {
                obj.hashCode();
                throw null;
            }
            viewSomaXpMyGoalProjectionChartBinding = null;
        }
        viewSomaXpMyGoalProjectionChartBinding.ToggleMessageCompanion.setFillColor(i);
        int i5 = _BOUNDARY + 15;
        ICustomTabsCallback = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setNotificationTargetBackground(int i) {
        int i2 = 2 % 2;
        this.notificationTargetBackground = i;
        if (-1 != i) {
            int i3 = ICustomTabsCallback + 93;
            _BOUNDARY = i3 % 128;
            int i4 = i3 % 2;
            ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = this.FlutterError;
            if (viewSomaXpMyGoalProjectionChartBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i5 = ICustomTabsCallback + 61;
                _BOUNDARY = i5 % 128;
                int i6 = i5 % 2;
                viewSomaXpMyGoalProjectionChartBinding = null;
            }
            viewSomaXpMyGoalProjectionChartBinding.IsEnabledMessage.setBadgeBackgroundColor(i);
            int i7 = _BOUNDARY + 71;
            ICustomTabsCallback = i7 % 128;
            int i8 = i7 % 2;
        }
        int i9 = _BOUNDARY + 33;
        ICustomTabsCallback = i9 % 128;
        if (i9 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setNotificationBaseBackground(int r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            r3.notificationBaseBackground = r4
            r1 = -1
            if (r1 == r4) goto L32
            int r1 = br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView._BOUNDARY
            int r1 = r1 + 105
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView.ICustomTabsCallback = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1a
            br.com.xpinc.mobile.soma.mygoalprojection.databinding.ViewSomaXpMyGoalProjectionChartBinding r1 = r3.FlutterError
            r2 = 0
            int r2 = r2 / r2
            if (r1 != 0) goto L24
            goto L1e
        L1a:
            br.com.xpinc.mobile.soma.mygoalprojection.databinding.ViewSomaXpMyGoalProjectionChartBinding r1 = r3.FlutterError
            if (r1 != 0) goto L24
        L1e:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        L24:
            com.xpinc.soma.typography.SomaBadgeNotification r1 = r1.ColorUtilsCompanion
            r1.setBadgeBackgroundColor(r4)
            int r4 = br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView._BOUNDARY
            int r4 = r4 + 81
            int r1 = r4 % 128
            br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView.ICustomTabsCallback = r1
            int r4 = r4 % r0
        L32:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView.setNotificationBaseBackground(int):void");
    }

    public final void setChartData(List<float[]> list) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 79;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        this.chartData = list;
        if (list == null) {
            int i5 = i2 + 71;
            _BOUNDARY = i5 % 128;
            int i6 = i5 % 2;
            IsEnabledMessage(false);
            return;
        }
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = this.FlutterError;
        MultipleLineChartAdapter multipleLineChartAdapter = null;
        if (viewSomaXpMyGoalProjectionChartBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpMyGoalProjectionChartBinding = null;
        }
        if (viewSomaXpMyGoalProjectionChartBinding.ToggleMessageCompanion.getAdapter() == null) {
            ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding2 = this.FlutterError;
            if (viewSomaXpMyGoalProjectionChartBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewSomaXpMyGoalProjectionChartBinding2 = null;
            }
            viewSomaXpMyGoalProjectionChartBinding2.ToggleMessageCompanion.setAdapter(new MultipleLineChartAdapter());
        }
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding3 = this.FlutterError;
        if (viewSomaXpMyGoalProjectionChartBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpMyGoalProjectionChartBinding3 = null;
        }
        ChartAdapter adapter = viewSomaXpMyGoalProjectionChartBinding3.ToggleMessageCompanion.getAdapter();
        if (adapter instanceof MultipleLineChartAdapter) {
            int i7 = _BOUNDARY + 37;
            ICustomTabsCallback = i7 % 128;
            if (i7 % 2 != 0) {
                throw null;
            }
            multipleLineChartAdapter = (MultipleLineChartAdapter) adapter;
        }
        if (multipleLineChartAdapter != null) {
            multipleLineChartAdapter.IsEnabledMessageCompanion(list);
        }
    }

    public final void setChartAdapter(ChartAdapter chartAdapter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(chartAdapter, "");
        this.chartAdapter = chartAdapter;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = this.FlutterError;
        if (viewSomaXpMyGoalProjectionChartBinding == null) {
            int i2 = ICustomTabsCallback + 9;
            _BOUNDARY = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpMyGoalProjectionChartBinding = null;
        }
        viewSomaXpMyGoalProjectionChartBinding.ToggleMessageCompanion.setAdapter(chartAdapter);
        int i4 = _BOUNDARY + 55;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 88 / 0;
        }
    }

    public final void setGuideLineAdapter(GuideLineAdapter guideLineAdapter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(guideLineAdapter, "");
        this.guideLineAdapter = guideLineAdapter;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = this.FlutterError;
        if (viewSomaXpMyGoalProjectionChartBinding == null) {
            int i2 = ICustomTabsCallback + 85;
            _BOUNDARY = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 == 0) {
                throw null;
            }
            viewSomaXpMyGoalProjectionChartBinding = null;
        }
        viewSomaXpMyGoalProjectionChartBinding.ToggleMessage.setAdapter(guideLineAdapter);
        int i4 = ICustomTabsCallback + 83;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setIntervalAdapter(br.com.xpinc.mobile.soma.mygoalprojection.SomaXpIntervalAdapter r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView.ICustomTabsCallback
            int r1 = r1 + 113
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView._BOUNDARY = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            r4.intervalAdapter = r5
            br.com.xpinc.mobile.soma.mygoalprojection.databinding.ViewSomaXpMyGoalProjectionChartBinding r1 = r4.FlutterError
            r3 = 88
            int r3 = r3 / 0
            if (r1 != 0) goto L34
            goto L27
        L1e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            r4.intervalAdapter = r5
            br.com.xpinc.mobile.soma.mygoalprojection.databinding.ViewSomaXpMyGoalProjectionChartBinding r1 = r4.FlutterError
            if (r1 != 0) goto L34
        L27:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            int r1 = br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView.ICustomTabsCallback
            int r1 = r1 + 79
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView._BOUNDARY = r2
            int r1 = r1 % r0
            r1 = 0
        L34:
            androidx.recyclerview.widget.RecyclerView r0 = r1.WakelockPlusApiCompanioncodec2
            androidx.recyclerview.widget.RecyclerView$Adapter r5 = (androidx.recyclerview.widget.RecyclerView.Adapter) r5
            r0.setAdapter(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView.setIntervalAdapter(br.com.xpinc.mobile.soma.mygoalprojection.SomaXpIntervalAdapter):void");
    }

    public final void setIntervalData(List<String> list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.intervalData = list;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = this.FlutterError;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding2 = null;
        if (viewSomaXpMyGoalProjectionChartBinding == null) {
            int i2 = _BOUNDARY + 53;
            ICustomTabsCallback = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 29 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            viewSomaXpMyGoalProjectionChartBinding = null;
        }
        if (viewSomaXpMyGoalProjectionChartBinding.WakelockPlusApiCompanioncodec2.getAdapter() == null) {
            ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding3 = this.FlutterError;
            if (viewSomaXpMyGoalProjectionChartBinding3 == null) {
                int i4 = ICustomTabsCallback + 105;
                _BOUNDARY = i4 % 128;
                if (i4 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i5 = 86 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
                viewSomaXpMyGoalProjectionChartBinding3 = null;
            }
            viewSomaXpMyGoalProjectionChartBinding3.WakelockPlusApiCompanioncodec2.setAdapter(new SomaXpIntervalAdapter());
            int i6 = _BOUNDARY + 61;
            ICustomTabsCallback = i6 % 128;
            int i7 = i6 % 2;
        }
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding4 = this.FlutterError;
        if (viewSomaXpMyGoalProjectionChartBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpMyGoalProjectionChartBinding4 = null;
        }
        RecyclerView recyclerView = viewSomaXpMyGoalProjectionChartBinding4.WakelockPlusApiCompanioncodec2;
        recyclerView.setLayoutManager(new FlexboxLayoutManager(recyclerView.getContext()));
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "");
        ((FlexboxLayoutManager) layoutManager).setFlexDirection(0);
        RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager2, "");
        ((FlexboxLayoutManager) layoutManager2).setJustifyContent(3);
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding5 = this.FlutterError;
        if (viewSomaXpMyGoalProjectionChartBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            viewSomaXpMyGoalProjectionChartBinding2 = viewSomaXpMyGoalProjectionChartBinding5;
        }
        RecyclerView.Adapter adapter = viewSomaXpMyGoalProjectionChartBinding2.WakelockPlusApiCompanioncodec2.getAdapter();
        Intrinsics.checkNotNull(adapter, "");
        ((SomaXpIntervalAdapter) adapter).ColorUtils(list);
    }

    private final void IsEnabledMessage(int i) {
        int i2 = 2 % 2;
        int i3 = _BOUNDARY;
        int i4 = i3 + 19;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        this.ICustomTabsCallback = i;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = this.FlutterError;
        Object obj = null;
        if (viewSomaXpMyGoalProjectionChartBinding == null) {
            int i6 = i3 + 9;
            ICustomTabsCallback = i6 % 128;
            if (i6 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpMyGoalProjectionChartBinding = null;
        }
        if (viewSomaXpMyGoalProjectionChartBinding.ToggleMessage.getAdapter() == null) {
            int i7 = _BOUNDARY + 73;
            ICustomTabsCallback = i7 % 128;
            int i8 = i7 % 2;
            ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding2 = this.FlutterError;
            if (viewSomaXpMyGoalProjectionChartBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewSomaXpMyGoalProjectionChartBinding2 = null;
            }
            viewSomaXpMyGoalProjectionChartBinding2.ToggleMessage.setAdapter(new GuideLineAdapter());
        }
        ArrayList arrayList = new ArrayList();
        int i9 = i;
        while (i9 > 0) {
            int i10 = _BOUNDARY + 9;
            ICustomTabsCallback = i10 % 128;
            if (i10 % 2 != 0) {
                arrayList.add(" ");
                i9 += 118;
            } else {
                arrayList.add(" ");
                i9--;
            }
        }
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding3 = this.FlutterError;
        if (viewSomaXpMyGoalProjectionChartBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpMyGoalProjectionChartBinding3 = null;
        }
        GuideLineAdapter adapter = viewSomaXpMyGoalProjectionChartBinding3.ToggleMessage.getAdapter();
        if (adapter != null) {
            int i11 = ICustomTabsCallback + 73;
            _BOUNDARY = i11 % 128;
            if (i11 % 2 != 0) {
                adapter.IsEnabledMessage(i, arrayList);
            } else {
                adapter.IsEnabledMessage(i, arrayList);
                obj.hashCode();
                throw null;
            }
        }
    }

    public final void setChartLinesColors(List<Integer> list) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 15;
        ICustomTabsCallback = i2 % 128;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(list, "");
            this.chartLinesColors = list;
            throw null;
        }
        Intrinsics.checkNotNullParameter(list, "");
        this.chartLinesColors = list;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding2 = this.FlutterError;
        if (viewSomaXpMyGoalProjectionChartBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = ICustomTabsCallback + 105;
            _BOUNDARY = i3 % 128;
            int i4 = i3 % 2;
        } else {
            viewSomaXpMyGoalProjectionChartBinding = viewSomaXpMyGoalProjectionChartBinding2;
        }
        viewSomaXpMyGoalProjectionChartBinding.ToggleMessageCompanion.setColorList(list);
    }

    private final void ColorUtilsCompanion(AttributeSet p0) {
        int i = 2 % 2;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(p0, R.styleable.IResultReceiverStubProxy, this.ColorUtils, this.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ActivityViewModelLazyKtviewModels4);
        if (string != null) {
            ColorUtils(new Object[]{this, string}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -2139846572, 2139846573, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.ActivityViewModelLazyKtviewModelsfactoryPromise1);
        if (string2 != null) {
            setProjectionDescription(string2);
        }
        String string3 = typedArrayObtainStyledAttributes.getString(R.styleable.ActivityViewModelLazyKtviewModelsfactoryPromise2);
        if (string3 != null) {
            setProjectionInputValue(string3);
        }
        String string4 = typedArrayObtainStyledAttributes.getString(R.styleable.ActivityViewModelLazyKt);
        if (string4 != null) {
            setNotificationTargetValue(string4);
            int i2 = _BOUNDARY + 107;
            ICustomTabsCallback = i2 % 128;
            int i3 = i2 % 2;
        }
        String string5 = typedArrayObtainStyledAttributes.getString(R.styleable.ResultReceiver1);
        if (string5 != null) {
            int i4 = _BOUNDARY + 67;
            ICustomTabsCallback = i4 % 128;
            if (i4 % 2 != 0) {
                setNotificationBaseValue(string5);
                int i5 = 58 / 0;
            } else {
                setNotificationBaseValue(string5);
            }
        }
        String string6 = typedArrayObtainStyledAttributes.getString(R.styleable.Api34Impl);
        if (string6 != null) {
            int i6 = _BOUNDARY + 1;
            ICustomTabsCallback = i6 % 128;
            int i7 = i6 % 2;
            IsEnabledMessageCompanion(string6);
        }
        String string7 = typedArrayObtainStyledAttributes.getString(R.styleable.BackEventCompatSwipeEdge);
        if (string7 != null) {
            ColorUtils(new Object[]{this, string7}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 1247526820, -1247526820, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
        }
        String string8 = typedArrayObtainStyledAttributes.getString(R.styleable.BackEventCompat);
        if (string8 != null) {
            int i8 = ICustomTabsCallback + 123;
            _BOUNDARY = i8 % 128;
            int i9 = i8 % 2;
            IsEnabledMessage(string8);
        }
        String string9 = typedArrayObtainStyledAttributes.getString(R.styleable.Api26Impl);
        if (string9 != null) {
            int i10 = _BOUNDARY + 59;
            ICustomTabsCallback = i10 % 128;
            if (i10 % 2 != 0) {
                ColorUtils(new Object[]{this, string9}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 230910648, -230910646, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
                throw null;
            }
            ColorUtils(new Object[]{this, string9}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 230910648, -230910646, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
        }
        setDisclaimerText(typedArrayObtainStyledAttributes.getString(R.styleable.ResultReceiverMyRunnable));
        Messages_gKt(typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityViewModelLazyKtviewModels3, -1));
        WakelockPlusApiCompanion(typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityViewModelLazyKtviewModels2, -1));
        FlutterError(typedArrayObtainStyledAttributes.getColor(R.styleable.ResultReceiver, -1));
        IsEnabledMessageCompanion(typedArrayObtainStyledAttributes.getColor(R.styleable.IResultReceiver2_Parcel, -1));
        ColorUtils(typedArrayObtainStyledAttributes.getColor(R.styleable.IResultReceiver2StubProxy, -1));
        ColorUtilsCompanion(typedArrayObtainStyledAttributes.getColor(R.styleable.IResultReceiver2Default, -1));
        setNotificationTargetBackground(typedArrayObtainStyledAttributes.getColor(R.styleable.ResultReceiverMyResultReceiver, -1));
        setNotificationBaseBackground(typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityViewModelLazyKtviewModels1, -1));
        IsEnabledMessage(typedArrayObtainStyledAttributes.getInteger(R.styleable.IResultReceiver2Stub, 5));
        IsEnabledMessage(typedArrayObtainStyledAttributes.getBoolean(R.styleable.BackEventCompatCompanion, true));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.r8lambda7aKmqYuIF_m7fi95T1aOJxSNE);
        if (drawable != null) {
            setUnderGraphicDividerBackground(drawable);
        }
        ColorUtils(new Object[]{this}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 461075142, -461075138, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
        WakelockPlusApiCompanion();
        typedArrayObtainStyledAttributes.recycle();
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SomaXpMyGoalProjectionChartView somaXpMyGoalProjectionChartView = (SomaXpMyGoalProjectionChartView) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = somaXpMyGoalProjectionChartView.FlutterError;
        if (viewSomaXpMyGoalProjectionChartBinding == null) {
            int i2 = ICustomTabsCallback + 97;
            _BOUNDARY = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpMyGoalProjectionChartBinding = null;
        }
        Group group = viewSomaXpMyGoalProjectionChartBinding.ColorUtils;
        Intrinsics.checkNotNull(group);
        Group group2 = group;
        if (!zBooleanValue) {
            ExtentionsKt.IsEnabledMessage(group2);
            return null;
        }
        int i4 = _BOUNDARY + 109;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{group2}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        int i6 = _BOUNDARY + 33;
        ICustomTabsCallback = i6 % 128;
        if (i6 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SomaXpMyGoalProjectionChartView somaXpMyGoalProjectionChartView = (SomaXpMyGoalProjectionChartView) objArr[0];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 9;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = somaXpMyGoalProjectionChartView.FlutterError;
        if (viewSomaXpMyGoalProjectionChartBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = _BOUNDARY + 45;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
            viewSomaXpMyGoalProjectionChartBinding = null;
        }
        MultipleLineChartViewV2 multipleLineChartViewV2 = viewSomaXpMyGoalProjectionChartBinding.ToggleMessageCompanion;
        multipleLineChartViewV2.setScrubEnabled(true);
        multipleLineChartViewV2.setClipOnScrub(true);
        multipleLineChartViewV2.setCircleEnabled(false);
        multipleLineChartViewV2.setWillNotDraw(false);
        Context context = somaXpMyGoalProjectionChartView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        Integer numValueOf = Integer.valueOf(ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.IsEnabledMessageCompanion));
        Context context2 = somaXpMyGoalProjectionChartView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        somaXpMyGoalProjectionChartView.setChartLinesColors(CollectionsKt.listOf((Object[]) new Integer[]{numValueOf, Integer.valueOf(ContextExtensionKt.IsEnabledMessageCompanion(context2, R.attr.ColorUtils))}));
        int i6 = ICustomTabsCallback + 59;
        _BOUNDARY = i6 % 128;
        int i7 = i6 % 2;
        return null;
    }

    private static final void ColorUtils(SomaXpMyGoalProjectionChartView somaXpMyGoalProjectionChartView) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 57;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpMyGoalProjectionChartView, "");
        somaXpMyGoalProjectionChartView.onReminderButtonClick.invoke();
        int i4 = ICustomTabsCallback + 97;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ToggleMessage(SomaXpMyGoalProjectionChartView somaXpMyGoalProjectionChartView, View view) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 69;
        ICustomTabsCallback = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaXpMyGoalProjectionChartView, "");
            Function1<? super View, Unit> function1 = somaXpMyGoalProjectionChartView.onInfoButtonClick;
            Intrinsics.checkNotNull(view);
            function1.invoke(view);
            throw null;
        }
        Intrinsics.checkNotNullParameter(somaXpMyGoalProjectionChartView, "");
        Function1<? super View, Unit> function12 = somaXpMyGoalProjectionChartView.onInfoButtonClick;
        Intrinsics.checkNotNull(view);
        function12.invoke(view);
        int i3 = ICustomTabsCallback + 17;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessage(SomaXpMyGoalProjectionChartView somaXpMyGoalProjectionChartView) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 29;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaXpMyGoalProjectionChartView, "");
            somaXpMyGoalProjectionChartView.onDisclaimerClick.invoke();
        } else {
            Intrinsics.checkNotNullParameter(somaXpMyGoalProjectionChartView, "");
            somaXpMyGoalProjectionChartView.onDisclaimerClick.invoke();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = this.FlutterError;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding2 = null;
        if (viewSomaXpMyGoalProjectionChartBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpMyGoalProjectionChartBinding = null;
        }
        viewSomaXpMyGoalProjectionChartBinding.WakelockPlusApiCodec.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 49;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    SomaXpMyGoalProjectionChartView.ColorUtils(this.FlutterError, view);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                SomaXpMyGoalProjectionChartView.ColorUtils(this.FlutterError, view);
                int i4 = ColorUtils + 21;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding3 = this.FlutterError;
        if (viewSomaXpMyGoalProjectionChartBinding3 == null) {
            int i2 = _BOUNDARY + 57;
            ICustomTabsCallback = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpMyGoalProjectionChartBinding3 = null;
        }
        viewSomaXpMyGoalProjectionChartBinding3.Messages_gKt.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 51;
                IsEnabledMessage = i5 % 128;
                Object obj = null;
                if (i5 % 2 == 0) {
                    SomaXpMyGoalProjectionChartView.FlutterError(this.IsEnabledMessageCompanion, view);
                    throw null;
                }
                SomaXpMyGoalProjectionChartView.FlutterError(this.IsEnabledMessageCompanion, view);
                int i6 = ColorUtilsCompanion + 63;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        });
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding4 = this.FlutterError;
        if (viewSomaXpMyGoalProjectionChartBinding4 == null) {
            int i4 = _BOUNDARY + 119;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = ICustomTabsCallback + 67;
            _BOUNDARY = i6 % 128;
            int i7 = i6 % 2;
        } else {
            viewSomaXpMyGoalProjectionChartBinding2 = viewSomaXpMyGoalProjectionChartBinding4;
        }
        viewSomaXpMyGoalProjectionChartBinding2.WakelockPlusApi.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessage + 113;
                ColorUtilsCompanion = i9 % 128;
                Object obj = null;
                if (i9 % 2 != 0) {
                    SomaXpMyGoalProjectionChartView.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, view);
                    obj.hashCode();
                    throw null;
                }
                SomaXpMyGoalProjectionChartView.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, view);
                int i10 = IsEnabledMessage + 89;
                ColorUtilsCompanion = i10 % 128;
                if (i10 % 2 != 0) {
                    throw null;
                }
            }
        });
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        ViewSomaXpMyGoalProjectionChartBinding viewSomaXpMyGoalProjectionChartBinding = this.FlutterError;
        if (viewSomaXpMyGoalProjectionChartBinding == null) {
            int i2 = ICustomTabsCallback + 119;
            _BOUNDARY = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = _BOUNDARY + 45;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
            viewSomaXpMyGoalProjectionChartBinding = null;
        }
        Group group = viewSomaXpMyGoalProjectionChartBinding.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(group, "");
        ViewExtentionKt.IsEnabledMessageCompanion(group);
        ImageView imageView = viewSomaXpMyGoalProjectionChartBinding.FlutterError;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        ViewExtentionKt.IsEnabledMessageCompanion(imageView);
        SomaXpSubtitleBulletView somaXpSubtitleBulletView = viewSomaXpMyGoalProjectionChartBinding.ICustomTabsCallbackDefault;
        Intrinsics.checkNotNullExpressionValue(somaXpSubtitleBulletView, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaXpSubtitleBulletView);
        SomaXpSubtitleBulletView somaXpSubtitleBulletView2 = viewSomaXpMyGoalProjectionChartBinding.ICustomTabsCallback;
        Intrinsics.checkNotNullExpressionValue(somaXpSubtitleBulletView2, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaXpSubtitleBulletView2);
        ImageView imageView2 = viewSomaXpMyGoalProjectionChartBinding.WakelockPlusApiCompanion;
        Intrinsics.checkNotNullExpressionValue(imageView2, "");
        ViewExtentionKt.IsEnabledMessageCompanion(imageView2);
        LinkText linkText = viewSomaXpMyGoalProjectionChartBinding.WakelockPlusApi;
        Intrinsics.checkNotNullExpressionValue(linkText, "");
        ViewExtentionKt.IsEnabledMessageCompanion(linkText);
        ImageView imageView3 = viewSomaXpMyGoalProjectionChartBinding.CoroutineDebuggingKt;
        Intrinsics.checkNotNullExpressionValue(imageView3, "");
        ViewExtentionKt.IsEnabledMessageCompanion(imageView3);
        SomaTextView somaTextView = viewSomaXpMyGoalProjectionChartBinding.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaTextView);
        SomaButton somaButton = viewSomaXpMyGoalProjectionChartBinding.WakelockPlusApiCodec;
        Intrinsics.checkNotNullExpressionValue(somaButton, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaButton);
        SomaTextView somaTextView2 = viewSomaXpMyGoalProjectionChartBinding.ICustomTabsCallbackStub;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaTextView2);
        SomaTextView somaTextView3 = viewSomaXpMyGoalProjectionChartBinding._BOUNDARY;
        Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaTextView3);
        SomaTextView somaTextView4 = viewSomaXpMyGoalProjectionChartBinding._CREATION;
        Intrinsics.checkNotNullExpressionValue(somaTextView4, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaTextView4);
        ImageView imageView4 = viewSomaXpMyGoalProjectionChartBinding.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(imageView4, "");
        ViewExtentionKt.IsEnabledMessageCompanion(imageView4);
        ImageView imageView5 = viewSomaXpMyGoalProjectionChartBinding.ICustomTabsCallback_Parcel;
        Intrinsics.checkNotNullExpressionValue(imageView5, "");
        ViewExtentionKt.FlutterError(imageView5);
        Group group2 = viewSomaXpMyGoalProjectionChartBinding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(group2, "");
        ViewExtentionKt.FlutterError(group2);
    }

    public final void setOnReminderButtonClick(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 117;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        this.onReminderButtonClick = function0;
        if (i3 != 0) {
            int i4 = 18 / 0;
        }
        int i5 = ICustomTabsCallback + 13;
        _BOUNDARY = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setOnInfoButtonClick(Function1<? super View, Unit> function1) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 3;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        this.onInfoButtonClick = function1;
        if (i3 == 0) {
            throw null;
        }
        int i4 = ICustomTabsCallback + 13;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setOnDisclaimerClick(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 21;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        this.onDisclaimerClick = function0;
        if (i3 != 0) {
            int i4 = 12 / 0;
        }
    }

    public final Drawable getUnderGraphicDividerBackground() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 21;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        Drawable drawable = this.underGraphicDividerBackground;
        int i5 = i3 + 109;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
        return drawable;
    }

    public final SpannableStringBuilder getSpannableProjectionDescription() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 97;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        SpannableStringBuilder spannableStringBuilder = this.spannableProjectionDescription;
        int i5 = i3 + 45;
        _BOUNDARY = i5 % 128;
        if (i5 % 2 != 0) {
            return spannableStringBuilder;
        }
        throw null;
    }

    public final String getProjectionInputValue() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 47;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        String str = this.projectionInputValue;
        int i5 = i2 + 81;
        _BOUNDARY = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 63 / 0;
        }
        return str;
    }

    public final String getProjectionDescription() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 15;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return this.projectionDescription;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function0<Unit> getOnReminderButtonClick() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 123;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        Function0<Unit> function0 = this.onReminderButtonClick;
        int i5 = i3 + 33;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
        return function0;
    }

    public final Function1<View, Unit> getOnInfoButtonClick() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 19;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return this.onInfoButtonClick;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function0<Unit> getOnDisclaimerClick() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 113;
        int i3 = i2 % 128;
        _BOUNDARY = i3;
        int i4 = i2 % 2;
        Function0<Unit> function0 = this.onDisclaimerClick;
        int i5 = i3 + 79;
        ICustomTabsCallback = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 31 / 0;
        }
        return function0;
    }

    public final String getNotificationTargetValue() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 13;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        String str = this.notificationTargetValue;
        int i5 = i2 + 73;
        _BOUNDARY = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int getNotificationTargetBackground() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 101;
        int i3 = i2 % 128;
        _BOUNDARY = i3;
        int i4 = i2 % 2;
        int i5 = this.notificationTargetBackground;
        int i6 = i3 + 113;
        ICustomTabsCallback = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getNotificationBaseValue() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 61;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            return this.notificationBaseValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getNotificationBaseBackground() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 105;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        int i5 = this.notificationBaseBackground;
        int i6 = i3 + 29;
        _BOUNDARY = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final List<String> getIntervalData() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 87;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.intervalData;
        int i5 = i2 + 3;
        _BOUNDARY = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final SomaXpIntervalAdapter getIntervalAdapter() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 69;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        SomaXpIntervalAdapter somaXpIntervalAdapter = this.intervalAdapter;
        int i4 = i2 + 57;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 82 / 0;
        }
        return somaXpIntervalAdapter;
    }

    public final GuideLineAdapter getGuideLineAdapter() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 45;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return this.guideLineAdapter;
        }
        throw null;
    }

    public final boolean getFilterComponentLabels() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 65;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.filterComponentLabels;
        int i5 = i2 + 29;
        _BOUNDARY = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 22 / 0;
        }
        return z;
    }

    public final String getDisclaimerText() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 105;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        String str = this.disclaimerText;
        if (i3 == 0) {
            int i4 = 86 / 0;
        }
        return str;
    }

    public final List<Integer> getChartLinesColors() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 85;
        int i3 = i2 % 128;
        _BOUNDARY = i3;
        int i4 = i2 % 2;
        List<Integer> list = this.chartLinesColors;
        int i5 = i3 + 75;
        ICustomTabsCallback = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 75 / 0;
        }
        return list;
    }

    public final List<float[]> getChartData() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 107;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        List<float[]> list = this.chartData;
        int i5 = i3 + 69;
        _BOUNDARY = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 12 / 0;
        }
        return list;
    }

    public final ChartAdapter getChartAdapter() {
        int i = 2 % 2;
        int i2 = _BOUNDARY;
        int i3 = i2 + 105;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        ChartAdapter chartAdapter = this.chartAdapter;
        int i5 = i2 + 109;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
        return chartAdapter;
    }

    private final void ToggleMessage() {
        ColorUtils(new Object[]{this}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 461075142, -461075138, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
    }

    private final void ColorUtils(String str) {
        ColorUtils(new Object[]{this, str}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 1247526820, -1247526820, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
    }

    private final void ColorUtilsCompanion(String str) {
        ColorUtils(new Object[]{this, str}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 230910648, -230910646, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
    }

    private final void FlutterError(String str) {
        ColorUtils(new Object[]{this, str}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -2139846572, 2139846573, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ToggleMessageCompanion(SomaXpMyGoalProjectionChartView somaXpMyGoalProjectionChartView, View view) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 71;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessage(somaXpMyGoalProjectionChartView);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            IsEnabledMessage(somaXpMyGoalProjectionChartView);
            Callback.onClick_exit();
            int i4 = _BOUNDARY + 19;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessage(SomaXpMyGoalProjectionChartView somaXpMyGoalProjectionChartView, View view) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 99;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                ToggleMessage(somaXpMyGoalProjectionChartView, view);
                Callback.onClick_exit();
                int i4 = 68 / 0;
            } else {
                ToggleMessage(somaXpMyGoalProjectionChartView, view);
                Callback.onClick_exit();
            }
            int i5 = ICustomTabsCallback + 99;
            _BOUNDARY = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ColorUtilsCompanion(SomaXpMyGoalProjectionChartView somaXpMyGoalProjectionChartView, View view) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 25;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                ColorUtils(somaXpMyGoalProjectionChartView);
                Callback.onClick_exit();
                obj.hashCode();
                throw null;
            }
            ColorUtils(somaXpMyGoalProjectionChartView);
            Callback.onClick_exit();
            int i4 = ICustomTabsCallback + 43;
            _BOUNDARY = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final void ColorUtils(boolean p0) {
        ColorUtils(new Object[]{this, Boolean.valueOf(p0)}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -1845466209, 1845466214, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpMyGoalProjectionChartView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpMyGoalProjectionChartView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpMyGoalProjectionChartView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView somaXpMyGoalProjectionChartView, View view) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 83;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(somaXpMyGoalProjectionChartView, view);
        if (i3 == 0) {
            int i4 = 52 / 0;
        }
        int i5 = _BOUNDARY + 121;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ void ColorUtils(SomaXpMyGoalProjectionChartView somaXpMyGoalProjectionChartView, View view) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 125;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(somaXpMyGoalProjectionChartView, view);
        if (i3 != 0) {
            int i4 = 30 / 0;
        }
        int i5 = ICustomTabsCallback + 87;
        _BOUNDARY = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 42 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 3;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils();
            throw null;
        }
        Unit unitColorUtils = ColorUtils();
        int i3 = _BOUNDARY + 5;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit FlutterError() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 67;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = _BOUNDARY + 113;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void FlutterError(SomaXpMyGoalProjectionChartView somaXpMyGoalProjectionChartView, View view) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 93;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(somaXpMyGoalProjectionChartView, view);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(View view) {
        return (Unit) ColorUtils(new Object[]{view}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -1492923115, 1492923118, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
    }
}
