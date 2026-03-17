package br.com.xpinc.login.tokenlegacy.storage.data;

import android.content.SharedPreferences;
import br.com.xpinc.login.tokenlegacy.storage.domain.XpDeviceRepository;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.functions.Action;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000e"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/storage/data/XpDeviceRepositoryImpl;", "Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpDeviceRepository;", "Landroid/content/SharedPreferences;", "p0", "<init>", "(Landroid/content/SharedPreferences;)V", "", "p1", "Lio/reactivex/Completable;", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Completable;", "Lio/reactivex/Single;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "Landroid/content/SharedPreferences;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XpDeviceRepositoryImpl implements XpDeviceRepository {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SharedPreferences ColorUtilsCompanion;

    public XpDeviceRepositoryImpl(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        this.ColorUtilsCompanion = sharedPreferences;
    }

    @Override // br.com.xpinc.login.tokenlegacy.storage.domain.XpDeviceRepository
    public final Completable ColorUtils(final String p0, final String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Completable completableFromAction = Completable.fromAction(new Action() { // from class: br.com.xpinc.login.tokenlegacy.storage.data.XpDeviceRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 73;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    XpDeviceRepositoryImpl.IsEnabledMessage(this.ColorUtilsCompanion, p0, p1);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                XpDeviceRepositoryImpl.IsEnabledMessage(this.ColorUtilsCompanion, p0, p1);
                int i4 = ColorUtils + 9;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFromAction, "");
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return completableFromAction;
        }
        throw null;
    }

    private static final String ColorUtils(XpDeviceRepositoryImpl xpDeviceRepositoryImpl, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xpDeviceRepositoryImpl, "");
            Intrinsics.checkNotNullParameter(str, "");
            xpDeviceRepositoryImpl.ColorUtilsCompanion.getString(str, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(xpDeviceRepositoryImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        String string = xpDeviceRepositoryImpl.ColorUtilsCompanion.getString(str, "");
        int i3 = ColorUtilsCompanion + 91;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 69 / 0;
        }
        return string;
    }

    @Override // br.com.xpinc.login.tokenlegacy.storage.domain.XpDeviceRepository
    public final Single<String> ColorUtilsCompanion(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<String> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.login.tokenlegacy.storage.data.XpDeviceRepositoryImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 49;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                XpDeviceRepositoryImpl xpDeviceRepositoryImpl = this.IsEnabledMessage;
                if (i4 != 0) {
                    return XpDeviceRepositoryImpl.ColorUtilsCompanion(xpDeviceRepositoryImpl, p0);
                }
                XpDeviceRepositoryImpl.ColorUtilsCompanion(xpDeviceRepositoryImpl, p0);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return singleFromCallable;
        }
        throw null;
    }

    private static final void ColorUtilsCompanion(XpDeviceRepositoryImpl xpDeviceRepositoryImpl, String str, String str2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xpDeviceRepositoryImpl, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            SharedPreferences.Editor editorEdit = xpDeviceRepositoryImpl.ColorUtilsCompanion.edit();
            Intrinsics.checkNotNullExpressionValue(editorEdit, "");
            editorEdit.putString(str, str2);
            editorEdit.apply();
            int i3 = 31 / 0;
        } else {
            Intrinsics.checkNotNullParameter(xpDeviceRepositoryImpl, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            SharedPreferences.Editor editorEdit2 = xpDeviceRepositoryImpl.ColorUtilsCompanion.edit();
            Intrinsics.checkNotNullExpressionValue(editorEdit2, "");
            editorEdit2.putString(str, str2);
            editorEdit2.apply();
        }
        int i4 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ String ColorUtilsCompanion(XpDeviceRepositoryImpl xpDeviceRepositoryImpl, String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(xpDeviceRepositoryImpl, str);
        }
        ColorUtils(xpDeviceRepositoryImpl, str);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(XpDeviceRepositoryImpl xpDeviceRepositoryImpl, String str, String str2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(xpDeviceRepositoryImpl, str, str2);
        if (i3 != 0) {
            int i4 = 57 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }
}
