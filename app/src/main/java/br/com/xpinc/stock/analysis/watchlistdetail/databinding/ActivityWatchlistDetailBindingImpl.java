package br.com.xpinc.stock.analysis.watchlistdetail.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ViewFlipper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwner;
import br.com.xp.repository.BuildConfig;
import br.com.xpinc.stock.analysis.watchlistdetail.BR;
import br.com.xpinc.stock.analysis.watchlistdetail.R;
import br.com.xpinc.stock.analysis.watchlistdetail.generated.callback.OnClickListener;
import br.com.xpinc.stock.analysis.watchlistdetail.generated.callback.OnScrubEndListener;
import br.com.xpinc.stock.analysis.watchlistdetail.generated.callback.OnScrubListener;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel;
import br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView;
import br.com.xpinc.stock.widget.xpviewcomponents.XPSimpleFilter;
import br.com.xpinc.stock.widget.xpviewcomponents.XPStatusView;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartView;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.guide.GuideLineView;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.simplebar.SimpleBarChartView;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.digests.Kangaroo;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityWatchlistDetailBindingImpl extends ActivityWatchlistDetailBinding implements OnScrubListener.Listener, OnClickListener.Listener, OnScrubEndListener.Listener {
    private static int INotificationSideChannel = 0;
    private static int INotificationSideChannelStub = 1;
    private static final SparseIntArray IPostMessageService;
    private static final ViewDataBinding.IncludedLayouts IPostMessageServiceDefault;
    private static int ITrustedWebActivityServiceStub = 1;
    private static int ITrustedWebActivityService_Parcel;
    private final br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubEndListener IEngagementSignalsCallback_Parcel;
    private Function0Impl INotificationSideChannelDefault;
    private final br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubListener IPostMessageServiceStub;
    private final br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubEndListener IPostMessageServiceStubProxy;
    private final br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubListener IPostMessageService_Parcel;
    private final br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubEndListener ITrustedWebActivityCallback;
    private final View.OnClickListener ITrustedWebActivityCallbackDefault;
    private final View.OnClickListener ITrustedWebActivityCallbackStub;
    private long ITrustedWebActivityCallbackStubProxy;
    private final br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubListener ITrustedWebActivityCallback_Parcel;
    private final View.OnClickListener ITrustedWebActivityService;
    private final View.OnClickListener ITrustedWebActivityServiceDefault;
    private final ConstraintLayout ITrustedWebActivityServiceStubProxy;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i;
        int i8 = ~i6;
        int i9 = (~((~i3) | i8)) | i7;
        int i10 = i | i8;
        int i11 = (~(i3 | i7 | i8)) | (~(i6 | i));
        int i12 = i6 + i + i4 + (2049387148 * i5) + ((-609071723) * i2);
        int i13 = i12 * i12;
        int i14 = ((1483459036 * i6) - 1284505600) + (2005429323 * i) + (i9 * 1605645861) + (1083675574 * i10) + (1605645861 * i11) + ((-1205862400) * i4) + ((-243269632) * i5) + ((-895483904) * i2) + ((-1334837248) * i13);
        int i15 = ((i6 * 335895516) - 1139737737) + (i * 335898315) + (i9 * 933) + (i10 * (-1866)) + (i11 * 933) + (i4 * 335896449) + (i5 * (-616405876)) + (i2 * 126640917) + (i13 * 2020605952);
        int i16 = i14 + (i15 * i15 * (-544210944));
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? i16 != 5 ? FlutterError(objArr) : Messages_gKt(objArr) : IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(32);
        IPostMessageServiceDefault = includedLayouts;
        includedLayouts.setIncludes(5, new String[]{"include_detail_header_watchlist"}, new int[]{18}, new int[]{R.layout.ColorUtils});
        includedLayouts.setIncludes(10, new String[]{"layout_description_chart", "layout_line_description_chart"}, new int[]{19, 20}, new int[]{R.layout.ToggleMessage, R.layout.ToggleMessageCompanion});
        SparseIntArray sparseIntArray = new SparseIntArray();
        IPostMessageService = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 21);
        sparseIntArray.put(R.id.ColorUtils, 22);
        sparseIntArray.put(R.id.ColorUtilsCompanion, 23);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 24);
        sparseIntArray.put(R.id.CoroutineDebuggingKt, 25);
        sparseIntArray.put(R.id.WakelockPlusApi, 26);
        sparseIntArray.put(R.id.Messages_gKt, 27);
        sparseIntArray.put(R.id.IsEnabledMessage, 28);
        sparseIntArray.put(R.id.ICustomTabsCallbackDefault, 29);
        sparseIntArray.put(R.id.ToggleMessageCompanion, 30);
        sparseIntArray.put(R.id.WakelockPlusApiCompanioncodec2, 31);
        int i = ITrustedWebActivityServiceStub + 107;
        INotificationSideChannel = i % 128;
        int i2 = i % 2;
    }

    public ActivityWatchlistDetailBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 32, IPostMessageServiceDefault, IPostMessageService));
    }

    private ActivityWatchlistDetailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ImageView) objArr[23], (FrameLayout) objArr[22], (CandleChartView) objArr[8], (ImageView) objArr[11], (LayoutDescriptionChartBinding) objArr[19], (ViewFlipper) objArr[7], (ConstraintLayout) objArr[14], (ConstraintLayout) objArr[28], (SomaButton) objArr[27], (FrameLayout) objArr[26], (View) objArr[4], (GuideLineView) objArr[3], (FrameLayout) objArr[5], (IncludeDetailHeaderWatchlistBinding) objArr[18], (ImageView) objArr[17], (ImageView) objArr[15], (XPStatusView) objArr[30], (LineChartView) objArr[9], (LayoutLineDescriptionChartBinding) objArr[20], (SomaTextView) objArr[24], (MotionLayout) objArr[21], (XPProgressView) objArr[31], (XPProgressView) objArr[25], (RecyclerView) objArr[13], (SimpleBarChartView) objArr[6], (SomaTextView) objArr[16], (SomaTextView) objArr[29], (XPSimpleFilter) objArr[12], (SomaToolbar) objArr[1], (ViewFlipper) objArr[2], (ViewFlipper) objArr[10]);
        this.ITrustedWebActivityCallbackStubProxy = -1L;
        this.IsEnabledMessage.setTag(null);
        this.ColorUtils.setTag(null);
        setContainedBinding(this.FlutterError);
        this.ToggleMessage.setTag(null);
        this.Messages_gKt.setTag(null);
        this.WakelockPlusApiCompanioncodec2.setTag(null);
        this.WakelockPlusApiCodec.setTag(null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.setTag(null);
        setContainedBinding(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        this.ArtificialStackFrames.setTag(null);
        this.CoroutineDebuggingKt.setTag(null);
        this.ICustomTabsCallback.setTag(null);
        setContainedBinding(this._CREATION);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ITrustedWebActivityServiceStubProxy = constraintLayout;
        constraintLayout.setTag(null);
        this.ICustomTabsServiceDefault.setTag(null);
        this.ICustomTabsServiceStubProxy.setTag(null);
        this.IEngagementSignalsCallback.setTag(null);
        this.ICustomTabsService_Parcel.setTag(null);
        this.IEngagementSignalsCallbackDefault.setTag(null);
        this.IEngagementSignalsCallbackStubProxy.setTag(null);
        this.IEngagementSignalsCallbackStub.setTag(null);
        setRootTag(view);
        this.IPostMessageServiceStub = new OnScrubListener(this, 2);
        this.ITrustedWebActivityService = new OnClickListener(this, 9);
        this.IEngagementSignalsCallback_Parcel = new OnScrubEndListener(this, 1);
        this.ITrustedWebActivityCallbackStub = new OnClickListener(this, 8);
        this.ITrustedWebActivityServiceDefault = new OnClickListener(this, 7);
        this.ITrustedWebActivityCallback_Parcel = new OnScrubListener(this, 6);
        this.ITrustedWebActivityCallback = new OnScrubEndListener(this, 5);
        this.IPostMessageService_Parcel = new OnScrubListener(this, 4);
        this.ITrustedWebActivityCallbackDefault = new OnClickListener(this, 10);
        this.IPostMessageServiceStubProxy = new OnScrubEndListener(this, 3);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ITrustedWebActivityCallbackStubProxy = 268435456L;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.invalidateAll();
        this.FlutterError.invalidateAll();
        this._CREATION.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.ITrustedWebActivityCallbackStubProxy != 0) {
                return true;
            }
            return this.WakelockPlusApiCompanionExternalSyntheticLambda0.hasPendingBindings() || this.FlutterError.hasPendingBindings() || this._CREATION.hasPendingBindings();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        r5 = br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBindingImpl.ITrustedWebActivityService_Parcel + 117;
        br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBindingImpl.INotificationSideChannelStub = r5 % 128;
        r5 = r5 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (br.com.xpinc.stock.analysis.watchlistdetail.BR.ColorUtils == r5) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (br.com.xpinc.stock.analysis.watchlistdetail.BR.ColorUtils == r5) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        IsEnabledMessage((br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel) r6);
     */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean setVariable(int r5, java.lang.Object r6) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBindingImpl.ITrustedWebActivityService_Parcel
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBindingImpl.INotificationSideChannelStub = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L17
            int r1 = br.com.xpinc.stock.analysis.watchlistdetail.BR.ColorUtils
            r3 = 53
            int r3 = r3 / r2
            if (r1 != r5) goto L22
            goto L1b
        L17:
            int r1 = br.com.xpinc.stock.analysis.watchlistdetail.BR.ColorUtils
            if (r1 != r5) goto L22
        L1b:
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel r6 = (br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel) r6
            r4.IsEnabledMessage(r6)
            r2 = 1
            goto L2b
        L22:
            int r5 = br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBindingImpl.ITrustedWebActivityService_Parcel
            int r5 = r5 + 117
            int r6 = r5 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBindingImpl.INotificationSideChannelStub = r6
            int r5 = r5 % r0
        L2b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBindingImpl.setVariable(int, java.lang.Object):boolean");
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBinding
    public final void IsEnabledMessage(WatchlistDetailViewModel watchlistDetailViewModel) {
        this.ICustomTabsCallbackDefault = watchlistDetailViewModel;
        synchronized (this) {
            this.ITrustedWebActivityCallbackStubProxy |= 134217728;
        }
        notifyPropertyChanged(BR.ColorUtils);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        int i = 2 % 2;
        int i2 = ITrustedWebActivityService_Parcel + 81;
        INotificationSideChannelStub = i2 % 128;
        int i3 = i2 % 2;
        super.setLifecycleOwner(lifecycleOwner);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.setLifecycleOwner(lifecycleOwner);
        this.FlutterError.setLifecycleOwner(lifecycleOwner);
        this._CREATION.setLifecycleOwner(lifecycleOwner);
        int i4 = INotificationSideChannelStub + 39;
        ITrustedWebActivityService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01d4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onFieldChange(int r12, java.lang.Object r13, int r14) {
        /*
            Method dump skipped, instruction units count: 586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBindingImpl.onFieldChange(int, java.lang.Object, int):boolean");
    }

    private boolean WakelockPlusApiCodec(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.ITrustedWebActivityCallbackStubProxy |= 1;
        }
        return true;
    }

    private boolean WakelockPlusApi(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.ITrustedWebActivityCallbackStubProxy |= 2;
        }
        return true;
    }

    private boolean ICustomTabsCallbackStub(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.ITrustedWebActivityCallbackStubProxy |= 4;
        }
        return true;
    }

    private boolean _CREATION(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.ITrustedWebActivityCallbackStubProxy |= 8;
        }
        return true;
    }

    private boolean CoroutineDebuggingKt(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.ITrustedWebActivityCallbackStubProxy |= 16;
        }
        return true;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        ActivityWatchlistDetailBindingImpl activityWatchlistDetailBindingImpl = (ActivityWatchlistDetailBindingImpl) objArr[0];
        if (((Number) objArr[1]).intValue() != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (activityWatchlistDetailBindingImpl) {
            activityWatchlistDetailBindingImpl.ITrustedWebActivityCallbackStubProxy |= 32;
        }
        return true;
    }

    private boolean ICustomTabsCallbackStubProxy(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.ITrustedWebActivityCallbackStubProxy |= 64;
        }
        return true;
    }

    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.ITrustedWebActivityCallbackStubProxy |= 128;
        }
        return true;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        ActivityWatchlistDetailBindingImpl activityWatchlistDetailBindingImpl = (ActivityWatchlistDetailBindingImpl) objArr[0];
        if (((Number) objArr[1]).intValue() != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (activityWatchlistDetailBindingImpl) {
            activityWatchlistDetailBindingImpl.ITrustedWebActivityCallbackStubProxy |= 256;
        }
        return true;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ActivityWatchlistDetailBindingImpl activityWatchlistDetailBindingImpl = (ActivityWatchlistDetailBindingImpl) objArr[0];
        if (((Number) objArr[1]).intValue() != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (activityWatchlistDetailBindingImpl) {
            activityWatchlistDetailBindingImpl.ITrustedWebActivityCallbackStubProxy |= 512;
        }
        return true;
    }

    private boolean ICustomTabsServiceDefault(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.ITrustedWebActivityCallbackStubProxy |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean Messages_gKt(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.ITrustedWebActivityCallbackStubProxy |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        return true;
    }

    private boolean ToggleMessageCompanion(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.ITrustedWebActivityCallbackStubProxy |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        return true;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        ActivityWatchlistDetailBindingImpl activityWatchlistDetailBindingImpl = (ActivityWatchlistDetailBindingImpl) objArr[0];
        if (((Number) objArr[1]).intValue() != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (activityWatchlistDetailBindingImpl) {
            activityWatchlistDetailBindingImpl.ITrustedWebActivityCallbackStubProxy |= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
        }
        return true;
    }

    private boolean IsEnabledMessage(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.ITrustedWebActivityCallbackStubProxy |= PlaybackStateCompat.ACTION_PREPARE;
        }
        return true;
    }

    private boolean ColorUtils(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.ITrustedWebActivityCallbackStubProxy |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean ArtificialStackFrames(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.ITrustedWebActivityCallbackStubProxy |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        }
        return true;
    }

    private boolean ICustomTabsCallback_Parcel(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.ITrustedWebActivityCallbackStubProxy |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        }
        return true;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ActivityWatchlistDetailBindingImpl activityWatchlistDetailBindingImpl = (ActivityWatchlistDetailBindingImpl) objArr[0];
        if (((Number) objArr[1]).intValue() != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (activityWatchlistDetailBindingImpl) {
            activityWatchlistDetailBindingImpl.ITrustedWebActivityCallbackStubProxy |= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        }
        return true;
    }

    private boolean ICustomTabsServiceStubProxy(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.ITrustedWebActivityCallbackStubProxy |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
        }
        return true;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        ActivityWatchlistDetailBindingImpl activityWatchlistDetailBindingImpl = (ActivityWatchlistDetailBindingImpl) objArr[0];
        if (((Number) objArr[1]).intValue() != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (activityWatchlistDetailBindingImpl) {
            activityWatchlistDetailBindingImpl.ITrustedWebActivityCallbackStubProxy |= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
        return true;
    }

    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.ITrustedWebActivityCallbackStubProxy |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE;
        }
        return true;
    }

    private boolean ICustomTabsCallbackDefault(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.ITrustedWebActivityCallbackStubProxy |= PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
        }
        return true;
    }

    private boolean _BOUNDARY(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.ITrustedWebActivityCallbackStubProxy |= 8388608;
        }
        return true;
    }

    private boolean IEngagementSignalsCallback(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.ITrustedWebActivityCallbackStubProxy |= 16777216;
        }
        return true;
    }

    private boolean ICustomTabsCallback(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.ITrustedWebActivityCallbackStubProxy |= 33554432;
        }
        return true;
    }

    private boolean WakelockPlusApiCompanion(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.ITrustedWebActivityCallbackStubProxy |= 67108864;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0219  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            Method dump skipped, instruction units count: 1844
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBindingImpl.executeBindings():void");
    }

    public static class Function0Impl implements Function0<Unit> {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        private WatchlistDetailViewModel IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ Unit invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 9;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i4 = FlutterError + 63;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return unitIsEnabledMessageCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private Unit IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError + 75;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                this.IsEnabledMessage.IEngagementSignalsCallbackStub();
                return null;
            }
            this.IsEnabledMessage.IEngagementSignalsCallbackStub();
            int i3 = 40 / 0;
            return null;
        }

        public final Function0Impl ColorUtils(WatchlistDetailViewModel watchlistDetailViewModel) {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 23;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            this.IsEnabledMessage = watchlistDetailViewModel;
            if (i4 != 0) {
                function0Impl.hashCode();
                throw null;
            }
            function0Impl = watchlistDetailViewModel != null ? this : null;
            int i5 = i2 + 57;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return function0Impl;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r4 != null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0021, code lost:
    
        if (r4 != null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0023, code lost:
    
        r1 = br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBindingImpl.ITrustedWebActivityService_Parcel + 59;
        br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBindingImpl.INotificationSideChannelStub = r1 % 128;
        r1 = r1 % 2;
        r4.IsEnabledMessage(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        return;
     */
    @Override // br.com.xpinc.stock.analysis.watchlistdetail.generated.callback.OnScrubListener.Listener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(int r4, int r5) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            if (r4 == r0) goto L48
            r1 = 4
            if (r4 == r1) goto L30
            r1 = 6
            if (r4 != r1) goto L4f
            int r4 = br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBindingImpl.ITrustedWebActivityService_Parcel
            int r4 = r4 + 121
            int r1 = r4 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBindingImpl.INotificationSideChannelStub = r1
            int r4 = r4 % r0
            if (r4 != 0) goto L1f
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel r4 = r3.ICustomTabsCallbackDefault
            r1 = 50
            int r1 = r1 / 0
            if (r4 == 0) goto L4f
            goto L23
        L1f:
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel r4 = r3.ICustomTabsCallbackDefault
            if (r4 == 0) goto L4f
        L23:
            int r1 = br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBindingImpl.ITrustedWebActivityService_Parcel
            int r1 = r1 + 59
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBindingImpl.INotificationSideChannelStub = r2
            int r1 = r1 % r0
            r4.IsEnabledMessage(r5)
            return
        L30:
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel r4 = r3.ICustomTabsCallbackDefault
            if (r4 == 0) goto L4f
            int r1 = br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBindingImpl.INotificationSideChannelStub
            int r1 = r1 + 43
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBindingImpl.ITrustedWebActivityService_Parcel = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L43
            r4.IsEnabledMessage(r5)
            return
        L43:
            r4.IsEnabledMessage(r5)
            r4 = 0
            throw r4
        L48:
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel r4 = r3.ICustomTabsCallbackDefault
            if (r4 == 0) goto L4f
            r4.FlutterError(r5)
        L4f:
            int r4 = br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBindingImpl.ITrustedWebActivityService_Parcel
            int r4 = r4 + 25
            int r5 = r4 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBindingImpl.INotificationSideChannelStub = r5
            int r4 = r4 % r0
            if (r4 != 0) goto L5e
            r4 = 96
            int r4 = r4 / 0
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBindingImpl.IsEnabledMessage(int, int):void");
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.generated.callback.OnClickListener.Listener
    public final void ColorUtilsCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = ITrustedWebActivityService_Parcel + 49;
        INotificationSideChannelStub = i3 % 128;
        int i4 = i3 % 2;
        switch (i) {
            case 7:
                WatchlistDetailViewModel watchlistDetailViewModel = this.ICustomTabsCallbackDefault;
                if (watchlistDetailViewModel != null) {
                    int i5 = INotificationSideChannelStub + 17;
                    ITrustedWebActivityService_Parcel = i5 % 128;
                    int i6 = i5 % 2;
                    watchlistDetailViewModel.IEngagementSignalsCallback_Parcel();
                }
                break;
            case 8:
                WatchlistDetailViewModel watchlistDetailViewModel2 = this.ICustomTabsCallbackDefault;
                if (watchlistDetailViewModel2 != null) {
                    int i7 = INotificationSideChannelStub + 31;
                    ITrustedWebActivityService_Parcel = i7 % 128;
                    int i8 = i7 % 2;
                    watchlistDetailViewModel2.IPostMessageService_Parcel();
                }
                break;
            case 9:
                WatchlistDetailViewModel watchlistDetailViewModel3 = this.ICustomTabsCallbackDefault;
                if (watchlistDetailViewModel3 != null) {
                    int i9 = ITrustedWebActivityService_Parcel + 119;
                    INotificationSideChannelStub = i9 % 128;
                    if (i9 % 2 != 0) {
                        watchlistDetailViewModel3.ITrustedWebActivityServiceDefault();
                    } else {
                        watchlistDetailViewModel3.ITrustedWebActivityServiceDefault();
                        int i10 = 28 / 0;
                    }
                }
                break;
            case 10:
                WatchlistDetailViewModel watchlistDetailViewModel4 = this.ICustomTabsCallbackDefault;
                if (watchlistDetailViewModel4 != null) {
                    watchlistDetailViewModel4.ITrustedWebActivityCallback();
                }
                break;
        }
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.generated.callback.OnScrubEndListener.Listener
    public final void FlutterError(int i) {
        int i2 = 2 % 2;
        if (i == 1) {
            WatchlistDetailViewModel watchlistDetailViewModel = this.ICustomTabsCallbackDefault;
            if (watchlistDetailViewModel != null) {
                int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
                WatchlistDetailViewModel.IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 1895289712, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{watchlistDetailViewModel}, -1895289696);
                int i3 = INotificationSideChannelStub + 39;
                ITrustedWebActivityService_Parcel = i3 % 128;
                int i4 = i3 % 2;
                return;
            }
            return;
        }
        if (i == 3) {
            WatchlistDetailViewModel watchlistDetailViewModel2 = this.ICustomTabsCallbackDefault;
            if (watchlistDetailViewModel2 != null) {
                watchlistDetailViewModel2.ColorUtils();
                return;
            }
            return;
        }
        if (i == 5) {
            int i5 = ITrustedWebActivityService_Parcel + 73;
            INotificationSideChannelStub = i5 % 128;
            if (i5 % 2 != 0) {
                WatchlistDetailViewModel watchlistDetailViewModel3 = this.ICustomTabsCallbackDefault;
                if (watchlistDetailViewModel3 != null) {
                    watchlistDetailViewModel3.ColorUtils();
                    return;
                }
                return;
            }
            WatchlistDetailViewModel watchlistDetailViewModel4 = this.ICustomTabsCallbackDefault;
            throw null;
        }
    }

    private boolean ICustomTabsService_Parcel(int i) {
        return ((Boolean) ColorUtils(-433391158, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), new Object[]{this, Integer.valueOf(i)}, 433391160)).booleanValue();
    }

    private boolean ICustomTabsServiceStub(int i) {
        return ((Boolean) ColorUtils(573634273, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), new Object[]{this, Integer.valueOf(i)}, -573634273)).booleanValue();
    }

    private boolean ICustomTabsService(int i) {
        return ((Boolean) ColorUtils(-1470341080, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), new Object[]{this, Integer.valueOf(i)}, 1470341084)).booleanValue();
    }

    private boolean WakelockPlusApiCompanioncodec2(int i) {
        return ((Boolean) ColorUtils(1260465110, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), new Object[]{this, Integer.valueOf(i)}, -1260465107)).booleanValue();
    }

    private boolean ToggleMessage(int i) {
        return ((Boolean) ColorUtils(-1924690495, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), new Object[]{this, Integer.valueOf(i)}, 1924690496)).booleanValue();
    }

    private boolean IsEnabledMessageCompanion(int i) {
        return ((Boolean) ColorUtils(-1504071351, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), new Object[]{this, Integer.valueOf(i)}, 1504071356)).booleanValue();
    }
}
