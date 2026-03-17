package br.com.xp.push.pendingItem.fragments.editOrder.domain;

import android.content.SharedPreferences;
import br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract;
import br.com.xp.push.summary.domain.model.PendingEditOrderItem;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ-\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u00112\u0006\u0010\u0003\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0012J9\u0010\u0015\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0014*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140\u00110\u00110\u00132\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001a\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001c"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewInteractor;", "Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IInteractor;", "Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IRepository;", "p0", "Landroid/content/SharedPreferences;", "p1", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p2", "", "p3", "<init>", "(Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IRepository;Landroid/content/SharedPreferences;Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Ljava/lang/String;)V", "", "FlutterError", "(Ljava/lang/String;)Z", "ColorUtilsCompanion", "", "Lkotlin/Pair;", "(ILjava/lang/String;)Lkotlin/Pair;", "Lio/reactivex/Single;", "Lbr/com/xp/push/summary/domain/model/PendingEditOrderItem;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IRepository;", "Landroid/content/SharedPreferences;", "ColorUtils", "IsEnabledMessage", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "Ljava/lang/String;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EditOrderViewInteractor implements EditOrderViewContract.IInteractor {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SharedPreferences ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FirebaseRemoteConfig ColorUtilsCompanion;
    private final EditOrderViewContract.IRepository IsEnabledMessageCompanion;

    @Inject
    public EditOrderViewInteractor(EditOrderViewContract.IRepository iRepository, SharedPreferences sharedPreferences, FirebaseRemoteConfig firebaseRemoteConfig, @Named(IsEnabledMessage = "BaseUrl") String str) {
        Intrinsics.checkNotNullParameter(iRepository, "");
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion = iRepository;
        this.ColorUtils = sharedPreferences;
        this.ColorUtilsCompanion = firebaseRemoteConfig;
        this.IsEnabledMessage = str;
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IInteractor
    public final boolean FlutterError(String p0) {
        SharedPreferences sharedPreferences;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            sharedPreferences = this.ColorUtils;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            sharedPreferences = this.ColorUtils;
        }
        return sharedPreferences.getBoolean(p0, false);
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IInteractor
    public final boolean ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils.contains(p0);
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        boolean zContains = this.ColorUtils.contains(p0);
        int i3 = ToggleMessageCompanion + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return zContains;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009d  */
    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlin.Pair<java.lang.Boolean, java.lang.String> ColorUtilsCompanion(int r7, java.lang.String r8) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewInteractor.ColorUtilsCompanion(int, java.lang.String):kotlin.Pair");
    }

    private static final Pair ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Pair) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i3 = 28 / 0;
        return pair;
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IInteractor
    public final Single<Pair<Integer, PendingEditOrderItem>> IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        EditOrderViewContract.IRepository iRepository = this.IsEnabledMessageCompanion;
        String str = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(p0);
        Single<Response<PendingEditOrderItem>> singleColorUtils = iRepository.ColorUtils(sb.toString());
        final Function1 function1 = new Function1() { // from class: br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewInteractor$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 15;
                FlutterError = i3 % 128;
                Response response = (Response) obj;
                if (i3 % 2 == 0) {
                    return EditOrderViewInteractor.m355$r8$lambda$x3RAhzlWs6C9MNM752L9UuZYs(response);
                }
                EditOrderViewInteractor.m355$r8$lambda$x3RAhzlWs6C9MNM752L9UuZYs(response);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single map = singleColorUtils.map(new Function() { // from class: br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewInteractor$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 117;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Pair pair$r8$lambda$XgYgmacTIJLPijNJE6u__Cx5PTE = EditOrderViewInteractor.$r8$lambda$XgYgmacTIJLPijNJE6u__Cx5PTE(function1, obj);
                int i5 = IsEnabledMessageCompanion + 27;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return pair$r8$lambda$XgYgmacTIJLPijNJE6u__Cx5PTE;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtils + 101;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Pair FlutterError(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        Pair pairAccess$toPendingOrderPair = EditOrderViewInteractorKt.access$toPendingOrderPair(response);
        int i4 = ColorUtils + 41;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pairAccess$toPendingOrderPair;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewInteractor$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ToggleMessage + 123;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$x3RA-hzlWs-6C9MNM752L9UuZYs, reason: not valid java name */
    public static /* synthetic */ Pair m355$r8$lambda$x3RAhzlWs6C9MNM752L9UuZYs(Response response) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Pair pairFlutterError = FlutterError(response);
        int i4 = ColorUtils + 93;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return pairFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Pair $r8$lambda$XgYgmacTIJLPijNJE6u__Cx5PTE(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(function1, obj);
        }
        ColorUtilsCompanion(function1, obj);
        throw null;
    }
}
