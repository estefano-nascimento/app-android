package br.com.xpinc.financecomponenents.patterns;

import br.com.xpinc.mobile.commons.session.eye.data.EyeControlPrefs;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.functions.Action;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/financecomponenents/patterns/EyeToggleCommand;", "Lbr/com/xpinc/financecomponenents/patterns/IEyeToggleCommand;", "Lbr/com/xpinc/mobile/commons/session/eye/data/EyeControlPrefs;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/session/eye/data/EyeControlPrefs;)V", "", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "(Z)Lio/reactivex/Completable;", "Lio/reactivex/Observable;", "WakelockPlusApiCompanion", "()Lio/reactivex/Observable;", "FlutterError", "Lbr/com/xpinc/mobile/commons/session/eye/data/EyeControlPrefs;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EyeToggleCommand implements IEyeToggleCommand {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final EyeControlPrefs FlutterError;

    @Inject
    public EyeToggleCommand(EyeControlPrefs eyeControlPrefs) {
        Intrinsics.checkNotNullParameter(eyeControlPrefs, "");
        this.FlutterError = eyeControlPrefs;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IEyeToggleCommand
    public final Completable IsEnabledMessageCompanion(final boolean p0) {
        int i = 2 % 2;
        Completable completableFromAction = Completable.fromAction(new Action() { // from class: br.com.xpinc.financecomponenents.patterns.EyeToggleCommand$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 113;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                EyeToggleCommand.ColorUtils(this.ColorUtilsCompanion, p0);
                int i5 = IsEnabledMessage + 13;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 47 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFromAction, "");
        int i2 = ColorUtilsCompanion + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 52 / 0;
        }
        return completableFromAction;
    }

    private static final void IsEnabledMessageCompanion(EyeToggleCommand eyeToggleCommand, boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(eyeToggleCommand, "");
        eyeToggleCommand.FlutterError.ColorUtilsCompanion(z);
        int i4 = ColorUtils + 73;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IEyeToggleCommand
    public final Observable<Boolean> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Observable<Boolean> observableColorUtils = this.FlutterError.ColorUtils();
        int i4 = ColorUtilsCompanion + 57;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return observableColorUtils;
    }

    public static /* synthetic */ void ColorUtils(EyeToggleCommand eyeToggleCommand, boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        IsEnabledMessageCompanion(eyeToggleCommand, z);
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 25;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }
}
