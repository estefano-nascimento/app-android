package br.com.xpinc.soma.riskgenius;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.OneShotPreDrawListener;
import br.com.xpinc.soma.riskgenius.databinding.SomaRiskGeniusProgressBinding;
import br.com.xpinc.soma.riskgenius.model.SomaRecommendedRiskRange;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.common.net.HttpHeaders;
import com.xpinc.soma.utils.HachuraBitmapExtKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import io.ktor.http.ParametersKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 [2\u00020\u0001:\u0003\\][B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u001cJ\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001fJ\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010 J!\u0010\u001d\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010!2\u0006\u0010\u0005\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\"J!\u0010\u0018\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010!2\u0006\u0010\u0005\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\"J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u001eR*\u0010$\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u00178\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001e\"\u0004\b'\u0010\u001fR*\u0010(\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u00178\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010%\u001a\u0004\b)\u0010\u001e\"\u0004\b*\u0010\u001fR*\u0010+\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u00178\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010%\u001a\u0004\b,\u0010\u001e\"\u0004\b-\u0010\u001fR*\u0010.\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u00178\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010%\u001a\u0004\b/\u0010\u001e\"\u0004\b0\u0010\u001fR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0015\u00101R\"\u00102\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00108\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b8\u00103\u001a\u0004\b9\u00105\"\u0004\b:\u00107R*\u0010;\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b;\u00103\u001a\u0004\b<\u00105\"\u0004\b=\u00107R\"\u0010?\u001a\u00020>8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\b?\u0010A\"\u0004\bB\u0010CR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bD\u0010ER*\u0010G\u001a\u00020F2\u0006\u0010#\u001a\u00020F8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR*\u0010M\u001a\u00020F2\u0006\u0010#\u001a\u00020F8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bM\u0010H\u001a\u0004\bN\u0010J\"\u0004\bO\u0010LR*\u0010P\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bP\u00103\u001a\u0004\bQ\u00105\"\u0004\bR\u00107R*\u0010S\u001a\u00020F2\u0006\u0010#\u001a\u00020F8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bS\u0010H\u001a\u0004\bT\u0010J\"\u0004\bU\u0010LR*\u0010V\u001a\u00020F2\u0006\u0010#\u001a\u00020F8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bV\u0010H\u001a\u0004\bW\u0010J\"\u0004\bX\u0010LR\u0014\u0010D\u001a\u00020\u00178CX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010\u001eR\u0014\u0010\u0015\u001a\u00020Y8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010Z"}, d2 = {"Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusProgress;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusProgress$OnRiskChangeListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "setOnRiskChangeListener", "(Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusProgress$OnRiskChangeListener;)V", "Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusChartData;", "chart", "setRiskChart", "(Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusChartData;)V", "Lbr/com/xpinc/soma/riskgenius/model/SomaRecommendedRiskRange;", "ColorUtilsCompanion", "(Lbr/com/xpinc/soma/riskgenius/model/SomaRecommendedRiskRange;)V", "", "FlutterError", "(IJ)J", "IsEnabledMessageCompanion", "(JJ)J", "()V", "IsEnabledMessage", "()J", "(J)V", "(J)J", "Landroid/widget/ImageView;", "(Landroid/widget/ImageView;J)V", "value", "beforeRiskValue", "J", "getBeforeRiskValue", "setBeforeRiskValue", "afterRiskValue", "getAfterRiskValue", "setAfterRiskValue", "policyRiskValue", "getPolicyRiskValue", "setPolicyRiskValue", "profileRiskValue", "getProfileRiskValue", "setProfileRiskValue", "Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusProgress$OnRiskChangeListener;", "highRiskColor", "I", "getHighRiskColor", "()I", "setHighRiskColor", "(I)V", "lowRiskColor", "getLowRiskColor", "setLowRiskColor", "indexersColor", "getIndexersColor", "setIndexersColor", "", "isHighRisk", "Z", "()Z", "setHighRisk", "(Z)V", "ColorUtils", "Lbr/com/xpinc/soma/riskgenius/model/SomaRecommendedRiskRange;", "", "recommendationBarLineSpacing", CoreConstants.Wrapper.Type.FLUTTER, "getRecommendationBarLineSpacing", "()F", "setRecommendationBarLineSpacing", "(F)V", "recommendationBarLineWidth", "getRecommendationBarLineWidth", "setRecommendationBarLineWidth", "recommendationBarLineColor", "getRecommendationBarLineColor", "setRecommendationBarLineColor", "recommendationBarCornerRadius", "getRecommendationBarCornerRadius", "setRecommendationBarCornerRadius", "recommendationBarHeight", "getRecommendationBarHeight", "setRecommendationBarHeight", "Lbr/com/xpinc/soma/riskgenius/databinding/SomaRiskGeniusProgressBinding;", "Lbr/com/xpinc/soma/riskgenius/databinding/SomaRiskGeniusProgressBinding;", "Companion", HttpHeaders.RANGE, "OnRiskChangeListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaRiskGeniusProgress extends ConstraintLayout {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private SomaRecommendedRiskRange IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private OnRiskChangeListener FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SomaRiskGeniusProgressBinding ColorUtilsCompanion;
    private long afterRiskValue;
    private long beforeRiskValue;
    private int highRiskColor;
    private int indexersColor;
    private boolean isHighRisk;
    private int lowRiskColor;
    private long policyRiskValue;
    private long profileRiskValue;
    private float recommendationBarCornerRadius;
    private float recommendationBarHeight;
    private int recommendationBarLineColor;
    private float recommendationBarLineSpacing;
    private float recommendationBarLineWidth;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\bf\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusProgress$OnRiskChangeListener;", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnRiskChangeListener {
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = i7 | i2;
        int i9 = (~i8) | (~(i7 | i));
        int i10 = (~((~i) | i7 | (~i2))) | (~(i3 | i2));
        int i11 = i3 + i2 + i4 + ((-540997959) * i6) + (162607451 * i5);
        int i12 = i11 * i11;
        int i13 = ((-612843245) * i3) + 1723858944 + (1667710703 * i2) + (i9 * (-1007206674)) + (1007206674 * i8) + ((-1007206674) * i10) + ((-1620049920) * i4) + ((-672137216) * i6) + (483393536 * i5) + (377683968 * i12);
        int i14 = (i3 * 228155117) + 240245784 + (i2 * 228155665) + (i9 * 274) + (i8 * (-274)) + (i10 * 274) + (i4 * 228155391) + (i6 * (-329950905)) + (i5 * (-2026639707)) + (i12 * 159186944);
        int i15 = i13 + (i14 * i14 * (-1451425792));
        if (i15 == 1) {
            return ColorUtils(objArr);
        }
        if (i15 != 2) {
            return IsEnabledMessage(objArr);
        }
        SomaRiskGeniusProgress somaRiskGeniusProgress = (SomaRiskGeniusProgress) objArr[0];
        int i16 = 2 % 2;
        int i17 = ToggleMessageCompanion + 119;
        int i18 = i17 % 128;
        WakelockPlusApiCompanion = i18;
        int i19 = i17 % 2;
        SomaRiskGeniusProgressBinding somaRiskGeniusProgressBinding = somaRiskGeniusProgress.ColorUtilsCompanion;
        int i20 = i18 + 89;
        ToggleMessageCompanion = i20 % 128;
        int i21 = i20 % 2;
        return somaRiskGeniusProgressBinding;
    }

    public static final /* synthetic */ long ColorUtilsCompanion(long j, long j2) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        long jIsEnabledMessageCompanion = IsEnabledMessageCompanion(j, j2);
        if (i3 != 0) {
            int i4 = 97 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 55;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return jIsEnabledMessageCompanion;
    }

    public static final /* synthetic */ long ColorUtilsCompanion(SomaRiskGeniusProgress somaRiskGeniusProgress, long j) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 107;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        long jFlutterError = somaRiskGeniusProgress.FlutterError(j);
        int i4 = WakelockPlusApiCompanion + 5;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return jFlutterError;
        }
        throw null;
    }

    public static final /* synthetic */ long IsEnabledMessageCompanion(int i, long j) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 9;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return ((Long) IsEnabledMessageCompanion(new Object[]{Integer.valueOf(i), Long.valueOf(j)}, ParametersKt.IsEnabledMessage(), 1578205956, -1578205956, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage())).longValue();
        }
        int i4 = 41 / 0;
        return ((Long) IsEnabledMessageCompanion(new Object[]{Integer.valueOf(i), Long.valueOf(j)}, ParametersKt.IsEnabledMessage(), 1578205956, -1578205956, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage())).longValue();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaRiskGeniusProgress(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = WakelockPlusApiCompanion + 75;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            attributeSet = null;
        }
        i = (i3 & 4) != 0 ? R.attr.IsEnabledMessageCompanion : i;
        if ((i3 & 8) != 0) {
            i2 = R.style.FlutterError;
            int i6 = ToggleMessageCompanion + 17;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaRiskGeniusProgress(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.indexersColor = ContextCompat.getColor(context, R.color.IsEnabledMessage);
        SomaRiskGeniusProgressBinding somaRiskGeniusProgressBindingIsEnabledMessageCompanion = SomaRiskGeniusProgressBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaRiskGeniusProgressBindingIsEnabledMessageCompanion, "");
        this.ColorUtilsCompanion = somaRiskGeniusProgressBindingIsEnabledMessageCompanion;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.ParcelableVolumeInfo, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.highRiskColor = typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatActions, ContextCompat.getColor(context, R.color.ColorUtils));
        this.lowRiskColor = typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompat, ContextCompat.getColor(context, R.color.ColorUtilsCompanion));
        setBeforeRiskValue(typedArrayObtainStyledAttributes.getInt(R.styleable.PlaybackStateCompatApi21Impl, 0));
        setAfterRiskValue(typedArrayObtainStyledAttributes.getInt(R.styleable.ParcelableVolumeInfo1, 0));
        setPolicyRiskValue(typedArrayObtainStyledAttributes.getInt(R.styleable.PlaybackStateCompat1, 0));
        setProfileRiskValue(typedArrayObtainStyledAttributes.getInt(R.styleable.PlaybackStateCompatCustomAction1, 0));
        setIndexersColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatCustomActionBuilder, this.indexersColor));
        setRecommendationBarHeight(typedArrayObtainStyledAttributes.getDimension(R.styleable.PlaybackStateCompatBuilder, 0.0f));
        setRecommendationBarLineWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.PlaybackStateCompatMediaKeyAction, 0.0f));
        setRecommendationBarLineSpacing(typedArrayObtainStyledAttributes.getFloat(R.styleable.PlaybackStateCompatRepeatMode, 0.0f));
        setRecommendationBarCornerRadius(typedArrayObtainStyledAttributes.getDimension(R.styleable.PlaybackStateCompatApi22Impl, 0.0f));
        setRecommendationBarLineColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatCustomAction, 0));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setBeforeRiskValue(long j) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.beforeRiskValue = j;
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.beforeRiskValue = j;
        IsEnabledMessageCompanion();
        int i3 = WakelockPlusApiCompanion + 31;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 57 / 0;
        }
    }

    public final void setAfterRiskValue(long j) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 7;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.afterRiskValue = j;
        IsEnabledMessageCompanion();
        int i4 = ToggleMessageCompanion + 63;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setPolicyRiskValue(long j) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 77;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.policyRiskValue = j;
        if (j == 0) {
            int i5 = i2 + 11;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            IsEnabledMessageCompanion();
            if (i6 == 0) {
                int i7 = 63 / 0;
            }
            int i8 = ToggleMessageCompanion + 59;
            WakelockPlusApiCompanion = i8 % 128;
            int i9 = i8 % 2;
        }
    }

    public final void setProfileRiskValue(long j) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.profileRiskValue = j;
        IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCompanion + 89;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setIndexersColor(int i) {
        int i2 = 2 % 2;
        this.indexersColor = i;
        if (i != 0) {
            int i3 = WakelockPlusApiCompanion + 45;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                this.ColorUtilsCompanion.ColorUtilsCompanion.setColorFilter(i, PorterDuff.Mode.SRC_IN);
                this.ColorUtilsCompanion.ColorUtils.setColorFilter(i, PorterDuff.Mode.SRC_IN);
                throw null;
            }
            this.ColorUtilsCompanion.ColorUtilsCompanion.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            this.ColorUtilsCompanion.ColorUtils.setColorFilter(i, PorterDuff.Mode.SRC_IN);
        }
        int i4 = ToggleMessageCompanion + 113;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 16 / 0;
        }
    }

    public final void setRecommendationBarLineSpacing(float f) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 61;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.recommendationBarLineSpacing = f;
            throw null;
        }
        this.recommendationBarLineSpacing = f;
        SomaRecommendedRiskRange somaRecommendedRiskRange = this.IsEnabledMessageCompanion;
        if (somaRecommendedRiskRange != null) {
            ColorUtilsCompanion(somaRecommendedRiskRange);
            int i3 = ToggleMessageCompanion + 65;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = ToggleMessageCompanion + 33;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setRecommendationBarLineWidth(float f) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        if (i2 % 2 == 0) {
            this.recommendationBarLineWidth = f;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.recommendationBarLineWidth = f;
        SomaRecommendedRiskRange somaRecommendedRiskRange = this.IsEnabledMessageCompanion;
        if (somaRecommendedRiskRange != null) {
            int i4 = i3 + 55;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            ColorUtilsCompanion(somaRecommendedRiskRange);
        }
    }

    public final void setRecommendationBarLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 113;
        int i4 = i3 % 128;
        ToggleMessageCompanion = i4;
        int i5 = i3 % 2;
        this.recommendationBarLineColor = i;
        SomaRecommendedRiskRange somaRecommendedRiskRange = this.IsEnabledMessageCompanion;
        if (somaRecommendedRiskRange != null) {
            int i6 = i4 + 21;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
            ColorUtilsCompanion(somaRecommendedRiskRange);
        }
        int i8 = ToggleMessageCompanion + 67;
        WakelockPlusApiCompanion = i8 % 128;
        int i9 = i8 % 2;
    }

    public final void setRecommendationBarCornerRadius(float f) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 37;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.recommendationBarCornerRadius = f;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.recommendationBarCornerRadius = f;
        SomaRecommendedRiskRange somaRecommendedRiskRange = this.IsEnabledMessageCompanion;
        if (somaRecommendedRiskRange != null) {
            ColorUtilsCompanion(somaRecommendedRiskRange);
        }
        int i3 = ToggleMessageCompanion + 21;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 67 / 0;
        }
    }

    public final void setRecommendationBarHeight(float f) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        this.recommendationBarHeight = f;
        SomaRecommendedRiskRange somaRecommendedRiskRange = this.IsEnabledMessageCompanion;
        if (somaRecommendedRiskRange != null) {
            int i5 = i3 + 5;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            ColorUtilsCompanion(somaRecommendedRiskRange);
        }
    }

    private final long ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        WakelockPlusApiCompanion = i2 % 128;
        long jLongValue = i2 % 2 != 0 ? ((Long) IsEnabledMessageCompanion(new Object[]{this}, ParametersKt.IsEnabledMessage(), 1555898233, -1555898232, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage())).longValue() & 10 : ((Long) IsEnabledMessageCompanion(new Object[]{this}, ParametersKt.IsEnabledMessage(), 1555898233, -1555898232, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage())).longValue() + 10;
        int i3 = WakelockPlusApiCompanion + 97;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return jLongValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setRiskChart(br.com.xpinc.soma.riskgenius.model.SomaRiskGeniusChartData chart) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(chart, "");
        setPolicyRiskValue(chart.getPolicyRisk());
        setProfileRiskValue(chart.getProfileRisk());
        setAfterRiskValue(chart.getAfterRisk());
        setBeforeRiskValue(chart.getCurrentRisk());
        SomaRecommendedRiskRange recommendedRange = chart.getRecommendedRange();
        if (recommendedRange != null) {
            int i2 = WakelockPlusApiCompanion + 105;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            long max = recommendedRange.getMax();
            if (i3 != 0 ? max <= 0 : max <= 0) {
                recommendedRange = null;
            }
            if (recommendedRange != null) {
                int i4 = WakelockPlusApiCompanion + 99;
                ToggleMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                ColorUtilsCompanion(recommendedRange);
                if (i5 == 0) {
                    throw null;
                }
            }
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int iIntValue = ((Number) objArr[0]).intValue();
        long jLongValue = ((Number) objArr[1]).longValue();
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        long j = (((long) iIntValue) * jLongValue) / 100;
        int i5 = i3 + 27;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return Long.valueOf(j);
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        this.ColorUtilsCompanion.FlutterError.setProgress((int) FlutterError(this.afterRiskValue));
        IsEnabledMessageCompanion(IsEnabledMessage());
        ColorUtilsCompanion();
        if (this.FlutterError != null) {
            int i2 = WakelockPlusApiCompanion + 17;
            int i3 = i2 % 128;
            ToggleMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 101;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion() {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.soma.riskgenius.SomaRiskGeniusProgress.ToggleMessageCompanion
            int r1 = r1 + 107
            int r2 = r1 % 128
            br.com.xpinc.soma.riskgenius.SomaRiskGeniusProgress.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L1b
            long r3 = r7.afterRiskValue
            long r5 = r7.policyRiskValue
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r3 = 40
            int r3 = r3 / r2
            if (r1 <= 0) goto L24
            goto L23
        L1b:
            long r3 = r7.afterRiskValue
            long r5 = r7.policyRiskValue
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 <= 0) goto L24
        L23:
            r2 = 1
        L24:
            r7.isHighRisk = r2
            br.com.xpinc.soma.riskgenius.databinding.SomaRiskGeniusProgressBinding r1 = r7.ColorUtilsCompanion
            br.com.xpinc.soma.riskgenius.SomaProgressRisk r1 = r1.FlutterError
            boolean r2 = r7.isHighRisk
            if (r2 == 0) goto L3e
            int r2 = r7.highRiskColor
            int r3 = br.com.xpinc.soma.riskgenius.SomaRiskGeniusProgress.WakelockPlusApiCompanion
            int r3 = r3 + 123
            int r4 = r3 % 128
            br.com.xpinc.soma.riskgenius.SomaRiskGeniusProgress.ToggleMessageCompanion = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L40
            r3 = 5
            int r3 = r3 % r0
            goto L40
        L3e:
            int r2 = r7.lowRiskColor
        L40:
            r1.setProgressColor(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.riskgenius.SomaRiskGeniusProgress.ColorUtilsCompanion():void");
    }

    private final long IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(this.ColorUtilsCompanion.ColorUtils, this.profileRiskValue);
            long jFlutterError = FlutterError(this.profileRiskValue);
            IsEnabledMessage(this.ColorUtilsCompanion.ColorUtils, jFlutterError);
            return jFlutterError;
        }
        FlutterError(this.ColorUtilsCompanion.ColorUtils, this.profileRiskValue);
        long jFlutterError2 = FlutterError(this.profileRiskValue);
        IsEnabledMessage(this.ColorUtilsCompanion.ColorUtils, jFlutterError2);
        int i3 = 90 / 0;
        return jFlutterError2;
    }

    private final void IsEnabledMessageCompanion(long p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 119;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(this.ColorUtilsCompanion.ColorUtilsCompanion, this.policyRiskValue);
            FlutterError(this.policyRiskValue);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FlutterError(this.ColorUtilsCompanion.ColorUtilsCompanion, this.policyRiskValue);
        long jFlutterError = FlutterError(this.policyRiskValue);
        if (jFlutterError == p0) {
            int i3 = ToggleMessageCompanion + 93;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            jFlutterError--;
        }
        IsEnabledMessage(this.ColorUtilsCompanion.ColorUtilsCompanion, jFlutterError);
        int i5 = ToggleMessageCompanion + 91;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    private final long FlutterError(long p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 7;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        long jColorUtils = (long) ((p0 / ColorUtils()) * 100.0f);
        int i4 = WakelockPlusApiCompanion + 125;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return jColorUtils;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void IsEnabledMessage(android.widget.ImageView r3, long r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.soma.riskgenius.SomaRiskGeniusProgress.WakelockPlusApiCompanion
            int r1 = r1 + 113
            int r2 = r1 % 128
            br.com.xpinc.soma.riskgenius.SomaRiskGeniusProgress.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L15
            r1 = 78
            int r1 = r1 / 0
            if (r3 == 0) goto L23
            goto L17
        L15:
            if (r3 == 0) goto L23
        L17:
            int r2 = r2 + 79
            int r1 = r2 % 128
            br.com.xpinc.soma.riskgenius.SomaRiskGeniusProgress.WakelockPlusApiCompanion = r1
            int r2 = r2 % r0
            android.view.ViewGroup$LayoutParams r0 = r3.getLayoutParams()
            goto L24
        L23:
            r0 = 0
        L24:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r0 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r0
            float r4 = (float) r4
            r5 = 1120403456(0x42c80000, float:100.0)
            float r4 = r4 / r5
            r0.ICustomTabsServiceStub = r4
            android.view.ViewGroup$LayoutParams r0 = (android.view.ViewGroup.LayoutParams) r0
            r3.setLayoutParams(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.riskgenius.SomaRiskGeniusProgress.IsEnabledMessage(android.widget.ImageView, long):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void FlutterError(android.widget.ImageView r6, long r7) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.soma.riskgenius.SomaRiskGeniusProgress.WakelockPlusApiCompanion
            int r1 = r1 + 107
            int r2 = r1 % 128
            br.com.xpinc.soma.riskgenius.SomaRiskGeniusProgress.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            r3 = 0
            if (r1 != 0) goto L15
            r1 = 34
            int r1 = r1 / r3
            if (r6 == 0) goto L3d
            goto L17
        L15:
            if (r6 == 0) goto L3d
        L17:
            int r1 = r2 + 67
            int r4 = r1 % 128
            br.com.xpinc.soma.riskgenius.SomaRiskGeniusProgress.WakelockPlusApiCompanion = r4
            int r1 = r1 % r0
            r4 = 1
            if (r1 == 0) goto L27
            int r1 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r1 > 0) goto L39
            goto L2b
        L27:
            int r1 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r1 > 0) goto L39
        L2b:
            r4 = 100
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 >= 0) goto L39
            int r2 = r2 + 83
            int r7 = r2 % 128
            br.com.xpinc.soma.riskgenius.SomaRiskGeniusProgress.WakelockPlusApiCompanion = r7
            int r2 = r2 % r0
            goto L3a
        L39:
            r3 = 4
        L3a:
            r6.setVisibility(r3)
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.riskgenius.SomaRiskGeniusProgress.FlutterError(android.widget.ImageView, long):void");
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        long jLongValue;
        SomaRiskGeniusProgress somaRiskGeniusProgress = (SomaRiskGeniusProgress) objArr[0];
        int i = 2 % 2;
        Long[] lArr = {Long.valueOf(somaRiskGeniusProgress.beforeRiskValue), Long.valueOf(somaRiskGeniusProgress.policyRiskValue), Long.valueOf(somaRiskGeniusProgress.profileRiskValue)};
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 3; i2++) {
            Long l = lArr[i2];
            if (l.longValue() < 100) {
                arrayList.add(l);
            }
        }
        Long l2 = (Long) CollectionsKt.maxOrNull((Iterable) arrayList);
        if (l2 != null) {
            int i3 = ToggleMessageCompanion + 33;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            jLongValue = l2.longValue();
        } else {
            int i5 = WakelockPlusApiCompanion + 107;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            jLongValue = 100;
        }
        for (Range range : Range.values()) {
            if (jLongValue != 0 && jLongValue <= range.IsEnabledMessageCompanion()) {
                return Long.valueOf(range.IsEnabledMessageCompanion());
            }
        }
        return 100L;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\t\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\bj\u0002\b\f"}, d2 = {"Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusProgress$Range;", "", "", "p0", "<init>", "(Ljava/lang/String;IJ)V", "WakelockPlusApiCompanion", "J", "IsEnabledMessageCompanion", "()J", "IsEnabledMessage", "ColorUtilsCompanion", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Range {
        private static int ArtificialStackFrames = 1;
        private static final /* synthetic */ EnumEntries ColorUtils;
        private static final /* synthetic */ Range[] Messages_gKt;
        private static int ToggleMessage = 1;
        private static int ToggleMessageCompanion;
        private static int WakelockPlusApi;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        private final long IsEnabledMessage;
        public static final Range IsEnabledMessage = new Range("_0", 0, 25);
        public static final Range ColorUtilsCompanion = new Range("_1", 1, 50);
        public static final Range IsEnabledMessageCompanion = new Range("_2", 2, 75);
        public static final Range FlutterError = new Range("_3", 3, 99);

        private Range(String str, int i, long j) {
            this.IsEnabledMessage = j;
        }

        static {
            Range[] rangeArrFlutterError = FlutterError();
            Messages_gKt = rangeArrFlutterError;
            ColorUtils = EnumEntriesKt.enumEntries(rangeArrFlutterError);
            int i = WakelockPlusApi + 113;
            ArtificialStackFrames = i % 128;
            int i2 = i % 2;
        }

        public static Range valueOf(String str) {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 13;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return (Range) Enum.valueOf(Range.class, str);
            }
            throw null;
        }

        public static Range[] values() {
            int i = 2 % 2;
            int i2 = ToggleMessage + 57;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return (Range[]) Messages_gKt.clone();
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final long IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ToggleMessage + 103;
            int i3 = i2 % 128;
            ToggleMessageCompanion = i3;
            int i4 = i2 % 2;
            long j = this.IsEnabledMessage;
            int i5 = i3 + 119;
            ToggleMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 83 / 0;
            }
            return j;
        }

        private static final /* synthetic */ Range[] FlutterError() {
            int i = 2 % 2;
            int i2 = ToggleMessage + 49;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return new Range[]{IsEnabledMessage, ColorUtilsCompanion, IsEnabledMessageCompanion, FlutterError};
            }
            Range[] rangeArr = new Range[4];
            rangeArr[0] = IsEnabledMessage;
            rangeArr[0] = ColorUtilsCompanion;
            rangeArr[5] = IsEnabledMessageCompanion;
            rangeArr[2] = FlutterError;
            return rangeArr;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusProgress$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void ColorUtilsCompanion(final SomaRecommendedRiskRange p0) {
        int i = 2 % 2;
        SomaProgressRisk somaProgressRisk = this.ColorUtilsCompanion.FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaProgressRisk, "");
        final SomaProgressRisk somaProgressRisk2 = somaProgressRisk;
        Intrinsics.checkExpressionValueIsNotNull(OneShotPreDrawListener.ColorUtils(somaProgressRisk2, new Runnable() { // from class: br.com.xpinc.soma.riskgenius.SomaRiskGeniusProgress$setRecommendedBar$$inlined$doOnPreDraw$1
            private static int $ColorUtils = 1;
            private static int $IsEnabledMessage;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                ImageView imageView = ((SomaRiskGeniusProgressBinding) SomaRiskGeniusProgress.IsEnabledMessageCompanion(new Object[]{this}, ParametersKt.IsEnabledMessage(), 1237031979, -1237031977, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage())).IsEnabledMessageCompanion;
                Intrinsics.checkNotNullExpressionValue(imageView, "");
                ViewExtentionKt.FlutterError(imageView);
                int width = ((SomaRiskGeniusProgressBinding) SomaRiskGeniusProgress.IsEnabledMessageCompanion(new Object[]{this}, ParametersKt.IsEnabledMessage(), 1237031979, -1237031977, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage())).FlutterError.getWidth();
                long jColorUtilsCompanion = SomaRiskGeniusProgress.ColorUtilsCompanion(this, p0.getMin());
                long jColorUtilsCompanion2 = SomaRiskGeniusProgress.ColorUtilsCompanion(this, p0.getMax());
                long jIsEnabledMessageCompanion = SomaRiskGeniusProgress.IsEnabledMessageCompanion(width, jColorUtilsCompanion);
                int iColorUtilsCompanion = (int) SomaRiskGeniusProgress.ColorUtilsCompanion(jIsEnabledMessageCompanion, SomaRiskGeniusProgress.IsEnabledMessageCompanion(width, jColorUtilsCompanion2));
                Context context = this.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                Bitmap bitmapFlutterError = HachuraBitmapExtKt.FlutterError(context, iColorUtilsCompanion, (int) this.getRecommendationBarHeight(), this.getRecommendationBarLineColor(), this.getRecommendationBarLineWidth(), this.getRecommendationBarLineSpacing(), this.getRecommendationBarCornerRadius());
                ImageView imageView2 = ((SomaRiskGeniusProgressBinding) SomaRiskGeniusProgress.IsEnabledMessageCompanion(new Object[]{this}, ParametersKt.IsEnabledMessage(), 1237031979, -1237031977, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage())).IsEnabledMessageCompanion;
                Intrinsics.checkNotNull(imageView2);
                ImageView imageView3 = imageView2;
                ViewGroup.LayoutParams layoutParams = imageView3.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                int i3 = $IsEnabledMessage + 107;
                $ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                layoutParams2.setMargins((int) jIsEnabledMessageCompanion, 0, 0, 0);
                imageView3.setLayoutParams(layoutParams2);
                imageView2.setImageBitmap(bitmapFlutterError);
                int i5 = $IsEnabledMessage + 15;
                $ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }), "");
        int i2 = WakelockPlusApiCompanion + 117;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    public final void setOnRiskChangeListener(OnRiskChangeListener listener) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(listener, "");
        this.FlutterError = listener;
        if (i3 == 0) {
            throw null;
        }
        int i4 = ToggleMessageCompanion + 25;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setLowRiskColor(int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion;
        int i4 = i3 + 91;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        Object obj = null;
        this.lowRiskColor = i;
        if (i5 != 0) {
            throw null;
        }
        int i6 = i3 + 73;
        WakelockPlusApiCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setHighRiskColor(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 89;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.highRiskColor = i;
        if (i4 == 0) {
            int i5 = 7 / 0;
        }
    }

    public final void setHighRisk(boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 105;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        this.isHighRisk = z;
        int i5 = i3 + 113;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final boolean isHighRisk() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 77;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        boolean z = this.isHighRisk;
        int i4 = i2 + 11;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final float getRecommendationBarLineWidth() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        float f = this.recommendationBarLineWidth;
        int i5 = i3 + 93;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return f;
        }
        throw null;
    }

    public final float getRecommendationBarLineSpacing() {
        float f;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 11;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        if (i2 % 2 != 0) {
            f = this.recommendationBarLineSpacing;
            int i4 = 47 / 0;
        } else {
            f = this.recommendationBarLineSpacing;
        }
        int i5 = i3 + 55;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 15 / 0;
        }
        return f;
    }

    public final int getRecommendationBarLineColor() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.recommendationBarLineColor;
        int i5 = i3 + 109;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final float getRecommendationBarHeight() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 89;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        float f = this.recommendationBarHeight;
        int i5 = i2 + 5;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final float getRecommendationBarCornerRadius() {
        float f;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 121;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            f = this.recommendationBarCornerRadius;
            int i4 = 39 / 0;
        } else {
            f = this.recommendationBarCornerRadius;
        }
        int i5 = i2 + 105;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final long getProfileRiskValue() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 81;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.profileRiskValue;
        }
        throw null;
    }

    public final long getPolicyRiskValue() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 23;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.policyRiskValue;
        }
        throw null;
    }

    public final int getLowRiskColor() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 87;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.lowRiskColor;
        int i6 = i2 + 75;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getIndexersColor() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.indexersColor;
        if (i3 == 0) {
            int i5 = 81 / 0;
        }
        return i4;
    }

    public final int getHighRiskColor() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.highRiskColor;
        int i6 = i3 + 69;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long getBeforeRiskValue() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 41;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        long j = this.beforeRiskValue;
        int i5 = i2 + 45;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public final long getAfterRiskValue() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 11;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        long j = this.afterRiskValue;
        int i5 = i2 + 123;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 73 / 0;
        }
        return j;
    }

    private static long FlutterError(int p0, long p1) {
        return ((Long) IsEnabledMessageCompanion(new Object[]{Integer.valueOf(p0), Long.valueOf(p1)}, ParametersKt.IsEnabledMessage(), 1578205956, -1578205956, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage())).longValue();
    }

    private static long IsEnabledMessageCompanion(long p0, long p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 71;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        long j = p1 - p0;
        int i5 = i2 + 31;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    private final long FlutterError() {
        return ((Long) IsEnabledMessageCompanion(new Object[]{this}, ParametersKt.IsEnabledMessage(), 1555898233, -1555898232, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage())).longValue();
    }

    public static final /* synthetic */ SomaRiskGeniusProgressBinding IsEnabledMessage(SomaRiskGeniusProgress somaRiskGeniusProgress) {
        return (SomaRiskGeniusProgressBinding) IsEnabledMessageCompanion(new Object[]{somaRiskGeniusProgress}, ParametersKt.IsEnabledMessage(), 1237031979, -1237031977, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaRiskGeniusProgress(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaRiskGeniusProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaRiskGeniusProgress(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
