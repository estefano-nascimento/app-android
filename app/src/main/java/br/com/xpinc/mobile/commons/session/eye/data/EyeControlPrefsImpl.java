package br.com.xpinc.mobile.commons.session.eye.data;

import android.content.SharedPreferences;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0011\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B-\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0004\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R$\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00078W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0016\"\u0004\b\u0010\u0010\u0017"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/eye/data/EyeControlPrefsImpl;", "Lbr/com/xpinc/mobile/commons/session/eye/data/EyeControlPrefs;", "Landroid/content/SharedPreferences;", "p0", "<init>", "(Landroid/content/SharedPreferences;)V", "Lio/reactivex/subjects/BehaviorSubject;", "", "p1", "", "Lbr/com/xpinc/mobile/commons/session/eye/data/EyeChangeListener;", "p2", "(Landroid/content/SharedPreferences;Lio/reactivex/subjects/BehaviorSubject;Ljava/util/List;)V", "Lio/reactivex/Observable;", "ColorUtils", "()Lio/reactivex/Observable;", "ColorUtilsCompanion", "Landroid/content/SharedPreferences;", "FlutterError", "Lio/reactivex/subjects/BehaviorSubject;", "Ljava/util/List;", "IsEnabledMessageCompanion", "()Z", "(Z)V", "IsEnabledMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EyeControlPrefsImpl implements EyeControlPrefs {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public List<EyeChangeListener> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public SharedPreferences ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public BehaviorSubject<Boolean> ColorUtilsCompanion;

    /* JADX WARN: Illegal instructions before constructor call */
    @Inject
    public EyeControlPrefsImpl(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        BehaviorSubject behaviorSubjectFlutterError = BehaviorSubject.FlutterError();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectFlutterError, "");
        this(sharedPreferences, behaviorSubjectFlutterError, new ArrayList());
    }

    private EyeControlPrefsImpl(SharedPreferences sharedPreferences, BehaviorSubject<Boolean> behaviorSubject, List<EyeChangeListener> list) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        Intrinsics.checkNotNullParameter(behaviorSubject, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.ColorUtils = sharedPreferences;
        this.ColorUtilsCompanion = behaviorSubject;
        this.IsEnabledMessageCompanion = list;
    }

    @Override // br.com.xpinc.mobile.commons.session.eye.data.EyeControlPrefs
    public final boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.ColorUtils.getBoolean("eye_value_prefs", false);
        int i4 = ToggleMessage + 65;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.session.eye.data.EyeControlPrefs
    public final void ColorUtilsCompanion(boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 53;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.edit().putBoolean("eye_value_prefs", z).apply();
            this.IsEnabledMessageCompanion.iterator();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.ColorUtils.edit().putBoolean("eye_value_prefs", z).apply();
        for (EyeChangeListener eyeChangeListener : this.IsEnabledMessageCompanion) {
        }
        this.ColorUtilsCompanion.onNext(Boolean.valueOf(z));
        int i3 = ToggleMessage + 31;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.session.eye.data.EyeControlPrefs
    public final Observable<Boolean> ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 19;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullExpressionValue(this.ColorUtilsCompanion.distinctUntilChanged(), "");
            throw null;
        }
        Observable<Boolean> observableDistinctUntilChanged = this.ColorUtilsCompanion.distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(observableDistinctUntilChanged, "");
        return observableDistinctUntilChanged;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/eye/data/EyeControlPrefsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
