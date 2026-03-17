package br.com.xpinc.stock.analysis.watchlist.rename.presentation;

import androidx.view.MutableLiveData;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.analysis.watchlist.rename.data.RenameWatchlistRepository;
import br.com.xpinc.stock.analysis.watchlist.rename.domain.RenameWatchlistAnalytics;
import br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameButtonState;
import br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistViewModelState;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.exchange.domain.model.Watchlist;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B5\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0019R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0014\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001cR\u0014\u0010\u0016\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0007¢\u0006\f\n\u0004\b\u0016\u0010\u001f\u001a\u0004\b\u0013\u0010 R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\"0\u001d8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001f\u001a\u0004\b\u0015\u0010 R \u0010%\u001a\b\u0012\u0004\u0012\u00020#0\u001d8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b\u0016\u0010 R\"\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00100\u001d8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b\u0014\u0010 R\"\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u001d8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b(\u0010\u001f\u001a\u0004\b\u0011\u0010 R\u0016\u0010&\u001a\u00020\u00108\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b!\u0010)R\u0016\u0010*\u001a\u00020\u00108\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b%\u0010)R\u0014\u0010-\u001a\u00020+8\u0002X\u0083D¢\u0006\u0006\n\u0004\b'\u0010,"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/rename/presentation/RenameWatchlistViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/stock/analysis/watchlist/rename/data/RenameWatchlistRepository;", "p0", "Lbr/com/xpinc/stock/analysis/watchlist/rename/domain/RenameWatchlistAnalytics;", "p1", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p2", "Lio/reactivex/Scheduler;", "p3", "p4", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlist/rename/data/RenameWatchlistRepository;Lbr/com/xpinc/stock/analysis/watchlist/rename/domain/RenameWatchlistAnalytics;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "onCreate", "()V", "", "FlutterError", "(Ljava/lang/String;)V", "ColorUtilsCompanion", "ColorUtils", "IsEnabledMessageCompanion", "IsEnabledMessage", "ToggleMessageCompanion", "Lbr/com/xpinc/stock/analysis/watchlist/rename/data/RenameWatchlistRepository;", "Lbr/com/xpinc/stock/analysis/watchlist/rename/domain/RenameWatchlistAnalytics;", "Messages_gKt", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "Lio/reactivex/Scheduler;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/analysis/watchlist/rename/presentation/RenameButtonState;", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "WakelockPlusApiCompanion", "", "Lbr/com/xpinc/stock/analysis/watchlist/rename/presentation/RenameWatchlistViewModelState;", "WakelockPlusApiCodec", "ToggleMessage", "WakelockPlusApiCompanioncodec2", "WakelockPlusApi", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Ljava/lang/String;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "", "I", "ArtificialStackFrames"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RenameWatchlistViewModel extends BaseViewModel {
    private static int ArtificialStackFrames = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final RenameWatchlistAnalytics FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableLiveData<RenameButtonState> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final CrashReporter IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private String WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final RenameWatchlistRepository ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final int ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final MutableLiveData<RenameWatchlistViewModelState> ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private String WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private MutableLiveData<String> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private MutableLiveData<String> WakelockPlusApi;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i6;
        int i8 = ~i5;
        int i9 = (~(i7 | i8)) | (~(i7 | i)) | (~(i8 | i));
        int i10 = ~i;
        int i11 = (~(i10 | i6)) | (~(i8 | i6));
        int i12 = ~(i8 | i7 | i10);
        int i13 = i + i6 + i2 + ((-2109949842) * i3) + (2078889904 * i4);
        int i14 = i13 * i13;
        int i15 = ((-1963971821) * i) + 932184064 + (61854959 * i6) + (1134570258 * i9) + (i11 * (-1134570258)) + ((-1134570258) * i12) + (1196425216 * i2) + (610271232 * i3) + (922746880 * i4) + (671350784 * i14);
        int i16 = (i * (-573803825)) + 196542130 + (i6 * (-573802789)) + (i9 * AppToAppConstants.ERROR_AUTH_CODE_EXPIRED) + (i11 * 518) + (i12 * 518) + (i2 * (-573803307)) + (i3 * (-843101306)) + (i4 * (-1524517520)) + (i14 * 458489856);
        int i17 = i15 + (i16 * i16 * 64749568);
        return i17 != 1 ? i17 != 2 ? i17 != 3 ? ColorUtilsCompanion(objArr) : FlutterError(objArr) : IsEnabledMessage(objArr) : ColorUtils(objArr);
    }

    @Inject
    public RenameWatchlistViewModel(RenameWatchlistRepository renameWatchlistRepository, RenameWatchlistAnalytics renameWatchlistAnalytics, CrashReporter crashReporter, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(renameWatchlistRepository, "");
        Intrinsics.checkNotNullParameter(renameWatchlistAnalytics, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.ColorUtilsCompanion = renameWatchlistRepository;
        this.FlutterError = renameWatchlistAnalytics;
        this.IsEnabledMessageCompanion = crashReporter;
        this.ColorUtils = scheduler;
        this.IsEnabledMessage = scheduler2;
        this.WakelockPlusApiCompanion = new MutableLiveData<>();
        this.Messages_gKt = new MutableLiveData<>();
        this.ToggleMessage = new MutableLiveData<>();
        this.WakelockPlusApi = new MutableLiveData<>();
        this.ToggleMessageCompanion = new MutableLiveData<>();
        this.WakelockPlusApiCompanioncodec2 = "";
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = "";
        this.ArtificialStackFrames = 3;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            this.Messages_gKt.setValue(Boolean.FALSE);
            this.FlutterError.ColorUtils();
            throw null;
        }
        this.Messages_gKt.setValue(Boolean.FALSE);
        this.FlutterError.ColorUtils();
        int i3 = ArtificialStackFrames + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<String> mutableLiveData = this.WakelockPlusApi;
        if (p0 == null) {
            int i5 = i2 + 23;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
            p0 = "";
        }
        mutableLiveData.setValue(p0);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024 A[PHI: r1
      0x0024: PHI (r1v3 androidx.lifecycle.MutableLiveData<java.lang.String>) = 
      (r1v2 androidx.lifecycle.MutableLiveData<java.lang.String>)
      (r1v5 androidx.lifecycle.MutableLiveData<java.lang.String>)
     binds: [B:8:0x0022, B:5:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtils(java.lang.Object[] r7) {
        /*
            r0 = 0
            r1 = r7[r0]
            br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistViewModel r1 = (br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistViewModel) r1
            r2 = 1
            r7 = r7[r2]
            java.lang.String r7 = (java.lang.String) r7
            r2 = 2
            int r3 = r2 % r2
            int r3 = br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistViewModel.ArtificialStackFrames
            r4 = 45
            int r3 = r3 + r4
            int r5 = r3 % 128
            br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r5
            int r3 = r3 % r2
            r6 = 0
            if (r3 == 0) goto L20
            androidx.lifecycle.MutableLiveData<java.lang.String> r1 = r1.ToggleMessageCompanion
            int r4 = r4 / r0
            if (r7 != 0) goto L34
            goto L24
        L20:
            androidx.lifecycle.MutableLiveData<java.lang.String> r1 = r1.ToggleMessageCompanion
            if (r7 != 0) goto L34
        L24:
            int r5 = r5 + 17
            int r7 = r5 % 128
            br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistViewModel.ArtificialStackFrames = r7
            int r5 = r5 % r2
            if (r5 == 0) goto L30
            java.lang.String r7 = ""
            goto L34
        L30:
            r6.hashCode()
            throw r6
        L34:
            r1.setValue(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistViewModel.ColorUtils(java.lang.Object[]):java.lang.Object");
    }

    public final void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.Messages_gKt.setValue(Boolean.valueOf(KotlinExtensionsKt.IsEnabledMessageCompanion(p0, this.ArtificialStackFrames) && !Intrinsics.areEqual(p0, this.WakelockPlusApi.getValue())));
        this.WakelockPlusApiCompanioncodec2 = p0;
        int i4 = ArtificialStackFrames + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 72 / 0;
        }
    }

    public final void IsEnabledMessageCompanion(String p0) {
        MutableLiveData<Boolean> mutableLiveData;
        boolean zAreEqual;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 111;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            zAreEqual = Intrinsics.areEqual(p0, this.ToggleMessageCompanion.getValue());
            mutableLiveData = this.Messages_gKt;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            boolean zAreEqual2 = Intrinsics.areEqual(p0, this.ToggleMessageCompanion.getValue());
            mutableLiveData = this.Messages_gKt;
            zAreEqual = !zAreEqual2;
        }
        mutableLiveData.setValue(Boolean.valueOf(zAreEqual));
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = p0;
    }

    private static final Unit ColorUtils(RenameWatchlistViewModel renameWatchlistViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(renameWatchlistViewModel, "");
        renameWatchlistViewModel.WakelockPlusApiCompanion.setValue(new RenameButtonState.Loading(true));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 17;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 8 / 0;
        }
        return unit;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static final Unit ColorUtilsCompanion(RenameWatchlistViewModel renameWatchlistViewModel, String str, Pair pair) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(renameWatchlistViewModel, "");
        Intrinsics.checkNotNullParameter(str, "");
        if (((Boolean) pair.getFirst()).booleanValue()) {
            renameWatchlistViewModel.ToggleMessage.setValue(new RenameWatchlistViewModelState.Success((Watchlist) pair.getSecond()));
            renameWatchlistViewModel.FlutterError.IsEnabledMessage(str);
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
            ArtificialStackFrames = i4 % 128;
            int i5 = i4 % 2;
        } else {
            renameWatchlistViewModel.ToggleMessage.setValue(RenameWatchlistViewModelState.Failure.INSTANCE);
            renameWatchlistViewModel.WakelockPlusApiCompanion.setValue(new RenameButtonState.Loading(false));
        }
        Unit unit = Unit.INSTANCE;
        int i6 = ArtificialStackFrames + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        int i7 = i6 % 2;
        return unit;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ArtificialStackFrames + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(RenameWatchlistViewModel renameWatchlistViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(renameWatchlistViewModel, "");
        CrashReporter crashReporter = renameWatchlistViewModel.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(th);
        crashReporter.FlutterError(th);
        renameWatchlistViewModel.WakelockPlusApiCompanion.setValue(new RenameButtonState.Loading(false));
        renameWatchlistViewModel.ToggleMessage.setValue(RenameWatchlistViewModelState.Failure.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i2 = ArtificialStackFrames + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    public final void IsEnabledMessage(final String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!(!StringsKt.isBlank(this.WakelockPlusApiCompanioncodec2))) {
            this.ToggleMessage.setValue(RenameWatchlistViewModelState.Failure.INSTANCE);
            int i4 = ArtificialStackFrames + 115;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<Pair<Boolean, Watchlist>> singleObserveOn = this.ColorUtilsCompanion.FlutterError(this.WakelockPlusApiCompanioncodec2, this.WakelockPlusApiCompanionExternalSyntheticLambda0).subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 125;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                Unit unitIsEnabledMessage = RenameWatchlistViewModel.IsEnabledMessage(this.FlutterError);
                int i8 = IsEnabledMessage + 41;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                return unitIsEnabledMessage;
            }
        };
        Single<Pair<Boolean, Watchlist>> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistViewModel$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj2) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 73;
                IsEnabledMessage = i6 % 128;
                Object obj3 = null;
                if (i6 % 2 != 0) {
                    RenameWatchlistViewModel.IsEnabledMessage(-1906951840, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1906951842, new Object[]{function1, obj2});
                    throw null;
                }
                RenameWatchlistViewModel.IsEnabledMessage(-1906951840, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1906951842, new Object[]{function1, obj2});
                int i7 = IsEnabledMessage + 67;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    return;
                }
                obj3.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 117;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    RenameWatchlistViewModel.IsEnabledMessage(this.ColorUtilsCompanion, p0, (Pair) obj2);
                    throw null;
                }
                Unit unitIsEnabledMessage = RenameWatchlistViewModel.IsEnabledMessage(this.ColorUtilsCompanion, p0, (Pair) obj2);
                int i7 = IsEnabledMessage + 113;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                return unitIsEnabledMessage;
            }
        };
        Consumer<? super Pair<Boolean, Watchlist>> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistViewModel$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj2) {
                int i5 = 2 % 2;
                int i6 = FlutterError + 37;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                RenameWatchlistViewModel.IsEnabledMessage(958290509, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -958290506, new Object[]{function12, obj2});
                int i8 = IsEnabledMessage + 13;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 65;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                Unit unitIsEnabledMessage = RenameWatchlistViewModel.IsEnabledMessage(this.ColorUtilsCompanion, (Throwable) obj2);
                int i8 = ColorUtils + 9;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                return unitIsEnabledMessage;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistViewModel$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj2) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 81;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    RenameWatchlistViewModel.ColorUtils(function13, obj2);
                    throw null;
                }
                RenameWatchlistViewModel.ColorUtils(function13, obj2);
                int i7 = IsEnabledMessage + 11;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
            }
        }));
        int i5 = ArtificialStackFrames + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(1538324294, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1538324294, new Object[]{function1, obj});
        int i4 = ArtificialStackFrames + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        if (i3 != 0) {
            return null;
        }
        int i4 = 42 / 0;
        return null;
    }

    public final MutableLiveData<Boolean> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<Boolean> mutableLiveData = this.Messages_gKt;
        int i5 = i2 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<String> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 105;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<String> mutableLiveData = this.WakelockPlusApi;
        int i5 = i2 + 71;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<String> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        int i3 = i2 % 128;
        ArtificialStackFrames = i3;
        int i4 = i2 % 2;
        MutableLiveData<String> mutableLiveData = this.ToggleMessageCompanion;
        int i5 = i3 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 42 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<RenameWatchlistViewModelState> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 97;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<RenameWatchlistViewModelState> mutableLiveData = this.ToggleMessage;
        int i5 = i2 + 107;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 != 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<RenameButtonState> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return this.WakelockPlusApiCompanion;
        }
        throw null;
    }

    public final void ColorUtilsCompanion(String p0) {
        IsEnabledMessage(310388183, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -310388182, new Object[]{this, p0});
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        IsEnabledMessage(1538324294, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1538324294, new Object[]{function1, obj});
    }

    public static /* synthetic */ Unit IsEnabledMessage(RenameWatchlistViewModel renameWatchlistViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(renameWatchlistViewModel);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 29;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(RenameWatchlistViewModel renameWatchlistViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(renameWatchlistViewModel, th);
        int i4 = ArtificialStackFrames + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(RenameWatchlistViewModel renameWatchlistViewModel, String str, Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 5;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(renameWatchlistViewModel, str, pair);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(renameWatchlistViewModel, str, pair);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 75 / 0;
        }
        return unitColorUtilsCompanion;
    }
}
