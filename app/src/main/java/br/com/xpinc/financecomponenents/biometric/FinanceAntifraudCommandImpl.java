package br.com.xpinc.financecomponenents.biometric;

import androidx.appcompat.app.AppCompatActivity;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.antifraud.AntifraudResult;
import br.com.xpinc.antifraud.AntifraudSDK;
import br.com.xpinc.antifraud.CanEnrollMfaResult;
import br.com.xpinc.antifraud.CanEnrollMfaResultStatus;
import br.com.xpinc.antifraud.MFABehavior;
import br.com.xpinc.antifraud.MFAEnrollmentResult;
import br.com.xpinc.finance.logger.IFinanceUILogger;
import br.com.xpinc.finance.logger.model.FinanceEventAnalytics;
import br.com.xpinc.finance.logger.model.FinanceEventFirestore;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f2\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0011\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0011\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001d"}, d2 = {"Lbr/com/xpinc/financecomponenents/biometric/FinanceAntifraudCommandImpl;", "Lbr/com/xpinc/financecomponenents/biometric/FinanceAntifraudCommand;", "Landroidx/appcompat/app/AppCompatActivity;", "p0", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "p1", "Lbr/com/xpinc/antifraud/AntifraudSDK;", "p2", "Lbr/com/xpinc/finance/logger/IFinanceUILogger;", "p3", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;Lbr/com/xpinc/antifraud/AntifraudSDK;Lbr/com/xpinc/finance/logger/IFinanceUILogger;)V", "", "ColorUtilsCompanion", "()V", "Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/MFAEnrollmentResult;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "", "", "Lbr/com/xpinc/antifraud/AntifraudResult;", "(ILjava/lang/String;)Lio/reactivex/Single;", "IsEnabledMessage", "Landroidx/appcompat/app/AppCompatActivity;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "FlutterError", "Lbr/com/xpinc/antifraud/AntifraudSDK;", "Lbr/com/xpinc/finance/logger/IFinanceUILogger;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinanceAntifraudCommandImpl implements FinanceAntifraudCommand {
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final UserSessionManager FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IFinanceUILogger IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AntifraudSDK ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AppCompatActivity ColorUtils;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~(i6 | i4 | i);
        int i8 = ~i4;
        int i9 = (~(i8 | i)) | (~((~i) | i6));
        int i10 = (~(i | (~i6))) | i8;
        int i11 = i6 + i4 + i2 + ((-2044576983) * i3) + (1743660113 * i5);
        int i12 = i11 * i11;
        int i13 = ((i6 * 2048727874) - 782056376) + (i4 * 2048728756) + (i7 * (-441)) + (i9 * (-441)) + (i10 * 441) + (2048728315 * i2) + (2142076211 * i3) + ((-1448904853) * i5) + (i12 * 1885470720);
        int i14 = ((1047202342 * i6) - 713031680) + (164951516 * i4) + (i7 * 441125413) + (441125413 * i9) + ((-441125413) * i10) + (606076928 * i2) + (689963008 * i3) + ((-299892736) * i5) + ((-1081737216) * i12) + (i13 * i13 * (-1618345984));
        if (i14 == 1) {
            return ColorUtilsCompanion(objArr);
        }
        if (i14 != 2) {
            if (i14 == 3) {
                return ColorUtils(objArr);
            }
            if (i14 != 4) {
                return IsEnabledMessageCompanion(objArr);
            }
            int iIntValue = ((Number) objArr[0]).intValue();
            String str = (String) objArr[1];
            FinanceAntifraudCommandImpl financeAntifraudCommandImpl = (FinanceAntifraudCommandImpl) objArr[2];
            int i15 = 2 % 2;
            int i16 = Messages_gKt + 93;
            IsEnabledMessageCompanion = i16 % 128;
            int i17 = i16 % 2;
            Unit unitIsEnabledMessage = IsEnabledMessage(iIntValue, str, financeAntifraudCommandImpl);
            int i18 = Messages_gKt + 117;
            IsEnabledMessageCompanion = i18 % 128;
            int i19 = i18 % 2;
            return unitIsEnabledMessage;
        }
        String str2 = (String) objArr[0];
        int iIntValue2 = ((Number) objArr[1]).intValue();
        FinanceAntifraudCommandImpl financeAntifraudCommandImpl2 = (FinanceAntifraudCommandImpl) objArr[2];
        AntifraudResult antifraudResult = (AntifraudResult) objArr[3];
        int i20 = 2 % 2;
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(financeAntifraudCommandImpl2, "");
        String antifraudId = antifraudResult.getAntifraudId();
        String strName = antifraudResult.getStatus().name();
        StringBuilder sb = new StringBuilder("correlation: ");
        sb.append(str2);
        sb.append(", antifraudId: ");
        sb.append(antifraudId);
        sb.append(", status: ");
        sb.append(strName);
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder("result_antifraud_in_");
        sb2.append(iIntValue2);
        FinanceEventAnalytics financeEventAnalytics = new FinanceEventAnalytics("antifraud", string, sb2.toString());
        StringBuilder sb3 = new StringBuilder("result_antifraud_in_");
        sb3.append(iIntValue2);
        financeAntifraudCommandImpl2.IsEnabledMessageCompanion.FlutterError(financeEventAnalytics, new FinanceEventFirestore(sb3.toString(), null, null, null, string, Boolean.FALSE, null, null, null, null, null, null, 4046, null));
        Unit unit = Unit.INSTANCE;
        int i21 = IsEnabledMessageCompanion + 17;
        Messages_gKt = i21 % 128;
        int i22 = i21 % 2;
        return unit;
    }

    @Inject
    public FinanceAntifraudCommandImpl(AppCompatActivity appCompatActivity, UserSessionManager userSessionManager, AntifraudSDK antifraudSDK, IFinanceUILogger iFinanceUILogger) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "");
        Intrinsics.checkNotNullParameter(userSessionManager, "");
        Intrinsics.checkNotNullParameter(antifraudSDK, "");
        Intrinsics.checkNotNullParameter(iFinanceUILogger, "");
        this.ColorUtils = appCompatActivity;
        this.FlutterError = userSessionManager;
        this.ColorUtilsCompanion = antifraudSDK;
        this.IsEnabledMessageCompanion = iFinanceUILogger;
    }

    @Override // br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommand
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion();
            int i3 = 65 / 0;
        } else {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        }
        int i4 = IsEnabledMessageCompanion + 45;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommand
    public final Single<MFAEnrollmentResult> IsEnabledMessageCompanion() {
        AntifraudSDK antifraudSDK;
        AppCompatActivity appCompatActivity;
        String strColorUtilsCompanion;
        MFABehavior mFABehavior;
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        int i2;
        int i3 = 2 % 2;
        int i4 = IsEnabledMessageCompanion + 85;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            antifraudSDK = this.ColorUtilsCompanion;
            appCompatActivity = this.ColorUtils;
            strColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion();
            mFABehavior = MFABehavior.IsEnabledMessage;
            z = true;
            z2 = true;
            i = 1;
            z3 = false;
            z4 = false;
            i2 = 1694;
        } else {
            antifraudSDK = this.ColorUtilsCompanion;
            appCompatActivity = this.ColorUtils;
            strColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion();
            mFABehavior = MFABehavior.IsEnabledMessage;
            z = false;
            z2 = false;
            i = 0;
            z3 = false;
            z4 = false;
            i2 = 248;
        }
        Single<MFAEnrollmentResult> singleIsEnabledMessage = AntifraudSDK.IsEnabledMessage(antifraudSDK, appCompatActivity, strColorUtilsCompanion, mFABehavior, z, z2, i, z3, z4, i2);
        int i5 = IsEnabledMessageCompanion + 107;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return singleIsEnabledMessage;
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 17 / 0;
        }
    }

    private static final Unit IsEnabledMessage(int i, String str, FinanceAntifraudCommandImpl financeAntifraudCommandImpl) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(financeAntifraudCommandImpl, "");
        String strColorUtilsCompanion = financeAntifraudCommandImpl.FlutterError.ColorUtilsCompanion();
        StringBuilder sb = new StringBuilder("productId: ");
        sb.append(i);
        sb.append(", correlation: ");
        sb.append(str);
        sb.append(", fingerprint: ");
        sb.append(strColorUtilsCompanion);
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder("open_antifraud_by_");
        sb2.append(i);
        FinanceEventAnalytics financeEventAnalytics = new FinanceEventAnalytics("antifraud", string, sb2.toString());
        StringBuilder sb3 = new StringBuilder("open_antifraud_by_");
        sb3.append(i);
        financeAntifraudCommandImpl.IsEnabledMessageCompanion.FlutterError(financeEventAnalytics, new FinanceEventFirestore(sb3.toString(), null, null, null, string, Boolean.FALSE, null, null, null, null, null, null, 4046, null));
        Unit unit = Unit.INSTANCE;
        int i3 = IsEnabledMessageCompanion + 11;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 83;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 23 / 0;
        }
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    @Override // br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommand
    public final Single<AntifraudResult> IsEnabledMessageCompanion(final int p0, final String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Single<AntifraudResult> singleColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(this.ColorUtils, p0, p1, this.FlutterError.ColorUtilsCompanion());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommandImpl$$ExternalSyntheticLambda8
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 3;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) FinanceAntifraudCommandImpl.ColorUtils(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 2117012311, new Object[]{Integer.valueOf(p0), p1, this}, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -2117012307);
                int i5 = IsEnabledMessage + 89;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit;
                }
                throw null;
            }
        };
        Single<AntifraudResult> singleDoOnSubscribe = singleColorUtilsCompanion.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommandImpl$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 57;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                FinanceAntifraudCommandImpl.ColorUtilsCompanion(function1, obj);
                if (i4 == 0) {
                    throw null;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommandImpl$$ExternalSyntheticLambda10
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitFlutterError;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 111;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    unitFlutterError = FinanceAntifraudCommandImpl.FlutterError(p1, p0, this, (AntifraudResult) obj);
                    int i4 = 28 / 0;
                } else {
                    unitFlutterError = FinanceAntifraudCommandImpl.FlutterError(p1, p0, this, (AntifraudResult) obj);
                }
                int i5 = IsEnabledMessageCompanion + 79;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        };
        Single<AntifraudResult> singleDoOnSuccess = singleDoOnSubscribe.doOnSuccess(new Consumer() { // from class: br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommandImpl$$ExternalSyntheticLambda11
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 109;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                FinanceAntifraudCommandImpl.ColorUtils(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -759615911, new Object[]{function12, obj}, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 759615911);
                int i5 = FlutterError + 77;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 52 / 0;
                }
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommandImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 27;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                int i5 = p0;
                if (i4 == 0) {
                    return FinanceAntifraudCommandImpl.ColorUtils(i5, p1, this, (Throwable) obj);
                }
                FinanceAntifraudCommandImpl.ColorUtils(i5, p1, this, (Throwable) obj);
                throw null;
            }
        };
        Single<AntifraudResult> singleDoOnError = singleDoOnSuccess.doOnError(new Consumer() { // from class: br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommandImpl$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 47;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    FinanceAntifraudCommandImpl.IsEnabledMessageCompanion(function13, obj);
                    int i4 = 53 / 0;
                } else {
                    FinanceAntifraudCommandImpl.IsEnabledMessageCompanion(function13, obj);
                }
                int i5 = ColorUtilsCompanion + 115;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnError, "");
        int i2 = IsEnabledMessageCompanion + 113;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return singleDoOnError;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessage(int r21, java.lang.String r22, br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommandImpl r23, java.lang.Throwable r24) {
        /*
            r0 = r21
            r1 = r22
            r2 = r23
            r3 = 2
            int r4 = r3 % r3
            java.lang.String r4 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r4)
            java.lang.String r5 = r24.getMessage()
            if (r5 == 0) goto L2a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "message: "
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            if (r5 != 0) goto L28
            goto L2a
        L28:
            r4 = r5
            goto L33
        L2a:
            int r5 = br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommandImpl.IsEnabledMessageCompanion
            int r5 = r5 + 109
            int r6 = r5 % 128
            br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommandImpl.Messages_gKt = r6
            int r5 = r5 % r3
        L33:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "source: "
            r5.<init>(r6)
            r5.append(r0)
            java.lang.String r6 = ", correlationId: "
            r5.append(r6)
            r5.append(r1)
            java.lang.String r1 = " "
            r5.append(r1)
            r5.append(r4)
            java.lang.String r11 = r5.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "error_antifraud_in_"
            r1.<init>(r4)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            br.com.xpinc.finance.logger.model.FinanceEventAnalytics r5 = new br.com.xpinc.finance.logger.model.FinanceEventAnalytics
            java.lang.String r6 = "antifraud"
            r5.<init>(r6, r11, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r4)
            r1.append(r0)
            java.lang.String r7 = r1.toString()
            br.com.xpinc.finance.logger.model.FinanceEventFirestore r0 = new br.com.xpinc.finance.logger.model.FinanceEventFirestore
            r8 = 0
            r9 = 0
            r10 = 0
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 4046(0xfce, float:5.67E-42)
            r20 = 0
            r6 = r0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            br.com.xpinc.finance.logger.IFinanceUILogger r1 = r2.IsEnabledMessageCompanion
            br.com.xpinc.finance.logger.model.IFinanceEvent[] r2 = new br.com.xpinc.finance.logger.model.IFinanceEvent[r3]
            r4 = 0
            r2[r4] = r5
            r5 = 1
            r2[r5] = r0
            r1.FlutterError(r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            int r1 = br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommandImpl.IsEnabledMessageCompanion
            int r1 = r1 + 109
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommandImpl.Messages_gKt = r2
            int r1 = r1 % r3
            if (r1 != 0) goto La7
            r1 = 76
            int r1 = r1 / r4
        La7:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommandImpl.IsEnabledMessage(int, java.lang.String, br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommandImpl, java.lang.Throwable):kotlin.Unit");
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 13;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        FinanceAntifraudCommandImpl financeAntifraudCommandImpl = (FinanceAntifraudCommandImpl) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(financeAntifraudCommandImpl, "");
        String strColorUtilsCompanion = financeAntifraudCommandImpl.FlutterError.ColorUtilsCompanion();
        StringBuilder sb = new StringBuilder("fingerprint: ");
        sb.append(strColorUtilsCompanion);
        String string = sb.toString();
        financeAntifraudCommandImpl.IsEnabledMessageCompanion.FlutterError(new FinanceEventAnalytics("antifraud", string, "antifraud_can_enroll_mfa_init"), new FinanceEventFirestore("antifraud_can_enroll_mfa_init", null, null, null, string, Boolean.FALSE, null, null, null, null, null, null, 4046, null));
        Unit unit = Unit.INSTANCE;
        int i2 = Messages_gKt + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 90 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = Messages_gKt + 77;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit FlutterError(FinanceAntifraudCommandImpl financeAntifraudCommandImpl, CanEnrollMfaResult canEnrollMfaResult) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(financeAntifraudCommandImpl, "");
        boolean z = canEnrollMfaResult.getStatus() instanceof CanEnrollMfaResultStatus.SUCCESS;
        StringBuilder sb = new StringBuilder("canEnroll: ");
        sb.append(z);
        String string = sb.toString();
        financeAntifraudCommandImpl.IsEnabledMessageCompanion.FlutterError(new FinanceEventAnalytics("antifraud", string, "result_antifraud_can_enroll_mfa"), new FinanceEventFirestore("result_antifraud_can_enroll_mfa", null, null, null, string, Boolean.FALSE, null, null, null, null, null, null, 4046, null));
        Unit unit = Unit.INSTANCE;
        int i2 = IsEnabledMessageCompanion + 43;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 77 / 0;
        }
        return unit;
    }

    private static final void ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = Messages_gKt + 51;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        FinanceAntifraudCommandImpl financeAntifraudCommandImpl = (FinanceAntifraudCommandImpl) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(financeAntifraudCommandImpl, "");
        String message = th.getMessage();
        if (message != null) {
            StringBuilder sb = new StringBuilder("message: ");
            sb.append(message);
            String string = sb.toString();
            if (string != null) {
                str = string;
            }
        }
        StringBuilder sb2 = new StringBuilder("Error message: ");
        sb2.append(str);
        String string2 = sb2.toString();
        financeAntifraudCommandImpl.IsEnabledMessageCompanion.FlutterError(new FinanceEventAnalytics("antifraud", string2, "error_antifraud_can_enroll_mfa"), new FinanceEventFirestore("error_antifraud_can_enroll_mfa", null, null, null, string2, Boolean.TRUE, null, null, null, null, null, null, 4046, null));
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 59;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        ToggleMessage(function1, obj);
        if (i3 != 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(FinanceAntifraudCommandImpl financeAntifraudCommandImpl) {
        return (Unit) ColorUtils(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 1222270214, new Object[]{financeAntifraudCommandImpl}, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -1222270213);
    }

    private static final Unit ColorUtils(FinanceAntifraudCommandImpl financeAntifraudCommandImpl, Throwable th) {
        return (Unit) ColorUtils(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -298594829, new Object[]{financeAntifraudCommandImpl, th}, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 298594832);
    }

    private static final Unit ColorUtils(String str, int i, FinanceAntifraudCommandImpl financeAntifraudCommandImpl, AntifraudResult antifraudResult) {
        return (Unit) ColorUtils(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -1033106754, new Object[]{str, Integer.valueOf(i), financeAntifraudCommandImpl, antifraudResult}, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 1033106756);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(FinanceAntifraudCommandImpl financeAntifraudCommandImpl) {
        Unit unit;
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            unit = (Unit) ColorUtils(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 1222270214, new Object[]{financeAntifraudCommandImpl}, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -1222270213);
            int i3 = 11 / 0;
        } else {
            unit = (Unit) ColorUtils(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 1222270214, new Object[]{financeAntifraudCommandImpl}, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -1222270213);
        }
        int i4 = Messages_gKt + 85;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ArtificialStackFrames(function1, obj);
        if (i3 == 0) {
            int i4 = 90 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtils(int i, String str, FinanceAntifraudCommandImpl financeAntifraudCommandImpl, Throwable th) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 115;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(i, str, financeAntifraudCommandImpl, th);
        int i5 = Messages_gKt + 81;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 90 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(FinanceAntifraudCommandImpl financeAntifraudCommandImpl, CanEnrollMfaResult canEnrollMfaResult) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(financeAntifraudCommandImpl, canEnrollMfaResult);
        int i4 = IsEnabledMessageCompanion + 97;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit FlutterError(String str, int i, FinanceAntifraudCommandImpl financeAntifraudCommandImpl, AntifraudResult antifraudResult) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 77;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Unit unit = (Unit) ColorUtils(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -1033106754, new Object[]{str, Integer.valueOf(i), financeAntifraudCommandImpl, antifraudResult}, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 1033106756);
        int i4 = IsEnabledMessageCompanion + 117;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(function1, obj);
        if (i3 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(int i, String str, FinanceAntifraudCommandImpl financeAntifraudCommandImpl) {
        return (Unit) ColorUtils(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 2117012311, new Object[]{Integer.valueOf(i), str, financeAntifraudCommandImpl}, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -2117012307);
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        if (i3 == 0) {
            int i4 = 78 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 57;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
        int i4 = Messages_gKt + 63;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(FinanceAntifraudCommandImpl financeAntifraudCommandImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtils(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -298594829, new Object[]{financeAntifraudCommandImpl, th}, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 298594832);
        int i4 = IsEnabledMessageCompanion + 1;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
