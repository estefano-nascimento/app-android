package br.com.xpinc.soma.riskgenius;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.soma.riskgenius.databinding.SomaRiskGeniusChartBinding;
import br.com.xpinc.soma.riskgenius.databinding.SomaRiskGeniusChartSkeletonBinding;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.xpinc.soma.view.StateComponent;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "This will be replaced by SomaCardRisk in the next version of wallet risk.")
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0007\n\u0002\b\n\b\u0007\u0018\u0000 Q2\u00020\u00012\u00020\u0002:\u0001QB%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\u00020\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\rJ\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\rR\"\u0010\u001d\u001a\u00020\u001c8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R*\u00103\u001a\u0002012\u0006\u00102\u001a\u0002018\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R*\u00109\u001a\u00020\u00182\u0006\u00102\u001a\u00020\u00188\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b9\u0010;\"\u0004\b<\u0010=R\"\u0010>\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010D\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010?\u001a\u0004\bE\u0010A\"\u0004\bF\u0010CR\"\u0010H\u001a\u00020G8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001c\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010P"}, d2 = {"Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusChart;", "Landroid/widget/LinearLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "FlutterError", "()V", "Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusChartData;", "item", "setChartData", "(Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusChartData;)V", "", "Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusSubtitle;", "subtitles", "setSubtitles", "(Ljava/util/List;)V", "IsEnabledMessageCompanion", "", "p0", "IsEnabledMessage", "(Z)I", "Lbr/com/xpinc/soma/riskgenius/databinding/SomaRiskGeniusChartSkeletonBinding;", "bindingSkeleton", "Lbr/com/xpinc/soma/riskgenius/databinding/SomaRiskGeniusChartSkeletonBinding;", "getBindingSkeleton", "()Lbr/com/xpinc/soma/riskgenius/databinding/SomaRiskGeniusChartSkeletonBinding;", "setBindingSkeleton", "(Lbr/com/xpinc/soma/riskgenius/databinding/SomaRiskGeniusChartSkeletonBinding;)V", "Lbr/com/xpinc/soma/riskgenius/databinding/SomaRiskGeniusChartBinding;", "bindingNormal", "Lbr/com/xpinc/soma/riskgenius/databinding/SomaRiskGeniusChartBinding;", "getBindingNormal", "()Lbr/com/xpinc/soma/riskgenius/databinding/SomaRiskGeniusChartBinding;", "setBindingNormal", "(Lbr/com/xpinc/soma/riskgenius/databinding/SomaRiskGeniusChartBinding;)V", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "isHighRisk", "Z", "()Z", "setHighRisk", "(Z)V", "currentWalletHighRiskColor", "I", "getCurrentWalletHighRiskColor", "()I", "setCurrentWalletHighRiskColor", "(I)V", "currentWalletLowRiskColor", "getCurrentWalletLowRiskColor", "setCurrentWalletLowRiskColor", "", "itemMarginSeparator", CoreConstants.Wrapper.Type.FLUTTER, "getItemMarginSeparator", "()F", "setItemMarginSeparator", "(F)V", "ColorUtils", "Ljava/util/List;", "Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusChartData;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaRiskGeniusChart extends LinearLayout implements StateComponent {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private List<SomaRiskGeniusSubtitle> ColorUtils;
    private SomaRiskGeniusChartData IsEnabledMessage;
    private SomaRiskGeniusChartBinding bindingNormal;
    private SomaRiskGeniusChartSkeletonBinding bindingSkeleton;
    private StateComponent.State currentState;
    private View currentView;
    private int currentWalletHighRiskColor;
    private int currentWalletLowRiskColor;
    private boolean isHighRisk;
    private float itemMarginSeparator;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaRiskGeniusChart(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ColorUtilsCompanion + 61;
            int i4 = i3 % 128;
            Messages_gKt = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 27;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 % 2;
            }
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i8 = ColorUtilsCompanion + 63;
            Messages_gKt = i8 % 128;
            if (i8 % 2 == 0) {
                i = R.attr.ColorUtilsCompanion;
                int i9 = 96 / 0;
            } else {
                i = R.attr.ColorUtilsCompanion;
            }
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaRiskGeniusChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaRiskGeniusChart somaRiskGeniusChart = this;
        SomaRiskGeniusChartSkeletonBinding somaRiskGeniusChartSkeletonBindingIsEnabledMessage = SomaRiskGeniusChartSkeletonBinding.IsEnabledMessage(LayoutInflater.from(context), somaRiskGeniusChart);
        Intrinsics.checkNotNullExpressionValue(somaRiskGeniusChartSkeletonBindingIsEnabledMessage, "");
        this.bindingSkeleton = somaRiskGeniusChartSkeletonBindingIsEnabledMessage;
        SomaRiskGeniusChartBinding somaRiskGeniusChartBindingFlutterError = SomaRiskGeniusChartBinding.FlutterError(LayoutInflater.from(context), somaRiskGeniusChart);
        Intrinsics.checkNotNullExpressionValue(somaRiskGeniusChartBindingFlutterError, "");
        this.bindingNormal = somaRiskGeniusChartBindingFlutterError;
        LinearLayout linearLayoutIsEnabledMessageCompanion = somaRiskGeniusChartBindingFlutterError.IsEnabledMessageCompanion();
        Intrinsics.checkNotNullExpressionValue(linearLayoutIsEnabledMessageCompanion, "");
        this.currentView = linearLayoutIsEnabledMessageCompanion;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        this.itemMarginSeparator = context.getResources().getDimension(R.dimen.FlutterError);
        this.ColorUtils = CollectionsKt.emptyList();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatOnActiveChangeListener, i, 0);
        this.currentWalletHighRiskColor = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatToken1, ContextCompat.getColor(context, R.color.ColorUtils));
        this.currentWalletLowRiskColor = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatResultReceiverWrapper1, ContextCompat.getColor(context, R.color.ColorUtilsCompanion));
        this.itemMarginSeparator = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatResultReceiverWrapper, context.getResources().getDimension(R.dimen.FlutterError));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        FlutterError();
        int i4 = ColorUtilsCompanion + 117;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setHighRisk(boolean z) {
        int i = 2 % 2;
        this.isHighRisk = z;
        if (!this.ColorUtils.isEmpty()) {
            int i2 = Messages_gKt + 17;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessage();
            if (i3 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i4 = ColorUtilsCompanion + 47;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private void FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            removeAllViews();
            switch (WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()]) {
                case 1:
                    setCurrentView(this.bindingSkeleton.IsEnabledMessage());
                    int i3 = Messages_gKt + 103;
                    ColorUtilsCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        int i4 = 35 / 0;
                        return;
                    }
                    return;
                case 2:
                    setCurrentView(this.bindingNormal.IsEnabledMessageCompanion());
                    IsEnabledMessageCompanion();
                    return;
                case 3:
                case 4:
                case 5:
                case 6:
                    setVisibility(8);
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        removeAllViews();
        int i5 = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002b A[PHI: r1
      0x002b: PHI (r1v6 br.com.xpinc.soma.riskgenius.SomaRiskGeniusProgress) = (r1v5 br.com.xpinc.soma.riskgenius.SomaRiskGeniusProgress), (r1v12 br.com.xpinc.soma.riskgenius.SomaRiskGeniusProgress) binds: [B:8:0x0029, B:5:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setChartData(br.com.xpinc.soma.riskgenius.SomaRiskGeniusChartData r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.soma.riskgenius.SomaRiskGeniusChart.Messages_gKt
            int r1 = r1 + 21
            int r2 = r1 % 128
            br.com.xpinc.soma.riskgenius.SomaRiskGeniusChart.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 == 0) goto L20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            r5.IsEnabledMessage = r6
            br.com.xpinc.soma.riskgenius.databinding.SomaRiskGeniusChartBinding r1 = r5.bindingNormal
            br.com.xpinc.soma.riskgenius.SomaRiskGeniusProgress r1 = r1.IsEnabledMessage
            r3 = 45
            int r3 = r3 / r2
            if (r1 == 0) goto L47
            goto L2b
        L20:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            r5.IsEnabledMessage = r6
            br.com.xpinc.soma.riskgenius.databinding.SomaRiskGeniusChartBinding r1 = r5.bindingNormal
            br.com.xpinc.soma.riskgenius.SomaRiskGeniusProgress r1 = r1.IsEnabledMessage
            if (r1 == 0) goto L47
        L2b:
            long r3 = r6.ColorUtilsCompanion()
            r1.setPolicyRiskValue(r3)
            long r3 = r6.IsEnabledMessage()
            r1.setProfileRiskValue(r3)
            long r3 = r6.FlutterError()
            r1.setAfterRiskValue(r3)
            long r3 = r6.FlutterError()
            r1.setBeforeRiskValue(r3)
        L47:
            br.com.xpinc.soma.riskgenius.databinding.SomaRiskGeniusChartBinding r6 = r5.bindingNormal
            br.com.xpinc.soma.riskgenius.SomaRiskGeniusProgress r6 = r6.IsEnabledMessage
            if (r6 == 0) goto L65
            int r1 = br.com.xpinc.soma.riskgenius.SomaRiskGeniusChart.ColorUtilsCompanion
            int r1 = r1 + 91
            int r2 = r1 % 128
            br.com.xpinc.soma.riskgenius.SomaRiskGeniusChart.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L5d
            boolean r2 = r6.isHighRisk()
            goto L6e
        L5d:
            r6.isHighRisk()
            r6 = 0
            r6.hashCode()
            throw r6
        L65:
            int r6 = br.com.xpinc.soma.riskgenius.SomaRiskGeniusChart.ColorUtilsCompanion
            int r6 = r6 + 117
            int r1 = r6 % 128
            br.com.xpinc.soma.riskgenius.SomaRiskGeniusChart.Messages_gKt = r1
            int r6 = r6 % r0
        L6e:
            r5.setHighRisk(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.riskgenius.SomaRiskGeniusChart.setChartData(br.com.xpinc.soma.riskgenius.SomaRiskGeniusChartData):void");
    }

    public final void setSubtitles(List<SomaRiskGeniusSubtitle> subtitles) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(subtitles, "");
        LinearLayout linearLayout = this.bindingNormal.IsEnabledMessageCompanion;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        this.ColorUtils = subtitles;
        Iterator<T> it = subtitles.iterator();
        while (it.hasNext()) {
            int i4 = ColorUtilsCompanion + 67;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.areEqual((SomaRiskGeniusSubtitle) it.next(), CollectionsKt.first((List) subtitles));
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            SomaRiskGeniusSubtitle somaRiskGeniusSubtitle = (SomaRiskGeniusSubtitle) it.next();
            boolean zAreEqual = Intrinsics.areEqual(somaRiskGeniusSubtitle, CollectionsKt.first((List) subtitles));
            Integer numValueOf = zAreEqual ? Integer.valueOf(IsEnabledMessage(this.isHighRisk)) : somaRiskGeniusSubtitle.ColorUtils();
            int i5 = zAreEqual ? 0 : (int) this.itemMarginSeparator;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            SomaRiskGeniusChartSubtitleItem somaRiskGeniusChartSubtitleItem = new SomaRiskGeniusChartSubtitleItem(context, null, 0, 6, null);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(0, i5, 0, 0);
            somaRiskGeniusChartSubtitleItem.setLayoutParams(layoutParams);
            somaRiskGeniusChartSubtitleItem.setViewItem(somaRiskGeniusSubtitle);
            if (numValueOf != null) {
                int i6 = ColorUtilsCompanion + 33;
                Messages_gKt = i6 % 128;
                if (i6 % 2 == 0) {
                    somaRiskGeniusChartSubtitleItem.setChartIndexIconColor(numValueOf.intValue());
                    int i7 = 64 / 0;
                } else {
                    somaRiskGeniusChartSubtitleItem.setChartIndexIconColor(numValueOf.intValue());
                }
            }
            LinearLayout linearLayout2 = this.bindingNormal.IsEnabledMessageCompanion;
            if (linearLayout2 != null) {
                linearLayout2.addView(somaRiskGeniusChartSubtitleItem);
            }
        }
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<SomaRiskGeniusSubtitle> list = this.ColorUtils;
        Object obj = null;
        if (!(!list.isEmpty())) {
            int i4 = Messages_gKt + 45;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            list = null;
        }
        if (list != null) {
            int i6 = Messages_gKt + 23;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                setSubtitles(list);
                obj.hashCode();
                throw null;
            }
            setSubtitles(list);
        }
        SomaRiskGeniusChartData somaRiskGeniusChartData = this.IsEnabledMessage;
        if (somaRiskGeniusChartData != null) {
            setChartData(somaRiskGeniusChartData);
        }
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            setSubtitles(this.ColorUtils);
        } else {
            setSubtitles(this.ColorUtils);
            int i3 = 54 / 0;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusChart$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setItemMarginSeparator(float f) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Object obj = null;
        this.itemMarginSeparator = f;
        if (i4 != 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 99;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setCurrentWalletLowRiskColor(int i) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 65;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        this.currentWalletLowRiskColor = i;
        if (i5 != 0) {
            throw null;
        }
        int i6 = i4 + 53;
        Messages_gKt = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 32 / 0;
        }
    }

    public final void setCurrentWalletHighRiskColor(int i) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 123;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.currentWalletHighRiskColor = i;
        if (i4 != 0) {
            int i5 = 63 / 0;
        }
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setBindingSkeleton(SomaRiskGeniusChartSkeletonBinding somaRiskGeniusChartSkeletonBinding) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaRiskGeniusChartSkeletonBinding, "");
        this.bindingSkeleton = somaRiskGeniusChartSkeletonBinding;
        if (i3 != 0) {
            int i4 = 1 / 0;
        }
    }

    public final void setBindingNormal(SomaRiskGeniusChartBinding somaRiskGeniusChartBinding) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaRiskGeniusChartBinding, "");
        this.bindingNormal = somaRiskGeniusChartBinding;
        if (i3 != 0) {
            int i4 = 6 / 0;
        }
        int i5 = Messages_gKt + 85;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final boolean isHighRisk() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 73;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isHighRisk;
        int i5 = i2 + 29;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float getItemMarginSeparator() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return this.itemMarginSeparator;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getCurrentWalletLowRiskColor() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.currentWalletLowRiskColor;
        int i6 = i3 + 89;
        Messages_gKt = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getCurrentWalletHighRiskColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return this.currentWalletHighRiskColor;
        }
        throw null;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        View view = this.currentView;
        int i5 = i3 + 41;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return view;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        StateComponent.State state = this.currentState;
        int i5 = i3 + 25;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return state;
    }

    public final SomaRiskGeniusChartSkeletonBinding getBindingSkeleton() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaRiskGeniusChartSkeletonBinding somaRiskGeniusChartSkeletonBinding = this.bindingSkeleton;
        if (i3 != 0) {
            int i4 = 21 / 0;
        }
        return somaRiskGeniusChartSkeletonBinding;
    }

    public final SomaRiskGeniusChartBinding getBindingNormal() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bindingNormal;
        }
        throw null;
    }

    private final int IsEnabledMessage(boolean p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (!p0) {
            int i5 = this.currentWalletLowRiskColor;
            int i6 = i3 + 75;
            Messages_gKt = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }
        int i8 = i3 + 59;
        Messages_gKt = i8 % 128;
        if (i8 % 2 != 0) {
            return this.currentWalletHighRiskColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaRiskGeniusChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 2;
                int i = IsEnabledMessageCompanion + 95;
                ColorUtilsCompanion = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateComponent.State.IsEnabledMessage.ordinal()] = 3;
                int i3 = ColorUtilsCompanion + 111;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StateComponent.State.FlutterError.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[StateComponent.State.IsEnabledMessageCompanion.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaRiskGeniusChart(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = FlutterError + 3;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
