package br.com.xp.components;

import android.content.Context;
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
import br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl_Factory;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 V2\u00020\u0001:\u0002WVB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0011J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0011J\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0011J\u0017\u0010\u000b\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u000b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u0013¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\u0018\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010 J\u001f\u0010!\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u0013H\u0002¢\u0006\u0004\b!\u0010\u0011J\u0017\u0010\u000b\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u000b\u0010\"J\u001f\u0010\u000b\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010#J\u0017\u0010\u000b\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010$J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010$J\u000f\u0010\u000b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u000b\u0010%J7\u0010)\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\u0006\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020\tH\u0014¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\r2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.R\u0018\u0010\u000b\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0018\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0010\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0019\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010\u001a\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00109R\u0016\u0010;\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010!\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00109R\u0016\u0010=\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00109R\u0016\u0010A\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010B\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u00109R\u0016\u00106\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010@R\u0016\u0010E\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010<R\u0016\u0010D\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u00109R\u0016\u0010F\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010<R\u0016\u0010>\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010@R\u0018\u0010J\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010C\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u00109R\u0016\u0010M\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u00109R\u0016\u0010G\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u00109R\u0016\u0010H\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u00109R\u0014\u0010?\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010QR\u0014\u0010L\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010SR\u0014\u0010O\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010U"}, d2 = {"Lbr/com/xp/components/PullToRefreshView;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "p0", "", "p1", "IsEnabledMessageCompanion", "(Landroid/content/Context;I)I", "", "onMeasure", "(II)V", "ColorUtilsCompanion", "()V", "Landroid/view/MotionEvent;", "", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "onTouchEvent", "", "ColorUtils", "FlutterError", "IsEnabledMessage", "", "(F)V", "refreshing", "setRefreshing", "(Z)V", "(ZZ)V", "WakelockPlusApi", "(Landroid/view/MotionEvent;)V", "(Landroid/view/MotionEvent;I)F", "(I)V", "()Z", "p2", "p3", "p4", "onLayout", "(ZIIII)V", "Lbr/com/xp/components/PullToRefreshView$OnRefreshListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnRefreshListener", "(Lbr/com/xp/components/PullToRefreshView$OnRefreshListener;)V", "Landroid/view/View;", "IEngagementSignalsCallback", "Landroid/view/View;", "Lbr/com/xp/components/XPProgressCircle;", "ICustomTabsCallbackStub", "Lbr/com/xp/components/XPProgressCircle;", "Landroid/view/animation/Interpolator;", "WakelockPlusApiCompanioncodec2", "Landroid/view/animation/Interpolator;", "ICustomTabsServiceStub", "I", "ICustomTabsServiceStubProxy", "WakelockPlusApiCompanion", CoreConstants.Wrapper.Type.FLUTTER, "Messages_gKt", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ICustomTabsCallback_Parcel", "Z", "ToggleMessageCompanion", "ToggleMessage", "ICustomTabsCallbackDefault", "WakelockPlusApiCodec", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "CoroutineDebuggingKt", "_CREATION", "Lbr/com/xp/components/PullToRefreshView$OnRefreshListener;", "ICustomTabsCallback", "ICustomTabsService_Parcel", "ICustomTabsCallbackStubProxy", "_BOUNDARY", "ICustomTabsService", "ICustomTabsServiceDefault", "Lbr/com/xp/components/PullToRefreshView$mAnimateToCorrectPosition$1;", "Lbr/com/xp/components/PullToRefreshView$mAnimateToCorrectPosition$1;", "Lbr/com/xp/components/PullToRefreshView$animateToStartPosition$1;", "Lbr/com/xp/components/PullToRefreshView$animateToStartPosition$1;", "Lbr/com/xp/components/PullToRefreshView$mToStartListener$1;", "Lbr/com/xp/components/PullToRefreshView$mToStartListener$1;", "Companion", "OnRefreshListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PullToRefreshView extends ViewGroup {
    private static int IEngagementSignalsCallbackDefault = 0;
    private static int IEngagementSignalsCallbackStub = 1;
    private static int IPostMessageService = 0;
    private static int IPostMessageServiceDefault = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private float WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final PullToRefreshView$mAnimateToCorrectPosition$1 ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private final XPProgressCircle ColorUtils;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private int _BOUNDARY;

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private boolean ToggleMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private int CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private int _CREATION;

    /* JADX INFO: renamed from: ICustomTabsServiceStub, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: ICustomTabsServiceStubProxy, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: ICustomTabsService_Parcel, reason: from kotlin metadata */
    private int ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: IEngagementSignalsCallback, reason: from kotlin metadata */
    private View IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int WakelockPlusApi;
    private int ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final PullToRefreshView$animateToStartPosition$1 ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private float ArtificialStackFrames;
    private float WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private int WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private int Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Interpolator ColorUtilsCompanion;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final PullToRefreshView$mToStartListener$1 ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private OnRefreshListener ICustomTabsCallback;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int ColorUtils = -100;
    private static final int WakelockPlusApi = 200;
    private static final int IsEnabledMessage = 50;
    private static final float FlutterError = 0.5f;
    private static final float ColorUtilsCompanion = 1.0f;
    private static final int IsEnabledMessageCompanion = -1;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\bf\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xp/components/PullToRefreshView$OnRefreshListener;", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnRefreshListener {
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i6;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = (~(i7 | i2)) | i9;
        int i11 = (~((~i2) | i7 | i5)) | (~(i8 | i6));
        int i12 = i6 + i5 + i3 + (531708263 * i) + ((-608630064) * i4);
        int i13 = i12 * i12;
        int i14 = (i6 * (-228234701)) + 730857472 + ((-228234701) * i5) + (i9 * (-1010133554)) + (i10 * (-1010133554)) + ((-1010133554) * i11) + ((-1238368256) * i3) + ((-45088768) * i) + ((-419430400) * i4) + ((-1471938560) * i13);
        int i15 = ((i6 * (-1679524527)) - 150938974) + (i5 * (-1679524527)) + (i9 * 282) + (i10 * 282) + (i11 * 282) + (i3 * (-1679524245)) + (i * (-166744051)) + (i4 * 2062148848) + (i13 * (-865337344));
        int i16 = i14 + (i15 * i15 * (-1617166336));
        return i16 != 1 ? i16 != 2 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr) : ColorUtils(objArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v1, types: [br.com.xp.components.PullToRefreshView$mAnimateToCorrectPosition$1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [br.com.xp.components.PullToRefreshView$animateToStartPosition$1] */
    /* JADX WARN: Type inference failed for: r3v3, types: [br.com.xp.components.PullToRefreshView$mToStartListener$1] */
    public PullToRefreshView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.ICustomTabsCallback_Parcel = new Animation() { // from class: br.com.xp.components.PullToRefreshView$mAnimateToCorrectPosition$1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.view.animation.Animation
            public final void applyTransformation(float p0, Transformation p1) {
                int i = 2 % 2;
                int i2 = ColorUtils + 125;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p1, "");
                int iAccess$getTotalDragDistance$p = PullToRefreshView.access$getTotalDragDistance$p(this.IsEnabledMessage);
                View viewAccess$getTargetView$p = PullToRefreshView.access$getTargetView$p(this.IsEnabledMessage);
                Intrinsics.checkNotNull(viewAccess$getTargetView$p);
                int top = viewAccess$getTargetView$p.getTop();
                PullToRefreshView pullToRefreshView = this.IsEnabledMessage;
                PullToRefreshView.access$setCurrentDragPercent$p(pullToRefreshView, PullToRefreshView.access$getFromDragPercent$p(pullToRefreshView) - ((PullToRefreshView.access$getFromDragPercent$p(this.IsEnabledMessage) - 1.0f) * p0));
                PullToRefreshView.access$setTargetOffsetTop(this.IsEnabledMessage, (PullToRefreshView.access$getFrom$p(this.IsEnabledMessage) + ((int) ((iAccess$getTotalDragDistance$p - PullToRefreshView.access$getFrom$p(this.IsEnabledMessage)) * p0))) - top);
                int i4 = FlutterError + 99;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        this.ICustomTabsCallbackStubProxy = new Animation() { // from class: br.com.xp.components.PullToRefreshView$animateToStartPosition$1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.view.animation.Animation
            public final void applyTransformation(float p0, Transformation p1) {
                int i = 2 % 2;
                int i2 = FlutterError + 9;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    Intrinsics.checkNotNullParameter(p1, "");
                    PullToRefreshView.access$moveToStart(this.IsEnabledMessage, p0);
                } else {
                    Intrinsics.checkNotNullParameter(p1, "");
                    PullToRefreshView.access$moveToStart(this.IsEnabledMessage, p0);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }
        };
        this.ICustomTabsServiceDefault = new Animation.AnimationListener() { // from class: br.com.xp.components.PullToRefreshView$mToStartListener$1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation p0) {
                int i = 2 % 2;
                int i2 = FlutterError + 89;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    Intrinsics.checkNotNullParameter(p0, "");
                    PullToRefreshView pullToRefreshView = this.IsEnabledMessage;
                    View viewAccess$getTargetView$p = PullToRefreshView.access$getTargetView$p(pullToRefreshView);
                    Intrinsics.checkNotNull(viewAccess$getTargetView$p);
                    PullToRefreshView.access$setCurrentOffsetTop$p(pullToRefreshView, viewAccess$getTargetView$p.getTop());
                    int i3 = 1 / 0;
                } else {
                    Intrinsics.checkNotNullParameter(p0, "");
                    PullToRefreshView pullToRefreshView2 = this.IsEnabledMessage;
                    View viewAccess$getTargetView$p2 = PullToRefreshView.access$getTargetView$p(pullToRefreshView2);
                    Intrinsics.checkNotNull(viewAccess$getTargetView$p2);
                    PullToRefreshView.access$setCurrentOffsetTop$p(pullToRefreshView2, viewAccess$getTargetView$p2.getTop());
                }
                int i4 = ColorUtils + 93;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation p0) {
                int i = 2 % 2;
                int i2 = FlutterError + 93;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                if (i3 != 0) {
                    throw null;
                }
                int i4 = FlutterError + 1;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 27 / 0;
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation p0) {
                int i = 2 % 2;
                int i2 = FlutterError + 79;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                int i4 = FlutterError + 9;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        this.ColorUtilsCompanion = new DecelerateInterpolator(ColorUtilsCompanion);
        this.FlutterError = ViewConfiguration.get(context).getScaledTouchSlop();
        this.IsEnabledMessage = IsEnabledMessageCompanion(context, IsEnabledMessage);
        XPProgressCircle xPProgressCircle = new XPProgressCircle(context, null);
        this.ColorUtils = xPProgressCircle;
        addView(xPProgressCircle);
        setWillNotDraw(false);
        IsEnabledMessage(ColorUtils);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PullToRefreshView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IPostMessageService + 109;
            IPostMessageServiceDefault = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            int i3 = 2 % 2;
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public static final /* synthetic */ int access$getFrom$p(PullToRefreshView pullToRefreshView) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 63;
        int i3 = i2 % 128;
        IPostMessageServiceDefault = i3;
        int i4 = i2 % 2;
        Object obj = null;
        int i5 = pullToRefreshView.WakelockPlusApiCodec;
        if (i4 == 0) {
            obj.hashCode();
            throw null;
        }
        int i6 = i3 + 71;
        IPostMessageService = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public static final /* synthetic */ float access$getFromDragPercent$p(PullToRefreshView pullToRefreshView) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 29;
        int i3 = i2 % 128;
        IPostMessageServiceDefault = i3;
        int i4 = i2 % 2;
        float f = pullToRefreshView.WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i5 = i3 + 97;
        IPostMessageService = i5 % 128;
        if (i5 % 2 == 0) {
            return f;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ View access$getTargetView$p(PullToRefreshView pullToRefreshView) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault;
        int i3 = i2 + 79;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        View view = pullToRefreshView.IsEnabledMessageCompanion;
        int i5 = i2 + 25;
        IPostMessageService = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 71 / 0;
        }
        return view;
    }

    public static final /* synthetic */ int access$getTotalDragDistance$p(PullToRefreshView pullToRefreshView) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 123;
        int i3 = i2 % 128;
        IPostMessageService = i3;
        int i4 = i2 % 2;
        int i5 = pullToRefreshView.IsEnabledMessage;
        int i6 = i3 + 5;
        IPostMessageServiceDefault = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void access$moveToStart(PullToRefreshView pullToRefreshView, float f) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 59;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        pullToRefreshView.IsEnabledMessageCompanion(f);
        int i4 = IPostMessageService + 13;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void access$setCurrentDragPercent$p(PullToRefreshView pullToRefreshView, float f) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault;
        int i3 = i2 + 111;
        IPostMessageService = i3 % 128;
        int i4 = i3 % 2;
        pullToRefreshView.WakelockPlusApiCompanion = f;
        int i5 = i2 + 99;
        IPostMessageService = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 97 / 0;
        }
    }

    public static final /* synthetic */ void access$setCurrentOffsetTop$p(PullToRefreshView pullToRefreshView, int i) {
        int i2 = 2 % 2;
        int i3 = IPostMessageService + 65;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        pullToRefreshView.WakelockPlusApi = i;
        if (i4 == 0) {
            int i5 = 44 / 0;
        }
    }

    public static final /* synthetic */ void access$setTargetOffsetTop(PullToRefreshView pullToRefreshView, int i) {
        int i2 = 2 % 2;
        int i3 = IPostMessageService + 75;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        pullToRefreshView.IsEnabledMessageCompanion(i);
        if (i4 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static int IsEnabledMessageCompanion(Context p0, int p1) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 81;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        int i4 = (int) (p1 * p0.getResources().getDisplayMetrics().density);
        int i5 = IPostMessageService + 45;
        IPostMessageServiceDefault = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    @Override // android.view.View
    protected final void onMeasure(int p0, int p1) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 79;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        super.onMeasure(p0, p1);
        IsEnabledMessageCompanion(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1089977639, new Object[]{this}, -1089977637);
        if (this.IsEnabledMessageCompanion == null) {
            return;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingRight()) - getPaddingLeft(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824);
        View view = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(view);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.ColorUtils.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        int i4 = IPostMessageServiceDefault + 109;
        IPostMessageService = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 4 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a A[PHI: r5
      0x003a: PHI (r5v4 android.view.View) = (r5v3 android.view.View), (r5v12 android.view.View) binds: [B:15:0x0038, B:12:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtilsCompanion(java.lang.Object[] r8) {
        /*
            r0 = 0
            r8 = r8[r0]
            br.com.xp.components.PullToRefreshView r8 = (br.com.xp.components.PullToRefreshView) r8
            r1 = 2
            int r2 = r1 % r1
            android.view.View r2 = r8.IsEnabledMessageCompanion
            r3 = 0
            if (r2 == 0) goto Le
            return r3
        Le:
            int r2 = r8.getChildCount()
            if (r2 <= 0) goto L69
            int r2 = r8.getChildCount()
            r4 = r0
        L19:
            if (r4 >= r2) goto L69
            int r5 = br.com.xp.components.PullToRefreshView.IPostMessageServiceDefault
            int r5 = r5 + 13
            int r6 = r5 % 128
            br.com.xp.components.PullToRefreshView.IPostMessageService = r6
            int r5 = r5 % r1
            if (r5 == 0) goto L32
            android.view.View r5 = r8.getChildAt(r4)
            br.com.xp.components.XPProgressCircle r6 = r8.ColorUtils
            r7 = 96
            int r7 = r7 / r0
            if (r5 == r6) goto L66
            goto L3a
        L32:
            android.view.View r5 = r8.getChildAt(r4)
            br.com.xp.components.XPProgressCircle r6 = r8.ColorUtils
            if (r5 == r6) goto L66
        L3a:
            r8.IsEnabledMessageCompanion = r5
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r5 = r5.getPaddingBottom()
            r8._BOUNDARY = r5
            android.view.View r5 = r8.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r5 = r5.getPaddingLeft()
            r8._CREATION = r5
            android.view.View r5 = r8.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r5 = r5.getPaddingRight()
            r8.CoroutineDebuggingKt = r5
            android.view.View r5 = r8.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r5 = r5.getPaddingTop()
            r8.ICustomTabsCallbackDefault = r5
        L66:
            int r4 = r4 + 1
            goto L19
        L69:
            int r8 = br.com.xp.components.PullToRefreshView.IPostMessageService
            int r8 = r8 + 47
            int r0 = r8 % 128
            br.com.xp.components.PullToRefreshView.IPostMessageServiceDefault = r0
            int r8 = r8 % r1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.PullToRefreshView.ColorUtilsCompanion(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessage(java.lang.Object[] r13) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.PullToRefreshView.IsEnabledMessage(java.lang.Object[]):java.lang.Object");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!isEnabled()) {
            return false;
        }
        if (!this.WakelockPlusApiCompanioncodec2) {
            int i2 = IPostMessageService + 37;
            IPostMessageServiceDefault = i2 % 128;
            int i3 = i2 % 2;
            return super.onTouchEvent(p0);
        }
        int iIsEnabledMessage = MotionEventCompat.IsEnabledMessage(p0);
        if (iIsEnabledMessage != 1) {
            int i4 = IPostMessageServiceDefault + 61;
            int i5 = i4 % 128;
            IPostMessageService = i5;
            if (i4 % 2 == 0 ? iIsEnabledMessage == 2 : iIsEnabledMessage == 4) {
                int iColorUtilsCompanion = MotionEventCompat.ColorUtilsCompanion(p0, this.ToggleMessage);
                if (iColorUtilsCompanion < 0) {
                    int i6 = IPostMessageService + 11;
                    IPostMessageServiceDefault = i6 % 128;
                    int i7 = i6 % 2;
                    return false;
                }
                float fFlutterError = (MotionEventCompat.FlutterError(p0, iColorUtilsCompanion) - this.ArtificialStackFrames) * FlutterError;
                float f = fFlutterError / this.IsEnabledMessage;
                this.WakelockPlusApiCompanion = f;
                if (f < 0.0f) {
                    int i8 = IPostMessageServiceDefault + 109;
                    IPostMessageService = i8 % 128;
                    return i8 % 2 != 0;
                }
                float fMin = Math.min(1.0f, Math.abs(f));
                float fAbs = Math.abs(fFlutterError);
                float f2 = this.IsEnabledMessage;
                double dMax = Math.max(0.0f, Math.min(fAbs - f2, f2 * 2.0f) / f2) / 4.0f;
                IsEnabledMessageCompanion(((int) ((fMin * f2) + (((((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f) * f2) / 2.0f))) - this.WakelockPlusApi);
                this.ColorUtils.setProgress((int) (this.WakelockPlusApiCompanion * 100.0f));
            } else {
                int i9 = i5 + 39;
                IPostMessageServiceDefault = i9 % 128;
                if (i9 % 2 != 0 ? iIsEnabledMessage != 3 : iIsEnabledMessage != 2) {
                    if (iIsEnabledMessage == 5) {
                        this.ToggleMessage = MotionEventCompat.ColorUtils(p0, MotionEventCompat.ColorUtilsCompanion(p0));
                    } else if (iIsEnabledMessage == 6) {
                        int i10 = i5 + 119;
                        IPostMessageServiceDefault = i10 % 128;
                        if (i10 % 2 == 0) {
                            IsEnabledMessageCompanion(p0);
                            Object obj = null;
                            obj.hashCode();
                            throw null;
                        }
                        IsEnabledMessageCompanion(p0);
                    }
                }
            }
            return true;
        }
        int i11 = this.ToggleMessage;
        int i12 = IsEnabledMessageCompanion;
        if (i11 == i12) {
            int i13 = IPostMessageServiceDefault + 115;
            IPostMessageService = i13 % 128;
            return i13 % 2 != 0;
        }
        float fFlutterError2 = MotionEventCompat.FlutterError(p0, MotionEventCompat.ColorUtilsCompanion(p0, i11));
        float f3 = this.ArtificialStackFrames;
        float f4 = FlutterError;
        this.WakelockPlusApiCompanioncodec2 = false;
        if ((fFlutterError2 - f3) * f4 > this.IsEnabledMessage) {
            ColorUtils(true, true);
        } else {
            this.ToggleMessageCompanion = false;
            FlutterError();
        }
        this.ToggleMessage = i12;
        return false;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        this.WakelockPlusApiCodec = this.WakelockPlusApi;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = this.WakelockPlusApiCompanion;
        reset();
        setDuration(500L);
        setInterpolator(this.ColorUtilsCompanion);
        setAnimationListener(this.ICustomTabsServiceDefault);
        View view = this.IsEnabledMessageCompanion;
        if (view != null) {
            int i2 = IPostMessageService + 89;
            IPostMessageServiceDefault = i2 % 128;
            int i3 = i2 % 2;
            view.clearAnimation();
            int i4 = IPostMessageService + 105;
            IPostMessageServiceDefault = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 / 3;
            }
        }
        View view2 = this.IsEnabledMessageCompanion;
        if (view2 != null) {
            view2.startAnimation(this.ICustomTabsCallbackStubProxy);
        }
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 1;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCodec = this.WakelockPlusApi;
        float f = this.WakelockPlusApiCompanion;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = f;
        long jAbs = Math.abs((long) (WakelockPlusApi * f));
        reset();
        setDuration(jAbs);
        setInterpolator(this.ColorUtilsCompanion);
        setAnimationListener(this.ICustomTabsServiceDefault);
        View view = this.IsEnabledMessageCompanion;
        if (view != null) {
            int i4 = IPostMessageService + 59;
            IPostMessageServiceDefault = i4 % 128;
            int i5 = i4 % 2;
            view.clearAnimation();
        }
        View view2 = this.IsEnabledMessageCompanion;
        if (view2 != null) {
            view2.startAnimation(this.ICustomTabsCallbackStubProxy);
            int i6 = IPostMessageServiceDefault + 83;
            IPostMessageService = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = r5.WakelockPlusApi
            r5.WakelockPlusApiCodec = r1
            float r1 = r5.WakelockPlusApiCompanion
            r5.WakelockPlusApiCompanionExternalSyntheticLambda0 = r1
            br.com.xp.components.PullToRefreshView$mAnimateToCorrectPosition$1 r1 = r5.ICustomTabsCallback_Parcel
            r1.reset()
            br.com.xp.components.PullToRefreshView$mAnimateToCorrectPosition$1 r1 = r5.ICustomTabsCallback_Parcel
            int r2 = br.com.xp.components.PullToRefreshView.WakelockPlusApi
            long r2 = (long) r2
            r1.setDuration(r2)
            br.com.xp.components.PullToRefreshView$mAnimateToCorrectPosition$1 r1 = r5.ICustomTabsCallback_Parcel
            android.view.animation.Interpolator r2 = r5.ColorUtilsCompanion
            r1.setInterpolator(r2)
            android.view.View r1 = r5.IsEnabledMessageCompanion
            if (r1 == 0) goto L26
            r1.clearAnimation()
        L26:
            android.view.View r1 = r5.IsEnabledMessageCompanion
            if (r1 == 0) goto L49
            int r2 = br.com.xp.components.PullToRefreshView.IPostMessageService
            int r2 = r2 + 95
            int r3 = r2 % 128
            br.com.xp.components.PullToRefreshView.IPostMessageServiceDefault = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L3d
            br.com.xp.components.PullToRefreshView$mAnimateToCorrectPosition$1 r2 = r5.ICustomTabsCallback_Parcel
            android.view.animation.Animation r2 = (android.view.animation.Animation) r2
            r1.startAnimation(r2)
            goto L49
        L3d:
            br.com.xp.components.PullToRefreshView$mAnimateToCorrectPosition$1 r0 = r5.ICustomTabsCallback_Parcel
            android.view.animation.Animation r0 = (android.view.animation.Animation) r0
            r1.startAnimation(r0)
            r0 = 0
            r0.hashCode()
            throw r0
        L49:
            boolean r1 = r5.ToggleMessageCompanion
            if (r1 == 0) goto L73
            int r1 = br.com.xp.components.PullToRefreshView.IPostMessageService
            int r2 = r1 + 31
            int r3 = r2 % 128
            br.com.xp.components.PullToRefreshView.IPostMessageServiceDefault = r3
            int r2 = r2 % r0
            boolean r2 = r5.WakelockPlusApiCompanionExternalSyntheticLambda1
            if (r2 == 0) goto L73
            int r1 = r1 + 81
            int r2 = r1 % 128
            br.com.xp.components.PullToRefreshView.IPostMessageServiceDefault = r2
            int r1 = r1 % r0
            br.com.xp.components.PullToRefreshView$OnRefreshListener r0 = r5.ICustomTabsCallback
            if (r1 != 0) goto L6a
            r1 = 0
            int r1 = r1 / r1
            if (r0 == 0) goto L70
            goto L6c
        L6a:
            if (r0 == 0) goto L70
        L6c:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            goto L73
        L70:
            r5.FlutterError()
        L73:
            android.view.View r0 = r5.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getTop()
            r5.WakelockPlusApi = r0
            android.view.View r0 = r5.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = r5._CREATION
            int r2 = r5.ICustomTabsCallbackDefault
            int r3 = r5.CoroutineDebuggingKt
            int r4 = r5.IsEnabledMessage
            r0.setPadding(r1, r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.PullToRefreshView.IsEnabledMessage():void");
    }

    private final void IsEnabledMessageCompanion(float p0) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 123;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.WakelockPlusApiCodec;
        int i5 = i4 - ((int) (i4 * p0));
        float f = this.WakelockPlusApiCompanionExternalSyntheticLambda0 * (1.0f - p0);
        View view = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(view);
        int top = view.getTop();
        this.WakelockPlusApiCompanion = f;
        this.ColorUtils.setProgress((int) (f * 100.0f));
        View view2 = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(view2);
        view2.setPadding(this._CREATION, this.ICustomTabsCallbackDefault, this.CoroutineDebuggingKt, this._BOUNDARY + i5);
        IsEnabledMessageCompanion(i5 - top);
        int i6 = IPostMessageService + 11;
        IPostMessageServiceDefault = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setRefreshing(boolean refreshing) {
        int i = 2 % 2;
        if (this.ToggleMessageCompanion != refreshing) {
            int i2 = IPostMessageService + 27;
            IPostMessageServiceDefault = i2 % 128;
            ColorUtils(refreshing, i2 % 2 == 0);
            int i3 = IPostMessageService + 123;
            IPostMessageServiceDefault = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    private final void ColorUtils(boolean p0, boolean p1) {
        int i = 2 % 2;
        if (this.ToggleMessageCompanion != p0) {
            int i2 = IPostMessageServiceDefault + 99;
            IPostMessageService = i2 % 128;
            if (i2 % 2 != 0) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = p1;
                IsEnabledMessageCompanion(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1089977639, new Object[]{this}, -1089977637);
                this.ToggleMessageCompanion = p0;
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = p1;
            IsEnabledMessageCompanion(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1089977639, new Object[]{this}, -1089977637);
            this.ToggleMessageCompanion = p0;
            if (!(!p0)) {
                IsEnabledMessage();
                this.ColorUtils.setIndeterminate(true);
                return;
            }
            FlutterError();
            this.ColorUtils.setIndeterminate(false);
            int i3 = IPostMessageServiceDefault + 93;
            IPostMessageService = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        if (!this.ToggleMessageCompanion) {
            return;
        }
        int i2 = IPostMessageServiceDefault + 17;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
        IsEnabledMessageCompanion(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1089977639, new Object[]{this}, -1089977637);
        this.ToggleMessageCompanion = false;
        ColorUtils();
        this.ColorUtils.setIndeterminate(false);
        int i4 = IPostMessageServiceDefault + 7;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessageCompanion(MotionEvent p0) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 123;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            int iColorUtilsCompanion = MotionEventCompat.ColorUtilsCompanion(p0);
            if (MotionEventCompat.ColorUtils(p0, iColorUtilsCompanion) == this.ToggleMessage) {
                this.ToggleMessage = MotionEventCompat.ColorUtils(p0, iColorUtilsCompanion == 0 ? 1 : 0);
            }
            int i3 = IPostMessageServiceDefault + 89;
            IPostMessageService = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            return;
        }
        MotionEventCompat.ColorUtils(p0, MotionEventCompat.ColorUtilsCompanion(p0));
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if ((r3 % 2) == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
    
        return -1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        r3 = null;
        r3.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
    
        return androidx.core.view.MotionEventCompat.FlutterError(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0016, code lost:
    
        if (r4 < 0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
    
        if (r4 < 0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        r3 = br.com.xp.components.PullToRefreshView.IPostMessageService + 13;
        br.com.xp.components.PullToRefreshView.IPostMessageServiceDefault = r3 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static float IsEnabledMessageCompanion(android.view.MotionEvent r3, int r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.components.PullToRefreshView.IPostMessageService
            int r1 = r1 + 9
            int r2 = r1 % 128
            br.com.xp.components.PullToRefreshView.IPostMessageServiceDefault = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L19
            int r4 = androidx.core.view.MotionEventCompat.ColorUtilsCompanion(r3, r4)
            r1 = 78
            int r1 = r1 / 0
            if (r4 >= 0) goto L32
            goto L1f
        L19:
            int r4 = androidx.core.view.MotionEventCompat.ColorUtilsCompanion(r3, r4)
            if (r4 >= 0) goto L32
        L1f:
            int r3 = br.com.xp.components.PullToRefreshView.IPostMessageService
            int r3 = r3 + 13
            int r4 = r3 % 128
            br.com.xp.components.PullToRefreshView.IPostMessageServiceDefault = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L2d
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L36
        L2d:
            r3 = 0
            r3.hashCode()
            throw r3
        L32:
            float r3 = androidx.core.view.MotionEventCompat.FlutterError(r3, r4)
        L36:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.PullToRefreshView.IsEnabledMessageCompanion(android.view.MotionEvent, int):float");
    }

    private final void IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 81;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        View view = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(view);
        view.offsetTopAndBottom(p0);
        IsEnabledMessage(p0);
        View view2 = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(view2);
        this.WakelockPlusApi = view2.getTop();
        int i4 = IPostMessageServiceDefault + 69;
        IPostMessageService = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 7;
        IPostMessageService = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.offsetTopAndBottom(p0);
            this.Messages_gKt = this.ColorUtils.getTop();
        } else {
            this.ColorUtils.offsetTopAndBottom(p0);
            this.Messages_gKt = this.ColorUtils.getTop();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtils(java.lang.Object[] r10) {
        /*
            r0 = 0
            r10 = r10[r0]
            br.com.xp.components.PullToRefreshView r10 = (br.com.xp.components.PullToRefreshView) r10
            r1 = 2
            int r2 = r1 % r1
            android.view.View r2 = r10.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r3 = -1
            boolean r2 = r2.canScrollVertically(r3)
            android.view.View r4 = r10.IsEnabledMessageCompanion
            boolean r5 = r4 instanceof android.view.ViewGroup
            if (r5 == 0) goto L72
            int r5 = br.com.xp.components.PullToRefreshView.IPostMessageServiceDefault
            int r5 = r5 + 59
            int r6 = r5 % 128
            br.com.xp.components.PullToRefreshView.IPostMessageService = r6
            int r5 = r5 % r1
            r6 = 1
            java.lang.String r7 = ""
            if (r5 == 0) goto L31
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r7)
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            int r4 = r4.getChildCount()
            r5 = r6
            goto L3b
        L31:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r7)
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            int r4 = r4.getChildCount()
            r5 = r0
        L3b:
            if (r5 >= r4) goto L72
            int r8 = br.com.xp.components.PullToRefreshView.IPostMessageServiceDefault
            int r8 = r8 + 11
            int r9 = r8 % 128
            br.com.xp.components.PullToRefreshView.IPostMessageService = r9
            int r8 = r8 % r1
            if (r8 == 0) goto L5d
            android.view.View r8 = r10.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8, r7)
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            android.view.View r8 = r8.getChildAt(r5)
            boolean r8 = r8.canScrollVertically(r3)
            r9 = 12
            int r9 = r9 / r0
            if (r8 == 0) goto L6f
            goto L6e
        L5d:
            android.view.View r8 = r10.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8, r7)
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            android.view.View r8 = r8.getChildAt(r5)
            boolean r8 = r8.canScrollVertically(r3)
            if (r8 == 0) goto L6f
        L6e:
            r2 = r6
        L6f:
            int r5 = r5 + 1
            goto L3b
        L72:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r2)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.PullToRefreshView.ColorUtils(java.lang.Object[]):java.lang.Object");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean p0, int p1, int p2, int p3, int p4) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 121;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1089977639, new Object[]{this}, -1089977637);
        if (this.IsEnabledMessageCompanion != null) {
            int measuredHeight = getMeasuredHeight();
            int measuredWidth = getMeasuredWidth();
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int paddingRight = getPaddingRight();
            int paddingBottom = getPaddingBottom();
            View view = this.IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(view);
            int i4 = this.WakelockPlusApi;
            int i5 = (measuredWidth + paddingLeft) - paddingRight;
            view.layout(paddingLeft, paddingTop + i4, i5, ((paddingTop + measuredHeight) - paddingBottom) + i4);
            XPProgressCircle xPProgressCircle = this.ColorUtils;
            int i6 = this.Messages_gKt;
            xPProgressCircle.layout(paddingLeft, i6, i5, i6 + ServerConfiguration.DEFAULT_MAX_BEACON_SIZE_KB_SAAS);
            return;
        }
        int i7 = IPostMessageService + 47;
        IPostMessageServiceDefault = i7 % 128;
        int i8 = i7 % 2;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\n\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0007\u0010\rR\u0014\u0010\u0005\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\t\u0010\u0006"}, d2 = {"Lbr/com/xp/components/PullToRefreshView$Companion;", "", "<init>", "()V", "", "ColorUtils", "I", "FlutterError", "WakelockPlusApi", "IsEnabledMessageCompanion", "IsEnabledMessage", "ColorUtilsCompanion", "", CoreConstants.Wrapper.Type.FLUTTER, "ToggleMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setOnRefreshListener(OnRefreshListener listener) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 49;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(listener, "");
        this.ICustomTabsCallback = listener;
        int i4 = IPostMessageService + 85;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent p0) {
        return ((Boolean) IsEnabledMessageCompanion(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -1861154708, new Object[]{this, p0}, 1861154708)).booleanValue();
    }

    private final void ColorUtilsCompanion() {
        IsEnabledMessageCompanion(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1089977639, new Object[]{this}, -1089977637);
    }

    private final boolean IsEnabledMessageCompanion() {
        return ((Boolean) IsEnabledMessageCompanion(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -1421370727, new Object[]{this}, 1421370728)).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PullToRefreshView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = IEngagementSignalsCallbackDefault + 15;
        IEngagementSignalsCallbackStub = i % 128;
        int i2 = i % 2;
    }
}
