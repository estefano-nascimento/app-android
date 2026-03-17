package br.com.xpinc.login.tokenlegacy.storage.domain;

import br.com.xpinc.login.tokenlegacy.core.library.logger.XpTokenLogLevel;
import br.com.xpinc.login.tokenlegacy.core.library.logger.XpTokenLogger;
import br.com.xpinc.login.tokenlegacy.storage.data.model.StoreAccountDevice;
import br.com.xpinc.login.tokenlegacy.storage.domain.strategy.RemoveDinamoSeed;
import io.ktor.client.request.BuildersKt$post$$inlined$request$5;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpTokenStorageInteractorImpl;", "Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpTokenStorageInteractor;", "Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpTokenStorageRepository;", "p0", "Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpDeviceRepository;", "p1", "<init>", "(Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpTokenStorageRepository;Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpDeviceRepository;)V", "Lbr/com/xpinc/login/tokenlegacy/storage/data/model/StoreAccountDevice;", "Lio/reactivex/Completable;", "ColorUtilsCompanion", "(Lbr/com/xpinc/login/tokenlegacy/storage/data/model/StoreAccountDevice;)Lio/reactivex/Completable;", "", "FlutterError", "(Ljava/lang/String;)Lio/reactivex/Completable;", "ColorUtils", "Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpTokenStorageRepository;", "IsEnabledMessage", "IsEnabledMessageCompanion", "Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpDeviceRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XpTokenStorageInteractorImpl implements XpTokenStorageInteractor {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final XpTokenStorageRepository IsEnabledMessage;
    private final XpDeviceRepository IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i4;
        int i8 = (~(i7 | i2)) | i5;
        int i9 = ~i2;
        int i10 = i7 | i5;
        int i11 = (~(i4 | i9 | i5)) | (~(i10 | i2));
        int i12 = (~i10) | (~(i9 | (~i5)));
        int i13 = i5 + i2 + i + (1353909401 * i6) + ((-1351514252) * i3);
        int i14 = i13 * i13;
        int i15 = (1883508457 * i5) + 799145984 + ((-1483212659) * i2) + (2050486552 * i8) + (i11 * 1122240372) + (1122240372 * i12) + ((-360972288) * i) + (337379328 * i6) + ((-1540358144) * i3) + (669122560 * i14);
        int i16 = ((i5 * 521834465) - 1171472169) + (i2 * 521833829) + (i8 * (-424)) + (i11 * 212) + (i12 * 212) + (i * 521834041) + (i6 * 1123214353) + (i3 * (-684621612)) + (i14 * 1028784128);
        if (i15 + (i16 * i16 * 1635647488) != 1) {
            return IsEnabledMessage(objArr);
        }
        String str = (String) objArr[0];
        XpTokenStorageInteractorImpl xpTokenStorageInteractorImpl = (XpTokenStorageInteractorImpl) objArr[1];
        String str2 = (String) objArr[2];
        int i17 = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(xpTokenStorageInteractorImpl, "");
        Intrinsics.checkNotNullParameter(str2, "");
        XpTokenLogger xpTokenLogger = XpTokenLogger.IsEnabledMessageCompanion;
        XpTokenLogLevel.Debug debug = XpTokenLogLevel.Debug.INSTANCE;
        StringBuilder sb = new StringBuilder("Recuperado deviceId {");
        sb.append(str2);
        sb.append("} da conta {");
        sb.append(str);
        sb.append("}");
        XpTokenLogger.IsEnabledMessage(debug, sb.toString());
        Completable completableIsEnabledMessage = xpTokenStorageInteractorImpl.IsEnabledMessage.IsEnabledMessage(new RemoveDinamoSeed(str2));
        int i18 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i18 % 128;
        int i19 = i18 % 2;
        return completableIsEnabledMessage;
    }

    public XpTokenStorageInteractorImpl(XpTokenStorageRepository xpTokenStorageRepository, XpDeviceRepository xpDeviceRepository) {
        Intrinsics.checkNotNullParameter(xpTokenStorageRepository, "");
        Intrinsics.checkNotNullParameter(xpDeviceRepository, "");
        this.IsEnabledMessage = xpTokenStorageRepository;
        this.IsEnabledMessageCompanion = xpDeviceRepository;
    }

    @Override // br.com.xpinc.login.tokenlegacy.storage.domain.XpTokenStorageInteractor
    public final Completable ColorUtilsCompanion(StoreAccountDevice p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        XpTokenLogger xpTokenLogger = XpTokenLogger.IsEnabledMessageCompanion;
        XpTokenLogLevel.Debug debug = XpTokenLogLevel.Debug.INSTANCE;
        StringBuilder sb = new StringBuilder("Salvando account device ");
        sb.append(p0);
        XpTokenLogger.IsEnabledMessage(debug, sb.toString());
        Completable completableAndThen = this.IsEnabledMessageCompanion.ColorUtils(p0.getAccountId(), p0.getDeviceId()).andThen(this.IsEnabledMessage.IsEnabledMessageCompanion(p0));
        Intrinsics.checkNotNullExpressionValue(completableAndThen, "");
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return completableAndThen;
    }

    private static final CompletableSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CompletableSource completableSource = (CompletableSource) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 72 / 0;
        }
        return completableSource;
    }

    @Override // br.com.xpinc.login.tokenlegacy.storage.domain.XpTokenStorageInteractor
    public final Completable FlutterError(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        XpTokenLogger xpTokenLogger = XpTokenLogger.IsEnabledMessageCompanion;
        XpTokenLogLevel.Debug debug = XpTokenLogLevel.Debug.INSTANCE;
        StringBuilder sb = new StringBuilder("Removendo device seed da conta ");
        sb.append(p0);
        XpTokenLogger.IsEnabledMessage(debug, sb.toString());
        Single<String> singleColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.storage.domain.XpTokenStorageInteractorImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                CompletableSource completableSourceColorUtils;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 101;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    completableSourceColorUtils = XpTokenStorageInteractorImpl.ColorUtils(p0, this, (String) obj);
                    int i4 = 36 / 0;
                } else {
                    completableSourceColorUtils = XpTokenStorageInteractorImpl.ColorUtils(p0, this, (String) obj);
                }
                int i5 = ColorUtils + 19;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return completableSourceColorUtils;
                }
                throw null;
            }
        };
        Completable completableFlatMapCompletable = singleColorUtilsCompanion.flatMapCompletable(new Function() { // from class: br.com.xpinc.login.tokenlegacy.storage.domain.XpTokenStorageInteractorImpl$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                CompletableSource completableSourceIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 61;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    completableSourceIsEnabledMessageCompanion = XpTokenStorageInteractorImpl.IsEnabledMessageCompanion(function1, obj);
                    int i4 = 17 / 0;
                } else {
                    completableSourceIsEnabledMessageCompanion = XpTokenStorageInteractorImpl.IsEnabledMessageCompanion(function1, obj);
                }
                int i5 = IsEnabledMessage + 45;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 25 / 0;
                }
                return completableSourceIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "");
        int i2 = ColorUtilsCompanion + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 44 / 0;
        }
        return completableFlatMapCompletable;
    }

    private static final Boolean ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Boolean) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i3 = 28 / 0;
        return bool;
    }

    private static final Boolean IsEnabledMessage(Boolean bool) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bool, "");
        XpTokenLogger xpTokenLogger = XpTokenLogger.IsEnabledMessageCompanion;
        XpTokenLogLevel.Debug debug = XpTokenLogLevel.Debug.INSTANCE;
        StringBuilder sb = new StringBuilder("O registro do device seed é ");
        sb.append(bool);
        XpTokenLogger.IsEnabledMessage(debug, sb.toString());
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return bool;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Boolean bool = (Boolean) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessage = IsEnabledMessage(bool);
        int i4 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return boolIsEnabledMessage;
    }

    private static final CompletableSource IsEnabledMessageCompanion(String str, XpTokenStorageInteractorImpl xpTokenStorageInteractorImpl, String str2) {
        Object[] objArr = {str, xpTokenStorageInteractorImpl, str2};
        return (CompletableSource) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), -1387181932, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), objArr, 1387181933, BuildersKt$post$$inlined$request$5.FlutterError());
    }

    public static /* synthetic */ CompletableSource ColorUtils(String str, XpTokenStorageInteractorImpl xpTokenStorageInteractorImpl, String str2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[3];
        if (i2 % 2 != 0) {
            objArr[0] = str;
            objArr[1] = xpTokenStorageInteractorImpl;
            objArr[2] = str2;
            int iFlutterError = BuildersKt$post$$inlined$request$5.FlutterError();
            obj.hashCode();
            throw null;
        }
        objArr[0] = str;
        objArr[1] = xpTokenStorageInteractorImpl;
        objArr[2] = str2;
        int iFlutterError2 = BuildersKt$post$$inlined$request$5.FlutterError();
        CompletableSource completableSource = (CompletableSource) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), -1387181932, BuildersKt$post$$inlined$request$5.FlutterError(), iFlutterError2, objArr, 1387181933, BuildersKt$post$$inlined$request$5.FlutterError());
        int i3 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return completableSource;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Boolean IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtils = ColorUtils(function1, obj);
        int i4 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 97 / 0;
        }
        return boolColorUtils;
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(Boolean bool) {
        Object[] objArr = {bool};
        return (Boolean) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), -1623336194, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), objArr, 1623336194, BuildersKt$post$$inlined$request$5.FlutterError());
    }

    public static /* synthetic */ CompletableSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceFlutterError = FlutterError(function1, obj);
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return completableSourceFlutterError;
        }
        throw null;
    }
}
