package br.com.xpinc.deeplinkhandler.viewmodel;

import br.com.xpinc.deeplinkhandler.domain.IDeeplinkHandlerInteractor;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.finance.navigations.deeplinks.home.BottomBarDeeplink;
import br.com.xpinc.finance.navigations.deeplinks.home.SplashScreenDeeplink;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\f*\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u001b\u0010\u0016\u001a\u00020\u00138CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\r\u0010\u0015R\u001b\u0010\u0018\u001a\u00020\u00178CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0010\u0010\u0019R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001a8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d"}, d2 = {"Lbr/com/xpinc/deeplinkhandler/viewmodel/DeeplinkHandlerViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/deeplinkhandler/domain/IDeeplinkHandlerInteractor;", "p0", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "p1", "", "p2", "<init>", "(Lbr/com/xpinc/deeplinkhandler/domain/IDeeplinkHandlerInteractor;Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;Ljava/lang/String;)V", "Landroid/net/Uri;", "", "", "IsEnabledMessageCompanion", "(Landroid/net/Uri;Z)V", "Lbr/com/xpinc/deeplinkhandler/viewmodel/DeepLinkHandlerCommand;", "ColorUtils", "(Lbr/com/xpinc/deeplinkhandler/viewmodel/DeepLinkHandlerCommand;)V", "Lbr/com/xpinc/deeplinkhandler/domain/IDeeplinkHandlerInteractor;", "Lbr/com/xpinc/finance/navigations/deeplinks/home/BottomBarDeeplink;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/finance/navigations/deeplinks/home/BottomBarDeeplink;", "IsEnabledMessage", "Lbr/com/xpinc/finance/navigations/deeplinks/home/SplashScreenDeeplink;", "FlutterError", "()Lbr/com/xpinc/finance/navigations/deeplinks/home/SplashScreenDeeplink;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DeeplinkHandlerViewModel extends BaseViewModel {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IDeeplinkHandlerInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SingleLiveEvent<DeepLinkHandlerCommand> ColorUtils;
    private final Lazy FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    @Inject
    public DeeplinkHandlerViewModel(IDeeplinkHandlerInteractor iDeeplinkHandlerInteractor, final IRunningAppStrategy iRunningAppStrategy, final String str) {
        Intrinsics.checkNotNullParameter(iDeeplinkHandlerInteractor, "");
        Intrinsics.checkNotNullParameter(iRunningAppStrategy, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion = iDeeplinkHandlerInteractor;
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.deeplinkhandler.viewmodel.DeeplinkHandlerViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 43;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                BottomBarDeeplink bottomBarDeeplinkIsEnabledMessageCompanion = DeeplinkHandlerViewModel.IsEnabledMessageCompanion(str, iRunningAppStrategy);
                int i4 = IsEnabledMessage + 121;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return bottomBarDeeplinkIsEnabledMessageCompanion;
            }
        });
        this.FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.deeplinkhandler.viewmodel.DeeplinkHandlerViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 123;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                SplashScreenDeeplink splashScreenDeeplinkIsEnabledMessage = DeeplinkHandlerViewModel.IsEnabledMessage(str);
                int i4 = FlutterError + 93;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return splashScreenDeeplinkIsEnabledMessage;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.ColorUtils = new SingleLiveEvent<>();
    }

    private final BottomBarDeeplink IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        BottomBarDeeplink bottomBarDeeplink = (BottomBarDeeplink) this.IsEnabledMessage.getValue();
        int i3 = IsEnabledMessage + 111;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return bottomBarDeeplink;
    }

    private static final BottomBarDeeplink IsEnabledMessage(String str, IRunningAppStrategy iRunningAppStrategy) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(iRunningAppStrategy, "");
        BottomBarDeeplink bottomBarDeeplink = new BottomBarDeeplink(str, iRunningAppStrategy.FlutterError());
        int i2 = IsEnabledMessage + 121;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return bottomBarDeeplink;
    }

    private final SplashScreenDeeplink ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SplashScreenDeeplink splashScreenDeeplink = (SplashScreenDeeplink) this.FlutterError.getValue();
        int i4 = ToggleMessage + 125;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return splashScreenDeeplink;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SplashScreenDeeplink ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        SplashScreenDeeplink splashScreenDeeplink = new SplashScreenDeeplink(str);
        int i2 = ToggleMessage + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return splashScreenDeeplink;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(android.net.Uri r7, boolean r8) {
        /*
            r6 = this;
            java.lang.String r0 = ""
            r1 = 2
            int r2 = r1 % r1
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            br.com.xpinc.deeplinkhandler.domain.IDeeplinkHandlerInteractor r2 = r6.IsEnabledMessageCompanion
            boolean r2 = r2.ColorUtilsCompanion()
            java.lang.String r3 = r7.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            java.lang.String r0 = r7.getPath()
            br.com.xpinc.deeplinkhandler.domain.IDeeplinkHandlerInteractor r4 = r6.IsEnabledMessageCompanion
            br.com.xpinc.deeplinkhandler.XpFinanceDeepLink r0 = r4.ColorUtilsCompanion(r0)
            if (r0 == 0) goto L7d
            int r4 = br.com.xpinc.deeplinkhandler.viewmodel.DeeplinkHandlerViewModel.IsEnabledMessage
            int r4 = r4 + 33
            int r5 = r4 % 128
            br.com.xpinc.deeplinkhandler.viewmodel.DeeplinkHandlerViewModel.ToggleMessage = r5
            int r4 = r4 % r1
            if (r4 != 0) goto L37
            boolean r1 = r0.IsEnabledMessageCompanion()
            r4 = 63
            int r4 = r4 / 0
            if (r1 == 0) goto L57
            goto L3d
        L37:
            boolean r1 = r0.IsEnabledMessageCompanion()
            if (r1 == 0) goto L57
        L3d:
            if (r2 != 0) goto L57
            br.com.xpinc.deeplinkhandler.domain.IDeeplinkHandlerInteractor r7 = r6.IsEnabledMessageCompanion
            r7.FlutterError(r3)
            br.com.xpinc.deeplinkhandler.viewmodel.DeepLinkHandlerCommand$OpenSplash r7 = new br.com.xpinc.deeplinkhandler.viewmodel.DeepLinkHandlerCommand$OpenSplash
            br.com.xpinc.finance.navigations.deeplinks.home.SplashScreenDeeplink r8 = r6.ColorUtils()
            java.lang.String r8 = r8.IsEnabledMessageCompanion()
            r7.<init>(r8)
            br.com.xpinc.deeplinkhandler.viewmodel.DeepLinkHandlerCommand r7 = (br.com.xpinc.deeplinkhandler.viewmodel.DeepLinkHandlerCommand) r7
            r6.ColorUtils(r7)
            return
        L57:
            boolean r1 = r0.IsEnabledMessage()
            if (r1 == 0) goto L72
            if (r8 != 0) goto L72
            br.com.xpinc.finance.navigations.deeplinks.home.BottomBarDeeplink r8 = r6.IsEnabledMessageCompanion()
            java.lang.String r8 = r8.ColorUtils()
            br.com.xpinc.deeplinkhandler.viewmodel.DeepLinkHandlerCommand$OpenDeepLinkWithMainActivity r1 = new br.com.xpinc.deeplinkhandler.viewmodel.DeepLinkHandlerCommand$OpenDeepLinkWithMainActivity
            r1.<init>(r8, r0, r7)
            br.com.xpinc.deeplinkhandler.viewmodel.DeepLinkHandlerCommand r1 = (br.com.xpinc.deeplinkhandler.viewmodel.DeepLinkHandlerCommand) r1
            r6.ColorUtils(r1)
            return
        L72:
            br.com.xpinc.deeplinkhandler.viewmodel.DeepLinkHandlerCommand$OpenDeepLink r8 = new br.com.xpinc.deeplinkhandler.viewmodel.DeepLinkHandlerCommand$OpenDeepLink
            r8.<init>(r0, r7)
            br.com.xpinc.deeplinkhandler.viewmodel.DeepLinkHandlerCommand r8 = (br.com.xpinc.deeplinkhandler.viewmodel.DeepLinkHandlerCommand) r8
            r6.ColorUtils(r8)
            return
        L7d:
            r7 = r6
            br.com.xpinc.deeplinkhandler.viewmodel.DeeplinkHandlerViewModel r7 = (br.com.xpinc.deeplinkhandler.viewmodel.DeeplinkHandlerViewModel) r7
            if (r2 == 0) goto La2
            br.com.xpinc.deeplinkhandler.viewmodel.DeepLinkHandlerCommand$OpenMainActivity r7 = new br.com.xpinc.deeplinkhandler.viewmodel.DeepLinkHandlerCommand$OpenMainActivity
            br.com.xpinc.finance.navigations.deeplinks.home.BottomBarDeeplink r8 = r6.IsEnabledMessageCompanion()
            java.lang.String r8 = r8.ColorUtils()
            r7.<init>(r8)
            br.com.xpinc.deeplinkhandler.viewmodel.DeepLinkHandlerCommand r7 = (br.com.xpinc.deeplinkhandler.viewmodel.DeepLinkHandlerCommand) r7
            r6.ColorUtils(r7)
            int r7 = br.com.xpinc.deeplinkhandler.viewmodel.DeeplinkHandlerViewModel.ToggleMessage
            int r7 = r7 + 95
            int r8 = r7 % 128
            br.com.xpinc.deeplinkhandler.viewmodel.DeeplinkHandlerViewModel.IsEnabledMessage = r8
            int r7 = r7 % r1
            if (r7 != 0) goto La0
            return
        La0:
            r7 = 0
            throw r7
        La2:
            br.com.xpinc.deeplinkhandler.domain.IDeeplinkHandlerInteractor r7 = r6.IsEnabledMessageCompanion
            r7.FlutterError(r3)
            br.com.xpinc.deeplinkhandler.viewmodel.DeepLinkHandlerCommand$OpenSplash r7 = new br.com.xpinc.deeplinkhandler.viewmodel.DeepLinkHandlerCommand$OpenSplash
            br.com.xpinc.finance.navigations.deeplinks.home.SplashScreenDeeplink r8 = r6.ColorUtils()
            java.lang.String r8 = r8.IsEnabledMessageCompanion()
            r7.<init>(r8)
            br.com.xpinc.deeplinkhandler.viewmodel.DeepLinkHandlerCommand r7 = (br.com.xpinc.deeplinkhandler.viewmodel.DeepLinkHandlerCommand) r7
            r6.ColorUtils(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.deeplinkhandler.viewmodel.DeeplinkHandlerViewModel.IsEnabledMessageCompanion(android.net.Uri, boolean):void");
    }

    private final void ColorUtils(DeepLinkHandlerCommand deepLinkHandlerCommand) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.setValue(deepLinkHandlerCommand);
        } else {
            this.ColorUtils.setValue(deepLinkHandlerCommand);
            int i3 = 4 / 0;
        }
    }

    public final SingleLiveEvent<DeepLinkHandlerCommand> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ SplashScreenDeeplink IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SplashScreenDeeplink splashScreenDeeplinkColorUtilsCompanion = ColorUtilsCompanion(str);
        if (i3 == 0) {
            int i4 = 69 / 0;
        }
        int i5 = ToggleMessage + 31;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return splashScreenDeeplinkColorUtilsCompanion;
    }

    public static /* synthetic */ BottomBarDeeplink IsEnabledMessageCompanion(String str, IRunningAppStrategy iRunningAppStrategy) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BottomBarDeeplink bottomBarDeeplinkIsEnabledMessage = IsEnabledMessage(str, iRunningAppStrategy);
        if (i3 != 0) {
            int i4 = 48 / 0;
        }
        int i5 = ToggleMessage + 13;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return bottomBarDeeplinkIsEnabledMessage;
        }
        throw null;
    }
}
