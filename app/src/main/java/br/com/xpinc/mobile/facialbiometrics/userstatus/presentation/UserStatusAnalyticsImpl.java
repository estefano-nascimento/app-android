package br.com.xpinc.mobile.facialbiometrics.userstatus.presentation;

import br.com.xpinc.mobile.facialbiometrics.shared.analytics.FacialBiometricsAnalytics;
import br.com.xpinc.stock.management.position.ordertable.data.StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u000fR\u0016\u0010\n\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/userstatus/presentation/UserStatusAnalyticsImpl;", "Lbr/com/xpinc/mobile/facialbiometrics/userstatus/presentation/UserStatusAnalytics;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/analytics/FacialBiometricsAnalytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/shared/analytics/FacialBiometricsAnalytics;)V", "", "ToggleMessage", "()V", "ColorUtils", "ColorUtilsCompanion", "FlutterError", "ToggleMessageCompanion", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "WakelockPlusApiCompanion", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/facialbiometrics/shared/analytics/FacialBiometricsAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UserStatusAnalyticsImpl implements UserStatusAnalytics {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FacialBiometricsAnalytics ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = i5 | i6;
        int i8 = ~((~i6) | i5);
        int i9 = ~i5;
        int i10 = i8 | (~(i9 | i4 | i6));
        int i11 = (~(i6 | i9)) | i4;
        int i12 = i5 + i4 + i + (2127773517 * i3) + (1026174006 * i2);
        int i13 = i12 * i12;
        int i14 = (i5 * (-484454144)) + 743702528 + ((-484454144) * i4) + (i7 * (-1605095679)) + (1605095679 * i10) + ((-1605095679) * i11) + ((-2089549824) * i) + (367263744 * i3) + ((-1434976256) * i2) + (1105526784 * i13);
        int i15 = (i5 * 21308160) + 1622758390 + (i4 * 21308160) + (i7 * 947) + (i10 * (-947)) + (i11 * 947) + (i * 21309107) + (i3 * 1708896471) + (i2 * 664464834) + (i13 * 287244288);
        return i14 + ((i15 * i15) * 966983680) != 1 ? FlutterError(objArr) : ColorUtils(objArr);
    }

    public UserStatusAnalyticsImpl(FacialBiometricsAnalytics facialBiometricsAnalytics) {
        this.ColorUtilsCompanion = facialBiometricsAnalytics;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusAnalytics
    public final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage("[brand] - app - [is_logged] - [path] - biometria - analisando identidade");
        if (i3 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        UserStatusAnalyticsImpl userStatusAnalyticsImpl = (UserStatusAnalyticsImpl) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        userStatusAnalyticsImpl.IsEnabledMessage("[brand] - app - [is_logged] - [path] - biometria - identidade confirmada");
        int i4 = ColorUtils + 3;
        IsEnabledMessage = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusAnalytics
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage("[brand] - app - [is_logged] - [path] - biometria - problema encontrado");
        int i4 = ColorUtils + 61;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusAnalytics
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage("[brand] - app - [is_logged] - [path] - biometria - biometria bloqueada");
        int i4 = ColorUtils + 11;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 1 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusAnalytics
    public final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage("[brand] - app - [is_logged] - [path] - biometria - cadastro indisponivel");
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        FacialBiometricsAnalytics facialBiometricsAnalytics = this.ColorUtilsCompanion;
        if (facialBiometricsAnalytics != null) {
            int i2 = IsEnabledMessage + 43;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            FacialBiometricsAnalytics.DefaultImpls.ColorUtilsCompanion(facialBiometricsAnalytics, "UserStatusActivity", p0);
            int i4 = IsEnabledMessage + 29;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusAnalytics
    public final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage();
        IsEnabledMessage(StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), 1184980075, new Object[]{this, "biometria indisponivel"}, -1184980074, iIsEnabledMessage);
        int i4 = IsEnabledMessage + 119;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusAnalytics
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int iIsEnabledMessage = StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage();
            IsEnabledMessage(StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), 1184980075, new Object[]{this, "biometria - erro interno servidor"}, -1184980074, iIsEnabledMessage);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iIsEnabledMessage2 = StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage();
        IsEnabledMessage(StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), 1184980075, new Object[]{this, "biometria - erro interno servidor"}, -1184980074, iIsEnabledMessage2);
        int i3 = IsEnabledMessage + 59;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusAnalytics
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int iIsEnabledMessage = StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage();
            IsEnabledMessage(StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), 1184980075, new Object[]{this, "biometria nao aprovada"}, -1184980074, iIsEnabledMessage);
            return;
        }
        int iIsEnabledMessage2 = StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage();
        IsEnabledMessage(StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), 1184980075, new Object[]{this, "biometria nao aprovada"}, -1184980074, iIsEnabledMessage2);
        int i3 = 37 / 0;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        UserStatusAnalyticsImpl userStatusAnalyticsImpl = (UserStatusAnalyticsImpl) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsAnalytics facialBiometricsAnalytics = userStatusAnalyticsImpl.ColorUtilsCompanion;
        if (facialBiometricsAnalytics == null) {
            return null;
        }
        FacialBiometricsAnalytics.DefaultImpls.IsEnabledMessage(facialBiometricsAnalytics, str);
        int i4 = ColorUtils + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/userstatus/presentation/UserStatusAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusAnalytics
    public final void ColorUtils() {
        int iIsEnabledMessage = StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage();
        IsEnabledMessage(StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), 18456425, new Object[]{this}, -18456425, iIsEnabledMessage);
    }

    private final void IsEnabledMessageCompanion(String p0) {
        int iIsEnabledMessage = StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage();
        IsEnabledMessage(StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), 1184980075, new Object[]{this, p0}, -1184980074, iIsEnabledMessage);
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = FlutterError + 41;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
