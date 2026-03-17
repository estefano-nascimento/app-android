package br.com.xpinc.mobile.widgets.pulltorefresh;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;
import androidx.core.view.MotionEventCompat;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.widgets.R;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 X2\u00020\u0001:\u0002YXB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0001H&¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u0011J\u000f\u0010\f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\f\u0010\u0011J\u000f\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u0011J\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001d\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u0011J\u001f\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001fJ\u001f\u0010 \u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0015H\u0002¢\u0006\u0004\b \u0010\u0011J\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0014H\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010#J\u0017\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010$J\u0017\u0010\f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010$J\u000f\u0010%\u001a\u00020\u0015H\u0002¢\u0006\u0004\b%\u0010&J7\u0010(\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0006H\u0014¢\u0006\u0004\b(\u0010)J\u0015\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020*¢\u0006\u0004\b\u001b\u0010+R\u0014\u0010!\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010,R\u001c\u00100\u001a\u00020\u00068'@'X¦\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u0010$R\u001c\u00103\u001a\u00020\u00068'@'X¦\u000e¢\u0006\f\u001a\u0004\b1\u0010.\"\u0004\b2\u0010$R\u001c\u00107\u001a\u00020\u00158'@'X¦\u000e¢\u0006\f\u001a\u0004\b4\u0010&\"\u0004\b5\u00106R\u001c\u0010:\u001a\u00020\u00068'@'X¦\u000e¢\u0006\f\u001a\u0004\b8\u0010.\"\u0004\b9\u0010$R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020*0;8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010\u001b\u001a\u00020\u000b8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b@\u0010?R\u0014\u0010\u001d\u001a\u00020A8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010BR\u0014\u0010E\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010 \u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bF\u0010DR\u0016\u0010\u0013\u001a\u00020\u001c8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010,R\u0016\u0010%\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b!\u0010DR\u0016\u0010\u001a\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010DR$\u0010I\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00158\u0007@BX\u0087\u000e¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\b!\u0010&R\u0016\u0010J\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u0010DR\u0016\u0010G\u001a\u00020\u001c8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b%\u0010,R\u0016\u0010K\u001a\u00020\u00158\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bI\u0010HR\u0016\u0010L\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bE\u0010DR\u0016\u0010M\u001a\u00020\u001c8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b \u0010,R\u0016\u0010<\u001a\u00020\u00158\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bJ\u0010HR\u0016\u0010@\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bN\u0010DR\u0016\u0010P\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bO\u0010DR\u0016\u0010O\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bM\u0010DR\u0016\u0010>\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bP\u0010DR\u0014\u0010N\u001a\u00020Q8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bK\u0010RR\u0014\u0010F\u001a\u00020S8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010TR\u0014\u0010W\u001a\u00020U8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bL\u0010V"}, d2 = {"Lbr/com/xpinc/mobile/widgets/pulltorefresh/SomaXpPullToRefreshView;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/view/View;", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;)Landroid/view/View;", "", "(II)V", "ColorUtils", "()V", "onMeasure", "ToggleMessageCompanion", "Landroid/view/MotionEvent;", "", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "onTouchEvent", "", "WakelockPlusApi", "IsEnabledMessageCompanion", "", "IsEnabledMessage", "(F)V", "(ZZ)V", "ToggleMessage", "FlutterError", "(Landroid/view/MotionEvent;)V", "(Landroid/view/MotionEvent;I)F", "(I)V", "WakelockPlusApiCompanion", "()Z", "p4", "onLayout", "(ZIIII)V", "Lbr/com/xpinc/mobile/widgets/pulltorefresh/SomaXpPullToRefreshView$OnRefreshListener;", "(Lbr/com/xpinc/mobile/widgets/pulltorefresh/SomaXpPullToRefreshView$OnRefreshListener;)V", CoreConstants.Wrapper.Type.FLUTTER, "getPullToRefreshLineColor", "()I", "setPullToRefreshLineColor", "pullToRefreshLineColor", "getPullToRefreshLineHeight", "setPullToRefreshLineHeight", "pullToRefreshLineHeight", "getPullToRefreshAutoStart", "setPullToRefreshAutoStart", "(Z)V", "pullToRefreshAutoStart", "getPullToRefreshProgressSize", "setPullToRefreshProgressSize", "pullToRefreshProgressSize", "", "_CREATION", "Ljava/util/List;", "ICustomTabsCallbackStubProxy", "Landroid/view/View;", "CoroutineDebuggingKt", "Landroid/view/animation/Interpolator;", "Landroid/view/animation/Interpolator;", "ICustomTabsServiceDefault", "I", "Messages_gKt", "ICustomTabsCallbackStub", "WakelockPlusApiCodec", "Z", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "_BOUNDARY", "ICustomTabsService", "ICustomTabsCallbackDefault", "ICustomTabsCallback", "Lbr/com/xpinc/mobile/widgets/pulltorefresh/SomaXpPullToRefreshView$mAnimateToCorrectPosition$1;", "Lbr/com/xpinc/mobile/widgets/pulltorefresh/SomaXpPullToRefreshView$mAnimateToCorrectPosition$1;", "Lbr/com/xpinc/mobile/widgets/pulltorefresh/SomaXpPullToRefreshView$animateToStartPosition$1;", "Lbr/com/xpinc/mobile/widgets/pulltorefresh/SomaXpPullToRefreshView$animateToStartPosition$1;", "Lbr/com/xpinc/mobile/widgets/pulltorefresh/SomaXpPullToRefreshView$mToStartListener$1;", "Lbr/com/xpinc/mobile/widgets/pulltorefresh/SomaXpPullToRefreshView$mToStartListener$1;", "ICustomTabsCallback_Parcel", "Companion", "OnRefreshListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SomaXpPullToRefreshView extends ViewGroup {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ICustomTabsCallback_Parcel = 0;
    private static int ICustomTabsServiceStubProxy = 1;
    private static int ICustomTabsService_Parcel = 0;
    private static int IEngagementSignalsCallbackDefault = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final SomaXpPullToRefreshView$mAnimateToCorrectPosition$1 ICustomTabsService;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private float ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final View ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private int ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private int ICustomTabsCallback;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private int ToggleMessage;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private View IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private int CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private final int Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SomaXpPullToRefreshView$animateToStartPosition$1 ICustomTabsCallbackStub;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int WakelockPlusApi;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private float _BOUNDARY;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final float FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Interpolator IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private float WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final SomaXpPullToRefreshView$mToStartListener$1 ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private boolean _CREATION;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private boolean ArtificialStackFrames;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private int ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final List<OnRefreshListener> ColorUtilsCompanion;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xpinc/mobile/widgets/pulltorefresh/SomaXpPullToRefreshView$OnRefreshListener;", "", "", "IsEnabledMessageCompanion", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnRefreshListener {
        void IsEnabledMessageCompanion();
    }

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i2;
        int i8 = ~(i7 | i4);
        int i9 = ~i;
        int i10 = ~i4;
        int i11 = i8 | (~(i9 | i10 | i2));
        int i12 = (~(i4 | i9 | i2)) | (~(i10 | i7));
        int i13 = ~(i7 | i9);
        int i14 = i + i2 + i3 + (563899752 * i5) + (667302295 * i6);
        int i15 = i14 * i14;
        int i16 = ((i * 1426164010) - 416808960) + (1426164010 * i2) + (i11 * 480671447) + (i12 * 480671447) + (480671447 * i13) + (1906835456 * i3) + ((-1270874112) * i5) + (1914175488 * i6) + ((-1995833344) * i15);
        int i17 = (i * (-901935710)) + 144807674 + (i2 * (-901935710)) + (i11 * 171) + (i12 * 171) + (i13 * 171) + (i3 * (-901935539)) + (i5 * 42244168) + (i6 * (-913566613)) + (i15 * (-1006501888));
        int i18 = i16 + (i17 * i17 * (-1006239744));
        return i18 != 1 ? i18 != 2 ? i18 != 3 ? IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr) : ColorUtils(objArr) : FlutterError(objArr);
    }

    public abstract void ColorUtils();

    public abstract View ColorUtilsCompanion(ViewGroup p0);

    public abstract void ColorUtilsCompanion(int p0, int p1);

    public abstract boolean getPullToRefreshAutoStart();

    public abstract int getPullToRefreshLineColor();

    public abstract int getPullToRefreshLineHeight();

    public abstract int getPullToRefreshProgressSize();

    public abstract void setPullToRefreshAutoStart(boolean z);

    public abstract void setPullToRefreshLineColor(int i);

    public abstract void setPullToRefreshLineHeight(int i);

    public abstract void setPullToRefreshProgressSize(int i);

    public static final /* synthetic */ int ColorUtils(SomaXpPullToRefreshView somaXpPullToRefreshView) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy;
        int i3 = i2 + 121;
        ICustomTabsService_Parcel = i3 % 128;
        int i4 = i3 % 2;
        int i5 = somaXpPullToRefreshView.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (i4 != 0) {
            throw null;
        }
        int i6 = i2 + 37;
        ICustomTabsService_Parcel = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public static final /* synthetic */ void ColorUtils(SomaXpPullToRefreshView somaXpPullToRefreshView, int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceStubProxy + 87;
        int i4 = i3 % 128;
        ICustomTabsService_Parcel = i4;
        int i5 = i3 % 2;
        somaXpPullToRefreshView.WakelockPlusApiCompanion = i;
        if (i5 != 0) {
            int i6 = 78 / 0;
        }
        int i7 = i4 + 3;
        ICustomTabsServiceStubProxy = i7 % 128;
        int i8 = i7 % 2;
    }

    public static final /* synthetic */ View ColorUtilsCompanion(SomaXpPullToRefreshView somaXpPullToRefreshView) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 69;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        View view = somaXpPullToRefreshView.IsEnabledMessageCompanion;
        if (i3 == 0) {
            int i4 = 1 / 0;
        }
        return view;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SomaXpPullToRefreshView somaXpPullToRefreshView = (SomaXpPullToRefreshView) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 125;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        int i4 = somaXpPullToRefreshView.ToggleMessage;
        if (i3 == 0) {
            int i5 = 10 / 0;
        }
        return Integer.valueOf(i4);
    }

    public static final /* synthetic */ void FlutterError(SomaXpPullToRefreshView somaXpPullToRefreshView, float f) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 33;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        somaXpPullToRefreshView.IsEnabledMessage(f);
        int i4 = ICustomTabsService_Parcel + 91;
        ICustomTabsServiceStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void FlutterError(SomaXpPullToRefreshView somaXpPullToRefreshView, int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsService_Parcel + 1;
        ICustomTabsServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        Integer numValueOf = Integer.valueOf(i);
        Object[] objArr = new Object[2];
        if (i4 == 0) {
            objArr[0] = somaXpPullToRefreshView;
            objArr[1] = numValueOf;
            FlutterError(739991645, -739991643, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), objArr, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
            int i5 = 82 / 0;
        } else {
            objArr[0] = somaXpPullToRefreshView;
            objArr[1] = numValueOf;
            FlutterError(739991645, -739991643, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), objArr, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
        }
        int i6 = ICustomTabsServiceStubProxy + 53;
        ICustomTabsService_Parcel = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SomaXpPullToRefreshView somaXpPullToRefreshView = (SomaXpPullToRefreshView) objArr[0];
        float fFloatValue = ((Number) objArr[1]).floatValue();
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel;
        int i3 = i2 + 105;
        ICustomTabsServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        somaXpPullToRefreshView.ToggleMessageCompanion = fFloatValue;
        int i5 = i2 + 109;
        ICustomTabsServiceStubProxy = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    public static final /* synthetic */ float IsEnabledMessageCompanion(SomaXpPullToRefreshView somaXpPullToRefreshView) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel;
        int i3 = i2 + 37;
        ICustomTabsServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        float f = somaXpPullToRefreshView._BOUNDARY;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 97;
        ICustomTabsServiceStubProxy = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpPullToRefreshView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = ICustomTabsService_Parcel + 105;
            ICustomTabsServiceStubProxy = i4 % 128;
            int i5 = i4 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i6 = ICustomTabsServiceStubProxy;
            int i7 = i6 + 81;
            ICustomTabsService_Parcel = i7 % 128;
            int i8 = i7 % 2;
            int i9 = i6 + 43;
            ICustomTabsService_Parcel = i9 % 128;
            int i10 = i9 % 2;
            int i11 = 2 % 2;
            i = 0;
        }
        if ((i3 & 8) != 0) {
            int i12 = ICustomTabsServiceStubProxy + 97;
            ICustomTabsService_Parcel = i12 % 128;
            int i13 = i12 % 2;
            i2 = 0;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r4v10, types: [br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView$mToStartListener$1] */
    /* JADX WARN: Type inference failed for: r4v8, types: [br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView$mAnimateToCorrectPosition$1] */
    /* JADX WARN: Type inference failed for: r4v9, types: [br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView$animateToStartPosition$1] */
    public SomaXpPullToRefreshView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        float fFlutterError = ExtentionsKt.FlutterError(context, R.dimen.IsEnabledMessageCompanion);
        this.FlutterError = fFlutterError;
        this.ColorUtilsCompanion = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PlaybackStateCompatShuffleMode, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.ToggleMessage = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.PlaybackStateCompatState, fFlutterError);
        typedArrayObtainStyledAttributes.recycle();
        this.IsEnabledMessage = new DecelerateInterpolator(1.0f);
        this.Messages_gKt = ViewConfiguration.get(context).getScaledTouchSlop();
        this.ColorUtils = ColorUtilsCompanion((ViewGroup) this);
        setWillNotDraw(false);
        ColorUtilsCompanion(-100);
        this.ICustomTabsService = new Animation() { // from class: br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView$mAnimateToCorrectPosition$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.animation.Animation
            public final void applyTransformation(float p0, Transformation p1) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 93;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.checkNotNullParameter(p1, "");
                int iIntValue = ((Integer) SomaXpPullToRefreshView.FlutterError(2117372638, -2117372637, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{this.FlutterError}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError())).intValue();
                int iColorUtils = SomaXpPullToRefreshView.ColorUtils(this.FlutterError);
                int iColorUtils2 = (int) ((iIntValue - SomaXpPullToRefreshView.ColorUtils(this.FlutterError)) * p0);
                View viewColorUtilsCompanion = SomaXpPullToRefreshView.ColorUtilsCompanion(this.FlutterError);
                if (viewColorUtilsCompanion == null) {
                    int i6 = IsEnabledMessageCompanion + 47;
                    ColorUtilsCompanion = i6 % 128;
                    Object obj = null;
                    if (i6 % 2 != 0) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        obj.hashCode();
                        throw null;
                    }
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    viewColorUtilsCompanion = null;
                }
                int top = viewColorUtilsCompanion.getTop();
                SomaXpPullToRefreshView somaXpPullToRefreshView = this.FlutterError;
                SomaXpPullToRefreshView.FlutterError(1231735554, -1231735551, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{somaXpPullToRefreshView, Float.valueOf(SomaXpPullToRefreshView.IsEnabledMessageCompanion(somaXpPullToRefreshView) - ((SomaXpPullToRefreshView.IsEnabledMessageCompanion(this.FlutterError) - 1.0f) * p0))}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
                SomaXpPullToRefreshView.FlutterError(this.FlutterError, (iColorUtils + iColorUtils2) - top);
            }
        };
        this.ICustomTabsCallbackStub = new Animation() { // from class: br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView$animateToStartPosition$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.animation.Animation
            public final void applyTransformation(float p0, Transformation p1) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 9;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.checkNotNullParameter(p1, "");
                SomaXpPullToRefreshView.FlutterError(this.FlutterError, p0);
                int i6 = ColorUtils + 91;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
        };
        this.ICustomTabsCallback_Parcel = new Animation.AnimationListener() { // from class: br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView$mToStartListener$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation p0) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 53;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                SomaXpPullToRefreshView somaXpPullToRefreshView = this.FlutterError;
                View viewColorUtilsCompanion = SomaXpPullToRefreshView.ColorUtilsCompanion(somaXpPullToRefreshView);
                if (viewColorUtilsCompanion == null) {
                    int i6 = ColorUtilsCompanion + 1;
                    IsEnabledMessage = i6 % 128;
                    Object obj = null;
                    if (i6 % 2 == 0) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        obj.hashCode();
                        throw null;
                    }
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    viewColorUtilsCompanion = null;
                }
                SomaXpPullToRefreshView.ColorUtils(somaXpPullToRefreshView, viewColorUtilsCompanion.getTop());
                this.FlutterError.ColorUtils();
                int i7 = IsEnabledMessage + 41;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation p0) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 17;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                int i6 = IsEnabledMessage + 63;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation p0) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 113;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                int i6 = ColorUtilsCompanion + 73;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 94 / 0;
                }
            }
        };
    }

    @Override // android.view.View
    protected void onMeasure(int p0, int p1) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 37;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        super.onMeasure(p0, p1);
        ToggleMessageCompanion();
        View view = this.IsEnabledMessageCompanion;
        if (view == null) {
            return;
        }
        if (view == null) {
            int i4 = ICustomTabsService_Parcel + 15;
            ICustomTabsServiceStubProxy = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            view = null;
        }
        measureChild(view, p0, p1);
        measureChild(this.ColorUtils, p0, p1);
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        if (this.IsEnabledMessageCompanion == null && getChildCount() > 0) {
            int i2 = ICustomTabsServiceStubProxy + 115;
            ICustomTabsService_Parcel = i2 % 128;
            int i3 = i2 % 2;
            int childCount = getChildCount();
            int i4 = 0;
            while (i4 < childCount) {
                View childAt = getChildAt(i4);
                if (childAt != this.ColorUtils) {
                    this.IsEnabledMessageCompanion = childAt;
                    View view = null;
                    if (childAt == null) {
                        int i5 = ICustomTabsService_Parcel + 9;
                        ICustomTabsServiceStubProxy = i5 % 128;
                        if (i5 % 2 == 0) {
                            Intrinsics.throwUninitializedPropertyAccessException("");
                            view.hashCode();
                            throw null;
                        }
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        childAt = null;
                    }
                    this.ICustomTabsCallback = childAt.getPaddingBottom();
                    View view2 = this.IsEnabledMessageCompanion;
                    if (view2 == null) {
                        int i6 = ICustomTabsServiceStubProxy + 103;
                        ICustomTabsService_Parcel = i6 % 128;
                        if (i6 % 2 != 0) {
                            Intrinsics.throwUninitializedPropertyAccessException("");
                            throw null;
                        }
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        view2 = null;
                    }
                    this.ICustomTabsCallbackStubProxy = view2.getPaddingLeft();
                    View view3 = this.IsEnabledMessageCompanion;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        view3 = null;
                    }
                    this.ICustomTabsCallbackDefault = view3.getPaddingRight();
                    View view4 = this.IsEnabledMessageCompanion;
                    if (view4 == null) {
                        int i7 = ICustomTabsServiceStubProxy + 57;
                        ICustomTabsService_Parcel = i7 % 128;
                        int i8 = i7 % 2;
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        if (i8 != 0) {
                            throw null;
                        }
                    } else {
                        view = view4;
                    }
                    this.CoroutineDebuggingKt = view.getPaddingTop();
                }
                i4++;
                int i9 = ICustomTabsServiceStubProxy + 119;
                ICustomTabsService_Parcel = i9 % 128;
                int i10 = i9 % 2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x009c  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r11) {
        /*
            r10 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r1)
            boolean r1 = r10.isEnabled()
            r2 = 0
            if (r1 == 0) goto Lc0
            boolean r1 = r10.WakelockPlusApiCompanion()
            if (r1 != 0) goto Lc0
            boolean r1 = r10.WakelockPlusApiCompanioncodec2
            r3 = 1
            r1 = r1 ^ r3
            if (r1 == 0) goto L1c
            goto L1f
        L1c:
            r10.ToggleMessage()
        L1f:
            int r1 = androidx.core.view.MotionEventCompat.IsEnabledMessage(r11)
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 == 0) goto La1
            int r5 = br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView.ICustomTabsService_Parcel
            int r5 = r5 + 43
            int r6 = r5 % 128
            br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView.ICustomTabsServiceStubProxy = r6
            int r5 = r5 % r0
            r5 = -1
            if (r1 == r3) goto L9c
            r7 = 3
            int r6 = r6 + r7
            int r8 = r6 % 128
            br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView.ICustomTabsService_Parcel = r8
            int r6 = r6 % r0
            r9 = 0
            if (r6 == 0) goto L40
            if (r1 == r7) goto L65
            goto L42
        L40:
            if (r1 == r0) goto L65
        L42:
            int r8 = r8 + 11
            int r3 = r8 % 128
            br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView.ICustomTabsServiceStubProxy = r3
            int r8 = r8 % r0
            if (r8 != 0) goto L4f
            r4 = 5
            if (r1 == r4) goto L9c
            goto L51
        L4f:
            if (r1 == r7) goto L9c
        L51:
            r2 = 6
            if (r1 != r2) goto Lbd
            int r3 = r3 + 45
            int r1 = r3 % 128
            br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView.ICustomTabsService_Parcel = r1
            int r3 = r3 % r0
            if (r3 != 0) goto L61
            r10.FlutterError(r11)
            goto Lbd
        L61:
            r10.FlutterError(r11)
            throw r9
        L65:
            int r1 = r10.WakelockPlusApiCompanionExternalSyntheticLambda1
            if (r1 != r5) goto L6a
            return r2
        L6a:
            float r11 = IsEnabledMessageCompanion(r11, r1)
            int r1 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r1 != 0) goto L82
            int r11 = br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView.ICustomTabsService_Parcel
            int r11 = r11 + 53
            int r1 = r11 % 128
            br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView.ICustomTabsServiceStubProxy = r1
            int r11 = r11 % r0
            if (r11 == 0) goto L7e
            return r2
        L7e:
            r9.hashCode()
            throw r9
        L82:
            float r1 = r10.WakelockPlusApiCodec
            float r11 = r11 - r1
            int r1 = r10.Messages_gKt
            float r1 = (float) r1
            int r11 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r11 <= 0) goto Lbd
            int r11 = br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView.ICustomTabsService_Parcel
            int r11 = r11 + 77
            int r1 = r11 % 128
            br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView.ICustomTabsServiceStubProxy = r1
            int r11 = r11 % r0
            boolean r11 = r10.ArtificialStackFrames
            if (r11 != 0) goto Lbd
            r10.ArtificialStackFrames = r3
            goto Lbd
        L9c:
            r10.ArtificialStackFrames = r2
            r10.WakelockPlusApiCompanionExternalSyntheticLambda1 = r5
            goto Lbd
        La1:
            int r1 = androidx.core.view.MotionEventCompat.ColorUtils(r11, r2)
            r10.WakelockPlusApiCompanionExternalSyntheticLambda1 = r1
            r10.ArtificialStackFrames = r2
            float r11 = IsEnabledMessageCompanion(r11, r1)
            int r1 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r1 != 0) goto Lbb
            int r11 = br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView.ICustomTabsServiceStubProxy
            int r11 = r11 + 103
            int r1 = r11 % 128
            br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView.ICustomTabsService_Parcel = r1
            int r11 = r11 % r0
            return r2
        Lbb:
            r10.WakelockPlusApiCodec = r11
        Lbd:
            boolean r11 = r10.ArtificialStackFrames
            return r11
        Lc0:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!isEnabled()) {
            return false;
        }
        if (!this.ArtificialStackFrames) {
            int i2 = ICustomTabsServiceStubProxy + 19;
            ICustomTabsService_Parcel = i2 % 128;
            if (i2 % 2 == 0) {
                return super.onTouchEvent(p0);
            }
            super.onTouchEvent(p0);
            throw null;
        }
        int actionMasked = p0.getActionMasked();
        if (actionMasked != 1) {
            int i3 = ICustomTabsServiceStubProxy + 95;
            int i4 = i3 % 128;
            ICustomTabsService_Parcel = i4;
            int i5 = i3 % 2;
            if (actionMasked != 2) {
                int i6 = i4 + 17;
                ICustomTabsServiceStubProxy = i6 % 128;
                int i7 = i6 % 2;
                if (actionMasked != 3) {
                    int i8 = i4 + 41;
                    ICustomTabsServiceStubProxy = i8 % 128;
                    if (i8 % 2 != 0 ? actionMasked == 5 : actionMasked == 5) {
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = p0.getPointerId(p0.getActionIndex());
                    } else if (actionMasked == 6) {
                        FlutterError(p0);
                    }
                }
            } else {
                int iFindPointerIndex = p0.findPointerIndex(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                if (iFindPointerIndex < 0) {
                    return false;
                }
                float fFlutterError = (MotionEventCompat.FlutterError(p0, iFindPointerIndex) - this.WakelockPlusApiCodec) * 0.5f;
                float f = fFlutterError / this.ToggleMessage;
                this.ToggleMessageCompanion = f;
                if (f < 0.0f) {
                    return false;
                }
                float fCoerceAtMost = RangesKt.coerceAtMost(1.0f, Math.abs(f));
                float fAbs = Math.abs(fFlutterError);
                float f2 = this.ToggleMessage;
                double dCoerceAtLeast = RangesKt.coerceAtLeast(0.0f, RangesKt.coerceAtMost(fAbs - f2, f2 * 2.0f) / f2) / 4.0f;
                FlutterError(739991645, -739991643, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{this, Integer.valueOf(((int) ((fCoerceAtMost * f2) + (((((float) (dCoerceAtLeast - Math.pow(dCoerceAtLeast, 2.0d))) * 2.0f) * f2) / 2.0f))) - this.WakelockPlusApiCompanion)}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
            }
            return true;
        }
        int i9 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (i9 == -1) {
            return false;
        }
        float y = p0.getY(p0.findPointerIndex(i9));
        float f3 = this.WakelockPlusApiCodec;
        this.ArtificialStackFrames = false;
        if ((y - f3) * 0.5f > this.ToggleMessage) {
            IsEnabledMessageCompanion(true, true);
        } else {
            this.WakelockPlusApiCompanioncodec2 = false;
            ColorUtilsCompanion();
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1;
        return false;
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = this.WakelockPlusApiCompanion;
        this._BOUNDARY = this.ToggleMessageCompanion;
        reset();
        setDuration(500L);
        setInterpolator(this.IsEnabledMessage);
        setAnimationListener(this.ICustomTabsCallback_Parcel);
        View view = this.IsEnabledMessageCompanion;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = ICustomTabsServiceStubProxy + 17;
            ICustomTabsService_Parcel = i2 % 128;
            int i3 = i2 % 2;
            view = null;
        }
        view.clearAnimation();
        View view3 = this.IsEnabledMessageCompanion;
        if (view3 == null) {
            int i4 = ICustomTabsService_Parcel + 25;
            ICustomTabsServiceStubProxy = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            view2 = view3;
        }
        view2.startAnimation(this.ICustomTabsCallbackStub);
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 49;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = this.WakelockPlusApiCompanion;
        float f = this.ToggleMessageCompanion;
        this._BOUNDARY = f;
        long jAbs = Math.abs((long) (f * 200.0f));
        reset();
        setDuration(jAbs);
        setInterpolator(this.IsEnabledMessage);
        setAnimationListener(this.ICustomTabsCallback_Parcel);
        View view = this.IsEnabledMessageCompanion;
        View view2 = null;
        if (view == null) {
            int i4 = ICustomTabsServiceStubProxy + 125;
            ICustomTabsService_Parcel = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = ICustomTabsServiceStubProxy + 125;
            ICustomTabsService_Parcel = i6 % 128;
            int i7 = i6 % 2;
            view = null;
        }
        view.clearAnimation();
        View view3 = this.IsEnabledMessageCompanion;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            view2 = view3;
        }
        view2.startAnimation(this.ICustomTabsCallbackStub);
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 89;
        ICustomTabsServiceStubProxy = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = this.WakelockPlusApiCompanion;
        this._BOUNDARY = this.ToggleMessageCompanion;
        reset();
        setDuration(200L);
        setInterpolator(this.IsEnabledMessage);
        View view = this.IsEnabledMessageCompanion;
        View view2 = null;
        if (view == null) {
            int i4 = ICustomTabsServiceStubProxy + 31;
            ICustomTabsService_Parcel = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            view = null;
        }
        view.clearAnimation();
        View view3 = this.IsEnabledMessageCompanion;
        if (view3 == null) {
            int i6 = ICustomTabsServiceStubProxy + 71;
            ICustomTabsService_Parcel = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i8 = ICustomTabsServiceStubProxy + 23;
            ICustomTabsService_Parcel = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 4 % 5;
            }
            view3 = null;
        }
        view3.startAnimation(this.ICustomTabsService);
        if (this.WakelockPlusApiCompanioncodec2 && !(!this._CREATION)) {
            IsEnabledMessageCompanion(true, false);
            Iterator<T> it = this.ColorUtilsCompanion.iterator();
            while (it.hasNext()) {
                ((OnRefreshListener) it.next()).IsEnabledMessageCompanion();
            }
        }
        View view4 = this.IsEnabledMessageCompanion;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            view4 = null;
        }
        this.WakelockPlusApiCompanion = view4.getTop();
        View view5 = this.IsEnabledMessageCompanion;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            view2 = view5;
        }
        view2.setPadding(this.ICustomTabsCallbackStubProxy, this.CoroutineDebuggingKt, this.ICustomTabsCallbackDefault, this.ToggleMessage);
    }

    private final void IsEnabledMessage(float p0) {
        int i = 2 % 2;
        int i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 - ((int) (i2 * p0));
        float f = this._BOUNDARY;
        View view = this.IsEnabledMessageCompanion;
        Object obj = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ICustomTabsService_Parcel + 63;
            ICustomTabsServiceStubProxy = i4 % 128;
            int i5 = i4 % 2;
            view = null;
        }
        int top = view.getTop();
        this.ToggleMessageCompanion = f * (1.0f - p0);
        View view2 = this.IsEnabledMessageCompanion;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            view2 = null;
        }
        view2.setPadding(this.ICustomTabsCallbackStubProxy, this.CoroutineDebuggingKt, this.ICustomTabsCallbackDefault, this.ICustomTabsCallback + i3);
        FlutterError(739991645, -739991643, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{this, Integer.valueOf(i3 - top)}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
        int i6 = ICustomTabsService_Parcel + 31;
        ICustomTabsServiceStubProxy = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 61;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(false, false);
        int i4 = ICustomTabsServiceStubProxy + 1;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void IsEnabledMessageCompanion(boolean p0, boolean p1) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 65;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this.WakelockPlusApiCompanioncodec2 != p0) {
            this._CREATION = p1;
            ToggleMessageCompanion();
            this.WakelockPlusApiCompanioncodec2 = p0;
            if (!p0) {
                ColorUtilsCompanion();
                return;
            }
            int i3 = ICustomTabsServiceStubProxy + 49;
            ICustomTabsService_Parcel = i3 % 128;
            if (i3 % 2 == 0) {
                IsEnabledMessageCompanion();
            } else {
                IsEnabledMessageCompanion();
                throw null;
            }
        }
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 123;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!this.WakelockPlusApiCompanioncodec2) {
            return;
        }
        this._CREATION = false;
        ToggleMessageCompanion();
        this.WakelockPlusApiCompanioncodec2 = false;
        WakelockPlusApi();
        int i3 = ICustomTabsServiceStubProxy + 23;
        ICustomTabsService_Parcel = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void FlutterError(MotionEvent p0) {
        int i;
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceStubProxy + 79;
        ICustomTabsService_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            int iColorUtilsCompanion = MotionEventCompat.ColorUtilsCompanion(p0);
            if (MotionEventCompat.ColorUtils(p0, iColorUtilsCompanion) == this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                if (iColorUtilsCompanion == 0) {
                    int i4 = ICustomTabsServiceStubProxy + 13;
                    ICustomTabsService_Parcel = i4 % 128;
                    int i5 = i4 % 2;
                    i = 1;
                } else {
                    i = 0;
                }
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = MotionEventCompat.ColorUtils(p0, i);
                return;
            }
            return;
        }
        MotionEventCompat.ColorUtils(p0, MotionEventCompat.ColorUtilsCompanion(p0));
        throw null;
    }

    private static float IsEnabledMessageCompanion(MotionEvent p0, int p1) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 17;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = MotionEventCompat.ColorUtilsCompanion(p0, p1);
        if (iColorUtilsCompanion >= 0) {
            return p0.getY(iColorUtilsCompanion);
        }
        int i4 = ICustomTabsService_Parcel + 81;
        ICustomTabsServiceStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return -1.0f;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SomaXpPullToRefreshView somaXpPullToRefreshView = (SomaXpPullToRefreshView) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy;
        int i3 = i2 + 35;
        ICustomTabsService_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            View view = somaXpPullToRefreshView.IsEnabledMessageCompanion;
            throw null;
        }
        View view2 = somaXpPullToRefreshView.IsEnabledMessageCompanion;
        if (view2 == null) {
            int i4 = i2 + 15;
            ICustomTabsService_Parcel = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            view2 = null;
        }
        view2.offsetTopAndBottom(iIntValue);
        somaXpPullToRefreshView.ColorUtilsCompanion(iIntValue);
        View view3 = somaXpPullToRefreshView.IsEnabledMessageCompanion;
        if (view3 == null) {
            int i6 = ICustomTabsServiceStubProxy + 99;
            ICustomTabsService_Parcel = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            view3 = null;
        }
        int top = view3.getTop();
        somaXpPullToRefreshView.WakelockPlusApiCompanion = top;
        somaXpPullToRefreshView.ColorUtilsCompanion(top, somaXpPullToRefreshView.ToggleMessage);
        return null;
    }

    private final void ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 9;
        ICustomTabsServiceStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.offsetTopAndBottom(p0);
            this.WakelockPlusApi = this.ColorUtils.getTop();
        } else {
            this.ColorUtils.offsetTopAndBottom(p0);
            this.WakelockPlusApi = this.ColorUtils.getTop();
            int i3 = 28 / 0;
        }
    }

    private final boolean WakelockPlusApiCompanion() {
        int i = 2 % 2;
        View view = this.IsEnabledMessageCompanion;
        if (view == null) {
            int i2 = ICustomTabsService_Parcel + 73;
            ICustomTabsServiceStubProxy = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 91 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            view = null;
        }
        boolean zCanScrollVertically = view.canScrollVertically(-1);
        View view2 = this.IsEnabledMessageCompanion;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            view2 = null;
        }
        if (view2 instanceof ViewGroup) {
            View view3 = this.IsEnabledMessageCompanion;
            if (view3 == null) {
                int i4 = ICustomTabsServiceStubProxy + 33;
                ICustomTabsService_Parcel = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i6 = ICustomTabsServiceStubProxy + 119;
                ICustomTabsService_Parcel = i6 % 128;
                int i7 = i6 % 2;
                view3 = null;
            }
            int childCount = ((ViewGroup) view3).getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                View view4 = this.IsEnabledMessageCompanion;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    view4 = null;
                }
                if (((ViewGroup) view4).getChildAt(i8).canScrollVertically(-1)) {
                    int i9 = ICustomTabsService_Parcel + 87;
                    ICustomTabsServiceStubProxy = i9 % 128;
                    zCanScrollVertically = i9 % 2 != 0;
                }
            }
        }
        return zCanScrollVertically;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean p0, int p1, int p2, int p3, int p4) {
        int i = 2 % 2;
        ToggleMessageCompanion();
        if (this.IsEnabledMessageCompanion == null) {
            return;
        }
        int measuredHeight = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        View view = this.IsEnabledMessageCompanion;
        if (view == null) {
            int i2 = ICustomTabsService_Parcel + 43;
            ICustomTabsServiceStubProxy = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ICustomTabsServiceStubProxy + 9;
            ICustomTabsService_Parcel = i4 % 128;
            int i5 = i4 % 2;
            view = null;
        }
        int i6 = this.WakelockPlusApiCompanion;
        int i7 = (measuredWidth + paddingLeft) - paddingRight;
        view.layout(paddingLeft, paddingTop + i6, i7, ((paddingTop + measuredHeight) - paddingBottom) + i6);
        View view2 = this.ColorUtils;
        view2.layout(paddingLeft, this.WakelockPlusApi, i7, view2.getMeasuredHeight() + this.WakelockPlusApi);
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SomaXpPullToRefreshView somaXpPullToRefreshView = (SomaXpPullToRefreshView) objArr[0];
        OnRefreshListener onRefreshListener = (OnRefreshListener) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 69;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(onRefreshListener, "");
            somaXpPullToRefreshView.ColorUtilsCompanion.add(onRefreshListener);
            int i3 = 92 / 0;
        } else {
            Intrinsics.checkNotNullParameter(onRefreshListener, "");
            somaXpPullToRefreshView.ColorUtilsCompanion.add(onRefreshListener);
        }
        int i4 = ICustomTabsServiceStubProxy + 105;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/widgets/pulltorefresh/SomaXpPullToRefreshView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 111;
        int i3 = i2 % 128;
        ICustomTabsServiceStubProxy = i3;
        int i4 = i2 % 2;
        boolean z = this.WakelockPlusApiCompanioncodec2;
        int i5 = i3 + 15;
        ICustomTabsService_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final void IsEnabledMessageCompanion(OnRefreshListener p0) {
        FlutterError(-1308673843, 1308673843, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{this, p0}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
    }

    private final void ColorUtils(int p0) {
        FlutterError(739991645, -739991643, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{this, Integer.valueOf(p0)}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpPullToRefreshView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpPullToRefreshView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpPullToRefreshView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = ICustomTabsCallback_Parcel + 99;
        IEngagementSignalsCallbackDefault = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
