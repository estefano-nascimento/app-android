package br.com.xpinc.mobile.facialbiometrics.userstatus.viewmodel;

import androidx.view.LiveData;
import androidx.view.ViewModel;
import androidx.view.ViewModelProvider;
import androidx.view.viewmodel.CreationExtras;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.facialbiometrics.shared.BaseViewModel;
import br.com.xpinc.mobile.facialbiometrics.shared.enums.FacialBiometricsUserStatusEnum;
import br.com.xpinc.mobile.facialbiometrics.shared.log.FacialBiometricLogKt;
import br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusAnalytics;
import com.samsung.android.sdk.samsungpay.v2.card.CardManager$$ExternalSyntheticLambda10;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001bB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00170\u00198G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u001a"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/userstatus/viewmodel/UserStatusViewModel;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/BaseViewModel;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;", "p0", "Lbr/com/xpinc/mobile/facialbiometrics/userstatus/presentation/UserStatusAnalytics;", "p1", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;Lbr/com/xpinc/mobile/facialbiometrics/userstatus/presentation/UserStatusAnalytics;)V", "", "IsEnabledMessageCompanion", "()V", "ToggleMessage", "FlutterError", "WakelockPlusApi", "ColorUtilsCompanion", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "Messages_gKt", "ColorUtils", "Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/facialbiometrics/userstatus/presentation/UserStatusAnalytics;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "Companion", "Factory"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UserStatusViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FacialBiometricsUserStatusEnum ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private SingleLiveEvent<Integer> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final UserStatusAnalytics ColorUtils;

    public static /* synthetic */ Object IsEnabledMessage(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = ~(i2 | i4);
        int i11 = i9 | i10 | (~(i2 | i5));
        int i12 = i8 | i2;
        int i13 = (~((~i5) | i2)) | i10;
        int i14 = i2 + i4 + i + (111814883 * i3) + (1975835455 * i6);
        int i15 = i14 * i14;
        int i16 = (((-1960851331) * i2) - 1583611904) + (47848387 * i4) + (i11 * (-2101222338)) + ((-92522620) * i12) + ((-2101222338) * i13) + ((-2053373952) * i) + ((-648806400) * i3) + (1432616960 * i6) + (442957824 * i15);
        int i17 = ((i2 * 961080817) - 60187382) + (i4 * 961079119) + (i11 * 566) + (i12 * (-1132)) + (i13 * 566) + (i * 961079685) + (i3 * 1618335983) + (i6 * 193609403) + (i15 * 1988296704);
        return i16 + ((i17 * i17) * 176226304) != 1 ? ColorUtils(objArr) : FlutterError(objArr);
    }

    public UserStatusViewModel(FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum, UserStatusAnalytics userStatusAnalytics) {
        Intrinsics.checkNotNullParameter(facialBiometricsUserStatusEnum, "");
        this.ColorUtilsCompanion = facialBiometricsUserStatusEnum;
        this.ColorUtils = userStatusAnalytics;
        this.IsEnabledMessage = new SingleLiveEvent<>();
        switch (WhenMappings.$EnumSwitchMapping$0[facialBiometricsUserStatusEnum.ordinal()]) {
            case 1:
                this.IsEnabledMessage.setValue(Integer.valueOf(Companion.Views.IsEnabledMessage.ordinal()));
                int i = Messages_gKt + 59;
                WakelockPlusApi = i % 128;
                if (i % 2 == 0) {
                    throw null;
                }
                return;
            case 2:
                this.IsEnabledMessage.setValue(Integer.valueOf(Companion.Views.WakelockPlusApi.ordinal()));
                return;
            case 3:
                this.IsEnabledMessage.setValue(Integer.valueOf(Companion.Views.FlutterError.ordinal()));
                return;
            case 4:
                this.IsEnabledMessage.setValue(Integer.valueOf(Companion.Views.ColorUtils.ordinal()));
                return;
            case 5:
                this.IsEnabledMessage.setValue(Integer.valueOf(Companion.Views.IsEnabledMessageCompanion.ordinal()));
                int i2 = WakelockPlusApi + 39;
                Messages_gKt = i2 % 128;
                int i3 = i2 % 2;
                return;
            case 6:
                this.IsEnabledMessage.setValue(Integer.valueOf(Companion.Views.ColorUtilsCompanion.ordinal()));
                int i4 = Messages_gKt + 11;
                WakelockPlusApi = i4 % 128;
                int i5 = i4 % 2;
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000b\u001a\u00028\u0000\"\b\b\u0000\u0010\t*\u00020\b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\r\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/userstatus/viewmodel/UserStatusViewModel$Factory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;", "p0", "Lbr/com/xpinc/mobile/facialbiometrics/userstatus/presentation/UserStatusAnalytics;", "p1", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;Lbr/com/xpinc/mobile/facialbiometrics/userstatus/presentation/UserStatusAnalytics;)V", "Landroidx/lifecycle/ViewModel;", "T", "Ljava/lang/Class;", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;", "ColorUtils", "Lbr/com/xpinc/mobile/facialbiometrics/userstatus/presentation/UserStatusAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Factory implements ViewModelProvider.Factory {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final UserStatusAnalytics ColorUtilsCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final FacialBiometricsUserStatusEnum ColorUtils;

        public Factory(FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum, UserStatusAnalytics userStatusAnalytics) {
            Intrinsics.checkNotNullParameter(facialBiometricsUserStatusEnum, "");
            this.ColorUtils = facialBiometricsUserStatusEnum;
            this.ColorUtilsCompanion = userStatusAnalytics;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final <T extends ViewModel> T create(Class<T> p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            FacialBiometricLogKt.ColorUtilsCompanion("[UserStatusViewModel][Factory] Criando VM");
            UserStatusViewModel userStatusViewModel = new UserStatusViewModel(this.ColorUtils, this.ColorUtilsCompanion);
            int i2 = IsEnabledMessage + 69;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 24 / 0;
            }
            return userStatusViewModel;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 7;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            ViewModel viewModel$default$create = ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            int i4 = IsEnabledMessage + 73;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return viewModel$default$create;
            }
            throw null;
        }
    }

    public final LiveData<Integer> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 13;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        SingleLiveEvent<Integer> singleLiveEvent = this.IsEnabledMessage;
        int i5 = i2 + 35;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return singleLiveEvent;
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.ColorUtilsCompanion.ordinal()];
        if (i2 == 1) {
            FlutterError();
            int i3 = WakelockPlusApi + 85;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        if (i2 == 2) {
            IsEnabledMessage(CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{this}, 1942880898, CardManager$$ExternalSyntheticLambda10.FlutterError(), -1942880898, CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError());
            return;
        }
        int i5 = WakelockPlusApi;
        int i6 = i5 + 125;
        Messages_gKt = i6 % 128;
        int i7 = i6 % 2;
        if (i2 == 3) {
            ColorUtils();
            ColorUtilsCompanion();
            return;
        }
        if (i2 == 5) {
            ToggleMessageCompanion();
            WakelockPlusApiCompanion();
            return;
        }
        int i8 = i5 + 87;
        Messages_gKt = i8 % 128;
        int i9 = i8 % 2;
        if (i2 != 6) {
            WakelockPlusApi();
        } else {
            IsEnabledMessage(CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{this}, 597396308, CardManager$$ExternalSyntheticLambda10.FlutterError(), -597396307, CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError());
            WakelockPlusApi();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f A[PHI: r4
      0x001f: PHI (r4v4 br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusAnalytics) = 
      (r4v3 br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusAnalytics)
      (r4v9 br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusAnalytics)
     binds: [B:8:0x001d, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtils(java.lang.Object[] r4) {
        /*
            r0 = 0
            r4 = r4[r0]
            br.com.xpinc.mobile.facialbiometrics.userstatus.viewmodel.UserStatusViewModel r4 = (br.com.xpinc.mobile.facialbiometrics.userstatus.viewmodel.UserStatusViewModel) r4
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.mobile.facialbiometrics.userstatus.viewmodel.UserStatusViewModel.Messages_gKt
            int r2 = r2 + 41
            int r3 = r2 % 128
            br.com.xpinc.mobile.facialbiometrics.userstatus.viewmodel.UserStatusViewModel.WakelockPlusApi = r3
            int r2 = r2 % r1
            if (r2 != 0) goto L1b
            br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusAnalytics r4 = r4.ColorUtils
            r2 = 57
            int r2 = r2 / r0
            if (r4 == 0) goto L22
            goto L1f
        L1b:
            br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusAnalytics r4 = r4.ColorUtils
            if (r4 == 0) goto L22
        L1f:
            r4.ToggleMessage()
        L22:
            int r4 = br.com.xpinc.mobile.facialbiometrics.userstatus.viewmodel.UserStatusViewModel.WakelockPlusApi
            int r4 = r4 + 13
            int r0 = r4 % 128
            br.com.xpinc.mobile.facialbiometrics.userstatus.viewmodel.UserStatusViewModel.Messages_gKt = r0
            int r4 = r4 % r1
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.facialbiometrics.userstatus.viewmodel.UserStatusViewModel.ColorUtils(java.lang.Object[]):java.lang.Object");
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 101;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        UserStatusAnalytics userStatusAnalytics = this.ColorUtils;
        if (userStatusAnalytics != null) {
            int i5 = i2 + 9;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            userStatusAnalytics.ColorUtils();
            int i7 = WakelockPlusApi + 39;
            Messages_gKt = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 4 / 5;
            }
        }
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        UserStatusAnalytics userStatusAnalytics = this.ColorUtils;
        if (userStatusAnalytics != null) {
            int i2 = Messages_gKt + 89;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            userStatusAnalytics.ColorUtilsCompanion();
        }
        int i4 = WakelockPlusApi + 101;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        UserStatusAnalytics userStatusAnalytics = this.ColorUtils;
        if (userStatusAnalytics != null) {
            int i2 = Messages_gKt + 35;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            userStatusAnalytics.FlutterError();
        }
        int i4 = Messages_gKt + 83;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        UserStatusAnalytics userStatusAnalytics = this.ColorUtils;
        if (userStatusAnalytics != null) {
            userStatusAnalytics.ToggleMessageCompanion();
        }
        int i3 = Messages_gKt + 57;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        UserStatusAnalytics userStatusAnalytics = this.ColorUtils;
        if (userStatusAnalytics != null) {
            userStatusAnalytics.WakelockPlusApiCompanion();
            int i3 = Messages_gKt + 23;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        UserStatusViewModel userStatusViewModel = (UserStatusViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            UserStatusAnalytics userStatusAnalytics = userStatusViewModel.ColorUtils;
            obj.hashCode();
            throw null;
        }
        UserStatusAnalytics userStatusAnalytics2 = userStatusViewModel.ColorUtils;
        if (userStatusAnalytics2 != null) {
            int i4 = i3 + 19;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            userStatusAnalytics2.IsEnabledMessageCompanion();
            if (i5 == 0) {
                int i6 = 85 / 0;
            }
        }
        return null;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 79;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        UserStatusAnalytics userStatusAnalytics = this.ColorUtils;
        if (userStatusAnalytics != null) {
            int i4 = i3 + 1;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            userStatusAnalytics.IsEnabledMessage();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/userstatus/viewmodel/UserStatusViewModel$Companion;", "", "<init>", "()V", "Views"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/userstatus/viewmodel/UserStatusViewModel$Companion$Views;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessage", "WakelockPlusApi", "FlutterError", "ColorUtils", "IsEnabledMessageCompanion", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Views {
            private static final /* synthetic */ Views[] Messages_gKt;
            private static int ToggleMessage = 0;
            private static final /* synthetic */ EnumEntries ToggleMessageCompanion;
            private static int WakelockPlusApiCompanion = 1;
            private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
            private static int WakelockPlusApiCompanioncodec2;
            public static final Views IsEnabledMessage = new Views("ACTIVE_VIEW", 0);
            public static final Views WakelockPlusApi = new Views("PENDING_VIEW", 1);
            public static final Views FlutterError = new Views("DISAPPROVED_VIEW", 2);
            public static final Views ColorUtils = new Views("INACTIVE", 3);
            public static final Views IsEnabledMessageCompanion = new Views("NOT_ELIGIBLE", 4);
            public static final Views ColorUtilsCompanion = new Views("ERROR", 5);

            private Views(String str, int i) {
            }

            static {
                Views[] viewsArrIsEnabledMessage = IsEnabledMessage();
                Messages_gKt = viewsArrIsEnabledMessage;
                ToggleMessageCompanion = EnumEntriesKt.enumEntries(viewsArrIsEnabledMessage);
                int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
                WakelockPlusApiCompanioncodec2 = i % 128;
                int i2 = i % 2;
            }

            public static Views valueOf(String str) {
                int i = 2 % 2;
                int i2 = ToggleMessage + 39;
                WakelockPlusApiCompanion = i2 % 128;
                int i3 = i2 % 2;
                Views views = (Views) Enum.valueOf(Views.class, str);
                int i4 = WakelockPlusApiCompanion + 53;
                ToggleMessage = i4 % 128;
                int i5 = i4 % 2;
                return views;
            }

            public static Views[] values() {
                int i = 2 % 2;
                int i2 = WakelockPlusApiCompanion + 77;
                ToggleMessage = i2 % 128;
                int i3 = i2 % 2;
                Views[] viewsArr = (Views[]) Messages_gKt.clone();
                int i4 = ToggleMessage + 101;
                WakelockPlusApiCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 1 / 0;
                }
                return viewsArr;
            }

            private static final /* synthetic */ Views[] IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = ToggleMessage + 43;
                WakelockPlusApiCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return new Views[]{IsEnabledMessage, WakelockPlusApi, FlutterError, ColorUtils, IsEnabledMessageCompanion, ColorUtilsCompanion};
                }
                Views[] viewsArr = new Views[97];
                viewsArr[0] = IsEnabledMessage;
                viewsArr[1] = WakelockPlusApi;
                viewsArr[3] = FlutterError;
                viewsArr[2] = ColorUtils;
                viewsArr[3] = IsEnabledMessageCompanion;
                viewsArr[4] = ColorUtilsCompanion;
                return viewsArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void ToggleMessage() {
        IsEnabledMessage(CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{this}, 1942880898, CardManager$$ExternalSyntheticLambda10.FlutterError(), -1942880898, CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError());
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[FacialBiometricsUserStatusEnum.values().length];
            try {
                iArr[FacialBiometricsUserStatusEnum.ACTIVE.ordinal()] = 1;
                int i = IsEnabledMessageCompanion + 71;
                ColorUtilsCompanion = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FacialBiometricsUserStatusEnum.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FacialBiometricsUserStatusEnum.DISAPPROVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FacialBiometricsUserStatusEnum.INACTIVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FacialBiometricsUserStatusEnum.NOT_ELIGIBLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FacialBiometricsUserStatusEnum.ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = IsEnabledMessageCompanion + 39;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }
    }

    private final void Messages_gKt() {
        IsEnabledMessage(CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{this}, 597396308, CardManager$$ExternalSyntheticLambda10.FlutterError(), -597396307, CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError());
    }

    static {
        int i = FlutterError + 117;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
