package br.com.xp.push.shoppingCart.domain.interactor;

import br.com.xp.components.keyboard.model.Key;
import br.com.xp.notificationcenter.domain.model.XPAnswers;
import br.com.xp.notificationcenter.domain.model.XPAnswersItem;
import br.com.xp.push.shoppingCart.data.model.DynamicPushStep;
import br.com.xp.push.shoppingCart.data.model.PushDocumentType;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushPdf;
import br.com.xp.push.shoppingCart.data.model.XPPushShoppingCart;
import br.com.xp.push.shoppingCart.domain.repository.ShoppingCartRepository;
import br.com.xp.push.summary.domain.model.PendingItemContent;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u00072\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xp/push/shoppingCart/domain/interactor/ShoppingCartInteractorImpl;", "Lbr/com/xp/push/shoppingCart/domain/interactor/ShoppingCartInteractor;", "Lbr/com/xp/push/shoppingCart/domain/repository/ShoppingCartRepository;", "p0", "<init>", "(Lbr/com/xp/push/shoppingCart/domain/repository/ShoppingCartRepository;)V", "", "Lio/reactivex/Single;", "Lbr/com/xp/push/shoppingCart/data/model/XPPushShoppingCart;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xp/push/shoppingCart/data/model/DynamicPushStep;", "Lbr/com/xp/push/shoppingCart/data/model/PushDocumentType;", "IsEnabledMessageCompanion", "(Lbr/com/xp/push/shoppingCart/data/model/DynamicPushStep;)Lbr/com/xp/push/shoppingCart/data/model/PushDocumentType;", "", "Lbr/com/xp/components/keyboard/model/Key;", "p1", "", "p2", "FlutterError", "(Ljava/util/List;Ljava/lang/String;Z)Lio/reactivex/Single;", "ColorUtilsCompanion", "Lbr/com/xp/push/shoppingCart/domain/repository/ShoppingCartRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ShoppingCartInteractorImpl implements ShoppingCartInteractor {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final ShoppingCartRepository ColorUtilsCompanion;

    @Inject
    public ShoppingCartInteractorImpl(ShoppingCartRepository shoppingCartRepository) {
        Intrinsics.checkNotNullParameter(shoppingCartRepository, "");
        this.ColorUtilsCompanion = shoppingCartRepository;
    }

    private static final XPPushShoppingCart IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        XPPushShoppingCart xPPushShoppingCart = (XPPushShoppingCart) function1.invoke(obj);
        int i4 = IsEnabledMessage + 69;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 8 / 0;
        }
        return xPPushShoppingCart;
    }

    @Override // br.com.xp.push.shoppingCart.domain.interactor.ShoppingCartInteractor
    public final Single<XPPushShoppingCart> IsEnabledMessage(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<XPPushShoppingCart>> singleFlutterError = this.ColorUtilsCompanion.FlutterError(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xp.push.shoppingCart.domain.interactor.ShoppingCartInteractorImpl$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws PushExpiredException {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 19;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                Response response = (Response) obj;
                if (i3 % 2 != 0) {
                    ShoppingCartInteractorImpl.$r8$lambda$v4LajFMR1bwAO1nHFBB4STqQZ0A(response);
                    obj2.hashCode();
                    throw null;
                }
                XPPushShoppingCart xPPushShoppingCart$r8$lambda$v4LajFMR1bwAO1nHFBB4STqQZ0A = ShoppingCartInteractorImpl.$r8$lambda$v4LajFMR1bwAO1nHFBB4STqQZ0A(response);
                int i4 = IsEnabledMessage + 109;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return xPPushShoppingCart$r8$lambda$v4LajFMR1bwAO1nHFBB4STqQZ0A;
                }
                obj2.hashCode();
                throw null;
            }
        };
        Single map = singleFlutterError.map(new Function() { // from class: br.com.xp.push.shoppingCart.domain.interactor.ShoppingCartInteractorImpl$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 97;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                XPPushShoppingCart xPPushShoppingCartM377$r8$lambda$PMddfafH5mlNMPymv27fUu4LE = ShoppingCartInteractorImpl.m377$r8$lambda$PMddfafH5mlNMPymv27fUu4LE(function1, obj);
                if (i4 != 0) {
                    int i5 = 88 / 0;
                }
                return xPPushShoppingCartM377$r8$lambda$PMddfafH5mlNMPymv27fUu4LE;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = FlutterError + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final XPPushShoppingCart IsEnabledMessageCompanion(Response response) throws PushExpiredException {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        if (KotlinExtensionsKt.ColorUtilsCompanion(response.rawResponse.code())) {
            PushExpiredException pushExpiredException = new PushExpiredException();
            pushExpiredException.ColorUtils("Push is there but expired");
            throw pushExpiredException;
        }
        XPPushShoppingCart xPPushShoppingCart = (XPPushShoppingCart) response.body;
        int i4 = IsEnabledMessage + 61;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 87 / 0;
        }
        return xPPushShoppingCart;
    }

    @Override // br.com.xp.push.shoppingCart.domain.interactor.ShoppingCartInteractor
    public final PushDocumentType IsEnabledMessageCompanion(DynamicPushStep p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            boolean z = p0.getValue() instanceof XPDynamicPushPdf;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (!(p0.getValue() instanceof XPDynamicPushPdf) || !Intrinsics.areEqual(((XPDynamicPushPdf) p0.getValue()).getDocumentType(), PendingItemContent.TYPE_HTML)) {
            return PushDocumentType.pdf;
        }
        int i3 = IsEnabledMessage + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        PushDocumentType pushDocumentType = PushDocumentType.html;
        int i5 = FlutterError + 117;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return pushDocumentType;
    }

    private static final SingleSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = FlutterError + 93;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    @Override // br.com.xp.push.shoppingCart.domain.interactor.ShoppingCartInteractor
    public final Single<Boolean> FlutterError(List<Key> p0, String p1, boolean p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        List listListOf = CollectionsKt.listOf(new XPAnswersItem(p1, p2));
        List<Key> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (!(!it.hasNext())) {
            int i2 = FlutterError + 115;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                arrayList.add(((Key) it.next()).getId());
                int i3 = 64 / 0;
            } else {
                arrayList.add(((Key) it.next()).getId());
            }
            int i4 = FlutterError + 111;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        Single<Pair<Integer, String>> singleFlutterError = this.ColorUtilsCompanion.FlutterError(new XPAnswers(listListOf, arrayList));
        final Function1 function1 = new Function1() { // from class: br.com.xp.push.shoppingCart.domain.interactor.ShoppingCartInteractorImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = FlutterError + 61;
                IsEnabledMessage = i7 % 128;
                Pair pair = (Pair) obj;
                if (i7 % 2 != 0) {
                    return ShoppingCartInteractorImpl.m376$r8$lambda$OAGxDtrV85c7kyehVhqUcAbosg(pair);
                }
                ShoppingCartInteractorImpl.m376$r8$lambda$OAGxDtrV85c7kyehVhqUcAbosg(pair);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single singleFlatMap = singleFlutterError.flatMap(new Function() { // from class: br.com.xp.push.shoppingCart.domain.interactor.ShoppingCartInteractorImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 113;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                Function1 function12 = function1;
                if (i8 == 0) {
                    return ShoppingCartInteractorImpl.m378$r8$lambda$hfVVxk1knGMaGXOdB3MjxWGgdU(function12, obj);
                }
                ShoppingCartInteractorImpl.m378$r8$lambda$hfVVxk1knGMaGXOdB3MjxWGgdU(function12, obj);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        return singleFlatMap;
    }

    private static final SingleSource ColorUtilsCompanion(Pair pair) {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pair, "");
        Single singleJust = Single.just(Boolean.valueOf(KotlinExtensionsKt.IsEnabledMessage(((Number) pair.getFirst()).intValue())));
        int i4 = IsEnabledMessage + 11;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return singleJust;
    }

    public static /* synthetic */ XPPushShoppingCart $r8$lambda$v4LajFMR1bwAO1nHFBB4STqQZ0A(Response response) throws PushExpiredException {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        XPPushShoppingCart xPPushShoppingCartIsEnabledMessageCompanion = IsEnabledMessageCompanion(response);
        int i4 = FlutterError + 7;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return xPPushShoppingCartIsEnabledMessageCompanion;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$hfVVxk1knGMaGXOdB3Mjx-WGgdU, reason: not valid java name */
    public static /* synthetic */ SingleSource m378$r8$lambda$hfVVxk1knGMaGXOdB3MjxWGgdU(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(function1, obj);
        }
        ColorUtils(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$PMddfafH5mlNMPymv-27fUu4-LE, reason: not valid java name */
    public static /* synthetic */ XPPushShoppingCart m377$r8$lambda$PMddfafH5mlNMPymv27fUu4LE(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(function1, obj);
        }
        IsEnabledMessageCompanion(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$OAGxDtrV85c7kyehVh-qUcAbosg, reason: not valid java name */
    public static /* synthetic */ SingleSource m376$r8$lambda$OAGxDtrV85c7kyehVhqUcAbosg(Pair pair) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(pair);
        }
        ColorUtilsCompanion(pair);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
