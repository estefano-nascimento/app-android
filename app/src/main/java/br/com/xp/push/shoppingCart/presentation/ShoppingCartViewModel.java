package br.com.xp.push.shoppingCart.presentation;

import android.content.res.Resources;
import androidx.view.MutableLiveData;
import br.com.xp.components.keyboard.model.Key;
import br.com.xp.notificationcenter.domain.model.XPPushDynamicType;
import br.com.xp.push.R;
import br.com.xp.push.shoppingCart.data.model.DynamicPushStep;
import br.com.xp.push.shoppingCart.data.model.DynamicPushType;
import br.com.xp.push.shoppingCart.data.model.PushDocumentType;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushOrder;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushPdf;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushRolloutOrder;
import br.com.xp.push.shoppingCart.data.model.XPPushShoppingCart;
import br.com.xp.push.shoppingCart.data.model.XPPushSignContent;
import br.com.xp.push.shoppingCart.domain.interactor.PushExpiredException;
import br.com.xp.push.shoppingCart.domain.interactor.ShoppingCartInteractor;
import br.com.xp.push.shoppingCart.domain.mapper.ShoppingCartMapperKt;
import br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModelState;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl_Factory;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ?2\u00020\u0001:\u0001?BC\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u0012J\u000f\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u0012J\r\u0010\u001b\u001a\u00020\u0010¢\u0006\u0004\b\u001b\u0010\u0012J\r\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b\u001c\u0010\u0012J\r\u0010\u001d\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u0012J\r\u0010\u001e\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u0012J\u001b\u0010\u001b\u001a\u00020\u00102\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020 0\u001f¢\u0006\u0004\b\u001b\u0010!J\u0017\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\"H\u0002¢\u0006\u0004\b\u001b\u0010#R\u0014\u0010%\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010$R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010&R\u0014\u0010\u001b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010'R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\u0006\n\u0004\b\u001c\u0010(R\u0014\u0010\u001d\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010+R\u001c\u0010/\u001a\b\u0012\u0004\u0012\u00020\"0\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u00104R\u0016\u00100\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u00107R\"\u0010\u0015\u001a\b\u0012\u0004\u0012\u000209088\u0007@\u0006X\u0086\f¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b,\u0010<R \u0010\u001e\u001a\b\u0012\u0004\u0012\u000206088\u0007X\u0087\u0004¢\u0006\f\n\u0004\b=\u0010;\u001a\u0004\b*\u0010<R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u0016088\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b/\u0010;R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u0016088\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010;R \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u0016088\u0007X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010;\u001a\u0004\b2\u0010<R \u0010-\u001a\b\u0012\u0004\u0012\u00020\u0016088\u0007X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010;\u001a\u0004\b0\u0010<R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t088\u0007X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010;\u001a\u0004\b/\u0010<R \u0010:\u001a\b\u0012\u0004\u0012\u00020\t088\u0007X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010;\u001a\u0004\b%\u0010<R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t088\u0007X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010;\u001a\u0004\b\u0017\u0010<R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t088\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010;\u001a\u0004\b)\u0010<R \u0010>\u001a\b\u0012\u0004\u0012\u00020\t088\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010;\u001a\u0004\b5\u0010<"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Landroid/content/res/Resources;", "p0", "Lbr/com/xp/push/shoppingCart/domain/interactor/ShoppingCartInteractor;", "p1", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "p2", "Lio/reactivex/subjects/PublishSubject;", "", "p3", "Lio/reactivex/Scheduler;", "p4", "p5", "<init>", "(Landroid/content/res/Resources;Lbr/com/xp/push/shoppingCart/domain/interactor/ShoppingCartInteractor;Lbr/com/xp/push/summary/domain/model/PendingItem;Lio/reactivex/subjects/PublishSubject;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "onCreate", "()V", "ICustomTabsCallbackDefault", "ICustomTabsCallback", "ArtificialStackFrames", "", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "WakelockPlusApiCodec", "_BOUNDARY", "ColorUtilsCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ColorUtils", "WakelockPlusApiCompanioncodec2", "", "Lbr/com/xp/components/keyboard/model/Key;", "(Ljava/util/List;)V", "Lbr/com/xp/push/shoppingCart/data/model/DynamicPushStep;", "(Lbr/com/xp/push/shoppingCart/data/model/DynamicPushStep;)V", "Landroid/content/res/Resources;", "FlutterError", "Lbr/com/xp/push/shoppingCart/domain/interactor/ShoppingCartInteractor;", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "Lio/reactivex/subjects/PublishSubject;", "IsEnabledMessageCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lio/reactivex/Scheduler;", "Messages_gKt", "CoroutineDebuggingKt", "Ljava/util/List;", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "Z", "WakelockPlusApi", "Lbr/com/xp/push/shoppingCart/data/model/XPPushSignContent;", "Lbr/com/xp/push/shoppingCart/data/model/XPPushSignContent;", "ToggleMessage", "", "I", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState;", "_CREATION", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "ICustomTabsCallbackStub", "ICustomTabsService", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ShoppingCartViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ICustomTabsCallbackStubProxy = 0;
    private static int ICustomTabsCallback_Parcel = 1;
    private static int ICustomTabsService = 1;
    private static int ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Scheduler Messages_gKt;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> _BOUNDARY;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int ToggleMessageCompanion;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private List<DynamicPushStep> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> _CREATION;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final MutableLiveData<String> WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private XPPushSignContent ToggleMessage;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private final MutableLiveData<Integer> WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> ICustomTabsService;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final MutableLiveData<String> CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> ICustomTabsCallback;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private boolean WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableLiveData<String> WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final PendingItem ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final MutableLiveData<String> WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final PublishSubject<Boolean> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final ShoppingCartInteractor IsEnabledMessage;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final Resources FlutterError;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private MutableLiveData<ShoppingCartViewModelState> ArtificialStackFrames;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i6;
        int i9 = (~(i7 | i8)) | (~(i8 | i));
        int i10 = ~((~i) | i2 | i6);
        int i11 = i9 | i10;
        int i12 = (~(i | i8 | i2)) | i10;
        int i13 = i2 | i6;
        int i14 = i2 + i6 + i3 + ((-1865910757) * i4) + ((-1665280692) * i5);
        int i15 = i14 * i14;
        int i16 = ((i2 * (-906343980)) - 215482368) + ((-906343980) * i6) + (i11 * (-2063747539)) + (2063747539 * i12) + ((-2063747539) * i13) + (1324875776 * i3) + ((-1540882432) * i4) + ((-912261120) * i5) + (1566179328 * i15);
        int i17 = (i2 * (-52584228)) + 761582770 + (i6 * (-52584228)) + (i11 * 415) + (i12 * (-415)) + (i13 * 415) + (i3 * (-52583813)) + (i4 * (-195242759)) + (i5 * 1657508740) + (i15 * (-834797568));
        int i18 = i16 + (i17 * i17 * 1251344384);
        return i18 != 1 ? i18 != 2 ? i18 != 3 ? i18 != 4 ? i18 != 5 ? IsEnabledMessageCompanion(objArr) : ToggleMessage(objArr) : FlutterError(objArr) : ColorUtilsCompanion(objArr) : ColorUtils(objArr) : IsEnabledMessage(objArr);
    }

    @Inject
    public ShoppingCartViewModel(Resources resources, ShoppingCartInteractor shoppingCartInteractor, PendingItem pendingItem, PublishSubject<Boolean> publishSubject, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(shoppingCartInteractor, "");
        Intrinsics.checkNotNullParameter(pendingItem, "");
        Intrinsics.checkNotNullParameter(publishSubject, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.FlutterError = resources;
        this.IsEnabledMessage = shoppingCartInteractor;
        this.ColorUtilsCompanion = pendingItem;
        this.IsEnabledMessageCompanion = publishSubject;
        this.ColorUtils = scheduler;
        this.Messages_gKt = scheduler2;
        this.WakelockPlusApi = true;
        this.ArtificialStackFrames = new MutableLiveData<>();
        this.WakelockPlusApiCompanioncodec2 = new MutableLiveData<>();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new MutableLiveData<>();
        this.WakelockPlusApiCodec = new MutableLiveData<>();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new MutableLiveData<>();
        this.CoroutineDebuggingKt = new MutableLiveData<>();
        this.ICustomTabsCallback = new MutableLiveData<>();
        this._CREATION = new MutableLiveData<>();
        this.ICustomTabsCallbackDefault = new MutableLiveData<>();
        this._BOUNDARY = new MutableLiveData<>();
        this.ICustomTabsService = new MutableLiveData<>();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 95;
        ICustomTabsServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            this.ArtificialStackFrames.setValue(ShoppingCartViewModelState.ShowLoading.INSTANCE);
            ICustomTabsCallbackDefault();
            ICustomTabsCallback();
            ArtificialStackFrames();
            WakelockPlusApiCodec();
            return;
        }
        this.ArtificialStackFrames.setValue(ShoppingCartViewModelState.ShowLoading.INSTANCE);
        ICustomTabsCallbackDefault();
        ICustomTabsCallback();
        ArtificialStackFrames();
        WakelockPlusApiCodec();
        throw null;
    }

    private final void ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 69;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Boolean> mutableLiveData = this._BOUNDARY;
        Boolean bool = Boolean.TRUE;
        mutableLiveData.setValue(bool);
        this.ICustomTabsService.setValue(Boolean.FALSE);
        this.ICustomTabsCallbackDefault.setValue(bool);
        int i4 = ICustomTabsServiceDefault + 27;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ICustomTabsCallback() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 85;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.setValue(this.ColorUtilsCompanion.getContent().getHeader());
            this.WakelockPlusApiCodec.setValue(this.ColorUtilsCompanion.getContent().getTitle());
        } else {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.setValue(this.ColorUtilsCompanion.getContent().getHeader());
            this.WakelockPlusApiCodec.setValue(this.ColorUtilsCompanion.getContent().getTitle());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private final void ArtificialStackFrames() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<XPPushShoppingCart> singleDoFinally = this.IsEnabledMessage.IsEnabledMessage(this.ColorUtilsCompanion.getContent().getUrl()).subscribeOn(this.Messages_gKt).observeOn(this.ColorUtils).doFinally(new Action() { // from class: br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModel$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 117;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                ShoppingCartViewModel.m383$r8$lambda$yCew9AUa8xdyp31LmQWTzwcAuI(this.IsEnabledMessageCompanion);
                int i5 = ColorUtils + 87;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModel$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 29;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ShoppingCartViewModel shoppingCartViewModel = this.FlutterError;
                XPPushShoppingCart xPPushShoppingCart = (XPPushShoppingCart) obj;
                if (i4 != 0) {
                    return ShoppingCartViewModel.m382$r8$lambda$uKwQrIX7PU92uz2pCEvkU61UwY(shoppingCartViewModel, xPPushShoppingCart);
                }
                Unit unitM382$r8$lambda$uKwQrIX7PU92uz2pCEvkU61UwY = ShoppingCartViewModel.m382$r8$lambda$uKwQrIX7PU92uz2pCEvkU61UwY(shoppingCartViewModel, xPPushShoppingCart);
                int i5 = 45 / 0;
                return unitM382$r8$lambda$uKwQrIX7PU92uz2pCEvkU61UwY;
            }
        };
        Consumer<? super XPPushShoppingCart> consumer = new Consumer() { // from class: br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModel$$ExternalSyntheticLambda9
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 55;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                ShoppingCartViewModel.$r8$lambda$XhdUyLbsRN97A2kzW_Gc0eJ_zqQ(function1, obj);
                if (i4 == 0) {
                    throw null;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModel$$ExternalSyntheticLambda10
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 47;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$4g5KHpGzSR0oyLLbZ95BKhd1OmM = ShoppingCartViewModel.$r8$lambda$4g5KHpGzSR0oyLLbZ95BKhd1OmM(this.FlutterError, (Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 15;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit$r8$lambda$4g5KHpGzSR0oyLLbZ95BKhd1OmM;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 123;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ShoppingCartViewModel.$r8$lambda$PXkSsjzLB8S9kMhaQgKba6ivrts(function12, obj);
                int i5 = ColorUtils + 83;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 2 / 0;
                }
            }
        }));
        int i2 = ICustomTabsCallback_Parcel + 119;
        ICustomTabsServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final void ColorUtilsCompanion(ShoppingCartViewModel shoppingCartViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 73;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(shoppingCartViewModel, "");
        shoppingCartViewModel.ArtificialStackFrames.setValue(ShoppingCartViewModelState.HideLoading.INSTANCE);
        int i4 = ICustomTabsServiceDefault + 5;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 51 / 0;
        }
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 21;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsServiceDefault + 55;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit FlutterError(ShoppingCartViewModel shoppingCartViewModel, XPPushShoppingCart xPPushShoppingCart) {
        List<DynamicPushStep> listEmptyList;
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 93;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(shoppingCartViewModel, "");
        List<XPPushDynamicType> steps = xPPushShoppingCart.getSteps();
        if (steps != null) {
            int i4 = ICustomTabsCallback_Parcel + 81;
            ICustomTabsServiceDefault = i4 % 128;
            int i5 = i4 % 2;
            listEmptyList = ShoppingCartMapperKt.ColorUtilsCompanion(steps);
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        shoppingCartViewModel.WakelockPlusApiCompanion = listEmptyList;
        shoppingCartViewModel.ToggleMessage = xPPushShoppingCart.getSign();
        shoppingCartViewModel.WakelockPlusApiCompanioncodec2.setValue(0);
        shoppingCartViewModel._BOUNDARY();
        return Unit.INSTANCE;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 123;
        ICustomTabsServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        ShoppingCartViewModel shoppingCartViewModel = (ShoppingCartViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 73;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(shoppingCartViewModel, "");
        th.printStackTrace();
        shoppingCartViewModel.WakelockPlusApiCompanioncodec2.setValue(1);
        if (!(!(th instanceof PushExpiredException))) {
            String string = shoppingCartViewModel.FlutterError.getString(R.string.ToggleMessageCompanion);
            Intrinsics.checkNotNullExpressionValue(string, "");
            String string2 = shoppingCartViewModel.FlutterError.getString(R.string.WakelockPlusApiCompanion);
            Intrinsics.checkNotNullExpressionValue(string2, "");
            shoppingCartViewModel.IsEnabledMessage(string, string2);
            shoppingCartViewModel.ICustomTabsCallback.setValue(Boolean.FALSE);
        } else {
            String string3 = shoppingCartViewModel.FlutterError.getString(R.string.IsEnabledMessageCompanion);
            Intrinsics.checkNotNullExpressionValue(string3, "");
            String string4 = shoppingCartViewModel.FlutterError.getString(R.string.FlutterError);
            Intrinsics.checkNotNullExpressionValue(string4, "");
            shoppingCartViewModel.IsEnabledMessage(string3, string4);
        }
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsServiceDefault + 99;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(String p0, String p1) {
        MutableLiveData<Integer> mutableLiveData;
        int i;
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback_Parcel + 19;
        ICustomTabsServiceDefault = i3 % 128;
        if (i3 % 2 != 0) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.setValue(p0);
            this.CoroutineDebuggingKt.setValue(p1);
            mutableLiveData = this.WakelockPlusApiCompanioncodec2;
            i = 0;
        } else {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.setValue(p0);
            this.CoroutineDebuggingKt.setValue(p1);
            mutableLiveData = this.WakelockPlusApiCompanioncodec2;
            i = 1;
        }
        mutableLiveData.setValue(Integer.valueOf(i));
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 23;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallback_Parcel + 25;
        ICustomTabsServiceDefault = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 14 / 0;
        }
    }

    private final void WakelockPlusApiCodec() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        PublishSubject<Boolean> publishSubject = this.IsEnabledMessageCompanion;
        final Function1 function1 = new Function1() { // from class: br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModel$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitM381$r8$lambda$ZwlwuhNms9MBxESY8olH8iYLfE;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 75;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    unitM381$r8$lambda$ZwlwuhNms9MBxESY8olH8iYLfE = ShoppingCartViewModel.m381$r8$lambda$ZwlwuhNms9MBxESY8olH8iYLfE(this.IsEnabledMessage, (Boolean) obj);
                    int i4 = 94 / 0;
                } else {
                    unitM381$r8$lambda$ZwlwuhNms9MBxESY8olH8iYLfE = ShoppingCartViewModel.m381$r8$lambda$ZwlwuhNms9MBxESY8olH8iYLfE(this.IsEnabledMessage, (Boolean) obj);
                }
                int i5 = IsEnabledMessageCompanion + 93;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitM381$r8$lambda$ZwlwuhNms9MBxESY8olH8iYLfE;
                }
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(publishSubject.subscribe(new Consumer() { // from class: br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModel$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 105;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ShoppingCartViewModel.m379$r8$lambda$3SmOGKnQM7QDBbaoadCfFDxhjE(function1, obj);
                if (i4 != 0) {
                    throw null;
                }
            }
        }));
        int i2 = ICustomTabsCallback_Parcel + 61;
        ICustomTabsServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(ShoppingCartViewModel shoppingCartViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 27;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(shoppingCartViewModel, "");
        shoppingCartViewModel._CREATION.setValue(bool);
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsServiceDefault + 121;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 2 / 0;
        }
        return unit;
    }

    private final void _BOUNDARY() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 125;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        List<DynamicPushStep> list = null;
        if (this.ToggleMessage == null) {
            int i4 = this.ToggleMessageCompanion;
            List<DynamicPushStep> list2 = this.WakelockPlusApiCompanion;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                list2 = null;
            }
            if (i4 >= list2.size()) {
                ColorUtils();
                return;
            }
            int i5 = ICustomTabsCallback_Parcel + 37;
            int i6 = i5 % 128;
            ICustomTabsServiceDefault = i6;
            int i7 = i5 % 2;
            List<DynamicPushStep> list3 = this.WakelockPlusApiCompanion;
            if (list3 == null) {
                int i8 = i6 + 9;
                ICustomTabsCallback_Parcel = i8 % 128;
                if (i8 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    list.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                list = list3;
            }
            ColorUtilsCompanion(list.get(this.ToggleMessageCompanion));
            int i9 = ICustomTabsServiceDefault + 11;
            ICustomTabsCallback_Parcel = i9 % 128;
            int i10 = i9 % 2;
            return;
        }
        int i11 = this.ToggleMessageCompanion;
        List<DynamicPushStep> list4 = this.WakelockPlusApiCompanion;
        if (list4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            list4 = null;
        }
        if (i11 >= list4.size()) {
            this._BOUNDARY.setValue(Boolean.FALSE);
            this.ICustomTabsService.setValue(Boolean.TRUE);
            MutableLiveData<ShoppingCartViewModelState> mutableLiveData = this.ArtificialStackFrames;
            XPPushSignContent xPPushSignContent = this.ToggleMessage;
            Intrinsics.checkNotNull(xPPushSignContent);
            mutableLiveData.setValue(new ShoppingCartViewModelState.GoToSignFragment(xPPushSignContent));
            return;
        }
        int i12 = ICustomTabsCallback_Parcel;
        int i13 = i12 + 119;
        ICustomTabsServiceDefault = i13 % 128;
        if (i13 % 2 != 0) {
            throw null;
        }
        List<DynamicPushStep> list5 = this.WakelockPlusApiCompanion;
        if (list5 == null) {
            int i14 = i12 + 9;
            ICustomTabsServiceDefault = i14 % 128;
            if (i14 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            list = list5;
        }
        ColorUtilsCompanion(list.get(this.ToggleMessageCompanion));
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ShoppingCartViewModel shoppingCartViewModel = (ShoppingCartViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 103;
        ICustomTabsServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            shoppingCartViewModel.ToggleMessageCompanion = shoppingCartViewModel.ToggleMessageCompanion;
        } else {
            shoppingCartViewModel.ToggleMessageCompanion++;
        }
        shoppingCartViewModel._BOUNDARY();
        return null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        ShoppingCartViewModel shoppingCartViewModel = (ShoppingCartViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 75;
        ICustomTabsServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            shoppingCartViewModel.WakelockPlusApi = true;
        } else {
            shoppingCartViewModel.WakelockPlusApi = false;
        }
        shoppingCartViewModel.ColorUtils();
        int i3 = ICustomTabsServiceDefault + 11;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 97;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        this.ArtificialStackFrames.setValue(ShoppingCartViewModelState.ShowEletronicSignature.INSTANCE);
        int i4 = ICustomTabsServiceDefault + 101;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 21;
        ICustomTabsServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            this.ArtificialStackFrames.setValue(ShoppingCartViewModelState.ShowLoading.INSTANCE);
            ArtificialStackFrames();
            throw null;
        }
        this.ArtificialStackFrames.setValue(ShoppingCartViewModelState.ShowLoading.INSTANCE);
        ArtificialStackFrames();
        int i3 = ICustomTabsServiceDefault + 11;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void ColorUtilsCompanion(List<Key> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ArtificialStackFrames.setValue(ShoppingCartViewModelState.ShowLoading.INSTANCE);
        MutableLiveData<Boolean> mutableLiveData = this._CREATION;
        Boolean bool = Boolean.FALSE;
        mutableLiveData.setValue(bool);
        this.ICustomTabsCallbackDefault.setValue(bool);
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<Boolean> singleObserveOn = this.IsEnabledMessage.FlutterError(p0, this.ColorUtilsCompanion.getNotificationId(), this.WakelockPlusApi).subscribeOn(this.Messages_gKt).observeOn(this.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 29;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$uNlKy6Qb931Ie2wC81lVxWebkOQ = ShoppingCartViewModel.$r8$lambda$uNlKy6Qb931Ie2wC81lVxWebkOQ(this.IsEnabledMessageCompanion, (Boolean) obj);
                int i5 = IsEnabledMessage + 121;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$uNlKy6Qb931Ie2wC81lVxWebkOQ;
            }
        };
        Consumer<? super Boolean> consumer = new Consumer() { // from class: br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModel$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 35;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                ShoppingCartViewModel.m380$r8$lambda$Xl4qq6sJWKLnWKqkn5Q4qDrngU(function1, obj);
                if (i4 == 0) {
                    throw null;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 1;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$i1SewGHbEgJJOKZGiLvg0Vu3PEw = ShoppingCartViewModel.$r8$lambda$i1SewGHbEgJJOKZGiLvg0Vu3PEw(this.FlutterError, (Throwable) obj);
                if (i4 == 0) {
                    int i5 = 10 / 0;
                }
                return unit$r8$lambda$i1SewGHbEgJJOKZGiLvg0Vu3PEw;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 101;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ShoppingCartViewModel.$r8$lambda$CUFPgSqFphCi4WJ1nEMJkGysrKk(function12, obj);
                int i5 = IsEnabledMessageCompanion + 125;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = ICustomTabsCallback_Parcel + 37;
        ICustomTabsServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 11 / 0;
        }
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 113;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallback_Parcel + 111;
        ICustomTabsServiceDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        int i;
        ShoppingCartViewModel shoppingCartViewModel = (ShoppingCartViewModel) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceDefault + 63;
        ICustomTabsCallback_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(shoppingCartViewModel, "");
            bool.booleanValue();
            throw null;
        }
        Intrinsics.checkNotNullParameter(shoppingCartViewModel, "");
        if (bool.booleanValue()) {
            shoppingCartViewModel.ArtificialStackFrames.setValue(ShoppingCartViewModelState.ShowOrderSuccess.INSTANCE);
            i = ICustomTabsServiceDefault + 103;
            ICustomTabsCallback_Parcel = i % 128;
        } else {
            shoppingCartViewModel._CREATION.setValue(Boolean.TRUE);
            shoppingCartViewModel.ICustomTabsCallbackDefault.setValue(Boolean.TRUE);
            shoppingCartViewModel.ArtificialStackFrames.setValue(ShoppingCartViewModelState.ShowOrderFailure.INSTANCE);
            i = ICustomTabsCallback_Parcel + 81;
            ICustomTabsServiceDefault = i % 128;
        }
        int i4 = i % 2;
        return Unit.INSTANCE;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 59;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallback_Parcel + 29;
        ICustomTabsServiceDefault = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit FlutterError(ShoppingCartViewModel shoppingCartViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 101;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(shoppingCartViewModel, "");
        MutableLiveData<Boolean> mutableLiveData = shoppingCartViewModel._CREATION;
        Boolean bool = Boolean.TRUE;
        mutableLiveData.setValue(bool);
        shoppingCartViewModel.ICustomTabsCallbackDefault.setValue(bool);
        shoppingCartViewModel.ArtificialStackFrames.setValue(ShoppingCartViewModelState.ShowOrderFailure.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsServiceDefault + 103;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void ColorUtilsCompanion(DynamicPushStep p0) {
        int i = 2 % 2;
        int i2 = WhenMappings.$EnumSwitchMapping$0[p0.getType().ordinal()];
        if (i2 == 1) {
            if (this.IsEnabledMessage.IsEnabledMessageCompanion(p0) == PushDocumentType.pdf) {
                MutableLiveData<ShoppingCartViewModelState> mutableLiveData = this.ArtificialStackFrames;
                Object value = p0.getValue();
                Intrinsics.checkNotNull(value, "");
                mutableLiveData.setValue(new ShoppingCartViewModelState.GoToPdfFragment((XPDynamicPushPdf) value));
                return;
            }
            if (this.IsEnabledMessage.IsEnabledMessageCompanion(p0) == PushDocumentType.html) {
                MutableLiveData<ShoppingCartViewModelState> mutableLiveData2 = this.ArtificialStackFrames;
                Object value2 = p0.getValue();
                Intrinsics.checkNotNull(value2, "");
                mutableLiveData2.setValue(new ShoppingCartViewModelState.GoToHtmlFragment((XPDynamicPushPdf) value2));
                return;
            }
            return;
        }
        int i3 = ICustomTabsCallback_Parcel;
        int i4 = i3 + 61;
        ICustomTabsServiceDefault = i4 % 128;
        int i5 = i4 % 2;
        if (i2 != 2) {
            int i6 = i3 + 115;
            ICustomTabsServiceDefault = i6 % 128;
            int i7 = i6 % 2;
            if (i2 == 3) {
                MutableLiveData<ShoppingCartViewModelState> mutableLiveData3 = this.ArtificialStackFrames;
                Object value3 = p0.getValue();
                Intrinsics.checkNotNull(value3, "");
                mutableLiveData3.setValue(new ShoppingCartViewModelState.GoToOrderFragmentWithAnRolloutOrder((XPDynamicPushRolloutOrder) value3));
                return;
            }
            return;
        }
        MutableLiveData<ShoppingCartViewModelState> mutableLiveData4 = this.ArtificialStackFrames;
        Object value4 = p0.getValue();
        Intrinsics.checkNotNull(value4, "");
        mutableLiveData4.setValue(new ShoppingCartViewModelState.GoToOrderFragmentWithAnOrder((XPDynamicPushOrder) value4));
        int i8 = ICustomTabsServiceDefault + 115;
        ICustomTabsCallback_Parcel = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 54 / 0;
        }
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        ShoppingCartViewModel shoppingCartViewModel = (ShoppingCartViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 87;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Integer> mutableLiveData = shoppingCartViewModel.WakelockPlusApiCompanioncodec2;
        if (i3 == 0) {
            int i4 = 52 / 0;
        }
        return mutableLiveData;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ShoppingCartViewModel shoppingCartViewModel = (ShoppingCartViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 77;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Boolean> mutableLiveData = shoppingCartViewModel._BOUNDARY;
        if (i3 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        ColorUtilsCompanion(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -1498333290, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{this}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1498333294);
    }

    public final MutableLiveData<Integer> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return (MutableLiveData) ColorUtilsCompanion(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1646499633, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{this}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -1646499628);
    }

    public final MutableLiveData<ShoppingCartViewModelState> Messages_gKt() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault;
        int i3 = i2 + 45;
        ICustomTabsCallback_Parcel = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        MutableLiveData<ShoppingCartViewModelState> mutableLiveData = this.ArtificialStackFrames;
        int i4 = i2 + 25;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<Boolean> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault;
        int i3 = i2 + 101;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<Boolean> mutableLiveData = this.ICustomTabsCallback;
        int i5 = i2 + 73;
        ICustomTabsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<String> WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel;
        int i3 = i2 + 117;
        ICustomTabsServiceDefault = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MutableLiveData<String> mutableLiveData = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i4 = i2 + 91;
        ICustomTabsServiceDefault = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 72 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<String> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 87;
        int i3 = i2 % 128;
        ICustomTabsServiceDefault = i3;
        int i4 = i2 % 2;
        MutableLiveData<String> mutableLiveData = this.CoroutineDebuggingKt;
        int i5 = i3 + 123;
        ICustomTabsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<Boolean> ToggleMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 13;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Boolean> mutableLiveData = this.ICustomTabsService;
        if (i3 != 0) {
            int i4 = 78 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<Boolean> FlutterError() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 17;
        int i3 = i2 % 128;
        ICustomTabsServiceDefault = i3;
        int i4 = i2 % 2;
        MutableLiveData<Boolean> mutableLiveData = this._CREATION;
        int i5 = i3 + 109;
        ICustomTabsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<Boolean> IsEnabledMessageCompanion() {
        return (MutableLiveData) ColorUtilsCompanion(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -637513085, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{this}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 637513085);
    }

    public final MutableLiveData<Boolean> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 43;
        int i3 = i2 % 128;
        ICustomTabsServiceDefault = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        MutableLiveData<Boolean> mutableLiveData = this.ICustomTabsCallbackDefault;
        int i4 = i3 + 93;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return mutableLiveData;
        }
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion() {
        ColorUtilsCompanion(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -339153419, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{this}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 339153421);
    }

    private static final Unit IsEnabledMessage(ShoppingCartViewModel shoppingCartViewModel, Throwable th) {
        return (Unit) ColorUtilsCompanion(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 2028718672, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{shoppingCartViewModel, th}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -2028718671);
    }

    private static final Unit IsEnabledMessageCompanion(ShoppingCartViewModel shoppingCartViewModel, Boolean bool) {
        return (Unit) ColorUtilsCompanion(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1556999018, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{shoppingCartViewModel, bool}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -1556999015);
    }

    static {
        int i = ICustomTabsCallbackStubProxy + 53;
        ICustomTabsService = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$yC-ew9AUa8xdyp31LmQWTzwcAuI, reason: not valid java name */
    public static /* synthetic */ void m383$r8$lambda$yCew9AUa8xdyp31LmQWTzwcAuI(ShoppingCartViewModel shoppingCartViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 67;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(shoppingCartViewModel);
        int i4 = ICustomTabsCallback_Parcel + 57;
        ICustomTabsServiceDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$uNlKy6Qb931Ie2wC81lVxWebkOQ(ShoppingCartViewModel shoppingCartViewModel, Boolean bool) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 75;
        ICustomTabsServiceDefault = i2 % 128;
        Object[] objArr = new Object[2];
        if (i2 % 2 != 0) {
            objArr[0] = shoppingCartViewModel;
            objArr[1] = bool;
            unit = (Unit) ColorUtilsCompanion(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1556999018, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), objArr, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -1556999015);
            int i3 = 6 / 0;
        } else {
            objArr[0] = shoppingCartViewModel;
            objArr[1] = bool;
            unit = (Unit) ColorUtilsCompanion(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1556999018, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), objArr, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -1556999015);
        }
        int i4 = ICustomTabsCallback_Parcel + 69;
        ICustomTabsServiceDefault = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 21 / 0;
        }
        return unit;
    }

    /* JADX INFO: renamed from: $r8$lambda$uKwQrIX7PU92uz2pCEvkU61-UwY, reason: not valid java name */
    public static /* synthetic */ Unit m382$r8$lambda$uKwQrIX7PU92uz2pCEvkU61UwY(ShoppingCartViewModel shoppingCartViewModel, XPPushShoppingCart xPPushShoppingCart) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 13;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(shoppingCartViewModel, xPPushShoppingCart);
        int i4 = ICustomTabsServiceDefault + 103;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit $r8$lambda$i1SewGHbEgJJOKZGiLvg0Vu3PEw(ShoppingCartViewModel shoppingCartViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 43;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(shoppingCartViewModel);
        int i4 = ICustomTabsServiceDefault + 105;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return unitFlutterError;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$ZwlwuhNms9MBxESY-8olH8iYLfE, reason: not valid java name */
    public static /* synthetic */ Unit m381$r8$lambda$ZwlwuhNms9MBxESY8olH8iYLfE(ShoppingCartViewModel shoppingCartViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 85;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(shoppingCartViewModel, bool);
        if (i3 != 0) {
            int i4 = 11 / 0;
        }
        int i5 = ICustomTabsCallback_Parcel + 29;
        ICustomTabsServiceDefault = i5 % 128;
        if (i5 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$Xl4qq6sJWK-LnWKqkn5Q4qDrngU, reason: not valid java name */
    public static /* synthetic */ void m380$r8$lambda$Xl4qq6sJWKLnWKqkn5Q4qDrngU(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 89;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$XhdUyLbsRN97A2kzW_Gc0eJ_zqQ(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 107;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        if (i3 == 0) {
            int i4 = 8 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$PXkSsjzLB8S9kMhaQgKba6ivrts(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 85;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        if (i3 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = ICustomTabsCallback_Parcel + 57;
        ICustomTabsServiceDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$CUFPgSqFphCi4WJ1nEMJkGysrKk(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 111;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[DynamicPushType.values().length];
            try {
                iArr[DynamicPushType.TERM.ordinal()] = 1;
                int i = ColorUtils + 61;
                IsEnabledMessageCompanion = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DynamicPushType.ORDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DynamicPushType.ROLLOUT_ORDER.ordinal()] = 3;
                int i3 = ColorUtils + 95;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$4g5KHpGzSR0oyLLbZ95BKhd1OmM(ShoppingCartViewModel shoppingCartViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 67;
        ICustomTabsServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        Unit unit = (Unit) ColorUtilsCompanion(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 2028718672, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{shoppingCartViewModel, th}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -2028718671);
        int i3 = ICustomTabsCallback_Parcel + 63;
        ICustomTabsServiceDefault = i3 % 128;
        if (i3 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$3SmOG-KnQM7QDBbaoadCfFDxhjE, reason: not valid java name */
    public static /* synthetic */ void m379$r8$lambda$3SmOGKnQM7QDBbaoadCfFDxhjE(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 65;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = ICustomTabsCallback_Parcel + 125;
        ICustomTabsServiceDefault = i4 % 128;
        int i5 = i4 % 2;
    }
}
