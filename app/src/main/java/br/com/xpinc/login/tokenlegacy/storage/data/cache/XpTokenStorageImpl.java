package br.com.xpinc.login.tokenlegacy.storage.data.cache;

import android.content.SharedPreferences;
import io.flutter.plugins.pathprovider.Messages$PathProviderApi$$ExternalSyntheticLambda6;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.functions.Action;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000f"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/storage/data/cache/XpTokenStorageImpl;", "Lbr/com/xpinc/login/tokenlegacy/storage/data/cache/XpTokenStorage;", "Landroid/content/SharedPreferences;", "p0", "<init>", "(Landroid/content/SharedPreferences;)V", "", "p1", "Lio/reactivex/Completable;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Completable;", "Lio/reactivex/Single;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "(Ljava/lang/String;)Lio/reactivex/Completable;", "Landroid/content/SharedPreferences;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XpTokenStorageImpl implements XpTokenStorage {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SharedPreferences IsEnabledMessage;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i2;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = ~(i7 | i);
        int i11 = ~i5;
        int i12 = (~(i8 | i11 | i2)) | i10;
        int i13 = (~(i | i11)) | (~(i7 | i11));
        int i14 = i2 + i5 + i6 + (1941422536 * i4) + ((-555707305) * i3);
        int i15 = i14 * i14;
        int i16 = (i2 * (-2131549542)) + 177471488 + ((-2131549542) * i5) + (i9 * (-207299225)) + (i12 * (-207299225)) + ((-207299225) * i13) + (1956118528 * i6) + ((-1363148800) * i4) + (2141716480 * i3) + ((-573308928) * i15);
        int i17 = ((i2 * 487360618) - 1291405921) + (i5 * 487360618) + (i9 * 543) + (i12 * 543) + (i13 * 543) + (i6 * 487361161) + (i4 * (-1188264952)) + (i3 * 624576655) + (i15 * (-25952256));
        return i16 + ((i17 * i17) * 74186752) != 1 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
    }

    public XpTokenStorageImpl(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        this.IsEnabledMessage = sharedPreferences;
    }

    @Override // br.com.xpinc.login.tokenlegacy.storage.data.cache.XpTokenStorage
    public final Completable FlutterError(final String p0, final String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Completable completableFromAction = Completable.fromAction(new Action() { // from class: br.com.xpinc.login.tokenlegacy.storage.data.cache.XpTokenStorageImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 107;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = {this.FlutterError, p0, p1};
                    XpTokenStorageImpl.FlutterError(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 1858319378, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), -1858319378, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), objArr);
                    throw null;
                }
                Object[] objArr2 = {this.FlutterError, p0, p1};
                XpTokenStorageImpl.FlutterError(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 1858319378, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), -1858319378, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), objArr2);
                int i4 = ColorUtils + 81;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFromAction, "");
        int i2 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return completableFromAction;
    }

    private static final void FlutterError(XpTokenStorageImpl xpTokenStorageImpl, String str, String str2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xpTokenStorageImpl, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            SharedPreferences.Editor editorEdit = xpTokenStorageImpl.IsEnabledMessage.edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(xpTokenStorageImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        SharedPreferences.Editor editorEdit2 = xpTokenStorageImpl.IsEnabledMessage.edit();
        editorEdit2.putString(str, str2);
        editorEdit2.apply();
        int i3 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 28 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final XpTokenStorageImpl xpTokenStorageImpl = (XpTokenStorageImpl) objArr[0];
        final String str = (String) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.login.tokenlegacy.storage.data.cache.XpTokenStorageImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                String strFlutterError;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 23;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    strFlutterError = XpTokenStorageImpl.FlutterError(this.IsEnabledMessage, str);
                    int i4 = 26 / 0;
                } else {
                    strFlutterError = XpTokenStorageImpl.FlutterError(this.IsEnabledMessage, str);
                }
                int i5 = ColorUtils + 121;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return strFlutterError;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i2 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return singleFromCallable;
        }
        throw null;
    }

    private static final String ToggleMessage(XpTokenStorageImpl xpTokenStorageImpl, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xpTokenStorageImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        String string = xpTokenStorageImpl.IsEnabledMessage.getString(str, "");
        int i4 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.login.tokenlegacy.storage.data.cache.XpTokenStorage
    public final Completable FlutterError(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Completable completableFromAction = Completable.fromAction(new Action() { // from class: br.com.xpinc.login.tokenlegacy.storage.data.cache.XpTokenStorageImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 123;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                XpTokenStorageImpl xpTokenStorageImpl = this.IsEnabledMessage;
                if (i4 == 0) {
                    XpTokenStorageImpl.ColorUtils(xpTokenStorageImpl, p0);
                    return;
                }
                XpTokenStorageImpl.ColorUtils(xpTokenStorageImpl, p0);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFromAction, "");
        int i2 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return completableFromAction;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessageCompanion(XpTokenStorageImpl xpTokenStorageImpl, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xpTokenStorageImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        SharedPreferences.Editor editorEdit = xpTokenStorageImpl.IsEnabledMessage.edit();
        editorEdit.remove(str);
        editorEdit.apply();
        int i4 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Boolean IsEnabledMessage(XpTokenStorageImpl xpTokenStorageImpl, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xpTokenStorageImpl, "");
            Intrinsics.checkNotNullParameter(str, "");
            return Boolean.valueOf(xpTokenStorageImpl.IsEnabledMessage.contains(str));
        }
        Intrinsics.checkNotNullParameter(xpTokenStorageImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Boolean.valueOf(xpTokenStorageImpl.IsEnabledMessage.contains(str));
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        XpTokenStorageImpl xpTokenStorageImpl = (XpTokenStorageImpl) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(xpTokenStorageImpl, str, str2);
        if (i3 != 0) {
            return null;
        }
        int i4 = 87 / 0;
        return null;
    }

    @Override // br.com.xpinc.login.tokenlegacy.storage.data.cache.XpTokenStorage
    public final Single<String> IsEnabledMessageCompanion(String p0) {
        Object[] objArr = {this, p0};
        return (Single) FlutterError(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 1430759558, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), -1430759557, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), objArr);
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(XpTokenStorageImpl xpTokenStorageImpl, String str, String str2) {
        int iIsEnabledMessageCompanion = Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion();
        FlutterError(iIsEnabledMessageCompanion, 1858319378, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), -1858319378, iIsEnabledMessageCompanion2, new Object[]{xpTokenStorageImpl, str, str2});
    }

    public static /* synthetic */ void ColorUtils(XpTokenStorageImpl xpTokenStorageImpl, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(xpTokenStorageImpl, str);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(XpTokenStorageImpl xpTokenStorageImpl, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessage = IsEnabledMessage(xpTokenStorageImpl, str);
        int i4 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return boolIsEnabledMessage;
    }

    public static /* synthetic */ String FlutterError(XpTokenStorageImpl xpTokenStorageImpl, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strToggleMessage = ToggleMessage(xpTokenStorageImpl, str);
        if (i3 == 0) {
            int i4 = 87 / 0;
        }
        int i5 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return strToggleMessage;
    }
}
