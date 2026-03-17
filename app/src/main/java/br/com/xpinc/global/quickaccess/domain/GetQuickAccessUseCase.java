package br.com.xpinc.global.quickaccess.domain;

import br.com.xpinc.global.quickaccess.data.QuickAccessRepository;
import br.com.xpinc.global.quickaccess.data.service.model.QuickAccessVO;
import br.com.xpinc.global.quickaccess.data.service.model.ShortcutVO;
import br.com.xpinc.global.quickaccess.domain.model.QuickAccessContent;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.widgets.data.WidgetsCache;
import br.com.xpinc.mobile.commons.widgets.presentation.builder.WidgetContent;
import io.reactivex.Single;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0086\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/global/quickaccess/domain/GetQuickAccessUseCase;", "", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p0", "Lbr/com/xpinc/global/quickaccess/data/QuickAccessRepository;", "p1", "Lbr/com/xpinc/mobile/commons/widgets/data/WidgetsCache;", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Lbr/com/xpinc/global/quickaccess/data/QuickAccessRepository;Lbr/com/xpinc/mobile/commons/widgets/data/WidgetsCache;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/global/quickaccess/domain/model/QuickAccessContent;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "FlutterError", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Lbr/com/xpinc/global/quickaccess/data/QuickAccessRepository;", "IsEnabledMessage", "ColorUtils", "Lbr/com/xpinc/mobile/commons/widgets/data/WidgetsCache;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GetQuickAccessUseCase {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final WidgetsCache IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CustomerCache FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final QuickAccessRepository IsEnabledMessage;

    @Inject
    public GetQuickAccessUseCase(CustomerCache customerCache, QuickAccessRepository quickAccessRepository, WidgetsCache widgetsCache) {
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(quickAccessRepository, "");
        Intrinsics.checkNotNullParameter(widgetsCache, "");
        this.FlutterError = customerCache;
        this.IsEnabledMessage = quickAccessRepository;
        this.IsEnabledMessageCompanion = widgetsCache;
    }

    public final Single<QuickAccessContent> ColorUtilsCompanion() {
        QuickAccessContent quickAccessContentColorUtils;
        QuickAccessVO shortcuts;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        WidgetContent widgetContentFlutterError = this.IsEnabledMessageCompanion.FlutterError("QuickAccess");
        List<ShortcutVO> items = null;
        if (widgetContentFlutterError != null) {
            int i4 = IsEnabledMessageCompanion + 9;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            quickAccessContentColorUtils = QuickAccessMapperKt.ColorUtils(widgetContentFlutterError);
        } else {
            quickAccessContentColorUtils = null;
        }
        if (quickAccessContentColorUtils != null && (shortcuts = quickAccessContentColorUtils.getShortcuts()) != null) {
            int i6 = IsEnabledMessage + 29;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                shortcuts.getItems();
                items.hashCode();
                throw null;
            }
            items = shortcuts.getItems();
        }
        if (items == null) {
            int i7 = IsEnabledMessage + 87;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return FlutterError();
        }
        Single<QuickAccessContent> singleJust = Single.just(quickAccessContentColorUtils);
        Intrinsics.checkNotNullExpressionValue(singleJust, "");
        int i9 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i9 % 128;
        int i10 = i9 % 2;
        return singleJust;
    }

    private static final QuickAccessContent FlutterError(Function1 function1, Object obj) {
        QuickAccessContent quickAccessContent;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            quickAccessContent = (QuickAccessContent) function1.invoke(obj);
            int i3 = 53 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            quickAccessContent = (QuickAccessContent) function1.invoke(obj);
        }
        int i4 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return quickAccessContent;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030 A[PHI: r3
      0x0030: PHI (r3v5 int) = (r3v0 int), (r3v6 int) binds: [B:8:0x0020, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022 A[PHI: r1 r3
      0x0022: PHI (r1v6 br.com.xpinc.mobile.commons.session.customer.data.model.Customer) = 
      (r1v5 br.com.xpinc.mobile.commons.session.customer.data.model.Customer)
      (r1v13 br.com.xpinc.mobile.commons.session.customer.data.model.Customer)
     binds: [B:8:0x0020, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]
      0x0022: PHI (r3v1 int) = (r3v0 int), (r3v6 int) binds: [B:8:0x0020, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final io.reactivex.Single<br.com.xpinc.global.quickaccess.domain.model.QuickAccessContent> FlutterError() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.global.quickaccess.domain.GetQuickAccessUseCase.IsEnabledMessage
            int r1 = r1 + 59
            int r2 = r1 % 128
            br.com.xpinc.global.quickaccess.domain.GetQuickAccessUseCase.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L19
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r1 = r6.FlutterError
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r1 = r1.ColorUtils()
            r3 = 1
            if (r1 == 0) goto L30
            goto L22
        L19:
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r1 = r6.FlutterError
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r1 = r1.ColorUtils()
            r3 = r2
            if (r1 == 0) goto L30
        L22:
            int r1 = r1.getOfficeType()
            int r4 = br.com.xpinc.global.quickaccess.domain.GetQuickAccessUseCase.IsEnabledMessageCompanion
            int r4 = r4 + 91
            int r5 = r4 % 128
            br.com.xpinc.global.quickaccess.domain.GetQuickAccessUseCase.IsEnabledMessage = r5
            int r4 = r4 % r0
            goto L31
        L30:
            r1 = r2
        L31:
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r4 = r6.FlutterError
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r4 = r4.ColorUtils()
            if (r4 == 0) goto L3d
            int r3 = r4.getType()
        L3d:
            br.com.xpinc.mobile.commons.widgets.data.WidgetsCache r4 = r6.IsEnabledMessageCompanion
            java.lang.String r5 = "QuickAccess"
            br.com.xpinc.mobile.commons.widgets.presentation.builder.WidgetContent r4 = r4.FlutterError(r5)
            if (r4 == 0) goto L6a
            br.com.xpinc.mobile.commons.widgets.domain.model.WidgetVO r4 = r4.getWidget()
            if (r4 == 0) goto L6a
            java.lang.String r4 = r4.getPath()
            if (r4 == 0) goto L6a
            boolean r5 = br.com.xpinc.widgets.shared.extensions.StringExtensionsKt.FlutterError(r4)
            if (r5 != 0) goto L68
            int r4 = br.com.xpinc.global.quickaccess.domain.GetQuickAccessUseCase.IsEnabledMessage
            int r4 = r4 + 109
            int r5 = r4 % 128
            br.com.xpinc.global.quickaccess.domain.GetQuickAccessUseCase.IsEnabledMessageCompanion = r5
            int r4 = r4 % r0
            if (r4 != 0) goto L67
            r0 = 84
            int r0 = r0 / r2
        L67:
            r4 = 0
        L68:
            if (r4 != 0) goto L6c
        L6a:
            java.lang.String r4 = "/mobile-xp-profile/v1/widgets-quickaccess-pomar"
        L6c:
            br.com.xpinc.global.quickaccess.data.QuickAccessRepository r0 = r6.IsEnabledMessage
            io.reactivex.Single r0 = r0.IsEnabledMessageCompanion(r4, r1, r3)
            br.com.xpinc.global.quickaccess.domain.GetQuickAccessUseCase$$ExternalSyntheticLambda1 r1 = new br.com.xpinc.global.quickaccess.domain.GetQuickAccessUseCase$$ExternalSyntheticLambda1
            br.com.xpinc.global.quickaccess.domain.GetQuickAccessUseCase$$ExternalSyntheticLambda0 r2 = new br.com.xpinc.global.quickaccess.domain.GetQuickAccessUseCase$$ExternalSyntheticLambda0
            r2.<init>()
            r1.<init>()
            io.reactivex.Single r0 = r0.map(r1)
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.quickaccess.domain.GetQuickAccessUseCase.FlutterError():io.reactivex.Single");
    }

    private static final QuickAccessContent ColorUtils(QuickAccessVO quickAccessVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(quickAccessVO, "");
        QuickAccessContent quickAccessContentIsEnabledMessageCompanion = QuickAccessMapperKt.IsEnabledMessageCompanion(quickAccessVO);
        int i4 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return quickAccessContentIsEnabledMessageCompanion;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/global/quickaccess/domain/GetQuickAccessUseCase$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = WakelockPlusApiCompanion + 59;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ QuickAccessContent ColorUtilsCompanion(QuickAccessVO quickAccessVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(quickAccessVO);
            throw null;
        }
        QuickAccessContent quickAccessContentColorUtils = ColorUtils(quickAccessVO);
        int i3 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return quickAccessContentColorUtils;
    }

    public static /* synthetic */ QuickAccessContent ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        QuickAccessContent quickAccessContentFlutterError = FlutterError(function1, obj);
        int i4 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return quickAccessContentFlutterError;
    }
}
