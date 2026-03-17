package br.com.xpinc.credit.rotativeloan.presentation.feedback;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.di.feedback.RotativeLoanFeedbackQualifier;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackVO;
import br.com.xpinc.credit.rotativeloan.presentation.feedback.analytics.RotativeLoanPaymentFeedbackAnalytics;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.riskgenius.library.R;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B-\b\u0007\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b\r\u0010\u0011J\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000eJ#\u0010\u0015\u001a\u00020\f2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001aR\u0014\u0010\u000f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001b\u001a\f\u0012\b\u0012\u0006*\u00020\u00140\u00140\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001eR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00140\u001f8G¢\u0006\u0006\u001a\u0004\b\u0015\u0010 R\u0016\u0010\u0018\u001a\u00020\"8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\r\u0010#"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/RotativeLoanFeedbackViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;", "p0", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p1", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p2", "Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/analytics/RotativeLoanPaymentFeedbackAnalytics;", "p3", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Lbr/com/xpinc/mobile/commons/cache/ICache;Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/analytics/RotativeLoanPaymentFeedbackAnalytics;)V", "", "FlutterError", "()V", "ColorUtils", "", "(Ljava/lang/String;)V", "IsEnabledMessage", "Lkotlin/Function1;", "Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/RotativeLoanFeedbackViewState;", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function1;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;", "Messages_gKt", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/analytics/RotativeLoanPaymentFeedbackAnalytics;", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "ToggleMessage", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO$AnalyticsType;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO$AnalyticsType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanFeedbackViewModel extends BaseViewModel {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final RotativeLoanFeedbackVO ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ICache IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private RotativeLoanFeedbackVO.AnalyticsType Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableLiveData<RotativeLoanFeedbackViewState> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final RotativeLoanPaymentFeedbackAnalytics ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final FirebaseRemoteConfig FlutterError;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i2;
        int i8 = ~i6;
        int i9 = ~i5;
        int i10 = (~(i7 | i9)) | i8;
        int i11 = ~(i9 | i8 | i7);
        int i12 = i6 + i2 + i4 + ((-112346298) * i3) + (505796074 * i);
        int i13 = i12 * i12;
        int i14 = ((1543607772 * i6) - 1525940224) + (1734765094 * i2) + (i7 * 95578661) + ((-95578661) * i10) + (95578661 * i11) + (1639186432 * i4) + (859308032 * i3) + (310902784 * i) + (417529856 * i13);
        int i15 = (i6 * (-1233303660)) + 1670658458 + (i2 * (-1233302158)) + (i7 * 751) + (i10 * (-751)) + (i11 * 751) + (i4 * (-1233302909)) + (i3 * 1075253458) + (i * 745806526) + (i13 * 1512636416);
        return i14 + ((i15 * i15) * (-1737162752)) != 1 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Inject
    public RotativeLoanFeedbackViewModel(@RotativeLoanFeedbackQualifier RotativeLoanFeedbackVO rotativeLoanFeedbackVO, FirebaseRemoteConfig firebaseRemoteConfig, ICache iCache, RotativeLoanPaymentFeedbackAnalytics rotativeLoanPaymentFeedbackAnalytics) {
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        Intrinsics.checkNotNullParameter(iCache, "");
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentFeedbackAnalytics, "");
        this.ColorUtilsCompanion = rotativeLoanFeedbackVO;
        this.FlutterError = firebaseRemoteConfig;
        this.IsEnabledMessage = iCache;
        this.ColorUtils = rotativeLoanPaymentFeedbackAnalytics;
        this.IsEnabledMessageCompanion = new MutableLiveData<>(new RotativeLoanFeedbackViewState(false, false, null, null, null, null, 63, null));
        this.Messages_gKt = RotativeLoanFeedbackVO.AnalyticsType.PAYMENT;
        int iColorUtils = R.drawable.ColorUtils();
        int iColorUtils2 = R.drawable.ColorUtils();
        IsEnabledMessageCompanion(R.drawable.ColorUtils(), -1886410355, R.drawable.ColorUtils(), iColorUtils2, iColorUtils, new Object[]{this}, 1886410356);
        ColorUtils();
    }

    public final LiveData<RotativeLoanFeedbackViewState> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion;
        }
        int i3 = 6 / 0;
        return this.IsEnabledMessageCompanion;
    }

    private static final RotativeLoanFeedbackViewState ColorUtilsCompanion(RotativeLoanFeedbackVO rotativeLoanFeedbackVO, RotativeLoanFeedbackViewState rotativeLoanFeedbackViewState) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanFeedbackVO, "");
            Intrinsics.checkNotNullParameter(rotativeLoanFeedbackViewState, "");
            return RotativeLoanFeedbackViewState.ColorUtils(rotativeLoanFeedbackVO);
        }
        Intrinsics.checkNotNullParameter(rotativeLoanFeedbackVO, "");
        Intrinsics.checkNotNullParameter(rotativeLoanFeedbackViewState, "");
        RotativeLoanFeedbackViewState.ColorUtils(rotativeLoanFeedbackVO);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        RotativeLoanFeedbackViewState rotativeLoanFeedbackViewState = (RotativeLoanFeedbackViewState) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 73;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanFeedbackViewState, "");
        RotativeLoanFeedbackViewState rotativeLoanFeedbackViewStateFlutterError = rotativeLoanFeedbackViewState.FlutterError(NetworkErrorType.Generic.INSTANCE);
        int i4 = ToggleMessage + 1;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return rotativeLoanFeedbackViewStateFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        RotativeLoanFeedbackViewModel rotativeLoanFeedbackViewModel = (RotativeLoanFeedbackViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            RotativeLoanFeedbackVO rotativeLoanFeedbackVO = rotativeLoanFeedbackViewModel.ColorUtilsCompanion;
            throw null;
        }
        final RotativeLoanFeedbackVO rotativeLoanFeedbackVO2 = rotativeLoanFeedbackViewModel.ColorUtilsCompanion;
        if (rotativeLoanFeedbackVO2 != null) {
            rotativeLoanFeedbackViewModel.Messages_gKt = rotativeLoanFeedbackVO2.getAnalyticsType();
            rotativeLoanFeedbackViewModel.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.feedback.RotativeLoanFeedbackViewModel$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessage + 71;
                    ColorUtils = i4 % 128;
                    if (i4 % 2 != 0) {
                        RotativeLoanFeedbackViewModel.ColorUtils(rotativeLoanFeedbackVO2, (RotativeLoanFeedbackViewState) obj);
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                    RotativeLoanFeedbackViewState rotativeLoanFeedbackViewStateColorUtils = RotativeLoanFeedbackViewModel.ColorUtils(rotativeLoanFeedbackVO2, (RotativeLoanFeedbackViewState) obj);
                    int i5 = IsEnabledMessage + 35;
                    ColorUtils = i5 % 128;
                    if (i5 % 2 != 0) {
                        int i6 = 32 / 0;
                    }
                    return rotativeLoanFeedbackViewStateColorUtils;
                }
            });
            return null;
        }
        rotativeLoanFeedbackViewModel.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.feedback.RotativeLoanFeedbackViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 111;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                RotativeLoanFeedbackViewState rotativeLoanFeedbackViewStateColorUtils = RotativeLoanFeedbackViewModel.ColorUtils((RotativeLoanFeedbackViewState) obj);
                int i6 = IsEnabledMessageCompanion + 123;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    return rotativeLoanFeedbackViewStateColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i3 = ToggleMessage + 93;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.ColorUtils("credit_update_screen_cache", Boolean.TRUE);
            int i3 = 62 / 0;
        } else {
            this.IsEnabledMessage.ColorUtils("credit_update_screen_cache", Boolean.TRUE);
        }
        int i4 = ToggleMessageCompanion + 73;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils.ColorUtils(p0, this.Messages_gKt);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils.ColorUtils(p0, this.Messages_gKt);
            throw null;
        }
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.IsEnabledMessageCompanion(this.Messages_gKt);
            return;
        }
        this.ColorUtils.IsEnabledMessageCompanion(this.Messages_gKt);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(Function1<? super RotativeLoanFeedbackViewState, RotativeLoanFeedbackViewState> p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            MutableLiveData<RotativeLoanFeedbackViewState> mutableLiveData = this.IsEnabledMessageCompanion;
            RotativeLoanFeedbackViewState value = mutableLiveData.getValue();
            Intrinsics.checkNotNull(value);
            mutableLiveData.setValue(p0.invoke(value));
            return;
        }
        MutableLiveData<RotativeLoanFeedbackViewState> mutableLiveData2 = this.IsEnabledMessageCompanion;
        RotativeLoanFeedbackViewState value2 = mutableLiveData2.getValue();
        Intrinsics.checkNotNull(value2);
        mutableLiveData2.setValue(p0.invoke(value2));
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void FlutterError() {
        int iColorUtils = R.drawable.ColorUtils();
        int iColorUtils2 = R.drawable.ColorUtils();
        IsEnabledMessageCompanion(R.drawable.ColorUtils(), -1886410355, R.drawable.ColorUtils(), iColorUtils2, iColorUtils, new Object[]{this}, 1886410356);
    }

    private static final RotativeLoanFeedbackViewState IsEnabledMessageCompanion(RotativeLoanFeedbackViewState rotativeLoanFeedbackViewState) {
        Object[] objArr = {rotativeLoanFeedbackViewState};
        int iColorUtils = R.drawable.ColorUtils();
        return (RotativeLoanFeedbackViewState) IsEnabledMessageCompanion(R.drawable.ColorUtils(), -1045264887, R.drawable.ColorUtils(), R.drawable.ColorUtils(), iColorUtils, objArr, 1045264887);
    }

    public static /* synthetic */ RotativeLoanFeedbackViewState ColorUtils(RotativeLoanFeedbackViewState rotativeLoanFeedbackViewState) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = R.drawable.ColorUtils();
        int iColorUtils2 = R.drawable.ColorUtils();
        RotativeLoanFeedbackViewState rotativeLoanFeedbackViewState2 = (RotativeLoanFeedbackViewState) IsEnabledMessageCompanion(R.drawable.ColorUtils(), -1045264887, R.drawable.ColorUtils(), iColorUtils2, iColorUtils, new Object[]{rotativeLoanFeedbackViewState}, 1045264887);
        int i4 = ToggleMessage + 91;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 16 / 0;
        }
        return rotativeLoanFeedbackViewState2;
    }

    public static /* synthetic */ RotativeLoanFeedbackViewState ColorUtils(RotativeLoanFeedbackVO rotativeLoanFeedbackVO, RotativeLoanFeedbackViewState rotativeLoanFeedbackViewState) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanFeedbackViewState rotativeLoanFeedbackViewStateColorUtilsCompanion = ColorUtilsCompanion(rotativeLoanFeedbackVO, rotativeLoanFeedbackViewState);
        int i4 = ToggleMessageCompanion + 61;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanFeedbackViewStateColorUtilsCompanion;
    }
}
