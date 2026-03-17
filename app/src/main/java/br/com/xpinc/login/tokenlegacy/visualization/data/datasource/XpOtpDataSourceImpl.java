package br.com.xpinc.login.tokenlegacy.visualization.data.datasource;

import br.com.xp.library.onetimepassword.TOTPConfig;
import br.com.xp.library.onetimepassword.TOTPGenerator;
import br.com.xpinc.login.tokenlegacy.core.library.logger.XpTokenLogLevel;
import br.com.xpinc.login.tokenlegacy.core.library.logger.XpTokenLogger;
import br.com.xpinc.login.tokenlegacy.storage.data.cache.XpTokenStorage;
import br.com.xpinc.login.tokenlegacy.storage.domain.XpDeviceRepository;
import br.com.xpinc.login.tokenlegacy.visualization.data.model.PersistedOtpData;
import br.com.xpinc.login.tokenlegacy.visualization.data.model.ValidPersistedData;
import br.com.xpinc.login.tokenlegacy.visualization.data.model.XpOtpRequest;
import br.com.xpinc.login.tokenlegacy.visualization.domain.model.CustomerOtp;
import br.com.xpinc.login.tokenlegacy.visualization.domain.model.EmptyOtpException;
import br.com.xpinc.mobile.soma.textfield.SomaXpContactInfoView$$ExternalSyntheticLambda0;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000  2\u00020\u0001:\u0001 B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J*\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0002J$\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0002J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\u0016\u0010\u001d\u001a\u00020\u0013*\u00020\u001e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\b\u0010\u001f\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/visualization/data/datasource/XpOtpDataSourceImpl;", "Lbr/com/xpinc/login/tokenlegacy/visualization/data/datasource/XpOtpDataSource;", "xpTokenStorage", "Lbr/com/xpinc/login/tokenlegacy/storage/data/cache/XpTokenStorage;", "xpDeviceRepository", "Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpDeviceRepository;", "xpOtpDataValidation", "Lbr/com/xpinc/login/tokenlegacy/visualization/data/datasource/XpOtpGeneratorDataValidation;", "<init>", "(Lbr/com/xpinc/login/tokenlegacy/storage/data/cache/XpTokenStorage;Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpDeviceRepository;Lbr/com/xpinc/login/tokenlegacy/visualization/data/datasource/XpOtpGeneratorDataValidation;)V", "retrieveOtp", "Lio/reactivex/Single;", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/model/CustomerOtp;", "xpOtpRequest", "Lbr/com/xpinc/login/tokenlegacy/visualization/data/model/XpOtpRequest;", "retrieveTimedOtp", "retrieveOtpLogin", "generateTimedOtp", "seed", "", "date", "Ljava/util/Date;", "generateRandomOtp", "", "generateTotpToken", "getTotpExpiration", "", "generateOtp", "generateNewOtp", "tryFetchOtpCode", "Lbr/com/xp/library/onetimepassword/TOTPGenerator;", "generateRandomTOTPToken", "Companion", "token-legacy_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XpOtpDataSourceImpl implements XpOtpDataSource {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    private final XpOtpGeneratorDataValidation ColorUtils;
    private final XpDeviceRepository IsEnabledMessage;
    private final XpTokenStorage IsEnabledMessageCompanion;
    private static final Companion FlutterError = new Companion(null);
    private static final TOTPConfig ColorUtilsCompanion = new TOTPConfig(6, 30, "HmacSHA1");

    public static /* synthetic */ Object ColorUtils(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = (~(i4 | i6)) | i5;
        int i8 = (~((~i6) | i4)) | i5;
        int i9 = (~i5) | i4;
        int i10 = i5 + i4 + i3 + (440753341 * i) + ((-634449194) * i2);
        int i11 = i10 * i10;
        int i12 = ((-907101825) * i5) + 1075183616 + ((-1421434046) * i4) + (i7 * (-1603099839)) + ((-1603099839) * i8) + (1603099839 * i9) + (181665792 * i3) + (780402688 * i) + ((-180879360) * i2) + (353763328 * i11);
        int i13 = (i5 * 892202253) + 1676176333 + (i4 * 892200102) + (i7 * (-717)) + (i8 * (-717)) + (i9 * 717) + (i3 * 892200819) + (i * (-770690073)) + (i2 * 448958498) + (i11 * 1390542848);
        switch (i12 + (i13 * i13 * (-1042677760))) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                int i14 = 2 % 2;
                int iNextInt = new Random().nextInt(999999);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("%06d", Arrays.copyOf(new Object[]{Integer.valueOf(iNextInt)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "");
                int i15 = WakelockPlusApiCompanion + 29;
                Messages_gKt = i15 % 128;
                int i16 = i15 % 2;
                return str;
            case 3:
                final XpOtpDataSourceImpl xpOtpDataSourceImpl = (XpOtpDataSourceImpl) objArr[0];
                final XpOtpRequest xpOtpRequest = (XpOtpRequest) objArr[1];
                String str2 = (String) objArr[2];
                int i17 = 2 % 2;
                Intrinsics.checkNotNullParameter(xpOtpDataSourceImpl, "");
                Intrinsics.checkNotNullParameter(xpOtpRequest, "");
                Intrinsics.checkNotNullParameter(str2, "");
                Single<String> singleIsEnabledMessageCompanion = xpOtpDataSourceImpl.IsEnabledMessageCompanion.IsEnabledMessageCompanion(str2);
                final Function1 function1 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.visualization.data.datasource.XpOtpDataSourceImpl$$ExternalSyntheticLambda13
                    private static int ColorUtils = 1;
                    private static int FlutterError;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i18 = 2 % 2;
                        int i19 = ColorUtils + 83;
                        FlutterError = i19 % 128;
                        int i20 = i19 % 2;
                        SingleSource singleSource = (SingleSource) XpOtpDataSourceImpl.ColorUtils(new Object[]{this.IsEnabledMessageCompanion, xpOtpRequest, (String) obj}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1465512449, -1465512443, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
                        int i21 = ColorUtils + 105;
                        FlutterError = i21 % 128;
                        if (i21 % 2 == 0) {
                            return singleSource;
                        }
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                };
                SingleSource singleSourceFlatMap = singleIsEnabledMessageCompanion.flatMap(new Function() { // from class: br.com.xpinc.login.tokenlegacy.visualization.data.datasource.XpOtpDataSourceImpl$$ExternalSyntheticLambda14
                    private static int FlutterError = 1;
                    private static int IsEnabledMessage;

                    @Override // io.reactivex.functions.Function
                    public final Object apply(Object obj) {
                        int i18 = 2 % 2;
                        int i19 = IsEnabledMessage + 25;
                        FlutterError = i19 % 128;
                        int i20 = i19 % 2;
                        SingleSource singleSourceFlutterError = XpOtpDataSourceImpl.FlutterError(function1, obj);
                        int i21 = IsEnabledMessage + 73;
                        FlutterError = i21 % 128;
                        if (i21 % 2 != 0) {
                            return singleSourceFlutterError;
                        }
                        throw null;
                    }
                });
                int i18 = Messages_gKt + 117;
                WakelockPlusApiCompanion = i18 % 128;
                int i19 = i18 % 2;
                return singleSourceFlatMap;
            case 4:
                Function1 function12 = (Function1) objArr[0];
                Object obj = objArr[1];
                int i20 = 2 % 2;
                int i21 = Messages_gKt + 85;
                WakelockPlusApiCompanion = i21 % 128;
                int i22 = i21 % 2;
                Intrinsics.checkNotNullParameter(function12, "");
                Intrinsics.checkNotNullParameter(obj, "");
                SingleSource singleSource = (SingleSource) function12.invoke(obj);
                int i23 = Messages_gKt + 11;
                WakelockPlusApiCompanion = i23 % 128;
                int i24 = i23 % 2;
                return singleSource;
            case 5:
                return ColorUtils(objArr);
            case 6:
                return IsEnabledMessage(objArr);
            case 7:
                final XpOtpDataSourceImpl xpOtpDataSourceImpl2 = (XpOtpDataSourceImpl) objArr[0];
                final String str3 = (String) objArr[1];
                final Date date = (Date) objArr[2];
                int i25 = 2 % 2;
                Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.login.tokenlegacy.visualization.data.datasource.XpOtpDataSourceImpl$$ExternalSyntheticLambda6
                    private static int ColorUtilsCompanion = 0;
                    private static int FlutterError = 1;

                    @Override // java.util.concurrent.Callable
                    public final Object call() throws EmptyOtpException {
                        CustomerOtp customerOtpIsEnabledMessage;
                        int i26 = 2 % 2;
                        int i27 = FlutterError + 111;
                        ColorUtilsCompanion = i27 % 128;
                        if (i27 % 2 != 0) {
                            customerOtpIsEnabledMessage = XpOtpDataSourceImpl.IsEnabledMessage(str3, xpOtpDataSourceImpl2, date);
                            int i28 = 57 / 0;
                        } else {
                            customerOtpIsEnabledMessage = XpOtpDataSourceImpl.IsEnabledMessage(str3, xpOtpDataSourceImpl2, date);
                        }
                        int i29 = ColorUtilsCompanion + 57;
                        FlutterError = i29 % 128;
                        int i30 = i29 % 2;
                        return customerOtpIsEnabledMessage;
                    }
                });
                Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
                int i26 = WakelockPlusApiCompanion + 47;
                Messages_gKt = i26 % 128;
                int i27 = i26 % 2;
                return singleFromCallable;
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    public XpOtpDataSourceImpl(XpTokenStorage xpTokenStorage, XpDeviceRepository xpDeviceRepository, XpOtpGeneratorDataValidation xpOtpGeneratorDataValidation) {
        Intrinsics.checkNotNullParameter(xpTokenStorage, "");
        Intrinsics.checkNotNullParameter(xpDeviceRepository, "");
        Intrinsics.checkNotNullParameter(xpOtpGeneratorDataValidation, "");
        this.IsEnabledMessageCompanion = xpTokenStorage;
        this.IsEnabledMessage = xpDeviceRepository;
        this.ColorUtils = xpOtpGeneratorDataValidation;
    }

    private static final SingleSource WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 81;
        Messages_gKt = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = Messages_gKt + 109;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return singleSource;
        }
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.login.tokenlegacy.visualization.data.datasource.XpOtpDataSource
    public final Single<CustomerOtp> ColorUtilsCompanion(final XpOtpRequest xpOtpRequest) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xpOtpRequest, "");
        if (!StringsKt.isBlank(xpOtpRequest.getSeed())) {
            int i4 = WakelockPlusApiCompanion + 41;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            return IsEnabledMessageCompanion(this, xpOtpRequest.getSeed(), xpOtpRequest.getDate());
        }
        Single<String> singleColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(xpOtpRequest.getAccount());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.visualization.data.datasource.XpOtpDataSourceImpl$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = FlutterError + 9;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                SingleSource singleSourceIsEnabledMessage = XpOtpDataSourceImpl.IsEnabledMessage(this.IsEnabledMessageCompanion, xpOtpRequest, (String) obj);
                int i9 = FlutterError + 99;
                ColorUtils = i9 % 128;
                if (i9 % 2 == 0) {
                    int i10 = 21 / 0;
                }
                return singleSourceIsEnabledMessage;
            }
        };
        Single singleFlatMap = singleColorUtilsCompanion.flatMap(new Function() { // from class: br.com.xpinc.login.tokenlegacy.visualization.data.datasource.XpOtpDataSourceImpl$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 115;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                SingleSource singleSourceToggleMessage = XpOtpDataSourceImpl.ToggleMessage(function1, obj);
                int i9 = IsEnabledMessageCompanion + 13;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                return singleSourceToggleMessage;
            }
        });
        Intrinsics.checkNotNull(singleFlatMap);
        return singleFlatMap;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 17;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = Messages_gKt + 99;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSource;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final SingleSource WakelockPlusApiCompanion(XpOtpDataSourceImpl xpOtpDataSourceImpl, XpOtpRequest xpOtpRequest, String str) throws EmptyOtpException {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xpOtpDataSourceImpl, "");
            Intrinsics.checkNotNullParameter(xpOtpRequest, "");
            Intrinsics.checkNotNullParameter(str, "");
            return IsEnabledMessageCompanion(xpOtpDataSourceImpl, str, xpOtpRequest.getDate());
        }
        Intrinsics.checkNotNullParameter(xpOtpDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(xpOtpRequest, "");
        Intrinsics.checkNotNullParameter(str, "");
        IsEnabledMessageCompanion(xpOtpDataSourceImpl, str, xpOtpRequest.getDate());
        throw null;
    }

    private static final SingleSource WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = WakelockPlusApiCompanion + 115;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return singleSource;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 39;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = Messages_gKt + 27;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    private static final SingleSource WakelockPlusApiCodec(final XpOtpDataSourceImpl xpOtpDataSourceImpl, final XpOtpRequest xpOtpRequest, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xpOtpDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(xpOtpRequest, "");
        Intrinsics.checkNotNullParameter(str, "");
        Single<String> singleIsEnabledMessageCompanion = xpOtpDataSourceImpl.IsEnabledMessageCompanion.IsEnabledMessageCompanion(str);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.visualization.data.datasource.XpOtpDataSourceImpl$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws EmptyOtpException {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 117;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    XpOtpDataSourceImpl.ColorUtilsCompanion(this.ColorUtils, xpOtpRequest, (String) obj);
                    throw null;
                }
                SingleSource singleSourceColorUtilsCompanion = XpOtpDataSourceImpl.ColorUtilsCompanion(this.ColorUtils, xpOtpRequest, (String) obj);
                int i4 = FlutterError + 13;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 38 / 0;
                }
                return singleSourceColorUtilsCompanion;
            }
        };
        SingleSource singleSourceFlatMap = singleIsEnabledMessageCompanion.flatMap(new Function() { // from class: br.com.xpinc.login.tokenlegacy.visualization.data.datasource.XpOtpDataSourceImpl$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 31;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    XpOtpDataSourceImpl.ColorUtilsCompanion(function1, obj);
                    throw null;
                }
                SingleSource singleSourceColorUtilsCompanion = XpOtpDataSourceImpl.ColorUtilsCompanion(function1, obj);
                int i4 = ColorUtilsCompanion + 73;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return singleSourceColorUtilsCompanion;
            }
        });
        int i2 = Messages_gKt + 101;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return singleSourceFlatMap;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleSource ArtificialStackFrames(XpOtpDataSourceImpl xpOtpDataSourceImpl, XpOtpRequest xpOtpRequest, String str) throws EmptyOtpException {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xpOtpDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(xpOtpRequest, "");
        Intrinsics.checkNotNullParameter(str, "");
        Single singleIsEnabledMessageCompanion = IsEnabledMessageCompanion(xpOtpDataSourceImpl, str, xpOtpRequest.getDate());
        int i4 = WakelockPlusApiCompanion + 51;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessageCompanion;
    }

    private static final SingleSource ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 89;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 67 / 0;
        }
        return singleSource;
    }

    private static final SingleSource Messages_gKt(final XpOtpDataSourceImpl xpOtpDataSourceImpl, final XpOtpRequest xpOtpRequest, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xpOtpDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(xpOtpRequest, "");
        Intrinsics.checkNotNullParameter(str, "");
        Single<String> singleIsEnabledMessageCompanion = xpOtpDataSourceImpl.IsEnabledMessageCompanion.IsEnabledMessageCompanion(str);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.visualization.data.datasource.XpOtpDataSourceImpl$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws EmptyOtpException {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 87;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                XpOtpDataSourceImpl xpOtpDataSourceImpl2 = this.ColorUtilsCompanion;
                if (i4 == 0) {
                    return XpOtpDataSourceImpl.ToggleMessageCompanion(xpOtpDataSourceImpl2, xpOtpRequest, (String) obj);
                }
                SingleSource singleSourceToggleMessageCompanion = XpOtpDataSourceImpl.ToggleMessageCompanion(xpOtpDataSourceImpl2, xpOtpRequest, (String) obj);
                int i5 = 84 / 0;
                return singleSourceToggleMessageCompanion;
            }
        };
        SingleSource singleSourceFlatMap = singleIsEnabledMessageCompanion.flatMap(new Function() { // from class: br.com.xpinc.login.tokenlegacy.visualization.data.datasource.XpOtpDataSourceImpl$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 67;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceWakelockPlusApiCompanion = XpOtpDataSourceImpl.WakelockPlusApiCompanion(function1, obj);
                if (i4 != 0) {
                    int i5 = 79 / 0;
                }
                return singleSourceWakelockPlusApiCompanion;
            }
        });
        int i2 = WakelockPlusApiCompanion + 45;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return singleSourceFlatMap;
    }

    private static final SingleSource WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = 63 / 0;
        return singleSource;
    }

    private static final SingleSource WakelockPlusApi(XpOtpDataSourceImpl xpOtpDataSourceImpl, XpOtpRequest xpOtpRequest, String str) throws EmptyOtpException {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xpOtpDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(xpOtpRequest, "");
        Intrinsics.checkNotNullParameter(str, "");
        Single<CustomerOtp> singleColorUtilsCompanion = xpOtpDataSourceImpl.ColorUtilsCompanion(str, xpOtpRequest.getDate(), false);
        int i4 = Messages_gKt + 59;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtilsCompanion;
    }

    private static /* synthetic */ Single IsEnabledMessageCompanion(XpOtpDataSourceImpl xpOtpDataSourceImpl, String str, Date date) throws EmptyOtpException {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Single<CustomerOtp> singleColorUtilsCompanion = xpOtpDataSourceImpl.ColorUtilsCompanion(str, date, true);
        int i4 = WakelockPlusApiCompanion + 17;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return singleColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final CustomerOtp IsEnabledMessageCompanion(XpOtpDataSourceImpl xpOtpDataSourceImpl, String str, Date date, boolean z) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xpOtpDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        CustomerOtp customerOtp = new CustomerOtp(ColorUtils(str, date, z), IsEnabledMessageCompanion(date));
        int i2 = WakelockPlusApiCompanion + 19;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return customerOtp;
    }

    private final Single<CustomerOtp> ColorUtilsCompanion(final String str, final Date date, final boolean z) throws EmptyOtpException {
        int i = 2 % 2;
        try {
            Single<CustomerOtp> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.login.tokenlegacy.visualization.data.datasource.XpOtpDataSourceImpl$$ExternalSyntheticLambda8
                private static int ColorUtilsCompanion = 0;
                private static int ToggleMessageCompanion = 1;

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    int i2 = 2 % 2;
                    int i3 = ToggleMessageCompanion + 97;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    CustomerOtp customerOtpColorUtilsCompanion = XpOtpDataSourceImpl.ColorUtilsCompanion(this.ColorUtils, str, date, z);
                    int i5 = ColorUtilsCompanion + 29;
                    ToggleMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return customerOtpColorUtilsCompanion;
                }
            });
            int i2 = Messages_gKt + 3;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return singleFromCallable;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Exception unused) {
            XpTokenLogger xpTokenLogger = XpTokenLogger.IsEnabledMessageCompanion;
            XpTokenLogger.IsEnabledMessage(XpTokenLogLevel.Debug.INSTANCE, "Throwing an EmptyOtpException");
            throw new EmptyOtpException();
        }
    }

    private static String ColorUtils(String str, Date date, boolean z) {
        String strColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        if (StringsKt.isBlank(str)) {
            int i4 = Messages_gKt + 79;
            int i5 = i4 % 128;
            WakelockPlusApiCompanion = i5;
            int i6 = i4 % 2;
            if (!z) {
                return "";
            }
            int i7 = i5 + 37;
            Messages_gKt = i7 % 128;
            if (i7 % 2 != 0) {
                return (String) ColorUtils(new Object[0], SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -87395163, 87395165, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        TOTPGenerator tOTPGenerator = new TOTPGenerator(str, ColorUtilsCompanion);
        return (date == null || (strColorUtilsCompanion = tOTPGenerator.ColorUtilsCompanion(new Date(date.getTime() / 1000))) == null) ? tOTPGenerator.ColorUtilsCompanion(new Date(System.currentTimeMillis() / 1000)) : strColorUtilsCompanion;
    }

    private static long IsEnabledMessageCompanion(Date date) {
        long jCurrentTimeMillis;
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        if (date != null) {
            int i5 = i3 + 91;
            Messages_gKt = i5 % 128;
            if (i5 % 2 == 0) {
                date.getTime();
                throw null;
            }
            jCurrentTimeMillis = date.getTime();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        long j = 30 - ((jCurrentTimeMillis / 1000) % 30);
        int i6 = Messages_gKt + 55;
        WakelockPlusApiCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return j;
        }
        throw null;
    }

    private static final SingleSource FlutterError(XpOtpDataSourceImpl xpOtpDataSourceImpl, String str, Date date, PersistedOtpData persistedOtpData) {
        Single singleJust;
        int i = 2 % 2;
        int i2 = Messages_gKt + 99;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xpOtpDataSourceImpl, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(persistedOtpData, "");
            boolean z = persistedOtpData instanceof ValidPersistedData;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(xpOtpDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(persistedOtpData, "");
        if (persistedOtpData instanceof ValidPersistedData) {
            ValidPersistedData validPersistedData = (ValidPersistedData) persistedOtpData;
            singleJust = Single.just(new CustomerOtp(validPersistedData.getOtp(), validPersistedData.getRemainingTime()));
            Intrinsics.checkNotNullExpressionValue(singleJust, "");
            int i3 = Messages_gKt + 63;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            singleJust = (Single) ColorUtils(new Object[]{xpOtpDataSourceImpl, str, date}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 87907287, -87907280, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
            int i5 = Messages_gKt + 55;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        Single single = singleJust;
        int i7 = Messages_gKt + 75;
        WakelockPlusApiCompanion = i7 % 128;
        int i8 = i7 % 2;
        return single;
    }

    private static final CustomerOtp IsEnabledMessageCompanion(String str, XpOtpDataSourceImpl xpOtpDataSourceImpl, Date date) throws EmptyOtpException {
        long jCurrentTimeMillis;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(xpOtpDataSourceImpl, "");
        String strColorUtilsCompanion = ColorUtilsCompanion(new TOTPGenerator(str, new TOTPConfig(6, 30L, "HmacSHA1")), date);
        if (date != null) {
            int i2 = WakelockPlusApiCompanion + 23;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            jCurrentTimeMillis = date.getTime();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        xpOtpDataSourceImpl.ColorUtils.IsEnabledMessage(str, strColorUtilsCompanion, jCurrentTimeMillis);
        CustomerOtp customerOtp = new CustomerOtp(strColorUtilsCompanion, 30L);
        if (date == null) {
            int i4 = Messages_gKt + 27;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            date = Calendar.getInstance(TimeZone.getTimeZone("UTC")).getTime();
        }
        XpTokenLogger xpTokenLogger = XpTokenLogger.IsEnabledMessageCompanion;
        XpTokenLogLevel.Debug debug = XpTokenLogLevel.Debug.INSTANCE;
        StringBuilder sb = new StringBuilder("Otp = ");
        sb.append(customerOtp);
        sb.append(". Generated at: ");
        sb.append(date);
        XpTokenLogger.IsEnabledMessage(debug, sb.toString());
        return customerOtp;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014 A[Catch: Exception -> 0x0031, TRY_LEAVE, TryCatch #0 {Exception -> 0x0031, blocks: (B:5:0x000e, B:7:0x0014), top: B:15:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String ColorUtilsCompanion(br.com.xp.library.onetimepassword.TOTPGenerator r3, java.util.Date r4) throws br.com.xpinc.login.tokenlegacy.visualization.domain.model.EmptyOtpException {
        /*
            r0 = 2
            int r1 = r0 % r0
            if (r4 == 0) goto L14
            int r1 = br.com.xpinc.login.tokenlegacy.visualization.data.datasource.XpOtpDataSourceImpl.Messages_gKt
            int r1 = r1 + 11
            int r2 = r1 % 128
            br.com.xpinc.login.tokenlegacy.visualization.data.datasource.XpOtpDataSourceImpl.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            java.lang.String r4 = r3.ColorUtilsCompanion(r4)     // Catch: java.lang.Exception -> L31
            if (r4 != 0) goto L27
        L14:
            r4 = 1
            r1 = 0
            java.lang.String r4 = br.com.xp.library.onetimepassword.TOTPGenerator.ColorUtilsCompanion$default(r3, r1, r4, r1)     // Catch: java.lang.Exception -> L31
            int r3 = br.com.xpinc.login.tokenlegacy.visualization.data.datasource.XpOtpDataSourceImpl.Messages_gKt
            int r3 = r3 + 63
            int r1 = r3 % 128
            br.com.xpinc.login.tokenlegacy.visualization.data.datasource.XpOtpDataSourceImpl.WakelockPlusApiCompanion = r1
            int r3 = r3 % r0
            if (r3 == 0) goto L27
            r3 = 5
            int r3 = r3 % r0
        L27:
            int r3 = br.com.xpinc.login.tokenlegacy.visualization.data.datasource.XpOtpDataSourceImpl.Messages_gKt
            int r3 = r3 + 5
            int r1 = r3 % 128
            br.com.xpinc.login.tokenlegacy.visualization.data.datasource.XpOtpDataSourceImpl.WakelockPlusApiCompanion = r1
            int r3 = r3 % r0
            return r4
        L31:
            br.com.xpinc.login.tokenlegacy.core.library.logger.XpTokenLogger r3 = br.com.xpinc.login.tokenlegacy.core.library.logger.XpTokenLogger.IsEnabledMessageCompanion
            br.com.xpinc.login.tokenlegacy.core.library.logger.XpTokenLogLevel$Debug r3 = br.com.xpinc.login.tokenlegacy.core.library.logger.XpTokenLogLevel.Debug.INSTANCE
            br.com.xpinc.login.tokenlegacy.core.library.logger.XpTokenLogLevel r3 = (br.com.xpinc.login.tokenlegacy.core.library.logger.XpTokenLogLevel) r3
            java.lang.String r4 = "Throwing an EmptyOtpException"
            br.com.xpinc.login.tokenlegacy.core.library.logger.XpTokenLogger.IsEnabledMessage(r3, r4)
            br.com.xpinc.login.tokenlegacy.visualization.domain.model.EmptyOtpException r3 = new br.com.xpinc.login.tokenlegacy.visualization.domain.model.EmptyOtpException
            r3.<init>()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.login.tokenlegacy.visualization.data.datasource.XpOtpDataSourceImpl.ColorUtilsCompanion(br.com.xp.library.onetimepassword.TOTPGenerator, java.util.Date):java.lang.String");
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/visualization/data/datasource/XpOtpDataSourceImpl$Companion;", "", "<init>", "()V", "Lbr/com/xp/library/onetimepassword/TOTPConfig;", "ColorUtilsCompanion", "Lbr/com/xp/library/onetimepassword/TOTPConfig;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ToggleMessageCompanion + 9;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) throws EmptyOtpException {
        XpOtpDataSourceImpl xpOtpDataSourceImpl = (XpOtpDataSourceImpl) objArr[0];
        XpOtpRequest xpOtpRequest = (XpOtpRequest) objArr[1];
        String str = (String) objArr[2];
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApiCompanion = WakelockPlusApiCompanion(xpOtpDataSourceImpl, xpOtpRequest, str);
        if (i3 != 0) {
            int i4 = 16 / 0;
        }
        return singleSourceWakelockPlusApiCompanion;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        XpOtpDataSourceImpl xpOtpDataSourceImpl = (XpOtpDataSourceImpl) objArr[0];
        XpOtpRequest xpOtpRequest = (XpOtpRequest) objArr[1];
        String str = (String) objArr[2];
        int i = 2 % 2;
        int i2 = Messages_gKt + 65;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApiCodec = WakelockPlusApiCodec(xpOtpDataSourceImpl, xpOtpRequest, str);
        int i4 = WakelockPlusApiCompanion + 47;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceWakelockPlusApiCodec;
    }

    private static final SingleSource WakelockPlusApiCodec(Function1 function1, Object obj) {
        return (SingleSource) ColorUtils(new Object[]{function1, obj}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1581040676, -1581040671, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }

    private static final SingleSource ToggleMessageCompanion(Function1 function1, Object obj) {
        return (SingleSource) ColorUtils(new Object[]{function1, obj}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 774136178, -774136177, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }

    private static final SingleSource ToggleMessage(XpOtpDataSourceImpl xpOtpDataSourceImpl, XpOtpRequest xpOtpRequest, String str) {
        return (SingleSource) ColorUtils(new Object[]{xpOtpDataSourceImpl, xpOtpRequest, str}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1526992394, 1526992397, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }

    private static String ColorUtils() {
        int iColorUtilsCompanion = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
        return (String) ColorUtils(new Object[0], SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -87395163, 87395165, iColorUtilsCompanion);
    }

    private static final SingleSource Messages_gKt(Function1 function1, Object obj) {
        return (SingleSource) ColorUtils(new Object[]{function1, obj}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 215201003, -215200999, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }

    private final Single<CustomerOtp> IsEnabledMessage(String str, Date date) {
        return (Single) ColorUtils(new Object[]{this, str, date}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 87907287, -87907280, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }

    public static /* synthetic */ SingleSource WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 33;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(function1, obj);
        int i4 = Messages_gKt + 93;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSourceWakelockPlusApiCompanioncodec2;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApi(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        SingleSource singleSourceWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i3 = Messages_gKt + 47;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceWakelockPlusApi;
    }

    public static /* synthetic */ SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 19;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return (SingleSource) ColorUtils(new Object[]{function1, obj}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 774136178, -774136177, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource ToggleMessageCompanion(XpOtpDataSourceImpl xpOtpDataSourceImpl, XpOtpRequest xpOtpRequest, String str) throws EmptyOtpException {
        int i = 2 % 2;
        int i2 = Messages_gKt + 73;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApi = WakelockPlusApi(xpOtpDataSourceImpl, xpOtpRequest, str);
        int i4 = Messages_gKt + 19;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceWakelockPlusApi;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(XpOtpDataSourceImpl xpOtpDataSourceImpl, String str, Date date, PersistedOtpData persistedOtpData) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(xpOtpDataSourceImpl, str, date, persistedOtpData);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleSource singleSourceFlutterError = FlutterError(xpOtpDataSourceImpl, str, date, persistedOtpData);
        int i3 = WakelockPlusApiCompanion + 79;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 45 / 0;
        }
        return singleSourceFlutterError;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSource = (SingleSource) ColorUtils(new Object[]{function1, obj}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1581040676, -1581040671, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
        int i4 = WakelockPlusApiCompanion + 55;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(XpOtpDataSourceImpl xpOtpDataSourceImpl, XpOtpRequest xpOtpRequest, String str) throws EmptyOtpException {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return ArtificialStackFrames(xpOtpDataSourceImpl, xpOtpRequest, str);
        }
        ArtificialStackFrames(xpOtpDataSourceImpl, xpOtpRequest, str);
        throw null;
    }

    public static /* synthetic */ CustomerOtp IsEnabledMessage(String str, XpOtpDataSourceImpl xpOtpDataSourceImpl, Date date) throws EmptyOtpException {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(str, xpOtpDataSourceImpl, date);
            throw null;
        }
        CustomerOtp customerOtpIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, xpOtpDataSourceImpl, date);
        int i3 = WakelockPlusApiCompanion + 99;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 88 / 0;
        }
        return customerOtpIsEnabledMessageCompanion;
    }

    public static /* synthetic */ CustomerOtp ColorUtilsCompanion(XpOtpDataSourceImpl xpOtpDataSourceImpl, String str, Date date, boolean z) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        CustomerOtp customerOtpIsEnabledMessageCompanion = IsEnabledMessageCompanion(xpOtpDataSourceImpl, str, date, z);
        int i4 = Messages_gKt + 117;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return customerOtpIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        SingleSource singleSourceWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
        int i3 = WakelockPlusApiCompanion + 79;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return ArtificialStackFrames(function1, obj);
        }
        ArtificialStackFrames(function1, obj);
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        SingleSource singleSource = (SingleSource) ColorUtils(new Object[]{function1, obj}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 215201003, -215200999, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
        int i3 = WakelockPlusApiCompanion + 117;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return singleSource;
    }

    public static /* synthetic */ SingleSource ColorUtils(XpOtpDataSourceImpl xpOtpDataSourceImpl, XpOtpRequest xpOtpRequest, String str) {
        return (SingleSource) ColorUtils(new Object[]{xpOtpDataSourceImpl, xpOtpRequest, str}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1465512449, -1465512443, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(XpOtpDataSourceImpl xpOtpDataSourceImpl, XpOtpRequest xpOtpRequest, String str) {
        return (SingleSource) ColorUtils(new Object[]{xpOtpDataSourceImpl, xpOtpRequest, str}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1006340014, 1006340014, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(XpOtpDataSourceImpl xpOtpDataSourceImpl, XpOtpRequest xpOtpRequest, String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 107;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (SingleSource) ColorUtils(new Object[]{xpOtpDataSourceImpl, xpOtpRequest, str}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1526992394, 1526992397, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource FlutterError(XpOtpDataSourceImpl xpOtpDataSourceImpl, XpOtpRequest xpOtpRequest, String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 77;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceMessages_gKt = Messages_gKt(xpOtpDataSourceImpl, xpOtpRequest, str);
        if (i3 != 0) {
            int i4 = 95 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 73;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return singleSourceMessages_gKt;
    }
}
